package org.treblereel.gwt.three4g.geometries;

import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferGeometry;
import org.treblereel.gwt.three4g.math.Vector2;

/**
 * This is the BufferGeometry port of LatheGeometry.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 5/3/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class LatheGeometry extends BufferGeometry<LatheGeometry> {

  /** The constructor parameters used to generate this geometry. */
  public org.treblereel.gwt.three4g.core.PropertyHolder parameters;

  /**
   * @param points — Array of Vector2s. The x-coordinate of each point must be greater than zero.
   */
  public LatheGeometry(Vector2[] points) {}

  /**
   * @param points — Array of Vector2s. The x-coordinate of each point must be greater than zero.
   * @param segments — the number of circumference segments to generate. Default is 12.
   */
  public LatheGeometry(Vector2[] points, int segments) {}

  /**
   * @param points — Array of Vector2s. The x-coordinate of each point must be greater than zero.
   * @param segments — the number of circumference segments to generate. Default is 12.
   * @param phiStart — the starting angle in radians. Default is 0.
   */
  public LatheGeometry(Vector2[] points, int segments, double phiStart) {}

  /**
   * @param points — Array of Vector2s. The x-coordinate of each point must be greater than zero.
   * @param segments — the number of circumference segments to generate. Default is 12.
   * @param phiStart — the starting angle in radians. Default is 0.
   * @param phiLength — the radian (0 to 2PI) range of the lathed section 2PI is a closed lathe,
   *     less than 2PI is a portion. Default is 2PI.
   */
  public LatheGeometry(Vector2[] points, int segments, double phiStart, double phiLength) {}
}
