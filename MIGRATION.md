# Migration notes

## Coming from three4g

three4g targets three.js release 108 and GWT; three4tea targets release 187 and TeaVM. Package and
class names are the same, so most code compiles after you change the dependency. What changes:

- **Loading three.js.** Call `ThreeResources.whenReady` before anything else, and serve the
  three.js files from the `org.webjars.npm:three` WebJar. three4g loaded three.js through GWT
  resources.
- **Geometry.** three.js removed `Geometry` in release 125. Use `BufferGeometry`, and the
  ready-made geometries such as `BoxGeometry`, which are now all buffer geometries.
- **Numbers.** Values that can have a fraction are `double`, not `float`. Code that passes `float`s
  still compiles; code that stores a result in a `float` needs a cast or a `double` variable.
- **Addons.** Controls and loaders from `examples/jsm`, such as `OrbitControls`, are separate
  modules. List them when you call `whenReady`, for example `List.of(OrbitControls.MODULE)`.
- **Everything three.js itself changed** between releases 108 and 187. The three.js
  [migration guide](https://github.com/mrdoob/three.js/wiki/Migration-Guide) lists it release by
  release.

## Changes in the current snapshot

These changes fix declarations that did not match three.js. They can break code that relied on the
old types:

- `float` became `double` throughout, except `float[]` for `Float32Array` data.
- `AnimationClip.duration`, `AnimationMixer.time` and `AnimationMixer.timeScale` are `double`.
- `Intersect.distance` is `double`; `Intersect.object` is an `Object3D`, because a ray can hit
  lines, points and sprites as well as meshes. `Intersect` also gains `normal`, `uv1` and
  `instanceId`.
- `Raycaster.params` is a `RaycasterParameters`, so `raycaster.params.Line.threshold` works.
- `Color.getHSL` takes and returns an `HSL`.
- `MaterialLoader.textures` and `setTextures` use a map from name to `Texture`, not an array.
- `LOD.raycast` returns nothing, as in three.js; `InterleavedBuffer.copyAt` takes an
  `InterleavedBuffer`; `WebGLRenderer.renderBufferDirect` has release 187's parameters.
- `KeyframeTrack.ValueTypeName` is a `String` on each track, not a static field.
- `setColor(int)` on materials now changes the existing `Color` instead of replacing it, and
  `setColor(Color)` copies the colour instead of sharing the object.
- `vertexColors` on material parameters is a `boolean`, as in three.js; it was an `int`.
- `HemisphereLight(int, int)` takes the ground colour as an `int`; it was a `float`.
- `Shape.getHoles` returned nothing useful before: it called itself until the stack overflowed. It
  now returns the holes.

## Moving to a new three.js release

1. Walk the three.js [migration guide](https://github.com/mrdoob/three.js/wiki/Migration-Guide) one
   release at a time; do not jump several in one change.
2. Change `three.version` in the root POM. `ThreeVersion` and the demos follow it.
3. Update the constants in `THREE` from the new release's exports.
4. Run the API audit against the new release (see [BUILDING.md](BUILDING.md)). Remove declarations
   that no longer exist, add replacements, and update `tools/audit-exceptions.json`.
5. Run `mvn install`: the browser tests open every demo and run the binding checks.
6. Maintainers also check the [projections demo](https://instanto-io.github.io/projections/),
   which is built from a separate, private repository.
7. Update [COMPATIBILITY.md](COMPATIBILITY.md) and this file.

The last update, from release 181 to 187, removed `AnimationClip.parseAnimation` and
`THREE.CubeUVReflectionMapping`, which three.js no longer has, and added the release 187
normal-packing and EAC texture constants.
