/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.extras;

import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.textures.Texture;

/** Static texture helpers exported by three.js. */
@JsType(isNative = true, namespace = "THREE")
public class TextureUtils {

  private TextureUtils() {}

  /** Scales a texture to contain the supplied aspect ratio. */
  public static native Texture contain(Texture texture, double aspect);

  /** Scales a texture to cover the supplied aspect ratio. */
  public static native Texture cover(Texture texture, double aspect);

  /** Scales a texture to fill its image. */
  public static native Texture fill(Texture texture);

  /** Returns the byte length of an image with the supplied dimensions and format. */
  public static native int getByteLength(int width, int height, int format, int type);
}
