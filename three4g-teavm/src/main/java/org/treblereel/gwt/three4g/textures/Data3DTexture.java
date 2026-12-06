/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.textures;

import elemental2.core.ArrayBufferView;
import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/** A 3D texture created directly from raw data, width, height and depth. */
@JsType(isNative = true, namespace = "THREE")
public class Data3DTexture extends Texture {

  public boolean isData3DTexture;

  public Object image;

  public int magFilter;

  public int minFilter;

  public int wrapR;

  public boolean generateMipmaps;

  public boolean flipY;

  public int unpackAlignment;

  @JsConstructor
  public Data3DTexture() {}

  @JsConstructor
  public Data3DTexture(ArrayBufferView data, int width, int height, int depth) {}

  @JsConstructor
  public Data3DTexture(ArrayBufferView data, int width, int height, int depth, int format) {}

  @JsConstructor
  public Data3DTexture(
      ArrayBufferView data, int width, int height, int depth, int format, int type) {}
}
