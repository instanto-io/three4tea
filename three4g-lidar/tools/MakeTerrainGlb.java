/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Converts an ESRI ASCII height grid into a vertex-coloured GLB terrain mesh.
 *
 * <p>Run from the repository root:
 *
 * <pre>{@code
 * java three4g-lidar/tools/MakeTerrainGlb.java waterloo-dsm-4m.asc waterloo-dsm-4m.glb
 * }</pre>
 *
 * <p>The grid is expected in metres, with north at the top and a NODATA value.
 * Cells with no data are omitted; quads touching them are skipped so the river
 * remains a hole.
 */
public final class MakeTerrainGlb {

  private MakeTerrainGlb() {}

  public static void main(String[] args) throws IOException {
    if (args.length < 2 || args.length > 3) {
      System.err.println(
          "usage: java MakeTerrainGlb.java <height.asc> <output.glb> [hillshade.asc]");
      System.exit(2);
    }
    Grid grid = Grid.read(Path.of(args[0]));
    Grid hillshade = args.length == 3 ? Grid.read(Path.of(args[2])) : null;
    if (hillshade != null
        && (hillshade.columns != grid.columns || hillshade.rows != grid.rows)) {
      throw new IllegalArgumentException("height and hillshade grids have different sizes");
    }
    Terrain terrain = Terrain.from(grid, hillshade);
    Files.createDirectories(Path.of(args[1]).toAbsolutePath().getParent());
    Files.write(Path.of(args[1]), terrain.toGlb());
    System.out.printf(
        "wrote %s: %d columns x %d rows, %d vertices, %d triangles, height %.1f..%.1f m%n",
        args[1], grid.columns, grid.rows, terrain.vertexCount, terrain.triangleCount,
        grid.minHeight, grid.maxHeight);
  }

  private record Grid(
      int columns,
      int rows,
      double xllCorner,
      double yllCorner,
      double cellSize,
      double noData,
      float[] heights,
      float minHeight,
      float maxHeight) {

    static Grid read(Path path) throws IOException {
      try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
        int columns = header(reader, "ncols");
        int rows = header(reader, "nrows");
        double xll = headerDouble(reader, "xllcorner");
        double yll = headerDouble(reader, "yllcorner");
        double cell = headerDouble(reader, "cellsize");
        double noData = headerDouble(reader, "NODATA_value");

        float[] heights = new float[columns * rows];
        float min = Float.POSITIVE_INFINITY;
        float max = Float.NEGATIVE_INFINITY;
        int index = 0;
        String line;
        while ((line = reader.readLine()) != null) {
          line = line.trim();
          if (line.isEmpty()) {
            continue;
          }
          for (String value : line.split("\\s+")) {
            if (index >= heights.length) {
              throw new IOException("grid has more values than " + columns + " x " + rows);
            }
            float height = Float.parseFloat(value);
            heights[index++] = height;
            if (height != noData) {
              min = Math.min(min, height);
              max = Math.max(max, height);
            }
          }
        }
        if (index != heights.length) {
          throw new IOException(
              "grid has " + index + " values, expected " + columns + " x " + rows);
        }
        return new Grid(columns, rows, xll, yll, cell, noData, heights, min, max);
      }
    }

    private static int header(BufferedReader reader, String name) throws IOException {
      return Integer.parseInt(headerValue(reader, name));
    }

    private static double headerDouble(BufferedReader reader, String name) throws IOException {
      return Double.parseDouble(headerValue(reader, name));
    }

    private static String headerValue(BufferedReader reader, String name) throws IOException {
      String line = reader.readLine();
      if (line == null) {
        throw new IOException("missing header " + name);
      }
      String[] parts = line.trim().split("\\s+");
      if (parts.length != 2 || !parts[0].equalsIgnoreCase(name)) {
        throw new IOException("expected header " + name + ", found " + line);
      }
      return parts[1];
    }
  }

  private static final class Terrain {
    final float[] positions;
    final float[] normals;
    final float[] colours;
    final int[] indices;
    final int vertexCount;
    final int triangleCount;

    private Terrain(float[] positions, float[] normals, float[] colours, int[] indices, int triangles) {
      this.positions = positions;
      this.normals = normals;
      this.colours = colours;
      this.indices = indices;
      this.vertexCount = positions.length / 3;
      this.triangleCount = triangles;
    }

    static Terrain from(Grid grid, Grid hillshade) {
      int[] vertex = new int[grid.columns * grid.rows];
      java.util.Arrays.fill(vertex, -1);
      int count = 0;
      double originX = grid.xllCorner + grid.columns * grid.cellSize / 2.0;
      double originY = grid.yllCorner + grid.rows * grid.cellSize / 2.0;

      List<Integer> indices = new ArrayList<>();
      float[] positions = new float[grid.heights.length * 3];
      float[] normals = new float[grid.heights.length * 3];
      float[] colours = new float[grid.heights.length * 3];

      for (int row = 0; row < grid.rows; row++) {
        for (int column = 0; column < grid.columns; column++) {
          int cell = row * grid.columns + column;
          if (grid.heights[cell] == grid.noData) {
            continue;
          }
          vertex[cell] = count;
          double x = grid.xllCorner + (column + 0.5) * grid.cellSize - originX;
          double y = grid.yllCorner + (grid.rows - row - 0.5) * grid.cellSize - originY;
          positions[count * 3] = (float) x;
          positions[count * 3 + 1] = grid.heights[cell];
          positions[count * 3 + 2] = (float) -y;

          float[] colour = colour(grid.heights[cell]);
          float shade = 1.0f;
          if (hillshade != null) {
            shade = 0.35f + 0.65f * (hillshade.heights[cell] / 255.0f);
          }
          colours[count * 3] = colour[0] * shade;
          colours[count * 3 + 1] = colour[1] * shade;
          colours[count * 3 + 2] = colour[2] * shade;
          count++;
        }
      }

      int triangles = 0;
      for (int row = 0; row < grid.rows - 1; row++) {
        for (int column = 0; column < grid.columns - 1; column++) {
          int a = row * grid.columns + column;
          int b = a + 1;
          int d = a + grid.columns;
          int c = d + 1;
          if (vertex[a] < 0 || vertex[b] < 0 || vertex[c] < 0 || vertex[d] < 0) {
            continue;
          }
          addTriangle(positions, normals, vertex[a], vertex[c], vertex[b]);
          addTriangle(positions, normals, vertex[a], vertex[d], vertex[c]);
          indices.add(vertex[a]);
          indices.add(vertex[c]);
          indices.add(vertex[b]);
          indices.add(vertex[a]);
          indices.add(vertex[d]);
          indices.add(vertex[c]);
          triangles += 2;
        }
      }

      float[] positionsOut = java.util.Arrays.copyOf(positions, count * 3);
      float[] normalsOut = java.util.Arrays.copyOf(normals, count * 3);
      float[] coloursOut = java.util.Arrays.copyOf(colours, count * 3);
      for (int i = 0; i < count; i++) {
        double length =
            Math.sqrt(
                normalsOut[i * 3] * normalsOut[i * 3]
                    + normalsOut[i * 3 + 1] * normalsOut[i * 3 + 1]
                    + normalsOut[i * 3 + 2] * normalsOut[i * 3 + 2]);
        if (length > 1e-9) {
          normalsOut[i * 3] /= length;
          normalsOut[i * 3 + 1] /= length;
          normalsOut[i * 3 + 2] /= length;
        } else {
          normalsOut[i * 3 + 1] = 1.0f;
        }
      }
      int[] indexArray = indices.stream().mapToInt(Integer::intValue).toArray();
      return new Terrain(positionsOut, normalsOut, coloursOut, indexArray, triangles);
    }

    private static void addTriangle(float[] positions, float[] normals, int a, int b, int c) {
      float ax = positions[a * 3];
      float ay = positions[a * 3 + 1];
      float az = positions[a * 3 + 2];
      float abx = positions[b * 3] - ax;
      float aby = positions[b * 3 + 1] - ay;
      float abz = positions[b * 3 + 2] - az;
      float acx = positions[c * 3] - ax;
      float acy = positions[c * 3 + 1] - ay;
      float acz = positions[c * 3 + 2] - az;
      float nx = aby * acz - abz * acy;
      float ny = abz * acx - abx * acz;
      float nz = abx * acy - aby * acx;
      for (int vertex : new int[] {a, b, c}) {
        normals[vertex * 3] += nx;
        normals[vertex * 3 + 1] += ny;
        normals[vertex * 3 + 2] += nz;
      }
    }

    private static float[] colour(float height) {
      float t = Math.max(0.0f, Math.min(1.0f, height / 80.0f));
      float[] low = {0.18f, 0.26f, 0.24f};
      float[] middle = {0.40f, 0.43f, 0.36f};
      float[] high = {0.62f, 0.59f, 0.52f};
      float[] peak = {0.86f, 0.84f, 0.79f};
      if (t < 0.25f) {
        return mix(low, middle, t / 0.25f);
      }
      if (t < 0.65f) {
        return mix(middle, high, (t - 0.25f) / 0.40f);
      }
      return mix(high, peak, (t - 0.65f) / 0.35f);
    }

    private static float[] mix(float[] a, float[] b, float t) {
      return new float[] {
        a[0] + (b[0] - a[0]) * t,
        a[1] + (b[1] - a[1]) * t,
        a[2] + (b[2] - a[2]) * t
      };
    }

    byte[] toGlb() {
      boolean wide = vertexCount > 0xFFFF;
      int indexComponent = wide ? 5125 : 5123;
      int indexStride = wide ? 4 : 2;

      ByteBuffer binary =
          ByteBuffer.allocate(
                  positions.length * 4 + normals.length * 4 + colours.length * 4
                      + indices.length * indexStride + 4)
              .order(ByteOrder.LITTLE_ENDIAN);
      int positionOffset = binary.position();
      for (float value : positions) {
        binary.putFloat(value);
      }
      int normalOffset = binary.position();
      for (float value : normals) {
        binary.putFloat(value);
      }
      int colourOffset = binary.position();
      for (float value : colours) {
        binary.putFloat(value);
      }
      while (binary.position() % 4 != 0) {
        binary.put((byte) 0);
      }
      int indexOffset = binary.position();
      if (wide) {
        for (int value : indices) {
          binary.putInt(value);
        }
      } else {
        for (int value : indices) {
          binary.putShort((short) value);
        }
      }
      while (binary.position() % 4 != 0) {
        binary.put((byte) 0);
      }

      float[] min = {Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY};
      float[] max = {Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY};
      for (int i = 0; i < vertexCount; i++) {
        for (int axis = 0; axis < 3; axis++) {
          float value = positions[i * 3 + axis];
          min[axis] = Math.min(min[axis], value);
          max[axis] = Math.max(max[axis], value);
        }
      }

      String json =
          "{\"asset\":{\"version\":\"2.0\",\"generator\":\"three4tea terrain converter\"},"
              + "\"scene\":0,\"scenes\":[{\"nodes\":[0]}],"
              + "\"nodes\":[{\"name\":\"Waterloo DSM\",\"mesh\":0}],"
              + "\"meshes\":[{\"name\":\"Terrain\",\"primitives\":[{\"attributes\":{\"POSITION\":0,"
              + "\"NORMAL\":1,\"COLOR_0\":2},\"indices\":3,\"material\":0,\"mode\":4}]}],"
              + "\"materials\":[{\"name\":\"Terrain\",\"pbrMetallicRoughness\":{"
              + "\"baseColorFactor\":[1.0,1.0,1.0,1.0],\"metallicFactor\":0.0,"
              + "\"roughnessFactor\":0.92},\"doubleSided\":false}],"
              + "\"accessors\":["
              + "{\"bufferView\":0,\"componentType\":5126,\"count\":"
              + vertexCount
              + ",\"type\":\"VEC3\",\"min\":["
              + min[0]
              + ","
              + min[1]
              + ","
              + min[2]
              + "],\"max\":["
              + max[0]
              + ","
              + max[1]
              + ","
              + max[2]
              + "]},"
              + "{\"bufferView\":1,\"componentType\":5126,\"count\":"
              + vertexCount
              + ",\"type\":\"VEC3\"},"
              + "{\"bufferView\":2,\"componentType\":5126,\"count\":"
              + vertexCount
              + ",\"type\":\"VEC3\"},"
              + "{\"bufferView\":3,\"componentType\":"
              + indexComponent
              + ",\"count\":"
              + indices.length
              + ",\"type\":\"SCALAR\"}],"
              + "\"bufferViews\":["
              + "{\"buffer\":0,\"byteOffset\":"
              + positionOffset
              + ",\"byteLength\":"
              + positions.length * 4
              + ",\"target\":34962},"
              + "{\"buffer\":0,\"byteOffset\":"
              + normalOffset
              + ",\"byteLength\":"
              + normals.length * 4
              + ",\"target\":34962},"
              + "{\"buffer\":0,\"byteOffset\":"
              + colourOffset
              + ",\"byteLength\":"
              + colours.length * 4
              + ",\"target\":34962},"
              + "{\"buffer\":0,\"byteOffset\":"
              + indexOffset
              + ",\"byteLength\":"
              + indices.length * indexStride
              + ",\"target\":34963}],"
              + "\"buffers\":[{\"byteLength\":"
              + binary.capacity()
              + "}]}";

      byte[] jsonBytes = json.getBytes(StandardCharsets.UTF_8);
      int paddedJson = (jsonBytes.length + 3) & ~3;
      int total = 12 + 8 + paddedJson + 8 + binary.capacity();
      ByteBuffer glb = ByteBuffer.allocate(total).order(ByteOrder.LITTLE_ENDIAN);
      glb.putInt(0x46546C67);
      glb.putInt(2);
      glb.putInt(total);
      glb.putInt(paddedJson);
      glb.putInt(0x4E4F534A);
      glb.put(jsonBytes);
      while (glb.position() < 12 + 8 + paddedJson) {
        glb.put((byte) ' ');
      }
      glb.putInt(binary.capacity());
      glb.putInt(0x004E4942);
      glb.put(binary.array());
      return glb.array();
    }
  }
}
