#!/usr/bin/env python3
"""Verify bundled resolver script hashes and summarize their URLs/endpoints."""
import hashlib
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
RES = ROOT / "re_artifacts" / "decoded" / "assets" / "resolvers"
OUT = ROOT / "re_artifacts" / "meta" / "resolver_integrity.json"

manifest = json.loads((RES / "manifest.json").read_text(encoding="utf-8"))
url_re = re.compile(r"""https?://[A-Za-z0-9._~:/?#\[\]@!$&'()*+,;=%${}\-\\]+""")
providers = []
for provider in manifest.get("providers", []):
    script_rel = provider.get("script_path", "").lstrip("/")
    script = ROOT / "re_artifacts" / "decoded" / script_rel
    if not script.exists():
        # Bundled assets are flattened under assets/resolvers/<id>.js.
        script = RES / f"{provider.get('id')}.js"
    digest = None
    size = None
    if script.exists():
        raw = script.read_bytes()
        digest = hashlib.sha256(raw).hexdigest()
        size = len(raw)
    urls = []
    if script.exists():
        text = script.read_text(encoding="utf-8", errors="replace")
        urls = sorted(set(url_re.findall(text)))
    providers.append({
        "id": provider.get("id"),
        "display_name": provider.get("display_name"),
        "playback_alias": provider.get("playback_alias"),
        "script_version": provider.get("script_version"),
        "manifest_sha256": provider.get("sha256"),
        "actual_sha256": digest,
        "hash_match": digest == provider.get("sha256"),
        "manifest_size_bytes": provider.get("size_bytes"),
        "actual_size_bytes": size,
        "min_bridge_api": provider.get("min_bridge_api"),
        "max_bridge_api": provider.get("max_bridge_api"),
        "supports_season_episode": provider.get("supports_season_episode"),
        "supports_server": provider.get("supports_server"),
        "runtime_resources": provider.get("runtime_resources", []),
        "urls": urls,
    })

result = {
    "manifest_version": manifest.get("manifest_version"),
    "channel": manifest.get("channel"),
    "issued_at": manifest.get("issued_at"),
    "expires_at": manifest.get("expires_at"),
    "new_ref_providers": manifest.get("new_ref_providers"),
    "provider_count": len(providers),
    "all_hashes_match": all(p["hash_match"] for p in providers),
    "providers": providers,
}
OUT.parent.mkdir(parents=True, exist_ok=True)
OUT.write_text(json.dumps(result, indent=2) + "\n", encoding="utf-8")
print(f"wrote={OUT}")
print(f"providers={len(providers)} all_hashes_match={result['all_hashes_match']}")
