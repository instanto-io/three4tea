/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.loaders;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsType;

/**
 * Loads SVG files into {@link SVGResult} shape paths. This is a three.js addon; load {@link
 * #MODULE} with {@code ThreeResources} before using it.
 */
@JsType(isNative = true, namespace = "THREE")
public class SVGLoader extends Loader<SVGLoader, SVGResult> {

  /** Addon module path relative to the three.js base URL. */
  @JsOverlay public static final String MODULE = "examples/jsm/loaders/SVGLoader.js";

  @JsConstructor
  public SVGLoader() {}
}
