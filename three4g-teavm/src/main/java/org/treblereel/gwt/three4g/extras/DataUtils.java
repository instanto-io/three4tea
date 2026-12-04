/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.extras;

import jsinterop.annotations.JsType;

/** Static data helpers exported by three.js. */
@JsType(isNative = true, namespace = "THREE")
public class DataUtils {

  private DataUtils() {}

  /** Converts a number to a half-precision float bit pattern. */
  public static native int toHalfFloat(float value);

  /** Converts a half-precision float bit pattern to a number. */
  public static native float fromHalfFloat(int value);
}
