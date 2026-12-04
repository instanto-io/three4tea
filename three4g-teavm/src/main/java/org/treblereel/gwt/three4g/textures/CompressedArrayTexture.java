/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.textures;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/** A compressed texture with several array layers. */
@JsType(isNative = true, namespace = "THREE")
public class CompressedArrayTexture extends CompressedTexture {

  public boolean isCompressedArrayTexture;

  public int wrapR;

  /** Per-layer update ranges. */
  public Object layerUpdates;

  @JsConstructor
  public CompressedArrayTexture(
      Object mipmaps, int width, int height, int depth, int format, int type) {}

  /** Adds a layer range to update on the next render. */
  public native void addLayerUpdate(int start, int count);

  /** Clears the layer ranges added with {@link #addLayerUpdate}. */
  public native void clearLayerUpdates();
}
