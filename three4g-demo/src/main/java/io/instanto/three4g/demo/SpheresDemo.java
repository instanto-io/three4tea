/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLElement;
import java.util.List;
import org.treblereel.gwt.three4g.ThreeResources;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.core.BufferGeometry;
import org.treblereel.gwt.three4g.core.bufferattributes.Float32BufferAttribute;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.geometries.BoxGeometry;
import org.treblereel.gwt.three4g.geometries.EdgesGeometry;
import org.treblereel.gwt.three4g.geometries.SphereGeometry;
import org.treblereel.gwt.three4g.helpers.GridHelper;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.lights.HemisphereLight;
import org.treblereel.gwt.three4g.materials.LineBasicMaterial;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.materials.PointsMaterial;
import org.treblereel.gwt.three4g.materials.parameters.LineBasicMaterialParameters;
import org.treblereel.gwt.three4g.materials.parameters.MeshStandardMaterialParameters;
import org.treblereel.gwt.three4g.materials.parameters.PointsMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.LineSegments;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.objects.Points;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * A periodic box of lit spheres with a cloud of points, drawn with three.js r187 through the
 * three4g bindings: geometry, materials, lights, helpers, a buffer geometry built from Java arrays,
 * the renderer's animation loop, and the OrbitControls addon: drag to turn the box, scroll to zoom.
 */
public final class SpheresDemo {

  private SpheresDemo() {}

  public static void main(String[] args) {
    HTMLElement status = (HTMLElement) DomGlobal.document.getElementById("status");
    ThreeResources.whenReady(
        ThreeResources.DEFAULT_BASE_URL,
        List.of(OrbitControls.MODULE),
        () -> {
          start();
          status.textContent = "three.js " + revision() + " ready";
          status.setAttribute("data-state", "ready");
        },
        message -> {
          status.textContent = message;
          status.setAttribute("data-state", "error");
        });
  }

  private static void start() {
    HTMLElement host = (HTMLElement) DomGlobal.document.getElementById("view");
    double width = Math.max(1, host.clientWidth);
    double height = Math.max(1, host.clientHeight);

    Scene scene = new Scene();
    scene.background = new Color(0x101820);
    PerspectiveCamera camera = new PerspectiveCamera(45, (float) (width / height), 0.1f, 100);
    camera.position.set(2.7f, 2.0f, 3.15f);
    camera.lookAt(0, 0, 0);

    scene.add(new HemisphereLight(0xd7eaff, 0x182533, 1.45f));
    DirectionalLight key = new DirectionalLight(0xffffff, 2.2f);
    key.position.set(2.4f, 3.2f, 4.0f);
    scene.add(key);

    LineBasicMaterialParameters edges = new LineBasicMaterialParameters();
    edges.color = new Color(0x9fb3c8);
    scene.add(
        new LineSegments(
            new EdgesGeometry(new BoxGeometry(2, 2, 2)), new LineBasicMaterial(edges)));
    GridHelper grid = new GridHelper(2, 10, 0x314155, 0x213140);
    // The grid's outer lines are coplanar with the box's bottom edges; drop it a hair to stop
    // them z-fighting as the camera auto-rotates.
    grid.position.y = -1.01f;
    scene.add(grid);

    MeshStandardMaterialParameters sphere = new MeshStandardMaterialParameters();
    sphere.color = new Color(0x2da6d7);
    sphere.roughness = 0.56f;
    sphere.metalness = 0.08f;
    MeshStandardMaterial sphereMaterial = new MeshStandardMaterial(sphere);
    SphereGeometry ball = new SphereGeometry(0.12f, 24, 16);
    int side = 4;
    for (int i = 0; i < side; i++) {
      for (int j = 0; j < side; j++) {
        for (int k = 0; k < side; k++) {
          Mesh mesh = new Mesh(ball, sphereMaterial);
          mesh.position.set(cell(i, side), cell(j, side), cell(k, side));
          scene.add(mesh);
        }
      }
    }

    int count = 400;
    float[] positions = new float[count * 3];
    for (int i = 0; i < positions.length; i++) {
      positions[i] = (float) (Math.random() * 2 - 1);
    }
    BufferGeometry<?> cloud = new BufferGeometry<>();
    cloud.setAttribute("position", new Float32BufferAttribute(positions, 3));
    PointsMaterialParameters point = new PointsMaterialParameters();
    point.color = new Color(0xeeae3f);
    point.size = 0.03;
    scene.add(new Points(cloud, new PointsMaterial(point)));

    WebGLRenderer renderer = new WebGLRenderer();
    renderer.setPixelRatio(DomGlobal.window.devicePixelRatio);
    renderer.setSize(width, height);
    host.appendChild(renderer.domElement);

    OrbitControls controls = new OrbitControls(camera, renderer.domElement);
    controls.enableDamping = true;
    controls.autoRotate = true;
    controls.autoRotateSpeed = 1.0;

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

  private static float cell(int index, int side) {
    return (float) ((index + 0.5) / side * 2 - 1);
  }

  private static String revision() {
    return String.valueOf(
        jsinterop.base.Js.asPropertyMap(jsinterop.base.Js.global().get("THREE")).get("REVISION"));
  }
}
