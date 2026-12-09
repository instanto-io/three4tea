/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.math;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;

/**
 * A colour as hue, saturation and lightness, each from 0 to 1. {@link Color#getHSL(HSL)} fills one
 * in. This is a plain JavaScript object, not a three.js class.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class HSL {

  /** The hue, from 0 to 1. */
  public double h;

  /** The saturation, from 0 to 1. */
  public double s;

  /** The lightness, from 0 to 1. */
  public double l;

  @JsConstructor
  public HSL() {}
}
