/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.geometries;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferGeometry;

/**
 * The Utah teapot addon geometry. Load {@link #MODULE} with {@code ThreeResources} before using it;
 * three.js does not include this geometry in its core module.
 *
 * <p>Total triangles = 32 * 2 * n * n - 8 * n, where {@code n} is the segment count.
 */
@JsType(isNative = true, namespace = "THREE")
public class TeapotGeometry extends BufferGeometry<TeapotGeometry> {

  /** Addon module path relative to the three.js base URL. */
  @JsOverlay public static final String MODULE = "examples/jsm/geometries/TeapotGeometry.js";

  @JsConstructor
  public TeapotGeometry(
      double size,
      int segments,
      boolean bottom,
      boolean lid,
      boolean body,
      boolean fitLid,
      boolean blinn) {}
}
