# Building three4tea

## Prerequisites

- JDK 17+ (the TeaVM demo uses Java 21).
- Maven 3.9+.
- Node.js with `npx` for the optional Terser step.
- The Instanto TeaVM parent POMs (`instanto-org-pom`, `instanto-teavm-pom`) available in the local
  Maven repository or a configured repository.
- [teavm-compat](https://github.com/instanto-io/teavm-compat) installed locally:
  `mvn install` in that repository.

The parent POMs and `teavm-compat` are public, but their versions are still snapshots. A public
release of those parents and compat artifacts is the prerequisite for a fully public,
one-command build; until then, build against the snapshots.

## Build the library and example

```sh
mvn install
mvn -pl three4g-demo -am package
python3 -m http.server 8241 --bind 127.0.0.1 --directory three4g-demo/target/site
```

Open <http://127.0.0.1:8241/>. The example is a slowly turning box of lit spheres with a point
cloud, grid and edges. Drag to turn and scroll to zoom; that is OrbitControls.

## Bundles and source maps

The TeaVM build runs with `minifying=false` and Terser does the JavaScript minification in
`prepare-package`:

```sh
npx --yes --package=terser@5.51.2 terser demo.js --compress --mangle --comments false --output demo.js
```

Property names are not mangled because three.js interop addresses them. No source maps are emitted
by default; the TeaVM `sourceMapsGenerated` option is off and Terser is not passed `--source-map`.
Pass `-Dinstanto.terser.skip=true` when Node is unavailable.

## Release checklist

Before a public Maven release:

- publish or vendor the Instanto TeaVM parent POMs so the build does not need private snapshots;
- publish the `teavm-compat` artifacts used by the dependencies;
- decide the final group/artifact coordinates (`io.instanto:three4g-teavm` today);
- produce sources and Javadoc JARs, sign them and deploy to the chosen repository;
- run the API audit and the browser demo against the exact three.js WebJar version;
- update [MIGRATION.md](MIGRATION.md) with the target revision and any known gaps.
