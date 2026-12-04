/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.textures;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/** A texture backed by a framebuffer. */
@JsType(isNative = true, namespace = "THREE")
public class FramebufferTexture extends Texture {

  public boolean isFramebufferTexture;

  public int magFilter;

  public int minFilter;

  public boolean generateMipmaps;

  @JsConstructor
  public FramebufferTexture(int width, int height) {}
}
