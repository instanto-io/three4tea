# Contributing

## Before you change the API

The declarations are adapted for TeaVM at build time. Keep the three4g package and class names;
they are the compatibility contract. When a three.js revision removes or renames a member, update
the declaration, the audit exceptions and the demo together.

## Checks

```sh
mvn spotless:apply          # formatting, if the parent config is active
mvn test                    # JVM model/unit tests
mvn -pl three4g-demo -am package
```

Then run the sphere demo and exercise the paths you touched. For rendering changes, a headless
browser smoke test is expected; screenshots are welcome in the PR.

## API audit

```sh
python3 tools/three-api-audit.py <path-to-three.js-sources>
```

Review every reported member. Remove declarations that no longer exist, add replacements, and
record intentional exceptions in the PR. The audit is a static comparison; it does not replace a
browser test.

## Pull requests

- Keep the change focused; separate the r187 revision bump from feature work.
- State the three.js revision and the surfaces you tested.
- Update the README, COMPATIBILITY or MIGRATION notes when behaviour or coverage changes.
- Do not commit `target/`, generated bundles, local paths or credentials.
