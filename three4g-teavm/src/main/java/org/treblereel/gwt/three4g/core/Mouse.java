/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import jsinterop.annotations.JsType;

/** Mouse button and orbit-control identifiers. */
@JsType(isNative = true, namespace = "THREE", name = "MOUSE")
public class Mouse {

  public static int LEFT;

  public static int MIDDLE;

  public static int RIGHT;

  public static int ROTATE;

  public static int DOLLY;

  public static int PAN;
}
