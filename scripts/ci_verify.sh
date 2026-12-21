#!/usr/bin/env bash
# OnStream RE — baseline CI scaffold.
# The delegated RE agent must strengthen this with final report checks.
set -euo pipefail
cd "$(dirname "$0")/.."

fail=0
check_file() {
  if [ ! -f "$1" ]; then
    echo "MISSING: $1"
    fail=1
  fi
}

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
  re_artifacts/scripts/baseline_inventory.py \
  re_artifacts/scripts/resolver_integrity.py \
  re_artifacts/decoded/assets/resolvers/manifest.json \
  re_artifacts/decoded/assets/resolvers/moviebox.js \
  re_artifacts/decoded/assets/resolvers/flixer.js \
  re_artifacts/decoded/lib/arm64-v8a/libmymoviebox.so \
  re_artifacts/decoded/lib/arm64-v8a/libmedia3ext.so \
  scripts/ci_verify.sh \
  .github/workflows/re-verify.yml; do
  check_file "$f"
done

python3 - <<'PY' || exit 1
import json, pathlib
p = pathlib.Path("re_artifacts/meta/resolver_integrity.json")
d = json.loads(p.read_text())
assert d["provider_count"] == 15, d["provider_count"]
assert d["all_hashes_match"] is True, d["all_hashes_match"]
PY

if ! grep -qF "bash scripts/ci_verify.sh" HARNESS/AGENT_HARNESS_PROMPT.md; then
  echo "MISSING: harness local verification command"
  fail=1
fi

[ -x scripts/ci_verify.sh ] || { echo "NOT EXECUTABLE: scripts/ci_verify.sh"; fail=1; }

if [ "$fail" -ne 0 ]; then
  echo "CI_VERIFY: FAIL"
  exit 1
fi

echo "CI_VERIFY: PASS (baseline scaffold; final reports pending)"
