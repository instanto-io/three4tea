/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.loaders;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.loaders.managers.LoadingManager;
import org.treblereel.gwt.three4g.textures.DataTexture;

/** Loads textures from raw data files. */
@JsType(isNative = true, namespace = "THREE")
public class DataTextureLoader extends Loader<DataTextureLoader, DataTexture> {

  @JsConstructor
  public DataTextureLoader() {}

  @JsConstructor
  public DataTextureLoader(LoadingManager manager) {}
}
