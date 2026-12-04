/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.extras;

import jsinterop.annotations.JsType;

/** Static image helpers exported by three.js. */
@JsType(isNative = true, namespace = "THREE")
public class ImageUtils {

  private ImageUtils() {}

  /** Returns a data URL for an image. */
  public static native String getDataURL(Object image);

  /** Returns a data URL for an image of the supplied MIME type. */
  public static native String getDataURL(Object image, String type);

  /** Converts an image's sRGB values to linear values in place. */
  public static native Object sRGBToLinear(Object image);
}
