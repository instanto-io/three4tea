package org.treblereel.gwt.three4g.cameras;

import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.math.Vector2;

/**
 * Camera that uses perspective projection.
 *
 * <p>This projection mode is designed to mimic the way the human eye sees. It is the most common
 * projection mode used for rendering a 3D scene.
 *
 * <p>See the base @see {@link Camera} class for common properties. Note that after making changes
 * to most of these poperties you will have to call .updateProjectionMatrix for the changes to take
 * effect.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 12/6/17.
 */
@JsType(isNative = true, namespace = "THREE")
public class PerspectiveCamera extends Camera {

  /**
   * Camera frustum aspect ratio, usually the canvas width / canvas height. Default is 1 (square
   * canvas).
   */
  public double aspect;

  /**
   * Camera frustum far plane. Default is 2000.
   *
   * <p>The valid range is between the current value of the near plane and infinity.
   */
  public double far;

  /**
   * Film size used for the larger axis. Default is 35 (millimeters). This parameter does not
   * influence the projection matrix unless .filmOffset is set to a nonzero value.
   */
  public double filmGauge;

  /** Horizontal off-center offset in the same unit as .filmGauge. Default is 0. */
  public double filmOffset;

  /**
   * Object distance used for stereoscopy and depth-of-field effects. This parameter does not
   * influence the projection matrix unless a StereoCamera is being used. Default is 10.
   */
  public double focus;

  /**
   * Camera frustum vertical field of view, from bottom to top of view, in degrees. Default is 50.
   */
  public double fov;

  /**
   * Used to test whether this or derived classes are PerspectiveCameras. Default is true.
   *
   * <p>This should not be changed as it is used internally by the renderer for optimisation.
   */
  public boolean isPerspectiveCamera;

  /**
   * Camera frustum near plane. Default is 0.1.
   *
   * <p>The valid range is greater than 0 and less than the current value of the far plane. Note
   * that, unlike for the OrthographicCamera, 0 is not a valid value for a PerspectiveCamera's near
   * plane.
   */
  public double near;

  /**
   * Frustum window specification or null. This is set using the .setViewOffset method and cleared
   * using .clearViewOffset.
   */
  public Object view;

  /** Gets or sets the zoom factor of the camera. Default is 1. */
  public double zoom;

  public PerspectiveCamera() {}

  /**
   * @param fov — Camera frustum vertical field of view. Together these define the camera's viewing
   *     frustum.
   */
  public PerspectiveCamera(double fov) {}

  /**
   * @param fov — Camera frustum vertical field of view.
   * @param aspect — Camera frustum aspect ratio. Together these define the camera's viewing
   *     frustum.
   */
  public PerspectiveCamera(double fov, double aspect) {}

  /**
   * @param fov — Camera frustum vertical field of view.
   * @param aspect — Camera frustum aspect ratio.
   * @param near — Camera frustum near plane. Together these define the camera's viewing frustum.
   */
  public PerspectiveCamera(double fov, double aspect, double near) {}

  /**
   * @param fov — Camera frustum vertical field of view.
   * @param aspect — Camera frustum aspect ratio.
   * @param near — Camera frustum near plane.
   * @param far — Camera frustum far plane. Together these define the camera's viewing frustum.
   */
  public PerspectiveCamera(double fov, double aspect, double near, double far) {}

  /** Removes any offset set by the .setViewOffset method. */
  public native void clearViewOffset();

  /**
   * Returns the current vertical field of view angle in degrees considering .zoom.
   *
   * @return as double value
   */
  public native double getEffectiveFOV();

  /**
   * Returns the height of the image on the film. If .aspect is less than or equal to one (portrait
   * format), the result equals .filmGauge.
   *
   * @return as double value
   */
  public native double getFilmHeight();

  /**
   * Returns the width of the image on the film. If .aspect is greater than or equal to one
   * (landscape format), the result equals .filmGauge.
   *
   * @return as double value
   */
  public native double getFilmWidth();

  /**
   * Returns the focal length of the current .fov in respect to .filmGauge.
   *
   * @return as double value
   */
  public native double getFocalLength();

  /**
   * Sets the FOV by focal length in respect to the current .filmGauge.
   *
   * <p>
   *
   * @param focalLength By default, the focal length is specified for a 35mm (full frame) camera.
   */
  public native void setFocalLength(double focalLength);

  /**
   * Sets an offset in a larger frustum. This is useful for multi-window or
   * multi-monitor/multi-machine setups. For example, if you have 3x2 monitors and each monitor is
   * 1920x1080 and the monitors are in grid like this: +---+---+---+ | A | B | C | +---+---+---+ | D
   * | E | F | +---+---+---+
   *
   * <p>then for each monitor you would call it like this: var w = 1920; var h = 1080; var fullWidth
   * = w * 3; var fullHeight = h * 2;
   *
   * <p>// A camera.setViewOffset( fullWidth, fullHeight, w * 0, h * 0, w, h ); // B
   * camera.setViewOffset( fullWidth, fullHeight, w * 1, h * 0, w, h ); // C camera.setViewOffset(
   * fullWidth, fullHeight, w * 2, h * 0, w, h ); // D camera.setViewOffset( fullWidth, fullHeight,
   * w * 0, h * 1, w, h ); // E camera.setViewOffset( fullWidth, fullHeight, w * 1, h * 1, w, h );
   * // F camera.setViewOffset( fullWidth, fullHeight, w * 2, h * 1, w, h ); Note there is no reason
   * monitors have to be the same size or in a grid.
   *
   * @param fullWidth — full width of multiview setup
   * @param fullHeight — full height of multiview setup
   * @param x — horizontal offset of subcamera
   * @param y — vertical offset of subcamera
   * @param width — width of subcamera
   * @param height — height of subcamera
   */
  public native void setViewOffset(
      double fullWidth, double fullHeight, double x, double y, double width, double height);

  /** Updates the camera projection matrix. Must be called after any change of parameters. */
  public native void updateProjectionMatrix();

  /** Writes the view bounds at the supplied distance into two Vector2 targets. */
  public native void getViewBounds(double distance, Vector2 minTarget, Vector2 maxTarget);

  /** Writes the view size at the supplied distance into the target. */
  public native Vector2 getViewSize(double distance, Vector2 target);

  /**
   * Return camera data in JSON format.
   *
   * @return String
   */
  @Override
  public native String toJSON();
}
