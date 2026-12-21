# Runtime network captures — status

**Status: BLOCKED in this workspace.** No captures have been fabricated. This directory intentionally
contains only documentation until a device/emulator run is possible.

## Why blocked

1. No `adb` binary, no Android emulator/device in the analysis sandbox (`re_artifacts/meta/tool_versions.txt`: `adb: not installed`, `frida: not installed`, `java: not installed`).
2. Outbound network from the sandbox is restricted to `github.com`, `codeload.github.com`, `api.github.com`, `registry.npmjs.org`, `pypi.org`, `files.pythonhosted.org` — live API probing of `*.aoneroom.com` / provider hosts is impossible and was not attempted.
3. TLS interception would additionally require installing a CA on-device (and bypassing any network-security-config trust anchors).

## What to do on a real device (see `reports/RUNTIME_CAPTURE_GUIDE.md` for full steps)

- `frida -U -f com.community.newroom -l runtime_captures/frida/onstream_hooks.js`
- mitmproxy with a user CA (Android 7+ network security config permitting), target hosts:
  `api6.aoneroom.com`, `api[3-8].aoneroom.com`, `api.filmdoos.com`, `api.mbx1232026.com`,
  `analytics.filmdoos.com`, `h5-api.aoneroom.com`, `plsdontscrapemelove.flixer.gd`,
  `api.wing.st`, `api.wecollege.net`, provider hosts from `re_artifacts/decoded/assets/resolvers/*.js`.
- Save redacted flows here as `*.httpflow.md` with tokens/cookies/`x-tr-signature` values removed
  (the Frida script's `redact()` helper and the app's own `AB/L32;` stripping rules define what to mask).

## Expected artifact naming (once captured)

| File | Content |
|---|---|
| `metadata_detail.httpflow.md` | `subject-api/get` request/response shape (redacted) |
| `metadata_recommendations.httpflow.md` | `detail-rec` + `daily-movie-rec` shapes |
| `resolver_manifest.httpflow.md` | `/v2/resolvers/manifest?channel=stable` + etag |
| `resolver_moviebox_resolve.httpflow.md` | click → play-info/resource → final `.mpd`/`.m3u8` |
| `resolver_<provider>_resolve.httpflow.md` | one file per exercised provider |
| `subtitles.httpflow.md` | `get-stream-captions` / `get-ext-captions` + external track URLs |
