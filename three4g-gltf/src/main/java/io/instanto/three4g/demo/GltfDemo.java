/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.demo;

import java.util.List;
import org.treblereel.gwt.three4g.animation.AnimationMixer;
import org.treblereel.gwt.three4g.cameras.PerspectiveCamera;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.loaders.GLTF;
import org.treblereel.gwt.three4g.loaders.GLTFLoader;
import org.treblereel.gwt.three4g.scenes.Scene;

/**
 * Loads the generated GLB fixture through {@link GLTFLoader} and plays its rotation clip. This is
 * the reference page for Unity-exported assets; see {@code UNITY.md}.
 */
public final class GltfDemo {

  private static final String MODEL = "models/cube.glb";

  private GltfDemo() {}

  public static void main(String[] args) {
    DemoPage.open(
        DemoPage.THREE_FROM_SUBFOLDER,
        List.of(OrbitControls.MODULE, GLTFLoader.MODULE),
        GltfDemo::build);
  }

  private static void build(DemoPage page) {
    Scene scene = Studio.scene(14, 7, -1.02);
    PerspectiveCamera camera = page.camera(42, 0.1, 100);
    camera.position.set(5.0, 3.4, 6.2);
    camera.lookAt(0.4, 0.1, 0.0);
    Studio.light(scene, 2.2, 1.4);
    OrbitControls controls = Studio.controls(camera, page, 3.0, 10.0);
    controls.target.set(0.3, 0.2, 0.0);

    AnimationMixer[] mixer = new AnimationMixer[1];
    page.loading("Loading " + MODEL + "…");
    new GLTFLoader()
        .loadAsync(MODEL)
        .then(
            gltf -> {
              scene.add(gltf.scene);
              if (gltf.animations != null && gltf.animations.length > 0) {
                mixer[0] = new AnimationMixer(gltf.scene);
                mixer[0].clipAction(gltf.animations[0]).play();
              }
              page.ready(describe(gltf));
              return null;
            },
            failure -> {
              page.failed("Could not load " + MODEL + ": " + failure);
              return null;
            });

    page.animate(
        scene,
        camera,
        (seconds, delta) -> {
          if (mixer[0] != null) {
            mixer[0].update(delta);
          }
          controls.update();
        });
  }

  /** Describes the loaded asset as "generator · n clips". */
  private static String describe(GLTF gltf) {
    String generator =
        gltf.asset != null && gltf.asset.generator != null
            ? gltf.asset.generator
            : "unknown generator";
    int clips = gltf.animations == null ? 0 : gltf.animations.length;
    return generator + " · " + clips + (clips == 1 ? " clip" : " clips");
  }
}
