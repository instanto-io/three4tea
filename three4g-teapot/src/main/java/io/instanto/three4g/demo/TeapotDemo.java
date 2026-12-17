/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import java.util.List;
import org.treblereel.gwt.three4g.THREE;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.geometries.CylinderGeometry;
import org.treblereel.gwt.three4g.geometries.TeapotGeometry;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * The Utah teapot as the classic three.js addon geometry: a lit standard-material mesh on a small
 * pedestal, slowly turning under OrbitControls.
 */
public final class TeapotDemo {

  private TeapotDemo() {}

  public static void main(String[] args) {
    DemoPage.open(
        DemoPage.THREE_FROM_SUBFOLDER,
        List.of(OrbitControls.MODULE, TeapotGeometry.MODULE),
        TeapotDemo::build);
  }

  private static void build(DemoPage page) {
    Scene scene = Studio.scene(14, 7, -1.02);
    PerspectiveCamera camera = page.camera(42, 0.1, 100);
    camera.position.set(3.0, 1.6, 4.6);
    camera.lookAt(0.0, -0.05, 0.0);
    Studio.light(scene, 2.3, 1.5);

    Mesh pedestal =
        new Mesh(
            new CylinderGeometry(1.15, 1.28, 0.14, 64), DemoPage.standard(0x132431, 0.72, 0.12));
    pedestal.position.y = -0.95;
    scene.add(pedestal);

    MeshStandardMaterial teapotMaterial = DemoPage.standard(0x58ccb4, 0.28, 0.18);
    // The lid gap and the inside of the spout are visible from some angles.
    teapotMaterial.side = THREE.DoubleSide;
    Mesh teapot =
        new Mesh(new TeapotGeometry(0.72, 14, true, true, true, true, true), teapotMaterial);
    teapot.position.y = -0.15;
    scene.add(teapot);

    OrbitControls controls = Studio.controls(camera, page, 3.0, 9.0);
    controls.target.set(0.0, -0.05, 0.0);

    page.animate(
        scene,
        camera,
        (seconds, delta) -> {
          teapot.rotation.y = seconds * 0.35;
          controls.update();
        });
    page.ready("Utah teapot");
  }
}
