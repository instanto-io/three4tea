/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.animation;

import jsinterop.annotations.JsType;

/** Static animation helpers exported by three.js. */
@JsType(isNative = true, namespace = "THREE")
public class AnimationUtils {

  private AnimationUtils() {}

  /** Converts an array-like value into a typed array of the requested type. */
  public static native Object convertArray(Object array, int type, boolean forceClone);

  /** Returns whether the value is a typed array. */
  public static native boolean isTypedArray(Object object);

  /** Returns an array of track indices in keyframe order. */
  public static native int[] getKeyframeOrder(Object times);

  /** Returns the values sorted by the supplied order. */
  public static native Object sortedArray(Object values, int stride, int[] order);

  /** Flattens a nested JSON object into a single object. */
  public static native Object flattenJSON(Object json);

  /** Returns a subclip of the supplied clip. */
  public static native AnimationClip subclip(
      AnimationClip clip, String name, double startFrame, double endFrame);

  /** Makes a clip additive relative to a reference clip. */
  public static native AnimationClip makeClipAdditive(
      AnimationClip clip, double referenceFrame, AnimationClip referenceClip, double fps);
}
