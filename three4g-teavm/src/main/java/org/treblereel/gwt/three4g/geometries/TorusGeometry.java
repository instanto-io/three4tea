package org.treblereel.gwt.three4g.geometries;

import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferGeometry;

/**
 * This is the BufferGeometry port of TorusGeometry.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 5/3/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class TorusGeometry extends BufferGeometry<TorusGeometry> {

  /** The constructor parameters used to generate this geometry. */
  public org.treblereel.gwt.three4g.core.PropertyHolder parameters;

  public TorusGeometry() {}

  /**
   * @param radius - Radius of the torus, from the center of the torus to the center of the tube.
   *     Default is 1.
   */
  public TorusGeometry(double radius) {}

  /**
   * @param radius - Radius of the torus, from the center of the torus to the center of the tube.
   *     Default is 1.
   * @param tube — Radius of the tube. Default is 0.4.
   */
  public TorusGeometry(double radius, double tube) {}

  /**
   * @param radius - Radius of the torus, from the center of the torus to the center of the tube.
   *     Default is 1.
   * @param tube — Radius of the tube. Default is 0.4.
   * @param radialSegments — Default is 8
   */
  public TorusGeometry(double radius, double tube, int radialSegments) {}

  /**
   * @param radius - Radius of the torus, from the center of the torus to the center of the tube.
   *     Default is 1.
   * @param tube — Radius of the tube. Default is 0.4.
   * @param radialSegments — Default is 8
   * @param tubularSegments — Default is 6.
   */
  public TorusGeometry(double radius, double tube, int radialSegments, int tubularSegments) {}

  /**
   * @param radius - Radius of the torus, from the center of the torus to the center of the tube.
   *     Default is 1.
   * @param tube — Radius of the tube. Default is 0.4.
   * @param radialSegments — Default is 8
   * @param tubularSegments — Default is 6.
   * @param arc — Central angle. Default is Math.PI * 2.
   */
  public TorusGeometry(
      double radius, double tube, int radialSegments, int tubularSegments, double arc) {}
}
