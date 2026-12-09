/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import elemental2.core.ArrayBufferView;
import elemental2.core.JsArray;
import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.math.Matrix3;
import org.treblereel.gwt.three4g.math.Matrix4;

/**
 * Stores data for an attribute (such as vertex positions, face indices, normals, colours, UVs, and
 * any custom attributes) associated with a BufferGeometry, which allows for more efficient passing
 * of data to the GPU.
 *
 * <p>Data is stored as vectors of any length (defined by itemSize). Components are JavaScript
 * numbers, declared as {@code double} so TeaVM passes them as primitives.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 3/1/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class BufferAttribute<T extends BufferAttribute> {

  /** The array holding data stored in the buffer. */
  public ArrayBufferView array;

  /** The array's length divided by itemSize. */
  public int count;

  /** A hint for the GPU, one of three.js's usage constants. */
  public int usage;

  /** Used to check whether this or derived classes are BufferAttributes. */
  public boolean isBufferAttribute;

  /** The length of vectors that are being stored in the array. */
  public int itemSize;

  /** Optional name for this attribute instance. Default is an empty string. */
  public String name;

  /** Set this to true when the array data changes so it is re-sent to the GPU. */
  public boolean needsUpdate;

  /** Whether the underlying data is normalized when read by the shader. */
  public boolean normalized;

  /** A callback executed after the renderer has transferred the attribute to the GPU. */
  public OnUploadCallback onUploadCallback;

  /** Ranges to upload instead of the whole buffer on the next render. */
  public UpdateRange[] updateRanges;

  /** The GPU type hint, one of three.js's type constants. */
  public int gpuType;

  /** A version number, incremented every time needsUpdate is set to true. */
  public int version;

  protected BufferAttribute() {}

  /**
   * @param array must be a JavaScript array or typed array of itemSize * vertex-count values
   * @param itemSize the number of components per vertex
   */
  public BufferAttribute(float[] array, int itemSize) {}

  /**
   * @see #BufferAttribute(float[], int)
   */
  public BufferAttribute(ArrayBufferView array, int itemSize) {}

  /**
   * @see #BufferAttribute(float[], int)
   */
  public BufferAttribute(ArrayBufferView array, int itemSize, boolean normalized) {}

  /**
   * @see #BufferAttribute(float[], int)
   */
  @JsConstructor
  public BufferAttribute(double[] array, int itemSize) {}

  /**
   * @see #BufferAttribute(float[], int)
   */
  @JsConstructor
  public BufferAttribute(int[] array, int itemSize) {}

  /** Return a copy of this attribute. */
  public native T clone();

  /**
   * Copies the source attribute's array and settings into this one.
   *
   * @param source the attribute to copy
   * @return this attribute
   */
  public native T copy(BufferAttribute source);

  /** Copies an int array into {@link #array}. */
  public native T copyArray(int[] array);

  /** Copies a double array into {@link #array}. */
  public native T copyArray(double[] array);

  /** Copies a double array into {@link #array}. */
  public native T copyArray(float[] array);

  /** Copies a JavaScript array into {@link #array}. */
  public native T copyArray(JsArray array);

  /** Copies a typed array into {@link #array}. */
  public native T copyArray(ArrayBufferView array);

  /** Copies a vector from {@code bufferAttribute[index2]} to {@code array[index1]}. */
  public native void copyAt(int index1, BufferAttribute bufferAttribute, int index2);

  /** Multiplies every vector by a Matrix3. */
  public native T applyMatrix3(Matrix3 matrix);

  /** Multiplies every vector (with an implicit fourth component) by a Matrix4. */
  public native T applyMatrix4(Matrix4 matrix);

  /** Applies the normal matrix to every vector and normalizes it. */
  public native T applyNormalMatrix(Matrix3 matrix);

  /** Transforms every vector direction by a Matrix4's upper-left 3x3 and normalizes it. */
  public native T transformDirection(Matrix4 matrix);

  /** Returns the x component of the vector at the given index. */
  public native double getX(int index);

  /** Returns the y component of the vector at the given index. */
  public native double getY(int index);

  /** Returns the z component of the vector at the given index. */
  public native double getZ(int index);

  /** Returns the w component of the vector at the given index. */
  public native double getW(int index);

  /** Returns one component of the vector at the given index. */
  public native double getComponent(int index, int component);

  /** Sets the x component of the vector at the given index. */
  public native T setX(int index, double x);

  /** Sets the y component of the vector at the given index. */
  public native T setY(int index, double y);

  /** Sets the z component of the vector at the given index. */
  public native T setZ(int index, double z);

  /** Sets the w component of the vector at the given index. */
  public native T setW(int index, double w);

  /** Sets the x and y components of the vector at the given index. */
  public native T setXY(int index, double x, double y);

  /** Sets the x, y and z components of the vector at the given index. */
  public native T setXYZ(int index, double x, double y, double z);

  /** Sets the x, y, z and w components of the vector at the given index. */
  public native T setXYZW(int index, double x, double y, double z, double w);

  /** Sets one component of the vector at the given index. */
  public native T setComponent(int index, int component, double value);

  /** Sets the callback executed after the buffer is uploaded to the GPU. */
  public native void onUpload(OnUploadCallback callback);

  /** Adds a range to upload on the next render instead of the whole buffer. */
  public native void addUpdateRange(int start, int count);

  /** Clears the ranges added with {@link #addUpdateRange}. */
  public native void clearUpdateRanges();

  /** Sets the GPU usage hint. */
  public native T setUsage(int usage);

  /** Sets the array contents. */
  public native T set(ArrayBufferView value);

  /** Sets the array contents starting at an offset. */
  public native T set(ArrayBufferView value, int offset);

  /** Sets the array contents. */
  public native T set(float[] array);

  /** Sets the array contents starting at an offset. */
  public native T set(float[] array, int offset);

  /** Sets the array contents. */
  public native T set(int[] array);

  /** Sets the array contents starting at an offset. */
  public native T set(int[] array, int offset);

  /** Sets the array contents. */
  public native T set(double[] array);

  /** Sets the array contents starting at an offset. */
  public native T set(double[] array, int offset);

  /** Sets the array contents. */
  public native T set(JsArray value);

  /** Sets the array contents starting at an offset. */
  public native T set(JsArray value, int offset);

  /** Converts the attribute to three.js JSON format. */
  public native String toJSON();
}
