/* CineJoy resolver plugin. Network capability is provided by Android; crypto is WebCrypto (AES-GCM) +
 * a bundled WebAssembly request-sealer (crush.wasm) fetched as a trusted runtime resource.
 *
 * cinejoy.pk is a SvelteKit SPA whose catalog is TMDB and whose single sources backend is
 * https://api.wing.st. That backend exposes only GET /servers, GET /crush.wasm, and POST /g. The /g
 * request/response are wrapped in a cryptographic seal ("lumen-gate-v2"): the request is sealed by
 * crush.wasm (ephemeral P-256 ECDH + HKDF-SHA256 + AES-256-GCM, generated inside the module), and the
 * reply is AES-GCM ciphertext decrypted client-side with the per-request key the sealer returned.
 * The decrypted payload is a movie-web source descriptor with a plaintext, DRM-free HLS .m3u8.
 *
 * This resolver is SELF-CONTAINED: it talks only to api.wing.st (+ crush.wasm) — no other provider's
 * code or hosts. Flow (verified live + on-device):
 *   1. GET api.wing.st/crush.wasm  (scope:"runtime", trusted via manifest runtime_resources) -> instantiate
 *   2. GET api.wing.st/servers     -> server names (Nebula/Lisbon/...), used verbatim
 *   3. per server: seal {path:"/<server>/movie", payload:{tmdb}} (or /series + season/episode) via
 *      crush.wasm seal_request -> POST api.wing.st/g (raw sealed bytes) -> AES-GCM decrypt the reply
 *   4. envelope.data.stream[] -> HLS .m3u8 (+ mp4 qualities, captions, intro-skip)
 *
 * crush.wasm export ABI: alloc(size)->ptr, dealloc(ptr,size), memory,
 *   seal_request(ptPtr, ptLen, noncePtr, nonceLen(>=44), outPtr, outCap) -> outLen; the output is
 *   responseKey(32) | keyId(1) | ephemeralPublic(65, SEC1 0x04||X||Y) | sealedBody(rest, POSTed raw).
 * Response AAD = "lumen-gate-v2" || [0x00,0x02,keyId] || ephemeralPublic (81 bytes).
 *
 * CAVEATS: crush.wasm is served no-cache and may rotate (its sha256 is pinned in the manifest runtime
 * resource — a rotation breaks the integrity check until re-pinned). Server names rotate (always re-list).
 * m3u8 URLs are per-request ephemeral. The leaked TMDB key is the app's, not needed here (ids arrive
 * pre-resolved as TMDB ids from the host app).
 */
globalThis.resolverPlugin = {
  id: "cinejoy",
  version: "1.0.6",
  minimumBridgeApiVersion: 2,

  async listServers(input, capabilities) {
    const names = (await fetchServerNames({
      capabilities,
      timeout: Math.min(configuredRequestTimeout(capabilities), SERVER_CATALOG_REQUEST_TIMEOUT_MILLISECONDS),
    }).catch(() => [])).filter(Boolean).slice(0, MAXIMUM_SERVERS);
    return {
      provider: "cinejoy",
      servers: (names.length ? names : DEFAULT_SERVERS).map((name) => ({
        id: name.toLowerCase(), display_name: name,
      })),
    };
  },

  async resolve(input, capabilities) {
    const startedAt = Date.now();
    const logs = [];
    const log = (message) => {
      const line = String(message);
      logs.push(line);
      if (capabilities && typeof capabilities.log === "function") capabilities.log(line);
    };

    const reference = resolveCinejoyIdentity(input);
    if (!reference) {
      throw new Error("CineJoy input must be movie/<tmdbId> or tv/<tmdbId>");
    }
    const season = positiveIntegerOrNull(input && input.season);
    const episode = positiveIntegerOrNull(input && input.episode);
    if (reference.type === "tv" && (season == null || episode == null)) {
      throw new Error("CineJoy television input requires a season and episode");
    }
    const timeout = configuredRequestTimeout(capabilities);
    const context = { capabilities, timeout, log };

    log(`cinejoy:start type=${reference.type} tmdb=${reference.tmdbId}${
      reference.type === "tv" ? ` s=${season} e=${episode}` : ""
    }`);

    const exports = await loadCrushWasm(context);
    log("cinejoy:wasm_ready");

    const servers = (await fetchServerNames(context).catch(() => []))
      .filter(Boolean)
      .slice(0, MAXIMUM_SERVERS);
    const availableServerNames = servers.length ? servers : DEFAULT_SERVERS.slice();
    const selectedServer = String(input && input.selected_server || "").trim().toLowerCase();
    const serverNames = selectedServer
      ? availableServerNames.filter((name) => name.toLowerCase() === selectedServer)
      : availableServerNames;
    if (serverNames.length === 0) throw new Error(`CineJoy server is unavailable: ${selectedServer}`);
    log(`cinejoy:servers [${serverNames.join(",")}]`);

    const purpose = input && input.purpose === "download" ? "download" : "playback";
    const isPlayback = purpose === "playback"; // only playback reads or writes server health
    let streams = [];
    const okEntries = [];
    for (const server of serverNames) {
      if (isPlayback && serverIsCooling(capabilities, server)) {
        log(`server:skip ${server} cooling`);
        continue;
      }
      const { path, payload } = buildRequest({ server, type: reference.type, tmdbId: reference.tmdbId, season, episode });
      const sealed = seal(exports, path, payload);
      const envelope = await postAndDecrypt({ ...context, sealed, purpose }).catch((error) => {
        log(`server:skip ${server} ${error && error.message ? error.message : "unknown"}`);
        if (isPlayback && isServerTimeout(error)) recordServerTimeout(capabilities, server);
        return null;
      });
      if (isPlayback && envelope) forgetServerHealth(capabilities, server);
      const status = Number(envelope && envelope.status);
      const streamList = envelope && envelope.data && Array.isArray(envelope.data.stream)
        ? envelope.data.stream
        : [];
      if (status === 200 && streamList.length) {
        const serverEntries = streamList.map((stream) => ({ server, stream }));
        streams = buildStreams(serverEntries, reference, purpose);
        if (streams.length > 0) {
          okEntries.push(...serverEntries);
          break;
        }
        log(`server:empty ${server} no playable URL`);
      } else {
        log(`server:empty ${server} status=${status}`);
      }
    }

    if (streams.length === 0) {
      throw new Error("CineJoy found no playable stream for this title");
    }

    log(`cinejoy:done streams=${streams.length}`);
    return {
      provider: "cinejoy",
      plugin: {
        id: globalThis.resolverPlugin.id,
        version: globalThis.resolverPlugin.version,
      },
      title: "",
      mode: "cinejoy_tmdb",
      durationMs: Math.max(0, Date.now() - startedAt),
      streams,
      logs: logs.slice(),
      raw: {
        input: { reference: reference.raw, type: reference.type, tmdb_id: reference.tmdbId, season, episode },
        servers: serverNames,
        ok_servers: [...new Set(okEntries.map((entry) => entry.server))],
      },
    };
  },
};

// --- crush.wasm (trusted runtime resource) --------------------------------------------------------

async function loadCrushWasm({ capabilities, timeout }) {
  const response = await requestWithRetry({
    capabilities,
    request: {
      method: "GET",
      url: CRUSH_WASM_URL,
      scope: "runtime",
      response_type: "base64",
      headers: { Accept: "application/wasm", "User-Agent": userAgent() },
    },
    timeoutMilliseconds: timeout,
  });
  if (!response || response.ok !== true || !response.body) {
    throw new Error(`CineJoy could not load crush.wasm: HTTP ${Number(response && response.status) || 0}`);
  }
  const wasmBytes = base64ToBytes(response.body);
  if (wasmBytes.length === 0) throw new Error("CineJoy crush.wasm is empty");
  if (typeof globalThis.WebAssembly === "undefined" || typeof WebAssembly.instantiate !== "function") {
    throw new Error("CineJoy requires a WebAssembly-capable resolver runtime");
  }
  const { instance } = await WebAssembly.instantiate(wasmBytes, {});
  const exports = instance.exports;
  if (
    !(exports.memory instanceof WebAssembly.Memory) ||
    typeof exports.alloc !== "function" ||
    typeof exports.dealloc !== "function" ||
    typeof exports.seal_request !== "function"
  ) {
    throw new Error("CineJoy crush.wasm has an unexpected export shape");
  }
  return exports;
}

// --- api.wing.st calls ----------------------------------------------------------------------------

async function fetchServerNames({ capabilities, timeout }) {
  const response = await requestWithRetry({
    capabilities,
    request: {
      method: "GET",
      url: `${WING_ORIGIN}/servers`,
      scope: "api",
      response_type: "text",
      headers: wingHeaders({ Accept: "application/json" }),
    },
    timeoutMilliseconds: timeout,
  });
  if (!response || response.ok !== true) return [];
  let payload;
  try {
    payload = JSON.parse(String(response.body || ""));
  } catch (_) {
    return [];
  }
  const list = payload && Array.isArray(payload.servers) ? payload.servers : [];
  return list
    .filter((entry) => entry && String(entry.status || "ok").toLowerCase() !== "offline")
    .map((entry) => stringOrNull(entry.name))
    .filter(Boolean);
}

async function postAndDecrypt({ capabilities, timeout, sealed, purpose }) {
  const response = await requestWithRetry({
    capabilities,
    request: {
      method: "POST",
      url: `${WING_ORIGIN}/g`,
      scope: "api",
      body: bytesToBase64(sealed.body),
      body_encoding: "base64",
      contentType: "text/plain;charset=UTF-8",
      response_type: "base64",
      headers: wingHeaders({ Accept: "*/*" }),
    },
    // Playback asks the servers one by one while the viewer waits, so each server gets one short budget.
    timeoutMilliseconds: purpose === "playback"
      ? Math.min(timeout, PLAYBACK_SERVER_REQUEST_BUDGET_MILLISECONDS)
      : timeout,
    purpose,
  });
  if (!response || response.ok !== true) {
    throw new Error(`g_http_${Number(response && response.status) || 0}`);
  }
  const reply = base64ToBytes(response.body);
  return decryptResponse(reply, sealed);
}

function wingHeaders(extra) {
  return {
    Origin: CINEJOY_ORIGIN,
    Referer: `${CINEJOY_ORIGIN}/`,
    "User-Agent": userAgent(),
    ...extra,
  };
}

// --- server health (playback only) ----------------------------------------------------------------
//
// A server whose backend is down does not answer /g within a playback budget (Solara, 2026-11: the gateway
// answered every title with status 500 after about 20.6 s). Two consecutive playback timeouts cool the
// server for SERVER_COOLING_MILLISECONDS: playback then skips it without a request, and one more timeout
// after the cooling (no envelope arrived since) cools it again at once. Any envelope from the server, whatever
// its status, deletes the record; other failures leave it as it is. Each server has its own key, so concurrent
// executions do not overwrite each other's records. Storage is optional: without it, or with a value that does
// not parse, playback runs as if nothing were stored. listServers() still lists a cooling server, so server
// numbering stays stable; picking it by hand fails just as fast while it cools.

function serverIsCooling(capabilities, server) {
  const record = readServerHealth(capabilities, server);
  const remainingMilliseconds = record && Number.isFinite(record.coolingUntil) ? record.coolingUntil - Date.now() : 0;
  // A cooling that ends further ahead than one period was not written by this clock: ignore it.
  return remainingMilliseconds > 0 && remainingMilliseconds <= SERVER_COOLING_MILLISECONDS;
}

function recordServerTimeout(capabilities, server) {
  const record = readServerHealth(capabilities, server);
  const cooledBefore = Boolean(record) && Number.isFinite(record.coolingUntil);
  const timeouts = (record && positiveIntegerOrNull(record.timeouts) || 0) + 1;
  writeServerHealth(capabilities, server, cooledBefore || timeouts >= SERVER_TIMEOUTS_BEFORE_COOLING
    ? { coolingUntil: Date.now() + SERVER_COOLING_MILLISECONDS }
    : { timeouts });
}

function forgetServerHealth(capabilities, server) {
  if (readServerHealth(capabilities, server)) writeServerHealth(capabilities, server, null);
}

function readServerHealth(capabilities, server) {
  try {
    const record = JSON.parse(capabilities.readPersistentValue(serverHealthKey(server)));
    return record && typeof record === "object" && !Array.isArray(record) ? record : null;
  } catch (_) {
    return null; // no storage, nothing stored, or a value that does not parse
  }
}

function writeServerHealth(capabilities, server, record) {
  try {
    capabilities.writePersistentValue(serverHealthKey(server), record ? JSON.stringify(record) : "");
  } catch (_) { /* Server health is optional: playback works without it. */ }
}

function serverHealthKey(server) {
  return `${SERVER_HEALTH_KEY_PREFIX}${String(server).toLowerCase()}`;
}

// --- seal / decrypt (crush.wasm black box + WebCrypto) --------------------------------------------

function buildRequest({ server, type, tmdbId, season, episode }) {
  if (type === "movie") {
    // Omit `embed` on a fresh resolve — sending it yields "Embed data expired, request without embed first".
    return { path: `/${server}/movie`, payload: { tmdb: String(tmdbId) } };
  }
  return {
    path: `/${server}/series`,
    payload: { tmdb: String(tmdbId), season: String(season), episode: String(episode) },
  };
}

function seal(exports, path, payload) {
  const plaintext = new TextEncoder().encode(JSON.stringify({ path, payload: payload == null ? null : payload }));
  const nonce = new Uint8Array(SEAL_NONCE_LENGTH);
  randomFill(nonce);
  const outCap = plaintext.length + SEAL_OUTPUT_EXTRA;

  const plaintextPointer = exports.alloc(plaintext.length);
  const noncePointer = exports.alloc(nonce.length);
  const outputPointer = exports.alloc(outCap);
  if (!plaintextPointer || !noncePointer || !outputPointer) {
    if (plaintextPointer) exports.dealloc(plaintextPointer, plaintext.length);
    if (noncePointer) exports.dealloc(noncePointer, nonce.length);
    if (outputPointer) exports.dealloc(outputPointer, outCap);
    throw new Error("crush.wasm alloc failed");
  }
  try {
    let memory = new Uint8Array(exports.memory.buffer);
    memory.set(plaintext, plaintextPointer);
    memory.set(nonce, noncePointer);
    const outputLength = exports.seal_request(
      plaintextPointer,
      plaintext.length,
      noncePointer,
      nonce.length,
      outputPointer,
      outCap,
    );
    if (outputLength <= SEAL_HEADER_LENGTH || outputLength > outCap) {
      throw new Error(`crush.wasm seal_request returned a bad length: ${outputLength}`);
    }
    memory = new Uint8Array(exports.memory.buffer); // re-read: memory may have grown during the call
    const sealedOutput = memory.slice(outputPointer, outputPointer + outputLength);
    return {
      responseKey: sealedOutput.slice(0, SEAL_KEY_LENGTH),
      keyId: sealedOutput[SEAL_KEY_LENGTH],
      ephemeralPublic: sealedOutput.slice(SEAL_KEY_LENGTH + SEAL_KEYID_LENGTH, SEAL_HEADER_LENGTH),
      body: sealedOutput.slice(SEAL_HEADER_LENGTH),
    };
  } finally {
    exports.dealloc(plaintextPointer, plaintext.length);
    exports.dealloc(noncePointer, nonce.length);
    exports.dealloc(outputPointer, outCap);
  }
}

function buildResponseAad(keyId, ephemeralPublic) {
  const info = new TextEncoder().encode(SEAL_AAD_INFO);
  const aad = new Uint8Array(info.length + 3 + ephemeralPublic.length);
  aad.set(info, 0);
  aad.set([0x00, 0x02, keyId & 0xff], info.length);
  aad.set(ephemeralPublic, info.length + 3);
  return aad;
}

async function decryptResponse(reply, sealed) {
  if (!reply || reply.length < RESPONSE_IV_LENGTH + RESPONSE_TAG_LENGTH) {
    throw new Error("CineJoy /g response is malformed");
  }
  const subtle = globalThis.crypto && globalThis.crypto.subtle;
  if (!subtle) throw new Error("CineJoy requires WebCrypto (crypto.subtle)");
  const key = await subtle.importKey("raw", sealed.responseKey, { name: "AES-GCM" }, false, ["decrypt"]);
  const iv = reply.subarray(0, RESPONSE_IV_LENGTH);
  const ciphertext = reply.subarray(RESPONSE_IV_LENGTH); // includes the trailing GCM tag
  const aad = buildResponseAad(sealed.keyId, sealed.ephemeralPublic);
  let plaintextBuffer;
  try {
    plaintextBuffer = await subtle.decrypt(
      { name: "AES-GCM", iv, additionalData: aad, tagLength: RESPONSE_TAG_LENGTH * 8 },
      key,
      ciphertext,
    );
  } catch (_) {
    throw new Error("CineJoy /g response failed AES-GCM authentication");
  }
  let envelope;
  try {
    envelope = JSON.parse(new TextDecoder("utf-8").decode(new Uint8Array(plaintextBuffer)));
  } catch (_) {
    throw new Error("CineJoy /g response is not JSON");
  }
  if (!envelope || typeof envelope.status !== "number" || !("data" in envelope)) {
    throw new Error("CineJoy /g response envelope is invalid");
  }
  return envelope;
}

// --- Stream assembly ------------------------------------------------------------------------------

function buildStreams(okEntries, reference, purpose) {
  const entries = [];
  const seenUrls = new Set();
  okEntries.forEach(({ server, stream }) => {
    if (!stream || typeof stream !== "object") return;
    const subtitles = collectSubtitles(stream.captions);
    const skip = skipObject(stream["intro-skip"] || stream.intro_skip);
    const add = (url, type, quality) => {
      const mediaUrl = validMediaUrl(url);
      if (!mediaUrl || seenUrls.has(mediaUrl)) return;
      seenUrls.add(mediaUrl);
      entries.push({ url: mediaUrl, type, quality, server, subtitles, intro: skip });
    };
    const type = String(stream.type || "").toLowerCase();
    if (type === "hls" && typeof stream.playlist === "string") {
      add(stream.playlist, "hls", "Auto");
    } else if (type === "file" && stream.qualities && typeof stream.qualities === "object") {
      orderedQualityKeys(stream.qualities).forEach((key) => {
        const quality = stream.qualities[key];
        add(quality && (quality.url || quality.file), "mp4", key === "unknown" ? "Auto" : `${key}P`);
      });
    } else if (typeof stream.playlist === "string") {
      add(stream.playlist, "hls", "Auto");
    }
  });

  // Playback prefers adaptive HLS; download prefers progressive MP4. Stable within a tier.
  const ordered = entries
    .map((entry, index) => ({
      entry,
      index,
      tier: purpose === "download" ? (entry.type === "hls" ? 1 : 0) : (entry.type === "hls" ? 0 : 1),
    }))
    .sort((left, right) => left.tier - right.tier || left.index - right.index)
    .map((item) => item.entry);

  return ordered.map((entry, index) => ({
    id: `cinejoy-${reference.tmdbId}-${entry.server}-${entry.type}-${entry.quality}-${index}`,
    url: entry.url,
    type: entry.type,
    quality: entry.quality,
    server: entry.server.toLowerCase(),
    media_host: hostnameOf(entry.url),
    bitrate: null,
    codecs: [],
    duration_seconds: null,
    subtitles: entry.subtitles,
    intro: entry.intro,
    headers: mediaHeaders(),
    downloadable: true,
  }));
}

function collectSubtitles(captions) {
  if (!Array.isArray(captions)) return [];
  const subtitles = [];
  const seen = new Set();
  captions.forEach((caption) => {
    if (!caption || typeof caption !== "object") return;
    const url = validMediaUrl(caption.url);
    if (!url || seen.has(url)) return;
    seen.add(url);
    const language = stringOrNull(caption.language) || "";
    subtitles.push({
      url,
      language,
      label: language || "Subtitle",
      format: stringOrNull(caption.type) || guessSubtitleFormat(url),
      default: language.toLowerCase() === "en" || language.toLowerCase() === "english",
    });
  });
  return subtitles;
}

function orderedQualityKeys(qualities) {
  return Object.keys(qualities).sort((left, right) => {
    const leftNumber = Number(left);
    const rightNumber = Number(right);
    const leftIsNumber = Number.isFinite(leftNumber);
    const rightIsNumber = Number.isFinite(rightNumber);
    if (leftIsNumber && rightIsNumber) return rightNumber - leftNumber;
    if (leftIsNumber) return -1;
    if (rightIsNumber) return 1;
    return 0;
  });
}

// Some stream hosts check the request origin: lightspeed.st (server "secret" as of 2026-11) answers
// 404 "Removed" for its playlists unless the request carries the site origin, and the Referer alone is not
// enough. Send the Origin a browser on the site attaches to every cross-origin media fetch.
function mediaHeaders() {
  return { "User-Agent": userAgent(), Referer: `${CINEJOY_ORIGIN}/`, Origin: CINEJOY_ORIGIN };
}

// --- Reference parsing ----------------------------------------------------------------------------

function parseReference(value) {
  let raw = String(value == null ? "" : value).trim();
  if (!raw) return null;
  const prefixMatch = raw.match(/^cinejoy[:/]+(.+)$/i);
  if (prefixMatch) raw = prefixMatch[1].trim();
  const match = raw.match(/^(movie|tv|show|series)[\/-](\d+)$/i);
  if (!match) return null;
  const kind = match[1].toLowerCase();
  return { raw, type: kind === "movie" ? "movie" : "tv", tmdbId: match[2] };
}

// Prefer the structured self-host identity (input.new_ref = {type, tmdb}) over the legacy input.ref
// string; fall back to input.ref / input.detailPath (via parseReference) when new_ref is absent or
// unusable. Returns the same shape parseReference produces so downstream code is unchanged.
function resolveCinejoyIdentity(input) {
  const identity = input && input.new_ref;
  if (identity && typeof identity === "object" && !Array.isArray(identity)) {
    const type = String(identity.type || "");
    const tmdb = String(identity.tmdb == null ? "" : identity.tmdb);
    if ((type === "movie" || type === "tv") && /^\d+$/.test(tmdb)) {
      return { raw: `${type}/${tmdb}`, type, tmdbId: tmdb };
    }
  }
  return parseReference(input && (input.ref != null ? input.ref : input.detailPath));
}

// --- byte / crypto helpers ------------------------------------------------------------------------

function randomFill(bytes) {
  if (globalThis.crypto && typeof globalThis.crypto.getRandomValues === "function") {
    globalThis.crypto.getRandomValues(bytes);
    return;
  }
  let seed = Date.now() & 0x7fffffff;
  for (let index = 0; index < bytes.length; index += 1) {
    seed = (Math.imul(seed, 1103515245) + 12345) & 0x7fffffff;
    bytes[index] = (seed >>> 16) & 0xff;
  }
}

function base64ToBytes(value) {
  const normalized = String(value).replace(/[^A-Za-z0-9+/=]/g, "");
  const binary = atob(normalized);
  const bytes = new Uint8Array(binary.length);
  for (let index = 0; index < binary.length; index += 1) bytes[index] = binary.charCodeAt(index) & 0xff;
  return bytes;
}

function bytesToBase64(bytes) {
  let binary = "";
  const chunkSize = 8192;
  for (let offset = 0; offset < bytes.length; offset += chunkSize) {
    binary += String.fromCharCode.apply(null, bytes.subarray(offset, Math.min(offset + chunkSize, bytes.length)));
  }
  return btoa(binary);
}

// --- HTTP plumbing --------------------------------------------------------------------------------

// Playback /g attempts share one budget, as in 67movies.js: a server that never answers holds the viewer for
// the budget instead of attempts x timeout, and a retry starts only while at least
// PLAYBACK_RETRY_MINIMUM_BUDGET_MILLISECONDS of the budget would be left for it after the pause. Downloads,
// crush.wasm and GET /servers give every attempt the full timeout.
async function requestWithRetry({ capabilities, request, timeoutMilliseconds, purpose }) {
  let lastError = null;
  const deadlineMilliseconds = purpose === "playback" ? Date.now() + timeoutMilliseconds : null;
  for (let attemptNumber = 1; attemptNumber <= API_REQUEST_ATTEMPT_COUNT; attemptNumber += 1) {
    try {
      // Math.min: no attempt gets more than the budget, even when the wall clock steps back meanwhile.
      const attemptTimeoutMilliseconds = deadlineMilliseconds == null
        ? timeoutMilliseconds
        : Math.min(timeoutMilliseconds, deadlineMilliseconds - Date.now());
      if (attemptTimeoutMilliseconds <= 0) throw new Error(SERVER_TIMEOUT_MESSAGE);
      return await withTimeout(
        capabilities.request({ ...request, timeout_milliseconds: attemptTimeoutMilliseconds }),
        attemptTimeoutMilliseconds,
      );
    } catch (error) {
      lastError = error;
      if (attemptNumber === API_REQUEST_ATTEMPT_COUNT || deadlineMilliseconds != null &&
          deadlineMilliseconds - Date.now() - API_REQUEST_RETRY_DELAY_MILLISECONDS <
            PLAYBACK_RETRY_MINIMUM_BUDGET_MILLISECONDS) break;
      await wait(capabilities, API_REQUEST_RETRY_DELAY_MILLISECONDS);
    }
  }
  // A spent playback budget is a timeout, whichever fired first: the bridge's call timeout or withTimeout.
  if (deadlineMilliseconds != null && Date.now() >= deadlineMilliseconds) throw new Error(SERVER_TIMEOUT_MESSAGE);
  throw lastError || new Error("request_failed");
}

function isServerTimeout(error) {
  return Boolean(error) && error.message === SERVER_TIMEOUT_MESSAGE;
}

function wait(capabilities, milliseconds) {
  return capabilities && typeof capabilities.wait === "function"
    ? capabilities.wait(milliseconds)
    : new Promise((resolve) => setTimeout(resolve, milliseconds));
}

function withTimeout(promise, milliseconds) {
  let timeoutIdentifier;
  const timeout = new Promise((_, reject) => {
    timeoutIdentifier = setTimeout(() => reject(new Error(SERVER_TIMEOUT_MESSAGE)), milliseconds);
  });
  return Promise.race([promise, timeout]).finally(() => clearTimeout(timeoutIdentifier));
}

// --- value helpers --------------------------------------------------------------------------------

function validMediaUrl(value) {
  try {
    const parsed = new URL(String(value));
    return ["http:", "https:"].includes(parsed.protocol) ? parsed.href : "";
  } catch (_) {
    return "";
  }
}

function hostnameOf(value) {
  try {
    return new URL(String(value)).hostname.toLowerCase();
  } catch (_) {
    return "";
  }
}

function guessSubtitleFormat(url) {
  if (/\.vtt(\?|#|$)/i.test(url)) return "vtt";
  if (/\.srt(\?|#|$)/i.test(url)) return "srt";
  if (/\.ass(\?|#|$)/i.test(url)) return "ass";
  return "vtt";
}

function skipObject(value) {
  if (!value || typeof value !== "object") return null;
  const start = Number(value.start);
  const end = Number(value.end);
  return Number.isFinite(start) && Number.isFinite(end) && end > start ? { start, end } : null;
}

function userAgent() {
  return typeof navigator === "undefined" || !navigator.userAgent ? DEFAULT_USER_AGENT : String(navigator.userAgent);
}

function stringOrNull(value) {
  const text = typeof value === "string" ? value.trim() : "";
  return text ? text : null;
}

function positiveIntegerOrNull(value) {
  const numberValue = Number(value);
  return Number.isInteger(numberValue) && numberValue > 0 ? numberValue : null;
}

function configuredRequestTimeout(capabilities) {
  return (
    positiveIntegerOrNull(capabilities && capabilities.serverRequestTimeoutMilliseconds) ||
    SERVER_REQUEST_TIMEOUT_MILLISECONDS
  );
}

// --- constants ------------------------------------------------------------------------------------

const WING_ORIGIN = "https://api.wing.st";
const CINEJOY_ORIGIN = "https://cinejoy.pk";
const CRUSH_WASM_URL = `${WING_ORIGIN}/crush.wasm`;
const DEFAULT_SERVERS = ["Nebula", "Lisbon", "Solara", "Athens"];
const MAXIMUM_SERVERS = 5;
// crush.wasm seal ABI constants (lumen-gate-v2), confirmed against live traffic.
const SEAL_NONCE_LENGTH = 44;
const SEAL_OUTPUT_EXTRA = 512;
const SEAL_KEY_LENGTH = 32;
const SEAL_KEYID_LENGTH = 1;
const SEAL_EPHEMERAL_PUBLIC_LENGTH = 65;
const SEAL_HEADER_LENGTH = SEAL_KEY_LENGTH + SEAL_KEYID_LENGTH + SEAL_EPHEMERAL_PUBLIC_LENGTH; // 98
const RESPONSE_IV_LENGTH = 12;
const RESPONSE_TAG_LENGTH = 16;
const SEAL_AAD_INFO = "lumen-gate-v2";
const DEFAULT_USER_AGENT =
  "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
const SERVER_REQUEST_TIMEOUT_MILLISECONDS = 20_000;
const SERVER_CATALOG_REQUEST_TIMEOUT_MILLISECONDS = 8_000;
// Healthy servers answer /g in under 2 s (2026-11: device median 0.43 s, slowest of 206 answers 1.7 s).
const PLAYBACK_SERVER_REQUEST_BUDGET_MILLISECONDS = 5_000;
const PLAYBACK_RETRY_MINIMUM_BUDGET_MILLISECONDS = 1_500;
const API_REQUEST_ATTEMPT_COUNT = 2;
const API_REQUEST_RETRY_DELAY_MILLISECONDS = 250;
const SERVER_TIMEOUT_MESSAGE = "server_timeout";
const SERVER_HEALTH_KEY_PREFIX = "cinejoy.server_health.v1.";
const SERVER_TIMEOUTS_BEFORE_COOLING = 2;
const SERVER_COOLING_MILLISECONDS = 600_000;
