/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.geometries;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferGeometry;
import org.treblereel.gwt.three4g.core.PropertyHolder;

/** A capsule-shaped geometry. */
@JsType(isNative = true, namespace = "THREE")
public class CapsuleGeometry extends BufferGeometry<CapsuleGeometry> {

  /** The constructor parameters used to generate this geometry. */
  public PropertyHolder parameters;

  @JsConstructor
  public CapsuleGeometry() {}

  @JsConstructor
  public CapsuleGeometry(double radius, double height) {}

  @JsConstructor
  public CapsuleGeometry(double radius, double height, int capSegments, int radialSegments) {}

  @JsConstructor
  public CapsuleGeometry(
      double radius, double height, int capSegments, int radialSegments, int heightSegments) {}
}
