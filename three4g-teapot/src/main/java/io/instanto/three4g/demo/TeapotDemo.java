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
import org.treblereel.gwt.three4g.geometries.CylinderGeometry;
import org.treblereel.gwt.three4g.geometries.PlaneGeometry;
import org.treblereel.gwt.three4g.geometries.TeapotGeometry;
import org.treblereel.gwt.three4g.helpers.GridHelper;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.lights.HemisphereLight;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.materials.parameters.MeshStandardMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * The Utah teapot as the classic three.js addon geometry: a lit standard-material mesh on a small
 * pedestal, slowly turning under OrbitControls.
 */
public final class TeapotDemo {

  private static final String BASE_URL = "../webjars/three/0.187.0/";

  private TeapotDemo() {}

  public static void main(String[] args) {
    HTMLElement status = (HTMLElement) DomGlobal.document.getElementById("status");
    ThreeResources.whenReady(
        BASE_URL,
        List.of(OrbitControls.MODULE, TeapotGeometry.MODULE),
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
    camera.position.set(3.0f, 1.6f, 4.6f);
    camera.lookAt(0.0f, -0.05f, 0.0f);

    WebGLRenderer renderer = new WebGLRenderer();
    renderer.setPixelRatio(DomGlobal.window.devicePixelRatio);
    renderer.setSize(width, height);
    host.appendChild(renderer.domElement);

    scene.add(new HemisphereLight(0xd7eaff, 0x182533, 1.2f));

    DirectionalLight key = new DirectionalLight(0xffffff, 2.3f);
    key.position.set(3.0f, 5.0f, 4.0f);
    scene.add(key);

    DirectionalLight rim = new DirectionalLight(0x4a8ee4, 1.5f);
    rim.position.set(-4.0f, 2.0f, -3.0f);
    scene.add(rim);

    MeshStandardMaterialParameters floorSettings = new MeshStandardMaterialParameters();
    floorSettings.color = new Color(0x0d1820);
    floorSettings.roughness = 0.95f;
    floorSettings.metalness = 0.0f;
    Mesh floor = new Mesh(new PlaneGeometry(14.0f, 14.0f), new MeshStandardMaterial(floorSettings));
    floor.rotation.x = (float) (-Math.PI / 2.0);
    floor.position.y = -1.02f;
    scene.add(floor);

    GridHelper grid = new GridHelper(7, 14, 0x24465e, 0x172a36);
    grid.position.y = -1.01f;
    scene.add(grid);

    MeshStandardMaterialParameters pedestalSettings = new MeshStandardMaterialParameters();
    pedestalSettings.color = new Color(0x132431);
    pedestalSettings.roughness = 0.72f;
    pedestalSettings.metalness = 0.12f;
    Mesh pedestal =
        new Mesh(
            new CylinderGeometry(1.15f, 1.28f, 0.14f, 64),
            new MeshStandardMaterial(pedestalSettings));
    pedestal.position.y = -0.95f;
    scene.add(pedestal);

    MeshStandardMaterialParameters teapotSettings = new MeshStandardMaterialParameters();
    teapotSettings.color = new Color(0x58ccb4);
    teapotSettings.roughness = 0.28f;
    teapotSettings.metalness = 0.18f;
    MeshStandardMaterial teapotMaterial = new MeshStandardMaterial(teapotSettings);
    teapotMaterial.side = 2;
    Mesh teapot =
        new Mesh(new TeapotGeometry(0.72f, 14, true, true, true, true, true), teapotMaterial);
    teapot.position.y = -0.15f;
    scene.add(teapot);

    OrbitControls controls = new OrbitControls(camera, renderer.domElement);
    controls.enableDamping = true;
    controls.enablePan = false;
    controls.minDistance = 3.0;
    controls.maxDistance = 9.0;
    controls.target.set(0.0f, -0.05f, 0.0f);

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
          double now = DomGlobal.performance.now() / 1000.0;
          teapot.rotation.y = (float) (now * 0.35);
          controls.update();
          renderer.render(scene, camera);
        });

    status.textContent = "three.js " + revision() + " · Utah teapot";
    status.setAttribute("data-state", "ready");
  }

  private static String revision() {
    return String.valueOf(Js.asPropertyMap(Js.global().get("THREE")).get("REVISION"));
  }
}
