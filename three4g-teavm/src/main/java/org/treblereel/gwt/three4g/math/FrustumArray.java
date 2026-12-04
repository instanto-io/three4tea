/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.math;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.Object3D;
import org.treblereel.gwt.three4g.objects.Sprite;

/** A frustum array, used for multi-view culling. */
@JsType(isNative = true, namespace = "THREE")
public class FrustumArray {

  @JsConstructor
  public FrustumArray() {}

  public native boolean intersectsObject(Object3D object);

  public native boolean intersectsSprite(Sprite sprite);

  public native boolean intersectsSphere(Sphere sphere);

  public native boolean intersectsBox(Box3 box);

  public native boolean containsPoint(Vector3 point);

  /** Returns a copy of this frustum array. */
  public native FrustumArray clone();
}
