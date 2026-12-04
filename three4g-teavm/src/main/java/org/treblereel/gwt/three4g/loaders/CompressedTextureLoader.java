/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.loaders;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.loaders.managers.LoadingManager;
import org.treblereel.gwt.three4g.textures.CompressedTexture;

/** Loads compressed textures such as DDS, KTX2 or PVR files. */
@JsType(isNative = true, namespace = "THREE")
public class CompressedTextureLoader extends Loader<CompressedTextureLoader, CompressedTexture> {

  @JsConstructor
  public CompressedTextureLoader() {}

  @JsConstructor
  public CompressedTextureLoader(LoadingManager manager) {}
}
