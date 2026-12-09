package org.treblereel.gwt.three4g.geometries;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferGeometry;

/**
 * This is the BufferGeometry port of CylinderGeometry.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 3/21/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class CylinderGeometry extends BufferGeometry<CylinderGeometry> {

  /** The constructor parameters used to generate this geometry. */
  public org.treblereel.gwt.three4g.core.PropertyHolder parameters;

  /**
   * @param radiusTop — Radius of the cylinder at the top. Default is 1.
   * @param radiusBottom — Radius of the cylinder at the bottom. Default is 1.
   * @param height — Height of the cylinder. Default is 1.
   * @param radialSegments — Number of segmented faces around the circumference of the cylinder.
   *     Default is 8
   */
  @JsConstructor
  public CylinderGeometry(
      double radiusTop, double radiusBottom, double height, int radialSegments) {}

  /**
   * @param radiusTop — Radius of the cylinder at the top. Default is 1.
   * @param radiusBottom — Radius of the cylinder at the bottom. Default is 1.
   * @param height — Height of the cylinder. Default is 1.
   * @param radialSegments — Number of segmented faces around the circumference of the cylinder.
   *     Default is 8
   * @param heightSegments — Number of rows of faces along the height of the cylinder. Default is 1.
   */
  public CylinderGeometry(
      double radiusTop,
      double radiusBottom,
      double height,
      int radialSegments,
      int heightSegments) {}

  /**
   * @param radiusTop — Radius of the cylinder at the top. Default is 1.
   * @param radiusBottom — Radius of the cylinder at the bottom. Default is 1.
   * @param height — Height of the cylinder. Default is 1.
   * @param radialSegments — Number of segmented faces around the circumference of the cylinder.
   *     Default is 8
   * @param heightSegments — Number of rows of faces along the height of the cylinder. Default is 1.
   * @param openEnded — A Boolean indicating whether the ends of the cylinder are open or capped.
   *     Default is false, meaning capped.
   */
  public CylinderGeometry(
      double radiusTop,
      double radiusBottom,
      double height,
      int radialSegments,
      int heightSegments,
      boolean openEnded) {}

  /**
   * @param radiusTop — Radius of the cylinder at the top. Default is 1.
   * @param radiusBottom — Radius of the cylinder at the bottom. Default is 1.
   * @param height — Height of the cylinder. Default is 1.
   * @param radialSegments — Number of segmented faces around the circumference of the cylinder.
   *     Default is 8
   * @param heightSegments — Number of rows of faces along the height of the cylinder. Default is 1.
   * @param openEnded — A Boolean indicating whether the ends of the cylinder are open or capped.
   *     Default is false, meaning capped.
   * @param thetaStart — Start angle for first segment, default = 0 (three o'clock position).
   */
  public CylinderGeometry(
      double radiusTop,
      double radiusBottom,
      double height,
      int radialSegments,
      int heightSegments,
      boolean openEnded,
      double thetaStart) {}

  /**
   * @param radiusTop — Radius of the cylinder at the top. Default is 1.
   * @param radiusBottom — Radius of the cylinder at the bottom. Default is 1.
   * @param height — Height of the cylinder. Default is 1.
   * @param radialSegments — Number of segmented faces around the circumference of the cylinder.
   *     Default is 8
   * @param heightSegments — Number of rows of faces along the height of the cylinder. Default is 1.
   * @param openEnded — A Boolean indicating whether the ends of the cylinder are open or capped.
   *     Default is false, meaning capped.
   * @param thetaStart — Start angle for first segment, default = 0 (three o'clock position).
   * @param thetaLength — The central angle, often called theta, of the circular sector. The default
   *     is 2*Pi, which makes for a complete cylinder.
   */
  @JsConstructor
  public CylinderGeometry(
      double radiusTop,
      double radiusBottom,
      double height,
      int radialSegments,
      int heightSegments,
      boolean openEnded,
      double thetaStart,
      double thetaLength) {}
}
