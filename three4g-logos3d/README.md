# three4tea 3D marks

![The marks extruded into 3D](screenshot.png)

The marks reconstructed as individual extruded 3D objects.

Two SVGs are parsed with the `SVGLoader` addon; every `ShapePath` is converted with `toShapes()` and
extruded with `ExtrudeGeometry`. The path order maps to a three-colour palette, so the extruded faces
keep the teal, blue and gold accents of the 2D marks. The first mark is an isometric drawing of two
boxes, so it is rebuilt from rectangular prisms instead: extruding its projected facets would give
rhombic prisms with diamond-shaped top and bottom faces. The three objects sit on separate plinths
and sway independently under OrbitControls.

```sh
mvn -o -pl three4g-logos3d -am package
java tools/Serve.java 8253 three4g-logos3d/target/site
```

Open <http://127.0.0.1:8253/logos3d/>.

The planar texture version remains at `/logos/`. The checked-in `../../docs/logos3d/` directory is
the static copy used by GitHub Pages.

## Brand marks

The source marks are trademarks of their respective owners. See
[`../three4g-logos/BRAND.md`](../three4g-logos/BRAND.md).
