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
import java.util.ArrayList;
import java.util.List;

/**
 * Converts the binary PLY written by PDAL into a coloured binary PCD.
 *
 * <p>PDAL writes positions as float64 and colours as uint16, which the three.js PLY loader exposes
 * as a float64 position buffer that WebGL cannot use. PCD positions are float32 and the packed
 * {@code rgb} field carries the classification colours.
 *
 * <pre>{@code
 * java three4g-lidar/tools/PlyToPcd.java input.ply output.pcd
 * }</pre>
 */
public final class PlyToPcd {

  private record Property(String type, String name) {
    int size() {
      return switch (type) {
        case "char", "uchar", "int8", "uint8" -> 1;
        case "short", "ushort", "int16", "uint16" -> 2;
        case "int", "uint", "int32", "uint32", "float", "float32" -> 4;
        case "double", "float64" -> 8;
        default -> throw new IllegalArgumentException("unsupported PLY type " + type);
      };
    }
  }

  private PlyToPcd() {}

  public static void main(String[] args) throws IOException {
    if (args.length < 2 || args.length > 3) {
      System.err.println(
          "usage: java PlyToPcd.java <input.ply> <output.pcd> [grey]");
      System.exit(2);
    }
    boolean grey = args.length == 3 && args[2].equals("grey");
    byte[] bytes = Files.readAllBytes(Path.of(args[0]));
    int headerEnd = indexOf(bytes, "end_header\n".getBytes(StandardCharsets.US_ASCII));
    if (headerEnd < 0) {
      throw new IOException("PLY header has no end_header");
    }
    int dataStart = headerEnd + "end_header\n".length();

    String header = new String(bytes, 0, headerEnd, StandardCharsets.US_ASCII);
    int points = 0;
    List<Property> properties = new ArrayList<>();
    for (String line : header.split("\n")) {
      line = line.trim();
      if (line.startsWith("format ") && !line.contains("binary_little_endian")) {
        throw new IOException("only binary_little_endian PLY is supported");
      }
      if (line.startsWith("element vertex ")) {
        points = Integer.parseInt(line.substring("element vertex ".length()).trim());
      } else if (line.startsWith("property ") && points > 0) {
        String[] parts = line.split("\\s+");
        if (parts.length == 3) {
          properties.add(new Property(parts[1], parts[2]));
        }
      }
    }
    if (points <= 0 || properties.isEmpty()) {
      throw new IOException("PLY contains no vertex properties");
    }

    ByteBuffer input = ByteBuffer.wrap(bytes, dataStart, bytes.length - dataStart)
        .slice()
        .order(ByteOrder.LITTLE_ENDIAN);
    ByteBuffer output =
        ByteBuffer.allocate(12 + points * 16).order(ByteOrder.LITTLE_ENDIAN);

    int written = 0;
    for (int i = 0; i < points; i++) {
      double x = 0;
      double y = 0;
      double z = 0;
      int red = 0;
      int green = 0;
      int blue = 0;
      for (Property property : properties) {
        int size = property.size();
        switch (property.name()) {
          case "x" -> x = read(input, property.type());
          case "y" -> y = read(input, property.type());
          case "z" -> z = read(input, property.type());
          case "red" -> red = (int) read(input, property.type());
          case "green" -> green = (int) read(input, property.type());
          case "blue" -> blue = (int) read(input, property.type());
          default -> input.position(input.position() + size);
        }
      }
      int packed;
      if (grey) {
        float t = Math.max(0.0f, Math.min(1.0f, (float) ((y + 20.0) / 160.0)));
        int v = (int) ((0.32f + 0.55f * t) * 255.0f);
        packed = (v << 16) | (v << 8) | v;
      } else {
        packed = ((red >> 8) << 16) | ((green >> 8) << 8) | (blue >> 8);
      }
      output.putFloat((float) x);
      output.putFloat((float) y);
      output.putFloat((float) z);
      output.putFloat(Float.intBitsToFloat(packed));
      written++;
    }

    String pcdHeader =
        "# .PCD v0.7 - Point Cloud Data file format\n"
            + "VERSION 0.7\n"
            + "FIELDS x y z rgb\n"
            + "SIZE 4 4 4 4\n"
            + "TYPE F F F F\n"
            + "COUNT 1 1 1 1\n"
            + "WIDTH "
            + written
            + "\n"
            + "HEIGHT 1\n"
            + "VIEWPOINT 0 0 0 1 0 0 0\n"
            + "POINTS "
            + written
            + "\n"
            + "DATA binary\n";
    try (var stream = Files.newOutputStream(Path.of(args[1]))) {
      stream.write(pcdHeader.getBytes(StandardCharsets.US_ASCII));
      stream.write(output.array(), 0, output.position());
    }
    System.out.printf("wrote %s: %d points%n", args[1], written);
  }

  private static double read(ByteBuffer input, String type) {
    return switch (type) {
      case "char", "int8" -> input.get();
      case "uchar", "uint8" -> input.get() & 0xff;
      case "short", "int16" -> input.getShort();
      case "ushort", "uint16" -> input.getShort() & 0xffff;
      case "int", "int32" -> input.getInt();
      case "uint", "uint32" -> input.getInt() & 0xffffffffL;
      case "float", "float32" -> input.getFloat();
      case "double", "float64" -> input.getDouble();
      default -> throw new IllegalArgumentException("unsupported PLY type " + type);
    };
  }

  private static int indexOf(byte[] haystack, byte[] needle) {
    outer:
    for (int i = 0; i <= haystack.length - needle.length; i++) {
      for (int j = 0; j < needle.length; j++) {
        if (haystack[i + j] != needle[j]) {
          continue outer;
        }
      }
      return i;
    }
    return -1;
  }
}
