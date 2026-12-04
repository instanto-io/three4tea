/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.textures;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/** A compressed cube texture built from six equally sized images. */
@JsType(isNative = true, namespace = "THREE")
public class CompressedCubeTexture extends CompressedTexture {

  public boolean isCompressedCubeTexture;

  public boolean isCubeTexture;

  @JsConstructor
  public CompressedCubeTexture(Object[] images, int format, int type) {}
}
