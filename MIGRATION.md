# Migration notes

## Current baseline: r181

The first baseline is three.js r181 (`three@0.181.1`, November 2025). It is the release the current
declarations and the API audit target. Do not change the WebJar version without doing the steps
below.

## r181 → r187 (planned)

The current three.js release is r187 (October 2026). The update is a separate PR so the r181
baseline can be reviewed and released first.

1. Run `tools/three-api-audit.py` against the r187 sources and review every report.
2. Walk the official [migration guide](https://github.com/mrdoob/three.js/wiki/Migration-Guide)
   through r182, r183, r184, r185, r186 and r187. Do not jump the whole range in one edit.
3. Update the constants in `THREE` from the r187 exports.
4. Re-check the `BufferGeometry`, material and renderer members that changed; remove declarations
   that no longer exist and add the replacements used by the demo.
5. Rebuild the sphere demo and the `projections` demo, and run both in a browser.
6. Bump `three.version` and the WebJar in the demo POM, regenerate the site and update the
   compatibility notes.

Notable breaking changes to watch in the range include the r182 shadow-map deprecations and the
r183+ renderer/addon changes recorded in the official guide. The audit output, not memory, is the
source of truth for declarations.
