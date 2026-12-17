package org.treblereel.gwt.three4g.geometries;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferGeometry;

/**
 * This is the BufferGeometry port of CircleGeometry.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 5/2/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class CircleGeometry extends BufferGeometry<CircleGeometry> {

  /** The constructor parameters used to generate this geometry. */
  public org.treblereel.gwt.three4g.core.PropertyHolder parameters;

  /**
   * @param radius — Radius of the circle, default = 1.
   * @param segments — Number of segments (triangles), minimum = 3, default = 8.
   */
  @JsConstructor
  public CircleGeometry(double radius, double segments) {}

  /**
   * @param radius — Radius of the circle, default = 1.
   * @param segments — Number of segments (triangles), minimum = 3, default = 8.
   * @param thetaStart — Start angle for first segment, default = 0 (three o'clock position).
   */
  @JsConstructor
  public CircleGeometry(double radius, double segments, double thetaStart) {}

  /**
   * @param radius — Radius of the circle, default = 1.
   * @param segments — Number of segments (triangles), minimum = 3, default = 8.
   * @param thetaStart — Start angle for first segment, default = 0 (three o'clock position).
   * @param thetaLength — The central angle, often called theta, of the circular sector. The default
   *     is 2*Pi, which makes for a complete circle.
   */
  @JsConstructor
  public CircleGeometry(double radius, double segments, double thetaStart, double thetaLength) {}
}
