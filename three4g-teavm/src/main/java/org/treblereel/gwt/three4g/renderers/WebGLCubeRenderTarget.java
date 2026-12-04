/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.renderers;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.renderers.parameters.WebGLRenderTargetParameters;
import org.treblereel.gwt.three4g.textures.CubeTexture;
import org.treblereel.gwt.three4g.textures.Texture;

/** A cube render target, used for environment maps and reflection probes. */
@JsType(isNative = true, namespace = "THREE")
public class WebGLCubeRenderTarget extends WebGLRenderTarget {

  /** Used to check whether this is a cube render target. */
  public boolean isWebGLCubeRenderTarget;

  /** The cube texture that holds the rendered pixels. */
  public CubeTexture texture;

  @JsConstructor
  public WebGLCubeRenderTarget(int size) {}

  @JsConstructor
  public WebGLCubeRenderTarget(int size, WebGLRenderTargetParameters params) {}

  /**
   * Converts an equirectangular texture into this cube render target.
   *
   * @param renderer the renderer
   * @param texture the equirectangular texture
   * @return this cube render target
   */
  public native WebGLCubeRenderTarget fromEquirectangularTexture(
      WebGLRenderer renderer, Texture texture);
}
