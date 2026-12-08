/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.loaders;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;

/** The glTF {@code asset} block: specification version and the exporting tool. */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class GLTFAsset {

  /** The glTF specification version, for example {@code "2.0"}. */
  public String version;

  /** The tool that produced the document, for example UnityGLTF. */
  public String generator;

  /** Optional copyright notice from the source asset. */
  public String copyright;
}
