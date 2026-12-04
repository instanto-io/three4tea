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
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * The Instanto, Sarto and Verrai marks as textured three.js planes. This exercises texture loading,
 * transparent materials, plane geometry and the renderer loop through three4tea.
 */
public final class LogosDemo {

  private static final String BASE_URL = "../webjars/three/0.187.0/";
  private static final String[] MARKS = {"instanto", "sarto", "verrai"};

  private LogosDemo() {}

  public static void main(String[] args) {
    HTMLElement status = (HTMLElement) DomGlobal.document.getElementById("status");
    ThreeResources.whenReady(
        BASE_URL,
        List.of(OrbitControls.MODULE),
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
    camera.position.set(0.0f, 0.25f, 6.6f);
    camera.lookAt(0, 0, 0);

    WebGLRenderer renderer = new WebGLRenderer();
    renderer.setPixelRatio(DomGlobal.window.devicePixelRatio);
    renderer.setSize(width, height);
    host.appendChild(renderer.domElement);

    Group carousel = new Group();
    scene.add(carousel);

    TextureLoader loader = new TextureLoader();
    Group[] cards = new Group[MARKS.length];
    for (int i = 0; i < MARKS.length; i++) {
      Group card = new Group();
      card.position.x = (i - 1) * 2.45f;

      MeshBasicMaterialParameters backing = new MeshBasicMaterialParameters();
      backing.color = new Color(0x101c27);
      backing.transparent = true;
      backing.opacity = 0.94f;
      Mesh back = new Mesh(new PlaneGeometry(2.02f, 2.02f), new MeshBasicMaterial(backing));
      back.position.z = -0.02f;
      card.add(back);

      LineBasicMaterialParameters border = new LineBasicMaterialParameters();
      border.color = new Color(0x2a4052);
      LineSegments outline =
          new LineSegments(
              new EdgesGeometry(new PlaneGeometry(2.02f, 2.02f)), new LineBasicMaterial(border));
      outline.position.z = -0.01f;
      card.add(outline);

      Texture texture = loader.load("assets/" + MARKS[i] + "-mark.png");
      texture.colorSpace = "srgb";
      MeshBasicMaterialParameters logo = new MeshBasicMaterialParameters();
      logo.map = texture;
      logo.transparent = true;
      MeshBasicMaterial logoMaterial = new MeshBasicMaterial(logo);
      logoMaterial.depthWrite = false;
      logoMaterial.alphaTest = 0.01f;
      Mesh mark = new Mesh(new PlaneGeometry(1.6f, 1.6f), logoMaterial);
      mark.position.z = 0.02f;
      card.add(mark);

      carousel.add(card);
      cards[i] = card;
    }

    OrbitControls controls = new OrbitControls(camera, renderer.domElement);
    controls.enableDamping = true;
    controls.enablePan = false;
    controls.minDistance = 4.2;
    controls.maxDistance = 9.0;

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
          double aspect = w / h;
          float scale = (float) Math.min(1.0, aspect / 1.45);
          carousel.scale.set(scale, scale, scale);

          double now = DomGlobal.performance.now() / 1000.0;
          for (int i = 0; i < cards.length; i++) {
            cards[i].rotation.y = (float) (Math.sin(now * 0.45 + i * 1.35) * 0.12);
            cards[i].position.y = (float) (Math.sin(now * 0.70 + i * 1.15) * 0.06);
          }
          controls.update();
          renderer.render(scene, camera);
        });

    status.textContent = "three.js " + revision() + " · three4tea logos";
    status.setAttribute("data-state", "ready");
  }

  private static String revision() {
    return String.valueOf(Js.asPropertyMap(Js.global().get("THREE")).get("REVISION"));
  }
}
