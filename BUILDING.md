# Building three4tea

## What you need

- JDK 21. The build checks for it.
- Maven 3.9 or later.
- Access to the Instanto snapshot repository. The parent POMs (`instanto-org-pom`,
  `instanto-teavm-pom`) and the [teavm-compat](https://github.com/instanto-io/teavm-compat)
  libraries are public, but they are snapshots published to `packages.instanto.io`, not Maven
  Central. Add that repository to your Maven settings, as
  [`.github/maven-settings.xml`](.github/maven-settings.xml) does for CI, or build with it:

  ```sh
  mvn --settings .github/maven-settings.xml install
  ```

  The settings file reads a user name and token from `FORGEJO_PACKAGE_USER` and
  `FORGEJO_PACKAGE_TOKEN`.

## Build and see the demos

```sh
mvn install
java tools/Serve.java
```

Open <http://127.0.0.1:8241/>. `mvn install` builds the library and every demo, collects the demos
into one site in `three4g-site/target/site`, and opens each page in Chromium and WebKit to check it
draws. `tools/Serve.java` serves that site on your machine only.

The first page is a slowly turning box of lit spheres with a point cloud, a grid and edges: drag to
turn it and scroll to zoom. Links at the bottom of each page lead to the others.

To build without the browser tests, add `-DskipITs`. The first run downloads the browsers the tests
use.

## Readable JavaScript and source maps

Everyday builds leave the demo JavaScript readable and write a source map beside it, so the
browser's debugger shows the Java source. A release build, `mvn -Prelease install`, also minifies
the JavaScript with Terser, which needs Node.js and `npx`. Property names are never mangled, because
the code reaches three.js through them.

## Checks the build runs

- **SpotBugs** runs on every module. Findings of high priority fail the build. The patterns that
  only describe how bindings must be declared are filtered in
  [`spotbugs-exclude.xml`](spotbugs-exclude.xml), with the reason.
- **The enforcer** requires JDK 21 and dependencies that agree on their versions.
- **Spotless** formats the Java sources with google-java-format before compiling.
- **Browser tests** in `three4g-site` open every page and the binding checks page.

CI runs these on every pull request, and then the API audit:

```sh
java tools/ThreeApiAudit.java <three.js directory>
```

The three.js directory is `META-INF/resources/webjars/three/0.187.0` unpacked from the WebJar. The
audit lists Java declarations that three.js does not have, apart from the known exceptions in
[`tools/audit-exceptions.json`](tools/audit-exceptions.json), and fails if it finds any.

## Publishing

When `main` changes, CI publishes snapshots to `packages.instanto.io`, and publishes the site to
GitHub Pages once the browser tests pass. Running the workflow by hand on `main` publishes the
site again.

Before a release to Maven Central:

- release the Instanto parent POMs and the teavm-compat artifacts, so the build needs no snapshots;
- decide the final coordinates (`io.instanto:three4g-teavm` today);
- run the full build, including the audit and browser tests, against the exact three.js WebJar;
- update [MIGRATION.md](MIGRATION.md) with the release and any known gaps.
