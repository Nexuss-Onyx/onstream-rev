# Evidence Index

Every path below was checked to exist at the time of writing (`bash scripts/ci_verify.sh` re-verifies).
Class names use DEX descriptor form; app code is obfuscated into package `AB` (11,577 classes), so
`LAB/me;` == decompiled file `AB_me.java`.

## 1. Baseline / integrity artifacts

| Path | What it proves |
|---|---|
| `OnStream-v1.3.0Dec2026.apk` | analysis target |
| `re_artifacts/meta/apk.sha256` | APK SHA-256 (`7606d3b3…adcba`), re-verified with `sha256sum` |
| `re_artifacts/meta/apk_file_list.txt` | APK entry inventory |
| `re_artifacts/meta/apk_inventory.json` | package `com.community.newroom`, version `os.3.0.15.5000.03` / 50050003, minSdk 24, targetSdk 35, 26 permissions, components, libs |
| `re_artifacts/meta/AndroidManifest.xml.txt` | decoded manifest (line 81: `PlaybackHandoffService` exported) |
| `re_artifacts/meta/manifest_components.txt` | component inventory (incl. `SubtitleFileProvider`, `PlaybackHandoffService`) |
| `re_artifacts/meta/interesting_strings.txt` | filtered DEX strings (DTO names, subtitle classes, bridge strings) |
| `re_artifacts/meta/endpoint_strings.txt` | HTTP(S) strings incl. `analytics.filmdoos.com`, `aoneroom` hosts |
| `re_artifacts/meta/resolver_integrity.json` | 15/15 resolver script SHA-256 match vs manifest |
| `re_artifacts/meta/native_symbols_mymoviebox_arm64.txt` | `sign_core`, `native_sign`, `hmac_sha256`, `get_sign_key_sha256`, `run_sign_selftest` |
| `re_artifacts/meta/native_symbols_media3ext_arm64.txt` | nextlib/FFmpeg decoder JNI exports |
| `re_artifacts/meta/native_strings_hits.txt` | `hmac_sha256`, FFmpeg JNI names |
| `re_artifacts/meta/tool_versions.txt` | tool versions + documented blockers (`adb/jadx/java/frida: not installed`) |

## 2. Scripts (reproducible analysis)

| Path | Purpose |
|---|---|
| `re_artifacts/scripts/baseline_inventory.py` | regenerates manifest inventory |
| `re_artifacts/scripts/resolver_integrity.py` | regenerates resolver hash audit |
| `re_artifacts/scripts/dex_scan.py` | class/method/string const scanner used for all const-string claims |
| `re_artifacts/scripts/dex_decompile.py` | targeted DecompilerDAD decompiler producing the snippets below |

## 3. Decompiled DEX snippets (`re_artifacts/jadx/snippets/`)

| Path | Key evidence |
|---|---|
| `re_artifacts/jadx/snippets/AB_me.java` | central HTTP client: base URLs, HmacMD5 `x-tr-signature`, wefeed endpoints, gateway secret (REDACTED in this file) |
| `re_artifacts/jadx/snippets/AB_t01.java` | 81-method API facade: search/trending/daily-movie-rec/captions/shorts |
| `re_artifacts/jadx/snippets/AB_rZ0.java` | `subject-api/get` (detail) + `season-info` with `host=moviebox.ph` |
| `re_artifacts/jadx/snippets/AB_IN.java` | `POST /wefeed-mobile-bff/subject-api/detail-rec` (recommendations) |
| `re_artifacts/jadx/snippets/AB_He.java` | Aoneroom failover list + provider capability map |
| `re_artifacts/jadx/snippets/AB_gu.java` | Filmdoos host/endpoint allowlist gate |
| `re_artifacts/jadx/snippets/AB_jg.java` | navigation routes (`player_stream_detail`, `home_category`, `detail_more_details`) |
| `re_artifacts/jadx/snippets/AB_Ql2.java` | headless WebView + `addJavascriptInterface(…, "AndroidResolverBridge")` |
| `re_artifacts/jadx/snippets/AB_am2.java` | injected bootstrap JS (operations, capabilities, 262144 cap) |
| `re_artifacts/jadx/snippets/AB_iF1.java` | resolver manifest validation (sha256 regex, rollout, kill-switch) |
| `re_artifacts/jadx/snippets/AB_Ce0.java` | script bundle verification ("Resolver runtime resource integrity check failed") |
| `re_artifacts/jadx/snippets/AB_Rd.java` | `GET /v2/resolvers/manifest` coroutine |
| `re_artifacts/jadx/snippets/AB_Fp1.java` | caller of `MyMovieBox.nativeSign(method, path, query, bodySha256, timestamp)` |
| `re_artifacts/jadx/snippets/AB_nl0.java` | gateway secret holder ("MovieBox Gateway secret must not be empty") |
| `re_artifacts/jadx/snippets/AB_xF1.java` | `ResolverMovieBoxRuntimeConfigurationDto` descriptor (`base_url`, `gateway_secret`, …) |
| `re_artifacts/jadx/snippets/AB_zF1.java` | that DTO's fields/toString |
| `re_artifacts/jadx/snippets/AB_aM.java` | fallback runtime config (base `api6.aoneroom.com` + secret REDACTED) |
| `re_artifacts/jadx/snippets/AB_Ym1.java` | `PlayerExternalSubtitleTrack` model |
| `re_artifacts/jadx/snippets/AB_w32.java` | `SubtitleDto` model |
| `re_artifacts/jadx/snippets/AB_MB1.java` | `ResolvedPlayerSubtitleTrack` |
| `re_artifacts/jadx/snippets/AB_QH1.java` | `RetainedDetailPlayerSurfaceState` (ExoPlayer + `externalSubtitleCues`) |
| `re_artifacts/jadx/snippets/AB_L32.java` | `subtitleUrl` holder + signed-query redaction (`token`, `key-pair-id`, `x-amz-*`, `x-goog-*`) |
| `re_artifacts/jadx/snippets/AB_Hb2.java` | encrypted-subtitle key/IV requirement (lines 585-596) |
| `re_artifacts/jadx/snippets/AB_ez0.java` | Media3 `HlsMediaSource$Factory` wiring |
| `re_artifacts/jadx/snippets/AB_Kd.java` | CDN assessment scoring (`sacdn.hakunaymatata.com` vs `macdn.aoneroom.com`) |
| `re_artifacts/jadx/snippets/AB_vm1.java` | `https://picsum.photos/seed/` fallback image builder (line 1280) |
| `re_artifacts/jadx/snippets/AB_QU.java` | `DetailRecommendationRequestDto(subjectId, page, perPage)` |
| `re_artifacts/jadx/snippets/AB_x82.java` | `ThirdPartyPortraitStreamDetailRecommendations` UI state |
| `re_artifacts/jadx/snippets/AB_Ej1.java` | okhttp listener keying `subject-api/play-info` timing |
| `re_artifacts/jadx/snippets/com_community_newroom_bridge_PlaybackHandoffService.java` | `IPlaybackClient` binder transact + `.subtitlefileprovider` FileProvider grant |
| `re_artifacts/jadx/snippets/com_community_newroom_bridge_SubtitleFileProvider.java` | `SubtitleFileProvider extends FileProvider` |
| `re_artifacts/jadx/snippets/com_community_newroom_data_resolver_ResolverJavascriptBridge.java` | full JS bridge API surface |
| `re_artifacts/jadx/snippets/com_mymoviebox_natives_MyMovieBox.java` | JNI declarations (`nativeSign`, `getHeadersV1/V2`) |
| `re_artifacts/jadx/snippets/com_mymoviebox_natives_NativeWrapper.java` | native wrapper stub |
| `re_artifacts/jadx/snippets/com_mymoviebox_models_client_RetrofitClient.java` | empty singleton (Retrofit lead disproven) |
| `re_artifacts/jadx/snippets/com_community_newroom_MovieBoxApplication.java` | app bootstrap: `resolvers/manifest.json` asset load, base-URL lists |
| `re_artifacts/jadx/snippets/dex_endpoint_evidence.txt` | endpoint → class/line map (curated) |
| `re_artifacts/jadx/snippets/resolver_moviebox_head.txt` | `moviebox.js` constants excerpt (secrets REDACTED) |
| `re_artifacts/jadx/snippets/resolver_bridge_js_excerpt.txt` | bootstrap JS bridge calls excerpt |

## 4. Resolver script evidence (`re_artifacts/decoded/assets/resolvers/`)

All 15 scripts + `re_artifacts/decoded/assets/resolvers/manifest.json` (hash source of truth):
`re_artifacts/decoded/assets/resolvers/moviebox.js`,
`re_artifacts/decoded/assets/resolvers/moviebox_shorttv.js`,
`re_artifacts/decoded/assets/resolvers/flixer.js`,
`re_artifacts/decoded/assets/resolvers/bingr.js`,
`re_artifacts/decoded/assets/resolvers/67movies.js`,
`re_artifacts/decoded/assets/resolvers/reelshort.js`,
`re_artifacts/decoded/assets/resolvers/animepahe.js`,
`re_artifacts/decoded/assets/resolvers/youtube.js`,
`re_artifacts/decoded/assets/resolvers/dramika.js`,
`re_artifacts/decoded/assets/resolvers/bollywood.js`,
`re_artifacts/decoded/assets/resolvers/9anime.js`,
`re_artifacts/decoded/assets/resolvers/netmirror.js`,
`re_artifacts/decoded/assets/resolvers/cinecat.js`,
`re_artifacts/decoded/assets/resolvers/cinejoy.js`,
`re_artifacts/decoded/assets/resolvers/movy.js`.

Supporting UI/config asset: `re_artifacts/decoded/assets/appTab.json` (pbcdn.aoneroom.com icon URLs).

## 5. Native artifacts

| Path | Key evidence |
|---|---|
| `re_artifacts/decoded/lib/arm64-v8a/libmymoviebox.so` | signing JNI (`sign_core`, `hmac_sha256`, `native_sign`) |
| `re_artifacts/decoded/lib/arm64-v8a/libmedia3ext.so` | FFmpeg-based Media3 decoders (nextlib) |
| `re_artifacts/decoded/lib/arm64-v8a/libavcodec.so` (+ `libavutil`, `libswresample`, `libswscale`) | bundled FFmpeg |
| `re_artifacts/decoded/classes.dex`, `re_artifacts/decoded/classes2.dex`, `re_artifacts/decoded/classes3.dex`, `re_artifacts/decoded/classes4.dex` | all DEX claims above |

## 6. Runtime capture artifacts (`runtime_captures/`)

| Path | State |
|---|---|
| `runtime_captures/frida/onstream_hooks.js` | ready-to-run hook script (Mac/nativeSign/bridge/WebView/MediaItem URL logging; secrets logged as lengths only) — **not yet executed** (blocker documented) |
| `runtime_captures/network/README.md` | why captures are blocked + exact steps + expected redacted artifact names |

No `*.httpflow.md` files exist yet — deliberately: runtime traffic was NOT captured and is NOT fabricated.

## 7. Reports

`reports/FINAL_RE_REPORT.md`, `reports/METADATA_PLATFORM_FINDINGS.md`, `reports/STREAMING_AND_SUBTITLE_FINDINGS.md`,
`reports/RESOLVER_PROVIDERS.md`, `reports/CRYPTO_LAYERS.md`, `reports/SECURITY_RATING.md`,
`reports/EVIDENCE_INDEX.md`, `reports/RUNTIME_CAPTURE_GUIDE.md`, `reports/VERIFICATION_CHECKLIST.md`.
