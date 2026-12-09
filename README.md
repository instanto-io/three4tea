# three4tea

three4tea lets you write browser 3D graphics in Java. Your Java code calls
[three.js](https://threejs.org/), the most widely used JavaScript 3D library, and
[TeaVM](https://teavm.org/) compiles your Java into JavaScript for the browser.

It is based on [three4g](https://github.com/treblereel/three4g) by Dmitrii Tikhomirov, which did the
same for GWT and three.js release 108. three4tea keeps three4g's package and class names
(`org.treblereel.gwt.three4g`, including the `gwt` part), so code written for three4g mostly
compiles unchanged. That is also why the modules and the Maven artifact are still called
`three4g-…`.

> **Status:** early and still changing. It is not on Maven Central yet. It targets three.js release
> 187 (npm `three@0.187.0`).

## See it running

The demos are published at <https://instanto-io.github.io/three4tea/>:

| Page | What it shows |
|---|---|
| [Spheres](https://instanto-io.github.io/three4tea/) | Lit spheres, a point cloud and orbit controls. |
| [Logos](https://instanto-io.github.io/three4tea/logos/) | Textured, transparent planes. |
| [3D logos](https://instanto-io.github.io/three4tea/logos3d/) | SVG shapes extruded into 3D. |
| [Teapot](https://instanto-io.github.io/three4tea/teapot/) | The Utah teapot addon geometry. |
| [glTF](https://instanto-io.github.io/three4tea/gltf/) | A GLB model and its animation, loaded with `GLTFLoader`. |
| [LiDAR](https://instanto-io.github.io/three4tea/lidar/) | 1 km of terrain from Environment Agency LiDAR, as surfaces and as a point cloud. |

A larger projection demo built on three4tea is at <https://instanto-io.github.io/projections/>.

## Why three4tea

- **Up-to-date three.js.** three4g stopped at three.js release 108 (2019). three4tea targets release
  187 (2026), which renders with WebGL 2 and loads its extras as standard JavaScript modules.
- **TeaVM instead of GWT.** The Java declarations are the same style as three4g's. A build step
  ([teavm-compat](https://github.com/instanto-io/teavm-compat)) converts them into the form TeaVM
  needs, so the library works only with TeaVM.
- **Checked against three.js.** The scene graph, cameras, geometries, materials, textures, lights,
  renderers, animation, `OrbitControls`, `GLTFLoader` and `PCDLoader` are bound. A tool compares every
  declaration with the three.js source, and browser tests run every demo. The gaps are listed in
  [COMPATIBILITY.md](COMPATIBILITY.md).

## A first scene

Add the dependency. It is not published yet, so first install it locally as
[BUILDING.md](BUILDING.md) describes.

```xml
<dependency>
  <groupId>io.instanto</groupId>
  <artifactId>three4g-teavm</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>
```

three.js must be loaded into the page before you use it. `ThreeResources.whenReady` does that, then
calls your code. This draws a turning cube:

```java
import elemental2.dom.DomGlobal;
import java.util.List;
import org.treblereel.gwt.three4g.ThreeResources;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.geometries.BoxGeometry;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;

ThreeResources.whenReady(
    ThreeResources.DEFAULT_BASE_URL,
    List.of(),
    () -> {
      Scene scene = new Scene();
      PerspectiveCamera camera = new PerspectiveCamera(60, 800.0 / 600, 0.1, 100);
      camera.position.z = 3;

      Mesh cube = new Mesh(new BoxGeometry(1, 1, 1), new MeshStandardMaterial());
      scene.add(cube);
      DirectionalLight light = new DirectionalLight(0xffffff, 3);
      light.position.set(1, 2, 3);
      scene.add(light);

      WebGLRenderer renderer = new WebGLRenderer();
      renderer.setSize(800, 600);
      DomGlobal.document.body.appendChild(renderer.domElement);
      renderer.setAnimationLoop(
          () -> {
            cube.rotation.y += 0.01;
            renderer.render(scene, camera);
          });
    },
    message -> DomGlobal.console.error(message));
```

`DEFAULT_BASE_URL` is `webjars/three/0.187.0/` next to your page. Your build must copy the three.js
files there from the `org.webjars.npm:three` WebJar (a JAR of web files); the demo POMs in
[`three4g-demo-parent`](three4g-demo-parent/pom.xml) show how.

Extras such as `OrbitControls` are separate three.js modules called addons. List each one you use
in the second argument, for example `List.of(OrbitControls.MODULE)`. The
[sphere demo](three4g-demo/src/main/java/io/instanto/three4g/demo/SpheresDemo.java) is a complete
example.

## Modules

| Module | Purpose |
|---|---|
| [`three4g-teavm`](three4g-teavm) | The bindings; published as `io.instanto:three4g-teavm`. |
| [`three4g-demo`](three4g-demo) | The sphere demo, at the root of the site. |
| [`three4g-logos`](three4g-logos) | Textured planes, at `/logos/`. |
| [`three4g-logos3d`](three4g-logos3d) | Extruded SVG shapes, at `/logos3d/`. |
| [`three4g-teapot`](three4g-teapot) | The teapot addon geometry, at `/teapot/`. |
| [`three4g-gltf`](three4g-gltf) | A GLB model loaded with `GLTFLoader`, at `/gltf/`. See [UNITY.md](UNITY.md). |
| [`three4g-lidar`](three4g-lidar) | LiDAR terrain loaded with `GLTFLoader` and `PCDLoader`, at `/lidar/`. See [LIDAR.md](LIDAR.md). |
| [`three4g-demo-support`](three4g-demo-support) | Page code the demos share. |
| [`three4g-demo-parent`](three4g-demo-parent) | The build the demos share. |
| [`three4g-site`](three4g-site) | Puts the demos into one site and tests every page in Chromium and WebKit. |

## Documentation

- [BUILDING.md](BUILDING.md) — what you need, how to build, and how to run the demos.
- [ARCHITECTURE.md](ARCHITECTURE.md) — how the Java declarations become TeaVM code, and how the page
  loads three.js.
- [COMPATIBILITY.md](COMPATIBILITY.md) — what is bound, and how three4tea differs from three4g.
- [MIGRATION.md](MIGRATION.md) — moving code from three4g, and moving to a new three.js release.
- [UNITY.md](UNITY.md) — exporting Unity models to GLB and loading them.
- [LIDAR.md](LIDAR.md) — turning LiDAR height data or point clouds into terrain.
- [CONTRIBUTING.md](CONTRIBUTING.md) — checks to run and what a pull request needs.

## Credits

three4tea is built on [three4g](https://github.com/treblereel/three4g) by **Dmitrii Tikhomirov**
and the treblereel project. Its declarations, class layout, naming and Apache-2.0 licence are the
foundation of this port, and so is the approach: describe the three.js API in Java, then adapt
that description to a Java-to-JavaScript compiler.

The TeaVM side uses [teavm-compat](https://github.com/instanto-io/teavm-compat), whose source
adapter rewrites the declarations for TeaVM and whose compatibility layers let three4g-style code
compile under TeaVM. [Tealeaf](https://github.com/instanto-io/tealeaf), the Leaflet map binding
for TeaVM, used the same approach first.

three.js is by the three.js authors and is MIT-licensed. See [NOTICE](NOTICE).

## Licence

Apache-2.0. See [LICENSE](LICENSE) and [NOTICE](NOTICE).
