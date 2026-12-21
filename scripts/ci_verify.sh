#!/usr/bin/env bash
# OnStream RE — CI verification (strengthened).
# Verifies baseline artifacts, required reports/headings/markers, evidence-index
# path reality, security-rating format, secret hygiene, and workflow wiring.
set -euo pipefail
cd "$(dirname "$0")/.."

fail=0
note() { echo "  ok: $1"; }
err()  { echo "MISSING/FAIL: $1"; fail=1; }

check_file() {
  if [ -f "$1" ]; then note "$1"; else err "$1"; fi
}

echo "== [1/7] baseline artifacts =="
for f in \
  HARNESS/AGENT_HARNESS_PROMPT.md \
  OnStream-v1.3.0Dec2026.apk \
  re_artifacts/meta/apk.sha256 \
  re_artifacts/meta/apk_file_list.txt \
  re_artifacts/meta/apk_inventory.json \
  re_artifacts/meta/AndroidManifest.xml.txt \
  re_artifacts/meta/manifest_components.txt \
  re_artifacts/meta/interesting_strings.txt \
  re_artifacts/meta/endpoint_strings.txt \
  re_artifacts/meta/resolver_integrity.json \
  re_artifacts/meta/native_symbols_mymoviebox_arm64.txt \
  re_artifacts/meta/native_symbols_media3ext_arm64.txt \
  re_artifacts/meta/native_strings_hits.txt \
  re_artifacts/meta/tool_versions.txt \
  re_artifacts/scripts/baseline_inventory.py \
  re_artifacts/scripts/resolver_integrity.py \
  re_artifacts/scripts/dex_scan.py \
  re_artifacts/scripts/dex_decompile.py \
  re_artifacts/decoded/assets/resolvers/manifest.json \
  re_artifacts/decoded/assets/resolvers/moviebox.js \
  re_artifacts/decoded/assets/resolvers/flixer.js \
  re_artifacts/decoded/lib/arm64-v8a/libmymoviebox.so \
  re_artifacts/decoded/lib/arm64-v8a/libmedia3ext.so \
  scripts/ci_verify.sh \
  .github/workflows/re-verify.yml; do
  check_file "$f"
done

# APK hash still matches recorded digest
if expected=$(cut -d' ' -f1 re_artifacts/meta/apk.sha256 2>/dev/null); then
  actual=$(sha256sum OnStream-v1.3.0Dec2026.apk | cut -d' ' -f1)
  if [ "$expected" = "$actual" ]; then note "apk sha256 matches"; else err "apk sha256 mismatch ($actual != $expected)"; fi
fi

# Resolver integrity (15 providers, all hashes match)
python3 - <<'PY' || exit 1
import json, pathlib, sys
p = pathlib.Path("re_artifacts/meta/resolver_integrity.json")
d = json.loads(p.read_text())
assert d["provider_count"] == 15, d["provider_count"]
assert d["all_hashes_match"] is True, d["all_hashes_match"]
print("  ok: resolver integrity 15/15")
PY

echo "== [2/7] required reports =="
for f in \
  reports/FINAL_RE_REPORT.md \
  reports/METADATA_PLATFORM_FINDINGS.md \
  reports/STREAMING_AND_SUBTITLE_FINDINGS.md \
  reports/RESOLVER_PROVIDERS.md \
  reports/CRYPTO_LAYERS.md \
  reports/SECURITY_RATING.md \
  reports/EVIDENCE_INDEX.md \
  reports/RUNTIME_CAPTURE_GUIDE.md \
  reports/VERIFICATION_CHECKLIST.md \
  runtime_captures/frida/onstream_hooks.js \
  runtime_captures/network/README.md; do
  check_file "$f"
done

SNIPPET_COUNT=$(find re_artifacts/jadx/snippets -type f \( -name '*.java' -o -name '*.txt' \) 2>/dev/null | wc -l)
if [ "$SNIPPET_COUNT" -ge 10 ]; then note "snippets ($SNIPPET_COUNT files)"; else err "re_artifacts/jadx/snippets (need >=10, got $SNIPPET_COUNT)"; fi

echo "== [3/7] FINAL_RE_REPORT headings =="
for h in "## Scope" "## Methodology" "## Metadata Platform" "## Streaming and Subtitles" \
         "## Crypto and Protection Layers" "## Security Rating" "## Evidence"; do
  if grep -qF "$h" reports/FINAL_RE_REPORT.md; then note "$h"; else err "FINAL_RE_REPORT heading: $h"; fi
done

echo "== [4/7] required question headings =="
if grep -qF "## What platform is used to fetch movie information, details, photos, and recommendations?" \
     reports/METADATA_PLATFORM_FINDINGS.md; then
  note "metadata question heading"
else
  err "METADATA_PLATFORM_FINDINGS question heading"
fi
if grep -qF "## What is used to stream movies and subtitles if available?" \
     reports/STREAMING_AND_SUBTITLE_FINDINGS.md; then
  note "streaming question heading"
else
  err "STREAMING_AND_SUBTITLE_FINDINGS question heading"
fi

echo "== [5/7] finding markers + security rating =="
if grep -rql "CONFIRMED" reports/ >/dev/null 2>&1; then note "CONFIRMED marker present"; else err "no CONFIRMED marker in reports/"; fi
if grep -rql "INFERRED" reports/ >/dev/null 2>&1; then note "INFERRED marker present"; else err "no INFERRED marker in reports/"; fi
if grep -qE "[0-9]{1,2}/10" reports/SECURITY_RATING.md; then note "x/10 rating present"; else err "no x/10 rating in SECURITY_RATING"; fi
if grep -qi "rubric" reports/SECURITY_RATING.md; then note "rubric present"; else err "no rubric in SECURITY_RATING"; fi

echo "== [6/7] EVIDENCE_INDEX references real files =="
python3 - <<'PY' || exit 1
import re, sys, pathlib, glob as globmod
text = pathlib.Path("reports/EVIDENCE_INDEX.md").read_text()
tokens = set(re.findall(r"`((?:re_artifacts|runtime_captures)/[^`]+)`", text))
if not tokens:
    print("MISSING: EVIDENCE_INDEX has no re_artifacts/runtime_captures references"); sys.exit(1)
bad = []
n_re = n_rt = 0
for t in sorted(tokens):
    t = t.strip()
    if t.startswith("re_artifacts/"): n_re += 1
    if t.startswith("runtime_captures/"): n_rt += 1
    if "*" in t:
        if not globmod.glob(t): bad.append(t)
    elif not pathlib.Path(t).exists():
        bad.append(t)
if bad:
    for b in bad: print("MISSING: EVIDENCE_INDEX references nonexistent path:", b)
    sys.exit(1)
if n_re < 5 or n_rt < 1:
    print(f"MISSING: EVIDENCE_INDEX needs >=5 re_artifacts refs (got {n_re}) and >=1 runtime_captures ref (got {n_rt})")
    sys.exit(1)
print(f"  ok: EVIDENCE_INDEX paths all exist (re_artifacts={n_re}, runtime_captures={n_rt})")
PY

echo "== [7/7] secret hygiene =="
python3 - <<'PY' || exit 1
import re, sys, pathlib

# Needle derived at runtime from the baseline resolver (never embedded in this script).
mb = pathlib.Path("re_artifacts/decoded/assets/resolvers/moviebox.js").read_text(errors="replace")
m = re.search(r'VERSION_ONE_GATEWAY_SECRET\s*=\s*"([A-Za-z0-9]{20,})"', mb)
if not m:
    print("MISSING: could not derive gateway-secret needle from moviebox.js"); sys.exit(1)
needle = m.group(1)

scan_roots = [pathlib.Path("reports"), pathlib.Path("runtime_captures"), pathlib.Path("re_artifacts/jadx")]
files = [p for root in scan_roots if root.exists()
         for p in root.rglob("*") if p.is_file()]

generic = [
    ("private key",   re.compile(r"-----BEGIN [A-Z ]*PRIVATE KEY-----")),
    ("bearer token",  re.compile(r"(?i)bearer\s+[A-Za-z0-9._\-]{25,}")),
    ("jwt",           re.compile(r"\beyJ[A-Za-z0-9_\-]{20,}")),
    ("assigned secret", re.compile(
        r"(?i)\b(api[_-]?key|secret|password|token|authorization)\b\s*[:=]\s*[\"'][A-Za-z0-9+/=_\-]{24,}[\"']")),
    ("assigned hex",  re.compile(
        r"(?i)\b(secret|token|password)\b\s*[:=]\s*[0-9a-f]{40,}")),
]

leaks = []
for p in files:
    try:
        txt = p.read_text(errors="replace")
    except Exception:
        continue
    if needle in txt:
        leaks.append((str(p), "gateway-secret value"))
    for name, pat in generic:
        mm = pat.search(txt)
        if mm:
            leaks.append((f"{p} [{name}]", mm.group(0)[:60].replace("\n", " ")))

if leaks:
    for where, what in leaks:
        print("SECRET LEAK:", where, "->", what)
    sys.exit(1)
print(f"  ok: no secret material in reports/ runtime_captures/ re_artifacts/jadx ({len(files)} files scanned)")
PY

# Harness + workflow wiring
if ! grep -qF "bash scripts/ci_verify.sh" HARNESS/AGENT_HARNESS_PROMPT.md; then
  err "harness local verification command"
else
  note "harness verification command"
fi
if ! grep -qE "run: *bash scripts/ci_verify\.sh" .github/workflows/re-verify.yml; then
  err "workflow does not invoke scripts/ci_verify.sh"
else
  note "workflow invokes scripts/ci_verify.sh"
fi
[ -x scripts/ci_verify.sh ] || err "scripts/ci_verify.sh not executable"

if [ "$fail" -ne 0 ]; then
  echo "CI_VERIFY: FAIL"
  exit 1
fi
echo "CI_VERIFY: PASS"
