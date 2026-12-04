/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.renderers;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.textures.Data3DTexture;

/** A render target backed by a 3D texture. */
@JsType(isNative = true, namespace = "THREE")
public class RenderTarget3D extends RenderTarget {

  /** The texture that holds the rendered pixels. */
  public Data3DTexture texture;

  @JsConstructor
  public RenderTarget3D() {}

  @JsConstructor
  public RenderTarget3D(int width, int height, int depth) {}
}
