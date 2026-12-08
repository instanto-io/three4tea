# Architecture

three4tea is a thin Java API over the real three.js runtime. There is no Java reimplementation of
the renderer: Java objects are JavaScript objects, and TeaVM emits the calls that drive r187.

## The source-adapter approach

The port starts from three4g's JsInterop declarations in
`three4g-teavm/src/main/java/org/treblereel/gwt/three4g`. At build time the
`teavm-compat` source adapter rewrites those declarations into TeaVM JSO classes. The published
artifact therefore contains TeaVM-compatible classes with the original three4g package and class
names.

Why this shape?

- three4g already described the three.js API in Java, with the right names, overloads and
  inheritance. Reusing it preserves source compatibility and avoids hand-writing hundreds of JSO
  interfaces.
- TeaVM and GWT both consume Java classes but need different interop annotations. The adapter
  keeps one source tree declarative and lets the TeaVM build own the annotation details.
- `upstream.json` records the three4g sources JAR the port started from and the files deliberately
  left out, so the provenance is auditable.

The GWT API compatibility modules (`gwt-user-compat`, `gwt-resources-compat-maven-plugin`,
`elemental2-compat`, `jsinterop-base-compat`) come from `teavm-compat`. They are TeaVM adaptations
of GWT-shaped APIs, not GWT itself.

## Runtime loading

`ThreeResources` handles the browser side:

1. It locates the three.js WebJar (`org.webjars.npm:three:0.187.0`).
2. It imports `build/three.module.js` and its `build/three.core.js` dependency as ES modules.
3. It copies the module exports onto a global `THREE` object, which the bindings address.
4. Addon modules listed by the caller (for example `OrbitControls.MODULE`) are imported through an
   import map and their exports are added to the same global.

```text
Java API (three4g package names)
        │
        ▼
teavm-compat source adapter
        │  JsInterop → TeaVM JSO
        ▼
TeaVM JavaScript output ───► global THREE ───► three.js r187 ES modules
```

The constants in `THREE` are generated from the r187 module exports, so values such as colour
spaces, tone mapping, shadow-map types and texture formats match the runtime rather than r108.

## Repository map

| Path | What it is |
|---|---|
| `three4g-teavm/src/main/java` | JsInterop declarations, adapted at build time. |
| `three4g-teavm/src/main/resources` | Resources used by the library. |
| `three4g-teavm/upstream.json` | Three4g source provenance and omissions. |
| `three4g-demo` | TeaVM application that exercises the bindings in a browser. |
| `tools/ThreeApiAudit.java` | Compares declared members with a three.js release's sources. |

## What "bound" means

A bound class is a Java type with the members the demo or a downstream project needs. The audit
script reports declarations that no longer exist in the target three.js release; the remaining
reports for r187 are checked exceptions documented in the main project notes (objects, internal
types and properties that the script cannot read statically). It is a maintenance tool, not a
proof of behavioural coverage. Browser tests are the proof for the paths the demo exercises.
