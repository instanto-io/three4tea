# Migration notes

## Current baseline: r187

The project targets three.js **r187** (`three@0.187.0`, October 2026). The r181 baseline was updated
in a separate PR; this is now the release the declarations and API audit target.

## Updating to the next revision

1. Run `java tools/ThreeApiAudit.java` against the new sources and review every report.
2. Walk the official [migration guide](https://github.com/mrdoob/three.js/wiki/Migration-Guide)
   one release at a time. Do not jump several revisions in one edit.
3. Update the constants in `THREE` from the new exports.
4. Re-check the `BufferGeometry`, material and renderer members that changed; remove declarations
   that no longer exist and add the replacements used by the demo.
5. Rebuild the sphere demo and the `projections` demo, and run both in a browser.
6. Bump `three.version` and the WebJar in the demo POM, regenerate the site and update the
   compatibility notes.

The r181 → r187 update removed `AnimationClip.parseAnimation` (no longer in three.js) and
`THREE.CubeUVReflectionMapping` (removed from the exports), and added the r187 normal-packing and
EAC texture constants. The audit's remaining reports are known false positives: the math classes set
`isMatrix3`/`isVector*` on their prototypes, and several classes are internal/indirect exports.
