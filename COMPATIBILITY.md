# Compatibility

## three.js

- **Release:** 187, npm `three@0.187.0`.
- **Renderer:** WebGL 2. Release 187 no longer supports WebGL 1, so the browser must support WebGL
  2. The WebGPU renderer and node materials are not bound.
- **Bound:** the scene graph, cameras, geometries, materials, textures, render targets, lights,
  renderers, animation, and the `OrbitControls`, `GLTFLoader`, `PCDLoader`, `SVGLoader` and
  `TeapotGeometry` addons.
- **Not bound yet:** `BatchedMesh`, most other addons in `examples/jsm`, the Draco, KTX2 and meshopt
  decoders, `PropertyBinding` and `PropertyMixer`, `WebXRController`, `WebGLUtils`, some text and
  parametric geometry and loader helpers, and several internal renderer types.
- **Matched pair:** the bindings and the three.js files must be the same release. If you point the
  page at a different release, run the API audit and the browser tests first.

## Java types for JavaScript numbers

JavaScript has one number type. The bindings use:

- `double` for any value that can have a fraction: positions, sizes, angles, times, distances,
  intensities;
- `int` for values that are always whole: counts, indices, pixel sizes of textures, hex colours
  such as `0x2da6d7`, and the constants in `THREE`;
- `float[]` only where three.js expects a `Float32Array`, as in `Float32BufferAttribute`.

`equals` methods such as `Vector3.equals(Vector3)` are three.js's own comparisons. They do not
override `Object.equals(Object)`, which still compares identity, so call them with the specific
type.

## TeaVM and GWT

three4tea works only with TeaVM. It is not a GWT library.

- **Your source code:** packages and class names are the same as three4g's
  (`org.treblereel.gwt.three4g`), so three4g code compiles where the members are bound. See
  [MIGRATION.md](MIGRATION.md) for the differences.
- **The artifact:** it holds TeaVM declarations and depends on TeaVM versions of the GWT libraries.
  It has no `.gwt.xml` module and does not work with the GWT compiler.
- **GWT users** should keep using [`org.treblereel.gwt:three4g`](https://github.com/treblereel/three4g),
  which targets three.js release 108.
- **Can one artifact serve GWT and TeaVM?** Not today. That would need two builds from the same
  declarations. three4tea builds for TeaVM only. It keeps three4g's names so your code moves across
  easily, but its JAR will not work in a GWT build.

## Java and the browser

- Java 17 or later to use the library; the project itself builds with Java 21.
- TeaVM's limits apply: no reflection-heavy frameworks and no class loaders, and resources must be
  visible to the TeaVM build.
- The bound classes are JavaScript objects, not ordinary Java objects: they have no Java fields of
  their own, and `toString`, `hashCode` and `equals(Object)` are the JavaScript defaults.
- Your application serves the three.js files; the library does not fetch them from a CDN.

## three4g

three4tea keeps three4g's package names, class names and Apache-2.0 licence on purpose. That is a
promise about source code, not a claim that every inherited member has been tried. The API audit
checks that every declared member exists in release 187; the exceptions are listed, with reasons,
in [`tools/audit-exceptions.json`](tools/audit-exceptions.json).
