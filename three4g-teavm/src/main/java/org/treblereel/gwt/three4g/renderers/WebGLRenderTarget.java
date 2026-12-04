/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.renderers;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.renderers.parameters.WebGLRenderTargetParameters;

/**
 * A render target for the WebGL renderer.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 3/1/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class WebGLRenderTarget extends RenderTarget {

  /** Used to check whether this is a WebGL render target. */
  public boolean isWebGLRenderTarget;

  @JsConstructor
  public WebGLRenderTarget() {}

  @JsConstructor
  public WebGLRenderTarget(int width, int height) {}

  @JsConstructor
  public WebGLRenderTarget(
      int width, int height, WebGLRenderTargetParameters webGLRenderTargetParameters) {}

  @Override
  public native WebGLRenderTarget clone();

  @Override
  public native WebGLRenderTarget copy(RenderTarget source);
}
