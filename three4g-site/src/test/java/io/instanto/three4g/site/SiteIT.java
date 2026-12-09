/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.site;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

/**
 * Opens every page of the published site, and the binding checks page, in Chromium and WebKit.
 *
 * <p>Each demo page must reach {@code data-state="ready"} without a script error and must draw
 * something: its canvas must hold more than a handful of colours. The checks page must report every
 * check as passed.
 */
@RunWith(Parameterized.class)
public class SiteIT {

  private static final Path SITE = Path.of("target/site").toAbsolutePath().normalize();
  private static final Path CHECKS = Path.of("target/demo-site").toAbsolutePath().normalize();
  private static final Path SCREENSHOTS = Path.of("target/screenshots");
  private static final double TIMEOUT_MS = 30_000;
  private static final int MIN_COLOURS = 8;

  private static final Map<String, String> TYPES =
      Map.of(
          "html", "text/html; charset=utf-8",
          "js", "text/javascript; charset=utf-8",
          "map", "application/json; charset=utf-8",
          "png", "image/png",
          "svg", "image/svg+xml",
          "glb", "model/gltf-binary",
          "json", "application/json; charset=utf-8",
          "pcd", "application/octet-stream");

  private static HttpServer server;
  private static String origin;

  private final String engine;

  public SiteIT(String engine) {
    this.engine = engine;
  }

  @Parameterized.Parameters(name = "{0}")
  public static Object[] engines() {
    return new Object[] {"chromium", "webkit"};
  }

  @BeforeClass
  public static void serve() throws IOException {
    server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext("/", SiteIT::respond);
    server.start();
    origin = "http://127.0.0.1:" + server.getAddress().getPort();
    Files.createDirectories(SCREENSHOTS);
  }

  @AfterClass
  public static void stop() {
    server.stop(0);
  }

  @Test
  public void sphereDemoDraws() throws IOException {
    assertPageDraws("/", "spheres");
  }

  @Test
  public void logoDemoDraws() throws IOException {
    assertPageDraws("/logos/", "logos");
  }

  @Test
  public void extrudedLogoDemoDraws() throws IOException {
    assertPageDraws("/logos3d/", "logos3d");
  }

  @Test
  public void teapotDemoDraws() throws IOException {
    assertPageDraws("/teapot/", "teapot");
  }

  @Test
  public void gltfDemoDraws() throws IOException {
    assertPageDraws("/gltf/", "gltf");
  }

  @Test
  public void lidarSurfaceDraws() throws IOException {
    assertPageDraws("/lidar/", "lidar");
  }

  @Test
  public void lidarPointCloudDraws() throws IOException {
    assertPageDraws("/lidar/?mode=points", "lidar-points");
  }

  @Test
  public void everyPageLinksToTheOthers() throws IOException {
    Pattern link = Pattern.compile("href=\"([^\":?]+)\"");
    List<String> pages = List.of("", "logos/", "logos3d/", "teapot/", "gltf/", "lidar/");
    for (String page : pages) {
      String html = Files.readString(SITE.resolve(page).resolve("index.html"));
      Set<String> targets = new HashSet<>();
      Matcher matcher = link.matcher(html);
      while (matcher.find()) {
        Path target = SITE.resolve(page).resolve(matcher.group(1)).normalize();
        assertTrue(page + " links to missing " + matcher.group(1), Files.exists(target));
        targets.add(SITE.relativize(target).toString());
      }
      for (String other : pages) {
        String expected = other.isEmpty() ? "" : other.substring(0, other.length() - 1);
        assertTrue(
            "/" + page + " does not link to /" + other,
            other.equals(page) || targets.contains(expected));
      }
    }
  }

  @Test
  public void bindingChecksPass() {
    try (Playwright playwright = Playwright.create();
        Browser browser = launch(playwright)) {
      Page page = browser.newPage();
      // One check loads a missing addon on purpose, so the browser logs a 404: only uncaught
      // script errors count here.
      List<String> errors = new ArrayList<>();
      page.onPageError(errors::add);
      page.navigate(origin + "/checks/");
      String state = awaitState(page);
      String failed = page.locator("[data-result=fail]").allTextContents().toString();
      assertEquals(page.locator("#status").textContent() + " " + failed, "ready", state);
      assertTrue(page.locator("[data-result=pass]").count() >= 10);
      assertTrue(errors.toString(), errors.isEmpty());
    }
  }

  private void assertPageDraws(String path, String name) throws IOException {
    try (Playwright playwright = Playwright.create();
        Browser browser = launch(playwright)) {
      Page page = browser.newPage(new Browser.NewPageOptions().setViewportSize(900, 600));
      List<String> errors = recordErrors(page);
      page.navigate(origin + path);
      String state = awaitState(page);
      assertEquals(
          path + " says: " + page.locator("#status").textContent() + " " + errors, "ready", state);
      assertTrue(page.locator("#status").textContent().contains("three.js r"));
      // Let a few frames draw before looking.
      page.waitForTimeout(500);
      byte[] png =
          page.locator("canvas")
              .screenshot(
                  new com.microsoft.playwright.Locator.ScreenshotOptions()
                      .setPath(SCREENSHOTS.resolve(name + "-" + engine + ".png")));
      int colours = colours(png);
      assertTrue(path + " drew only " + colours + " colours", colours >= MIN_COLOURS);
      assertTrue(path + " " + errors, errors.isEmpty());
    }
  }

  private Browser launch(Playwright playwright) {
    BrowserType type = engine.equals("webkit") ? playwright.webkit() : playwright.chromium();
    return type.launch();
  }

  private static List<String> recordErrors(Page page) {
    List<String> errors = new ArrayList<>();
    page.onPageError(errors::add);
    page.onConsoleMessage(
        message -> {
          if ("error".equals(message.type())) {
            errors.add(message.text());
          }
        });
    return errors;
  }

  /** Waits until the page leaves the loading state and returns the state it reached. */
  private static String awaitState(Page page) {
    page.waitForFunction(
        "document.querySelector('#status').dataset.state !== 'loading'",
        null,
        new Page.WaitForFunctionOptions().setTimeout(TIMEOUT_MS));
    return page.locator("#status").getAttribute("data-state");
  }

  private static int colours(byte[] png) throws IOException {
    BufferedImage image = ImageIO.read(new ByteArrayInputStream(png));
    Set<Integer> seen = new HashSet<>();
    for (int y = 0; y < image.getHeight(); y += 4) {
      for (int x = 0; x < image.getWidth(); x += 4) {
        seen.add(image.getRGB(x, y));
        if (seen.size() >= MIN_COLOURS) {
          return seen.size();
        }
      }
    }
    return seen.size();
  }

  private static void respond(HttpExchange exchange) throws IOException {
    try (exchange) {
      String request = exchange.getRequestURI().getPath();
      Path file = find(request.substring(1));
      if (file == null) {
        byte[] body = "Not found".getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(404, body.length);
        try (OutputStream output = exchange.getResponseBody()) {
          output.write(body);
        }
        return;
      }
      String name = file.getFileName().toString();
      String extension = name.substring(name.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
      exchange
          .getResponseHeaders()
          .set("Content-Type", TYPES.getOrDefault(extension, "application/octet-stream"));
      exchange.sendResponseHeaders(200, Files.size(file));
      try (OutputStream output = exchange.getResponseBody()) {
        Files.copy(file, output);
      }
    }
  }

  /** Looks in the site first, then in this module's own pages (the checks page). */
  private static Path find(String relative) {
    for (Path root : List.of(SITE, CHECKS)) {
      Path file = root.resolve(relative).normalize();
      if (file.startsWith(root) && Files.isDirectory(file)) {
        file = file.resolve("index.html");
      }
      if (file.startsWith(root) && Files.isRegularFile(file)) {
        return file;
      }
    }
    return null;
  }
}
