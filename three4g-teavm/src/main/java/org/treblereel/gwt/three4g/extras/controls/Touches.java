/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.extras.controls;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;

/**
 * What one and two touches do: one of three.js's TOUCH actions, ROTATE (0), PAN (1), DOLLY_PAN (2)
 * or DOLLY_ROTATE (3).
 */
@JsType(namespace = JsPackage.GLOBAL, isNative = true, name = "Object")
public class Touches {
  public int ONE;
  public int TWO;
}
