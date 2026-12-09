# three4tea LiDAR terrain demo

![Waterloo from LiDAR](screenshot.png)

Five views of the same 1 km square over Waterloo, the Thames and the South Bank,
built from the Environment Agency's 2020 National LIDAR Programme point cloud.

```sh
mvn -o -pl three4g-lidar -am package
java tools/Serve.java 8272 three4g-lidar/target/site
```

Open <http://127.0.0.1:8272/lidar/>.

| Mode | What it is |
|---|---|
| `?mode=mean` | mean of all returns, 2 m grid resampled to a 6 m surface |
| `?mode=all` | maximum return, 1 m grid resampled to a 6 m surface |
| `?mode=built` | ground and building classes only, 6 m surface |
| `?mode=ground` | ground class only, 6 m surface |
| `?mode=points` | points on a 2 m voxel grid, height-shaded neutral grey |
| `?mode=points-class` | the same points coloured by classification |

The surfaces use height plus hillshade in their vertex colours. The point cloud is a 2 m PCD sample drawn in a single light grey; the source
tile has no RGB. The dark blue plane is the Thames and cells
with no returns.

This is a comparison tool, not a clean city model. All-points surfaces include
tree and roof edges; the built surface has gaps under trees; the ground surface
has gaps under buildings.

## Source

- Environment Agency National LIDAR Programme, tile `TQ3075`
- Survey date 2020-12-12
- 1 km crop `530000,179000` to `531000,180000`
- 1,585,632 points in the crop
- EPSG:27700, ODN heights
- Contains Environment Agency LiDAR data © Crown copyright and database right
  2020. Open Government Licence.

The source tile has no RGB, so the surfaces are coloured from height and
hillshade; the point cloud is a single grey sample.

## Reproduction

The full pipeline and caveats are in [LIDAR.md](../LIDAR.md). In short:

```text
TQ3075 LAZ
  → crop 1 km
  → PDAL writers.gdal:
      mean at 2 m; max at 1 m; classes 2+6 max at 1 m; class 2 min at 1 m
  → gdaldem hillshade
  → gdal_translate to ESRI ASCII grids at 6 m
  → java three4g-lidar/tools/MakeTerrainGlb.java height.asc model.glb hillshade.asc
  → PDAL voxeldownsize 2 m and writers.pcd for the point cloud
  → java three4g-lidar/tools/PlyToPcd.java to pack classification colours for PCDLoader
```

The checked-in `../../docs/lidar/` directory is the static copy used by GitHub
Pages. The raw LAZ and GeoTIFFs are not committed.
