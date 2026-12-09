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
import org.treblereel.gwt.three4g.geometries.EdgesGeometry;
import org.treblereel.gwt.three4g.geometries.PlaneGeometry;
import org.treblereel.gwt.three4g.loaders.TextureLoader;
import org.treblereel.gwt.three4g.materials.LineBasicMaterial;
import org.treblereel.gwt.three4g.materials.MeshBasicMaterial;
import org.treblereel.gwt.three4g.materials.parameters.LineBasicMaterialParameters;
import org.treblereel.gwt.three4g.materials.parameters.MeshBasicMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.Group;
import org.treblereel.gwt.three4g.objects.LineSegments;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.scenes.Scene;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * The marks as textured three.js planes. This exercises texture loading, transparent materials,
 * plane geometry and the renderer loop through three4tea.
 */
public final class LogosDemo {

  private static final String[] MARKS = {"mark-1", "mark-2", "mark-3"};
  private static final double CARD_SIZE = 2.02;
  private static final double CARD_SPACING = 2.45;

  private LogosDemo() {}

  public static void main(String[] args) {
    DemoPage.open(DemoPage.THREE_FROM_SUBFOLDER, List.of(OrbitControls.MODULE), LogosDemo::build);
  }

  private static void build(DemoPage page) {
    Scene scene = new Scene();
    scene.background = new Color(0x0b1118);
    PerspectiveCamera camera = page.camera(42, 0.1, 100);
    camera.position.set(0.0, 0.25, 6.6);
    camera.lookAt(0, 0, 0);

    Group carousel = new Group();
    scene.add(carousel);
    Group[] cards = new Group[MARKS.length];
    int[] loaded = {0};
    TextureLoader loader = new TextureLoader();
    for (int i = 0; i < MARKS.length; i++) {
      String file = "assets/" + MARKS[i] + ".png";
      Texture texture =
          loader.load(
              file,
              done -> {
                loaded[0]++;
                if (loaded[0] == MARKS.length) {
                  page.ready("three4tea logos");
                }
              },
              null,
              error -> page.failed("Could not load " + file));
      texture.colorSpace = THREE.SRGBColorSpace;
      cards[i] = card(texture);
      cards[i].position.x = (i - 1) * CARD_SPACING;
      carousel.add(cards[i]);
    }

    OrbitControls controls = new OrbitControls(camera, page.renderer().domElement);
    controls.enableDamping = true;
    controls.enablePan = false;
    controls.minDistance = 4.2;
    controls.maxDistance = 9.0;

    page.loading("Loading marks…");
    page.animate(
        scene,
        camera,
        (seconds, delta) -> {
          double scale = Math.min(1.0, page.aspect() / 1.45);
          carousel.scale.set(scale, scale, scale);
          for (int i = 0; i < cards.length; i++) {
            cards[i].rotation.y = Math.sin(seconds * 0.45 + i * 1.35) * 0.12;
            cards[i].position.y = Math.sin(seconds * 0.70 + i * 1.15) * 0.06;
          }
          controls.update();
        });
  }

  /** A dark card with a thin border and the mark on top. */
  private static Group card(Texture texture) {
    Group card = new Group();

    MeshBasicMaterialParameters backing = new MeshBasicMaterialParameters();
    backing.color = new Color(0x101c27);
    backing.transparent = true;
    backing.opacity = 0.94;
    Mesh back = new Mesh(new PlaneGeometry(CARD_SIZE, CARD_SIZE), new MeshBasicMaterial(backing));
    back.position.z = -0.02;
    card.add(back);

    LineBasicMaterialParameters border = new LineBasicMaterialParameters();
    border.color = new Color(0x2a4052);
    LineSegments outline =
        new LineSegments(
            new EdgesGeometry(new PlaneGeometry(CARD_SIZE, CARD_SIZE)),
            new LineBasicMaterial(border));
    outline.position.z = -0.01;
    card.add(outline);

    MeshBasicMaterialParameters logo = new MeshBasicMaterialParameters();
    logo.map = texture;
    logo.transparent = true;
    MeshBasicMaterial logoMaterial = new MeshBasicMaterial(logo);
    logoMaterial.depthWrite = false;
    logoMaterial.alphaTest = 0.01;
    Mesh mark = new Mesh(new PlaneGeometry(1.6, 1.6), logoMaterial);
    mark.position.z = 0.02;
    card.add(mark);
    return card;
  }
}
