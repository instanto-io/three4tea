/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.events.EventDispatcher;
import org.treblereel.gwt.three4g.math.Matrix4;
import org.treblereel.gwt.three4g.math.Vector3;

/**
 * The members every three.js geometry shares. Since r125 the concrete geometry classes are all
 * BufferGeometry subclasses; this type keeps the shared declarations in one place.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 5/2/18.
 */
@JsType(isNative = true)
public class AbstractGeometry<T> extends EventDispatcher {

  /** Unique number for this geometry instance. */
  public int id;

  /** Optional name for this geometry instance. Default is an empty string. */
  public String name;

  /** UUID of this geometry instance. This gets automatically assigned. */
  public String uuid;

  /** The geometry's type, such as "BoxGeometry". */
  public String type;

  /** Returns the geometry's {@link #id}. */
  @JsOverlay
  public final int getId() {
    return id;
  }

  /** Returns the geometry's {@link #name}. */
  @JsOverlay
  public final String getName() {
    return name;
  }

  /** Returns the geometry's {@link #uuid}. */
  @JsOverlay
  public final String getUuid() {
    return uuid;
  }

  /** Returns the geometry's {@link #type}. */
  @JsOverlay
  public final String getType() {
    return type;
  }

  /**
   * Bakes the matrix transform directly into the vertex coordinates.
   *
   * @param matrix the transform to apply
   * @return this geometry
   */
  public native T applyMatrix4(Matrix4 matrix);

  /** Centres the geometry based on its bounding box. */
  public native T center();

  /** Copies the vertex data from another geometry. */
  public native T copy(T geometry);

  /** Computes the bounding box, updating {@code boundingBox}. */
  public native void computeBoundingBox();

  /** Computes the bounding sphere, updating {@code boundingSphere}. */
  public native void computeBoundingSphere();

  /** Computes the geometry's tangents and stores them in the {@code tangent} attribute. */
  public native void computeTangents();

  /** Computes vertex normals by averaging face normals. */
  public native void computeVertexNormals();

  /** Releases the geometry from GPU memory. */
  public native void dispose();

  /**
   * Rotates the geometry to face a point in space.
   *
   * @param vector a world-space point
   * @return this geometry
   */
  public native T lookAt(Vector3 vector);

  /**
   * Rotates the geometry about the X axis.
   *
   * @param radians the rotation in radians
   * @return this geometry
   */
  public native T rotateX(double radians);

  /**
   * Rotates the geometry about the Y axis.
   *
   * @param radians the rotation in radians
   * @return this geometry
   */
  public native T rotateY(double radians);

  /**
   * Rotates the geometry about the Z axis.
   *
   * @param radians the rotation in radians
   * @return this geometry
   */
  public native T rotateZ(double radians);

  /**
   * Scales the geometry data.
   *
   * @param x the X scale
   * @param y the Y scale
   * @param z the Z scale
   * @return this geometry
   */
  public native T scale(double x, double y, double z);

  /** Converts the geometry to three.js JSON format. */
  @Override
  public native String toJSON();

  /** Converts the geometry to three.js JSON format using the supplied metadata. */
  public native String toJSON(Object meta);

  /**
   * Translates the geometry.
   *
   * @param x the X offset
   * @param y the Y offset
   * @param z the Z offset
   * @return this geometry
   */
  public native T translate(double x, double y, double z);
}
