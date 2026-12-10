/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import elemental2.dom.CanvasRenderingContext2D;
import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLCanvasElement;
import elemental2.dom.HTMLElement;
import java.util.List;
import jsinterop.base.Js;
import org.treblereel.gwt.three4g.ThreeResources;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.geometries.PlaneGeometry;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.lights.HemisphereLight;
import org.treblereel.gwt.three4g.loaders.PCDLoader;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.materials.PointsMaterial;
import org.treblereel.gwt.three4g.materials.parameters.MeshStandardMaterialParameters;
import org.treblereel.gwt.three4g.materials.parameters.PointsMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;
import org.treblereel.gwt.three4g.textures.CanvasTexture;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * A 1 km point cloud over Waterloo and the Thames, sampled at 2 m from the Environment Agency
 * National LIDAR Programme 2020. The points are height-shaded neutral grey with round sprites.
 */
public final class LidarDemo {

  private static final String BASE_URL = "../webjars/three/0.187.0/";

  private LidarDemo() {}

  public static void main(String[] args) {
    HTMLElement status = (HTMLElement) DomGlobal.document.getElementById("status");
    ThreeResources.whenReady(
        BASE_URL,
        List.of(OrbitControls.MODULE, PCDLoader.MODULE),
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

    new PCDLoader()
        .loadAsync("models/waterloo-points-grey-2m.pcd")
        .then(
            points -> {
              PointsMaterialParameters settings = new PointsMaterialParameters();
              settings.size = 3.0f;
              settings.sizeAttenuation = false;
              settings.color = new Color(0xffffff);
              settings.vertexColors = 1;
              settings.map = pointTexture();
              settings.alphaTest = 0.5f;
              points.material = new PointsMaterial(settings);
              scene.add(points);
              status.textContent =
                  "EA LiDAR 2020 · Waterloo · 2 m point cloud · three.js " + revision();
              status.setAttribute("data-state", "ready");
              return null;
            },
            failure -> {
              status.textContent = "Could not load the point cloud: " + failure;
              status.setAttribute("data-state", "error");
              return null;
            });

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

  private static Texture pointTexture() {
    HTMLCanvasElement canvas = (HTMLCanvasElement) DomGlobal.document.createElement("canvas");
    canvas.width = 32;
    canvas.height = 32;
    CanvasRenderingContext2D context =
        (CanvasRenderingContext2D) Js.uncheckedCast(canvas.getContext("2d"));
    context.beginPath();
    context.arc(16.0, 16.0, 14.0, 0.0, Math.PI * 2.0);
    context.fillStyle = elemental2.dom.BaseRenderingContext2D.FillStyleUnionType.of("#ffffff");
    context.fill();
    return new CanvasTexture(canvas);
  }

  private static String revision() {
    return String.valueOf(Js.asPropertyMap(Js.global().get("THREE")).get("REVISION"));
  }
}
