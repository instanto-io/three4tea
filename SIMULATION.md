# World model and simulation (design note)

**Status:** design note for future work. Nothing here is part of the current three4tea API.

The current demos are views: a three.js scene graph driven directly from Java/TeaVM. A simulated
world adds a second concern — authoritative state — and that state has to live somewhere other than
the scene graph.

## Principle

> One owner per fact. The worker owns anything that changes because of simulation, physics or game
> rules. The main thread owns anything that exists only to render, interact or present.

The scene graph is a disposable **view** of the world, not the world itself. If the scene graph were
deleted, the simulation should still be able to run.

## Threads and authority

```text
Main thread
  three4tea / three.js scene graph, materials, camera, renderer
  input capture, UI, labels, selection, hover, interpolation
        ▲  snapshots, deltas, events
        │  intents, commands, spawn/despawn requests
        ▼
Sarto service worker
  authoritative entity/component store
  fixed-step simulation, physics, navigation, spatial queries
  simulation geometry (collision, navmesh, heightfields)
        │
        ▼
  optional server authority for multiplayer
```

For offline play the worker is authoritative. For multiplayer the server is authoritative and the
worker becomes a local predictor; the main thread still only renders. Authority is defined per
component, not per thread.

## Data ownership

| Data | Owner |
|---|---|
| Entity IDs, transforms, velocities, health, inventory, AI, tick | Worker |
| Physics bodies, colliders, contacts, gameplay raycasts | Worker |
| Render meshes, materials, textures, camera, lights | Main |
| Labels, selection, hover, camera controls, UI state | Main |
| Interpolated transforms and render caches | Main (derived) |
| Input intents and commands | Main → Worker |
| Snapshots, deltas, events, hit results | Worker → Main |
| Asset manifest, model IDs, collision proxies, navmesh | Shared immutable content |
| Local prediction state | Main / prediction layer (provisional) |
| Server world state in multiplayer | Server |

A main-thread mirror is allowed for rendering, but it is overwritten by the next snapshot. The
renderer never writes authoritative state back.

## Geometry: three sources

Geometry can enter the world in three ways:

1. **Existing JavaScript addons** — `SphereGeometry`, `OrbitControls`, `TeapotGeometry`, etc.
   three4tea binds them; the algorithm runs in JS. This is the shortest path for standard three.js
   content and is what the teapot demo uses.
2. **Authored assets** — glTF/GLB produced by external tools, loaded with `GLTFLoader` (not bound
   yet). The world model references them by asset ID.
3. **Java-generated geometry** — positions, normals, UVs and indices produced by Java and uploaded
   to a three.js `BufferGeometry`. The algorithm is Java; the buffer and the draw call are JS.

The teapot is source 1. A world built in Java would mostly use sources 2 and 3.

## Render geometry versus simulation geometry

Do not use the render mesh as the collision model.

| Representation | Lives | Purpose |
|---|---|---|
| Render mesh | Main | Visual fidelity, materials, LOD |
| Collision proxy | Worker | Physics, raycasts, movement |
| Navmesh / heightfield | Worker | Navigation and ground queries |
| Canonical source data | Java model or build tool | The one description both derive from |

For a terrain, for example, generate a canonical heightfield once in Java. The main thread derives a
render mesh; the worker derives collision and navigation data from the same heights. The two
representations are allowed to differ in resolution; they must agree on the source.

## Java geometry generation

A geometry builder returns plain arrays, not three.js objects:

```java
public record MeshData(float[] positions, float[] normals, float[] uvs, int[] indices) {}
```

The main thread uploads it:

```java
BufferGeometry<?> geometry = new BufferGeometry<>();
geometry.setAttribute("position", new Float32BufferAttribute(mesh.positions(), 3));
geometry.setAttribute("normal", new Float32BufferAttribute(mesh.normals(), 3));
// uvs and index when present
Mesh mesh = new Mesh(geometry, material);
```

If the builder runs in a worker, `MeshData` is a portable DTO or a set of transferable typed arrays.
The worker never creates a `BufferGeometry`; it sends the data and the main thread owns the GPU
resource.

### When to generate where

- **Build time:** static world geometry, terrain, buildings, collision hulls. Deterministic, no
  runtime cost, cacheable as assets.
- **Main thread at runtime:** small edits, procedural props, geometry derived from user action.
- **Worker at runtime:** large procedural chunks, geometry that depends on simulation state, or
  work that must not block rendering. Send arrays to the main thread.

Avoid rebuilding geometry every frame. Prefer transforms, instancing and buffer updates; dispose
replaced geometries.

## World model shape

The worker-side model should be independent of three.js:

```java
final class Entity {
  long id;
  Transform transform;
  Velocity velocity;
  Collider collider;
  AssetId renderAsset;
  // gameplay components...
}
```

The main thread keeps a view map:

```text
entityId -> Object3D | InstancedMesh index
```

Stable IDs and stable asset IDs are the contract between the two sides. Do not put mutable gameplay
state in `Object3D.userData`; that is view state.

## Sarto services

A likely service split:

```text
WorldService       entity/component store, tick, commands
PhysicsService     colliders, stepping, physics queries
NavigationService  navmesh, paths, ground queries
GeometryService    procedural mesh/chunk generation (optional)
```

Each is a `@Service(thread = WORKER, capabilities = { JVM, WEB_WORKER })` with `@Portable` DTOs. The
same services run on a JVM worker for headless tests and in a browser Web Worker in production. The
main thread calls them through `Caller<T>` or a subscription, never by sharing objects.

A batched protocol is essential:

```text
IntentBatch  { tick, [entityId, action, payload...] }
Snapshot     { tick, [entityId, position, quaternion, scale, flags...] }
GeometryData { assetId, positions, normals, uvs, indices }
```

Use typed arrays/transferables for geometry and transforms; use portable DTOs for commands and
events.

## Suggested first steps

1. Write a Java `MeshBuilder` prototype that produces a terrain or low-poly world chunk, and render
   it on the main thread. This proves Java-generated geometry without a worker.
2. Add a deliberately small `World` Java model (entity IDs, transforms, a tick) and a view map. Keep
   it on the main thread first; the API shape matters more than the thread.
3. Move that model into a Sarto `WorldService` worker and replace direct calls with a
   command/snapshot channel.
4. Add instancing and interpolated transforms for many entities.
5. Add collision/nav data and a physics service.
6. Only then consider server authority, prediction and reconciliation.

## Open questions

- How much of the world is static enough to generate at build time and ship as an asset?
- Can render and collision geometry share one canonical Java description without excessive memory?
- Do we need `SharedArrayBuffer` (COOP/COEP) or are transferables enough for the target frame rate?
- One worker or several (physics, navigation, geometry chunks)?
- What is the asset manifest/ID scheme, and how are assets versioned?
- How does the scene graph handle streaming and LOD without becoming the world model?
- How much of this should be a library API versus an application-level pattern?

The teapot demo is intentionally the other end of the spectrum: use the existing JS addon. A Java
world model is the complement, not a replacement.
