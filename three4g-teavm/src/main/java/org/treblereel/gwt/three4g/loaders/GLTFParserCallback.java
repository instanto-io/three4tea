/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.loaders;

import jsinterop.annotations.JsFunction;

/** Receives the internal GLTF parser from {@link GLTFLoader#register(GLTFParserCallback)}. */
@JsFunction
@FunctionalInterface
public interface GLTFParserCallback {

  void onParser(Object parser);
}
