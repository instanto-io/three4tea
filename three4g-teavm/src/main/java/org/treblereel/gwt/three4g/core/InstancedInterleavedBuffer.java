package org.treblereel.gwt.three4g.core;

import elemental2.core.ArrayBufferView;
import jsinterop.annotations.JsType;

/**
 * An instanced version of InterleavedBuffer.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 4/30/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class InstancedInterleavedBuffer extends InterleavedBuffer<InstancedInterleavedBuffer> {

  /** Default is 1. */
  public int meshPerAttribute;

  /** Default is true. */
  public boolean isInstancedInterleavedBuffer;

  public InstancedInterleavedBuffer(ArrayBufferView array, int itemSize, int meshPerAttribute) {}
}
