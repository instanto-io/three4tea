/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

/**
 * Generates the small GLB fixture used by the three4g-gltf demo.
 *
 * <p>Run from the repository root:
 *
 * <pre>{@code
 * java three4g-gltf/tools/GenerateFixture.java
 * }</pre>
 *
 * <p>Pass an output path to write somewhere else. The fixture is deliberately tool-independent: it
 * is not a Unity export, but a deterministic cube with a child node and a looped rotation clip. It
 * exercises the same GLTFLoader path a UnityGLTF asset uses.
 */
public final class GenerateFixture {

  private static final float[][][] FACES = {
    {{1, 0, 0}, {1, -1, -1}, {1, 1, -1}, {1, 1, 1}, {1, -1, 1}},
    {{-1, 0, 0}, {-1, -1, 1}, {-1, 1, 1}, {-1, 1, -1}, {-1, -1, -1}},
    {{0, 1, 0}, {-1, 1, -1}, {-1, 1, 1}, {1, 1, 1}, {1, 1, -1}},
    {{0, -1, 0}, {-1, -1, 1}, {-1, -1, -1}, {1, -1, -1}, {1, -1, 1}},
    {{0, 0, 1}, {1, -1, 1}, {1, 1, 1}, {-1, 1, 1}, {-1, -1, 1}},
    {{0, 0, -1}, {-1, -1, -1}, {-1, 1, -1}, {1, 1, -1}, {1, -1, -1}},
  };

  private static final float[] TIMES = {0.0f, 1.0f, 2.0f, 3.0f, 4.0f};

  private static final float[] QUATERNIONS = {
    0.0f, 0.0f, 0.0f, 1.0f,
    0.0f, (float) Math.sin(Math.PI / 4.0), 0.0f, (float) Math.cos(Math.PI / 4.0),
    0.0f, 1.0f, 0.0f, 0.0f,
    0.0f, (float) Math.sin(3.0 * Math.PI / 4.0), 0.0f, (float) Math.cos(3.0 * Math.PI / 4.0),
    0.0f, 0.0f, 0.0f, -1.0f,
  };

  private GenerateFixture() {}

  public static void main(String[] args) throws IOException {
    Path output =
        Path.of(args.length > 0 ? args[0] : "three4g-gltf/src/main/webapp/models/cube.glb");

    float[] positions = new float[24 * 3];
    float[] normals = new float[24 * 3];
    short[] indices = new short[36];

    int vertex = 0;
    int index = 0;
    for (float[][] face : FACES) {
      float[] normal = face[0];
      int base = vertex;
      for (int corner = 1; corner < 5; corner++) {
        float[] point = face[corner];
        positions[vertex * 3] = point[0];
        positions[vertex * 3 + 1] = point[1];
        positions[vertex * 3 + 2] = point[2];
        normals[vertex * 3] = normal[0];
        normals[vertex * 3 + 1] = normal[1];
        normals[vertex * 3 + 2] = normal[2];
        vertex++;
      }
      indices[index++] = (short) base;
      indices[index++] = (short) (base + 1);
      indices[index++] = (short) (base + 2);
      indices[index++] = (short) base;
      indices[index++] = (short) (base + 2);
      indices[index++] = (short) (base + 3);
    }

    ByteBuffer binary =
        ByteBuffer.allocate(748).order(ByteOrder.LITTLE_ENDIAN);
    int positionOffset = binary.position();
    for (float value : positions) {
      binary.putFloat(value);
    }
    int normalOffset = binary.position();
    for (float value : normals) {
      binary.putFloat(value);
    }
    int indexOffset = binary.position();
    for (short value : indices) {
      binary.putShort(value);
    }
    int timeOffset = binary.position();
    for (float value : TIMES) {
      binary.putFloat(value);
    }
    int quaternionOffset = binary.position();
    for (float value : QUATERNIONS) {
      binary.putFloat(value);
    }

    String json =
        "{\"asset\":{\"version\":\"2.0\",\"generator\":\"three4tea GLB fixture generator\"},"
            + "\"scene\":0,\"scenes\":[{\"nodes\":[0]}],"
            + "\"nodes\":["
            + "{\"name\":\"Cube\",\"mesh\":0,\"children\":[1]},"
            + "{\"name\":\"Satellite\",\"mesh\":0,\"translation\":[1.45,0.75,0.0],"
            + "\"scale\":[0.3,0.3,0.3]}]"
            + ",\"meshes\":[{\"name\":\"CubeMesh\",\"primitives\":[{\"attributes\":"
            + "{\"POSITION\":0,\"NORMAL\":1},\"indices\":2,\"material\":0}]}],"
            + "\"materials\":[{\"name\":\"Teal\",\"pbrMetallicRoughness\":{"
            + "\"baseColorFactor\":[0.345,0.8,0.706,1.0],"
            + "\"metallicFactor\":0.15,\"roughnessFactor\":0.35}}],"
            + "\"accessors\":["
            + "{\"bufferView\":0,\"componentType\":5126,\"count\":24,\"type\":\"VEC3\","
            + "\"min\":[-1.0,-1.0,-1.0],\"max\":[1.0,1.0,1.0]},"
            + "{\"bufferView\":1,\"componentType\":5126,\"count\":24,\"type\":\"VEC3\"},"
            + "{\"bufferView\":2,\"componentType\":5123,\"count\":36,\"type\":\"SCALAR\"},"
            + "{\"bufferView\":3,\"componentType\":5126,\"count\":5,\"type\":\"SCALAR\","
            + "\"min\":[0.0],\"max\":[4.0]},"
            + "{\"bufferView\":4,\"componentType\":5126,\"count\":5,\"type\":\"VEC4\"}],"
            + "\"bufferViews\":["
            + "{\"buffer\":0,\"byteOffset\":"
            + positionOffset
            + ",\"byteLength\":288,\"target\":34962},"
            + "{\"buffer\":0,\"byteOffset\":"
            + normalOffset
            + ",\"byteLength\":288,\"target\":34962},"
            + "{\"buffer\":0,\"byteOffset\":"
            + indexOffset
            + ",\"byteLength\":72,\"target\":34963},"
            + "{\"buffer\":0,\"byteOffset\":"
            + timeOffset
            + ",\"byteLength\":20},"
            + "{\"buffer\":0,\"byteOffset\":"
            + quaternionOffset
            + ",\"byteLength\":80}],"
            + "\"buffers\":[{\"byteLength\":"
            + binary.capacity()
            + "}],"
            + "\"animations\":[{\"name\":\"Spin\",\"samplers\":[{\"input\":3,\"output\":4,"
            + "\"interpolation\":\"LINEAR\"}],"
            + "\"channels\":[{\"sampler\":0,\"target\":{\"node\":0,\"path\":\"rotation\"}}]}]"
            + "}";

    byte[] jsonBytes = json.getBytes(StandardCharsets.UTF_8);
    int paddedJsonLength = (jsonBytes.length + 3) & ~3;
    int totalLength = 12 + 8 + paddedJsonLength + 8 + binary.capacity();

    ByteBuffer glb = ByteBuffer.allocate(totalLength).order(ByteOrder.LITTLE_ENDIAN);
    glb.putInt(0x46546C67);
    glb.putInt(2);
    glb.putInt(totalLength);
    glb.putInt(paddedJsonLength);
    glb.putInt(0x4E4F534A);
    glb.put(jsonBytes);
    while (glb.position() < 12 + 8 + paddedJsonLength) {
      glb.put((byte) ' ');
    }
    glb.putInt(binary.capacity());
    glb.putInt(0x004E4942);
    glb.put(binary.array());

    Files.createDirectories(output.toAbsolutePath().getParent());
    Files.write(output, glb.array());
    System.out.printf(
        Locale.ROOT, "wrote %s (%d bytes)%n", output, glb.capacity());
  }
}
