/* Movy resolver plugin. Network capability is provided by Android; no crypto/DRM/WASM is needed.
 *
 * movy.sx is a Next.js SPA whose catalog is TMDB (via a proxy) and whose stream backend is
 * api.wecollege.net. The sources endpoint returns base64url ciphertext sealed with a bespoke pure-JS
 * stream cipher ("mvm1"): a keystream derived from (seed, tmdbId) via a custom 32-bit PRNG is XORed over
 * the payload; the first four plaintext bytes are the magic "mvm1". The decrypted JSON is a plaintext,
 * DRM-free HLS descriptor (master playlist + per-quality URLs + VTT subtitles). No WASM, no CDM, no
 * Cloudflare challenge — a plain HTTP client resolves and plays.
 *
 * Flow (verified live + on-device):
 *   1. GET movy.sx/                         -> buildId ("buildId":"...")
 *   2. GET movy.sx/_next/data/<buildId>/en/<movie|tv>/<tmdbId>.json -> pageProps.details (imdbId/title/year/seasons)
 *   3. GET api.wecollege.net/seed?mediaId=<tmdbId>                   -> { seed, ttlMs }
 *   4. GET api.wecollege.net/<city>/sources?title=&mediaType=&year=&tmdbId=&imdbId=[&totalSeasons=&seasonId=&episodeId=]&enc=2&seed=<seed>
 *        (Referer: https://www.movy.sx/) -> base64url ciphertext (or a plain-JSON error = no streams, try next city)
 *        A 401 (STREAMCRYPTO_SEED_INVALID) means the seed itself was rejected; since every city shares
 *        the seed we refetch a fresh seed and retry the whole city sweep once (as movy.sx chunk 8311 does).
 *   5. decrypt (keystream(seed,tmdbId) XOR, strip "mvm1") -> { sources:[{quality,url}], subtitles:[{url,lang}], playlist }
 *
 * This resolver is SELF-CONTAINED: it talks only to movy.sx + api.wecollege.net (+ TMDB-proxy is not
 * needed since ids arrive pre-resolved). Shares no code/hosts with other providers.
 *
 * CAVEATS: buildId rotates per deploy (scraped fresh each resolve). CDN playlist hosts are Referer-gated
 * (Referer: movy.sx). Resolved URLs carry opaque, likely time-limited tokens — treat as ephemeral. The
 * seal magic "mvm1" is versioned; a bump to "mvm2" would need the keystream re-ported from chunk 8311.
 */
globalThis.resolverPlugin = {
  id: "movy",
  version: "1.0.4",
  minimumBridgeApiVersion: 1,

  listServers() {
    return {
      provider: "movy",
      servers: CITIES.map((city) => ({ id: city, display_name: city[0].toUpperCase() + city.slice(1) })),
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

    const reference = resolveMovyIdentity(input);
    if (!reference) {
      throw new Error("Movy input must be movie/<tmdbId> or tv/<tmdbId>");
    }
    const season = positiveIntegerOrNull(input && input.season);
    const episode = positiveIntegerOrNull(input && input.episode);
    if (reference.type === "tv" && (season == null || episode == null)) {
      throw new Error("Movy television input requires a season and episode");
    }
    const timeout = configuredRequestTimeout(capabilities);
    const context = { capabilities, timeout, log };

    log(`movy:start type=${reference.type} tmdb=${reference.tmdbId}${
      reference.type === "tv" ? ` s=${season} e=${episode}` : ""
    }`);

    const buildId = await fetchBuildId(context);
    log(`movy:buildId ${buildId}`);
    const details = await fetchDetails({ ...context, buildId, reference });
    log(`movy:details title="${details.title}" year=${details.year || "?"} imdb=${details.imdbId || "?"}`);

    const selectedCity = String(input && input.selected_server || "").trim().toLowerCase();
    if (selectedCity && !CITIES.includes(selectedCity)) {
      throw new Error(`Movy server is unavailable: ${selectedCity}`);
    }
    const cities = selectedCity ? [selectedCity] : CITIES;
    const purpose = input && input.purpose === "download" ? "download" : "playback";
    let streams = [];
    let resolvedCity = null;

    // The backend validates the seed per requester and rejects a stale/foreign one with HTTP 401
    // (STREAMCRYPTO_SEED_INVALID). Because every city shares the same seed, a 401 is a seed-level
    // failure, not a city-level one: refetch a fresh seed and retry the whole city sweep once.
    // Mirrors movy.sx chunk 8311's c(), which on 401 drops the cached seed and re-runs the request.
    for (let seedAttempt = 1; seedAttempt <= SEED_ATTEMPT_COUNT && streams.length === 0; seedAttempt += 1) {
      const seed = await fetchSeed({ ...context, tmdbId: reference.tmdbId });
      if (!seed) throw new Error("Movy seed request returned no seed");
      const query = sourcesQuery({ reference, details, season, episode, seed });
      let seedRejected = false;
      for (const city of cities) {
        let payload;
        try {
          payload = await fetchSources({ ...context, city, query });
        } catch (error) {
          if (error && error.seedInvalid) {
            // Every remaining city would 401 on the same dead seed — stop and let the outer loop
            // refresh it instead of burning the whole city list.
            log(`seed:invalid city=${city} attempt=${seedAttempt}`);
            seedRejected = true;
            break;
          }
          log(`city:skip ${city} ${error && error.message ? error.message : "unknown"}`);
          continue;
        }
        let decoded;
        try {
          decoded = decryptSources(payload, seed, reference.tmdbId);
        } catch (error) {
          log(`city:decode_fail ${city} ${error && error.message ? error.message : "unknown"}`);
          continue;
        }
        const candidateStreams = buildStreams([{ city, decoded }], reference, purpose);
        if (candidateStreams.length === 0) {
          log(`city:empty ${city}`);
          continue;
        }
        streams = candidateStreams;
        resolvedCity = city;
        log(`city:ok ${city} sources=${(decoded.sources || []).length} playlist=${decoded.playlist ? "yes" : "no"}`);
        break;
      }
      // A fresh seed only helps a seed rejection; any other exhaustion (no city had streams) will not
      // improve on retry, so stop.
      if (!seedRejected) break;
      if (seedAttempt < SEED_ATTEMPT_COUNT) log(`seed:refresh attempt=${seedAttempt + 1}`);
    }

    if (streams.length === 0) {
      throw new Error("Movy found no playable stream for this title");
    }

    log(`movy:done streams=${streams.length}`);
    return {
      provider: "movy",
      plugin: {
        id: globalThis.resolverPlugin.id,
        version: globalThis.resolverPlugin.version,
      },
      title: details.title || "",
      mode: "movy_tmdb",
      durationMs: Math.max(0, Date.now() - startedAt),
      streams,
      logs: logs.slice(),
      raw: {
        input: { reference: reference.raw, type: reference.type, tmdb_id: reference.tmdbId, season, episode },
        imdb_id: details.imdbId,
        cities: resolvedCity ? [resolvedCity] : [],
      },
    };
  },
};

// --- Steps 1-4: discovery -------------------------------------------------------------------------

async function fetchBuildId({ capabilities, timeout }) {
  const response = await getText({ capabilities, timeout, url: `${MOVY_ORIGIN}/`, referer: `${MOVY_ORIGIN}/` });
  const match = String(response).match(/"buildId"\s*:\s*"([^"]+)"/);
  if (!match) throw new Error("Movy homepage did not expose a buildId");
  return match[1];
}

async function fetchDetails({ capabilities, timeout, buildId, reference }) {
  const url = `${MOVY_ORIGIN}/_next/data/${encodeURIComponent(buildId)}/en/${reference.type}/${encodeURIComponent(
    reference.tmdbId,
  )}.json`;
  const body = await getText({ capabilities, timeout, url, referer: `${MOVY_ORIGIN}/` });
  let payload;
  try {
    payload = JSON.parse(body);
  } catch (_) {
    throw new Error("Movy detail response is not JSON");
  }
  const details = payload && payload.pageProps && payload.pageProps.details;
  if (!details || typeof details !== "object") {
    throw new Error("Movy detail response is missing pageProps.details");
  }
  return {
    imdbId: stringOrNull(details.imdbId) || "",
    title: boundedText(details.title || details.name, MAXIMUM_TITLE_LENGTH),
    year: stringOrNull(details.year) || yearFromDate(details.release_date || details.first_air_date) || "",
    totalSeasons: Array.isArray(details.seasons) ? details.seasons.length : positiveIntegerOrNull(details.totalSeasons),
  };
}

async function fetchSeed({ capabilities, timeout, tmdbId }) {
  const response = await requestWithRetry({
    capabilities,
    request: {
      method: "GET",
      url: `${STREAM_API_ORIGIN}/seed?mediaId=${encodeURIComponent(tmdbId)}`,
      scope: "api",
      response_type: "text",
      headers: movyHeaders({ Accept: "application/json" }),
    },
    timeoutMilliseconds: timeout,
  });
  if (!response || response.ok !== true) return "";
  try {
    return stringOrNull(JSON.parse(String(response.body || "")).seed) || "";
  } catch (_) {
    return "";
  }
}

function sourcesQuery({ reference, details, season, episode, seed }) {
  const parameters = [
    ["title", details.title || ""],
    ["mediaType", reference.type],
    ["year", details.year || ""],
    ["tmdbId", reference.tmdbId],
    ["imdbId", details.imdbId || ""],
  ];
  if (reference.type === "tv") {
    parameters.push(["totalSeasons", details.totalSeasons != null ? String(details.totalSeasons) : ""]);
    parameters.push(["seasonId", String(season)]);
    parameters.push(["episodeId", String(episode)]);
  }
  parameters.push(["enc", "2"]);
  parameters.push(["seed", seed]);
  return queryString(parameters);
}

async function fetchSources({ capabilities, timeout, city, query }) {
  const response = await requestWithRetry({
    capabilities,
    request: {
      method: "GET",
      url: `${STREAM_API_ORIGIN}/${city}/sources${query}`,
      scope: "api",
      response_type: "text",
      headers: movyHeaders({ Accept: "text/plain,*/*" }),
    },
    timeoutMilliseconds: timeout,
  });
  if (!response || response.ok !== true) {
    const status = Number(response && response.status) || 0;
    if (status === 401) {
      // 401 STREAMCRYPTO_SEED_INVALID: the backend rejected the seed itself (requester/rate-bound,
      // or stale). The seed is shared by every city, so flag it so the caller refreshes the seed and
      // retries rather than pointlessly walking the remaining cities on the same dead seed.
      const seedError = new Error("sources_http_401_seed_invalid");
      seedError.seedInvalid = true;
      throw seedError;
    }
    // 500 with a JSON error body is the server's "no streams here" — treat as a skip, not a hard fail.
    throw new Error(`sources_http_${status}`);
  }
  const body = String(response.body || "").trim();
  if (!body || body.charAt(0) === "{") {
    throw new Error("no_sources_for_city"); // plain-JSON error body = no streams
  }
  return body;
}

function movyHeaders(extra) {
  return { Referer: `${MOVY_ORIGIN}/`, Origin: MOVY_ORIGIN, "User-Agent": userAgent(), ...extra };
}

// --- Step 5: the "mvm1" seal (pure-JS stream cipher) ----------------------------------------------
// Faithful port of movy.sx chunk 8311. 32-bit unsigned arithmetic throughout.

function u32(value) {
  return value >>> 0;
}

function imul32(a, b) {
  return Math.imul(a >>> 0, b >>> 0) >>> 0;
}

// o(e): murmur-style finalizer/avalanche.
function finalize(value) {
  let e = value >>> 0;
  e ^= e >>> 16;
  e = imul32(e, 0x85ebca6b);
  e ^= e >>> 13;
  e = imul32(e, 0xc2b2ae35);
  e ^= e >>> 16;
  return e >>> 0;
}

// u(e,a): rotate-left by a (mod 32).
function rotl(value, amount) {
  const a = amount & 31;
  const e = value >>> 0;
  return a === 0 ? e : (((e << a) | (e >>> (32 - a))) >>> 0);
}

// Builds the PRNG state. The seed-length and r(e) branches in the original both resolve to a single
// path (products of consecutive integers are always even), so this is the 61-slot sparse-array branch.
function buildState(seedString, mediaId) {
  const state = Object.create(null); // index -> value; a missing index is a "hole" (significant below)
  let fnv = 0x811c9dc5;
  for (let i = 0; i < seedString.length; i += 1) {
    fnv = imul32(fnv ^ seedString.charCodeAt(i), 0x1000193);
  }
  let n = finalize((finalize(fnv) ^ finalize((u32(mediaId) ^ 0x9e3779b9) >>> 0)) >>> 0);
  for (let e = 0; e < 8; e += 1) {
    // r(e) === ((e*(e+1))&1)===0 is always true, so this branch always runs.
    const idx = n % 61;
    n = rotl((n + 0x9e3779b9) >>> 0, 7 + (7 & e));
    state[idx] = (n ^ finalize(n)) >>> 0;
    n = finalize((n + idx) >>> 0);
  }
  return { S: state, acc: finalize((0xa5a5a5a5 ^ n) >>> 0) };
}

// Advances the state once, returning a 32-bit word. `counter` is the per-word index.
function nextWord(state, counter) {
  const n = state.S;
  const l = state.acc;
  const dmod = l % 61;
  const present = dmod in n ? 1 : 0;
  const i = (0 - present) >>> 0; // 0 or 0xFFFFFFFF
  const rr = (dmod in n ? n[dmod] : 0) >>> 0;
  const c = imul32(0x9e3779b9, (counter + 1) >>> 0);
  const t = l >>> 0;
  const s = (rr ^ c) >>> 0;
  let b = (((t ^ s) >>> 0) | ((t & s & i) >>> 0)) >>> 0;
  b = (rotl((b + l) >>> 0, 31 & dmod) ^ rotl(l, 31 & imul32(dmod, 7))) >>> 0;
  const next = finalize((b + 0x9e3779b9) >>> 0);
  n[dmod] = next >>> 0;
  state.acc = next;
  return next >>> 0;
}

function keystream(seedString, mediaId, length) {
  const state = buildState(seedString, mediaId);
  const out = new Uint8Array(length);
  let index = 0;
  let counter = 0;
  while (index < length) {
    const word = nextWord(state, counter);
    counter += 1;
    out[index] = word & 0xff;
    index += 1;
    if (index < length) { out[index] = (word >>> 8) & 0xff; index += 1; }
    if (index < length) { out[index] = (word >>> 16) & 0xff; index += 1; }
    if (index < length) { out[index] = (word >>> 24) & 0xff; index += 1; }
  }
  return out;
}

function decryptSources(base64UrlPayload, seed, tmdbId) {
  const bytes = base64UrlToBytes(base64UrlPayload);
  if (bytes.length < 4) throw new Error("payload too short");
  const ks = keystream(String(seed), Number(tmdbId) >>> 0, bytes.length);
  for (let i = 0; i < bytes.length; i += 1) bytes[i] ^= ks[i];
  if (bytes[0] !== 109 || bytes[1] !== 118 || bytes[2] !== 109 || bytes[3] !== 49) {
    throw new Error("bad magic (expected mvm1)");
  }
  const json = new TextDecoder("utf-8").decode(bytes.subarray(4));
  const parsed = JSON.parse(json);
  if (!parsed || typeof parsed !== "object") throw new Error("decoded payload is not an object");
  return parsed;
}

// --- Stream assembly ------------------------------------------------------------------------------

function buildStreams(collected, reference, purpose) {
  const entries = [];
  const seenUrls = new Set();
  collected.forEach(({ city, decoded }) => {
    const subtitles = collectSubtitles(decoded.subtitles);
    const add = (url, type, quality) => {
      const mediaUrl = validMediaUrl(url);
      if (!mediaUrl || seenUrls.has(mediaUrl)) return;
      seenUrls.add(mediaUrl);
      entries.push({ url: mediaUrl, type, quality, city, subtitles });
    };
    if (typeof decoded.playlist === "string") add(decoded.playlist, "hls", "Auto");
    const sources = Array.isArray(decoded.sources) ? decoded.sources : [];
    orderedSources(sources).forEach((source) => {
      const url = source && (source.url || source.file);
      const type = /\.m3u8(\?|#|$)/i.test(String(url)) ? "hls" : "mp4";
      add(url, type, qualityLabel(source && source.quality));
    });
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
    id: `movy-${reference.tmdbId}-${entry.city}-${entry.type}-${entry.quality}-${index}`,
    url: entry.url,
    type: entry.type,
    quality: entry.quality,
    server: entry.city,
    media_host: hostnameOf(entry.url),
    bitrate: null,
    codecs: [],
    duration_seconds: null,
    subtitles: entry.subtitles,
    headers: mediaHeaders(),
    downloadable: true,
  }));
}

function orderedSources(sources) {
  return sources.slice().sort((left, right) => qualityHeight(right && right.quality) - qualityHeight(left && left.quality));
}

function qualityHeight(quality) {
  const match = String(quality || "").match(/(\d{3,4})\s*p/i);
  return match ? Number(match[1]) : 0;
}

function qualityLabel(quality) {
  const text = String(quality || "").trim();
  if (!text) return "Auto";
  const match = text.match(/(\d{3,4})\s*p/i);
  return match ? `${match[1]}P` : text;
}

function collectSubtitles(subtitles) {
  if (!Array.isArray(subtitles)) return [];
  const result = [];
  const seen = new Set();
  subtitles.forEach((subtitle) => {
    if (!subtitle || typeof subtitle !== "object") return;
    const url = validMediaUrl(subtitle.url || subtitle.file);
    if (!url || seen.has(url)) return;
    seen.add(url);
    const language = stringOrNull(subtitle.language) || stringOrNull(subtitle.lang) || "";
    result.push({
      url,
      language,
      label: language || "Subtitle",
      format: guessSubtitleFormat(url),
      default: language.toLowerCase().indexOf("en") === 0,
    });
  });
  return result;
}

function mediaHeaders() {
  return { Referer: `${MOVY_ORIGIN}/`, "User-Agent": userAgent() };
}

// --- Reference parsing ----------------------------------------------------------------------------

function parseReference(value) {
  let raw = String(value == null ? "" : value).trim();
  if (!raw) return null;
  const prefixMatch = raw.match(/^movy[:/]+(.+)$/i);
  if (prefixMatch) raw = prefixMatch[1].trim();
  const match = raw.match(/^(movie|tv|show|series)[\/-](\d+)$/i);
  if (!match) return null;
  const kind = match[1].toLowerCase();
  return { raw, type: kind === "movie" ? "movie" : "tv", tmdbId: match[2] };
}

// Prefer the structured self-host identity (input.new_ref = {type, tmdb}) over the legacy input.ref
// string; fall back to input.ref / input.detailPath (via parseReference) when new_ref is absent or
// unusable. Returns the same shape parseReference produces so downstream code is unchanged.
function resolveMovyIdentity(input) {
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

// --- HTTP plumbing --------------------------------------------------------------------------------

async function getText({ capabilities, timeout, url, referer }) {
  const response = await requestWithRetry({
    capabilities,
    request: {
      method: "GET",
      url,
      scope: "api",
      response_type: "text",
      headers: { Referer: referer || `${MOVY_ORIGIN}/`, "User-Agent": userAgent(), Accept: "text/html,application/json,*/*" },
    },
    timeoutMilliseconds: timeout,
  });
  if (!response || response.ok !== true) {
    throw new Error(`request failed: HTTP ${Number(response && response.status) || 0}`);
  }
  return String(response.body || "");
}

async function requestWithRetry({ capabilities, request, timeoutMilliseconds }) {
  let lastError = null;
  for (let attemptNumber = 1; attemptNumber <= API_REQUEST_ATTEMPT_COUNT; attemptNumber += 1) {
    try {
      return await withTimeout(
        capabilities.request({ ...request, timeout_milliseconds: timeoutMilliseconds }),
        timeoutMilliseconds,
      );
    } catch (error) {
      lastError = error;
      if (attemptNumber < API_REQUEST_ATTEMPT_COUNT) {
        await wait(capabilities, API_REQUEST_RETRY_DELAY_MILLISECONDS);
      }
    }
  }
  throw lastError || new Error("request_failed");
}

function wait(capabilities, milliseconds) {
  return capabilities && typeof capabilities.wait === "function"
    ? capabilities.wait(milliseconds)
    : new Promise((resolve) => setTimeout(resolve, milliseconds));
}

function withTimeout(promise, milliseconds) {
  let timeoutIdentifier;
  const timeout = new Promise((_, reject) => {
    timeoutIdentifier = setTimeout(() => reject(new Error("server_timeout")), milliseconds);
  });
  return Promise.race([promise, timeout]).finally(() => clearTimeout(timeoutIdentifier));
}

// --- value helpers --------------------------------------------------------------------------------

function base64UrlToBytes(value) {
  let normalized = String(value).replace(/-/g, "+").replace(/_/g, "/").replace(/[^A-Za-z0-9+/]/g, "");
  const padding = normalized.length % 4;
  if (padding) normalized += "====".slice(padding);
  const binary = atob(normalized);
  const bytes = new Uint8Array(binary.length);
  for (let i = 0; i < binary.length; i += 1) bytes[i] = binary.charCodeAt(i) & 0xff;
  return bytes;
}

function queryString(parameters) {
  const query = parameters
    .map(([name, value]) => `${encodeURIComponent(name)}=${encodeURIComponent(String(value == null ? "" : value))}`)
    .join("&");
  return query ? `?${query}` : "";
}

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

function yearFromDate(value) {
  const match = String(value || "").match(/^(\d{4})/);
  return match ? match[1] : "";
}

function userAgent() {
  return typeof navigator === "undefined" || !navigator.userAgent ? DEFAULT_USER_AGENT : String(navigator.userAgent);
}

function stringOrNull(value) {
  if (typeof value === "number" && Number.isFinite(value)) return String(value);
  const text = typeof value === "string" ? value.trim() : "";
  return text ? text : null;
}

function positiveIntegerOrNull(value) {
  const numberValue = Number(value);
  return Number.isInteger(numberValue) && numberValue > 0 ? numberValue : null;
}

function boundedText(value, maximumLength) {
  return typeof value === "string" ? value.trim().slice(0, maximumLength) : "";
}

function configuredRequestTimeout(capabilities) {
  return (
    positiveIntegerOrNull(capabilities && capabilities.serverRequestTimeoutMilliseconds) ||
    SERVER_REQUEST_TIMEOUT_MILLISECONDS
  );
}

// --- constants ------------------------------------------------------------------------------------

const MOVY_ORIGIN = "https://www.movy.sx";
const STREAM_API_ORIGIN = "https://api.wecollege.net";
// City "servers" — availability differs per title, so iterate. English first, then regional.
const CITIES = [
  "miami", "boise", "vegas", "reno", "oakland", "seattle", "phoenix", "atlanta", "portland", "austin",
  "dallas", "tampa", "orlando", "munich", "berlin", "paris", "delhi", "cancun",
];
const DEFAULT_USER_AGENT =
  "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
const MAXIMUM_TITLE_LENGTH = 256;
const SERVER_REQUEST_TIMEOUT_MILLISECONDS = 15_000;
const API_REQUEST_ATTEMPT_COUNT = 2;
const API_REQUEST_RETRY_DELAY_MILLISECONDS = 250;
// How many seeds to try: the first, plus one refresh when the backend rejects a seed with 401.
const SEED_ATTEMPT_COUNT = 2;
