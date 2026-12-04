/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.materials;

import jsinterop.annotations.JsFunction;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;

/** Called by the renderer before a material's shader is compiled. */
@JsFunction
@FunctionalInterface
public interface ShaderCompileCallback {
  void onCompile(Object shader, WebGLRenderer renderer);
}
