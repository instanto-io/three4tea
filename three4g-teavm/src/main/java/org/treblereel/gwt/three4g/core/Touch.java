/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import jsinterop.annotations.JsType;

/** Touch gesture identifiers used by the controls addons. */
@JsType(isNative = true, namespace = "THREE", name = "TOUCH")
public class Touch {

  public static int ROTATE;

  public static int PAN;

  public static int DOLLY_PAN;

  public static int DOLLY_ROTATE;
}
