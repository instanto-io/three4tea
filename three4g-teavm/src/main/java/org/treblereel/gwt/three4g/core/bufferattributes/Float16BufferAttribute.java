/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core.bufferattributes;

import elemental2.core.ArrayBufferView;
import elemental2.core.JsArray;
import elemental2.core.Uint16Array;
import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferAttribute;

/** A BufferAttribute backed by half-precision floats. */
@JsType(isNative = true, namespace = "THREE")
public class Float16BufferAttribute extends BufferAttribute<Float16BufferAttribute> {

  @JsConstructor
  public Float16BufferAttribute(float[] array, int itemSize) {}

  @JsConstructor
  public Float16BufferAttribute(Uint16Array array, int itemSize) {}

  @JsConstructor
  public Float16BufferAttribute(ArrayBufferView array, int itemSize) {}

  @JsConstructor
  public Float16BufferAttribute(ArrayBufferView array, int itemSize, boolean normalized) {}

  @JsConstructor
  public Float16BufferAttribute(JsArray array, int itemSize) {}
}
