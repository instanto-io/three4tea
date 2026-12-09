package org.treblereel.gwt.three4g.helpers;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.Object3D;
import org.treblereel.gwt.three4g.lights.HemisphereLight;
import org.treblereel.gwt.three4g.math.Matrix4;

/**
 * Creates a visual aid consisting of a spherical Mesh for a HemisphereLight.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 4/25/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class HemisphereLightHelper extends Object3D {

  /** Reference to the HemisphereLight being visualized. */
  public HemisphereLight light;

  /** Reference to the hemisphereLight's matrixWorld. */
  public Matrix4 matrix;

  /**
   * @param light -- The light being visualized.
   * @param sphereSize -- The size of the mesh used to visualize the light.
   */
  @JsConstructor
  public HemisphereLightHelper(HemisphereLight light, double sphereSize) {}

  /**
   * @param light -- The light being visualized.
   * @param sphereSize -- The size of the mesh used to visualize the light.
   * @param hex the helper's colour as {@code 0xRRGGBB}; without it the helper uses the light's
   *     colours
   */
  @JsConstructor
  public HemisphereLightHelper(HemisphereLight light, double sphereSize, int hex) {}

  /** Dispose of the hemisphereLightHelper. */
  public native void dispose();

  /** Updates the helper to match the position and direction of the .light. */
  public native void update();
}
