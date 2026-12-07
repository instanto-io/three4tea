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
import org.treblereel.gwt.three4g.animation.AnimationMixer;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.geometries.PlaneGeometry;
import org.treblereel.gwt.three4g.helpers.GridHelper;
import org.treblereel.gwt.three4g.lights.DirectionalLight;
import org.treblereel.gwt.three4g.lights.HemisphereLight;
import org.treblereel.gwt.three4g.loaders.GLTFLoader;
import org.treblereel.gwt.three4g.materials.MeshStandardMaterial;
import org.treblereel.gwt.three4g.materials.parameters.MeshStandardMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.objects.Mesh;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * Loads the generated GLB fixture through {@link GLTFLoader} and plays its rotation clip. This is
 * the reference page for Unity-exported assets; see {@code UNITY.md}.
 */
public final class GltfDemo {

  private static final String BASE_URL = "../webjars/three/0.187.0/";

  private GltfDemo() {}

  public static void main(String[] args) {
    HTMLElement status = (HTMLElement) DomGlobal.document.getElementById("status");
    ThreeResources.whenReady(
        BASE_URL,
        List.of(OrbitControls.MODULE, GLTFLoader.MODULE),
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
    camera.position.set(5.0f, 3.4f, 6.2f);
    camera.lookAt(0.4f, 0.1f, 0.0f);

    WebGLRenderer renderer = new WebGLRenderer();
    renderer.setPixelRatio(DomGlobal.window.devicePixelRatio);
    renderer.setSize(width, height);
    host.appendChild(renderer.domElement);

    scene.add(new HemisphereLight(0xd7eaff, 0x182533, 1.2f));

    DirectionalLight key = new DirectionalLight(0xffffff, 2.2f);
    key.position.set(3.0f, 5.0f, 4.0f);
    scene.add(key);

    DirectionalLight rim = new DirectionalLight(0x4a8ee4, 1.4f);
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

    OrbitControls controls = new OrbitControls(camera, renderer.domElement);
    controls.enableDamping = true;
    controls.enablePan = false;
    controls.minDistance = 3.0;
    controls.maxDistance = 10.0;
    controls.target.set(0.3f, 0.2f, 0.0f);

    double[] lastFrame = {DomGlobal.performance.now()};
    AnimationMixer[] mixer = new AnimationMixer[1];

    GLTFLoader loader = new GLTFLoader();
    loader
        .loadAsync("models/cube.glb")
        .then(
            gltf -> {
              scene.add(gltf.scene);
              if (gltf.animations != null && gltf.animations.length > 0) {
                mixer[0] = new AnimationMixer(gltf.scene);
                mixer[0].clipAction(gltf.animations[0]).play();
              }
              String generator =
                  gltf.asset != null && gltf.asset.generator != null
                      ? gltf.asset.generator
                      : "unknown generator";
              int clips = gltf.animations == null ? 0 : gltf.animations.length;
              status.textContent =
                  generator
                      + " · "
                      + clips
                      + (clips == 1 ? " clip" : " clips")
                      + " · three.js "
                      + revision();
              status.setAttribute("data-state", "ready");
              return null;
            },
            failure -> {
              status.textContent = "Could not load models/cube.glb: " + failure;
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
          double now = DomGlobal.performance.now();
          double delta = (now - lastFrame[0]) / 1000.0;
          lastFrame[0] = now;
          if (mixer[0] != null) {
            mixer[0].update(delta);
          }
          controls.update();
          renderer.render(scene, camera);
        });
  }

  private static String revision() {
    return String.valueOf(Js.asPropertyMap(Js.global().get("THREE")).get("REVISION"));
  }
}
