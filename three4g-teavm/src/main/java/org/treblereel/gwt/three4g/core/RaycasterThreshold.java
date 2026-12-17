/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;

/**
 * How close, in world units, a ray must pass to a line or point to count as hitting it. This is a
 * plain JavaScript object, not a three.js class.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class RaycasterThreshold {

  /** The distance in world units. The default is 1. */
  public double threshold;
}
