/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/** A frame timer that tracks delta and elapsed time. */
@JsType(isNative = true, namespace = "THREE")
public class Timer {

  @JsConstructor
  public Timer() {}

  /** Connects the timer to the document's visibility and animation events. */
  public native Timer connect(Object document);

  /** Disconnects the timer. */
  public native void disconnect();

  /** Returns the time since the last update, in seconds. */
  public native double getDelta();

  /** Returns the total elapsed time, in seconds. */
  public native double getElapsed();

  /** Returns the current time scale. */
  public native double getTimescale();

  /** Sets the time scale. */
  public native Timer setTimescale(double timescale);

  /** Resets the timer. */
  public native Timer reset();

  /** Releases the timer's resources. */
  public native void dispose();

  /** Updates the timer and returns the delta. */
  public native double update(double timestamp);
}
