/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/** A named shader uniform value. */
@JsType(isNative = true, namespace = "THREE")
public class Uniform {

  /** The uniform's current value. */
  public Object value;

  @JsConstructor
  public Uniform(Object value) {}

  /** Returns a copy of this uniform. */
  public native Uniform clone();
}
