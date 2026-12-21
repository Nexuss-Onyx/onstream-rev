# Runtime Capture Guide

## Status: BLOCKED (documented, not bypassed)

This analysis workspace has **no Android runtime**:

| Requirement | State | Source |
|---|---|---|
| `adb` / device / emulator | not installed / none attached | `re_artifacts/meta/tool_versions.txt` |
| `frida` tooling | not installed | same |
| `java` / `jadx` | not installed (analysis done with Python `androguard 4.1.4` + `capstone 5.0.9`) | same |
| Outbound network | restricted to `github.com`, `codeload.github.com`, `api.github.com`, `registry.npmjs.org`, `pypi.org`, `files.pythonhosted.org` — provider/API hosts unreachable | sandbox policy |
| TLS interception | would require on-device CA install + trusting app network-security-config (resource `@7F140004`, not decoded) | `re_artifacts/meta/AndroidManifest.xml.txt:48` |

Therefore: **no live traffic was captured and none was fabricated.** All findings in `reports/` are static (`CONFIRMED` from files/binaries) with runtime-dependent parts marked `INFERRED` or `BLOCKED`.

## Ready-to-run procedure (on a suitable host)

### 1. Device prep

```bash
adb root || true
adb install -r OnStream-v1.3.0Dec2026.apk
# Magisk/userdebug or a rooted emulator (API 24–35) recommended for Frida spawn mode.
pip install frida-tools
```

### 2. Frida hooks (already written)

```bash
frida -U -f com.community.newroom -l runtime_captures/frida/onstream_hooks.js
```

The script logs, with secrets redacted to `<len=..>` and query tokens stripped:

- `javax.crypto.Mac` algo + key length (HmacMD5/HmacSHA256)
- `com.mymoviebox.natives.MyMovieBox.nativeSign / getHeadersV1 / getHeadersV2` arguments
- `java.net.URL` construction for `wefeed*`, `/v2/resolvers*`, `*.aoneroom.com`, `*.filmdoos.com`, `*.mbx1232026.com`
- `ResolverJavascriptBridge.requestAsync/requestStreamAsync/browserRequest*/cronetRequestAsync/movieBoxReplacementAsync/rankServersAsync/assessCdnHostsAsync/complete/emitResult/writePersistentValue`
- `android.webkit.WebView.loadDataWithBaseURL` (resolver base URLs)
- `androidx.media3.common.MediaItem$Builder.setUri` (final stream + subtitle URLs)

### 3. TLS capture (optional)

```bash
mitmproxy --mode transparent -w runtime_captures/network/onstream.flow
# install mitmproxy user CA on device; if the app rejects it, fall back to Frida SSL unpinning:
# (no app-level pinning was found — INFERRED — so a user CA should work once trusted)
```

Target hosts (from static analysis):

- metadata: `api6.aoneroom.com`, `api3/4/4sg/5/7/8.aoneroom.com`, `api.filmdoos.com`, `api.mbx1232026.com`, `applet-api.aoneroom.com`, `h5-api.aoneroom.com`
- resolver control: same hosts, paths `/v2/resolvers/manifest`, `/v2/resolvers/killswitch`, `/v2/client-config`
- analytics: `analytics.filmdoos.com` (`/v1/events/batch`, `/v1/tokens/issue`)
- resolver providers: `plsdontscrapemelove.flixer.gd`, `api.wing.st`, `api.wecollege.net`, `movy.sx`, `www.movy.sx`, `api.bingr.one`, `db.speedracelight.com`, `megaplay.buzz`, `animepahe.ch`, `anikototv.to`, `mobidetect.*` (netmirror), `www.reelshort.com`, `dramika.com`, `cinejoy.pk`, `cinecat.eu`, `67movies.gd`, `111movies.net`
- media CDNs: `sacdn.hakunaymatata.com`, `macdn.aoneroom.com`, `*.googlevideo.com`

### 4. Exercise the app (click path)

1. Cold start → capture tab config (`tab-operating`, `bottom-tab`) and home lists (`trending/v2`, `list`).
2. Open a movie detail → capture `subject-api/get`, `season-info`, `detail-rec`, images from `pbcdn.aoneroom.com`.
3. Press play (MovieBox source) → capture `play-info`/`resource`, signed `x-tr-signature` header shape, final `.mpd`/`.m3u8` on `sacdn.hakunaymatata.com`.
4. Press play on a third-party provider (e.g., "Aurora"/flixer, "Orbit"/67movies) → capture resolver manifest etag revalidation, WebView bridge traffic (Frida log), provider API calls, final stream URL + required headers (`Referer`, `Origin`, UA).
5. Enable subtitles → capture `get-stream-captions` / `get-ext-captions` / `caption-api/get-local-captions`, external track URL fetches (MediaItem hook), and confirm which tracks render.

### 5. Save redacted artifacts

Write flows to `runtime_captures/network/*.httpflow.md` per the naming table in
`runtime_captures/network/README.md`. Remove: `x-tr-signature` values, `authorization` headers,
cookies, `gateway_secret` material, device/ad IDs, account tokens. Keep: URL shapes, status codes,
JSON key structure (values of titles/ids may stay), header *names*.

### 6. Re-run verification

```bash
bash scripts/ci_verify.sh   # must print CI_VERIFY: PASS
```
