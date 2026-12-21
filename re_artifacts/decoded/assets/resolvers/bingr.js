/* Bingr resolver plugin. Network and quality capabilities are provided by Android. */

// Prefer the structured self-host identity (input.new_ref = {type, tmdb}) over the legacy input.ref
// string; fall back to parsing input.ref when new_ref is absent/unusable. Exposed as resolveIdentity
// for unit testing. (Bingr identifies titles by TMDB id for movie/tv and by TMDB id for anime too.)
function resolveBingrIdentity(input) {
  const identity = input && input.new_ref;
  if (identity && typeof identity === "object" && !Array.isArray(identity)) {
    const type = String(identity.type || "");
    const tmdb = String(identity.tmdb == null ? "" : identity.tmdb);
    if ((type === "movie" || type === "tv" || type === "anime") && /^\d+$/.test(tmdb)) {
      return { mediaType: type, mediaIdentifier: tmdb };
    }
  }
  const reference = String((input && input.ref) || "").trim();
  const referenceMatch = reference.match(/^(movie|tv|anime)\/(\d+)$/);
  if (!referenceMatch) {
    throw new Error("Bingr input must be movie/{id}, tv/{id} or anime/{id}");
  }
  return { mediaType: referenceMatch[1], mediaIdentifier: referenceMatch[2] };
}

// Non-throwing anime check used where the full identity is not needed (server-order selection).
function bingrInputIsAnime(input) {
  const identity = input && input.new_ref;
  if (identity && typeof identity === "object" && String(identity.type || "") === "anime") {
    return true;
  }
  return String((input && input.ref) || "").trim().startsWith("anime/");
}

// Neutralise a console-probe devtools guard before the in-page scraper runs. bingr.js drives bingr.one
// inside the resolver WebView (browser session), so a guard the site may nginx-inject (same shape as
// cinecat.eu's /devtools-guard.js -- see cinecat.js) runs alongside the scraper. That guard probes for an
// attached console by logging an Error and watching whether its `.stack` getter is read; the resolver
// WebView forwards page console to logcat, which makes the renderer serialise the logged Error, so the
// guard permanently believes devtools are open, every ~1.2s covers the page and `video.pause()`s, and the
// scraper stalls to a timeout. The guard reads `.stack` via `console.debug(probe)`, so making
// console.debug a no-op keeps its probe false; its other probe is a `debugger` statement that is a no-op
// without a real debugger. This targets the detection mechanism, so it is independent of the guard's
// hard-coded escape-hatch token and survives that token being rotated. Self-contained (captures no closure
// vars) so it can be injected into the page verbatim via toString(); exposed as a named function so it is
// unit-testable. Harmless on a page with no such guard.
function defuseBingrConsoleProbe() {
  try { if (typeof console !== "undefined" && console) console.debug = function () {}; } catch (_) { /* ignore */ }
}

globalThis.resolverPlugin = {
  id: "bingr",
  version: "1.1.1",
  minimumBridgeApiVersion: 14,
  resolveIdentity: resolveBingrIdentity,

  listServers: withResolverExecutionTimeout(async (input) => {
    return {
      provider: "bingr",
      servers: bingrInputIsAnime(input)
        ? BINGR_ANIME_SERVER_ORDER.map((identifier) => ({ id: identifier, display_name: identifier.toUpperCase() }))
        : bingrWebsiteServers(input).map(([identifier, displayName]) => ({ id: identifier, display_name: displayName })),
    };
  }),

  resolve: withResolverExecutionTimeout(async function resolveBingr(input, capabilities) {
    const identity = resolveBingrIdentity(input);
    const requestedServer = String(input.selected_server || "").trim().toLowerCase();
    const selectsLegacyServer = BINGR_PLAYBACK_SERVER_ORDER.includes(requestedServer);
    if (identity.mediaType !== "anime" && !selectsLegacyServer && !capabilities.websiteBrowser &&
        typeof capabilities.prepareBrowserSession === "function") {
      const season = positiveIntegerOrNull(input.season);
      const episode = positiveIntegerOrNull(input.episode);
      if (identity.mediaType === "tv" && (!season || !episode)) {
        throw new Error("Bingr television input requires season and episode");
      }
      if (requestedServer && !bingrWebsiteServers(input).some(([identifier]) => identifier === requestedServer)) {
        throw new Error(`Bingr server is unavailable: ${requestedServer}`);
      }
      const pageUrl = `${BINGR_SITE_ORIGIN}/watch/${identity.mediaType}/${identity.mediaIdentifier}` +
        (identity.mediaType === "tv" ? `/${season}/${episode}` : "");
      const browserStartedAt = Date.now();
      let result;
      await capabilities.prepareBrowserSession({
        url: pageUrl,
        allowed_origins: [BINGR_SITE_ORIGIN],
        timeout_milliseconds: RESOLVER_EXECUTION_TIMEOUT_MILLISECONDS - 1000,
      }, async (browser) => {
        await browser.evaluate(`(${defuseBingrConsoleProbe.toString()})()`);
        await browser.waitForFunction(`Boolean((${readBingrWebsiteState.toString()})())`, {
          timeout_milliseconds: 25_000,
        });
        const state = await browser.evaluate(`(${readBingrWebsiteState.toString()})()`);
        requireBingrWebsiteIdentity(state, pageUrl);
        result = await resolveBingr(input, { ...capabilities, websiteBrowser: browser, websiteState: state });
      });
      result.durationMs = Math.max(0, Date.now() - browserStartedAt);
      return result;
    }
    capabilities = { ...capabilities,
      selectedPlaybackServer: input.purpose !== "download" && Boolean(input.selected_server),
      preferredPlaybackHeight: input.purpose === "download" ? null
        : (Number(input.preferred_height) > 0 ? Number(input.preferred_height) : 360),
    };
    const startedAt = Date.now();
    const logs = [];
    const log = (message) => {
      const line = String(message);
      logs.push(line);
      capabilities.log(line);
    };
    const { mediaType, mediaIdentifier } = resolveBingrIdentity(input);
    // Canonical reference for cache keying, derived from the resolved identity (new_ref or ref).
    const reference = `${mediaType}/${mediaIdentifier}`;
    const season = Number.isInteger(input.season) && input.season > 0 ? input.season : null;
    const episode = Number.isInteger(input.episode) && input.episode > 0 ? input.episode : null;
    if (mediaType === "tv" && (season == null || episode == null)) {
      throw new Error("Bingr television input requires season and episode");
    }
    const purpose = input.purpose === "download" ? "download" : "playback";
    const expectedDurationSecondsValue = positiveNumberOrNull(
      input.expected_duration_seconds,
    );
    const requestTimeoutMilliseconds = configuredRequestTimeout(capabilities);

    log(`plugin:start version=${globalThis.resolverPlugin.version} purpose=${purpose}`);
    log(`details:start type=${mediaType}`);
    const cachedDetail = capabilities.websiteState || readBingrCache(capabilities, "metadata", reference, METADATA_CACHE_MILLISECONDS,
      (value) => value && typeof value.title === "string" && value.title.trim().length > 0);
    let detail = cachedDetail;
    if (!detail) {
      const detailResponse = await requestWithRetry({
        capabilities,
        request: {
          method: "GET",
          url: mediaType === "anime"
            ? `${BINGR_API_BASE_URL}/anime/${mediaIdentifier}`
            : `${BINGR_API_BASE_URL}/details/${mediaType}/${mediaIdentifier}`,
          headers: bingrApiHeaders(),
        },
        timeoutMilliseconds: mediaType === "anime"
          ? Math.min(requestTimeoutMilliseconds, ANIME_METADATA_TIMEOUT_MILLISECONDS)
          : requestTimeoutMilliseconds,
        attemptCount: mediaType === "anime" ? 1 : API_REQUEST_ATTEMPT_COUNT,
        deadlineMilliseconds: purpose === "playback" ? Date.now() + requestTimeoutMilliseconds : null,
      });
      if (!detailResponse.ok) {
        throw new Error(`Bingr details failed: HTTP ${detailResponse.status}`);
      }
      detail = parseJson(detailResponse.body, "Bingr details response is invalid");
      if (typeof detail?.title === "string" && detail.title.trim()) {
        writeBingrCache(capabilities, "metadata", reference, {
          title: detail.title, year: detail.year, format: detail.format, title_native: detail.title_native,
        });
      }
    } else {
      log(capabilities.websiteState ? "details:website_ready" : "details:cache_hit");
    }
    const title = String(detail && detail.title || "").trim();
    const year = String(detail && detail.year || "").trim();
    if (!title) throw new Error("Bingr details response is missing a title");
    if (mediaType === "anime" && detail.format !== "MOVIE" && episode == null) {
      throw new Error("Bingr anime input requires a positive episode");
    }
    log("details:ready");

    const selectedServer = String(input.selected_server || "").trim().toLowerCase();
    const usesSelectedServer = selectedServer.length > 0;
    const excludedServerNames = normalizedExcludedServerNames(input.excluded_servers);
    const excludedMediaHosts = normalizedExcludedMediaHosts(input.excluded_media_hosts);
    // Anime streams all live on the single streamrip.fun CDN, so a host-count target stops after the
    // first validated master and leaves the player with no fallback when that one master is briefly
    // "unavailable" upstream. For anime playback, aim for a few DISTINCT validated master candidates
    // (see eligibleValidatedCount below) so the player's existing first-frame-timeout failover has a
    // live sibling to advance to. Movie/TV keep the host-count behavior unchanged.
    const animePlaybackFallback = mediaType === "anime" && purpose === "playback";
    const targetEligibleCdnCount = animePlaybackFallback
      ? ANIME_PLAYBACK_ELIGIBLE_CANDIDATE_COUNT
      : usesSelectedServer
      ? 1
      : purpose === "playback"
      ? TARGET_PLAYBACK_ELIGIBLE_CDN_COUNT
      : purpose === "download" &&
        (excludedServerNames.size > 0 || excludedMediaHosts.size > 0)
        ? 1
        : TARGET_ELIGIBLE_CDN_COUNT;
    // For anime, progress toward the target is measured by distinct validated master candidates
    // (every stream is the same host); otherwise by distinct validated CDN hosts, as before.
    const eligibleValidatedCount = () => animePlaybackFallback
      ? validatedPlaybackCandidateIdentities.size
      : validatedEligibleMediaHosts.size;
    const configuredServerOrder = capabilities.websiteBrowser
      ? bingrWebsiteServers(input).map(([identifier]) => identifier)
      : mediaType === "anime"
      ? BINGR_ANIME_SERVER_ORDER.slice()
      : purpose === "download"
      ? BINGR_DOWNLOAD_SERVER_ORDER.slice()
      : BINGR_PLAYBACK_SERVER_ORDER.slice();
    if (usesSelectedServer && !configuredServerOrder.includes(selectedServer)) {
      throw new Error(`Bingr server is unavailable: ${selectedServer}`);
    }
    const coldStartOrder = usesSelectedServer
      ? [selectedServer]
      : configuredServerOrder.filter((server) => !excludedServerNames.has(server));
    const retryableExcludedServers = !usesSelectedServer && excludedMediaHosts.size > 0
      ? configuredServerOrder.filter((server) => excludedServerNames.has(server))
      : [];
    const usesWebsitePlaybackOrder = purpose === "playback" && mediaType !== "anime";
    const requestedRanking = !usesWebsitePlaybackOrder && !usesSelectedServer && typeof capabilities.rankServers === "function"
      ? await capabilities.rankServers("bingr", coldStartOrder.slice())
      : coldStartOrder;
    const rankedServers = normalizedRanking(requestedRanking, coldStartOrder)
      .concat(retryableExcludedServers);
    log(`servers:ready count=${rankedServers.length}`);

    // Like the website, hand movie/TV URLs to the player immediately. The player
    // owns manifest/segment loading and startup failover; probing here duplicates
    // that work and rejects slow but playable CDNs before playback can begin.
    if (purpose === "playback" && mediaType !== "anime") {
      const sourceByCandidateIdentity = new Map();
      const resolutionResults = [];
      for (const server of rankedServers) {
        log(`server:start name=${server}`);
        const resolution = await resolveServer({
          server, mediaType, mediaIdentifier, detail, title, year, season, episode,
          purpose, capabilities, requestTimeoutMilliseconds,
        });
        let rejectedDuration = false;
        for (const [sourceIndex, source] of resolution.sources.entries()) {
          const metadata = mediaMetadataFromSource(source);
          if (excludedMediaHosts.has(metadata.mediaHost)) continue;
          const identity = sourceCandidateIdentity(source, metadata.format);
          const stream = streamFromSource({ source, sourceIndex, server, metadata,
            resolverElapsedMilliseconds: resolution.elapsedMilliseconds, candidateIdentity: identity,
            cdnAssessment: unknownCdnAssessment(metadata.mediaHost) });
          if (sourceDurationConfidence(stream, expectedDurationSecondsValue) === DURATION_CONFIDENCE_REJECTED) {
            rejectedDuration = true;
            continue;
          }
          sourceByCandidateIdentity.set(identity, stream);
        }
        resolutionResults.push({ server, elapsedMilliseconds: resolution.elapsedMilliseconds,
          sourceCount: sourceByCandidateIdentity.size,
          failure: sourceByCandidateIdentity.size > 0 ? "" : rejectedDuration
            ? "implausible_duration" : resolution.failure || "no_sources" });
        if (sourceByCandidateIdentity.size > 0) {
          log(`server:player_handoff name=${server} streams=${sourceByCandidateIdentity.size}`);
          break;
        }
      }
      if (!usesSelectedServer) {
        await recordAggregatedServerResults(capabilities, resolutionResults
          .filter(result => result.failure !== "rate_limited")
          .map(result => ({ ...result, provider: "bingr",
            successful: [...sourceByCandidateIdentity.values()].some(stream => stream.server === result.server) })));
      }
      return buildResult({ input, title, rankedServers, sourceByCandidateIdentity,
        logs, startedAt, resolutionResults });
    }

    // Anime only: one dynamic vidly provider roster per resolution, shared by every per-server
    // anime call below (each receives it via its capabilities spread), so an advertised provider
    // is queried at most once across the whole fan-out (see resolveAnimeSources).
    if (mediaType === "anime") capabilities.vidlyAnimeRoster = createVidlyAnimeRosterState();
    const sourceByCandidateIdentity = new Map();
    const validatedEligibleMediaHosts = new Set();
    const validatedPlaybackCandidateIdentities = new Set();
    const resolutionResults = [];
    const serverQualityObservations = [];
    const activeServerRequests = new Map();
    let nextServerIndex = 0;
    let hasUnknownDurationFallback = false;
    let hasHighResolutionFallback = false;
    const durationSearchDeadlineMilliseconds =
      startedAt + SOURCE_DURATION_SEARCH_TIMEOUT_MILLISECONDS;

    let isResolutionActive = true;
    const canProcessCandidates = () => isResolutionActive &&
      (!(hasUnknownDurationFallback || hasHighResolutionFallback) ||
        Date.now() < durationSearchDeadlineMilliseconds);
    const acceptCandidates = (server, candidates) => {
      if (!canProcessCandidates()) return;
      let addedValidatedEligibleSource = false;
      candidates.forEach((candidate) => {
        const excludedCandidate = excludedMediaHosts.has(candidate.mediaHost) ||
          (!candidate.mediaHost && excludedServerNames.has(server));
        if (excludedCandidate) {
          log(
            `server:excluded name=${server} cdn=${candidate.mediaHost}`,
          );
          return;
        }
        if (sourceByCandidateIdentity.has(candidate.identity)) return;
        sourceByCandidateIdentity.set(candidate.identity, candidate.stream);
        const durationConfidence = sourceDurationConfidence(
          candidate.stream,
          expectedDurationSecondsValue,
        );
        const hasRequiredMediaValidation = purpose !== "playback" ||
          candidate.playbackValidated;
        const isHighResolutionFallback = purpose === "playback" &&
          isHighResolutionOnlyStream(candidate.stream);
        if (candidate.eligible && isHighResolutionFallback &&
          durationConfidence !== DURATION_CONFIDENCE_REJECTED) {
          hasHighResolutionFallback = true;
          log(`server:high_resolution_fallback name=${server}`);
        }
        if (candidate.eligible && !hasRequiredMediaValidation) {
          log(`server:media_unvalidated name=${server}`);
        } else if (
          candidate.eligible &&
          !isHighResolutionFallback &&
          isValidatedDurationConfidence(durationConfidence)
        ) {
          validatedEligibleMediaHosts.add(candidate.mediaHost);
          if (purpose === "playback") {
            validatedPlaybackCandidateIdentities.add(candidate.identity);
          }
          addedValidatedEligibleSource = true;
        } else if (candidate.eligible && durationConfidence === DURATION_CONFIDENCE_UNKNOWN) {
          hasUnknownDurationFallback = true;
          log(`server:duration_unknown name=${server}`);
        } else if (candidate.eligible && !isHighResolutionFallback) {
          log(`server:duration_rejected name=${server}`);
        }
        log(
          `server:ready name=${server} ` +
          `cdn=${candidate.mediaHost} status=${candidate.cdnAssessment.status}`,
        );
      });
      if (
        purpose === "playback" &&
        addedValidatedEligibleSource &&
        typeof capabilities.emitResult === "function"
      ) {
        capabilities.emitResult(buildResult({
          input,
          title,
          rankedServers,
          sourceByCandidateIdentity,
          validatedPlaybackCandidateIdentities,
          logs,
          startedAt,
          eligibleOnly: true,
          validatedPlaybackOnly: true,
        }));
      }
      return addedValidatedEligibleSource &&
        eligibleValidatedCount() >= targetEligibleCdnCount;
    };

    const launchNextServer = () => {
      const server = rankedServers[nextServerIndex];
      nextServerIndex += 1;
      const activeRequest = resolveAndAssessServer({
        server,
        mediaType,
        mediaIdentifier,
        detail,
        title,
        year,
        season,
        episode,
        purpose,
        capabilities,
        requestTimeoutMilliseconds,
        expectedDurationSecondsValue,
        useQualityAssessment: !usesSelectedServer,
        canProcessCandidates,
        onCandidate: (candidate) => acceptCandidates(server, [candidate]),
      }).then((outcome) => ({ server, outcome }));
      activeServerRequests.set(server, activeRequest);
      log(`server:start name=${server}`);
    };
    const replenishServerRequests = () => {
      while (
        nextServerIndex < rankedServers.length &&
        activeServerRequests.size < (usesSelectedServer || capabilities.websiteBrowser ? 1 : CONCURRENT_SERVER_REQUEST_COUNT) &&
        eligibleValidatedCount() < targetEligibleCdnCount
      ) {
        launchNextServer();
      }
    };

    try {
      replenishServerRequests();
      while (activeServerRequests.size > 0) {
        const completedRequest = await nextCompletedServerRequest({
          activeServerRequests,
          deadlineMilliseconds: hasUnknownDurationFallback || hasHighResolutionFallback
            ? durationSearchDeadlineMilliseconds
            : null,
        });
        if (completedRequest == null) {
          log("servers:search_deadline_reached");
          break;
        }
        activeServerRequests.delete(completedRequest.server);
        const { outcome } = completedRequest;
        resolutionResults.push(outcome.resolutionResult);
        serverQualityObservations.push(outcome.serverQualityObservation);
        acceptCandidates(completedRequest.server, outcome.candidates);
        const reachedEligibleCdnTarget =
          eligibleValidatedCount() >= targetEligibleCdnCount;
        const completedServerHasValidatedSource = outcome.candidates.some((candidate) =>
          candidate.eligible &&
          isValidatedDurationConfidence(sourceDurationConfidence(
            candidate.stream, expectedDurationSecondsValue,
          )) &&
          (purpose !== "playback" || validatedPlaybackCandidateIdentities.has(candidate.identity)));
        if (reachedEligibleCdnTarget && completedServerHasValidatedSource) {
          log(`servers:target_reached count=${eligibleValidatedCount()}`);
          break;
        }
        replenishServerRequests();
      }
    } finally {
      isResolutionActive = false;
    }
    if (!usesSelectedServer) {
      await recordAggregatedServerResults(
        capabilities,
        observationsWithAcceptedDuration(
          serverQualityObservations,
          sourceByCandidateIdentity.values(),
          expectedDurationSecondsValue,
        ),
      );
    }
    log(`servers:done streams=${sourceByCandidateIdentity.size}`);
    return buildResult({
      input,
      title,
      rankedServers,
      sourceByCandidateIdentity,
      validatedPlaybackCandidateIdentities,
      logs,
      startedAt,
      resolutionResults,
      validatedPlaybackOnly: purpose === "playback" &&
        validatedPlaybackCandidateIdentities.size > 0,
    });
  }),
};

function withResolverExecutionTimeout(operation) {
  return async (input, capabilities = {}) => {
    const deadlineMilliseconds = Date.now() + RESOLVER_EXECUTION_TIMEOUT_MILLISECONDS;
    let isExecutionActive = true;
    let timeoutIdentifier;
    const requireActiveExecution = () => {
      if (!isExecutionActive || Date.now() >= deadlineMilliseconds) {
        throw new Error("resolver_timeout");
      }
    };
    const guardedCapabilities = { ...capabilities };
    Object.keys(guardedCapabilities).forEach((name) => {
      const capability = capabilities[name];
      if (typeof capability !== "function") return;
      guardedCapabilities[name] = (...parameters) => {
        requireActiveExecution();
        const result = capability.apply(capabilities, parameters);
        if (result && typeof result.then === "function") {
          return result.then((value) => {
            requireActiveExecution();
            return value;
          });
        }
        return result;
      };
    });
    const timeout = new Promise((_, reject) => {
      timeoutIdentifier = setTimeout(() => {
        isExecutionActive = false;
        reject(new Error("resolver_timeout"));
      }, RESOLVER_EXECUTION_TIMEOUT_MILLISECONDS);
    });
    try {
      return await Promise.race([
        operation(input, guardedCapabilities).then((result) => {
          requireActiveExecution();
          return result;
        }),
        timeout,
      ]);
    } finally {
      isExecutionActive = false;
      clearTimeout(timeoutIdentifier);
    }
  };
}

// Only collapse explicitly labelled siblings after an accepted master proves coverage.
// Unknown qualities, different transports and fixed-quality lists retain their probes.
async function inspectSourceCandidates(sources, purpose, capabilities, inspectSource) {
  const groups = new Map();
  sources.forEach((source, sourceIndex) => {
    const metadata = mediaMetadataFromSource(source);
    const qualityMatch = String(source.quality || "").match(/^(\d{3,4})p?$/i);
    const height = qualityMatch ? Number(qualityMatch[1]) : null;
    const grouped = purpose === "playback" && capabilities.selectedPlaybackServer &&
      height != null && metadata.mediaHost && metadata.format === "hls";
    const headers = Object.entries(source.headers || {}).sort(([left], [right]) => left.localeCompare(right));
    const label = String(source.label || source.name || "").trim();
    const family = grouped ? JSON.stringify([new URL(source.url).origin, metadata.format, headers,
      source.language || "", /^\d{3,4}p?$/i.test(label) ? "" : label,
      source.codecs || "", source.type || source.advertisedFormat || "",
    ]) : `source-${sourceIndex}`;
    if (!groups.has(family)) groups.set(family, []);
    groups.get(family).push({ source, sourceIndex, height });
  });
  const hasQualitySiblings = [...groups.values()].some(siblings =>
    new Set(siblings.map(entry => entry.height)).size > 1);
  if (!hasQualitySiblings) {
    let nextSourceIndex = 0;
    await Promise.all(Array.from({ length: Math.min(MAXIMUM_CONCURRENT_SOURCE_PROBE_COUNT, sources.length) }, async () => {
      while (nextSourceIndex < sources.length) {
        const sourceIndex = nextSourceIndex++;
        await inspectSource(sources[sourceIndex], sourceIndex);
      }
    }));
    return;
  }
  const pending = [];
  groups.forEach((siblings) => {
    if (new Set(siblings.map(entry => entry.height)).size < 2) {
      pending.push(...siblings);
      return;
    }
    const preferredHeight = capabilities.preferredPlaybackHeight;
    if (preferredHeight > 0 && siblings.length > 1) {
      siblings.sort((left, right) => Math.abs(left.height - preferredHeight) -
        Math.abs(right.height - preferredHeight) || left.height - right.height);
    }
    pending.push({ ...siblings[0], siblings: siblings.slice(1) });
  });
  const active = new Set();
  while (pending.length || active.size) {
    while (pending.length && active.size < MAXIMUM_CONCURRENT_SOURCE_PROBE_COUNT) {
      const entry = pending.shift();
      const inspection = Promise.resolve().then(() => inspectSource(entry.source, entry.sourceIndex))
        .then((acceptedSource) => {
          const heights = acceptedSource && acceptedSource.manifestQualityHeights || [];
          const covered = heights.length > 1 && acceptedSource.url === entry.source.url ? heights : [];
          (entry.siblings || []).forEach((sibling) => {
            if (!covered.includes(sibling.height)) pending.push(sibling);
            else if (typeof capabilities.log === "function") {
              capabilities.log(`source:probe_skipped height=${sibling.height} reason=validated_master_coverage`);
            }
          });
        }).finally(() => active.delete(inspection));
      active.add(inspection);
    }
    if (active.size) await Promise.race(active);
  }
}

function hlsManifestQualityHeights(manifestBody, parentManifestUrl) {
  return [...new Set(hlsManifestVariants(manifestBody, parentManifestUrl)
    .map(variant => variant.height).filter(height => height > 0))].sort((left, right) => left - right);
}

async function resolveAndAssessServer({
  server,
  mediaType,
  mediaIdentifier,
  detail,
  title,
  year,
  season,
  episode,
  purpose,
  capabilities,
  requestTimeoutMilliseconds,
  expectedDurationSecondsValue,
  useQualityAssessment,
  canProcessCandidates,
  onCandidate,
}) {
  const startedAt = Date.now();
  const streamsAnimeSources = mediaType === "anime";
  let isServerActive = true;
  let finishValidatedPlayback;
  const validatedPlayback = new Promise((resolve) => { finishValidatedPlayback = resolve; });
  const queuedSources = [];
  const activeProbes = new Set();
  const canInspect = () => isServerActive && canProcessCandidates();
  const candidatesBySourceIndex = [];
  let nextSourceIndex = 0;
  const candidateCapabilities = {
    ...capabilities,
    request(request) {
      if (!canInspect()) return Promise.reject(new Error("resolution_finished"));
      return capabilities.request(request);
    },
  };
  const inspectCandidate = async (originalSource, sourceIndex) => {
    if (!canInspect()) return null;
    const source = await sourceWithManifestMetadata({
      source: originalSource,
      purpose,
      capabilities: candidateCapabilities,
      requestTimeoutMilliseconds,
      expectedDurationSecondsValue,
    });
    if (!source || !canInspect()) return null;
    const metadata = mediaMetadataFromSource(source);
    const cdnAssessment = useQualityAssessment
      ? await assessCdnHost(metadata.mediaHost, capabilities)
      : unknownCdnAssessment(metadata.mediaHost);
    if (!canInspect()) return;
    const identity = sourceCandidateIdentity(source, metadata.format);
    const candidate = {
      identity,
      mediaHost: metadata.mediaHost,
      cdnAssessment,
      eligible: isEligibleCdnStatus(cdnAssessment.status),
      playbackValidated: source.playbackValidated === true,
      stream: streamFromSource({
        source,
        sourceIndex,
        server,
        metadata,
        resolverElapsedMilliseconds: Math.max(0, Date.now() - startedAt),
        candidateIdentity: identity,
        cdnAssessment,
      }),
    };
    candidatesBySourceIndex[sourceIndex] = candidate;
    const playbackTargetReached = onCandidate(candidate);
    if (streamsAnimeSources && purpose === "playback" && playbackTargetReached) {
      isServerActive = false;
      finishValidatedPlayback();
    }
    return playbackTargetReached ? source : null;
  };
  const inspectNextCandidates = async () => {
    while (canInspect() && nextSourceIndex < queuedSources.length) {
      const sourceIndex = nextSourceIndex++;
      await inspectCandidate(queuedSources[sourceIndex], sourceIndex);
    }
  };
  const inspectSources = async (sources) => {
    if (!canInspect()) return;
    queuedSources.push(...sources);
    while (canInspect() && nextSourceIndex < queuedSources.length &&
      activeProbes.size < MAXIMUM_CONCURRENT_SOURCE_PROBE_COUNT) {
      const probe = inspectNextCandidates().finally(() => activeProbes.delete(probe));
      activeProbes.add(probe);
    }
    await Promise.all(activeProbes);
  };
  let resolutionResult;
  const completeResolution = async () => {
    resolutionResult = await resolveServer({
      server, mediaType, mediaIdentifier, detail, title, year, season, episode,
      purpose, capabilities: candidateCapabilities, requestTimeoutMilliseconds,
      onSources: streamsAnimeSources ? inspectSources : null,
    });
    if (!streamsAnimeSources) await inspectSourceCandidates(
      resolutionResult.sources, purpose, candidateCapabilities, inspectCandidate,
    );
  };
  try {
    await Promise.race([completeResolution(), validatedPlayback]);
  } finally {
    isServerActive = false;
  }
  const candidates = candidatesBySourceIndex.filter((candidate) => candidate != null);
  const elapsedMilliseconds = Math.max(0, Date.now() - startedAt);
  const failure = candidates.length ? "" : resolutionResult?.failure || "no_sources";
  return {
    resolutionResult: {
      server,
      elapsedMilliseconds,
      sourceCount: candidates.length,
      failure,
    },
    candidates,
    serverQualityObservation: {
      provider: "bingr",
      server,
      successful: candidates.length > 0,
      elapsedMilliseconds,
      failure,
    },
  };
}

async function assessCdnHost(mediaHost, capabilities) {
  if (!mediaHost || typeof capabilities.assessCdnHosts !== "function") {
    return unknownCdnAssessment(mediaHost);
  }
  try {
    const assessments = await capabilities.assessCdnHosts([mediaHost]);
    const assessment = Array.isArray(assessments) ? assessments[0] : null;
    const status = String(assessment && assessment.status || "unknown").toLowerCase();
    return {
      mediaHost,
      status: ["unknown", "qualified", "degraded", "suppressed"].includes(status)
        ? status
        : "unknown",
      score: Number.isFinite(Number(assessment && assessment.score))
        ? Number(assessment.score)
        : 0.5,
    };
  } catch (_) {
    return unknownCdnAssessment(mediaHost);
  }
}

function unknownCdnAssessment(mediaHost) {
  return { mediaHost, status: "unknown", score: 0.5 };
}

function isEligibleCdnStatus(status) {
  return status === "unknown" || status === "qualified";
}

async function resolveServer({
  server,
  mediaType,
  mediaIdentifier,
  detail,
  title,
  year,
  season,
  episode,
  purpose,
  capabilities,
  requestTimeoutMilliseconds,
  onSources = null,
}) {
  const startedAt = Date.now();
  try {
    if (capabilities.websiteBrowser) {
      const state = await selectBingrWebsiteServer(server, capabilities.websiteBrowser, requestTimeoutMilliseconds);
      const sources = normalizedSources(state.streams, purpose, true);
      sources.forEach((source) => {
        if (!Object.keys(source.headers).some((name) => name.toLowerCase() === "referer")) {
          source.headers.Referer = `${BINGR_SITE_ORIGIN}/`;
        }
      });
      return serverResolutionResult(server, sources, startedAt,
        sources.length ? "" : String(state.error || "no_sources"));
    }
    if (mediaType === "anime") {
      const rawSources = await resolveAnimeSources({
        server, mediaIdentifier, detail, episode, capabilities, requestTimeoutMilliseconds,
        onSources: onSources ? (sources) => onSources(normalizedSources(sources, purpose)) : null,
      });
      const sources = normalizedSources(rawSources, purpose);
      return serverResolutionResult(server, sources, startedAt, sources.length ? "" : "no_sources");
    }
    const query = { title };
    if (year) query.year = year;
    if (mediaType === "tv") {
      query.season = String(season);
      query.episode = String(episode);
    }
    const response = await requestWithRetry({
      capabilities,
      // The website routes Aphelion TV through its episode endpoint; the generic
      // POST can return no sources even when the TV-specific route is available.
      request: server === "s40" && mediaType === "tv" ? {
        method: "GET",
        url: `${BINGR_API_BASE_URL}/stream/aphelion-tv/${mediaIdentifier}/${season}/${episode}`,
        headers: bingrApiHeaders(),
      } : {
        method: "POST",
        url: `${BINGR_API_BASE_URL}/stream`,
        headers: bingrApiHeaders(),
        body: JSON.stringify({
          srv: server,
          t: mediaType,
          id: mediaIdentifier,
          query,
        }),
        contentType: "application/json",
      },
      timeoutMilliseconds: requestTimeoutMilliseconds,
      // The website makes one request per server. Keep the application's bounded
      // playback deadline, but do not add a second API request on network/5xx errors.
      attemptCount: purpose === "playback" ? 1 : API_REQUEST_ATTEMPT_COUNT,
      deadlineMilliseconds: purpose === "playback" ? startedAt + requestTimeoutMilliseconds : null,
    });
    if (!response.ok) {
      return serverResolutionResult(
        server,
        [],
        startedAt,
        Number(response.status) === 429 ? "rate_limited" : `http_${response.status}`,
      );
    }
    const payload = parseJson(response.body, "Bingr stream response is invalid");
    const rawSources = payload && payload.sources;
    const placeholderCount = Array.isArray(rawSources)
      ? rawSources.filter((source) => isMovieBoxPlaceholderUrl(source && (source.url || source.file))).length
      : 0;
    if (placeholderCount > 0) {
      capabilities.log(`server:placeholder_filtered name=${server} count=${placeholderCount}`);
    }
    const sources = normalizedSources(rawSources, purpose, purpose === "playback");
    return serverResolutionResult(
      server,
      sources,
      startedAt,
      sources.length ? "" : "no_sources",
    );
  } catch (error) {
    return serverResolutionResult(
      server,
      [],
      startedAt,
      error && error.message ? String(error.message) : "resolution_failed",
    );
  }
}

function bingrWebsiteServers(input) {
  const television = resolveBingrIdentity({ ...input, ref: input?.ref || "movie/0" }).mediaType === "tv";
  return [
    ["prism", "Prism"], [television ? "evion" : "singularity", "Edge"],
    ["flux", "Flux"], ["pulse", "Pulse"], ["volt", "Volt"],
    ["nimbus", "Nimbus"], ["citadel", "Citadel"],
  ];
}

// Read the website's decoded state; its own client owns session minting and envelopes.
function readBingrWebsiteState() {
  const states = [];
  const visitedValues = new WeakSet();
  const visitedFibers = new WeakSet();
  const pendingFibers = [];
  function inspect(value, depth) {
    if (!value || typeof value !== "object" || depth < 0 || visitedValues.has(value)) return;
    visitedValues.add(value);
    if (Array.isArray(value.servers) && Array.isArray(value.streams) && typeof value.provider?.id === "string") {
      states.push(value);
      return;
    }
    for (const key of Object.keys(value)) {
      if (!["children", "_owner", "return", "stateNode", "alternate"].includes(key)) {
        try { inspect(value[key], depth - 1); } catch (_) { /* Ignore unrelated website getters. */ }
      }
    }
  }
  for (const element of document.querySelectorAll("*")) {
    const key = Object.keys(element).find((name) => name.startsWith("__reactFiber$"));
    if (key) pendingFibers.push(element[key]);
  }
  while (pendingFibers.length) {
    const fiber = pendingFibers.pop();
    if (!fiber || visitedFibers.has(fiber)) continue;
    visitedFibers.add(fiber);
    inspect(fiber.memoizedProps, 6);
    let hook = fiber.memoizedState;
    for (let index = 0; hook && index < 80; index += 1, hook = hook.next) inspect(hook.memoizedState, 6);
    pendingFibers.push(fiber.return, fiber.child, fiber.sibling, fiber.alternate);
  }
  const state = states.sort((left, right) => Number(right.at || 0) - Number(left.at || 0))[0];
  if (!state) return null;
  document.querySelectorAll("video").forEach((video) => { video.muted = true; video.pause(); });
  return {
    provider: state.provider.id, servers: state.servers.map((server) => server.id),
    streams: state.streams, error: state.error || "", at: state.at,
    title: document.title.replace(/^Binging:\s*/i, "").trim(), url: location.href,
  };
}

function requireBingrWebsiteIdentity(state, pageUrl) {
  if (!state || new URL(state.url).origin !== BINGR_SITE_ORIGIN ||
      new URL(state.url).pathname !== new URL(pageUrl).pathname || !state.title) {
    throw new Error("Bingr website returned a different title page");
  }
}

async function selectBingrWebsiteServer(server, browser, timeoutMilliseconds) {
  const stateExpression = `(${readBingrWebsiteState.toString()})()`;
  const initial = await browser.evaluate(stateExpression);
  if (!initial || !initial.servers.includes(server)) throw new Error(`Bingr website server is unavailable: ${server}`);
  if (initial.provider === server && initial.streams.length) return initial;
  const displayName = server === "singularity" || server === "evion" ? "Edge"
    : server.charAt(0).toUpperCase() + server.slice(1);
  await browser.evaluate(`(() => {
    const menu = document.querySelector('button[aria-label="Quality & Server"]');
    if (!menu) throw new Error('Bingr server menu is unavailable');
    menu.click();
    const button = [...document.querySelectorAll('button')].find(element =>
      element.textContent.trim() === ${JSON.stringify(displayName)});
    if (!button) throw new Error('Bingr server button is unavailable');
    button.click();
  })()`);
  await browser.waitForFunction(`(() => {
    const state = ${stateExpression};
    return state && state.provider === ${JSON.stringify(server)} &&
      (state.at !== ${JSON.stringify(initial.at)} || state.provider !== ${JSON.stringify(initial.provider)});
  })()`, { timeout_milliseconds: timeoutMilliseconds });
  const state = await browser.evaluate(stateExpression);
  requireBingrWebsiteIdentity(state, initial.url);
  if (state.provider !== server) throw new Error("Bingr website selected a different server");
  return state;
}

async function resolveAnimeSources({
  server, mediaIdentifier, detail, episode, capabilities, requestTimeoutMilliseconds, onSources,
}) {
  // AniList anime uses the live vidly.pro flow (see VIDLY_ANIME_* helpers): a plain HTTPS GET of
  // the watch page yields a fresh per-fetch token scraped from the Next.js RSC flight payload, then
  // a sources API call per provider returns a "v1." envelope decrypted by a static stream cipher
  // into {streams:[{url,type,quality,...}],servers:[{id,...},...]}. Each app "server" maps to one
  // vidly provider, and payload.servers advertises the title's current roster (see below); the
  // streams point at the streamrip.fun CDN and require an Origin: https://vidly.pro request header.
  // Single-attempt per provider to match the website; repeated retries here only delay fallback.
  const deadlineMilliseconds = Date.now() + ANIME_SERVER_TIMEOUT_MILLISECONDS;
  const animeIdentifier = String(mediaIdentifier).trim();
  if (!/^\d+$/.test(animeIdentifier)) return [];
  // The site serves an absolute episode; movies address the sole episode 1.
  const episodeNumber = detail && detail.format === "MOVIE" ? 1 : (episode || 1);
  const requestText = async (request, timeoutMilliseconds) => {
    const response = await requestWithRetry({
      capabilities,
      request: { ...request, headers: { ...bingrApiHeaders(), ...(request.headers || {}) } },
      timeoutMilliseconds: Math.min(requestTimeoutMilliseconds, timeoutMilliseconds),
      deadlineMilliseconds, attemptCount: 1,
    });
    if (!response.ok) {
      const error = new Error(`Bingr anime request failed: HTTP ${response.status}`);
      error.status = response.status;
      throw error;
    }
    return String(response.body == null ? "" : response.body);
  };

  // Hardcoded ids are only a seed: the site rotates its providers, and the envelope from ANY
  // provider query (even an empty one) advertises the title's current roster in payload.servers.
  // Collect advertised ids and query them too, or streams the website plays stay unreachable.
  // The outer resolution runs one call of this function per seed server, so the roster state is
  // shared per resolution (capabilities.vidlyAnimeRoster): across all of those calls each
  // provider is queried at most once, and the union is capped at VIDLY_ANIME_PROVIDER_LIMIT.
  const roster = capabilities.vidlyAnimeRoster || createVidlyAnimeRosterState();

  // A token is minted per page fetch but is multi-use across providers, so the whole per-seed
  // fan-out of one resolution shares ONE watch-page fetch via roster.tokenPromise: the first call
  // starts the fetch and every later (or concurrently racing) call awaits that same promise. The
  // fetch settles within the metadata timeout enforced by requestText/withTimeout even if its
  // starter dies, so an awaiter never waits longer than its own page fetch would have. A rejected
  // fetch clears the slot so a later call can retry instead of inheriting the failure forever.
  const loadToken = async () => {
    const page = await requestText({ method: "GET",
      url: `${VIDLY_ANIME_ORIGIN}/anime/${animeIdentifier}/${episodeNumber}` },
      ANIME_METADATA_TIMEOUT_MILLISECONDS);
    return scrapeVidlyAnimeToken(page);
  };
  let token;
  try {
    if (!roster.tokenPromise) {
      const shared = loadToken();
      shared.catch(() => { if (roster.tokenPromise === shared) roster.tokenPromise = null; });
      roster.tokenPromise = shared;
    }
    token = await roster.tokenPromise;
  } catch (error) {
    if (error && error.message === "resolution_finished") throw error;
    token = "";
  }
  if (!token) return [];
  const noteAdvertisedProviders = (payload) => {
    for (const advertised of Array.isArray(payload && payload.servers) ? payload.servers : []) {
      const identifier = String((advertised && advertised.id) || "").trim();
      // Validate the advertised id before it is interpolated into the sources URL.
      if (!/^[a-z0-9-]{1,32}$/.test(identifier) || roster.known.has(identifier)) continue;
      if (roster.known.size >= VIDLY_ANIME_PROVIDER_LIMIT) break;
      roster.known.add(identifier);
      roster.pending.push(identifier);
    }
  };
  const providers = VIDLY_ANIME_PROVIDER_ORDER.includes(server)
    ? [server]
    : VIDLY_ANIME_PROVIDER_ORDER.slice();
  const resolveProvider = async (provider) => {
    try {
      const address = new URL(`${VIDLY_ANIME_ORIGIN}/api/sources`);
      address.searchParams.set("kind", "anime");
      address.searchParams.set("anilist", animeIdentifier);
      address.searchParams.set("e", String(episodeNumber));
      address.searchParams.set("provider", provider);
      address.searchParams.set("t", token);
      const envelope = await requestText({ method: "GET", url: address.href },
        ANIME_METADATA_TIMEOUT_MILLISECONDS);
      const payload = decryptVidlyAnimeEnvelope(envelope);
      noteAdvertisedProviders(payload);
      const streams = Array.isArray(payload && payload.streams) ? payload.streams : [];
      const sources = streams.flatMap((stream) => {
        const streamUrl = validSourceUrl(stream && stream.url);
        if (!streamUrl) return [];
        const label = [stream.label, stream.language].filter((value) =>
          typeof value === "string" && value.trim()).map((value) => value.trim()).join(" ");
        return [{
          url: streamUrl,
          type: String(stream.type || "").toLowerCase() === "hls"
            ? "application/x-mpegurl" : String(stream.type || "application/x-mpegurl"),
          quality: String(stream.quality || "HD"),
          language: String(stream.language || ""),
          label,
          // The streamrip.fun CDN answers 403 without the site's Origin and also 403s the native
          // HTTP-client identities (okhttp/curl); attach the Origin plus the browser User-Agent so
          // the manifest probe and the player replay the website's request shape on the master
          // manifest and its relative child/segment requests.
          headers: { Origin: VIDLY_ANIME_ORIGIN, "User-Agent": bingrApiHeaders()["User-Agent"] },
        }];
      });
      // Stream each provider's sources as it resolves; a slow sibling must not delay playback.
      if (sources.length && onSources) await onSources(sources);
      return sources;
    } catch (error) {
      if (error && error.message === "resolution_finished") throw error;
      if (Date.now() >= deadlineMilliseconds) throw error;
      // A provider with no match for this title returns an empty-streams envelope; skip it.
      return [];
    }
  };
  const outcomes = await Promise.allSettled(providers.map(resolveProvider));
  const failure = outcomes.find((outcome) => outcome.status === "rejected" &&
    outcome.reason && outcome.reason.message === "resolution_finished");
  if (failure) throw failure.reason;
  const sources = outcomes.flatMap((outcome) => outcome.status === "fulfilled" ? outcome.value : []);
  // Drain advertised-but-unqueried providers. Concurrent sibling calls drain the same shared
  // queue, so each extra is claimed by exactly one call; its streams flow through the claimer's
  // onSources exactly like the seed's. Reuses the resolution's shared token and this call's deadline.
  while (roster.pending.length) {
    const extra = roster.pending.shift();
    try {
      sources.push(...await resolveProvider(extra));
    } catch (error) {
      if (error && error.message === "resolution_finished") throw error;
      // Past the fan-out deadline: return what the seeds and earlier extras yielded.
      break;
    }
  }
  return sources;
}

// The per-title provider roster shared across one resolution's anime fan-out: `known` ids are
// queried (or claimed) at most once; `pending` holds advertised ids awaiting a query. Seeded with
// the hardcoded order because the outer resolution already fans one call out per seed server.
// `tokenPromise` is the lazily-started shared watch-page token fetch (see resolveAnimeSources).
function createVidlyAnimeRosterState() {
  return { known: new Set(VIDLY_ANIME_PROVIDER_ORDER), pending: [], tokenPromise: null };
}

// Scrape the fresh per-fetch session token from the watch page's Next.js RSC flight payload.
// The payload embeds it as the escaped literal \"token\":\"<base36ms>.<suffix>\"; it carries no
// cookie and is valid only briefly, so it is never cached.
function scrapeVidlyAnimeToken(pageBody) {
  const match = String(pageBody || "").match(/\\?"token\\?"\s*:\s*\\?"([0-9a-z]+\.[A-Za-z0-9_-]+)\\?"/);
  return match ? match[1] : "";
}

// Decode the "v1." envelope the vidly sources API returns. The cipher is a static custom stream
// cipher (not AES): a base64url payload whose first 12 bytes are a nonce seeding four FNV-1a state
// words over a fixed secret, then an xorshift-style keystream regenerated every four bytes. Pure
// 32-bit integer arithmetic (Math.imul / >>> / |0), so no SubtleCrypto is required. Verified
// byte-for-byte against the live website decryptor across every provider.
const VIDLY_ANIME_ENVELOPE_SECRET = "vY7#qL2!mZ9@wK4$";

function vidlyBase64UrlToBytes(value) {
  const base64 = String(value).replace(/-/g, "+").replace(/_/g, "/");
  const padded = base64 + "=".repeat((4 - (base64.length % 4)) % 4);
  const binary = typeof atob === "function" ? atob(padded) : "";
  const bytes = new Uint8Array(binary.length);
  for (let index = 0; index < binary.length; index += 1) {
    bytes[index] = binary.charCodeAt(index) & 255;
  }
  return bytes;
}

function deriveVidlyAnimeCipherState(nonce) {
  const words = [];
  for (let wordIndex = 0; wordIndex < 4; wordIndex += 1) {
    let word = (0x811c9dc5 ^ Math.imul(0x9e3779b9, wordIndex)) >>> 0;
    for (let index = 0; index < VIDLY_ANIME_ENVELOPE_SECRET.length; index += 1) {
      word = Math.imul(word ^ VIDLY_ANIME_ENVELOPE_SECRET.charCodeAt(index), 0x1000193) >>> 0;
    }
    for (let index = 0; index < nonce.length; index += 1) {
      word = Math.imul(word ^ nonce[index], 0x1000193) >>> 0;
    }
    words.push(word >>> 0);
  }
  return words;
}

function decryptVidlyAnimeEnvelope(envelope) {
  if (typeof envelope !== "string" || !envelope.startsWith("v1.")) {
    throw new Error("Bingr anime envelope is invalid");
  }
  const bytes = vidlyBase64UrlToBytes(envelope.slice(3));
  if (bytes.length <= 12) throw new Error("Bingr anime envelope is truncated");
  const nonce = bytes.subarray(0, 12);
  const ciphertext = bytes.slice(12);
  let [stateS, stateN, stateL, stateA] = deriveVidlyAnimeCipherState(nonce);
  let keystreamWord = 0;
  for (let index = 0; index < ciphertext.length; index += 1) {
    if ((index & 3) === 0) {
      let value = ((stateS >>> 0) + (stateN >>> 0)) | 0;
      stateS = stateN ^ (stateN >>> 9);
      stateN = (stateL + (stateL << 3)) | 0;
      stateL = (stateL << 21) | (stateL >>> 11);
      stateA = (stateA + 1) | 0;
      value = (value + stateA) | 0;
      stateL = (stateL + value) | 0;
      keystreamWord = value >>> 0;
    }
    ciphertext[index] ^= (keystreamWord >>> ((index & 3) * 8)) & 255;
  }
  const text = typeof TextDecoder === "function"
    ? new TextDecoder().decode(ciphertext)
    : decodeVidlyAnimeUtf8(ciphertext);
  return parseJson(text, "Bingr anime response is invalid");
}

// Minimal UTF-8 decode fallback for runtimes without TextDecoder; the payload is JSON.
function decodeVidlyAnimeUtf8(bytes) {
  let result = "";
  for (let index = 0; index < bytes.length; ) {
    const byte = bytes[index];
    if (byte < 0x80) {
      result += String.fromCharCode(byte);
      index += 1;
    } else if (byte >= 0xc0 && byte < 0xe0) {
      result += String.fromCharCode(((byte & 0x1f) << 6) | (bytes[index + 1] & 0x3f));
      index += 2;
    } else if (byte >= 0xe0 && byte < 0xf0) {
      result += String.fromCharCode(((byte & 0x0f) << 12) |
        ((bytes[index + 1] & 0x3f) << 6) | (bytes[index + 2] & 0x3f));
      index += 3;
    } else {
      const codePoint = ((byte & 0x07) << 18) | ((bytes[index + 1] & 0x3f) << 12) |
        ((bytes[index + 2] & 0x3f) << 6) | (bytes[index + 3] & 0x3f);
      const offset = codePoint - 0x10000;
      result += String.fromCharCode(0xd800 + (offset >> 10), 0xdc00 + (offset & 0x3ff));
      index += 4;
    }
  }
  return result;
}

function readBingrCache(capabilities, kind, identity, lifetimeMilliseconds, validate) {
  try {
    if (typeof capabilities.readPersistentValue !== "function") return null;
    const serialized = capabilities.readPersistentValue(`bingr:cache:${kind}:v1`);
    if (typeof serialized !== "string" || !serialized || serialized.length > 32768) return null;
    const entry = JSON.parse(serialized);
    const age = Date.now() - entry.storedAtMilliseconds;
    return entry.identity === identity && Number.isFinite(entry.storedAtMilliseconds) &&
      age >= 0 && age < lifetimeMilliseconds && validate(entry.value) ? entry.value : null;
  } catch (_) { return null; }
}

function writeBingrCache(capabilities, kind, identity, value) {
  try {
    if (typeof capabilities.writePersistentValue !== "function") return;
    const serialized = JSON.stringify({ identity, storedAtMilliseconds: Date.now(), value });
    if (serialized.length <= 32768) capabilities.writePersistentValue(`bingr:cache:${kind}:v1`, serialized);
  } catch (_) { /* Optional storage must never prevent fresh resolution. */ }
}

function serverResolutionResult(server, sources, startedAt, failure) {
  return {
    server,
    sources,
    elapsedMilliseconds: Math.max(0, Date.now() - startedAt),
    failure,
  };
}

function isMovieBoxPlaceholderUrl(value) {
  try {
    const address = new URL(String(value || ""));
    // Polaris can forward MovieBox's promotional/configuration placeholder.
    // Block its host regardless of the path, file name, or media format.
    return address.hostname.toLowerCase() === "macdn.aoneroom.com";
  } catch (_) {
    return false;
  }
}

function normalizedSources(rawSources, purpose, websitePlayback = false) {
  if (!Array.isArray(rawSources)) return [];
  const sourceByCandidateIdentity = new Map();
  rawSources.forEach((rawSource) => {
    const source = rawSource && typeof rawSource === "object" ? rawSource : {};
    const originalUrl = validSourceUrl(source.url || source.file);
    const sourceUrlValue = websitePlayback ? originalUrl.replace(/^http:/, "https:") : originalUrl;
    if (!sourceUrlValue || isPreviewSource(source) || isMovieBoxPlaceholderUrl(sourceUrlValue)) return;
    const headers = sanitizedMediaHeaders(source.headers);
    const mediaHost = new URL(sourceUrlValue).hostname.toLowerCase();
    if (BINGR_BROWSER_MEDIA_HOSTS.has(mediaHost) &&
        !Object.keys(headers).some((name) => name.toLowerCase() === "user-agent")) {
      headers["User-Agent"] = bingrApiHeaders()["User-Agent"];
    }
    if (BINGR_WEBSITE_MEDIA_HOSTS.has(mediaHost) || mediaHost === "proxy.streamrip.fun") {
      // These CDN hosts require the website headers for full manifests and media segments.
      const headerNames = Object.keys(headers).map((name) => name.toLowerCase());
      if (!headerNames.includes("referer")) headers.Referer = `${BINGR_SITE_ORIGIN}/`;
      if (!headerNames.includes("origin")) headers.Origin = BINGR_SITE_ORIGIN;
    }
    const normalizedSource = {
      url: sourceUrlValue,
      type: String(source.type || ""),
      quality: String(source.quality || source.label || source.name || ""),
      language: String(source.language || ""),
      label: String(source.label || source.name || ""),
      codecs: String(source.codecs || source.codec || ""),
      headers,
      durationSeconds: positiveNumberOrNull(source.duration_seconds || source.duration),
    };
    const candidateIdentity = sourceCandidateIdentity(
      normalizedSource,
      sourceType(normalizedSource.type, normalizedSource.url),
    );
    if (!sourceByCandidateIdentity.has(candidateIdentity)) {
      sourceByCandidateIdentity.set(candidateIdentity, normalizedSource);
    }
  });
  const sources = [...sourceByCandidateIdentity.values()];
  if (websitePlayback) return sources;
  return sources.sort((left, right) => {
    const leftMetadata = mediaMetadataFromSource(left);
    const rightMetadata = mediaMetadataFromSource(right);
    const formatDifference = formatPreference(leftMetadata.format, purpose) -
      formatPreference(rightMetadata.format, purpose);
    if (formatDifference !== 0) return formatDifference;
    return String(left.url).localeCompare(String(right.url));
  });
}

function isPreviewSource(source) {
  if (source.isPreview === true || source.preview === true) return true;
  let sourcePath = new URL(String(source.url || source.file)).pathname;
  try {
    sourcePath = decodeURIComponent(sourcePath);
  } catch (_) {
    // Retain literal path markers if an unrelated escape sequence is malformed.
  }
  return /(?:^|[\/._-])preview(?:$|[\/._-])/i.test(sourcePath);
}

function sourceCandidateIdentity(source, format) {
  const headerIdentity = Object.entries(source.headers || {})
    .map(([name, value]) => [String(name).toLowerCase(), String(value)])
    .sort((left, right) => left[0].localeCompare(right[0]) || left[1].localeCompare(right[1]));
  return JSON.stringify([
    String(source.url || ""),
    String(format || source.type || "").toLowerCase(),
    headerIdentity,
  ]);
}

function validSourceUrl(value) {
  try {
    const parsed = new URL(String(value));
    return ["http:", "https:"].includes(parsed.protocol) ? parsed.href : "";
  } catch (_) {
    return "";
  }
}

function sanitizedMediaHeaders(headers) {
  if (!headers || typeof headers !== "object" || Array.isArray(headers)) return {};
  const sanitized = {};
  Object.entries(headers).forEach(([rawName, rawValue]) => {
    const name = String(rawName).trim();
    const value = String(rawValue == null ? "" : rawValue).trim();
    if (!name || !value || BLOCKED_MEDIA_HEADERS.has(name.toLowerCase())) return;
    sanitized[name] = value;
  });
  return sanitized;
}

function streamFromSource({
  source,
  sourceIndex,
  server,
  metadata,
  resolverElapsedMilliseconds,
  candidateIdentity,
  cdnAssessment,
}) {
  const advertisedQualityHeight = qualityHeightFromLabel(source.quality);
  return {
    id: `bingr-${server}-${stableUrlHash(candidateIdentity)}-${sourceIndex}`,
    url: source.url,
    type: metadata.format,
    quality: source.manifestQualityHeights?.length > 1
      ? source.manifestQualityHeights.map(height => `${height}P`).join(" / ")
      : advertisedQualityHeight == null ? "Auto" : `${advertisedQualityHeight}P`,
    server,
    media_host: metadata.mediaHost,
    bitrate: null,
    codecs: [],
    resolver_elapsed_milliseconds: resolverElapsedMilliseconds,
    size_bytes: null,
    duration_seconds: roundedPositiveIntegerOrNull(source.durationSeconds),
    quality_size_bytes: {},
    headers: { ...source.headers },
    downloadable: true,
    // Keep the explicit opt-in for older clients; newer clients automatically inspect other HLS sources.
    ...(metadata.format === "hls" && BINGR_WEBSITE_MEDIA_HOSTS.has(metadata.mediaHost)
      ? { prepare_selected_audio_only: true } : {}),
    cdn_quality_status: cdnAssessment.status,
    cdn_quality_score: cdnAssessment.score,
  };
}

function stableUrlHash(sourceUrlValue) {
  let hash = 0;
  for (let index = 0; index < sourceUrlValue.length; index += 1) {
    hash = ((hash << 5) - hash + sourceUrlValue.charCodeAt(index)) | 0;
  }
  return Math.abs(hash).toString(36);
}

function mediaMetadataFromSource(source) {
  let mediaHost = "";
  try {
    mediaHost = new URL(String(source.url || "")).hostname.toLowerCase();
  } catch (_) {
    mediaHost = "";
  }
  return {
    format: sourceType(source.type, source.url),
    mediaHost,
  };
}

function sourceType(advertisedType, sourceUrlValue) {
  const normalizedType = String(advertisedType || "").toLowerCase();
  const normalizedUrl = String(sourceUrlValue || "").toLowerCase();
  if (normalizedType.includes("dash") || normalizedUrl.includes(".mpd")) return "dash";
  if (normalizedType.includes("mpegurl") || normalizedType.includes("m3u8") ||
    normalizedUrl.includes(".m3u8") || normalizedUrl.includes("/m3u8")
  ) return "hls";
  if (normalizedType.includes("mp4") || normalizedUrl.includes(".mp4")) return "mp4";
  return "";
}

function qualityHeightFromLabel(value) {
  const match = String(value || "").match(/(\d{3,4})p?/i);
  return match ? positiveIntegerOrNull(match[1]) : null;
}

function positiveIntegerOrNull(value) {
  const numberValue = Number(value);
  return Number.isInteger(numberValue) && numberValue > 0 ? numberValue : null;
}

function positiveNumberOrNull(value) {
  const numberValue = Number(value);
  return Number.isFinite(numberValue) && numberValue > 0 ? numberValue : null;
}

function roundedPositiveIntegerOrNull(value) {
  const numberValue = positiveNumberOrNull(value);
  return numberValue == null ? null : Math.max(1, Math.round(numberValue));
}

async function sourceWithManifestMetadata({
  source,
  purpose,
  capabilities,
  requestTimeoutMilliseconds,
  expectedDurationSecondsValue,
}) {
  if (source.durationSeconds != null) {
    return { ...source, playbackValidated: false };
  }
  const format = sourceType(source.type, source.url);
  const inspectionStartedAt = Date.now();
  const inspection = format === "hls"
    ? await inspectHlsVideoOnDemandManifestDuration({
        manifestUrl: source.url,
        requestHeaders: source.headers,
        expectedDurationSecondsValue,
        purpose,
        capabilities,
        requestTimeoutMilliseconds,
      })
    : format === "dash"
      ? await inspectDashManifestDuration({
          manifestUrl: source.url,
          requestHeaders: source.headers,
          purpose,
          capabilities,
          requestTimeoutMilliseconds,
        })
      : manifestDurationInspection();
  if (inspection.requiresDirectAnimeManifest) {
    // The site's proxy emits HTTP URLs for every rendition, including separate
    // audio. Native requests do not need its CORS proxy: validate the original
    // HTTPS master with the required headers and keep all its renditions intact.
    const proxyAddress = new URL(source.url);
    const directAddress = validSourceUrl(proxyAddress.searchParams.get("url"));
    if (!directAddress) return null;
    const directSource = {
      ...source,
      url: directAddress.replace(/^http:/i, "https:"),
      headers: sanitizedMediaHeaders({
        ...source.headers,
        Referer: proxyAddress.searchParams.get("referer") || "https://pp.animex.one/",
        Origin: proxyAddress.searchParams.get("origin") || "https://pp.animex.one",
      }),
    };
    if (new URL(directSource.url).origin === BINGR_ANIME_PROXY_ORIGIN) return null;
    const remainingTimeoutMilliseconds = requestTimeoutMilliseconds - (Date.now() - inspectionStartedAt);
    if (remainingTimeoutMilliseconds <= 0) return null;
    capabilities.log("anime:direct_master_fallback");
    return sourceWithManifestMetadata({
      source: directSource, purpose, capabilities, requestTimeoutMilliseconds: remainingTimeoutMilliseconds,
      expectedDurationSecondsValue,
    });
  }
  if (inspection.isDefinitivelyUnavailable || purpose === "playback" && inspection.requestFailed) return null;
  const durationSeconds = inspection.durationSeconds;
  return {
    ...source,
    ...(inspection.playbackUrl ? { url: inspection.playbackUrl } : {}),
    ...(durationSeconds == null ? {} : { durationSeconds }),
    playbackValidated: inspection.playbackValidated,
    manifestQualityHeights: inspection.manifestQualityHeights || [],
  };
}

async function inspectHlsVideoOnDemandManifestDuration({
  manifestUrl,
  requestHeaders,
  expectedDurationSecondsValue,
  purpose,
  capabilities,
  requestTimeoutMilliseconds,
}) {
  let currentManifestUrl = manifestUrl;
  let manifestQualityHeights = [];
  let repairedProxyVariant = false;
  const probeTimeoutMilliseconds = Math.min(
    requestTimeoutMilliseconds,
    purpose === "download"
      ? MEDIA_MANIFEST_DOWNLOAD_PROBE_TIMEOUT_MILLISECONDS
      : MEDIA_MANIFEST_PLAYBACK_PROBE_TIMEOUT_MILLISECONDS,
  );
  const probeDeadlineMilliseconds = Date.now() + probeTimeoutMilliseconds;
  try {
    for (
      let manifestDepth = 0;
      manifestDepth < MAXIMUM_HLS_MANIFEST_DEPTH;
      manifestDepth += 1
    ) {
      const response = await requestMediaManifestWithRedirects({
        manifestUrl: currentManifestUrl,
        requestHeaders,
        capabilities,
        deadlineMilliseconds: probeDeadlineMilliseconds,
        acceptHeader: "application/vnd.apple.mpegurl,application/x-mpegURL,*/*",
      });
      if (!response.ok) {
        return manifestDurationInspection(
          null,
          isDefinitivelyUnavailableMediaStatus(response.status),
        );
      }
      const manifestBody = String(response.body || "");
      if (!manifestBody.startsWith("#EXTM3U")) {
        return manifestDurationInspection();
      }
      const durationSeconds = mediaPlaylistDurationSeconds(manifestBody);
      if (durationSeconds != null) {
        if (purpose === "download") {
          return { ...manifestDurationInspection(durationSeconds),
            playbackUrl: repairedProxyVariant ? currentManifestUrl : null };
        }
        // Apply the same rounded-duration rule used when publishing candidates.
        // A rejected source cannot play, so probing its segment only delays fallback.
        if (!isSourceDurationAccepted({
          duration_seconds: roundedPositiveIntegerOrNull(durationSeconds),
        }, expectedDurationSecondsValue)) {
          return manifestDurationInspection(durationSeconds);
        }
        const segmentUrl = firstHlsMediaSegmentUrl(
          manifestBody,
          String(response.url || currentManifestUrl),
        );
        if (!segmentUrl) return manifestDurationInspection(null, true);
        const segmentResponse = await requestMediaManifestWithRedirects({
          manifestUrl: segmentUrl,
          requestHeaders,
          capabilities,
          deadlineMilliseconds: probeDeadlineMilliseconds,
          acceptHeader: "video/mp2t,video/mp4,application/octet-stream,*/*",
          additionalHeaders: { Range: "bytes=0-4095" },
          responseType: "base64",
        });
        return { ...manifestDurationInspection(
          durationSeconds,
          !segmentResponse.ok || !String(segmentResponse.body || "").length,
          segmentResponse.ok && String(segmentResponse.body || "").length > 0,
        ), manifestQualityHeights: repairedProxyVariant ? [] : manifestQualityHeights,
          playbackUrl: repairedProxyVariant ? currentManifestUrl : null };
      }
      if (manifestDepth === 0) manifestQualityHeights = hlsManifestQualityHeights(manifestBody, String(response.url || currentManifestUrl));
      const childManifestUrl = firstHlsChildManifestUrl(
        manifestBody,
        String(response.url || currentManifestUrl),
        capabilities.preferredPlaybackHeight,
      );
      if (!childManifestUrl) {
        return manifestDurationInspection();
      }
      const childAddress = new URL(childManifestUrl);
      const parentAddress = new URL(currentManifestUrl);
      if (childAddress.protocol === "http:" && parentAddress.origin === BINGR_ANIME_PROXY_ORIGIN &&
          childAddress.hostname === parentAddress.hostname && childAddress.pathname === "/proxy/m3u8") {
        // This proxy emits its own variant using HTTP. Browsers upgrade it, while
        // Android correctly blocks it. Return the verified HTTPS leaf as well as
        // probing it, so the player never reloads the broken master. Only flatten
        // a single self-contained variant; preserve alternate audio/quality masters.
        if ((manifestBody.match(/^#EXT-X-STREAM-INF:/gm) || []).length !== 1 ||
            /^#EXT-X-MEDIA:.*URI=/m.test(manifestBody)) {
          return { ...manifestDurationInspection(), requiresDirectAnimeManifest: true };
        }
        childAddress.protocol = "https:";
        repairedProxyVariant = true;
        currentManifestUrl = childAddress.href;
      } else {
        currentManifestUrl = childManifestUrl;
      }
    }
  } catch (_) {
    return { ...manifestDurationInspection(), requestFailed: true };
  }
  return manifestDurationInspection();
}

async function inspectDashManifestDuration({
  manifestUrl,
  requestHeaders,
  purpose,
  capabilities,
  requestTimeoutMilliseconds,
}) {
  const probeTimeoutMilliseconds = Math.min(
    requestTimeoutMilliseconds,
    purpose === "download"
      ? MEDIA_MANIFEST_DOWNLOAD_PROBE_TIMEOUT_MILLISECONDS
      : MEDIA_MANIFEST_PLAYBACK_PROBE_TIMEOUT_MILLISECONDS,
  );
  try {
    const response = await requestMediaManifestWithRedirects({
      manifestUrl,
      requestHeaders,
      capabilities,
      deadlineMilliseconds: Date.now() + probeTimeoutMilliseconds,
      acceptHeader: "application/dash+xml,application/xml,text/xml,*/*",
    });
    if (!response.ok) {
      return manifestDurationInspection(
        null,
        isDefinitivelyUnavailableMediaStatus(response.status),
      );
    }
    const manifestBody = String(response.body || "");
    if (!/<MPD\b/i.test(manifestBody)) {
      return manifestDurationInspection();
    }
    const durationMatch = manifestBody.match(
      /\bmediaPresentationDuration\s*=\s*["']([^"']+)["']/i,
    );
    return manifestDurationInspection(
      iso8601DurationSeconds(durationMatch && durationMatch[1]),
    );
  } catch (_) {
    return { ...manifestDurationInspection(), requestFailed: true };
  }
}

function manifestDurationInspection(
  durationSeconds = null,
  isDefinitivelyUnavailable = false,
  playbackValidated = false,
) {
  return { durationSeconds, isDefinitivelyUnavailable, playbackValidated };
}

function isDefinitivelyUnavailableMediaStatus(status) {
  const statusNumber = Number(status);
  // A failed media request is unavailable for this resolution, even if a later retry may recover.
  return statusNumber >= 400 && statusNumber < 600;
}

async function requestMediaManifestWithRedirects({
  manifestUrl,
  requestHeaders,
  capabilities,
  deadlineMilliseconds,
  acceptHeader,
  additionalHeaders = {},
  responseType = "text",
}) {
  let currentManifestUrl = manifestUrl;
  const visitedManifestUrls = new Set([String(manifestUrl)]);
  for (
    let redirectCount = 0;
    redirectCount <= MAXIMUM_MEDIA_REDIRECT_COUNT;
    redirectCount += 1
  ) {
    const remainingTimeoutMilliseconds = deadlineMilliseconds - Date.now();
    if (remainingTimeoutMilliseconds <= 0) {
      throw new Error("media_manifest_timeout");
    }
    const response = await withTimeout(
      capabilities.request({
        method: "GET",
        url: currentManifestUrl,
        scope: "media",
        timeout_milliseconds: remainingTimeoutMilliseconds,
        headers: {
          ...requestHeaders,
          // These hosts omit Vary: Origin while caching header-dependent playlists.
          // Revalidate old short playlists after adding the required website headers.
          ...(responseType !== "base64" &&
            BINGR_WEBSITE_MEDIA_HOSTS.has(new URL(currentManifestUrl).hostname.toLowerCase())
            ? { "Cache-Control": "no-cache" } : {}),
          Accept: acceptHeader,
          ...additionalHeaders,
        },
        response_type: responseType,
      }),
      remainingTimeoutMilliseconds,
    );
    const status = Number(response.status || 0);
    if (!MEDIA_REDIRECT_STATUS_CODES.has(status) || !response.location) {
      return response;
    }
    if (redirectCount === MAXIMUM_MEDIA_REDIRECT_COUNT) {
      return { ...response, ok: false };
    }
    let redirectedManifestUrl;
    try {
      redirectedManifestUrl = new URL(
        response.location,
        response.url || currentManifestUrl,
      ).href;
    } catch (_) {
      return { ...response, ok: false };
    }
    if (visitedManifestUrls.has(redirectedManifestUrl)) {
      return { ...response, ok: false };
    }
    visitedManifestUrls.add(redirectedManifestUrl);
    currentManifestUrl = redirectedManifestUrl;
  }
  return { ok: false, status: 0 };
}

function iso8601DurationSeconds(value) {
  const match = String(value || "").trim().match(
    /^P(?:(\d+(?:\.\d+)?)D)?(?:T(?:(\d+(?:\.\d+)?)H)?(?:(\d+(?:\.\d+)?)M)?(?:(\d+(?:\.\d+)?)S)?)?$/i,
  );
  if (!match) return null;
  const days = Number(match[1] || 0);
  const hours = Number(match[2] || 0);
  const minutes = Number(match[3] || 0);
  const seconds = Number(match[4] || 0);
  return positiveNumberOrNull(
    (((days * HOURS_PER_DAY) + hours) * MINUTES_PER_HOUR + minutes) *
      SECONDS_PER_MINUTE + seconds,
  );
}

function mediaPlaylistDurationSeconds(manifestBody) {
  if (
    !manifestBody.includes("#EXT-X-ENDLIST") &&
    !/#EXT-X-PLAYLIST-TYPE\s*:\s*VOD/i.test(manifestBody)
  ) {
    return null;
  }
  let durationSeconds = 0;
  let segmentCount = 0;
  manifestBody.split(/\r?\n/).forEach((line) => {
    const match = line.match(/^#EXTINF\s*:\s*([0-9]+(?:\.[0-9]+)?)/i);
    const segmentDurationSeconds = positiveNumberOrNull(match && match[1]);
    if (segmentDurationSeconds == null) return;
    durationSeconds += segmentDurationSeconds;
    segmentCount += 1;
  });
  if (segmentCount === 0 || durationSeconds <= 0) return null;
  return Math.round(durationSeconds * MILLISECONDS_PER_SECOND) /
    MILLISECONDS_PER_SECOND;
}

function hlsManifestVariants(manifestBody, parentManifestUrl) {
  const lines = manifestBody.split(/\r?\n/);
  const variants = [];
  for (let lineIndex = 0; lineIndex < lines.length; lineIndex += 1) {
    const declaration = lines[lineIndex].trim();
    if (!declaration.startsWith("#EXT-X-STREAM-INF:")) continue;
    const resolution = declaration.match(/RESOLUTION=\d+x(\d+)/i);
    for (let childIndex = lineIndex + 1; childIndex < lines.length; childIndex += 1) {
      const childAddress = lines[childIndex].trim();
      if (childAddress.startsWith("#EXT-X-STREAM-INF:")) break;
      if (!childAddress || childAddress.startsWith("#")) continue;
      try {
        variants.push({ url: new URL(childAddress, parentManifestUrl).href,
          height: resolution ? Number(resolution[1]) : 0 });
      } catch (_) { /* Ignore malformed candidates. */ }
      break;
    }
  }
  return variants;
}

function firstHlsChildManifestUrl(manifestBody, parentManifestUrl, preferredHeight = null) {
  const variants = hlsManifestVariants(manifestBody, parentManifestUrl);
  if (preferredHeight > 0) {
    const knownVariants = variants.filter(variant => variant.height > 0);
    knownVariants.sort((left, right) => Math.abs(left.height - preferredHeight) -
      Math.abs(right.height - preferredHeight) || left.height - right.height);
    if (knownVariants.length) return knownVariants[0].url;
  }
  return variants.length ? variants[0].url : "";
}

function firstHlsMediaSegmentUrl(manifestBody, parentManifestUrl) {
  const segmentAddress = manifestBody
    .split(/\r?\n/)
    .map((line) => line.trim())
    .find((line) => line && !line.startsWith("#"));
  if (!segmentAddress) return "";
  try {
    return new URL(segmentAddress, parentManifestUrl).href;
  } catch (_) {
    return "";
  }
}

function sourceDurationConfidence(stream, expectedDurationSecondsValue) {
  if (expectedDurationSecondsValue == null) {
    return DURATION_CONFIDENCE_UNFILTERED;
  }
  const actualDurationSeconds = positiveNumberOrNull(stream.duration_seconds);
  if (actualDurationSeconds == null) return DURATION_CONFIDENCE_UNKNOWN;
  const toleranceSeconds = Math.max(
    MINIMUM_DURATION_TOLERANCE_SECONDS,
    expectedDurationSecondsValue * DURATION_TOLERANCE_RATIO,
  );
  return Math.abs(actualDurationSeconds - expectedDurationSecondsValue) <= toleranceSeconds
    ? DURATION_CONFIDENCE_VALIDATED
    : DURATION_CONFIDENCE_REJECTED;
}

function isSourceDurationAccepted(stream, expectedDurationSecondsValue) {
  return sourceDurationConfidence(stream, expectedDurationSecondsValue) !==
    DURATION_CONFIDENCE_REJECTED;
}

function isValidatedDurationConfidence(durationConfidence) {
  return durationConfidence === DURATION_CONFIDENCE_UNFILTERED ||
    durationConfidence === DURATION_CONFIDENCE_VALIDATED;
}

function observationsWithAcceptedDuration(
  observations,
  streams,
  expectedDurationSecondsValue,
) {
  const streamList = [...streams];
  if (expectedDurationSecondsValue == null) return observations;

  return observations.map((observation) => {
    const serverStreams = streamList.filter((stream) =>
      stream.server === observation.server
    );
    const hasAcceptedDuration = serverStreams.some((stream) =>
      isSourceDurationAccepted(stream, expectedDurationSecondsValue)
    );
    if (serverStreams.length === 0 || hasAcceptedDuration) {
      return observation;
    }
    return {
      ...observation,
      successful: false,
      failure: "implausible_duration",
    };
  });
}

async function nextCompletedServerRequest({
  activeServerRequests,
  deadlineMilliseconds,
}) {
  const completedRequest = Promise.race(activeServerRequests.values());
  if (deadlineMilliseconds == null) return completedRequest;
  const remainingMilliseconds = deadlineMilliseconds - Date.now();
  if (remainingMilliseconds <= 0) return null;
  let timeoutIdentifier = 0;
  const deadlineResult = new Promise((resolve) => {
    timeoutIdentifier = setTimeout(() => resolve(null), remainingMilliseconds);
  });
  return Promise.race([completedRequest, deadlineResult]).finally(() => {
    clearTimeout(timeoutIdentifier);
  });
}

async function recordAggregatedServerResults(capabilities, observations) {
  if (typeof capabilities.recordServerResult !== "function") return;
  const providerFailureCategory = commonProviderFailureCategory(observations);
  for (const observation of observations) {
    await capabilities.recordServerResult(serverQualityObservationWireValue(
      observation,
      observation.successful
        ? "none"
        : providerFailureCategory || "server",
    ));
  }
}

function serverQualityObservationWireValue(observation, failureCategory) {
  return {
    provider: observation.provider,
    server: observation.server,
    successful: observation.successful,
    elapsed_milliseconds: observation.elapsedMilliseconds,
    failure: observation.failure,
    failure_category: failureCategory,
  };
}

function commonProviderFailureCategory(observations) {
  if (observations.length < 2 || observations.some((observation) => observation.successful)) {
    return "";
  }
  const firstFailure = String(observations[0].failure || "").trim().toLowerCase();
  const firstCategory = providerFailureCategory(firstFailure);
  if (!firstCategory) return "";
  const everyFailureMatches = observations.every((observation) => {
    const failure = String(observation.failure || "").trim().toLowerCase();
    return failure === firstFailure && providerFailureCategory(failure) === firstCategory;
  });
  return everyFailureMatches ? firstCategory : "";
}

function providerFailureCategory(failure) {
  if (failure === "http_401" || failure === "http_403") return "authentication";
  if (failure.startsWith("configuration_")) return "configuration";
  return "";
}

function buildResult({
  input,
  title,
  rankedServers,
  sourceByCandidateIdentity,
  validatedPlaybackCandidateIdentities = new Set(),
  logs,
  startedAt,
  resolutionResults = [],
  eligibleOnly = false,
  validatedPlaybackOnly = false,
}) {
  return {
    provider: "bingr",
    plugin: {
      id: globalThis.resolverPlugin.id,
      version: globalThis.resolverPlugin.version,
    },
    title,
    mode: String(input.ref || "").trim().startsWith("anime/") ? "bingr_anime" : "bingr_tmdb",
    durationMs: Math.max(0, Date.now() - startedAt),
    streams: input.purpose !== "download" && !String(input.ref || "").trim().startsWith("anime/")
      ? [...sourceByCandidateIdentity.values()]
      : orderedStreams(
      sourceByCandidateIdentity,
      rankedServers,
      input.purpose === "download" ? "download" : "playback",
      eligibleOnly,
      positiveNumberOrNull(input.expected_duration_seconds),
      validatedPlaybackCandidateIdentities,
      validatedPlaybackOnly,
    ),
    logs: logs.slice(),
    raw: {
      input: {
        reference: String(input.ref || ""),
        season: input.season || 0,
        episode: input.episode || 0,
      },
      servers: resolutionResults,
    },
  };
}

function isHighResolutionOnlyStream(stream) {
  const heights = String(stream.quality || "").match(/\d{3,4}/g) || [];
  return heights.length > 0 && heights.every((height) => Number(height) > 1080);
}

function orderedStreams(
  sourceByCandidateIdentity,
  rankedServers,
  purpose,
  eligibleOnly,
  expectedDurationSecondsValue,
  validatedPlaybackCandidateIdentities,
  validatedPlaybackOnly,
) {
  const serverOrder = new Map(
    rankedServers.map((server, index) => [server, index]),
  );
  const ordered = [...sourceByCandidateIdentity.entries()]
    .filter(([candidateIdentity]) => !validatedPlaybackOnly || purpose === "download" ||
      validatedPlaybackCandidateIdentities.has(candidateIdentity))
    .map(([, stream]) => stream)
    .filter((stream) => !eligibleOnly || isEligibleCdnStatus(stream.cdn_quality_status))
    .filter((stream) => !eligibleOnly || purpose === "download" ||
      !isHighResolutionOnlyStream(stream))
    .sort((left, right) => {
    const durationConfidenceDifference = durationConfidencePreference(
      sourceDurationConfidence(left, expectedDurationSecondsValue),
    ) - durationConfidencePreference(
      sourceDurationConfidence(right, expectedDurationSecondsValue),
    );
    if (durationConfidenceDifference !== 0) return durationConfidenceDifference;
    if (purpose === "playback") {
      const highResolutionDifference = Number(isHighResolutionOnlyStream(left)) -
        Number(isHighResolutionOnlyStream(right));
      if (highResolutionDifference !== 0) return highResolutionDifference;
    }
    const cdnStatusDifference = cdnStatusPreference(left.cdn_quality_status) -
      cdnStatusPreference(right.cdn_quality_status);
    if (cdnStatusDifference !== 0) return cdnStatusDifference;
    const cdnScoreDifference = Number(right.cdn_quality_score || 0) -
      Number(left.cdn_quality_score || 0);
    if (cdnScoreDifference !== 0) return cdnScoreDifference;
    const formatDifference = formatPreference(left.type, purpose) -
      formatPreference(right.type, purpose);
    if (formatDifference !== 0) return formatDifference;
    return (serverOrder.get(left.server) || 0) -
      (serverOrder.get(right.server) || 0);
  });
  return acceptedDurationStreams(
    ordered,
    expectedDurationSecondsValue,
    eligibleOnly,
  );
}

function acceptedDurationStreams(
  streams,
  expectedDurationSecondsValue,
  validatedDurationOnly,
) {
  return streams.filter((stream) => {
    const durationConfidence = sourceDurationConfidence(
      stream,
      expectedDurationSecondsValue,
    );
    return durationConfidence !== DURATION_CONFIDENCE_REJECTED &&
      (!validatedDurationOnly || durationConfidence !== DURATION_CONFIDENCE_UNKNOWN);
  });
}

function durationConfidencePreference(durationConfidence) {
  if (isValidatedDurationConfidence(durationConfidence)) return 0;
  if (durationConfidence === DURATION_CONFIDENCE_UNKNOWN) return 1;
  return 2;
}

function formatPreference(format, purpose) {
  if (purpose === "download") {
    if (format === "mp4") return 0;
    if (format === "hls") return 1;
    if (format === "dash") return 2;
    return 3;
  }
  if (format === "dash") return 0;
  if (format === "hls") return 1;
  if (format === "mp4") return 2;
  return 3;
}

function cdnStatusPreference(status) {
  if (status === "qualified") return 0;
  if (status === "unknown") return 1;
  if (status === "degraded") return 2;
  return 3;
}

function normalizedRanking(requestedRanking, coldStartOrder) {
  const serverSet = new Set(coldStartOrder);
  if (!Array.isArray(requestedRanking) || !requestedRanking.length) {
    return coldStartOrder.slice();
  }
  const rankingEntries = requestedRanking.map((entry) =>
    typeof entry === "string"
      ? { server: String(entry).trim().toLowerCase(), suppressed: false }
      : {
        server: String(entry && entry.server || "").trim().toLowerCase(),
        suppressed: entry && entry.suppressed === true,
      }
  );
  const suppressedServers = new Set(
    rankingEntries.filter((entry) => entry.suppressed).map((entry) => entry.server),
  );
  const requestedServers = rankingEntries
    .filter((entry) => !entry.suppressed)
    .map((entry) => entry.server);
  const ranked = [...new Set(requestedServers)]
    .filter((server) => serverSet.has(server));
  coldStartOrder.forEach((server) => {
    if (!suppressedServers.has(server) && !ranked.includes(server)) ranked.push(server);
  });
  return ranked;
}

function normalizedExcludedServerNames(excludedServerNames) {
  if (!Array.isArray(excludedServerNames)) return new Set();
  return new Set(excludedServerNames
    .map((serverName) => String(serverName || "").trim().toLowerCase())
    .filter(Boolean));
}

function normalizedExcludedMediaHosts(excludedMediaHosts) {
  if (!Array.isArray(excludedMediaHosts)) return new Set();
  return new Set(excludedMediaHosts
    .map((mediaHost) => String(mediaHost || "").trim().replace(/\.+$/, "").toLowerCase())
    .filter(Boolean));
}

function configuredRequestTimeout(capabilities) {
  const configuredTimeout = Number(capabilities.serverRequestTimeoutMilliseconds);
  return Number.isInteger(configuredTimeout) && configuredTimeout > 0
    ? configuredTimeout
    : SERVER_REQUEST_TIMEOUT_MILLISECONDS;
}

function parseJson(body, message) {
  try {
    return JSON.parse(String(body));
  } catch (_) {
    throw new Error(message);
  }
}

function bingrApiHeaders() {
  return {
    Accept: "application/json",
    "Content-Type": "application/json",
    Referer: `${BINGR_SITE_ORIGIN}/`,
    "User-Agent": typeof navigator === "undefined"
      ? "Mozilla/5.0"
      : String(navigator.userAgent),
  };
}

function wait(capabilities, milliseconds) {
  return typeof capabilities.wait === "function"
    ? capabilities.wait(milliseconds)
    : new Promise((resolve) => setTimeout(resolve, milliseconds));
}

async function requestWithRetry({
  capabilities,
  request,
  timeoutMilliseconds,
  deadlineMilliseconds = null,
  attemptCount = API_REQUEST_ATTEMPT_COUNT,
}) {
  let lastError = null;
  const hasRetryBudget = () => deadlineMilliseconds == null ||
    Date.now() + API_REQUEST_RETRY_DELAY_MILLISECONDS < deadlineMilliseconds;
  for (let attemptNumber = 1; attemptNumber <= attemptCount; attemptNumber += 1) {
    try {
      const attemptTimeoutMilliseconds = deadlineMilliseconds == null
        ? timeoutMilliseconds
        : Math.min(timeoutMilliseconds, deadlineMilliseconds - Date.now());
      if (attemptTimeoutMilliseconds <= 0) throw new Error("server_timeout");
      const response = await withTimeout(
        capabilities.request({
          ...request,
          timeout_milliseconds: attemptTimeoutMilliseconds,
        }),
        attemptTimeoutMilliseconds,
      );
      if (Number(response.status) === 429) {
        // A real rejection belongs to this request. Do not fabricate failures for
        // later servers from a provider-wide persistent cooldown.
        return response;
      }
      if (
        !isRetryableResponseStatus(response.status) ||
        attemptNumber === attemptCount || !hasRetryBudget()
      ) {
        return response;
      }
    } catch (error) {
      lastError = error;
      if (error?.message === "resolution_finished") throw error;
      if (attemptNumber === attemptCount || !hasRetryBudget()) break;
    }
    await wait(capabilities, API_REQUEST_RETRY_DELAY_MILLISECONDS);
  }
  throw lastError || new Error("request_failed");
}

function isRetryableResponseStatus(status) {
  const statusNumber = Number(status);
  return statusNumber >= 500;
}

function withTimeout(promise, milliseconds) {
  let timeoutIdentifier;
  const timeout = new Promise((_, reject) => {
    timeoutIdentifier = setTimeout(
      () => reject(new Error("server_timeout")),
      milliseconds,
    );
  });
  return Promise.race([promise, timeout]).finally(() => {
    clearTimeout(timeoutIdentifier);
  });
}

const BINGR_API_BASE_URL = "https://api.bingr.one/api";
const BINGR_SITE_ORIGIN = "https://bingr.one";
// Anime servers are the live vidly.pro providers; each maps to one `provider` in the sources API.
const BINGR_ANIME_SERVER_ORDER = ["hoshi", "lamina", "mikazuki", "evion", "hikari", "ronin", "shogun"];
const VIDLY_ANIME_PROVIDER_ORDER = BINGR_ANIME_SERVER_ORDER;
// Cap on hardcoded seeds plus envelope-advertised extras queried per resolution; bounds fan-out time.
const VIDLY_ANIME_PROVIDER_LIMIT = 12;
const VIDLY_ANIME_ORIGIN = "https://vidly.pro";
const ANIME_METADATA_TIMEOUT_MILLISECONDS = 10_000;
const ANIME_SERVER_TIMEOUT_MILLISECONDS = 40_000;
const METADATA_CACHE_MILLISECONDS = 60 * 60 * 1000;
// The anime detail fetch still uses the shared bingr API/proxy helpers below; those hosts remain
// referenced by the manifest-inspection fallback shared with movie/TV resolution.
const BINGR_ANIME_PROXY_ORIGIN = "https://wormhole.vumeto.xyz";
const RESOLVER_EXECUTION_TIMEOUT_MILLISECONDS = 90_000;
const CONCURRENT_SERVER_REQUEST_COUNT = 3;
const TARGET_PLAYBACK_ELIGIBLE_CDN_COUNT = 1;
const TARGET_ELIGIBLE_CDN_COUNT = 2;
// Anime playback aims for a few distinct validated master candidates (all on the one streamrip.fun
// CDN) so the player's first-frame-timeout failover can advance past a transiently "unavailable"
// master to a live sibling. Kept small to bound the resolve fan-out time.
const ANIME_PLAYBACK_ELIGIBLE_CANDIDATE_COUNT = 3;
const SERVER_REQUEST_TIMEOUT_MILLISECONDS = 15_000;
const API_REQUEST_ATTEMPT_COUNT = 2;
const API_REQUEST_RETRY_DELAY_MILLISECONDS = 250;
const MAXIMUM_CONCURRENT_SOURCE_PROBE_COUNT = 3;
const MAXIMUM_HLS_MANIFEST_DEPTH = 2;
const BINGR_WEBSITE_MEDIA_HOSTS = new Set(["super.cinehub.one", "img.rousav.tech"]);
const BINGR_BROWSER_MEDIA_HOSTS = new Set(["img.animecurx.tech", "proxy.streamrip.fun"]);
const MEDIA_MANIFEST_PLAYBACK_PROBE_TIMEOUT_MILLISECONDS = 8_000;
const MEDIA_MANIFEST_DOWNLOAD_PROBE_TIMEOUT_MILLISECONDS = 15_000;
const MAXIMUM_MEDIA_REDIRECT_COUNT = 5;
const MEDIA_REDIRECT_STATUS_CODES = new Set([301, 302, 303, 307, 308]);
const MINIMUM_DURATION_TOLERANCE_SECONDS = 60;
const DURATION_TOLERANCE_RATIO = 0.2;
const MILLISECONDS_PER_SECOND = 1_000;
const SECONDS_PER_MINUTE = 60;
const MINUTES_PER_HOUR = 60;
const HOURS_PER_DAY = 24;
const SOURCE_DURATION_SEARCH_TIMEOUT_MILLISECONDS = 40_000;
const DURATION_CONFIDENCE_UNFILTERED = "unfiltered";
const DURATION_CONFIDENCE_VALIDATED = "validated";
const DURATION_CONFIDENCE_UNKNOWN = "unknown";
const DURATION_CONFIDENCE_REJECTED = "rejected";
// Official enabled movie/TV order verified on 2026-10-15; comingSoon entries stay excluded.
const BINGR_PLAYBACK_SERVER_ORDER = [
  "s40", "s70", "s80", "s81", "s62", "s63", "s30",
  "s60", "s61", "s31", "s3",
];
const BINGR_DOWNLOAD_SERVER_ORDER = [
  "s40", "s70", "s80", "s81", "s62", "s63", "s30",
  "s60", "s61", "s31", "s3",
];
const BLOCKED_MEDIA_HEADERS = new Set([
  "connection",
  "content-length",
  "host",
]);
