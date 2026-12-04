/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.core;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.events.EventDispatcher;

/** A group of uniforms uploaded together. */
@JsType(isNative = true, namespace = "THREE")
public class UniformsGroup extends EventDispatcher {

  public boolean isUniformsGroup;

  public String name;

  public int usage;

  public Uniform[] uniforms;

  @JsConstructor
  public UniformsGroup() {}

  /** Adds a uniform to the group. */
  public native UniformsGroup add(Uniform uniform);

  /** Removes a uniform from the group. */
  public native UniformsGroup remove(Uniform uniform);

  /** Sets the group name. */
  public native UniformsGroup setName(String name);

  /** Sets the GPU usage hint. */
  public native UniformsGroup setUsage(int usage);

  /** Releases the group's resources. */
  public native void dispose();

  /** Copies another group into this one. */
  public native UniformsGroup copy(UniformsGroup source);

  /** Returns a copy of this group. */
  public native UniformsGroup clone();
}
