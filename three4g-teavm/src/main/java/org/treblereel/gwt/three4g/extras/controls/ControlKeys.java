/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.extras.controls;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;

/** The keys controls respond to, as KeyboardEvent codes such as "ArrowLeft". */
@JsType(namespace = JsPackage.GLOBAL, isNative = true, name = "Object")
public class ControlKeys {
  public String LEFT;
  public String UP;
  public String RIGHT;
  public String BOTTOM;
}
