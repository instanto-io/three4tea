/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.math;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/** A 2x2 matrix. Elements are stored internally in column-major order. */
@JsType(isNative = true, namespace = "THREE")
public class Matrix2 {

  public boolean isMatrix2;

  /** The matrix elements in column-major order. */
  public float[] elements;

  @JsConstructor
  public Matrix2() {}

  @JsConstructor
  public Matrix2(double n11, double n12, double n21, double n22) {}

  /** Sets this matrix to the 2x2 identity. */
  public native Matrix2 identity();

  /** Sets this matrix from an array of elements in column-major order. */
  public native Matrix2 fromArray(float[] array);

  /** Sets this matrix from an array of elements in column-major order, starting at an offset. */
  public native Matrix2 fromArray(float[] array, int offset);

  /** Sets the matrix elements in row-major order. */
  public native Matrix2 set(double n11, double n12, double n21, double n22);
}
