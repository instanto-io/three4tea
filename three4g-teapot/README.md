# three4tea teapot demo

![The Utah teapot](screenshot.png)

The Utah teapot, rendered through the three.js `TeapotGeometry` addon and three4tea.

```sh
mvn -o -pl three4g-teapot -am package
java tools/Serve.java 8252 three4g-teapot/target/site
```

Open <http://127.0.0.1:8252/teapot/>.

The page loads `TeapotGeometry.MODULE` alongside OrbitControls. The geometry is double-sided because
the lid gap and spout interior are visible from some angles. The checked-in `../../docs/teapot/`
directory is the static copy used by GitHub Pages.
