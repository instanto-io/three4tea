/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.geometries.PlaneGeometry;
import org.treblereel.gwt.three4g.helpers.GridHelper;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.lights.HemisphereLight;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * The dark studio several demos stand their objects in: a floor with a grid, a soft sky light, a
 * white key light and a blue rim light, and orbit controls that keep the object in view.
 */
public final class Studio {

  private static final int BACKGROUND = 0x0b1118;
  private static final int FLOOR = 0x0d1820;
  private static final int GRID_CENTRE = 0x24465e;
  private static final int GRID_LINES = 0x172a36;

  private Studio() {}

  /**
   * Returns a scene with the studio floor and grid.
   *
   * @param floorSize the floor's width and depth
   * @param gridSize the grid's width and depth, with two cells per unit
   * @param floorHeight where the floor is; the grid sits just above it
   * @return the scene
   */
  public static Scene scene(double floorSize, int gridSize, double floorHeight) {
    Scene scene = new Scene();
    scene.background = new Color(BACKGROUND);
    Mesh floor =
        new Mesh(new PlaneGeometry(floorSize, floorSize), DemoPage.standard(FLOOR, 0.95, 0.0));
    floor.rotation.x = -Math.PI / 2.0;
    floor.position.y = floorHeight;
    scene.add(floor);
    GridHelper grid = new GridHelper(gridSize, gridSize * 2, GRID_CENTRE, GRID_LINES);
    // Just above the floor, so the two do not flicker where they meet.
    grid.position.y = floorHeight + 0.01;
    scene.add(grid);
    return scene;
  }

  /**
   * Adds the sky, key and rim lights.
   *
   * @param scene the scene to light
   * @param key the key light's intensity
   * @param rim the rim light's intensity
   * @return the key and rim lights, to move if the object needs it
   */
  public static DirectionalLight[] light(Scene scene, double key, double rim) {
    scene.add(new HemisphereLight(0xd7eaff, 0x182533, 1.2));
    DirectionalLight keyLight = new DirectionalLight(0xffffff, key);
    keyLight.position.set(3.0, 5.0, 4.0);
    scene.add(keyLight);
    DirectionalLight rimLight = new DirectionalLight(0x4a8ee4, rim);
    rimLight.position.set(-4.0, 2.0, -3.0);
    scene.add(rimLight);
    return new DirectionalLight[] {keyLight, rimLight};
  }

  /**
   * Returns orbit controls that turn and zoom, but do not pan, between two distances.
   *
   * @param camera the camera to move
   * @param page the page whose canvas receives the input
   * @param nearest how close the camera may come
   * @param farthest how far the camera may go
   * @return the controls
   */
  public static OrbitControls controls(
      PerspectiveCamera camera, DemoPage page, double nearest, double farthest) {
    OrbitControls controls = new OrbitControls(camera, page.renderer().domElement);
    controls.enableDamping = true;
    controls.enablePan = false;
    controls.minDistance = nearest;
    controls.maxDistance = farthest;
    return controls;
  }
}
