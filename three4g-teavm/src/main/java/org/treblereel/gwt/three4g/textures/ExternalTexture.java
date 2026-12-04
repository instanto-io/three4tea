/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.textures;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/** A texture that wraps a native WebGLTexture or GPUTexture. */
@JsType(isNative = true, namespace = "THREE")
public class ExternalTexture extends Texture {

  public boolean isExternalTexture;

  /** The external source texture. */
  public Object sourceTexture;

  @JsConstructor
  public ExternalTexture() {}

  @JsConstructor
  public ExternalTexture(Object sourceTexture) {}
}
