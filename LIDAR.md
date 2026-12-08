# LiDAR to geometry

How elevation data becomes three4tea geometry, and which open-source tools do the
transformation. This complements [UNITY.md](UNITY.md): Unity content arrives as
glTF; LiDAR-derived content arrives as terrain and surface meshes, or as a point
cloud when the source is raw.

## What the pilot data is

The `drone-foak-poc` pilot does **not** contain raw point clouds. It uses the
Environment Agency 2022 composite:

| Item | Value |
|---|---|
| Products | DTM and last-return DSM |
| Resolution | 1 m |
| CRS | EPSG:27700, British National Grid |
| Vertical reference | ODN (Ordnance Datum Newlyn) |
| Extent | Two 5 km squares near Sutton Bridge, pilot only |
| Files | Four GeoTIFFs (paired DTM/DSM per square) |
| Size | About 100 MB uncompressed Float32 per 5 km tile |

The existing application samples these rasters with GeoTools on the JRE and draws
a hillshade. It does not download point clouds. The source is a surface model,
not a current obstacle inventory: the DSM may omit or generalise thin wires,
recent buildings and vegetation, and no-data is unknown rather than ground.

Two different inputs therefore exist:

1. **Raster surface** — what the pilot has now.
2. **Raw point cloud** — LAS/LAZ/COPC, if higher detail or classification is
   needed later.

## Open-source tools

The transformation is well covered; no single project does the whole chain.

| Stage | Project | Role | Licence |
|---|---|---|---|
| Raster I/O, crop, reproject, resample | GDAL | GeoTIFF processing | MIT/X11 |
| Raster I/O in the existing importer | rasterio | Python GeoTIFF access | BSD-3 |
| Point-cloud filters and pipelines | PDAL | ground classification, decimation, meshing, COPC writer | BSD-3 |
| Point-cloud tiling | Entwine / Untwine | EPT octree | LGPL (check before redistribution) |
| Point-cloud octree and viewer | PotreeConverter / Potree | Potree format and renderer | BSD-2 |
| Tiled 3D streaming | 3D Tiles + `3d-tiles-renderer` | glTF and point-cloud tiles in three.js | Apache-2.0 |
| Meshing | PDAL filters, Open3D | Poisson, Delaunay, voxel/hexbin | BSD-3 / MIT |
| Photogrammetry | OpenDroneMap | drone images to point cloud, DSM, textured mesh | AGPL-3.0 |
| Terrain tiles | quantized-mesh encoders, Cesium Terrain Builder | terrain tile formats | check per project |
| QA and authoring | QGIS, CloudCompare, Blender + BlenderGIS | inspection, editing, export | GPL family |

PDAL, GDAL, Potree and `3d-tiles-renderer` are the core stack. OpenDroneMap is
useful when the source is drone imagery rather than survey LiDAR, but its AGPL
licence matters if it is modified and distributed.

## Recommended track: raster-first

This is the shortest path for the pilot and reuses the bound `GLTFLoader`.

```text
EA DTM + DSM GeoTIFFs
  └─ normalise: crop, mask no-data, choose LOD
       ├─ DTM → terrain mesh
       └─ DSM − DTM → surface/obstacle mesh
            └─ tiles + manifest
                 └─ three4tea: GLTFLoader → terrain scene
```

### 1. Normalise

- Keep EPSG:27700; it is already metric. Do not reproject to Web Mercator for the
  3D scene.
- Keep ODN heights and record the vertical reference. Do not silently convert to
  WGS84 ellipsoid or generic AMSL.
- Mask no-data; leave holes rather than inventing ground.
- Choose a scene origin in eastings/northings and subtract it. Never pass
  absolute British National Grid coordinates to `float` positions.

### 2. Choose resolution and tiles

A 5 km square at 1 m is 25 million cells; a full triangle mesh is not a web
asset. Budget by tile:

| Tile | Grid at 2 m | Triangles | Use |
|---|---|---|---|
| 1 km | 500 × 500 | ~0.5 M | high detail |
| 1 km | 250 × 250 (4 m) | ~125 k | default web LOD |
| 1 km | 125 × 125 (8 m) | ~31 k | distant LOD |

Suggested first cut: 1 km tiles, 4 m default, 2 m near LOD, 8 m far LOD. Emit
normals and vertex colours (or a hillshade texture); quantize positions with
`KHR_mesh_quantization` where the loader supports it.

### 3. Terrain and surface

- **DTM** produces the ground mesh.
- **DSM − DTM** produces a continuous surface mesh for buildings and vegetation.
  That is geometry, not semantic classification: do not present it as a verified
  obstacle inventory.
- Blocky cell extrusion is acceptable for a visual demonstration, but it is not
  a building model. A real classification pipeline needs PDAL filters and a
  building-extraction step.
- Water and no-data areas need explicit masks; the Wash pilot has tidal and
  flat ground where a naive mesh looks plausible but is wrong.

### 4. Manifest

Each tile set should carry a manifest alongside the GLBs:

```json
{
  "schemaVersion": 1,
  "id": "ea-2022/tf4020",
  "source": {
    "provider": "Environment Agency",
    "product": "LIDAR Composite 2022",
    "dtm": "lidar_composite_dtm/2022/1/TF4020",
    "dsm": "lidar_composite_last_return_dsm/2022/1/TF4020"
  },
  "crs": "EPSG:27700",
  "verticalDatum": "ODN",
  "resolution": 4.0,
  "origin": [540000.0, 320000.0, 0.0],
  "bounds": [540000.0, 320000.0, 541000.0, 321000.0],
  "tiles": [
    { "level": 0, "url": "tf4020-l0.glb", "maxDistance": 4000 },
    { "level": 1, "url": "tf4020-l1.glb", "maxDistance": 1200 }
  ],
  "noData": "unknown",
  "attribution": "Contains Environment Agency LiDAR data © Crown copyright and database right 2022",
  "generatedAt": "2026-12-08T00:00:00Z"
}
```

### 5. Runtime

- Load the GLB tiles with the existing `GLTFLoader`.
- Use the manifest to pick a level by distance and to set the scene origin.
- Keep the scene in metres and Y-up. A convenient mapping is easting → X,
  northing → −Z, ODN height → Y; record the convention in the manifest.
- Dispose geometry and materials when a tile leaves the working set.

## Point-cloud track

Use this only when the source is raw LAS/LAZ or when 1 m rasters are not enough.

```text
LAS/LAZ
  └─ PDAL: filter returns/classes, classify ground, decimate, colour, normals
       ├─ COPC / EPT / Potree octree → streaming point renderer
       └─ PDAL/Open3D mesh → GLB → GLTFLoader
```

- `pdal writers.copc` produces a cloud-optimised point cloud that supports range
  reads; PotreeConverter produces a Potree octree; Entwine produces EPT.
- Runtime choices are Potree, 3D Tiles point tiles, or COPC readers. three.js
  r187 has `PLYLoader`, `PCDLoader` and `XYZLoader`, but no LAS/LAZ loader.
- three4tea does not bind those point loaders or a tiled point renderer yet.
  Meshing offline and loading GLB is the lower-risk route for this project.

## What not to do

- Do not stream the full 5 km raster at 1 m to the browser.
- Do not treat DSM height as a verified obstacle or clearance surface.
- Do not convert ODN heights to ellipsoid heights without a geoid model.
- Do not put absolute BNG coordinates into single-precision vertex positions.
- Do not download the national 77.5 GiB raster pack for a demo.

## Proposed first prototype

Using one 1 km pilot tile:

1. Crop DTM and DSM, mask no-data.
2. Generate a 4 m terrain GLB and a DSM − DTM surface GLB.
3. Write the manifest with CRS, ODN, origin, bounds and attribution.
4. Add a `three4g-terrain` demo that loads both through `GLTFLoader`, colours the
   surface by height difference and compares sampled heights with the existing
   elevation service.
5. Measure tile bytes, triangles and load time.

Open questions before that:

- Is the pilot extent the right one, or is a different 1 km square more useful?
- May a derived, low-resolution tile be published in the public three4tea demo
  under OGL attribution?
- What triangle budget and target device should the demo assume?
- Is there raw LAS/LAZ anywhere, or only the EA DTM/DSM composites?

## Licensing and accuracy

- EA LiDAR is Open Government Licence; retain attribution and source dates.
- The composite is not a current obstacle survey. Surface heights vary by survey
  date and the DSM may omit or generalise features.
- Tool licences apply to redistribution of modified tools, not to derived data,
  but check Entwine (LGPL) and OpenDroneMap (AGPL) before bundling them.
- Treat bare-earth and surface models as separate products; never merge them
  without recording which is which.
