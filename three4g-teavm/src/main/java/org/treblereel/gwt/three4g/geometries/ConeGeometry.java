package org.treblereel.gwt.three4g.geometries;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferGeometry;

/**
 * This is the BufferGeometry port of ConeGeometry.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 5/2/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class ConeGeometry extends BufferGeometry<ConeGeometry> {

  /** The constructor parameters used to generate this geometry. */
  public org.treblereel.gwt.three4g.core.PropertyHolder parameters;

  /**
   * @param radius — Radius of the cone base. Default is 1.
   * @param height — Height of the cone. Default is 1.
   * @param radialSegments — Number of segmented faces around the circumference of the cone. Default
   *     is 8
   */
  @JsConstructor
  public ConeGeometry(double radius, double height, int radialSegments) {}

  /**
   * @param radius — Radius of the cone base. Default is 1.
   * @param height — Height of the cone. Default is 1.
   * @param radialSegments — Number of segmented faces around the circumference of the cone. Default
   *     is 8
   * @param heightSegments — Number of rows of faces along the height of the cone. Default is 1.
   */
  @JsConstructor
  public ConeGeometry(double radius, double height, int radialSegments, int heightSegments) {}

  /**
   * @param radius — Radius of the cone base. Default is 1.
   * @param height — Height of the cone. Default is 1.
   * @param radialSegments — Number of segmented faces around the circumference of the cone. Default
   *     is 8
   * @param heightSegments — Number of rows of faces along the height of the cone. Default is 1.
   * @param openEnded — A Boolean indicating whether the base of the cone is open or capped. Default
   *     is false, meaning capped.
   */
  @JsConstructor
  public ConeGeometry(
      double radius, double height, int radialSegments, int heightSegments, boolean openEnded) {}

  /**
   * @param radius — Radius of the cone base. Default is 1.
   * @param height — Height of the cone. Default is 1.
   * @param radialSegments — Number of segmented faces around the circumference of the cone. Default
   *     is 8
   * @param heightSegments — Number of rows of faces along the height of the cone. Default is 1.
   * @param openEnded — A Boolean indicating whether the base of the cone is open or capped. Default
   *     is false, meaning capped.
   * @param thetaStart — Start angle for first segment, default = 0 (three o'clock position).
   */
  @JsConstructor
  public ConeGeometry(
      double radius,
      double height,
      int radialSegments,
      int heightSegments,
      boolean openEnded,
      double thetaStart) {}

  /**
   * @param radius — Radius of the cone base. Default is 1.
   * @param height — Height of the cone. Default is 1.
   * @param radialSegments — Number of segmented faces around the circumference of the cone. Default
   *     is 8
   * @param heightSegments — Number of rows of faces along the height of the cone. Default is 1.
   * @param openEnded — A Boolean indicating whether the base of the cone is open or capped. Default
   *     is false, meaning capped.
   * @param thetaStart — Start angle for first segment, default = 0 (three o'clock position).
   * @param thetaLength — The central angle, often called theta, of the circular sector. The default
   *     is 2*Pi, which makes for a complete cone.
   */
  @JsConstructor
  public ConeGeometry(
      double radius,
      double height,
      int radialSegments,
      int heightSegments,
      boolean openEnded,
      double thetaStart,
      double thetaLength) {}
}
