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
 *
 * <p>A GLB file is a 12-byte header followed by two chunks: the glTF JSON, padded with spaces to a
 * multiple of four bytes, and the binary buffer the JSON's accessors point into.
 */
public final class GenerateFixture {

  private static final int GLB_MAGIC = 0x46546C67; // "glTF"
  private static final int GLB_VERSION = 2;
  private static final int CHUNK_JSON = 0x4E4F534A; // "JSON"
  private static final int CHUNK_BIN = 0x004E4942; // "BIN\0"
  private static final int HEADER_BYTES = 12;
  private static final int CHUNK_HEADER_BYTES = 8;

  private static final int FLOAT = 5126;
  private static final int UNSIGNED_SHORT = 5123;
  private static final int ARRAY_BUFFER = 34962;
  private static final int ELEMENT_ARRAY_BUFFER = 34963;

  private static final int CORNERS_PER_FACE = 4;
  private static final int[] TRIANGLES_PER_FACE = {0, 1, 2, 0, 2, 3};

  /** Each face: its normal, then its four corners counter-clockwise from outside. */
  private static final float[][][] FACES = {
    {{1, 0, 0}, {1, -1, -1}, {1, 1, -1}, {1, 1, 1}, {1, -1, 1}},
    {{-1, 0, 0}, {-1, -1, 1}, {-1, 1, 1}, {-1, 1, -1}, {-1, -1, -1}},
    {{0, 1, 0}, {-1, 1, -1}, {-1, 1, 1}, {1, 1, 1}, {1, 1, -1}},
    {{0, -1, 0}, {-1, -1, 1}, {-1, -1, -1}, {1, -1, -1}, {1, -1, 1}},
    {{0, 0, 1}, {1, -1, 1}, {1, 1, 1}, {-1, 1, 1}, {-1, -1, 1}},
    {{0, 0, -1}, {-1, -1, -1}, {-1, 1, -1}, {1, 1, -1}, {1, -1, -1}},
  };

  /** Keyframe times, in seconds, of the rotation clip. */
  private static final float[] TIMES = {0.0f, 1.0f, 2.0f, 3.0f, 4.0f};

  /** One quaternion per keyframe: a full turn about y, a quarter at a time. */
  private static final float[] QUATERNIONS = {
    0.0f, 0.0f, 0.0f, 1.0f,
    0.0f, (float) Math.sin(Math.PI / 4.0), 0.0f, (float) Math.cos(Math.PI / 4.0),
    0.0f, 1.0f, 0.0f, 0.0f,
    0.0f, (float) Math.sin(3.0 * Math.PI / 4.0), 0.0f, (float) Math.cos(3.0 * Math.PI / 4.0),
    0.0f, 0.0f, 0.0f, -1.0f,
  };

  /** Where each array sits in the binary buffer. */
  private record Layout(int positions, int normals, int indices, int times, int rotations, int end) {}

  private GenerateFixture() {}

  public static void main(String[] args) throws IOException {
    Path output =
        Path.of(args.length > 0 ? args[0] : "three4g-gltf/src/main/webapp/models/cube.glb");
    int vertices = FACES.length * CORNERS_PER_FACE;
    float[] positions = new float[vertices * 3];
    float[] normals = new float[vertices * 3];
    short[] indices = new short[FACES.length * TRIANGLES_PER_FACE.length];
    buildCube(positions, normals, indices);

    Layout layout = layout(positions.length, normals.length, indices.length);
    ByteBuffer binary = ByteBuffer.allocate(layout.end()).order(ByteOrder.LITTLE_ENDIAN);
    putFloats(binary, positions);
    putFloats(binary, normals);
    for (short value : indices) {
      binary.putShort(value);
    }
    putFloats(binary, TIMES);
    putFloats(binary, QUATERNIONS);

    byte[] json = json(layout, vertices, indices.length).getBytes(StandardCharsets.UTF_8);
    byte[] glb = glb(json, binary.array());
    Files.createDirectories(output.toAbsolutePath().getParent());
    Files.write(output, glb);
    System.out.printf(Locale.ROOT, "wrote %s (%d bytes)%n", output, glb.length);
  }

  private static void buildCube(float[] positions, float[] normals, short[] indices) {
    int vertex = 0;
    int index = 0;
    for (float[][] face : FACES) {
      int base = vertex;
      for (int corner = 1; corner <= CORNERS_PER_FACE; corner++) {
        System.arraycopy(face[corner], 0, positions, vertex * 3, 3);
        System.arraycopy(face[0], 0, normals, vertex * 3, 3);
        vertex++;
      }
      for (int offset : TRIANGLES_PER_FACE) {
        indices[index++] = (short) (base + offset);
      }
    }
  }

  private static Layout layout(int positions, int normals, int indices) {
    int positionsAt = 0;
    int normalsAt = positionsAt + positions * Float.BYTES;
    int indicesAt = normalsAt + normals * Float.BYTES;
    int timesAt = indicesAt + indices * Short.BYTES;
    int rotationsAt = timesAt + TIMES.length * Float.BYTES;
    int end = rotationsAt + QUATERNIONS.length * Float.BYTES;
    return new Layout(positionsAt, normalsAt, indicesAt, timesAt, rotationsAt, end);
  }

  private static void putFloats(ByteBuffer buffer, float[] values) {
    for (float value : values) {
      buffer.putFloat(value);
    }
  }

  private static String json(Layout layout, int vertices, int indices) {
    return "{\"asset\":{\"version\":\"2.0\",\"generator\":\"three4tea GLB fixture generator\"},"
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
        + accessor(0, FLOAT, vertices, "VEC3", ",\"min\":[-1.0,-1.0,-1.0],\"max\":[1.0,1.0,1.0]")
        + ","
        + accessor(1, FLOAT, vertices, "VEC3", "")
        + ","
        + accessor(2, UNSIGNED_SHORT, indices, "SCALAR", "")
        + ","
        + accessor(3, FLOAT, TIMES.length, "SCALAR", ",\"min\":[0.0],\"max\":[4.0]")
        + ","
        + accessor(4, FLOAT, QUATERNIONS.length / 4, "VEC4", "")
        + "],"
        + "\"bufferViews\":["
        + view(layout.positions(), layout.normals(), ",\"target\":" + ARRAY_BUFFER)
        + ","
        + view(layout.normals(), layout.indices(), ",\"target\":" + ARRAY_BUFFER)
        + ","
        + view(layout.indices(), layout.times(), ",\"target\":" + ELEMENT_ARRAY_BUFFER)
        + ","
        + view(layout.times(), layout.rotations(), "")
        + ","
        + view(layout.rotations(), layout.end(), "")
        + "],"
        + "\"buffers\":[{\"byteLength\":"
        + layout.end()
        + "}],"
        + "\"animations\":[{\"name\":\"Spin\",\"samplers\":[{\"input\":3,\"output\":4,"
        + "\"interpolation\":\"LINEAR\"}],"
        + "\"channels\":[{\"sampler\":0,\"target\":{\"node\":0,\"path\":\"rotation\"}}]}]"
        + "}";
  }

  private static String accessor(int view, int componentType, int count, String type, String extra) {
    return "{\"bufferView\":"
        + view
        + ",\"componentType\":"
        + componentType
        + ",\"count\":"
        + count
        + ",\"type\":\""
        + type
        + "\""
        + extra
        + "}";
  }

  private static String view(int start, int end, String extra) {
    return "{\"buffer\":0,\"byteOffset\":"
        + start
        + ",\"byteLength\":"
        + (end - start)
        + extra
        + "}";
  }

  private static byte[] glb(byte[] json, byte[] binary) {
    int paddedJson = (json.length + 3) & ~3;
    int total = HEADER_BYTES + CHUNK_HEADER_BYTES + paddedJson + CHUNK_HEADER_BYTES + binary.length;
    ByteBuffer glb = ByteBuffer.allocate(total).order(ByteOrder.LITTLE_ENDIAN);
    glb.putInt(GLB_MAGIC);
    glb.putInt(GLB_VERSION);
    glb.putInt(total);
    glb.putInt(paddedJson);
    glb.putInt(CHUNK_JSON);
    glb.put(json);
    for (int i = json.length; i < paddedJson; i++) {
      glb.put((byte) ' ');
    }
    glb.putInt(binary.length);
    glb.putInt(CHUNK_BIN);
    glb.put(binary);
    return glb.array();
  }
}
