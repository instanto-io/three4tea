/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;

/** One range of a buffer attribute that should be uploaded on the next render. */
@JsType(namespace = JsPackage.GLOBAL, isNative = true, name = "Object")
public class UpdateRange {

  public int start;

  public int count;

  public UpdateRange() {}
}
