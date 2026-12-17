/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import java.util.List;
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
import org.treblereel.gwt.three4g.materials.parameters.PointsMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.LineSegments;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.objects.Points;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * A box of lit spheres with a cloud of points, drawn with three.js through the three4g bindings. It
 * uses geometry, materials, lights, helpers, a buffer geometry built from a Java array, the
 * renderer's animation loop and the OrbitControls addon: drag to turn the box, scroll to zoom.
 */
public final class SpheresDemo {

  private static final int SPHERES_PER_SIDE = 4;
  private static final int CLOUD_POINTS = 400;

  private SpheresDemo() {}

  public static void main(String[] args) {
    DemoPage.open(DemoPage.THREE_FROM_ROOT, List.of(OrbitControls.MODULE), SpheresDemo::build);
  }

  private static void build(DemoPage page) {
    Scene scene = new Scene();
    scene.background = new Color(0x101820);
    PerspectiveCamera camera = page.camera(45, 0.1, 100);
    camera.position.set(2.7, 2.0, 3.15);
    camera.lookAt(0, 0, 0);

    scene.add(new HemisphereLight(0xd7eaff, 0x182533, 1.45));
    DirectionalLight key = new DirectionalLight(0xffffff, 2.2);
    key.position.set(2.4, 3.2, 4.0);
    scene.add(key);

    LineBasicMaterialParameters edges = new LineBasicMaterialParameters();
    edges.color = new Color(0x9fb3c8);
    scene.add(
        new LineSegments(
            new EdgesGeometry(new BoxGeometry(2, 2, 2)), new LineBasicMaterial(edges)));
    GridHelper grid = new GridHelper(2, 10, 0x314155, 0x213140);
    // The grid's outer lines are coplanar with the box's bottom edges; drop it a hair to stop
    // them z-fighting as the camera auto-rotates.
    grid.position.y = -1.01;
    scene.add(grid);

    addSpheres(scene);
    scene.add(pointCloud());

    OrbitControls controls = new OrbitControls(camera, page.renderer().domElement);
    controls.enableDamping = true;
    controls.autoRotate = true;
    controls.autoRotateSpeed = 1.0;

    page.animate(scene, camera, (seconds, delta) -> controls.update());
    page.ready("spheres");
  }

  private static void addSpheres(Scene scene) {
    MeshStandardMaterial material = DemoPage.standard(0x2da6d7, 0.56, 0.08);
    SphereGeometry ball = new SphereGeometry(0.12, 24, 16);
    for (int i = 0; i < SPHERES_PER_SIDE; i++) {
      for (int j = 0; j < SPHERES_PER_SIDE; j++) {
        for (int k = 0; k < SPHERES_PER_SIDE; k++) {
          Mesh mesh = new Mesh(ball, material);
          mesh.position.set(cell(i), cell(j), cell(k));
          scene.add(mesh);
        }
      }
    }
  }

  private static Points pointCloud() {
    float[] positions = new float[CLOUD_POINTS * 3];
    for (int i = 0; i < positions.length; i++) {
      positions[i] = (float) (Math.random() * 2 - 1);
    }
    BufferGeometry<?> cloud = new BufferGeometry<>();
    cloud.setAttribute("position", new Float32BufferAttribute(positions, 3));
    PointsMaterialParameters point = new PointsMaterialParameters();
    point.color = new Color(0xeeae3f);
    point.size = 0.03;
    return new Points(cloud, new PointsMaterial(point));
  }

  /** Places cell {@code index} of a row of {@link #SPHERES_PER_SIDE} inside the box -1 to 1. */
  private static double cell(int index) {
    return (index + 0.5) / SPHERES_PER_SIDE * 2 - 1;
  }
}
