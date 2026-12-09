/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import elemental2.dom.DomGlobal;
import java.util.List;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.geometries.PlaneGeometry;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.lights.HemisphereLight;
import org.treblereel.gwt.three4g.loaders.GLTFLoader;
import org.treblereel.gwt.three4g.loaders.PCDLoader;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.materials.PointsMaterial;
import org.treblereel.gwt.three4g.materials.parameters.PointsMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * Five views of the same 1 km LiDAR square: a mean surface, an all-points surface, ground plus
 * buildings, bare ground, and the point cloud itself. Select with {@code
 * ?mode=mean|all|built|ground|points}.
 */
public final class LidarDemo {

  private static final String SOURCE = "EA LiDAR 2020 · Waterloo · ";

  private LidarDemo() {}

  public static void main(String[] args) {
    DemoPage.open(
        DemoPage.THREE_FROM_SUBFOLDER,
        List.of(OrbitControls.MODULE, GLTFLoader.MODULE, PCDLoader.MODULE),
        LidarDemo::build);
  }

  private static void build(DemoPage page) {
    String mode = mode();
    Scene scene = new Scene();
    scene.background = new Color(0x0b1118);

    PerspectiveCamera camera = page.camera(42, 1.0, 5000.0);
    camera.position.set(650.0, 480.0, 780.0);
    camera.lookAt(0.0, 30.0, 0.0);

    scene.add(new HemisphereLight(0xd7eaff, 0x182533, 0.65));
    DirectionalLight key = new DirectionalLight(0xffffff, 1.6);
    key.position.set(400.0, 700.0, 500.0);
    scene.add(key);
    DirectionalLight rim = new DirectionalLight(0x4a8ee4, 0.5);
    rim.position.set(-500.0, 300.0, -400.0);
    scene.add(rim);
    scene.add(water());

    OrbitControls controls = new OrbitControls(camera, page.renderer().domElement);
    controls.enableDamping = true;
    controls.target.set(0.0, 30.0, 0.0);
    controls.minDistance = 250.0;
    controls.maxDistance = 2200.0;

    if ("points".equals(mode)) {
      loadPoints(page, scene);
    } else {
      loadSurface(page, scene, mode);
    }
    page.animate(scene, camera, (seconds, delta) -> controls.update());
  }

  private static Mesh water() {
    MeshStandardMaterial material = DemoPage.standard(0x123a4a, 0.25, 0.1);
    material.transparent = true;
    material.opacity = 0.9;
    Mesh water = new Mesh(new PlaneGeometry(1200.0, 1200.0), material);
    water.rotation.x = -Math.PI / 2.0;
    water.position.y = 0.2;
    return water;
  }

  private static void loadPoints(DemoPage page, Scene scene) {
    String file = "models/waterloo-points-2m.pcd";
    page.loading("Loading " + file + "…");
    new PCDLoader()
        .loadAsync(file)
        .then(
            points -> {
              PointsMaterialParameters settings = new PointsMaterialParameters();
              settings.size = 2.2;
              settings.sizeAttenuation = false;
              settings.color = new Color(0xb8c4cc);
              points.material = new PointsMaterial(settings);
              scene.add(points);
              page.ready(SOURCE + "point cloud · 2 m");
              return null;
            },
            failure -> {
              page.failed("Could not load " + file + ": " + failure);
              return null;
            });
  }

  private static void loadSurface(DemoPage page, Scene scene, String mode) {
    String file = "models/waterloo-" + mode + "-6m.glb";
    page.loading("Loading " + file + "…");
    new GLTFLoader()
        .loadAsync(file)
        .then(
            gltf -> {
              scene.add(gltf.scene);
              page.ready(SOURCE + label(mode));
              return null;
            },
            failure -> {
              page.failed("Could not load " + file + ": " + failure);
              return null;
            });
  }

  private static String label(String mode) {
    return switch (mode) {
      case "all" -> "all-points surface · 6 m";
      case "built" -> "ground + buildings · 6 m";
      case "ground" -> "ground only · 6 m";
      default -> "mean surface · 6 m";
    };
  }

  private static String mode() {
    String search = DomGlobal.window.location.search;
    int start = search == null ? -1 : search.indexOf("mode=");
    if (start < 0) {
      return "mean";
    }
    String mode = search.substring(start + 5);
    int end = mode.indexOf('&');
    if (end >= 0) {
      mode = mode.substring(0, end);
    }
    return switch (mode) {
      case "all", "built", "ground", "points" -> mode;
      default -> "mean";
    };
  }
}
