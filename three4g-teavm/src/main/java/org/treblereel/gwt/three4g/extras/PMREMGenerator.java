/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.extras;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.renderers.WebGLRenderTarget;
import org.treblereel.gwt.three4g.renderers.WebGLRenderer;
import org.treblereel.gwt.three4g.scenes.Scene;
import org.treblereel.gwt.three4g.textures.CubeTexture;
import org.treblereel.gwt.three4g.textures.Texture;

/** Generates pre-filtered mipmapped radiance environment maps (PMREM). */
@JsType(isNative = true, namespace = "THREE")
public class PMREMGenerator {

  @JsConstructor
  public PMREMGenerator(WebGLRenderer renderer) {}

  /** Renders a scene into a PMREM cube render target. */
  public native WebGLRenderTarget fromScene(Scene scene);

  /** Renders a scene into a PMREM cube render target with a blur sigma. */
  public native WebGLRenderTarget fromScene(Scene scene, double sigma);

  /** Renders a scene into a PMREM cube render target with near and far planes. */
  public native WebGLRenderTarget fromScene(Scene scene, double sigma, double near, double far);

  /** Converts an equirectangular texture into a PMREM cube render target. */
  public native WebGLRenderTarget fromEquirectangular(Texture equirectangular);

  /** Converts a cube texture into a PMREM cube render target. */
  public native WebGLRenderTarget fromCubemap(CubeTexture cubemap);

  /** Compiles the cubemap shader. */
  public native void compileCubemapShader();

  /** Compiles the equirectangular shader. */
  public native void compileEquirectangularShader();

  /** Releases this generator's resources. */
  public native void dispose();
}
