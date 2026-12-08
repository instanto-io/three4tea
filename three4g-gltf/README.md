# three4tea glTF demo

![The glTF cube fixture](screenshot.jpg)

A GLB asset loaded through the three.js `GLTFLoader` addon and three4tea. It is
the reference page for assets exported from Unity; the export contract is in
[UNITY.md](../UNITY.md).

```sh
mvn -o -pl three4g-gltf -am package
java tools/Serve.java 8262 three4g-gltf/target/site
```

Open <http://127.0.0.1:8262/gltf/>.

## The fixture

`src/main/webapp/models/cube.glb` is a deterministic 2 KB fixture, not a Unity
export. It contains:

- a named cube node with a child node offset and scaled;
- a PBR material;
- one looped rotation clip, played with `AnimationMixer`.

It exercises the same loader path a UnityGLTF asset uses: `loadAsync`, the `GLTF`
result, `asset.generator`, materials, hierarchy and animation clips.

Regenerate it with the same Java toolchain as the build:

```sh
java three4g-gltf/tools/GenerateFixture.java
```

Pass a path to write somewhere else. No Python or Node dependency is
involved.

Replace the fixture with a real Unity export when one is available; keep the
manifest next to it as described in [UNITY.md](../UNITY.md).

The checked-in `../../docs/gltf/` directory is the static copy used by GitHub
Pages.
