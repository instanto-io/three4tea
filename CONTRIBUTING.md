# Contributing

## Before you change the API

Keep three4g's package and class names; code written for three4g relies on them. When three.js
removes or renames a member, change the declaration, the audit exceptions and the demos together.

Use `double` for JavaScript numbers that can have a fraction and `int` for whole ones, as
[COMPATIBILITY.md](COMPATIBILITY.md) describes.

## Checks

```sh
mvn install
```

This formats the code, runs SpotBugs, builds every demo and opens each page in Chromium and WebKit,
including a page of binding checks. If you fix a binding, add a check for it to
[`BindingChecks`](three4g-site/src/main/java/io/instanto/three4g/site/BindingChecks.java).

Then look at the demo you changed:

```sh
java tools/Serve.java
```

Screenshots are welcome in the pull request; the browser tests also save them in
`three4g-site/target/screenshots`.

## API audit

```sh
java tools/ThreeApiAudit.java <three.js directory>
```

[BUILDING.md](BUILDING.md) explains which directory. The audit prints Java members that three.js
does not have and fails if there are any, apart from the exceptions in
[`tools/audit-exceptions.json`](tools/audit-exceptions.json). Add an exception only when three.js
does have the member but the audit cannot see it, and give the reason. CI runs the audit on every
pull request.

## Pull requests

- Keep each change focused; move to a new three.js release in its own pull request.
- Say which three.js release you tested against and which pages you looked at.
- Update the README, COMPATIBILITY or MIGRATION notes when behaviour or coverage changes.
- Do not commit `target/`, built JavaScript, local paths or credentials. GitHub Pages is built by
  CI from the tested site.
