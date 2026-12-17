# Architecture

three4tea is a thin Java layer over the real three.js. Nothing is reimplemented in Java: a Java
`Mesh` *is* the JavaScript mesh, and calling a Java method calls the three.js method of the same
name. TeaVM, which compiles the Java to JavaScript, writes those calls directly.

## From Java declarations to TeaVM code

The Java classes in `three4g-teavm/src/main/java/org/treblereel/gwt/three4g` describe three.js:
each class, field and method stands for one in three.js. They are written in the style three4g used
for GWT, with JsInterop annotations, which are GWT's way of saying "this Java class is really a
JavaScript one".

TeaVM uses its own annotations for the same idea, called JSO. So the build does not compile these
files directly. First, the source adapter from
[teavm-compat](https://github.com/instanto-io/teavm-compat) rewrites them with TeaVM's annotations
into `target/teavm-sources`, and that copy is what gets compiled and published. Class and package
names do not change.

```text
Java declarations (three4g style, JsInterop)
        │
        ▼  teavm-compat source adapter
TeaVM declarations (JSO), target/teavm-sources
        │
        ▼  TeaVM, in your application's build
JavaScript ───► global THREE ───► three.js release 187
```

Why work this way?

- three4g already described the three.js API in Java, with the right names, overloads and
  inheritance. Reusing it keeps code written for three4g working, and saves writing hundreds of
  declarations by hand.
- One set of plain declarations stays readable, and the TeaVM-specific details live in one build
  step.
- `three4g-teavm/upstream.json` records the three4g sources the port started from, with a checksum,
  and the files left out.

The build also writes `ThreeVersion` into the adapted copy, from the POM's `three.version`, so the
code and the WebJar always name the same three.js release.

The GWT compatibility libraries the bindings use (`elemental2-compat`, `jsinterop-base-compat`,
`gwt-user-compat`) also come from teavm-compat. They are TeaVM versions of GWT's APIs, not GWT
itself.

## How the page loads three.js

three.js release 187 is published only as JavaScript modules, which a page imports rather than
includes with a script tag. `ThreeResources.whenReady` handles this:

1. It adds an *import map* to the page: a small JSON block that tells the browser which file the
   name `three` means. Addons import three.js by that name, so they get the same copy.
2. It imports `build/three.module.js` from the three.js directory, by default
   `webjars/three/0.187.0/` next to the page. Your build must copy the files there from the
   `org.webjars.npm:three` WebJar.
3. It copies everything three.js exports onto one global object, `THREE`. The Java declarations
   address that object: `new Mesh()` in Java becomes `new THREE.Mesh()` in JavaScript.
4. It imports each addon you list, such as `OrbitControls.MODULE`, and adds its exports to `THREE`
   too.

Browsers ignore an import map added after any module has started loading, so call `whenReady`
before the page loads other modules. For the same reason the three.js directory is fixed by the
first call. A file that fails to load is tried again on the next call.

The constants in `THREE`, such as colour spaces and tone-mapping modes, are declared from release
187's exports, so their values match the release you load.

## Repository map

| Path | What it is |
|---|---|
| `three4g-teavm/src/main/java` | The declarations, adapted at build time. |
| `three4g-teavm/src/main/java-templates` | `ThreeVersion`, filled in by the build. |
| `three4g-teavm/upstream.json` | Where the three4g sources came from, and what was left out. |
| `three4g-demo-support` | Page code the demos share. |
| `three4g-demo-parent` | The build the demos share: TeaVM, the page, and the three.js files. |
| `three4g-demo`, `three4g-logos`, `three4g-logos3d`, `three4g-teapot`, `three4g-gltf`, `three4g-lidar` | The demos. |
| `three4g-site` | Collects the demos into one site, and its browser tests. |
| `tools/ThreeApiAudit.java` | Compares the declarations with the three.js source. |
| `tools/audit-exceptions.json` | Audit reports that are expected, each with its reason. |
| `tools/Serve.java` | Serves the built site on your machine. |

## What "bound" means

A class is *bound* when a Java type exists for it with the members our demos and users need. It
does not mean every three.js member is there.

`tools/ThreeApiAudit.java` checks the opposite direction: it lists Java members that three.js
release 187 does not have. A few reports are expected, because the script cannot see some
definitions; these are listed in `tools/audit-exceptions.json` with the reason. The audit only
compares names. The browser tests show the bindings work: they open every demo, and a checks page
calls the bindings against the real three.js and compares the results.
