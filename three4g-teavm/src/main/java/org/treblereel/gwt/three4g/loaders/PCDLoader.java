/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.loaders;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.objects.Points;

/**
 * Loads Point Cloud Data (PCD) files into a {@link Points} object. This is a three.js addon; load
 * {@link #MODULE} with {@code ThreeResources} before using it.
 */
@JsType(isNative = true, namespace = "THREE")
public class PCDLoader extends Loader<PCDLoader, Points> {

  /** Addon module path relative to the three.js base URL. */
  @JsOverlay public static final String MODULE = "examples/jsm/loaders/PCDLoader.js";

  @JsConstructor
  public PCDLoader() {}
}
