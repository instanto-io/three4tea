/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.JsPropertyMap;

/**
 * The settings a {@link Raycaster} uses for each kind of object, read through {@link
 * Raycaster#params}. Only lines and points have a setting today: how close the ray must pass. This
 * is a plain JavaScript object, not a three.js class.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class RaycasterParameters {

  /** Settings for meshes. three.js defines none yet. */
  public JsPropertyMap<Object> Mesh;

  /** Settings for lines. */
  public RaycasterThreshold Line;

  /** Settings for levels of detail. three.js defines none yet. */
  public JsPropertyMap<Object> LOD;

  /** Settings for points. */
  public RaycasterThreshold Points;

  /** Settings for sprites. three.js defines none yet. */
  public JsPropertyMap<Object> Sprite;
}
