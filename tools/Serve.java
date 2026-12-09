/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;

/**
 * Serves a built demo directory for local checks.
 *
 * <pre>{@code
 * java tools/Serve.java 8241 three4g-site/target/site
 * }</pre>
 *
 * <p>Defaults to port 8241 and {@code three4g-site/target/site}, the whole site with every demo. Only loopback is bound. The server is meant for
 * development; it does not implement caching, ranges or directory listings.
 */
public final class Serve {

  private static final Map<String, String> CONTENT_TYPES =
      Map.ofEntries(
          Map.entry("html", "text/html; charset=utf-8"),
          Map.entry("js", "text/javascript; charset=utf-8"),
          Map.entry("mjs", "text/javascript; charset=utf-8"),
          Map.entry("css", "text/css; charset=utf-8"),
          Map.entry("json", "application/json; charset=utf-8"),
          Map.entry("map", "application/json; charset=utf-8"),
          Map.entry("glb", "model/gltf-binary"),
          Map.entry("gltf", "model/gltf+json"),
          Map.entry("bin", "application/octet-stream"),
          Map.entry("wasm", "application/wasm"),
          Map.entry("svg", "image/svg+xml"),
          Map.entry("png", "image/png"),
          Map.entry("jpg", "image/jpeg"),
          Map.entry("jpeg", "image/jpeg"),
          Map.entry("webp", "image/webp"),
          Map.entry("ico", "image/x-icon"),
          Map.entry("txt", "text/plain; charset=utf-8"),
          Map.entry("md", "text/markdown; charset=utf-8"),
          Map.entry("woff", "font/woff"),
          Map.entry("woff2", "font/woff2"));

  private Serve() {}

  public static void main(String[] args) throws IOException {
    int port = args.length > 0 ? Integer.parseInt(args[0]) : 8241;
    Path root =
        Path.of(args.length > 1 ? args[1] : "three4g-site/target/site").toAbsolutePath().normalize();

    HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
    server.createContext("/", exchange -> respond(exchange, root));
    server.start();
    System.out.printf(
        Locale.ROOT, "Serving %s at http://127.0.0.1:%d/%n", root, port);
  }

  private static void respond(HttpExchange exchange, Path root) throws IOException {
    try (exchange) {
      String request = exchange.getRequestURI().getPath();
      Path resolved = root.resolve(request.startsWith("/") ? request.substring(1) : request);
      resolved = resolved.normalize();

      if (resolved.startsWith(root) && Files.isDirectory(resolved)) {
        resolved = resolved.resolve("index.html");
      }
      if (!resolved.startsWith(root) || !Files.isRegularFile(resolved)) {
        notFound(exchange);
        return;
      }

      exchange.getResponseHeaders().set("Content-Type", contentType(resolved));
      exchange.getResponseHeaders().set("Cache-Control", "no-store");
      if ("HEAD".equals(exchange.getRequestMethod())) {
        exchange.sendResponseHeaders(200, -1);
        return;
      }
      exchange.sendResponseHeaders(200, Files.size(resolved));
      try (OutputStream body = exchange.getResponseBody()) {
        Files.copy(resolved, body);
      }
    }
  }

  private static void notFound(HttpExchange exchange) throws IOException {
    byte[] body = "Not found".getBytes(StandardCharsets.UTF_8);
    exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
    exchange.sendResponseHeaders(404, body.length);
    try (OutputStream output = exchange.getResponseBody()) {
      output.write(body);
    }
  }

  private static String contentType(Path path) {
    String name = path.getFileName().toString();
    int dot = name.lastIndexOf('.');
    if (dot < 0) {
      return "application/octet-stream";
    }
    return CONTENT_TYPES.getOrDefault(
        name.substring(dot + 1).toLowerCase(Locale.ROOT), "application/octet-stream");
  }
}
