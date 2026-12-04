# three4tea logo demo

![The Instanto, Sarto and Verrai marks](screenshot.png)

The Instanto, Sarto and Verrai marks rendered as textured `PlaneGeometry` cards with
`MeshBasicMaterial`, a subtle sway and OrbitControls. It exercises texture loading, transparency,
alpha testing, plane geometry and the renderer loop through the three4tea bindings.

Served at **`/logos/`** next to the sphere demo. The page loads three.js from
`../webjars/three/0.187.0/`, so serve the module's `target/site` directory rather than opening the
HTML with `file://`.

## Build

```sh
mvn -o -pl three4g-logos -am package
python3 -m http.server 8248 --bind 127.0.0.1 --directory target/site
```

Open <http://127.0.0.1:8248/logos/>.

The checked-in `../../docs/logos/` directory is the static copy used by GitHub Pages.

## Brand marks

The three marks are trademarks of their respective owners and are included only for this
demonstration. See [BRAND.md](BRAND.md). The code is Apache-2.0; the marks are not.
