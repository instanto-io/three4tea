/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.materials;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.materials.parameters.MaterialParameters;
import org.treblereel.gwt.three4g.textures.Texture;

/** A material used internally by point lights for distance shadow maps. */
@JsType(isNative = true, namespace = "THREE")
public class MeshDistanceMaterial extends Material {

  public boolean isMeshDistanceMaterial;

  public String type;

  public Texture map;

  public Texture alphaMap;

  public Texture displacementMap;

  public float displacementScale;

  public float displacementBias;

  @JsConstructor
  public MeshDistanceMaterial() {}

  @JsConstructor
  public MeshDistanceMaterial(MaterialParameters parameters) {}
}
