/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.objects;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.AbstractGeometry;
import org.treblereel.gwt.three4g.core.InstancedBufferAttribute;
import org.treblereel.gwt.three4g.core.Raycaster;
import org.treblereel.gwt.three4g.materials.Material;
import org.treblereel.gwt.three4g.math.Box3;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.math.Matrix4;
import org.treblereel.gwt.three4g.math.Sphere;
import org.treblereel.gwt.three4g.textures.Texture;

/** A mesh that renders the same geometry many times with per-instance transforms. */
@JsType(isNative = true, namespace = "THREE")
public class InstancedMesh extends Mesh {

  public boolean isInstancedMesh;

  /** The per-instance matrix attribute. */
  public InstancedBufferAttribute instanceMatrix;

  /** The per-instance colour attribute, if one was supplied. */
  public InstancedBufferAttribute instanceColor;

  /** The morph texture, if morph targets are used. */
  public Texture morphTexture;

  /** The maximum number of instances. */
  public int count;

  /** The bounding box, if computed. */
  public Box3 boundingBox;

  /** The bounding sphere, if computed. */
  public Sphere boundingSphere;

  @JsConstructor
  public InstancedMesh(AbstractGeometry geometry, Material material, int count) {}

  /** Computes the bounding box of all instances. */
  public native void computeBoundingBox();

  /** Computes the bounding sphere of all instances. */
  public native void computeBoundingSphere();

  /** Copies another instanced mesh into this one. */
  public native InstancedMesh copy(InstancedMesh source);

  /** Writes the colour of an instance into the target. */
  public native void getColorAt(int index, Color target);

  /** Writes the matrix of an instance into the target. */
  public native void getMatrixAt(int index, Matrix4 target);

  /** Writes the morph data of an instance into the target. */
  public native Object getMorphAt(int index, Object target);

  /** Sets the colour of an instance. */
  public native void setColorAt(int index, Color color);

  /** Sets the matrix of an instance. */
  public native void setMatrixAt(int index, Matrix4 matrix);

  /** Sets the morph data of an instance. */
  public native void setMorphAt(int index, Object morph);

  /** Updates the morph targets. */
  @Override
  public native void updateMorphTargets();

  /** Performs a raycast against all instances. */
  public native void raycast(Raycaster raycaster, Object[] intersects);

  /** Disposes of the instance attributes. */
  public native void dispose();
}
