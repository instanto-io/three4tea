package org.treblereel.gwt.three4g.extras.core;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.math.Vector2;

/**
 * A 2D path representation. The class provides methods for creating paths and contours of 2D shapes
 * similar to the 2D Canvas API.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 4/27/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class Path extends CurvePath {

  /** The point the next drawing command starts from. */
  public Vector2 currentPoint;

  @JsConstructor
  public Path() {}

  @JsConstructor
  public Path(Vector2[] points) {}

  /**
   * Adds an absolutely positioned EllipseCurve to the path.
   *
   * @param x -- The absolute center of the arc.
   * @param y -- The absolute center of the arc.
   * @param radius -- The radius of the arc.
   * @param startAngle -- The start angle in radians.
   * @param endAngle -- The end angle in radians.
   * @param clockwise -- Sweep the arc clockwise. Defaults to false.
   */
  public native void absarc(
      double x, double y, double radius, double startAngle, double endAngle, boolean clockwise);

  /**
   * Adds an absolutely positioned EllipseCurve to the path.
   *
   * @param x -- The absolute center of the ellipse.
   * @param y -- The absolute center of the ellipse.
   * @param xRadius -- The radius of the ellipse in the x axis.
   * @param yRadius -- The radius of the ellipse in the y axis.
   * @param startAngle -- The start angle in radians.
   * @param endAngle -- The end angle in radians.
   * @param clockwise -- Sweep the ellipse clockwise. Defaults to false.
   */
  public native void absellipse(
      double x,
      double y,
      double xRadius,
      double yRadius,
      double startAngle,
      double endAngle,
      boolean clockwise);

  /**
   * Adds an absolutely positioned EllipseCurve to the path.
   *
   * @param x -- The absolute center of the ellipse.
   * @param y -- The absolute center of the ellipse.
   * @param xRadius -- The radius of the ellipse in the x axis.
   * @param yRadius -- The radius of the ellipse in the y axis.
   * @param startAngle -- The start angle in radians.
   * @param endAngle -- The end angle in radians.
   * @param clockwise -- Sweep the ellipse clockwise. Defaults to false.
   * @param rotation -- The rotation angle of the ellipse in radians, counterclockwise from the
   *     positive X axis.
   */
  public native void absellipse(
      double x,
      double y,
      double xRadius,
      double yRadius,
      double startAngle,
      double endAngle,
      boolean clockwise,
      double rotation);

  /**
   * Adds an EllipseCurve to the path, positioned relative to .currentPoint.
   *
   * @param x -- The center of the arc offset from the last call.
   * @param y -- The center of the arc offset from the last call.
   * @param radius -- The radius of the arc.
   * @param startAngle -- The start angle in radians.
   * @param endAngle -- The end angle in radians.
   * @param clockwise -- Sweep the arc clockwise. Defaults to false.
   */
  public native void arc(
      double x, double y, double radius, double startAngle, double endAngle, boolean clockwise);

  /**
   * This creates a bezier curve from .currentPoint with (cp1X, cp1Y) and (cp2X, cp2Y) as control
   * points and updates .currentPoint to x and y.
   *
   * @param cp1X as double value
   * @param cp1Y as double value
   * @param cp2X as double value
   * @param cp2Y as double value
   * @param x as double value
   * @param y as double value
   */
  public native void bezierCurveTo(
      double cp1X, double cp1Y, double cp2X, double cp2Y, double x, double y);

  /**
   * @param x -- The center of the ellipse offset from the last call.
   * @param y -- The center of the ellipse offset from the last call.
   * @param xRadius -- The radius of the ellipse in the x axis.
   * @param yRadius -- The radius of the ellipse in the y axis.
   * @param startAngle -- The start angle in radians.
   * @param endAngle -- The end angle in radians.
   * @param clockwise -- Sweep the ellipse clockwise. Defaults to false.
   */
  public native void ellipse(
      double x,
      double y,
      double xRadius,
      double yRadius,
      double startAngle,
      double endAngle,
      boolean clockwise);

  /**
   * @param x -- The center of the ellipse offset from the last call.
   * @param y -- The center of the ellipse offset from the last call.
   * @param xRadius -- The radius of the ellipse in the x axis.
   * @param yRadius -- The radius of the ellipse in the y axis.
   * @param startAngle -- The start angle in radians.
   * @param endAngle -- The end angle in radians.
   * @param clockwise -- Sweep the ellipse clockwise. Defaults to false.
   * @param rotation -- The rotation angle of the ellipse in radians, counterclockwise from the
   *     positive X axis.
   */
  public native void ellipse(
      double x,
      double y,
      double xRadius,
      double yRadius,
      double startAngle,
      double endAngle,
      boolean clockwise,
      double rotation);

  /**
   * connects a LineCurve from .currentPoint to x, y onto the path.
   *
   * @param x as double value
   * @param y as double value
   */
  public native void lineTo(double x, double y);

  /**
   * Move the .currentPoint to x, y.
   *
   * @param x as double value
   * @param y as double value
   */
  public native void moveTo(double x, double y);

  /**
   * Creates a quadratic curve from .currentPoint with cpX and cpY as control point and updates
   * .currentPoint to x and y.
   *
   * @param cpX as double value
   * @param cpY as double value
   * @param x as double value
   * @param y as double value
   */
  public native void quadraticCurveTo(double cpX, double cpY, double x, double y);

  /**
   * Points are added to the curves array as LineCurves.
   *
   * @param points -- array of Vector2s.
   */
  public native void setFromPoints(Vector2[] points);

  /**
   * Connects a new SplineCurve onto the path.
   *
   * @param points - An array of Vector2s
   */
  public native void splineThru(Vector2[] points);
}
