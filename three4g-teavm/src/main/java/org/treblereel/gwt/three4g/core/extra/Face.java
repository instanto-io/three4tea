/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core.extra;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.math.Vector3;

/**
 * The face a ray intersected: the indices of its three vertices, its normal and its material index.
 * three.js r125 replaced the Face3 class with this plain object.
 */
@JsType(namespace = JsPackage.GLOBAL, isNative = true, name = "Object")
public class Face {

  /** Vertex A index. */
  public int a;

  /** Vertex B index. */
  public int b;

  /** Vertex C index. */
  public int c;

  /** The face normal. */
  public Vector3 normal;

  /** The index of the material the face uses. */
  public int materialIndex;
}
