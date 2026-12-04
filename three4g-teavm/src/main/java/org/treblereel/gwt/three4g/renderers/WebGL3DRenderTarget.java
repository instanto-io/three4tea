/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.renderers;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.textures.Data3DTexture;

/** A WebGL render target backed by a 3D texture. */
@JsType(isNative = true, namespace = "THREE")
public class WebGL3DRenderTarget extends WebGLRenderTarget {

  public boolean isWebGL3DRenderTarget;

  public Data3DTexture texture;

  @JsConstructor
  public WebGL3DRenderTarget() {}

  @JsConstructor
  public WebGL3DRenderTarget(int width, int height, int depth) {}
}
