# three4tea 3D marks

![The marks extruded into 3D](screenshot.png)

The Instanto, Sarto and Verrai SVG marks reconstructed as individual extruded 3D objects.

Each SVG is parsed with the `SVGLoader` addon; every `ShapePath` is converted with `toShapes()` and
extruded with `ExtrudeGeometry`. The path order maps to a brand palette, so the extruded faces keep
the teal, blue and gold accents of the 2D marks. The three objects sit on separate plinths and sway
independently under OrbitControls.

```sh
mvn -o -pl three4g-logos3d -am package
python3 -m http.server 8253 --bind 127.0.0.1 --directory target/site
```

Open <http://127.0.0.1:8253/logos3d/>.

The planar texture version remains at `/logos/`. The checked-in `../../docs/logos3d/` directory is
the static copy used by GitHub Pages.

## Brand marks

The source SVGs are trademarks of Instanto, Sarto and Verrai. See [`../three4g-logos/BRAND.md`](../three4g-logos/BRAND.md).
