/* CineCat drives cinecat.eu's own client-side scraper engine inside an isolated website browser.
 * cinecat.eu is a SvelteKit app whose bundle is re-minified on every deploy (chunk hashes and export
 * letters rotate), so this resolver discovers the engine by SHAPE rather than by fixed paths/names:
 *   1. breadth-first walk the /_app/immutable module graph from the page's entry scripts,
 *   2. find the chunk that defines the provider factory (fingerprint: window.__PSTREAM_DESKTOP__ +
 *      a getProviders() export) and import it,
 *   3. duck-type the zero-argument factory that returns {runAll, runSourceScraper, listSources, ...},
 *   4. build a movie-web ScrapeMedia object straight from TMDB and run the scrapers in-page.
 * Nothing here is pinned to a bundle hash or source list, so it survives the site's routine rebuilds.
 */
globalThis.resolverPlugin = {
  id: "cinecat",
  version: "1.2.0",
  minimumBridgeApiVersion: 14,

  listServers(input) {
    const reference = resolveCinecatIdentity(input);
    if (!reference) throw new Error("CineCat input must be movie/<tmdbId> or tv/<tmdbId>");
    episodeNumbers(input, reference);
    return {
      provider: "cinecat",
      servers: availableSources(reference).map((source) => ({ id: source.id, display_name: source.name })),
    };
  },

  async resolve(input, capabilities) {
    const startedAt = Date.now();
    const reference = resolveCinecatIdentity(input);
    if (!reference) throw new Error("CineCat input must be movie/<tmdbId> or tv/<tmdbId>");
    const episode = episodeNumbers(input, reference);
    const selectedServer = String(input && input.selected_server || "").trim().toLowerCase();
    const sources = availableSources(reference);
    if (selectedServer && !sources.some((source) => source.id === selectedServer)) {
      throw new Error(`CineCat source is unavailable: ${selectedServer}`);
    }
    if (!capabilities || typeof capabilities.prepareBrowserSession !== "function") {
      throw new Error("CineCat website browser capability is unavailable");
    }

    const browserInput = {
      type: reference.scrapeType,
      tmdbId: reference.tmdbId,
      season: episode.season,
      episode: episode.episode,
      selectedServer,
      tmdbKey: CINECAT_TMDB_READ_KEY,
    };
    let resolution;
    await capabilities.prepareBrowserSession({
      url: CINECAT_ORIGIN + "/",
      allowed_origins: [CINECAT_ORIGIN],
      timeout_milliseconds: CINECAT_BROWSER_TIMEOUT_MILLISECONDS,
    }, async (browser) => {
      await browser.waitForFunction(
        "Boolean(document.querySelector('script[src*=\"/_app/immutable/\"], link[rel=\"modulepreload\"][href*=\"/_app/immutable/\"]'))",
        { timeout_milliseconds: CINECAT_PAGE_TIMEOUT_MILLISECONDS },
      );
      await browser.evaluate(browserStartExpression(browserInput));
      await browser.waitForFunction("Boolean(window.__cinecatResolverResult?.done)", {
        timeout_milliseconds: CINECAT_SCRAPE_TIMEOUT_MILLISECONDS,
        poll_milliseconds: 200,
      });
      resolution = await browser.evaluate("window.__cinecatResolverResult");
    });

    if (!resolution || resolution.error) {
      throw new Error(`CineCat source failed: ${resolution && resolution.error || "unknown error"}`);
    }
    if (!resolution.stream) throw new Error("CineCat found no playable stream");
    const serverId = stringOrNull(resolution.sourceId) || "cinecat";
    const purpose = input && input.purpose === "download" ? "download" : "playback";
    const streams = buildStreams([{ source: serverId, streams: [resolution.stream] }], reference, purpose);
    if (streams.length === 0) throw new Error("CineCat returned an invalid stream");
    const logs = [`cinecat:source ${serverId}`, `cinecat:streams ${streams.length}`];
    logs.forEach((line) => capabilities.log?.(line));
    return {
      provider: "cinecat",
      plugin: { id: "cinecat", version: globalThis.resolverPlugin.version },
      title: "",
      mode: "cinecat_tmdb",
      durationMs: Math.max(0, Date.now() - startedAt),
      streams,
      logs,
      raw: {
        input: { reference: reference.raw, type: reference.scrapeType, tmdb_id: reference.tmdbId, ...episode },
        sources: [{ source: serverId, ok: true, stream_count: 1 }],
      },
    };
  },
};

function availableSources(reference) {
  return CINECAT_SOURCES.filter((source) => reference.scrapeType === "movie" || source.shows);
}

function episodeNumbers(input, reference) {
  if (reference.scrapeType === "movie") return {};
  const season = positiveIntegerOrNull(input && input.season);
  const episode = positiveIntegerOrNull(input && input.episode);
  if (!season || !episode) throw new Error("CineCat television input requires a season and episode");
  return { season, episode };
}

function browserStartExpression(input) {
  // String concatenation (not a template literal) so the injected function source is embedded verbatim.
  return "(function(){" +
    "window.__cinecatResolverResult = { done: false };" +
    "Promise.resolve().then(function(){ return (" + cinecatInPageMain.toString() + ")(" + JSON.stringify(input) + "); })" +
    ".then(function(result){ window.__cinecatResolverResult = { done: true, sourceId: result.sourceId, stream: result.stream }; })" +
    ".catch(function(error){ window.__cinecatResolverResult = { done: true, error: String(error && error.message || error).slice(0, 300) }; });" +
    "return true;" +
  "})()";
}

// Runs inside the cinecat.eu page. Self-contained: it captures no closure variables (it is injected via
// Function.prototype.toString), so everything it needs arrives in `input` or is a page global.
async function cinecatInPageMain(input) {
  // Defuse cinecat.eu's /devtools-guard.js (nginx-injected first in <head>). It probes for an attached
  // console by logging an Error and watching whether its `.stack` getter is read -- Chromium only
  // serialises a logged Error while devtools or a debugger is attached. Our resolver WebView installs a
  // WebChromeClient.onConsoleMessage bridge (it forwards page console to logcat), which ALSO makes
  // Chromium serialise the logged Error, so the guard permanently believes devtools is open: every ~1.2s
  // it covers the page and pauses media, which stalls (and on a slow load outright blocks) the in-page
  // scraper until the resolver times out. Making console.debug a no-op stops the probe's Error from being
  // serialised, so its `.stack` getter never fires and consoleProbe() stays false; the guard's other
  // probe is a `debugger` statement that is a no-op without a real debugger, so after two clean ticks the
  // guard removes its cover and resumes media. This targets the detection mechanism, so it is independent
  // of the guard's hard-coded escape-hatch token and survives that token being rotated.
  try { if (typeof console !== "undefined" && console) console.debug = function () {}; } catch (_) { /* ignore */ }

  const FINGERPRINT = /__PSTREAM_DESKTOP__/;
  const FACTORY_HINT = /getProviders/;
  const maxModuleFetches = 500; // inlined: this function is injected via toString() and captures no closure vars

  // 1. Enumerate the module graph breadth-first from the page's entry/preload scripts.
  const seen = new Set();
  const queue = [];
  const enqueue = (raw, base) => {
    try {
      const url = new URL(raw, base || location.href).href;
      if (url.indexOf("/_app/immutable/") !== -1 && url.slice(-3) === ".js" && !seen.has(url)) {
        seen.add(url);
        queue.push(url);
      }
    } catch (_) { /* skip unparseable refs */ }
  };
  document.querySelectorAll('script[src], link[rel="modulepreload"][href], link[rel="preload"][href]')
    .forEach((element) => enqueue(element.getAttribute("src") || element.getAttribute("href")));
  (performance.getEntriesByType("resource") || []).forEach((entry) => enqueue(entry.name));
  document.querySelectorAll("script:not([src])").forEach((element) => {
    (String(element.textContent || "").match(/\/_app\/immutable\/[A-Za-z0-9_/.-]+\.js/g) || []).forEach((m) => enqueue(m));
  });

  const primaryCandidates = [];
  const otherCandidates = [];
  let fetched = 0;
  while (queue.length && fetched < maxModuleFetches) {
    const batch = queue.splice(0, 24);
    await Promise.all(batch.map(async (url) => {
      fetched++;
      let text;
      try { text = await (await fetch(url)).text(); } catch (_) { return; }
      if (FINGERPRINT.test(text)) (FACTORY_HINT.test(text) ? primaryCandidates : otherCandidates).push(url);
      (text.match(/\/_app\/immutable\/[A-Za-z0-9_/.-]+\.js/g) || []).forEach((m) => enqueue(m, url));
      (text.match(/\.{1,2}\/[A-Za-z0-9_/.-]+\.js/g) || []).forEach((m) => enqueue(m, url));
    }));
  }
  const candidates = primaryCandidates.concat(otherCandidates);
  if (candidates.length === 0) throw new Error("CineCat provider bundle was not found");

  // 2. Import candidates and duck-type the zero-argument factory that returns the provider controls.
  const looksLikeControls = (value) =>
    value && typeof value.runAll === "function" && typeof value.runSourceScraper === "function" &&
    typeof value.listSources === "function";
  let controls = null;
  for (const url of candidates) {
    let moduleNamespace;
    try { moduleNamespace = await import(url); } catch (_) { continue; }
    for (const key of Object.keys(moduleNamespace)) {
      const maybeFactory = moduleNamespace[key];
      if (typeof maybeFactory !== "function") continue;
      try {
        const made = maybeFactory();
        if (looksLikeControls(made)) { controls = made; break; }
      } catch (_) { /* not the factory */ }
    }
    if (controls) break;
  }
  if (!controls) throw new Error("CineCat provider interface was not found");

  if (input.selectedServer) {
    const live = controls.listSources().map((source) => String(source.id));
    if (live.indexOf(input.selectedServer) === -1) {
      throw new Error("CineCat source is unavailable: " + input.selectedServer);
    }
  }

  // 3. Build the movie-web ScrapeMedia object directly from TMDB.
  const tmdbKey = (window.__CONFIG__ && window.__CONFIG__.VITE_TMDB_READ_API_KEY) || input.tmdbKey;
  const tmdb = async (path) => {
    const separator = path.indexOf("?") === -1 ? "?" : "&";
    const response = await fetch("https://api.themoviedb.org/3" + path + separator + "api_key=" + encodeURIComponent(tmdbKey));
    if (!response.ok) throw new Error("CineCat metadata lookup failed (" + response.status + ")");
    return response.json();
  };
  const releaseYearOf = (value) => Number(String(value || "").slice(0, 4)) || undefined;
  let media;
  if (input.type === "movie") {
    const details = await tmdb("/movie/" + input.tmdbId + "?append_to_response=external_ids");
    media = {
      type: "movie",
      title: details.original_title || details.title,
      releaseYear: releaseYearOf(details.release_date),
      tmdbId: String(input.tmdbId),
      imdbId: (details.external_ids && details.external_ids.imdb_id) || details.imdb_id || undefined,
    };
  } else {
    const details = await tmdb("/tv/" + input.tmdbId + "?append_to_response=external_ids");
    const season = (details.seasons || []).find((entry) => entry.season_number === input.season);
    if (!season) throw new Error("CineCat season is unavailable");
    const seasonDetails = await tmdb("/tv/" + input.tmdbId + "/season/" + input.season);
    const episode = (seasonDetails.episodes || []).find((entry) => entry.episode_number === input.episode);
    if (!episode) throw new Error("CineCat episode is unavailable");
    media = {
      type: "show",
      title: details.original_name || details.name,
      releaseYear: releaseYearOf(details.first_air_date),
      tmdbId: String(input.tmdbId),
      imdbId: (details.external_ids && details.external_ids.imdb_id) || undefined,
      season: { number: input.season, tmdbId: String(season.id) },
      episode: { number: input.episode, tmdbId: String(episode.id) },
    };
  }

  // 4. Scrape: a specific server if the user picked one, otherwise let the engine race every source.
  let sourceId;
  let stream;
  if (input.selectedServer) {
    const scraped = await controls.runSourceScraper({ id: input.selectedServer, media });
    sourceId = input.selectedServer;
    stream = scraped && scraped.stream && scraped.stream[0];
    if (!stream && scraped && Array.isArray(scraped.embeds)) {
      for (const embed of scraped.embeds) {
        try {
          const embedResult = await controls.runEmbedScraper({ id: embed.embedId, url: embed.url });
          stream = embedResult && embedResult.stream && embedResult.stream[0];
          if (stream) break;
        } catch (_) { /* try the next embed */ }
      }
    }
  } else {
    const result = await controls.runAll({ media });
    sourceId = result && result.sourceId;
    stream = result && result.stream;
  }
  if (!stream) throw new Error("CineCat found no playable stream");
  return { sourceId: sourceId || "cinecat", stream };
}

// --- Stream assembly ------------------------------------------------------------------------------

function buildStreams(okResults, reference, purpose) {
  const entries = [];
  const seenUrls = new Set();
  okResults.forEach((result) => {
    const source = stringOrNull(result.source) || "cinecat";
    result.streams.forEach((stream, streamIndex) => {
      if (!stream || typeof stream !== "object") return;
      const headers = mediaHeaders(stream.headers);
      const subtitles = collectSubtitles(stream.captions);
      const flags = Array.isArray(stream.flags) ? stream.flags.map((flag) => String(flag).toLowerCase()) : [];
      const ipLocked = flags.indexOf("ip-locked") !== -1;
      const corsRestricted = flags.indexOf("cors-allowed") === -1 && flags.length > 0;

      const add = (url, type, quality) => {
        const mediaUrl = validMediaUrl(url);
        if (!mediaUrl || seenUrls.has(mediaUrl)) return;
        seenUrls.add(mediaUrl);
        entries.push({ url: mediaUrl, type, quality, source, headers, subtitles, flags, ipLocked, corsRestricted });
      };

      const type = String(stream.type || "").toLowerCase();
      if (type === "hls" && stream.playlist) {
        add(stream.playlist, "hls", "Auto");
      } else if (type === "file" && stream.qualities && typeof stream.qualities === "object") {
        orderedQualityKeys(stream.qualities).forEach((key) => {
          const entry = stream.qualities[key];
          add(entry && (entry.url || entry.file), "mp4", key === "unknown" ? "Auto" : `${key}P`);
        });
      } else if (stream.playlist) {
        add(stream.playlist, "hls", "Auto");
      } else if (stream.url) {
        add(stream.url, type === "hls" ? "hls" : "mp4", "Auto");
      }
    });
  });

  // Ordering: prefer adaptive HLS over progressive MP4, and demote FebBox/hakunaymatata hosts (which
  // 429-rate-limit under load — see on-device test) below other hosts of the same type. Stable within
  // a tier, so server rank + quality-descending order is otherwise preserved.
  const tierOf = (entry) => {
    // Download prefers progressive MP4 (simpler, avoids HLS-variant quirks); playback prefers HLS.
    const typeScore = purpose === "download" ? (entry.type === "hls" ? 1 : 0) : (entry.type === "hls" ? 0 : 1);
    const hostPenalty = DEMOTED_MEDIA_HOST_PATTERN.test(hostnameOf(entry.url)) ? 1 : 0;
    return typeScore * 2 + hostPenalty;
  };
  const ordered = entries
    .map((entry, index) => ({ entry, index, tier: tierOf(entry) }))
    .sort((left, right) => left.tier - right.tier || left.index - right.index)
    .map((item) => item.entry);

  return ordered.map((entry, index) => ({
    id: `cinecat-${reference.tmdbId}-${entry.source}-${entry.type}-${entry.quality}-${index}`,
    url: entry.url,
    type: entry.type,
    quality: entry.quality,
    server: entry.source,
    media_host: hostnameOf(entry.url),
    bitrate: null,
    codecs: [],
    duration_seconds: null,
    subtitles: entry.subtitles,
    headers: entry.headers,
    flags: entry.flags,
    ip_locked: entry.ipLocked,
    cors_restricted: entry.corsRestricted,
    downloadable: !entry.ipLocked,
  }));
}

// Numeric resolutions descending, then any non-numeric keys (e.g. "unknown") last.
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
      needs_proxy: caption.hasCorsRestrictions === true,
    });
  });
  return subtitles;
}

function mediaHeaders(headers) {
  const result = {
    "User-Agent": userAgent(),
    Referer: CINECAT_ORIGIN + "/",
    Origin: CINECAT_ORIGIN,
  };
  if (headers && typeof headers === "object") {
    // movie-web uses lowercase header keys; normalize the common ones a player expects.
    const referer = headers.referer || headers.Referer;
    const origin = headers.origin || headers.Origin;
    const ua = headers["user-agent"] || headers["User-Agent"];
    if (typeof referer === "string" && referer) result.Referer = referer;
    if (typeof origin === "string" && origin) result.Origin = origin;
    if (typeof ua === "string" && ua) result["User-Agent"] = ua;
  }
  return result;
}

function guessSubtitleFormat(url) {
  if (/\.vtt(\?|$)/i.test(url)) return "vtt";
  if (/\.srt(\?|$)/i.test(url)) return "srt";
  if (/\.ass(\?|$)/i.test(url)) return "ass";
  return "vtt";
}

// --- Reference parsing ----------------------------------------------------------------------------

function parseReference(value) {
  let raw = String(value == null ? "" : value).trim();
  if (!raw) return null;
  const prefixMatch = raw.match(/^cinecat[:/]+(.+)$/i);
  if (prefixMatch) raw = prefixMatch[1].trim();

  // Accepts movie/550, tv/1396, movie-550, series-1396, show/1396 (case-insensitive).
  const match = raw.match(/^(movie|tv|show|series)[\/-](\d+)$/i);
  if (!match) return null;
  const kind = match[1].toLowerCase();
  return {
    raw,
    scrapeType: kind === "movie" ? "movie" : "show",
    tmdbId: match[2],
  };
}

// Prefer the structured self-host identity (input.new_ref = {type, tmdb}) over the legacy input.ref
// string; fall back to input.ref / input.detailPath (via parseReference) when new_ref is absent or
// unusable. Returns the same shape parseReference produces so downstream code is unchanged.
function resolveCinecatIdentity(input) {
  const identity = input && input.new_ref;
  if (identity && typeof identity === "object" && !Array.isArray(identity)) {
    const type = String(identity.type || "");
    const tmdb = String(identity.tmdb == null ? "" : identity.tmdb);
    if ((type === "movie" || type === "tv") && /^\d+$/.test(tmdb)) {
      return { raw: `${type}/${tmdb}`, scrapeType: type === "movie" ? "movie" : "show", tmdbId: tmdb };
    }
  }
  return parseReference(input && (input.ref != null ? input.ref : input.detailPath));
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

function userAgent() {
  return typeof navigator === "undefined" || !navigator.userAgent
    ? DEFAULT_USER_AGENT
    : String(navigator.userAgent);
}

function stringOrNull(value) {
  const text = typeof value === "string" ? value.trim() : "";
  return text ? text : null;
}

function positiveIntegerOrNull(value) {
  const numberValue = Number(value);
  return Number.isInteger(numberValue) && numberValue > 0 ? numberValue : null;
}

// --- constants ------------------------------------------------------------------------------------

const CINECAT_ORIGIN = "https://cinecat.eu";
const CINECAT_BROWSER_TIMEOUT_MILLISECONDS = 90_000;
const CINECAT_PAGE_TIMEOUT_MILLISECONDS = 25_000;
const CINECAT_SCRAPE_TIMEOUT_MILLISECONDS = 70_000;
// cinecat.eu ships its TMDB v3 read key in /config.js (VITE_TMDB_READ_API_KEY); this is the build
// default used when the runtime config does not override it. Read with ?api_key= (v3 key, not a bearer).
const CINECAT_TMDB_READ_KEY = "1865f43a0549ca50d341dd9ab8b29f49";
const DEMOTED_MEDIA_HOST_PATTERN = /hakunaymatata/i;
const DEFAULT_USER_AGENT =
  "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
// Server-picker labels only (the default playback path races every source and does not read this list).
// cinecat.eu's source roster changes between deploys; verified against the live engine on 2026-10-30.
const CINECAT_SOURCES = [
  { id: "aphrodite", name: "Aphrodite 🌹", shows: true },
  { id: "zcdn", name: "ZCDN", shows: true },
  { id: "lul", name: "Lumen", shows: true },
  { id: "wecollege", name: "Vortex", shows: true },
  { id: "movish", name: "Quasar", shows: true },
  { id: "multiembed", name: "Nimbus", shows: true },
];
