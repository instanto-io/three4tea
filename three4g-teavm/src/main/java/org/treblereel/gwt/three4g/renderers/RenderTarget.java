/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.renderers;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.events.EventDispatcher;
import org.treblereel.gwt.three4g.math.Vector4;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * A render target is a buffer where the video card draws pixels for a scene that is being rendered
 * in the background.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 3/1/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class RenderTarget extends EventDispatcher {

  /** Used to check whether this is a render target. */
  public boolean isRenderTarget;

  /** The width of the render target. */
  public int width;

  /** The height of the render target. */
  public int height;

  /** The depth of the render target. */
  public int depth;

  /** A rectangular area inside the render target's viewport. */
  public Vector4 scissor;

  /** Whether the scissor test is active. */
  public boolean scissorTest;

  /** The viewport of this render target. */
  public Vector4 viewport;

  /** The texture that holds the rendered pixels. */
  public Texture texture;

  /** The textures that hold the rendered pixels, for multi-target rendering. */
  public Texture[] textures;

  /** Whether to render to the depth buffer. Default is true. */
  public boolean depthBuffer;

  /** Whether to render to the stencil buffer. Default is true. */
  public boolean stencilBuffer;

  /** Whether to resolve the depth buffer. Default is true. */
  public boolean resolveDepthBuffer;

  /** Whether to resolve the stencil buffer. Default is true. */
  public boolean resolveStencilBuffer;

  /** If set, the scene depth is rendered to this texture. */
  public Texture depthTexture;

  /** The number of MSAA samples. */
  public int samples;

  /** Whether this render target is used for multiview rendering. */
  public boolean multiview;

  @JsConstructor
  public RenderTarget() {}

  @JsConstructor
  public RenderTarget(int width, int height) {}

  /** Sets the size of the render target. */
  public native void setSize(int width, int height);

  /** Creates a copy of this render target. */
  public native RenderTarget clone();

  /** Adopts the settings of the given render target. */
  public native RenderTarget copy(RenderTarget source);

  /** Dispatches a dispose event. */
  public native void dispose();
}
