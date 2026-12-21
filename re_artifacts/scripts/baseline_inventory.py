#!/usr/bin/env python3
"""Baseline APK inventory for OnStream RE (no decompilation, no runtime claims)."""
import json
import zipfile
from pathlib import Path

from loguru import logger
logger.remove()

from androguard.core.apk import APK

ROOT = Path(__file__).resolve().parents[2]
APK_PATH = ROOT / "OnStream-v1.3.0Dec2026.apk"
OUT = ROOT / "re_artifacts" / "meta"
OUT.mkdir(parents=True, exist_ok=True)

apk = APK(str(APK_PATH))
with zipfile.ZipFile(APK_PATH) as zf:
    apk_names = zf.namelist()
manifest_xml = apk.get_android_manifest_axml().get_xml()
if isinstance(manifest_xml, bytes):
    manifest_xml = manifest_xml.decode("utf-8", errors="replace")
(OUT / "AndroidManifest.xml.txt").write_text(manifest_xml, encoding="utf-8")

inventory = {
    "apk": APK_PATH.name,
    "package": apk.get_package(),
    "version_name": apk.get_androidversion_name(),
    "version_code": apk.get_androidversion_code(),
    "min_sdk": apk.get_min_sdk_version(),
    "target_sdk": apk.get_target_sdk_version(),
    "compile_sdk": apk.get_apkinfo().get("compile_sdk") if hasattr(apk, "get_apkinfo") else None,
    "permissions": sorted(apk.get_permissions()),
    "activities": sorted(apk.get_activities()),
    "services": sorted(apk.get_services()),
    "receivers": sorted(apk.get_receivers()),
    "providers": sorted(apk.get_providers()),
    "dex_files": sorted(n for n in apk_names if n.endswith(".dex")),
    "native_libs": sorted(n for n in apk_names if n.startswith("lib/") and n.endswith(".so")),
    "resolver_scripts": sorted(
        n for n in apk_names
        if n.startswith("assets/resolvers/") and n.endswith(".js")
    ),
    "note": "Static inventory only; no runtime behavior is asserted.",
}
(OUT / "apk_inventory.json").write_text(json.dumps(inventory, indent=2) + "\n", encoding="utf-8")

components = []
for kind, values in (
    ("activity", inventory["activities"]),
    ("service", inventory["services"]),
    ("receiver", inventory["receivers"]),
    ("provider", inventory["providers"]),
):
    for value in values:
        components.append(f"{kind}\t{value}")
(OUT / "manifest_components.txt").write_text("\n".join(components) + "\n", encoding="utf-8")

print(f"inventory={OUT / 'apk_inventory.json'}")
print(f"components={OUT / 'manifest_components.txt'}")
print(f"manifest_dump={OUT / 'AndroidManifest.xml.txt'}")
