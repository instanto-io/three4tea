/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.extras.controls;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;

/**
 * What each mouse button does: one of three.js's MOUSE actions, ROTATE (0), DOLLY (1) or PAN (2),
 * or -1 for nothing.
 */
@JsType(namespace = JsPackage.GLOBAL, isNative = true, name = "Object")
public class MouseButtons {
  public int LEFT;
  public int MIDDLE;
  public int RIGHT;
}
