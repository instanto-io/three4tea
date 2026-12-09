/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import elemental2.dom.DomGlobal;
import elemental2.dom.Element;
import elemental2.dom.HTMLElement;
import java.util.List;
import java.util.function.Consumer;
import jsinterop.base.Js;
import org.treblereel.gwt.three4g.ThreeResources;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.materials.parameters.MeshStandardMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * The parts every demo page shares.
 *
 * <p>A page has two elements: {@code #view}, which the renderer fills, and {@code #status}, a line
 * of text whose {@code data-state} attribute is {@code loading}, {@code ready} or {@code error}.
 * The browser tests wait for that attribute.
 *
 * <pre>{@code
 * DemoPage.open(DemoPage.THREE_FROM_SUBFOLDER, List.of(OrbitControls.MODULE), page -> {
 *   Scene scene = new Scene();
 *   PerspectiveCamera camera = page.camera(42, 0.1, 100);
 *   // add objects to the scene
 *   page.animate(scene, camera, frame -> controls.update());
 *   page.ready("Utah teapot");
 * });
 * }</pre>
 */
public final class DemoPage {

  /** The three.js files for a page at the root of the site. */
  public static final String THREE_FROM_ROOT = ThreeResources.DEFAULT_BASE_URL;

  /** The three.js files for a page one folder down, such as {@code /logos/}. */
  public static final String THREE_FROM_SUBFOLDER = "../" + ThreeResources.DEFAULT_BASE_URL;

  /** Called once per frame, before the scene is drawn. */
  @FunctionalInterface
  public interface Frame {

    /**
     * Updates the scene for this frame.
     *
     * @param seconds the time since the page started, in seconds
     * @param delta the time since the previous frame, in seconds
     */
    void update(double seconds, double delta);
  }

  private final HTMLElement status;
  private final HTMLElement view;
  private final WebGLRenderer renderer;
  private int width;
  private int height;

  private DemoPage(HTMLElement status, HTMLElement view) {
    this.status = status;
    this.view = view;
    this.width = Math.max(1, view.clientWidth);
    this.height = Math.max(1, view.clientHeight);
    this.renderer = new WebGLRenderer();
    renderer.setPixelRatio(DomGlobal.window.devicePixelRatio);
    renderer.setSize(width, height);
    view.appendChild(renderer.domElement);
  }

  /**
   * Loads three.js and the addons, then builds the page with {@code build}. If loading fails, the
   * status line shows why.
   *
   * @param threeDirectory where the three.js files are, such as {@link #THREE_FROM_ROOT}
   * @param addons the addon modules the page uses
   * @param build builds the scene
   */
  public static void open(String threeDirectory, List<String> addons, Consumer<DemoPage> build) {
    HTMLElement status = element("status");
    HTMLElement view = element("view");
    ThreeResources.whenReady(
        threeDirectory,
        addons,
        () -> build.accept(new DemoPage(status, view)),
        message -> show(status, message, "error"));
  }

  /**
   * Returns a camera sized to the page.
   *
   * @param fov the vertical field of view, in degrees
   * @param near the nearest distance drawn
   * @param far the farthest distance drawn
   * @return the camera
   */
  public PerspectiveCamera camera(double fov, double near, double far) {
    return new PerspectiveCamera(fov, (double) width / height, near, far);
  }

  /**
   * Returns the renderer, already added to the page.
   *
   * @return the renderer
   */
  public WebGLRenderer renderer() {
    return renderer;
  }

  /**
   * Starts drawing {@code scene} every frame. When the page changes size, the renderer and camera
   * follow it.
   *
   * @param scene the scene to draw
   * @param camera the camera to draw it from
   * @param frame updates the scene before each frame is drawn
   */
  public void animate(Scene scene, PerspectiveCamera camera, Frame frame) {
    double start = DomGlobal.performance.now();
    double[] previous = {start};
    renderer.setAnimationLoop(
        () -> {
          follow(camera);
          double now = DomGlobal.performance.now();
          frame.update((now - start) / 1000.0, (now - previous[0]) / 1000.0);
          previous[0] = now;
          renderer.render(scene, camera);
        });
  }

  private void follow(PerspectiveCamera camera) {
    int w = view.clientWidth;
    int h = view.clientHeight;
    if (w > 0 && h > 0 && (w != width || h != height)) {
      width = w;
      height = h;
      renderer.setSize(w, h);
      camera.aspect = (double) w / h;
      camera.updateProjectionMatrix();
    }
  }

  /**
   * Returns the page's width divided by its height.
   *
   * @return the aspect ratio
   */
  public double aspect() {
    return (double) width / height;
  }

  /**
   * Shows {@code text} while the page is still loading something.
   *
   * @param text what the page is waiting for
   */
  public void loading(String text) {
    show(status, text, "loading");
  }

  /**
   * Marks the page as ready, showing the three.js release and {@code description}.
   *
   * @param description what the page shows
   */
  public void ready(String description) {
    show(status, "three.js r" + revision() + " · " + description, "ready");
  }

  /**
   * Marks the page as failed.
   *
   * @param message what went wrong
   */
  public void failed(String message) {
    show(status, message, "error");
  }

  /**
   * Returns a lit material with the given colour and surface.
   *
   * @param colour the colour as {@code 0xRRGGBB}
   * @param roughness from 0, mirror-like, to 1, matt
   * @param metalness from 0, non-metal, to 1, metal
   * @return the material
   */
  public static MeshStandardMaterial standard(int colour, double roughness, double metalness) {
    MeshStandardMaterialParameters settings = new MeshStandardMaterialParameters();
    settings.color = new Color(colour);
    settings.roughness = roughness;
    settings.metalness = metalness;
    return new MeshStandardMaterial(settings);
  }

  /**
   * Returns the three.js release number, such as {@code 187}.
   *
   * @return the value of {@code THREE.REVISION}
   */
  public static String revision() {
    return String.valueOf(Js.asPropertyMap(Js.global().get("THREE")).get("REVISION"));
  }

  private static HTMLElement element(String id) {
    Element element = DomGlobal.document.getElementById(id);
    if (element == null) {
      throw new IllegalStateException("The page has no element with id \"" + id + "\"");
    }
    return Js.uncheckedCast(element);
  }

  private static void show(HTMLElement status, String text, String state) {
    status.textContent = text;
    status.setAttribute("data-state", state);
  }
}
