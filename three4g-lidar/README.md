# three4tea LiDAR point cloud demo

![Waterloo from LiDAR](screenshot.png)

A 1 km point cloud over Waterloo, the Thames and the South Bank, sampled at 2 m
from the Environment Agency's 2020 National LIDAR Programme.

```sh
mvn -o -pl three4g-lidar -am package
java tools/Serve.java 8272 three4g-lidar/target/site
```

Open <http://127.0.0.1:8272/lidar/>.

The points are height-shaded neutral grey with round sprites. The dark blue
plane fills the Thames and cells with no returns.

Several reconstructed surfaces were tested on the same tile — mean, all-points,
ground plus buildings, and ground only — but they read as a smoothed heightfield
rather than a city, so the demo keeps the raw points.

## Source

- Environment Agency National LIDAR Programme, tile `TQ3075`
- Survey date 2020-12-12
- 1 km crop `530000,179000` to `531000,180000`
- 1,585,632 points in the crop; 366,722 after 2 m voxel sampling
- EPSG:27700, ODN heights
- Contains Environment Agency LiDAR data © Crown copyright and database right
  2020. Open Government Licence.

The source tile has no RGB, so the point cloud uses a height shade rather than
classification colours.

## Reproduction

The full pipeline and caveats are in [LIDAR.md](../LIDAR.md). In short:

```text
TQ3075 LAZ
  → crop 1 km
  → pdal voxeldownsize 2 m
  → writers.ply with X,Y,Z,Red,Green,Blue
  → java three4g-lidar/tools/PlyToPcd.java input.ply model.pcd grey
```

`PlyToPcd` converts PDAL's float64 PLY positions to float32 PCD positions, packs
the colour into the PCD `rgb` field and applies the height shade.

The checked-in `../../docs/lidar/` directory is the static copy used by GitHub
Pages. The raw LAZ and GeoTIFFs are not committed.
