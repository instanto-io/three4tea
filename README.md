# three4tea

Java bindings for **three.js r181** in TeaVM applications, adapted from
[three4g](https://github.com/treblereel/three4g) 0.108, Dmitrii Tikhomirov's Apache-2.0
JsInterop wrapper for three.js r108 in GWT. It keeps three4g's
`org.treblereel.gwt.three4g` packages and class names.

**Incubating and private.** The API will change. The Maven artifact remains
`io.instanto:three4g-teavm` for source compatibility with the original GWT
`org.treblereel.gwt:three4g`; the packages stay `org.treblereel.gwt.three4g`. The
[projection demo](https://github.com/instanto-io/projections) lives in its own private repo so
this repository stays a focused library.

Target revision: **three.js r181** (npm `three@0.181.1`, late 2025). Upstream three4g targeted
r108 (2019), so this is a ~73-revision jump: BufferGeometry only, ES-module addons, modern
colour management, the r170 Controls API and WebGL 2 only. Moving to the current r187 is tracked
as a separate change; see `MIGRATION.md` when it lands.

## How it is built

`three4g-teavm/src/main/java` holds three4g's JsInterop declarations, brought up to r181.
At build time teavm-compat's source adapter turns them into TeaVM JSO classes, as
[Tealeaf](https://github.com/instanto-io/tealeaf) does for gwty-leaflet.
`three4g-teavm/upstream.json` records the sources jar the port started from and the
files left out of it.

What changed from three4g 0.108, so far:

- **The old geometry model is gone.** three.js r125 removed `Geometry` and `Face3`; each
  `*BufferGeometry` is now the `*Geometry` of the same name, built on `BufferGeometry`.
  `BufferGeometry` follows r181: `setAttribute`, `deleteAttribute` and `hasAttribute`,
  and no conversions from the old model.
- **Renames:** `Math` is `MathUtils`, `DataTexture2DArray` is `DataArrayTexture`.
- **Out of core:** text and parametric geometry, the font loader and some helpers moved to
  three.js's addons; the light probes, the immediate render object, WebVR and
  `Float64BufferAttribute` were removed. They are not bound here yet.
- **Numbers are primitive.** three4g declared some members as `Number`. In GWT a boxed
  number is a JavaScript number; in TeaVM it is a Java object, so those members are
  `double`, `int` or `boolean` here. Since TeaVM 0.17, teavm-compat passes boxed values
  to JavaScript as primitives, but primitive declarations say what three.js takes:
  `PolarGridHelper` takes its two colours as `Color`, `int` or `String`, like
  `GridHelper`, and the interpolants take `float[]`.
- **Loading:** three4g injected the r108 script from a GWT `ClientBundle`.
  `ThreeResources` imports r181's ES module instead (see below).

- **Members follow r181.** Members three.js removed are gone (the materials' `skinning`,
  `morphTargets` and `lights` flags, the renderer's gamma settings, the colour gamma
  conversions and others), and renamed ones take their new names: `setUsage` and `usage`
  for `setDynamic` and `dynamic`, `addUpdateRange` for `updateRange`, `colorSpace` and
  `outputColorSpace` for the encodings, `invert()` for `getInverse(m)`, `applyMatrix4`,
  `isObject3D`, `setFromProjectionMatrix`, `isEmpty`, `instanceCount`, and the static
  `DEFAULT_UP`. Geometries keep their constructor arguments in `parameters`, as three.js
  always did, instead of also declaring them as fields.

- **The constants are r181's.** `THREE` is generated from the r181 module's numeric and
  string exports; `REVISION` is a string, and the colour-space, tone-mapping, shadow-map,
  texture-format and usage constants match r181 rather than r108.
- **The core surface now follows r181.** Added `Matrix2`, `CapsuleGeometry`,
  `InstancedMesh`, `Float16BufferAttribute`, `GLBufferAttribute`, `ShapeUtils`,
  `Source`, `Data3DTexture`, `CompressedArrayTexture`, `CompressedCubeTexture`,
  `ExternalTexture`, `FramebufferTexture`, `VideoFrameTexture`, `RenderTarget3D`,
  `WebGL3DRenderTarget`, `WebGLArrayRenderTarget`, `DataUtils`, `ImageUtils` and
  `TextureUtils`. `BufferAttribute` and its subclasses use primitive component values;
  `Texture` exposes `source`, colour-space, PMREM and render-target state; the standard
  and physical materials expose the r181 PBR members (sheen, transmission, iridescence,
  anisotropy, clearcoat maps, dispersion, IOR, attenuation and specular controls).
- **Render targets and shadows were realigned.** `RenderTarget` is the shared base,
  `WebGLRenderTarget` and `WebGLCubeRenderTarget` extend it, `LightShadow` carries the
  r181 update/intensity/blur members, and `WebGLShadowMap` has its correct name.
- **Still open.** `BatchedMesh`, `GLTFLoader` and the other addons,
  `PropertyBinding`/`PropertyMixer`, `WebXRController` and `WebGLUtils` are not bound yet.
  207 of the 219 core function/class exports now have a binding; the rest are those
  internals and addons, plus the `log`/`warn` console helpers. Add them when a demo or
  application needs them.

`tools/three-api-audit.py` lists the members declared here that a three.js release's
sources do not define; run it before moving to a new release. What it still reports for
r181 has been checked: objects such as `Cache` and `MathUtils`, addon classes such as
`OrbitControls`, internal types the renderer exposes, and properties three.js defines in
ways the script does not read.

- **Controls follow r170's model.** three.js gave its controls a `Controls` base class with
  `connect`, `disconnect` and `update(delta)`; it is bound in `extras.controls`, with the
  keys (now key names such as `"ArrowLeft"`), mouse buttons and touches it uses.
  `OrbitControls` is bound afresh for r181 in three4g's `extensions.controls` package. The
  rest of three4g's extensions, written for r108's `examples/js` scripts, are not ported.

Still to do: the addons listed above, browser tests for the paths the example does not
cover, and the r187 update. The Sarto-based projection demo is in
[instanto-io/projections](https://github.com/instanto-io/projections).

## Load three.js

The library brings in the three.js WebJar. Serve its `build/three.module.js`,
`build/three.core.js` and, for addons, `examples/jsm/` from your application, as
[the example's POM](three4g-demo/pom.xml) does, then wait for them:

```java
ThreeResources.whenReady(
    ThreeResources.DEFAULT_BASE_URL,
    List.of(),
    () -> start(),
    message -> showError(message));
```

`ThreeResources` imports three.js and copies its exports onto a global `THREE`, which the
bindings address. Addons are paths under the same directory, such as
`OrbitControls.MODULE`; an import map lets them import three.js by name, and their
exports join `THREE`:

```java
ThreeResources.whenReady(
    ThreeResources.DEFAULT_BASE_URL, List.of(OrbitControls.MODULE), ready, error);
```

## Repository layout

- `three4g-teavm` — the library, published as `io.instanto:three4g-teavm`.
- `three4g-demo` — the self-contained sphere example compiled with TeaVM.

The richer Sarto projection demo is kept separately in
[instanto-io/projections](https://github.com/instanto-io/projections).

## Build

Prerequisites:

- the Instanto TeaVM parent POM and snapshots (`instanto-org-pom`, `instanto-teavm-pom`);
- [teavm-compat](https://github.com/instanto-io/teavm-compat), installed locally;
- Java 17+ for the library, Java 21 for the TeaVM example;
- Node/npx for Terser in the example build.

```sh
mvn install
python3 -m http.server 8241 --bind 127.0.0.1 --directory three4g-demo/target/site
```

Open <http://127.0.0.1:8241/>: a slowly turning periodic box of lit spheres with a point
cloud, a grid and the box's edges. Drag to turn it and scroll to zoom: that is OrbitControls.
