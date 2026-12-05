/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLElement;
import java.util.List;
import jsinterop.base.Js;
import org.treblereel.gwt.three4g.ThreeResources;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.extras.core.Shape;
import org.treblereel.gwt.three4g.extras.core.ShapePath;
import org.treblereel.gwt.three4g.geometries.CylinderGeometry;
import org.treblereel.gwt.three4g.geometries.ExtrudeGeometry;
import org.treblereel.gwt.three4g.geometries.PlaneGeometry;
import org.treblereel.gwt.three4g.geometries.parameters.ExtrudeGeometryParameters;
import org.treblereel.gwt.three4g.helpers.GridHelper;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.lights.HemisphereLight;
import org.treblereel.gwt.three4g.loaders.SVGLoader;
import org.treblereel.gwt.three4g.loaders.SVGResult;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.materials.parameters.MeshStandardMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.Group;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * The Instanto, Sarto and Verrai marks rebuilt as extruded 3D objects. The SVGs are parsed with the
 * three.js SVGLoader addon; every SVG path becomes an extruded Shape with its own brand colour.
 */
public final class Logos3dDemo {

  private static final String BASE_URL = "../webjars/three/0.187.0/";
  private static final String[] FILES = {"instanto", "sarto", "verrai"};

  private static final int[][] PALETTES = {
    {0x5ea3f5, 0xf5e47e, 0x58ccb4, 0xd6bc45, 0xf5e47e, 0xf5e47e},
    {0x3574c4, 0x5ea3f5, 0x3574c4, 0x3574c4, 0x4a90e2, 0x4a90e2, 0x58ccb4, 0x7ae8c8, 0x58ccb4},
    {0x4a8ee4, 0x6cb4fb, 0x3572c6, 0xd6bc45, 0xf5e47e}
  };

  private Logos3dDemo() {}

  public static void main(String[] args) {
    HTMLElement status = (HTMLElement) DomGlobal.document.getElementById("status");
    ThreeResources.whenReady(
        BASE_URL,
        List.of(OrbitControls.MODULE, SVGLoader.MODULE),
        () -> start(status),
        message -> {
          status.textContent = message;
          status.setAttribute("data-state", "error");
        });
  }

  private static void start(HTMLElement status) {
    HTMLElement host = (HTMLElement) DomGlobal.document.getElementById("view");
    double width = Math.max(1, host.clientWidth);
    double height = Math.max(1, host.clientHeight);

    Scene scene = new Scene();
    scene.background = new Color(0x0b1118);

    PerspectiveCamera camera = new PerspectiveCamera(42, (float) (width / height), 0.1f, 100);
    camera.position.set(0.0f, 1.5f, 7.8f);
    camera.lookAt(0.0f, 0.05f, 0.0f);

    WebGLRenderer renderer = new WebGLRenderer();
    renderer.setPixelRatio(DomGlobal.window.devicePixelRatio);
    renderer.setSize(width, height);
    host.appendChild(renderer.domElement);

    scene.add(new HemisphereLight(0xd7eaff, 0x182533, 1.2f));

    DirectionalLight key = new DirectionalLight(0xffffff, 2.3f);
    key.position.set(3.0f, 5.0f, 5.0f);
    scene.add(key);

    DirectionalLight rim = new DirectionalLight(0x4a8ee4, 1.3f);
    rim.position.set(-4.0f, 2.0f, -4.0f);
    scene.add(rim);

    MeshStandardMaterialParameters floorSettings = new MeshStandardMaterialParameters();
    floorSettings.color = new Color(0x0d1820);
    floorSettings.roughness = 0.95f;
    floorSettings.metalness = 0.0f;
    Mesh floor = new Mesh(new PlaneGeometry(18.0f, 18.0f), new MeshStandardMaterial(floorSettings));
    floor.rotation.x = (float) (-Math.PI / 2.0);
    floor.position.y = -1.30f;
    scene.add(floor);

    GridHelper grid = new GridHelper(9, 18, 0x24465e, 0x172a36);
    grid.position.y = -1.29f;
    scene.add(grid);

    Group stage = new Group();
    scene.add(stage);

    Group[] spinners = new Group[FILES.length];
    final int[] loaded = {0};

    for (int i = 0; i < FILES.length; i++) {
      Group card = new Group();
      card.position.x = (i - 1) * 3.05f;
      stage.add(card);

      MeshStandardMaterialParameters pedestalSettings = new MeshStandardMaterialParameters();
      pedestalSettings.color = new Color(0x132431);
      pedestalSettings.roughness = 0.72f;
      pedestalSettings.metalness = 0.12f;
      Mesh pedestal =
          new Mesh(
              new CylinderGeometry(1.22f, 1.34f, 0.14f, 64),
              new MeshStandardMaterial(pedestalSettings));
      pedestal.position.y = -1.19f;
      card.add(pedestal);

      Group spinner = new Group();
      card.add(spinner);
      spinners[i] = spinner;

      final int index = i;
      new SVGLoader()
          .load(
              "assets/" + FILES[i] + ".svg",
              result -> {
                addMark(result, spinner, PALETTES[index]);
                loaded[0]++;
                if (loaded[0] == FILES.length) {
                  status.textContent = "three.js " + revision() + " · 3D marks";
                  status.setAttribute("data-state", "ready");
                }
              });
    }

    OrbitControls controls = new OrbitControls(camera, renderer.domElement);
    controls.enableDamping = true;
    controls.enablePan = false;
    controls.minDistance = 4.5;
    controls.maxDistance = 11.0;
    controls.target.set(0.0f, 0.05f, 0.0f);

    double[] size = {width, height};
    renderer.setAnimationLoop(
        () -> {
          double w = host.clientWidth;
          double h = host.clientHeight;
          if (w > 0 && h > 0 && (w != size[0] || h != size[1])) {
            size[0] = w;
            size[1] = h;
            renderer.setSize(w, h);
            camera.aspect = (float) (w / h);
            camera.updateProjectionMatrix();
          }
          double aspect = w / h;
          float scale = (float) Math.min(1.0, aspect / 1.4);
          stage.scale.set(scale, scale, scale);

          double now = DomGlobal.performance.now() / 1000.0;
          for (int i = 0; i < spinners.length; i++) {
            spinners[i].rotation.y = (float) (Math.sin(now * 0.45 + i * 1.2) * 0.18);
            spinners[i].position.y = (float) (Math.sin(now * 0.65 + i * 1.1) * 0.045);
          }
          controls.update();
          renderer.render(scene, camera);
        });

    status.textContent = "Loading marks…";
  }

  private static void addMark(SVGResult result, Group spinner, int[] palette) {
    if (result == null || result.paths == null) {
      return;
    }
    Group mark = new Group();
    float scale = 0.035f;
    mark.scale.set(scale, -scale, scale);
    mark.position.set(-32.0f * scale, 32.0f * scale, 0.0f);
    spinner.add(mark);

    for (int p = 0; p < result.paths.length; p++) {
      ShapePath path = result.paths[p];
      Shape[] shapes = path.toShapes(false, false);
      if (shapes == null) {
        continue;
      }
      int colour = palette[p % palette.length];

      MeshStandardMaterialParameters settings = new MeshStandardMaterialParameters();
      settings.color = new Color(colour);
      settings.roughness = 0.34f;
      settings.metalness = 0.22f;

      ExtrudeGeometryParameters extrusion = new ExtrudeGeometryParameters();
      extrusion.depth = 7.5f;
      extrusion.steps = 1;
      extrusion.bevelEnabled = true;
      extrusion.bevelThickness = 0.55f;
      extrusion.bevelSize = 0.55f;
      extrusion.bevelSegments = 2;
      extrusion.curveSegments = 10;

      MeshStandardMaterial material = new MeshStandardMaterial(settings);
      for (Shape shape : shapes) {
        Mesh piece = new Mesh(new ExtrudeGeometry(shape, extrusion), material);
        piece.position.z = p * 0.12f;
        mark.add(piece);
      }
    }
  }

  private static String revision() {
    return String.valueOf(Js.asPropertyMap(Js.global().get("THREE")).get("REVISION"));
  }
}
