# Security Rating

Target: `OnStream-v1.3.0Dec2026.apk` (`com.community.newroom`, versionCode 50050003, minSdk 24, targetSdk 35, 26 permissions).

## Rating: 4/10

## Rubric

| Band | Score | Meaning |
|---|---|---|
| 9–10 | Excellent | No hardcoded secrets, strong pinning/attestation, least privilege, verified runtime protections |
| 7–8 | Good | Minor findings only; protections consistently applied |
| 5–6 | Fair | Some weaknesses (e.g., secrets in client, partial pinning) but layered defenses present |
| 3–4 | Weak | Hardcoded shared secrets, broad attack surface, protections inconsistent |
| 0–2 | Poor | Secrets in cleartext, no transport protections, trivially bypassable |

Scoring dimensions (each /10, weighted equally, then rounded):

| Dimension | Score | Basis |
|---|---|---|
| Transport security | 6 | HTTPS everywhere; no app-level certificate pinning found (INFERRED absent); mbridge ad SDK has pinning code unused by main stack |
| Secret handling | 2 | Hardcoded 36-char MovieBox Gateway secret in DEX (`AB/me;`, `AB/aM;`) **and** in `moviebox.js`/`moviebox_shorttv.js`; additional provider secrets hardcoded in resolver scripts (Megaplay AES+HMAC, ReelShort AES+sign, Bingr envelope, cinecat TMDB read key) — values redacted in this report |
| Code/asset integrity | 8 | Resolver scripts + WASM runtime resources SHA-256-pinned against manifest (15/15 verified), kill-switch + rollout buckets, `If-None-Match` manifest revalidation, self-update flow |
| Attack surface | 4 | Headless WebView with `addJavascriptInterface` (`AndroidResolverBridge`), website-session browser flows, **`PlaybackHandoffService` is `android:exported="true"`** (manifest line 81) exposing binder interface `com.moviebox.bridge.IPlaybackClient`, `allowBackup="true"`, 26 permissions incl. location/ads-ID, 7 exported components |
| Privacy/data hygiene | 7 | Log redaction regex for tokens, signed-URL param stripping (`AB/L32;`), `X-Client-Info` telemetry gated; analytics to `analytics.filmdoos.com` |
| Platform hygiene | 8 | targetSdk 35, minSdk 24, no debuggable flag observed in manifest decode, standard component export discipline (verify via `re_artifacts/meta/manifest_components.txt`) |
| **Overall (mean)** | **4** | (6+2+8+4+7+8)/6 = 4.17 → **4/10** |

## Findings driving the score

1. **CONFIRMED — Hardcoded shared gateway secret** (critical): the same secret signs production API requests from both Java (`HmacMD5`, `x-tr-signature`) and the bundled moviebox resolvers (`VERSION_ONE_GATEWAY_SECRET`). Anyone extracting the APK can forge signed requests. Location: `re_artifacts/jadx/snippets/AB_me.java` (redacted), `resolver_moviebox_head.txt` (redacted), full value only in baseline `decoded/` (kept byte-exact for integrity checks).
2. **CONFIRMED — Additional hardcoded provider secrets** in resolver scripts (see `reports/CRYPTO_LAYERS.md` rows 8–10): AES keys, HMAC token secrets, a TMDB read API key.
3. **CONFIRMED — JS bridge exposure**: `addJavascriptInterface` on a WebView whose base URL can be `https://flixer.gd/` (remote origin) — mitigated by `setBlockNetworkLoads` rules and script hash pinning, but any future supply-chain break of a pinned script yields full bridge API access (request proxying, persistent value read/write, website-session registration).
4. **CONFIRMED — Integrity strengths**: manifest/script/WASM SHA-256 pinning, channel/expiry/schema validation, kill-switch, attestation classes present, redaction helpers.
5. **INFERRED — No main-stack certificate pinning**; trust anchors are platform default + Conscrypt.
6. **INFERRED — DRM not used** for content (streams are plaintext HLS/DASH/MP4); protection is legal/obfuscation-based, not technical content encryption.
7. **CONFIRMED — Exported playback service**: `<service android:name="com.community.newroom.bridge.PlaybackHandoffService" android:exported="true">` (`re_artifacts/meta/AndroidManifest.xml.txt:81`) with no `android:permission` attribute — any installed app can invoke it; also `android:allowBackup="true"` and a `networkSecurityConfig` (resource `@7F140004`, contents not decoded in this repo → cleartext policy INFERRED from default-deny behavior of modern configs, not verified).

## What would raise the score

- Remove hardcoded gateway/`VERSION_ONE` secrets; derive per-installation keys via the existing attestation enrollment flow.
- Add certificate pinning for `*.aoneroom.com` / `*.filmdoos.com` (code exists in mbridge okhttp and could be reused).
- Restrict `AndroidResolverBridge` surface (deny `writePersistentValue`/`registerWebsiteSession` for remote-origin WebViews) and prefer WebViewAssetLoader over remote base URLs.
