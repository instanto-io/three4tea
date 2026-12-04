/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.renderers;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.materials.DataArrayTexture;

/** A WebGL render target backed by an array texture. */
@JsType(isNative = true, namespace = "THREE")
public class WebGLArrayRenderTarget extends WebGLRenderTarget {

  public boolean isWebGLArrayRenderTarget;

  public DataArrayTexture texture;

  @JsConstructor
  public WebGLArrayRenderTarget() {}

  @JsConstructor
  public WebGLArrayRenderTarget(int width, int height, int depth) {}
}
