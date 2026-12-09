# three4tea

**three.js r187 bindings for TeaVM.**

three4tea lets Java code compiled with [TeaVM](https://teavm.org/) drive
[three.js](https://threejs.org/) in the browser. It is the TeaVM continuation of
[three4g](https://github.com/treblereel/three4g), Dmitrii Tikhomirov's Apache-2.0 JsInterop wrapper
for three.js r108 in GWT. The packages and class names stay
`org.treblereel.gwt.three4g`, so existing three4g-shaped application code carries over.

> **Status: incubating.** Public source; the API may change and the artifact is not on Maven Central yet.
> **Target:** three.js **r187** (npm `three@0.187.0`, late 2026). See the
> [migration notes](MIGRATION.md) for the r181 → r187 baseline change.

## Why

- **A modern three.js baseline.** r187 is a 2026 release: BufferGeometry only, ES-module addons,
  modern colour management, the r170 Controls API and WebGL 2 only. Upstream three4g stopped at
  r108 (2019).
- **TeaVM, not GWT.** The sources are still JsInterop declarations, but the build adapts them to
  TeaVM JSO through [teavm-compat](https://github.com/instanto-io/teavm-compat). The result is a
  TeaVM-only build of the same declarations.
- **Source-shaped like three4g.** Kept packages and class names make the migration from three4g
  mostly mechanical for the parts that are bound.
- **A real API surface.** The core scene graph, renderers, materials, textures, animation and OrbitControls are bound and audited against r187;
  the gaps are listed in [COMPATIBILITY.md](COMPATIBILITY.md).

## Quick start

The artifact is not published yet. Install it locally with [BUILDING.md](BUILDING.md), then:

```xml
<dependency>
  <groupId>io.instanto</groupId>
  <artifactId>three4g-teavm</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>
```

Load three.js once, then create the scene. `ThreeResources` imports the r187 ES modules from the
WebJar, puts their exports on a global `THREE` and resolves addon modules such as `OrbitControls`:

```java
import elemental2.dom.DomGlobal;
import java.util.List;
import org.treblereel.gwt.three4g.ThreeResources;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;

ThreeResources.whenReady(
    ThreeResources.DEFAULT_BASE_URL,
    List.of(OrbitControls.MODULE),
    () -> {
      Scene scene = new Scene();
      PerspectiveCamera camera = new PerspectiveCamera(60, 1.0f, 0.1f, 100.0f);
      WebGLRenderer renderer = new WebGLRenderer();
      renderer.setSize(800, 600);
      DomGlobal.document.body.appendChild(renderer.domElement);
      // add meshes, lights and OrbitControls here
      renderer.setAnimationLoop(() -> renderer.render(scene, camera));
    },
    message -> DomGlobal.console.error(message));
```

See [`three4g-demo`](three4g-demo) for the complete sphere example, and
A larger projection demo is published at
<https://instanto-io.github.io/projections/>.

The static builds live in [`docs/`](docs) and are ready for GitHub Pages:
`https://instanto-io.github.io/three4tea/` (sphere demo),
`https://instanto-io.github.io/three4tea/logos/` (planar marks),
`https://instanto-io.github.io/three4tea/logos3d/` (extruded marks),
`https://instanto-io.github.io/three4tea/teapot/` (Utah teapot) and
`https://instanto-io.github.io/projections/` (projection demo).

## Modules

| Module | Purpose |
|---|---|
| [`three4g-teavm`](three4g-teavm) | The bindings; published as `io.instanto:three4g-teavm`. |
| [`three4g-demo`](three4g-demo) | A TeaVM-compiled sphere scene used as the browser smoke test. |
| [`three4g-logos`](three4g-logos) | The marks as textured planes at `/logos/`. See [its README](three4g-logos/README.md). |
| [`three4g-teapot`](three4g-teapot) | The Utah teapot addon geometry at `/teapot/`. See [its README](three4g-teapot/README.md). |
| [`three4g-gltf`](three4g-gltf) | A GLB asset loaded with the `GLTFLoader` addon at `/gltf/`. See [its README](three4g-gltf/README.md) and [UNITY.md](UNITY.md). |
| [`three4g-logos3d`](three4g-logos3d) | The marks rebuilt as extruded 3D objects at `/logos3d/`. See [its README](three4g-logos3d/README.md). |
| [`three4g-lidar`](three4g-lidar) | A LiDAR-derived terrain surface at `/lidar/`. See [its README](three4g-lidar/README.md) and [LIDAR.md](LIDAR.md). |

## Documentation

- [ARCHITECTURE.md](ARCHITECTURE.md) — how the JsInterop sources become TeaVM JSO, and how the
  runtime loads three.js.
- [COMPATIBILITY.md](COMPATIBILITY.md) — r187 coverage, TeaVM/GWT compatibility, limitations.
- [UNITY.md](UNITY.md) — exporting Unity assets to GLB, the metadata manifest, and loading them
  with the `GLTFLoader` binding.
- [LIDAR.md](LIDAR.md) — turning LiDAR DTM/DSM rasters or point clouds into terrain geometry,
  the open-source toolchain, tiling and runtime options.
- [BUILDING.md](BUILDING.md) — prerequisites, local build, demo, release checklist.
- [MIGRATION.md](MIGRATION.md) — r181 → r187 migration notes and breaking-change checklist.
- [CONTRIBUTING.md](CONTRIBUTING.md) — audit, tests, formatting and PR expectations.

## Credits and lineage

three4tea is built on the original
[three4g](https://github.com/treblereel/three4g) by **Dmitrii Tikhomirov** and the treblereel
project. Its JsInterop declarations, class layout, naming and Apache-2.0 licensing are the
foundation of this port. The approach — declare the three.js surface in Java, then adapt those
declarations to the target Java-to-JavaScript compiler — comes directly from three4g.

The TeaVM side builds on [teavm-compat](https://github.com/instanto-io/teavm-compat): its source
adapter rewrites JsInterop declarations into TeaVM JSO classes, and its GWT API compatibility
layers let three4g-shaped code compile under TeaVM. [Tealeaf](https://github.com/instanto-io/tealeaf)
is the earlier Instanto project that established the same adapter approach for Leaflet.

three.js is by the three.js authors and is MIT-licensed. The r187 runtime is consumed from the
`org.webjars.npm:three` WebJar. See [NOTICE](NOTICE) for the formal attribution.

## Licence

Apache-2.0. See [LICENSE](LICENSE) and [NOTICE](NOTICE).
