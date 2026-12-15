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

## Study areas

Two different jobs:

| Area | Why | Data |
|---|---|---|
| Sutton Bridge | Operational pilot; flat, coastal, 2022 composite | 1 m DTM/DSM rasters; no raw point cloud |
| Central London | Showcase; dense buildings, parks, Thames, bridges | Point cloud tiles from 2012–2015, 0.4–0.7 m spacing, 3–9 M points per 5 km tile; 2022 raster coverage to confirm |

The EA point-cloud catalogue for central London includes, for example:

- `TQ3080` — Westminster/Charing Cross, 2012, about 4.8 M points, 0.45 m spacing
- `TQ3079` — Westminster/Waterloo, 2011, about 5.6 M points, 0.42 m spacing
- `TQ3280` — Tower Bridge/City, 2012, about 4.7 M points, 0.46 m spacing
- `TQ3082` — King's Cross area, 2015, about 8.4 M points, 0.69 m spacing

London is the better visual demonstration: the Thames gives a natural no-data
test, the bridges test mixed ground/water returns, and the built-up surface tests
DSM − DTM. It is not a substitute for the Sutton Bridge operational comparison:
the point cloud tiles are older than the 2022 composite, and new buildings and
vegetation since then will be missing.

A sensible split is London for the geometry and appearance demo, Sutton Bridge
for accuracy and operational validation.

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

### The point cloud is available

The EA National LIDAR Programme publishes the discrete returns, not only the
derived rasters:

- LAZ inside 5 km ZIP tiles, EPSG:27700, ODN.
- About 1 point/m² or better, ±15 cm RMSE vertical.
- Classified into ground and low/medium/high vegetation.
- Open Government Licence, no account; download through the Defra survey portal
  (`environment.data.gov.uk/survey`).
- Phase 1 covers England with surveys from 2017–2023; repeat surveys continue.

The Sutton Bridge pilot is covered. The same area selection used for the
DTM/DSM can be used to find the point-cloud tile, but the portal limits large
selections, so start with one or two 5 km tiles.

### What it adds

- Ground and vegetation classes let terrain and canopy be separated.
- Intensity and return attributes improve shading and QA.
- Canopy height and surface detail go beyond the 1 m rasters.
- Multiple returns describe structure, not just a surface.

It also adds volume and runtime work: a 5 km tile at 1 point/m² is about 25
million points; a 1 km crop is about 1 million. Do not load either raw.

### Pipeline

```text
LAZ
  ├─ PDAL → ground points → DTM GeoTIFF → raster terrain mesh
  ├─ PDAL → all points → DSM GeoTIFF → raster surface mesh
  ├─ PDAL → decimated PLY → three4tea Points
  └─ PDAL → COPC / EPT / Potree → streaming point renderer
```

#### Option A: points to rasters, then the raster pipeline

This reuses the terrain mesher and is the lowest-risk use of the point cloud.

```json
{
  "pipeline": [
    "input.laz",
    { "type": "filters.range", "limits": "Classification[2:2]" },
    {
      "type": "writers.gdal",
      "filename": "dtm.tif",
      "resolution": 1.0,
      "output_type": "min"
    }
  ]
}
```

For the surface model, omit the ground filter and use `output_type: "max"`.
Then follow the raster-first track. This is also the best way to compare the
point-cloud-derived terrain with the published DTM.

#### Option B: decimated point cloud for a direct three4tea demo

```json
{
  "pipeline": [
    "input.laz",
    { "type": "filters.voxeldownsize", "cell": 2.0 },
    {
      "type": "writers.ply",
      "filename": "cloud.ply",
      "storage_mode": "little endian",
      "dims": "X,Y,Z,Red,Green,Blue"
    }
  ]
}
```

A 2 m voxel keeps roughly one point per 4 m², about 250k points for a 1 km
square. That is a practical browser budget. Use `X,Y,Z,Intensity` when the tile
has no RGB.

#### Option C: tiled streaming

- `pdal writers.copc` produces a cloud-optimised point cloud with range reads.
- PotreeConverter produces a Potree octree; Entwine produces EPT.
- Runtime choices are Potree, 3D Tiles point tiles, or a COPC reader.

three.js r187 has `PLYLoader`, `PCDLoader` and `XYZLoader`, but no LAS/LAZ
loader. three4tea binds none of the point loaders yet; `Points` and
`PointsMaterial` are bound. The streaming renderers are a much larger binding
than a static PLY demo.

### Budgets

| Output | Points | Rough size | Use |
|---|---|---|---|
| 5 km raw | ~25 M | hundreds of MB LAZ | never in the browser |
| 1 km raw | ~1 M | 10–30 MB LAZ | preprocessing |
| 1 km, 1 m voxel PLY | ~1 M | ~15 MB | desktop demo |
| 1 km, 2 m voxel PLY | ~250 k | ~4 MB | web demo |
| 1 km ground mesh | 500 × 500 grid | ~0.5 M triangles | web terrain tile |

### Classification caveats

- EA classes are ground, low/medium/high vegetation. Do not assume a building
  class is present.
- The published DTM is manually edited after classification, so classified
  ground points will not exactly match the DTM.
- Water, no-data and mixed survey dates remain explicit unknowns.
- Classification is a starting point for geometry, not a survey-grade obstacle
  inventory.

## Appearance: colours, textures and imagery

LiDAR is geometry plus measurements, not a photograph. A bare terrain mesh is
grey unless colour is added.

What the source may contain:

- per-point RGB colour (not every survey)
- intensity — reflected laser strength, a grayscale signal, not a photo
- classification — ground, vegetation, building
- return number and scan angle

Meshes built from DTM/DSM rasters have none of that. The options, cheapest
first:

1. **Vertex colours** — bake height, slope, hillshade or DSM − DTM into a colour
   per vertex. No texture files, no UV work, small and robust. This is the right
   first look for a terrain demo.
2. **Hillshade or hypsometric tint** — a classic map look: grey relief or a
   green-to-brown height ramp. It reads terrain well without pretending to be a
   photograph.
3. **Orthophoto drape** — a georeferenced aerial or drone photograph stretched
   over the mesh. This is the realistic option, but it needs imagery in the same
   CRS, at a sensible resolution, with a compatible licence.
4. **Synthetic materials** — tiled grass/rock/asphalt chosen by slope or height.
   Useful for a stylised demo, not for survey presentation.
5. **Point-cloud colours** — per-point RGB, intensity or class colour, drawn as
   round sprites. No UVs and no mesh; the dots carry their own colour.

Building facades are a special case: top-down LiDAR captures roofs, not vertical
walls. Textured walls need oblique imagery, photogrammetry or a BIM model.

### Textures in three4tea

- A **texture** is a picture wrapped over triangles; UVs say which part of the
  picture belongs to each corner.
- `MeshStandardMaterial` can use a base colour texture, normal map, roughness
  map and vertex colours.
- `PointsMaterial` can use per-point colours or a small round sprite.
- glTF supports base colour, normal and metallic-roughness textures; the existing
  `GLTFLoader` handles them.
- Colour textures are sRGB; data textures such as normals and roughness are
  linear. Mixing them up makes surfaces look washed out or too dark.
- Textures are often the largest part of a web asset. Prefer JPEG for colour,
  PNG only when alpha is needed, and KTX2 when GPU memory matters.

A rough budget for a 1 km tile:

| Item | Size |
|---|---|
| 4 m terrain mesh | a few hundred thousand triangles |
| 1 m/pixel orthophoto | 1000 × 1000 pixels, roughly 0.5–1.5 MB JPEG |
| 25 tiles for a 5 km square | 12–37 MB of imagery plus geometry |
| 0.5 m/pixel orthophoto | four times the pixels and bytes |

The practical first step is vertex-colour hillshade. Add an orthophoto only when
a licensed image of the pilot exists; do not stretch a random web map over
survey geometry.



- Do not stream the full 5 km raster at 1 m to the browser.
- Do not load 25 million raw points into a browser scene.
- Do not treat DSM height or classified vegetation as a verified obstacle or
  clearance surface.
- Do not convert ODN heights to ellipsoid heights without a geoid model.
- Do not put absolute BNG coordinates into single-precision vertex positions.
- Do not download the national 77.5 GiB raster pack for a demo.

## Proposed prototypes

### Raster-first

Using one 1 km pilot tile:

1. Crop DTM and DSM, mask no-data.
2. Generate a 4 m terrain GLB and a DSM − DTM surface GLB.
3. Write the manifest with CRS, ODN, origin, bounds and attribution.
4. Add a `three4g-terrain` demo that loads both through `GLTFLoader`, colours the
   surface by height difference and compares sampled heights with the existing
   elevation service.
5. Measure tile bytes, triangles and load time.

### Point-cloud

Using one 1 km crop of a 5 km LAZ tile:

1. Run PDAL: ground points → DTM GeoTIFF, all points → DSM GeoTIFF, and a 2 m
   voxel → PLY.
2. Compare the PDAL-derived DTM with the published EA DTM.
3. Bind `PLYLoader` and add a point-cloud demo using the existing `Points` and
   `PointsMaterial` bindings.
4. Measure point count, PLY bytes and frame time.
5. Decide whether COPC/Potree/3D Tiles streaming is worth the larger binding.

Open questions:

- Is the pilot extent the right one, or is a different 1 km square more useful?
- May a derived, low-resolution tile or point cloud be published in the public
  three4tea demo under OGL attribution?
- What triangle and point budgets, and which target device, should the demos
  assume?
- Do we start with a static PLY demo, or go straight to COPC/Potree streaming?
- Which point-cloud year or survey phase should be the baseline?

## First London experiment

On 2026-12-08 we tested the National LIDAR Programme 2020 tile `TQ3075`
(Waterloo / Thames):

- 47,375,179 points in the 5 km tile; **1,585,632** in a 1 km crop
  (`530000..531000`, `179000..180000`).
- 5.5 MB LAZ after cropping; no RGB in the source, but intensity and
  classification are present.
- PDAL produced 1 m DTM and DSM GeoTIFFs and hillshades.
- A 6 m DSM mesh is about 337 KB; a 4 m version is about 2.4 MB.
- The demo now keeps only the 2 m point cloud. The reconstructed surfaces were
  not kept: they read as a smoothed heightfield rather than a city. The
  classification-coloured points were also dropped because they were hard to
  read; the default is height-shaded neutral grey.

What the experiment showed:

- The **hillshade is immediately readable**: Thames, bridges, buildings and
  trees are all visible.
- Ground-only DTM leaves holes under buildings; ground + building classes leaves
  holes under trees; the all-points `max` DSM is continuous but spiky.
- A 2 m `mean` DSM is continuous and less noisy. It is the best simple surface
  so far, but still reads as rough terrain rather than a clean city model.
- The 3D mesh needs a better appearance pass: hillshade-derived vertex colours
  or a hillshade texture, softer lighting, and a water plane.
- No RGB means colour must come from height, classification, hillshade or a
  separate orthophoto.

The raw LAZ and GeoTIFFs are not committed. The derived 6 m GLB and manifest are
in `three4g-lidar`; the conversion tool is
`three4g-lidar/tools/MakeTerrainGlb.java`.

## Licensing and accuracy

- EA LiDAR is Open Government Licence; retain attribution and source dates.
- The composite is not a current obstacle survey. Surface heights vary by survey
  date and the DSM may omit or generalise features.
- Tool licences apply to redistribution of modified tools, not to derived data,
  but check Entwine (LGPL) and OpenDroneMap (AGPL) before bundling them.
- Treat bare-earth and surface models as separate products; never merge them
  without recording which is which.
