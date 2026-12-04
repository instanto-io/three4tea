/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.textures;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.math.Vector2;
import org.treblereel.gwt.three4g.math.Vector3;

/**
 * The data source of a texture, decoupling the data definition from the texture definition so the
 * same data can be used by multiple texture instances.
 */
@JsType(isNative = true, namespace = "THREE")
public class Source {

  public boolean isSource;

  /** The unique source identifier. */
  public int id;

  /** The source UUID. */
  public String uuid;

  /** The data definition of the texture. */
  public Object data;

  /** Whether the data is ready to be transferred to the GPU. Default is true. */
  public boolean dataReady;

  /** Incremented whenever {@link #needsUpdate} is set to true. */
  public int version;

  /** Set this to true when the data changes so it is re-uploaded. */
  public boolean needsUpdate;

  @JsConstructor
  public Source() {}

  @JsConstructor
  public Source(Object data) {}

  /** Writes the source dimensions into a Vector2 or Vector3 target. */
  public native Object getSize(Object target);

  /** Writes the source dimensions into a Vector2 target. */
  public native Vector2 getSize(Vector2 target);

  /** Writes the source dimensions into a Vector3 target. */
  public native Vector3 getSize(Vector3 target);
}
