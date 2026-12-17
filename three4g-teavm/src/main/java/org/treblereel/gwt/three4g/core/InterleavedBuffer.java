package org.treblereel.gwt.three4g.core;

import elemental2.core.ArrayBufferView;
import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/**
 * "Interleaved" means that multiple attributes, possibly of different types, (e.g., position,
 * normal, uv, color) are packed into a single array buffer.
 *
 * <p>An introduction into interleaved arrays can be found here: Interleaved array basics
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 4/30/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class InterleavedBuffer<T extends InterleavedBuffer> {

  /** A typed array with a shared buffer. Stores the geometry data. */
  public ArrayBufferView array;

  /** The number of typed-array elements per vertex. */
  public int stride;

  /** Gives the total number of elements in the array. */
  public int count;

  /**
   * How the buffer will be used, as a hint for the GPU: one of three.js's usage constants, such as
   * StaticDrawUsage (the default) or DynamicDrawUsage.
   */
  public int usage;

  /**
   * Adds a range of the buffer to update on the GPU at the next render, instead of the whole
   * buffer. Since three.js r159 this replaces updateRange.
   *
   * @param start first element of the range
   * @param count number of elements in the range
   */
  public native void addUpdateRange(int start, int count);

  /** Clears the ranges added with {@link #addUpdateRange}. */
  public native void clearUpdateRanges();

  /** A version number, incremented every time the needsUpdate property is set to true. */
  public int version;

  /** Default is true. */
  public boolean isInterleavedBuffer;

  /** Default is false. Setting this to true increments version. */
  public boolean needsUpdate;

  @JsConstructor
  InterleavedBuffer() {}

  @JsConstructor
  public InterleavedBuffer(ArrayBufferView array, int stride) {}

  /**
   * Sets {@link #usage}. Since three.js r112 this replaces setDynamic.
   *
   * @param usage one of three.js's usage constants
   * @return this
   */
  public native T setUsage(int usage);

  /**
   * Copies another InterleavedBuffer to this InterleavedBuffer.
   *
   * @param source instance of InterleavedBuffer
   * @return instance of InterleavedBuffer
   */
  public native T copy(InterleavedBuffer source);

  /**
   * Copies one item from {@code source} into this buffer.
   *
   * @param index1 the item to write in this buffer
   * @param source the buffer to copy from
   * @param index2 the item to read from {@code source}
   * @return this buffer
   */
  public native T copyAt(int index1, InterleavedBuffer source, int index2);

  /**
   * Stores multiple values in the buffer, reading input values from a specified array.
   *
   * @param value - The source (typed) array.
   * @param offset - The offset into the target array at which to begin writing values from the
   *     source array. Default is 0.
   * @return instance of InterleavedBuffer
   */
  public native T set(ArrayBufferView value, int offset);

  /**
   * Creates a clone of this InterleavedBuffer.
   *
   * @return instance of InterleavedBuffer
   */
  public native T clone();
}
