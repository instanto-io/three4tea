/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.extras.controls;

import elemental2.dom.HTMLElement;
import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.Object3D;
import org.treblereel.gwt.three4g.core.events.EventDispatcher;

/**
 * The base of three.js's controls (since r170): an object, usually a camera, moved in response to
 * input on a DOM element. Addons such as OrbitControls extend it.
 */
@JsType(isNative = true, namespace = "THREE")
public class Controls extends EventDispatcher {

  /** The object the controls move. */
  public Object3D object;

  /** The element the controls listen to, or null before {@link #connect}. */
  public HTMLElement domElement;

  /** Whether the controls respond to input. Default is true. */
  public boolean enabled;

  /** The controls' interaction state, such as "rotate" or "pan". */
  public String state;

  /** The key codes the controls respond to. */
  public ControlKeys keys;

  /** What each mouse button does. */
  public MouseButtons mouseButtons;

  /** What one and two touches do. */
  public Touches touches;

  /** For subclasses: Java requires a superclass constructor, though none runs for native types. */
  protected Controls() {}

  @JsConstructor
  public Controls(Object3D object) {}

  @JsConstructor
  public Controls(Object3D object, HTMLElement domElement) {}

  /** Starts listening to {@code element}. */
  public native void connect(HTMLElement element);

  /** Stops listening to the element. */
  public native void disconnect();

  /** Stops listening and releases what the controls hold. */
  public native void dispose();

  /** Applies the input since the last call; call it in the animation loop. */
  public native void update();

  /**
   * Applies the input since the last call.
   *
   * @param delta seconds since the last call, for controls that move over time
   */
  public native void update(double delta);
}
