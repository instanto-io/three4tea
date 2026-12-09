/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import java.util.List;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.extras.core.Shape;
import org.treblereel.gwt.three4g.extras.core.ShapePath;
import org.treblereel.gwt.three4g.geometries.BoxGeometry;
import org.treblereel.gwt.three4g.geometries.CylinderGeometry;
import org.treblereel.gwt.three4g.geometries.ExtrudeGeometry;
import org.treblereel.gwt.three4g.geometries.parameters.ExtrudeGeometryParameters;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.loaders.SVGLoader;
import org.treblereel.gwt.three4g.loaders.SVGResult;
import org.treblereel.gwt.three4g.materials.Material;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.objects.Group;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * The marks rebuilt as extruded 3D objects. The first mark is an isometric drawing of two boxes, so
 * it is rebuilt from rectangular prisms with flat top and bottom faces. The other two SVGs are
 * parsed with the three.js SVGLoader addon and extruded path by path.
 */
public final class Logos3dDemo {

  private static final int MARK_COUNT = 3;
  private static final String[] FILES = {"mark-2", "mark-3"};
  private static final double SPACING = 3.05;

  /** Colours for each SVG's paths, in path order, so the faces keep the 2D marks' accents. */
  private static final int[][] PALETTES = {
    {0x3574c4, 0x5ea3f5, 0x3574c4, 0x3574c4, 0x4a90e2, 0x4a90e2, 0x58ccb4, 0x7ae8c8, 0x58ccb4},
    {0x4a8ee4, 0x6cb4fb, 0x3572c6, 0xd6bc45, 0xf5e47e}
  };

  private static final double MARK_ROUGHNESS = 0.34;
  private static final double MARK_METALNESS = 0.22;

  private Logos3dDemo() {}

  public static void main(String[] args) {
    DemoPage.open(
        DemoPage.THREE_FROM_SUBFOLDER,
        List.of(OrbitControls.MODULE, SVGLoader.MODULE),
        Logos3dDemo::build);
  }

  private static void build(DemoPage page) {
    Scene scene = Studio.scene(18, 9, -1.30);
    PerspectiveCamera camera = page.camera(42, 0.1, 100);
    camera.position.set(0.0, 1.5, 7.8);
    camera.lookAt(0.0, 0.05, 0.0);
    DirectionalLight[] lights = Studio.light(scene, 2.3, 1.3);
    lights[0].position.set(3.0, 5.0, 5.0);
    lights[1].position.set(-4.0, 2.0, -4.0);

    Group stage = new Group();
    scene.add(stage);
    Group[] spinners = new Group[MARK_COUNT];
    for (int i = 0; i < MARK_COUNT; i++) {
      spinners[i] = plinth(stage, i);
    }
    loadMarks(page, spinners);

    OrbitControls controls = Studio.controls(camera, page, 4.5, 11.0);
    controls.target.set(0.0, 0.05, 0.0);

    page.animate(
        scene,
        camera,
        (seconds, delta) -> {
          double scale = Math.min(1.0, page.aspect() / 1.4);
          stage.scale.set(scale, scale, scale);
          for (int i = 0; i < spinners.length; i++) {
            spinners[i].rotation.y = Math.sin(seconds * 0.45 + i * 1.2) * 0.18;
            spinners[i].position.y = Math.sin(seconds * 0.65 + i * 1.1) * 0.045;
          }
          controls.update();
        });
  }

  /** Adds a plinth in slot {@code index} and returns the group that holds and sways its mark. */
  private static Group plinth(Group stage, int index) {
    Group card = new Group();
    card.position.x = (index - 1) * SPACING;
    stage.add(card);
    Mesh pedestal =
        new Mesh(
            new CylinderGeometry(1.22, 1.34, 0.14, 64), DemoPage.standard(0x132431, 0.72, 0.12));
    pedestal.position.y = -1.19;
    card.add(pedestal);
    Group spinner = new Group();
    card.add(spinner);
    return spinner;
  }

  /** Builds the box mark at once and loads the two SVG marks, marking the page ready at the end. */
  private static void loadMarks(DemoPage page, Group[] spinners) {
    int[] done = {0};
    Runnable finished =
        () -> {
          done[0]++;
          if (done[0] == MARK_COUNT) {
            page.ready("3D marks");
          }
        };
    page.loading("Loading marks…");
    addBoxMark(spinners[0]);
    finished.run();
    for (int i = 0; i < FILES.length; i++) {
      int index = i;
      String file = "assets/" + FILES[index] + ".svg";
      new SVGLoader()
          .load(
              file,
              result -> {
                if (result == null || result.paths == null) {
                  page.failed(file + " has no paths");
                  return;
                }
                addMark(result, spinners[index + 1], PALETTES[index]);
                finished.run();
              },
              null,
              error -> page.failed("Could not load " + file));
    }
  }

  /**
   * Rebuilds the isometric mark as two rectangular prisms. Extruding its projected SVG facets would
   * give rhombic prisms with diamond-shaped tops and bottoms; boxes keep the flat rectangular faces
   * the drawing represents.
   */
  private static void addBoxMark(Group spinner) {
    Group mark = new Group();
    mark.rotation.y = Math.PI / 4.0;
    mark.position.y = -0.14;
    spinner.add(mark);

    // Proportions of the isometric drawing, in drawing units.
    double unit = 0.05;
    double side = 15.0 * unit;
    double dotHeight = 8.0 * unit;
    double stemHeight = 24.0 * unit;
    double gap = 6.0 * unit;
    double bottom = -(dotHeight + gap + stemHeight) / 2.0;

    // Box faces in three.js order: +x, -x, +y, -y, +z, -z.
    Mesh dot =
        new Mesh(
            new BoxGeometry(side, dotHeight, side),
            faces(0xc9ad3c, 0xc9ad3c, 0xf5e47e, 0xc9ad3c, 0xf5e47e, 0xd6bc45));
    dot.position.y = bottom + stemHeight + gap + dotHeight / 2.0;
    mark.add(dot);

    Mesh stem =
        new Mesh(
            new BoxGeometry(side, stemHeight, side),
            faces(0x5ea3f5, 0x3574c4, 0x58ccb4, 0x3574c4, 0xf5e47e, 0xd6bc45));
    stem.position.y = bottom + stemHeight / 2.0;
    mark.add(stem);
  }

  private static Material[] faces(int... colours) {
    Material[] materials = new Material[colours.length];
    for (int i = 0; i < colours.length; i++) {
      materials[i] = markMaterial(colours[i]);
    }
    return materials;
  }

  private static MeshStandardMaterial markMaterial(int colour) {
    return DemoPage.standard(colour, MARK_ROUGHNESS, MARK_METALNESS);
  }

  /** Extrudes every path of an SVG, one colour per path, stacking the paths slightly in depth. */
  private static void addMark(SVGResult result, Group spinner, int[] palette) {
    Group mark = new Group();
    double scale = 0.035;
    // SVG's y axis points down; flip it, and centre the 64-unit drawing.
    mark.scale.set(scale, -scale, scale);
    mark.position.set(-32.0 * scale, 32.0 * scale, 0.0);
    spinner.add(mark);

    ExtrudeGeometryParameters extrusion = new ExtrudeGeometryParameters();
    extrusion.depth = 7.5;
    extrusion.steps = 1;
    extrusion.bevelEnabled = true;
    extrusion.bevelThickness = 0.55;
    extrusion.bevelSize = 0.55;
    extrusion.bevelSegments = 2;
    extrusion.curveSegments = 10;

    for (int p = 0; p < result.paths.length; p++) {
      ShapePath path = result.paths[p];
      Shape[] shapes = path.toShapes(false, false);
      if (shapes == null) {
        continue;
      }
      MeshStandardMaterial material = markMaterial(palette[p % palette.length]);
      for (Shape shape : shapes) {
        Mesh piece = new Mesh(new ExtrudeGeometry(shape, extrusion), material);
        piece.position.z = p * 0.12;
        mark.add(piece);
      }
    }
  }
}
