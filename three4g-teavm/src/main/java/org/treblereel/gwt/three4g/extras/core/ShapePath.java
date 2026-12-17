package org.treblereel.gwt.three4g.extras.core;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.math.Vector2;

/**
 * This class is used to convert a series of shapes to an array of Paths, for example an SVG shape
 * to a path (see the example below). It is used internally by Font to convert a font in JSON format
 * to a series of paths.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 4/27/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class ShapePath {

  /** The colour used by the last path. */
  public org.treblereel.gwt.three4g.math.Color color;

  /** Array of Paths. */
  public Path[] subPaths;

  /** The current Path that is being generated. */
  public Path[] currentPath;

  @JsConstructor
  public ShapePath() {}

  /**
   * Starts a new Path and calls Path.moveTo( x, y ) on that Path. Also points currentPath to that
   * Path.
   *
   * @param x value of double
   * @param y value of double
   */
  public native void moveTo(double x, double y);

  /**
   * This creates a line from the currentPath's offset to X and Y and updates the offset to X and Y.
   *
   * @param x value of double
   * @param y value of double
   */
  public native void lineTo(double x, double y);

  /**
   * This creates a quadratic curve from the currentPath's offset to x and y with cpX and cpY as
   * control point and updates the currentPath's offset to x and y.
   *
   * @param cpX value of double
   * @param cpY value of double
   * @param x value of double
   * @param y value of double
   */
  public native void quadraticCurveTo(double cpX, double cpY, double x, double y);

  /**
   * This creates a bezier curve from the currentPath's offset to x and y with cp1X, cp1Y and cp1X,
   * cp1Y as control points and updates the currentPath's offset to x and y.
   *
   * @param cp1X value of double
   * @param cp1Y value of double
   * @param cp2X value of double
   * @param cp2Y value of double
   * @param x value of double
   * @param y value of double
   */
  public native void bezierCurveTo(
      double cp1X, double cp1Y, double cp2X, double cp2Y, double x, double y);

  /**
   * Connects a new SplineCurve onto the currentPath.
   *
   * @param points - An array of Vector2s
   */
  public native void splineThru(Vector2 points);

  /**
   * Converts the subPaths array into an array of Shapes. By default solid shapes are defined
   * clockwise (CW) and holes are defined counterclockwise (CCW). If isCCW is set to true, then
   * those are flipped. If the parameter noHoles is set to true then all paths are set as solid
   * shapes and isCCW is ignored.
   *
   * @param isCCW -- Changes how solids and holes are generated
   * @param noHoles -- Whether or not to generate holes
   * @return array of Shapes
   */
  public native Shape[] toShapes(boolean isCCW, boolean noHoles);
}
