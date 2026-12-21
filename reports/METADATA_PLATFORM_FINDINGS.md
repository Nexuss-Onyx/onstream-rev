# Metadata / Details / Photos / Recommendations Platform — Findings

Date: 2026-12-21 (UTC) · APK: `OnStream-v1.3.0Dec2026.apk` (SHA-256 `7606d3b365b7f55adc6c8f399a5d9debb24e46668cd828211de4fe6aaa7adcba`, verified against `re_artifacts/meta/apk.sha256`)

## What platform is used to fetch movie information, details, photos, and recommendations?

**Answer (one line): The app's own catalog — movie/TV information, details, photos and recommendations — is served by the OneRoom/Aoneroom `wefeed-mobile-bff` HTTP API (primary host `https://api6.aoneroom.com`, failover hosts `api4sg/api5/api4/api3.aoneroom.com`, novelhub content on `https://applet-api.aoneroom.com`, with `https://api.filmdoos.com` / `https://api.mbx1232026.com` as configured mirrors), images are delivered from Aoneroom CDNs (`pbcdn.aoneroom.com` for artwork, `macdn.aoneroom.com`/`sacdn.hakunaymatata.com` for media) — TMDB is NOT the app's catalog source; it is used only as an identity/metadata service inside third-party resolver scripts.**

### Evidence table

| Claim | Status | Evidence |
|---|---|---|
| Catalog/detail/search endpoints live under `/wefeed-mobile-bff/subject-api/...` and are issued by decompiled classes `LAB/t01;`, `LAB/rZ0;`, `LAB/me;` | CONFIRMED | `re_artifacts/jadx/snippets/dex_endpoint_evidence.txt`; `AB_t01.java:2798` (search/v2), `AB_rZ0.java:204` (`GET /wefeed-mobile-bff/subject-api/get?host=moviebox.ph&subjectId=...`), `AB_rZ0.java:50` (season-info), `AB_me.java:2321` (subject-api/list), `AB_me.java:2389-2391` (play-info, play-info/v2) |
| Detail screen route is `player_stream_detail?subjectId={subjectId}&...`, list routes are `home_category`, `list_category_all`, `detail_more_details?subjectId={subjectId}` | CONFIRMED | `re_artifacts/jadx/snippets/AB_jg.java:84,123,124,197` (Compose navigation route registration) |
| Primary base URL is `https://api6.aoneroom.com`; failover list `[api4sg, api5, api4, api3].aoneroom.com`; `https://applet-api.aoneroom.com` used for applet/novelhub | CONFIRMED | `AB_me.java:112` (`this.A = "https://api6.aoneroom.com"`, `this.B = "https://applet-api.aoneroom.com"`), `AB_He.java:13` (failover list), `AB_z11.java` (host set incl. `api6sg/inmoviebox/test-mse-api` variants) |
| `https://api.filmdoos.com` is configured as a gated mirror for a fixed endpoint allowlist (`subject-api/bottom-tab`, `tab-operating`, `feedback/submit`, `feedback/upload`, `subject-api/trending/v2`) and for the MovieBox "Replacement API" | CONFIRMED (routing of specific requests to the mirror: INFERRED) | `AB_gu.java` (`AB.gu` allowlist gate over `api.filmdoos.com`/`test-api.filmdoos.com`), `AB_me.java:116` (`this.C = new AB.gu("https://api.filmdoos.com", true, false)`), `AB_me.java:3074` (Replacement API base-URL gate), `AB_me.java:3697` (feedback submit gate) |
| `https://api.mbx1232026.com` (and test variant) is an additional configured API base | CONFIRMED | `com_community_newroom_MovieBoxApplication.java:257,539`; const-string scan found `api.mbx1232026.com` / `test-api.mbx1232026.com` in classes `LAB/fs;`, `LAB/b00;`, `LAB/hI;` (see `dex_scan.py strings 'api\.mbx1232026'`) |
| Requests carry `host=moviebox.ph` query/header parameter (catalog-host selector) plus signed headers | CONFIRMED | `AB_t01.java` (numerous `new AB.Rf1("host", "moviebox.ph")`), `AB_IN.java` (detail-rec) |
| Trending / recommendations are **server-side** endpoints: `POST /wefeed-mobile-bff/subject-api/detail-rec` with `DetailRecommendationRequestDto(subjectId, page, perPage=9)`, `POST /wefeed-mobile-bff/subject-api/daily-movie-rec` with `DailyMovieRecommendationRequestDto(page=...)` | CONFIRMED | `AB_IN.java` (POST detail-rec body via `QU.Companion.serializer()`), `AB_QU.java` (DTO toString), `AB_t01.java:3223` (daily-movie-rec), `AB_kK.java` referenced by `dex_scan` (`DailyMovieRecommendationRequestDto(` string), `re_artifacts/meta/interesting_strings.txt` (DTO names) |
| Novel content recommendations: `POST /wefeed-applet-bff/novelhub/recomend/content-list` | CONFIRMED (path present; call site INFERRED) | `re_artifacts/meta/endpoint_strings.txt`, DEX strings via `dex_scan.py strings 'novelhub/recomend'` |
| Photos/artwork are fields of the same platform's DTOs (`posterImageUrl`, `posterImageThumbnail`, `backdropImageUrl`, `coverImageUrl`, `coversByContentId`, `nameImageUrl`, `heroImageUrl`, ...) parsed from `subject-api` responses | CONFIRMED | DEX string scan (`dex_scan.py strings 'posterImageUrl'`); `AB_Bm1.java` (toString containing `posterImageUrl=` / `backdropImageUrl=` — subject detail DTO); const-string scan places `coversByContentId=` in class `LAB/R50;->toString` |
| Image CDN hosts: `pbcdn.aoneroom.com` (posters/tab icons, e.g. `re_artifacts/decoded/assets/appTab.json` icon URLs), `macdn.aoneroom.com` (placeholder media host), `picsum.photos/seed/` used as a fallback seed-image generator | CONFIRMED | `re_artifacts/decoded/assets/appTab.json` (pbcdn icon URLs), `AB_Kd.java:118` (host check `macdn.aoneroom.com`), DEX string `https://pbcdn.aoneroom.com/image/...gif`, `AB_vm1.java:1280` (`https://picsum.photos/seed/` + seed + `/300/450`), `AB_gi1.java` (`imageUrlTransformer`) |
| Media (video) CDN hosts are distinct from artwork CDN: `sacdn.hakunaymatata.com` (authorized, scored higher) vs `macdn.aoneroom.com` (placeholder) | CONFIRMED | `AB_Kd.java` (DASH `.mpd` host scoring: `sacdn.hakunaymatata.com` score 2, `macdn.aoneroom.com` excluded), `re_artifacts/decoded/assets/resolvers/moviebox.js:25-26` (`AUTHORIZED_MEDIA_HOST`, `PLACEHOLDER_MEDIA_HOST`) |
| TMDB's role: identity service for resolver providers only (`new_ref = {type: movie|tv, tmdb: <id>}`), plus direct `api.themoviedb.org/3` call from `cinecat.js` (embedded read key) and a TMDB-compatible mirror `https://db.speedracelight.com/3` used by `67movies.js` for metadata | CONFIRMED | `re_artifacts/decoded/assets/resolvers/manifest.json` (`new_ref_providers`), `flixer.js`/`67movies.js`/`bingr.js`/`movy.js`/`cinejoy.js`/`cinecat.js` identity functions, `cinecat.js:202`, `67movies.js:2752` (`METADATA_API_BASE_URL`) |
| The app itself never calls `api.themoviedb.org` | CONFIRMED (absence) | DEX string scan: no `themoviedb` string in any `classes*.dex` (`dex_scan.py strings 'themoviedb'` → empty); only resolver JS assets contain it |
| Client/runtime configuration endpoints `/v2/client-config`, `/v2/resolvers/manifest?channel=stable`, `/v2/resolvers/killswitch` are served from the same Aoneroom platform | CONFIRMED | `AB_me.java:1103` (client-config), `AB_me.java:1406` + `AB_Rd.java` (resolvers/manifest with `If-None-Match`), `AB_me.java:1289` (killswitch) |
| Analytics/telemetry is a separate Filmdoos service: `https://analytics.filmdoos.com/v1/events/batch`, `/v1/tokens/issue` | CONFIRMED | `re_artifacts/meta/endpoint_strings.txt:714-716` |
| Recommendation row state `ThirdPartyPortraitStreamDetailRecommendations(posters=..., rows=...)` shows the detail screen can also render recommendation rows sourced from third-party (resolver-backed) content | INFERRED (class `LAB/x82;` is a UI-state holder; the data source of those rows is third-party series records, see `ThirdPartySeries*Record` in `data.local`) | `AB_x82.java` (toString), DEX strings `ThirdPartySeriesCandidateRecord`, `StoredSubjectSourcesRecord` |
| No runtime capture of live API traffic | BLOCKED | See `reports/RUNTIME_CAPTURE_GUIDE.md` §Blockers (no `adb`/device/emulator in this sandbox; outbound network restricted to github/npm/pypi) |

### Role summary: Aoneroom vs Filmdoos/MBX vs TMDB

- **Aoneroom (OneRoom) `wefeed-mobile-bff` — CONFIRMED: the platform.** All catalog, detail, season/staff, search, trending, daily-movie-rec, detail-rec, captions, play-info/resource (playback metadata) endpoints. DTO layer is `com.community.newroom.data.remote.dto.*` (full inventory in DEX strings, see `re_artifacts/meta/interesting_strings.txt`).
- **Filmdoos / MBX — CONFIRMED as configured mirrors + analytics + account/membership APIs** (`api.filmdoos.com`, `api.mbx1232026.com`, `analytics.filmdoos.com`; also `/api/v1/account/`, `/api/v1/membership/`, `/api/manifest/hls_playlist/` paths found by `dex_scan.py strings '/api/v1'`). The exact failover order between Aoneroom hosts and Filmdoos for a given request is INFERRED from `AB.He.a`/`AB.gu` construction, not observed at runtime.
- **TMDB — CONFIRMED: not used by the app for catalog data; used by resolver scripts as the shared identity key (and by `cinecat`/`67movies` for their own metadata lookups).**

### Recommendations: server-side or client-side?

**Server-side (CONFIRMED).** `detail-rec` and `daily-movie-rec` are POST requests carrying pagination DTOs to the Aoneroom backend; the client only renders returned items. There is no client-side scoring/recommendation algorithm in the DEX (no candidate class computes similarity locally; the only client-side "recommendation" artifacts are UI-state holders such as `LAB/x82;`). Resolver-based rows on the detail screen (if shown) are also assembled from server-provided third-party series records, not computed locally (INFERRED).

### Reproduction

```bash
python3 -m venv /tmp/opencode/onstream/venv && /tmp/opencode/onstream/venv/bin/pip install androguard capstone
/tmp/opencode/onstream/venv/bin/python re_artifacts/scripts/dex_scan.py strings 'wefeed-mobile-bff/subject-api'
/tmp/opencode/onstream/venv/bin/python re_artifacts/scripts/dex_decompile.py 'LAB/rZ0;' 'LAB/IN;' 'LAB/t01;' 'LAB/me;' 'LAB/He;' 'LAB/gu;'
grep -rn "api.themoviedb" re_artifacts/decoded/assets/resolvers/   # only cinecat.js
grep -rn "themoviedb" re_artifacts/meta/endpoint_strings.txt       # empty
```
