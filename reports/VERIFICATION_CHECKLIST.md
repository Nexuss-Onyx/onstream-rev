# Verification Checklist

Legend: [x] done & verified · [!] blocked (documented) · [~] partially verified

## Phase 1 — Baseline validation

- [x] `sha256sum OnStream-v1.3.0Dec2026.apk` matches `re_artifacts/meta/apk.sha256` (`7606d3b365b7f55adc6c8f399a5d9debb24e46668cd828211de4fe6aaa7adcba`)
- [x] `python3 re_artifacts/scripts/baseline_inventory.py` re-run OK → `apk_inventory.json`, `manifest_components.txt`, `AndroidManifest.xml.txt` regenerated
- [x] `python3 re_artifacts/scripts/resolver_integrity.py` → `providers=15 all_hashes_match=True`
- [x] Tool versions recorded: `re_artifacts/meta/tool_versions.txt` (Python 3.11.2, androguard 4.1.4, capstone 5.0.9; java/jadx/adb/frida absent)

## Phase 2 — Metadata platform

- [x] Endpoint strings located and mapped to decompiled classes → `re_artifacts/jadx/snippets/dex_endpoint_evidence.txt`
- [x] Base URLs + failover + Filmdoos gate decompiled → `AB_He.java`, `AB_me.java:112-116`, `AB_gu.java`
- [x] Detail/search/trending/recommendation call sites decompiled → `AB_rZ0.java`, `AB_t01.java`, `AB_IN.java`
- [x] Image DTO fields + CDN hosts + picsum fallback verified → `AB_Bm1.java`, `AB_vm1.java:1280`, `appTab.json`
- [x] TMDB presence/absence in DEX verified (`dex_scan.py strings 'themoviedb'` → empty)
- [~] Live API response shapes — [!] blocked (no device/network), see `reports/RUNTIME_CAPTURE_GUIDE.md`

## Phase 3 — Resolver / streaming / subtitles

- [x] Headless WebView + `AndroidResolverBridge` confirmed → `AB_Ql2.java`
- [x] Bridge API surface confirmed → `com_community_newroom_data_resolver_ResolverJavascriptBridge.java`, `AB_am2.java`
- [x] Manifest fetch/validate path confirmed → `AB_Rd.java`, `AB_me.java:1406`, `AB_iF1.java`, `AB_Ce0.java`
- [x] All 15 resolver scripts reviewed for identity/metadata/server/stream/subtitle columns → `reports/RESOLVER_PROVIDERS.md`
- [x] Media3 HLS/DASH/RTMP/RTSP + FFmpeg decoder evidence → `AB_ez0.java`, `native_strings_hits.txt`, `native_symbols_media3ext_arm64.txt`
- [x] Subtitle endpoints + models + FileProvider + encrypted-subtitle key/IV → `AB_t01.java:1267,3606`, `AB_me.java:2213`, `AB_Ym1.java`, `AB_w32.java`, `PlaybackHandoffService.java:255-285`, `AB_Hb2.java:585-596`
- [x] PlaybackHandoffService binder interface `com.moviebox.bridge.IPlaybackClient` → `PlaybackHandoffService.java` (`d()`), const-string scan of `LAB/ej1;`, `LAB/hj1;`
- [~] Exact resolver-result → MediaItem field wiring — INFERRED (see `reports/STREAMING_AND_SUBTITLE_FINDINGS.md`)
- [~] Which subtitle tracks actually render — [!] blocked (runtime)

### Const-string scan reproduction (used for DRM/subtitle/pin claims)

```bash
/tmp/opencode/onstream/venv/bin/python - <<'PY'
import logging, re; logging.basicConfig(level=logging.ERROR)
from androguard.core.dex import DEX; from pathlib import Path
pats=[re.compile(r'clearkey|widevine|Encrypted subtitles require',re.I),
      re.compile(r'Certificate pinning failure'), re.compile(r'shouldSuppressNativeSubtitles')]
for p in sorted(Path("re_artifacts/decoded").glob("classes*.dex")):
    d=DEX(p.read_bytes())
    for c in d.get_classes():
        for m in c.get_methods():
            code=m.get_code()
            if code is None: continue
            for ins in code.get_bc().get_instructions():
                if ins.get_name().startswith("const-string"):
                    v=ins.get_output()
                    for pat in pats:
                        if pat.search(v): print(p.name, c.get_name(), m.get_name(), v[:100])
PY
```

## Phase 4 — Native / crypto

- [x] `libmymoviebox.so` exports documented → `re_artifacts/meta/native_symbols_mymoviebox_arm64.txt`
- [x] Java JNI caller of `nativeSign` found → `AB_Fp1.java`
- [x] Java HmacMD5 `x-tr-signature` scheme documented → `AB_me.java:1718-1781`
- [x] Gateway secret locations identified (value REDACTED in all generated artifacts) → `AB_me.java`, `AB_aM.java`, `resolver_moviebox_head.txt`
- [x] Flixer WASM/JS runtime, CineJoy `crush.wasm`, Movy `mvm1`, 67Movies multi-scheme, ReelShort AES, 9anime AES+HMAC documented → `reports/CRYPTO_LAYERS.md`
- [~] Full disassembly of `sign_core` internals — INFERRED from symbols (capstone available; not required for layer table)
- [!] `VERSION_ONE_GATEWAY_SECRET` as a **DEX** string — DISPROVEN (exists only in resolver JS; Java names are `gateway_secret`/`gatewaySecret`)
- [!] Retrofit as HTTP framework — DISPROVEN (`retrofit2` absent; `RetrofitClient` is an empty stub)

## Phase 5 — Runtime verification

- [!] **BLOCKED**: no `adb`/device/emulator, no `frida`, no `java`; outbound network restricted to github/npm/pypi (documented in `re_artifacts/meta/tool_versions.txt` and `reports/RUNTIME_CAPTURE_GUIDE.md`)
- [x] Ready-to-run Frida script provided: `runtime_captures/frida/onstream_hooks.js`
- [x] Capture plan + redaction policy + expected artifact names: `runtime_captures/network/README.md`
- [x] No fabricated captures committed (directory contains only README)

## Deliverables

- [x] `reports/FINAL_RE_REPORT.md`
- [x] `reports/METADATA_PLATFORM_FINDINGS.md`
- [x] `reports/STREAMING_AND_SUBTITLE_FINDINGS.md`
- [x] `reports/RESOLVER_PROVIDERS.md`
- [x] `reports/CRYPTO_LAYERS.md`
- [x] `reports/SECURITY_RATING.md`
- [x] `reports/EVIDENCE_INDEX.md`
- [x] `reports/RUNTIME_CAPTURE_GUIDE.md`
- [x] `reports/VERIFICATION_CHECKLIST.md`
- [x] `scripts/ci_verify.sh` (strengthened)
- [x] `.github/workflows/re-verify.yml` (invokes verifier)
- [x] `re_artifacts/jadx/snippets/` (40+ targeted DEX/resolver excerpts)
- [x] `runtime_captures/frida/onstream_hooks.js`

## Secret hygiene

- [x] Generated snippets/reports contain no gateway secret / provider key values (verified by `bash scripts/ci_verify.sh`, whose secret needle is derived at runtime from `VERSION_ONE_GATEWAY_SECRET` inside `re_artifacts/decoded/assets/resolvers/moviebox.js` — the needle never appears in reports, scripts, or this checklist)
- [x] Baseline `re_artifacts/decoded/**` left byte-exact so `resolver_integrity.py` keeps passing (integrity > redaction for hash-pinned evidence; APK itself is the source)
- [x] `scripts/ci_verify.sh` scans `reports/` + `runtime_captures/` for leaked secret values (needle derived at runtime from `moviebox.js`, not embedded in the script) and for generic token/private-key patterns
