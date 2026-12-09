package org.treblereel.gwt.three4g.geometries;

import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferGeometry;

/**
 * This is the BufferGeometry port of TorusKnotGeometry.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 5/3/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class TorusKnotGeometry extends BufferGeometry<TorusKnotGeometry> {

  /** The constructor parameters used to generate this geometry. */
  public org.treblereel.gwt.three4g.core.PropertyHolder parameters;

  public TorusKnotGeometry() {}

  /**
   * @param radius - Radius of the torus. Default is 1.
   */
  public TorusKnotGeometry(double radius) {}

  /**
   * @param radius - Radius of the torus. Default is 1.
   * @param tube — Radius of the tube. Default is 0.4.
   */
  public TorusKnotGeometry(double radius, double tube) {}

  /**
   * @param radius - Radius of the torus. Default is 1.
   * @param tube — Radius of the tube. Default is 0.4.
   * @param tubularSegments — Default is 64.
   */
  public TorusKnotGeometry(double radius, double tube, int tubularSegments) {}

  /**
   * @param radius - Radius of the torus. Default is 1.
   * @param tube — Radius of the tube. Default is 0.4.
   * @param tubularSegments — Default is 64.
   * @param radialSegments — Default is 8.
   */
  public TorusKnotGeometry(double radius, double tube, int tubularSegments, int radialSegments) {}

  /**
   * @param radius - Radius of the torus. Default is 1.
   * @param tube — Radius of the tube. Default is 0.4.
   * @param tubularSegments — Default is 64.
   * @param radialSegments — Default is 8.
   * @param p — This value determines, how many times the geometry winds around its axis of
   *     rotational symmetry. Default is 2.
   */
  public TorusKnotGeometry(
      double radius, double tube, int tubularSegments, int radialSegments, int p) {}

  /**
   * @param radius - Radius of the torus. Default is 1.
   * @param tube — Radius of the tube. Default is 0.4.
   * @param tubularSegments — Default is 64.
   * @param radialSegments — Default is 8.
   * @param p — This value determines, how many times the geometry winds around its axis of
   *     rotational symmetry. Default is 2.
   * @param q — This value determines, how many times the geometry winds around a circle in the
   *     interior of the torus. Default is 3.
   */
  public TorusKnotGeometry(
      double radius, double tube, int tubularSegments, int radialSegments, int p, int q) {}
}
