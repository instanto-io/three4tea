/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.textures;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/** A texture that uses a VideoFrame as its image. */
@JsType(isNative = true, namespace = "THREE")
public class VideoFrameTexture extends Texture {

  public boolean isVideoFrameTexture;

  public Object image;

  @JsConstructor
  public VideoFrameTexture(
      int mapping,
      int wrapS,
      int wrapT,
      int magFilter,
      int minFilter,
      int format,
      int type,
      int anisotropy) {}
}
