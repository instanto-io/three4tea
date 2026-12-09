# three4tea LiDAR terrain demo

![Waterloo from LiDAR](screenshot.png)

A 1 km square of Waterloo, the Thames and the South Bank, rebuilt from the
Environment Agency's 2020 National LIDAR Programme point cloud and loaded as a
vertex-coloured GLB.

```sh
mvn -o -pl three4g-lidar -am package
java tools/Serve.java 8272 three4g-lidar/target/site
```

Open <http://127.0.0.1:8272/lidar/>.

The mesh is a 6 m mean DSM: all returns averaged into a 2 m grid, then resampled
to 6 m. Height gives the base colour; a hillshade multiplies it so roofs and
streets read without a photographic texture. The dark blue plane is the Thames
and other cells with no ground or surface returns.

## Source

- Environment Agency National LIDAR Programme, tile `TQ3075`
- Survey date 2020-12-12
- 1 km crop `530000,179000` to `531000,180000`
- 1,585,632 points in the crop
- EPSG:27700, ODN heights
- Contains Environment Agency LiDAR data © Crown copyright and database right
  2020. Open Government Licence.

This is a derived surface for demonstration, not a current obstacle survey.
The source tile has no RGB, so the colour comes from height and hillshade.

## Reproduction

The full pipeline and caveats are in [LIDAR.md](../LIDAR.md). In short:

```text
TQ3075 LAZ
  → crop 1 km
  → PDAL writers.gdal mean DSM at 2 m
  → gdaldem hillshade
  → gdal_translate to ESRI ASCII grids at 6 m
  → java three4g-lidar/tools/MakeTerrainGlb.java height.asc model.glb hillshade.asc
```

The checked-in `../../docs/lidar/` directory is the static copy used by GitHub
Pages. The raw LAZ and GeoTIFFs are not committed.
