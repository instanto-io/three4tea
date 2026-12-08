# Unity asset transformation

How Unity content becomes a three4tea asset: an offline export to glTF/GLB, a
small metadata manifest, and the runtime `GLTFLoader` binding.

The application never parses Unity files at runtime. Unity scenes, prefabs and
materials are converted before deployment, and the browser only sees glTF 2.0
plus the manifest.

## Pipeline

```text
Unity project
  └─ UnityGLTF export (Editor, offline)
       ├─ asset.glb            geometry, materials, textures, skins, animations
       └─ asset.manifest.json  bounds, LODs, colliders, anchors, source metadata
            └─ static hosting
                 └─ three4tea: GLTFLoader → Group → scene
```

### Exporter

Use [UnityGLTF](https://github.com/KhronosGroup/UnityGLTF) from the Unity Editor.
It writes glTF 2.0 or GLB with PBR materials, textures, skinning, morph targets
and animation clips. Other routes are possible, but they lose Unity material and
animation fidelity:

| Route | Use when |
|---|---|
| UnityGLTF | Default. Scenes, prefabs, PBR, skinning, animation. |
| Unity → FBX → Blender → glTF | Static geometry only, or when Unity materials are being re-authored. |
| Asset extraction (AssetStudio/AssetRipper) | Legacy assets with no Unity project. Legal and fidelity risks. |
| Unity WebGL player | Not an asset transformation; rejected for this pipeline. |

Export one root object per asset — a prefab or a scene subtree — rather than the
whole project. Keep the root at the origin unless the asset needs a real-world
offset.

Recommended export settings:

- **Format:** GLB, so buffers and textures travel as one file.
- **Textures:** PNG or JPEG initially. Add KTX2 only after a `KTX2Loader` binding
  exists.
- **Geometry:** uncompressed initially. Add Draco or meshopt only after the
  matching decoder binding exists.
- **Animation:** export clips, not the Animator state machine.
- **Hidden objects:** exclude editor-only, collision and debug objects.
- **Units:** Unity metres, 1 unit = 1 metre.

## Coordinates and scale

Unity is left-handed, Y-up, +Z forward. glTF is right-handed, Y-up. UnityGLTF
performs the handedness conversion, including triangle winding.

Do not add a compensating rotation or negative scale in Java. If an asset looks
mirrored, fix the export and record the case in the manifest rather than patching
it at load time.

three4tea uses metres as its scene unit. An asset authored at 1 Unity unit = 1 m
needs no scale change. Assets authored at a different scale should be normalised
during export, not in application code.

## Materials and textures

| Unity | glTF / three | Notes |
|---|---|---|
| Standard / URP Lit | `MeshStandardMaterial` | metallic-roughness PBR |
| Smoothness | `roughness = 1 - smoothness` | UnityGLTF converts |
| Albedo | base colour texture | sRGB |
| Normal map | normal texture | linear; Unity's green channel convention may need flipping |
| Metallic / smoothness | metallic-roughness texture | channel packing differs |
| Emission | emissive texture and colour | HDR strength needs `KHR_materials_emissive_strength` |
| Cutout / transparent | `alphaMode` `MASK` / `BLEND` | sorting differences remain |
| Double-sided | `doubleSided` | three side setting |
| Shader Graph / custom shaders | not portable | bake to textures or re-author |

Environment lighting also differs. Unity baked lightmaps and light probes are not
part of glTF; use three.js lights, an environment map, or bake lighting into
albedo/emissive textures.

## Animation

- Export each clip as a glTF animation; the Animator controller, parameters,
  transitions and state machine are not exported.
- Bake procedural or constraint-driven motion before export.
- Decide root-motion policy per asset: keep it in the clip or strip it and drive
  the object from application code.
- Humanoid retargeting is not preserved; the skeleton hierarchy is.
- Skinned meshes are supported up to the glTF four-influence limit; normalise
  weights during export when Unity uses more.

## LODs and colliders

Unity `LODGroup` and colliders have no standard glTF representation.

- Export each LOD as its own GLB and list it in the manifest with a screen-height
  threshold.
- Export colliders as manifest data — boxes, spheres, capsules or convex hulls.
  three.js has no physics engine; the application decides how to use them.
- Keep trigger, navigation and editor colliders out of the export.

## Manifest

The manifest is the contract between the Unity export and the application. Keep
it next to the GLB and version the schema.

```json
{
  "schemaVersion": 1,
  "id": "tms/vehicle/truck",
  "source": {
    "tool": "Unity",
    "unityVersion": "6000.0.40f1",
    "renderPipeline": "URP",
    "exporter": "UnityGLTF",
    "exporterVersion": "2.x",
    "exportedAt": "2026-12-07T19:00:00Z",
    "scene": "Assets/Art/Vehicles/Truck.prefab"
  },
  "units": "meters",
  "upAxis": "Y",
  "handedness": "right",
  "bounds": {
    "min": [-1.2, 0.0, -2.4],
    "max": [1.2, 2.1, 2.4]
  },
  "pivot": [0.0, 0.0, 0.0],
  "lods": [
    { "level": 0, "url": "truck_lod0.glb", "screenHeight": 0.6 },
    { "level": 1, "url": "truck_lod1.glb", "screenHeight": 0.3 }
  ],
  "animations": [
    { "name": "Idle", "clip": "Idle", "loop": true }
  ],
  "colliders": [
    { "type": "box", "center": [0.0, 1.0, 0.0], "size": [2.4, 2.0, 4.8] }
  ],
  "anchors": [
    {
      "name": "driver_seat",
      "position": [0.0, 1.2, 0.4],
      "rotation": [0.0, 0.0, 0.0, 1.0]
    }
  ],
  "extensions": ["KHR_materials_emissive_strength"]
}
```

Field notes:

- `id` is the stable asset identifier used by caches and application code.
- `bounds` is in metres, after conversion, in the asset's local space.
- `pivot` records the exported origin relative to the source pivot.
- `lods` entries are alternative GLBs, not nodes inside one file.
- `anchors` are named local-space attachment points.
- `extensions` lists required glTF extensions so the loader can reject
  unsupported assets early.

A future `UnityAssetLoader` will read this manifest, load the requested LOD,
attach collider/anchor metadata and expose the result as an `Object3D`. Until
then, load the GLB directly with `GLTFLoader`.

## Runtime loading

`GLTFLoader` is bound in `org.treblereel.gwt.three4g.loaders` and must be listed
as an addon:

```java
ThreeResources.whenReady(
    ThreeResources.DEFAULT_BASE_URL,
    List.of(OrbitControls.MODULE, GLTFLoader.MODULE),
    () -> {
      GLTFLoader loader = new GLTFLoader();
      loader
          .loadAsync("models/truck.glb")
          .then(
              gltf -> {
                scene.add(gltf.scene);
                return null;
              });
    },
    message -> DomGlobal.console.error(message));
```

The result exposes `scene`, `scenes`, `animations`, `cameras`, `asset`, `parser`
and `userData`. Animation playback uses the existing `AnimationMixer` and
`AnimationAction` bindings.

Compressed assets need optional decoders, which are not bound yet:

- Draco: `KHR_draco_mesh_compression`, `setDRACOLoader`.
- KTX2: `KHR_texture_basisu`, `setKTX2Loader`.
- meshopt: `EXT_meshopt_compression`, `setMeshoptDecoder`.

Add the decoder binding before enabling the corresponding export option.

## Validation

For each asset:

1. Open the GLB in a glTF validator and confirm there are no errors.
2. Load it in the three4tea demo and compare orientation, scale and pivot with
   Unity.
3. Check material response under the same lighting rig; look for inverted
   normals, wrong metallic/roughness and sRGB/linear mistakes.
4. Play every animation and confirm clip names and loop points.
5. Check the bounding box against the manifest.
6. Measure GLB size and texture memory; set a budget per asset class.
7. Confirm the asset renders with WebGL 2 and disposes without leaks.

## Known limitations

- Shader Graph, HDRP and custom Unity shaders are not portable.
- Lightmaps, light probes, reflection probes and post-processing are not exported.
- Terrain, particles, trails and VFX are out of scope.
- Animator state machines, parameters and transitions are not exported.
- Unity physics colliders and joints become manifest data only.
- Prefab scripts and component behaviour are not exported.
- Some Unity texture channel conventions need explicit conversion.
- Very large scenes should be split into streamed assets rather than one GLB.

## Next steps

1. Export one representative Unity prefab to GLB and add it as a fixture.
2. Record the actual generator string, material conversions and asset size.
3. Compare orientation, materials and animation against Unity screenshots.
4. Add the `UnityAssetLoader` manifest reader.
5. Add KTX2 and meshopt bindings if asset size requires them.
