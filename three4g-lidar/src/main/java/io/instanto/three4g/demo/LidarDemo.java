/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import elemental2.dom.BaseRenderingContext2D;
import elemental2.dom.CanvasRenderingContext2D;
import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLCanvasElement;
import java.util.List;
import jsinterop.base.Js;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.geometries.PlaneGeometry;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.lights.HemisphereLight;
import org.treblereel.gwt.three4g.loaders.PCDLoader;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.materials.PointsMaterial;
import org.treblereel.gwt.three4g.materials.parameters.PointsMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.scenes.Scene;
import org.treblereel.gwt.three4g.textures.CanvasTexture;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * A 1 km point cloud over Waterloo and the Thames, sampled at 2 m from the Environment Agency
 * National LIDAR Programme 2020. The points are height-shaded neutral grey with round sprites.
 */
public final class LidarDemo {

  private static final String CLOUD = "models/waterloo-points-grey-2m.pcd";

  private LidarDemo() {}

  public static void main(String[] args) {
    DemoPage.open(
        DemoPage.THREE_FROM_SUBFOLDER,
        List.of(OrbitControls.MODULE, PCDLoader.MODULE),
        LidarDemo::build);
  }

  private static void build(DemoPage page) {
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

    loadPoints(page, scene);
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
    page.loading("Loading " + CLOUD + "…");
    new PCDLoader()
        .loadAsync(CLOUD)
        .then(
            points -> {
              PointsMaterialParameters settings = new PointsMaterialParameters();
              settings.size = 3.0;
              settings.sizeAttenuation = false;
              settings.color = new Color(0xffffff);
              settings.vertexColors = true;
              settings.map = roundSprite();
              settings.alphaTest = 0.5;
              points.material = new PointsMaterial(settings);
              scene.add(points);
              page.ready("EA LiDAR 2020 · Waterloo · 2 m point cloud");
              return null;
            },
            failure -> {
              page.failed("Could not load " + CLOUD + ": " + failure);
              return null;
            });
  }

  /** A white disc on a transparent square, so each point draws as a round dot. */
  private static Texture roundSprite() {
    HTMLCanvasElement canvas = (HTMLCanvasElement) DomGlobal.document.createElement("canvas");
    canvas.width = 32;
    canvas.height = 32;
    CanvasRenderingContext2D context = Js.uncheckedCast(canvas.getContext("2d"));
    context.beginPath();
    context.arc(16.0, 16.0, 14.0, 0.0, Math.PI * 2.0);
    context.fillStyle = BaseRenderingContext2D.FillStyleUnionType.of("#ffffff");
    context.fill();
    return new CanvasTexture(canvas);
  }
}
