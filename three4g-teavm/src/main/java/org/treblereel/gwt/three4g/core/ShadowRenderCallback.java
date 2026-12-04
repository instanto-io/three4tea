/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import jsinterop.annotations.JsFunction;
import org.treblereel.gwt.three4g.cameras.Camera;
import org.treblereel.gwt.three4g.materials.Material;
import org.treblereel.gwt.three4g.objects.Group;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;

/** The callback three.js invokes around shadow rendering for an object. */
@JsFunction
@FunctionalInterface
public interface ShadowRenderCallback {
  void onEvent(
      WebGLRenderer renderer,
      Object3D object,
      Camera camera,
      Camera shadowCamera,
      AbstractGeometry geometry,
      Material depthMaterial,
      Group group);
}
