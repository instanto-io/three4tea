/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.loaders;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.extras.core.ShapePath;

/** The plain object returned by {@link SVGLoader}: shape paths and the source XML. */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class SVGResult {

  public ShapePath[] paths;

  public String xml;
}
