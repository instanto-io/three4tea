package org.treblereel.gwt.three4g.helpers;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import jsinterop.base.JsPropertyMap;
import org.treblereel.gwt.three4g.cameras.Camera;
import org.treblereel.gwt.three4g.math.Matrix4;
import org.treblereel.gwt.three4g.objects.LineSegments;

/**
 * This helps with visualizing what a camera contains in its frustum. It visualizes the frustum of a
 * camera using a LineSegments.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 3/19/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class CameraHelper extends LineSegments {

  /** The camera being visualized. */
  public Camera camera;

  /**
   * The helper's named points, such as {@code "n1"} for a near-plane corner, each mapped to the
   * indices of the vertices drawn there.
   */
  public JsPropertyMap<int[]> pointMap;

  /** The camera's world matrix, shared with the camera rather than copied. */
  public Matrix4 matrix;

  /**
   * See Object3D.matrixAutoUpdate. Set to false here as the helper is using the camera's
   * matrixWorld.
   */
  public boolean matrixAutoUpdate;

  /**
   * This create a new CameraHelper for the specified camera.
   *
   * @param camera -- The camera to visualize.
   */
  @JsConstructor
  public CameraHelper(Camera camera) {}

  /** Updates the helper based on the projectionMatrix of the camera. */
  public native void update();
}
