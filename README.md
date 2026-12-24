# OnStream v1.3.0 — Research & Reverse-Engineering Archive

This repository consolidates the OnStream study material and evidence artifacts. It is a research archive, not an application or Node.js backend project. No MoviesPro backend source, package manifest, or runtime credentials are included.

## Start here

- [`reports/FINAL_RE_REPORT.md`](reports/FINAL_RE_REPORT.md) — overall findings and evidence summary.
- [`reports/EVIDENCE_INDEX.md`](reports/EVIDENCE_INDEX.md) — artifact-to-claim index.
- [`reports/ONSTREAM_CLIENT_STUDY.md`](reports/ONSTREAM_CLIENT_STUDY.md) — client architecture, metadata, playback, and subtitle study consolidated from the MoviesPro notes.
- [`reports/API_INVENTORY.md`](reports/API_INVENTORY.md) — endpoint, resolver, DTO, and host inventory.
- [`reports/ONSTREAM_BOOTSTRAP_NO_TMDB.md`](reports/ONSTREAM_BOOTSTRAP_NO_TMDB.md) — startup and catalog behavior without TMDB configuration.

## Existing research reports

- [Metadata platform findings](reports/METADATA_PLATFORM_FINDINGS.md)
- [Streaming and subtitle findings](reports/STREAMING_AND_SUBTITLE_FINDINGS.md)
- [Resolver providers](reports/RESOLVER_PROVIDERS.md)
- [Crypto and protection layers](reports/CRYPTO_LAYERS.md)
- [Security rating](reports/SECURITY_RATING.md)
- [Runtime capture guide](reports/RUNTIME_CAPTURE_GUIDE.md)
- [Verification checklist](reports/VERIFICATION_CHECKLIST.md)

## Consolidation boundary

Three OnStream research documents from MoviesPro are consolidated into this repository's `reports/` directory. Their source-tree links were updated to the evidence already held here, and MoviesPro-specific implementation notes were removed. The MoviesPro backend, its Node.js files, `BACKEND_WIRING.md`, and the external-agent handoff prompt are not part of this research consolidation. The source repository is left unchanged for separate review.

## Evidence and verification

The APK, decoded artifacts, decompiled snippets, and analysis scripts are stored in `OnStream-v1.3.0Dec2026.apk`, `re_artifacts/`, and `runtime_captures/`. Static-analysis conclusions are evidence-linked; runtime capture is documented as outstanding rather than inferred.

Run the repository checks with `bash scripts/ci_verify.sh`.
