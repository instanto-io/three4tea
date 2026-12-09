# Compatibility

## three.js

- **Target:** r187, npm `three@0.187.0` (late 2026).
- **Renderer:** WebGL 2. r187 removed the WebGL 1 compatibility path, so the browser must expose
  WebGL 2. WebGPU renderer and node materials are not bound.
- **Coverage:** The core scene graph, cameras,
  geometries, materials, textures, render targets, lights, renderers, animation, the OrbitControls,
  `GLTFLoader` and `PCDLoader` addons. The missing surface is listed below.
- **Not bound yet:** `BatchedMesh`, most other `examples/jsm` addons, the Draco, KTX2 and meshopt
  decoders, `PropertyBinding`/`PropertyMixer`, `WebXRController`, `WebGLUtils`, some text/parametric
  geometry and loader helpers, and a number of internal renderer types.
- **Version pin:** the runtime and the bindings are a matched pair. Do not point the WebJar at a
  different three.js revision without running the audit and the demo.

## TeaVM and GWT

three4tea is **TeaVM-only**. It is not a drop-in GWT artifact.

- **API/source compatibility:** packages and class names remain
  `org.treblereel.gwt.three4g`; three4g-shaped application code should compile where the members
  are bound.
- **Build/runtime compatibility:** the artifact is adapted to TeaVM JSO and depends on
  TeaVM/elemental2 compat libraries. `ThreeResources` imports ES modules through TeaVM JSO. There is
  no `.gwt.xml` module descriptor and no GWT compiler integration.
- **GWT users** should continue to use the upstream
  [`org.treblereel.gwt:three4g`](https://github.com/treblereel/three4g) artifact targeting r108.
- **Both at once?** That would need two build outputs from the shared declarations (or a dual
  adapter). The current project deliberately optimises for TeaVM and keeps the three4g API shape
  for migration, not for binary compatibility.

## Java and browser constraints

- Java 17+ to consume the library; the demo builds with Java 21.
- TeaVM's constraints apply: no reflection-heavy frameworks, no class loaders, and resources must
  be visible to the TeaVM build. JSO objects are JavaScript objects, not Java POJOs.
- Numbers are primitive (`double`, `int`, `boolean`) where TeaVM would otherwise box them.
- The application supplies static hosting for the three.js WebJar files; the library does not
  fetch them from a CDN by default.

## Upstream compatibility

The port keeps three4g's package names, class names and Apache-2.0 licence on purpose. That is a
source-compatibility promise, not a claim that every inherited member has been exercised. See the
main project notes for the r187 API audit and the list of intentional removals.
