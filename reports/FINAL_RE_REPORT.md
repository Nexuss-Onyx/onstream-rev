# Final Reverse-Engineering Report — OnStream v1.3.0 (Dec 2026)

Target: `OnStream-v1.3.0Dec2026.apk` · package `com.community.newroom` · versionName `os.3.0.15.5000.03` · versionCode `50050003` · minSdk 24 / targetSdk 35 · SHA-256 `7606d3b365b7f55adc6c8f399a5d9debb24e46668cd828211de4fe6aaa7adcba` (verified against `re_artifacts/meta/apk.sha256`).

## Scope

Answer, with file/binary-level evidence, two questions:

1. What platform is used to fetch movie information, details, photos, and recommendations?
2. What is used to stream movies and subtitles if available?

Plus: document the resolver architecture (15 bundled providers), crypto/protection layers, and produce a security rating — all reproducible from this repository. Out of scope: runtime traffic capture (blocked, see `reports/RUNTIME_CAPTURE_GUIDE.md`), full native disassembly of `libmymoviebox.so`, and behavior of remote servers.

## Methodology

- **Evidence-first labeling**: every claim is `CONFIRMED` (file/method/binary evidence), `INFERRED` (strong circumstantial evidence), or `DISPROVEN`/`BLOCKED`.
- **Tooling**: Python 3.11.2 + `androguard 4.1.4` + `capstone 5.0.9` (versions in `re_artifacts/meta/tool_versions.txt`; java/jadx/adb/frida unavailable).
- **Baseline re-validation**: SHA-256 re-check, `re_artifacts/scripts/baseline_inventory.py`, `re_artifacts/scripts/resolver_integrity.py` (15/15 hashes match) — all re-run in this session.
- **Targeted decompilation**: obfuscated app code lives in package `AB` (11,577 classes); classes were located by const-string scanning (`re_artifacts/scripts/dex_scan.py`) and decompiled individually with `re_artifacts/scripts/dex_decompile.py` (DecompilerDAD) into `re_artifacts/jadx/snippets/`.
- **Resolver analysis**: read the 15 bundled scripts + `manifest.json` directly (they are self-documenting with header comments).
- **Native analysis**: ELF symbol tables (`nm`-style listings) captured in `re_artifacts/meta/native_symbols_*`; string scans in `re_artifacts/meta/native_strings_hits.txt`.
- **No fabricated runtime data**: runtime phase blocked; blocker documented with exact reproduction steps.
- **Secret hygiene**: all generated artifacts redact the MovieBox Gateway secret and provider keys; baseline `decoded/` files stay byte-exact for hash verification.

## Metadata Platform

**The app's movie information, details, photos, and recommendations come from the OneRoom/Aoneroom `wefeed-mobile-bff` HTTP API** — primary base `https://api6.aoneroom.com`, failover `api4sg/api5/api4/api3.aoneroom.com`, novelhub on `https://applet-api.aoneroom.com`, gated mirror `https://api.filmdoos.com` (+ `https://api.mbx1232026.com` configured), analytics on `https://analytics.filmdoos.com`. All requests are signed (`x-tr-signature = <ts>|2|HmacMD5hex(METHOD\npath)`). Detail = `GET /wefeed-mobile-bff/subject-api/get?host=moviebox.ph&subjectId=…`; recommendations are **server-side** (`POST …/detail-rec` with `DetailRecommendationRequestDto(subjectId,page,perPage=9)`, `POST …/daily-movie-rec`); photos are DTO fields (`posterImageUrl`, `backdropImageUrl`, `coversByContentId`, …) served from `pbcdn.aoneroom.com` (artwork) with `macdn.aoneroom.com` as placeholder media host and `picsum.photos/seed/` as fallback generator. **TMDB is not the app's catalog source** (zero `themoviedb` strings in DEX); it is the shared identity key (`new_ref={type,tmdb}`) used by third-party resolver scripts, with direct TMDB calls only inside `cinecat.js`/`67movies.js`. Full evidence: `reports/METADATA_PLATFORM_FINDINGS.md`. CONFIRMED throughout except mirror failover ordering (INFERRED).

## Streaming and Subtitles

Movies stream through **AndroidX Media3/ExoPlayer** (HLS `.m3u8`, DASH `.mpd`, direct MP4, RTMP/RTSP; hardware codecs + FFmpeg software decoders via `libmedia3ext.so`/nextlib). Two data planes feed it:

1. **MovieBox-primary**: signed Aoneroom `play-info[/v2]` + `subject-api/resource` → streams on `sacdn.hakunaymatata.com` (authorized; `macdn.aoneroom.com` placeholder), manifests `index_web.mpd` / `local.m3u8`, handed over by `PlaybackHandoffService` (exported foreground service; also speaks binder interface `com.moviebox.bridge.IPlaybackClient`).
2. **Third-party resolvers**: 15 hash-pinned scripts run in a headless WebView at `https://resolver.local/` behind `AndroidResolverBridge` (bridge API 14; operations `resolve`/`listServers`/`prepare_session`/`media_response`; 256 KiB result cap), returning HLS/DASH/MP4 URLs + required headers.

Subtitles: Aoneroom caption endpoints (`get-stream-captions`, `get-ext-captions`, `caption-api/get-local-captions`) → `SubtitleDto` → `PlayerExternalSubtitleTrack(url, delay, timingKey, requestHeaders)` → ExoPlayer `externalSubtitleCues`; resolver-provided VTT/caption lists (movy, cinejoy, cinecat, 9anime, moviebox `ext_captions`); local files via `SubtitleFileProvider` (`FileProvider`, authority `<pkg>.subtitlefileprovider`); Media3 parses WebVTT/SRT/TTML/CEA-608/708/tx3g and can decrypt encrypted subtitle samples (key+IV). Full evidence: `reports/STREAMING_AND_SUBTITLE_FINDINGS.md`; per-provider table: `reports/RESOLVER_PROVIDERS.md`.

## Crypto and Protection Layers

| Layer | One-line summary (all CONFIRMED unless noted) |
|---|---|
| Java gateway signing | HmacMD5 `x-tr-signature` in `LAB/me;` with hardcoded 36-char gateway secret (redacted) |
| Native gateway signing | `MyMovieBox.nativeSign` → `sign_core`/`hmac_sha256` in `libmymoviebox.so` |
| Server-delivered config | `ResolverMovieBoxRuntimeConfigurationDto{base_url, gateway_secret, client_information, user_agent, authorization_token}` |
| Flixer runtime | pinned `img_data.js` + `img_data_bg.wasm` decode payloads; 64-hex `enhancementKey` + clock-signed secure headers |
| CineJoy | `crush.wasm` "lumen-gate-v2": ephemeral P-256 ECDH + HKDF-SHA256 + AES-256-GCM seal (from script doc; WASM not disassembled → detail INFERRED) |
| Movy | `mvm1` PRNG keystream XOR over base64url payload, magic `mvm1` |
| 67Movies | Vidfast multi-round custom cipher (RC4-family), Vidnest base64, Vsembed WASM decrypt, Vidlink keystream |
| 9anime | MegaPlay AES-256-CBC `enc` blob + HMAC-signed CDN `token` (hardcoded key/secret, redacted) |
| ReelShort | `play_info` AES-128-CBC → base64×2 → inflate → JSON (hardcoded key, redacted) |
| Bingr | `VIDLY_ANIME_ENVELOPE_SECRET` "v1." envelope stream cipher |
| YouTube | `ResolverBinaryEnvelopeDto` + PoToken/integrity endpoints; credentials native-side only |
| Integrity | manifest/script/WASM SHA-256 pinning (15/15), kill-switch, rollout buckets, `If-None-Match` revalidation |
| Subtitles | Media3 encrypted-subtitle samples require key+IV; signed-URL query redaction (`token`, `key-pair-id`, `x-amz-*`, `x-goog-*`) |
| DRM | ClearKey/Widevine parsers present in Media3; active content DRM INFERRED: none (resolvers emit DRM-free streams) |
| Pinning | app stack: INFERRED absent; mbridge ad SDK okhttp contains pinning code |

Details: `reports/CRYPTO_LAYERS.md`. Disproven leads: `VERSION_ONE_GATEWAY_SECRET` as a DEX string (JS-only), Retrofit as HTTP framework (empty stub).

## Security Rating

**4/10** (weak). Drivers: hardcoded shared gateway secret in DEX *and* resolver scripts (CONFIRMED, critical); additional hardcoded provider AES/HMAC/TMDB-key material; `addJavascriptInterface` on WebViews with remote base URLs; exported `PlaybackHandoffService` without permission; no app-level certificate pinning (INFERRED). Offsets: script/WASM hash pinning + kill-switch (strong), log/URL redaction helpers, targetSdk 35. Full rubric and dimension scores: `reports/SECURITY_RATING.md`.

## Evidence

Index with every referenced path: `reports/EVIDENCE_INDEX.md`. Key artifacts:

- Integrity: `re_artifacts/meta/apk.sha256`, `re_artifacts/meta/resolver_integrity.json`, `re_artifacts/meta/tool_versions.txt`
- Endpoint map: `re_artifacts/jadx/snippets/dex_endpoint_evidence.txt`
- Core decompilations: `re_artifacts/jadx/snippets/AB_me.java`, `AB_t01.java`, `AB_rZ0.java`, `AB_IN.java`, `AB_Ql2.java`, `AB_am2.java`, `AB_iF1.java`, `com_community_newroom_bridge_PlaybackHandoffService.java`, `com_community_newroom_data_resolver_ResolverJavascriptBridge.java`, `com_mymoviebox_natives_MyMovieBox.java`
- Resolver sources: `re_artifacts/decoded/assets/resolvers/*.js` + `manifest.json` (hash-pinned baseline)
- Native: `re_artifacts/meta/native_symbols_mymoviebox_arm64.txt`, `re_artifacts/decoded/lib/arm64-v8a/libmymoviebox.so`
- Runtime (prepared, not executed): `runtime_captures/frida/onstream_hooks.js`, `runtime_captures/network/README.md`
- Reproduction: `re_artifacts/scripts/dex_scan.py`, `re_artifacts/scripts/dex_decompile.py`, `python3 re_artifacts/scripts/resolver_integrity.py`, `bash scripts/ci_verify.sh`

Blockers: runtime capture blocked (no device/adb/frida; network restricted) — exact steps in `reports/RUNTIME_CAPTURE_GUIDE.md`; tracked in `reports/VERIFICATION_CHECKLIST.md`.
