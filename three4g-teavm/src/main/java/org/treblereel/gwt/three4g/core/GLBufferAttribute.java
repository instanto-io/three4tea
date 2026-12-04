/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import elemental2.webgl.WebGLBuffer;
import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/** A buffer attribute that uses an existing native WebGL buffer instead of a typed array. */
@JsType(isNative = true, namespace = "THREE")
public class GLBufferAttribute {

  public boolean isGLBufferAttribute;

  public String name;

  public WebGLBuffer buffer;

  public int type;

  public int itemSize;

  public int elementSize;

  public int count;

  public boolean normalized;

  public int version;

  public boolean needsUpdate;

  @JsConstructor
  public GLBufferAttribute(
      WebGLBuffer buffer, int type, int itemSize, int elementSize, int count) {}

  @JsConstructor
  public GLBufferAttribute(
      WebGLBuffer buffer, int type, int itemSize, int elementSize, int count, boolean normalized) {}

  /** Sets the native WebGL buffer. */
  public native GLBufferAttribute setBuffer(WebGLBuffer buffer);
}
