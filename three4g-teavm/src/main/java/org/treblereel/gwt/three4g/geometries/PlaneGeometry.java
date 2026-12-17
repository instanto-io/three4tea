package org.treblereel.gwt.three4g.geometries;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferGeometry;

/**
 * @author Dmitrii Tikhomirov Created by treblereel on 3/12/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class PlaneGeometry extends BufferGeometry<PlaneGeometry> {

  /** The constructor parameters used to generate this geometry. */
  public org.treblereel.gwt.three4g.core.PropertyHolder parameters;

  // — Width along the X axis. Default is 1.
  // — Height along the Y axis. Default is 1.
  // — Default is 1.
  // — Default is 1.

  /**
   * @param width — Width along the X axis. Default is 1.
   * @param height — Height along the Y axis. Default is 1.
   */
  @JsConstructor
  public PlaneGeometry(double width, double height) {}

  /**
   * @param width — Width along the X axis. Default is 1.
   * @param height — Height along the Y axis. Default is 1.
   * @param widthSegments — Default is 1.
   */
  @JsConstructor
  public PlaneGeometry(double width, double height, int widthSegments) {}

  /**
   * @param width — Width along the X axis. Default is 1.
   * @param height — Height along the Y axis. Default is 1.
   * @param widthSegments — Default is 1.
   * @param heightSegments — Default is 1.
   */
  @JsConstructor
  public PlaneGeometry(double width, double height, int widthSegments, int heightSegments) {}
}
