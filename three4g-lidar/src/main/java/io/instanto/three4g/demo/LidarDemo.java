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
import org.treblereel.gwt.three4g.geometries.PlaneGeometry;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.lights.HemisphereLight;
import org.treblereel.gwt.three4g.loaders.GLTFLoader;
import org.treblereel.gwt.three4g.loaders.PCDLoader;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.materials.PointsMaterial;
import org.treblereel.gwt.three4g.materials.parameters.MeshStandardMaterialParameters;
import org.treblereel.gwt.three4g.materials.parameters.PointsMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * Five views of the same 1 km LiDAR square: a mean surface, an all-points surface, ground plus
 * buildings, bare ground, and the point cloud itself. Select with {@code
 * ?mode=mean|all|built|ground|points}.
 */
public final class LidarDemo {

  private static final String BASE_URL = "../webjars/three/0.187.0/";

  private LidarDemo() {}

  public static void main(String[] args) {
    HTMLElement status = (HTMLElement) DomGlobal.document.getElementById("status");
    ThreeResources.whenReady(
        BASE_URL,
        List.of(OrbitControls.MODULE, GLTFLoader.MODULE, PCDLoader.MODULE),
        () -> start(status),
        message -> {
          status.textContent = message;
          status.setAttribute("data-state", "error");
        });
  }

  private static void start(HTMLElement status) {
    String mode = mode();
    HTMLElement host = (HTMLElement) DomGlobal.document.getElementById("view");
    double width = Math.max(1, host.clientWidth);
    double height = Math.max(1, host.clientHeight);

    Scene scene = new Scene();
    scene.background = new Color(0x0b1118);

    PerspectiveCamera camera = new PerspectiveCamera(42, (float) (width / height), 1.0f, 5000.0f);
    camera.position.set(650.0f, 480.0f, 780.0f);
    camera.lookAt(0.0f, 30.0f, 0.0f);

    WebGLRenderer renderer = new WebGLRenderer();
    renderer.setPixelRatio(DomGlobal.window.devicePixelRatio);
    renderer.setSize(width, height);
    host.appendChild(renderer.domElement);

    scene.add(new HemisphereLight(0xd7eaff, 0x182533, 0.65f));

    DirectionalLight key = new DirectionalLight(0xffffff, 1.6f);
    key.position.set(400.0f, 700.0f, 500.0f);
    scene.add(key);

    DirectionalLight rim = new DirectionalLight(0x4a8ee4, 0.5f);
    rim.position.set(-500.0f, 300.0f, -400.0f);
    scene.add(rim);

    MeshStandardMaterialParameters waterSettings = new MeshStandardMaterialParameters();
    waterSettings.color = new Color(0x123a4a);
    waterSettings.roughness = 0.25f;
    waterSettings.metalness = 0.1f;
    waterSettings.transparent = true;
    waterSettings.opacity = 0.9f;
    Mesh water =
        new Mesh(new PlaneGeometry(1200.0f, 1200.0f), new MeshStandardMaterial(waterSettings));
    water.rotation.x = (float) (-Math.PI / 2.0);
    water.position.y = 0.2f;
    scene.add(water);

    OrbitControls controls = new OrbitControls(camera, renderer.domElement);
    controls.enableDamping = true;
    controls.target.set(0.0f, 30.0f, 0.0f);
    controls.minDistance = 250.0f;
    controls.maxDistance = 2200.0f;

    if ("points".equals(mode)) {
      new PCDLoader()
          .loadAsync("models/waterloo-points-2m.pcd")
          .then(
              points -> {
                PointsMaterialParameters settings = new PointsMaterialParameters();
                settings.size = 2.2;
                settings.sizeAttenuation = false;
                settings.color = new Color(0xffffff);
                settings.vertexColors = 1;
                points.material = new PointsMaterial(settings);
                scene.add(points);
                ready(status, "point cloud · 2 m");
                return null;
              },
              failure -> {
                error(status, failure);
                return null;
              });
    } else {
      new GLTFLoader()
          .loadAsync("models/waterloo-" + mode + "-6m.glb")
          .then(
              gltf -> {
                scene.add(gltf.scene);
                ready(status, label(mode));
                return null;
              },
              failure -> {
                error(status, failure);
                return null;
              });
    }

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
          controls.update();
          renderer.render(scene, camera);
        });
  }

  private static Object error(HTMLElement status, Object failure) {
    status.textContent = "Could not load the LiDAR view: " + failure;
    status.setAttribute("data-state", "error");
    return null;
  }

  private static void ready(HTMLElement status, String label) {
    status.textContent = "EA LiDAR 2020 · Waterloo · " + label + " · three.js " + revision();
    status.setAttribute("data-state", "ready");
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
    if (search == null) {
      return "mean";
    }
    int start = search.indexOf("mode=");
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

  private static String revision() {
    return String.valueOf(Js.asPropertyMap(Js.global().get("THREE")).get("REVISION"));
  }
}
