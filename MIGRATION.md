# Migration notes

## r181 → r187 (planned)

The first public baseline is three.js r181 (npm `0.181.1`). r187 is the current release as of
late 2026.

Checklist for the update:

- Run `tools/three-api-audit.py` against the r187 sources and review every reported member.
- Apply the official migration-guide steps r181 → r182 → … → r187.
- Re-check `THREE` constants and the `BufferGeometry`/material rename set.
- Rebuild and browser-test the sphere example and the `projections` demo.
- Update `three.version` in the parent POM and the webjar copy in the demo.
