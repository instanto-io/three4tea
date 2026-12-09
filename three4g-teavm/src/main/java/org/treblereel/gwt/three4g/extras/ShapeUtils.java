/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.extras;

import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.math.Vector2;

/** Static polygon helpers exported by three.js. */
@JsType(isNative = true, namespace = "THREE")
public class ShapeUtils {

  private ShapeUtils() {}

  /** Returns the signed area of a polygon. */
  public static native double area(Vector2[] contour);

  /** Returns whether the polygon's vertices wind clockwise. */
  public static native boolean isClockWise(Vector2[] pts);

  /** Triangulates a contour with optional holes, returning vertex index triples. */
  public static native int[][] triangulateShape(Vector2[] contour, Vector2[][] holes);
}
