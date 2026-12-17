/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.extensions.controls;

import elemental2.dom.HTMLElement;
import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsMethod;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.cameras.Camera;
import org.treblereel.gwt.three4g.extras.controls.Controls;
import org.treblereel.gwt.three4g.math.Vector3;

/**
 * Orbits a camera around a target: drag to rotate, wheel or pinch to zoom, right-drag or two
 * fingers to pan.
 *
 * <p>It is a three.js addon. Load it with ThreeResources, giving {@link #MODULE} among the addons;
 * its class then joins the global THREE.
 */
@JsType(isNative = true, namespace = "THREE")
public class OrbitControls extends Controls {

  /** The addon's module, relative to the three.js directory. */
  @JsOverlay public static final String MODULE = "examples/jsm/controls/OrbitControls.js";

  /** The point the camera orbits around and looks at. */
  public Vector3 target;

  /** The point zooming to the cursor moves towards. */
  public Vector3 cursor;

  /** How close the camera may come to the target. Default is 0. */
  public double minDistance;

  /** How far the camera may go from the target. Default is Infinity. */
  public double maxDistance;

  /** How far an orthographic camera may zoom out. Default is 0. */
  public double minZoom;

  /** How far an orthographic camera may zoom in. Default is Infinity. */
  public double maxZoom;

  /** How close the target may come to the cursor. Default is 0. */
  public double minTargetRadius;

  /** How far the target may move from the cursor. Default is Infinity. */
  public double maxTargetRadius;

  /** The lowest vertical angle, in radians. Default is 0. */
  public double minPolarAngle;

  /** The highest vertical angle, in radians. Default is Math.PI. */
  public double maxPolarAngle;

  /** The lowest horizontal angle, in radians. Default is -Infinity. */
  public double minAzimuthAngle;

  /** The highest horizontal angle, in radians. Default is Infinity. */
  public double maxAzimuthAngle;

  /** Whether movement eases out; update() must then be called every frame. Default is false. */
  public boolean enableDamping;

  /** How quickly eased movement settles. Default is 0.05. */
  public double dampingFactor;

  /** Whether zooming is enabled. Default is true. */
  public boolean enableZoom;

  /** How fast the camera zooms. Default is 1. */
  public double zoomSpeed;

  /** Whether rotating is enabled. Default is true. */
  public boolean enableRotate;

  /** How fast the camera rotates. Default is 1. */
  public double rotateSpeed;

  /** How fast the arrow keys rotate the camera. Default is 1. */
  public double keyRotateSpeed;

  /** Whether panning is enabled. Default is true. */
  public boolean enablePan;

  /** How fast the camera pans. Default is 1. */
  public double panSpeed;

  /** Whether panning moves in screen space rather than the plane under the camera. */
  public boolean screenSpacePanning;

  /** How far one arrow key press pans, in pixels. Default is 7. */
  public double keyPanSpeed;

  /** Whether zooming moves towards the cursor. Default is false. */
  public boolean zoomToCursor;

  /** Whether the camera turns around the target on its own; needs update() every frame. */
  public boolean autoRotate;

  /** How fast it turns on its own: 2 is one turn every 30 seconds at 60 frames a second. */
  public double autoRotateSpeed;

  /** The target saved by {@link #saveState}, which {@link #reset} returns to. */
  public Vector3 target0;

  /** The camera position saved by {@link #saveState}. */
  public Vector3 position0;

  /** The zoom saved by {@link #saveState}. */
  public double zoom0;

  @JsConstructor
  public OrbitControls(Camera camera) {}

  @JsConstructor
  public OrbitControls(Camera camera, HTMLElement domElement) {}

  /** The current vertical angle, in radians. */
  public native double getPolarAngle();

  /** The current horizontal angle, in radians. */
  public native double getAzimuthalAngle();

  /** The current distance from the camera to the target. */
  public native double getDistance();

  /** Lets the arrow keys pan, listening on {@code element}, typically the window. */
  public native void listenToKeyEvents(Object element);

  /** Stops the arrow keys panning. */
  public native void stopListenToKeyEvents();

  /** Saves the target, position and zoom for {@link #reset}. */
  public native void saveState();

  /** Returns to the state last saved. */
  public native void reset();

  /**
   * Applies the input since the last call, like {@link #update()}, and returns whether the camera
   * moved or zoomed. With damping enabled the camera keeps moving after the input ends; call this
   * every frame until it returns false.
   */
  @JsMethod(name = "update")
  public native boolean updateChanged();

  /**
   * As {@link #updateChanged()}, for controls that move over time.
   *
   * @param deltaTime seconds since the last call
   */
  @JsMethod(name = "update")
  public native boolean updateChanged(double deltaTime);
}
