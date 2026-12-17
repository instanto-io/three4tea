package org.treblereel.gwt.three4g.materials;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.materials.parameters.PointsMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * The default material used by Points.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 3/19/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class PointsMaterial extends Material {

  /** Color of the material, by default set to white (0xffffff). */
  public Color color;

  /**
   * Used to check whether this or derived classes are points materials. Default is true.
   *
   * <p>You should not change this, as it used internally for optimisation.
   */
  public boolean isPointsMaterial;

  /** Sets the color of the points using data from a Texture. */
  public Texture map;

  /** The alpha map. Default is null. */
  public Texture alphaMap;

  /** Sets the size of the points. Default is 1.0. */
  public double size;

  /**
   * Specify whether points' size is attenuated by the camera depth. (Perspective camera only.)
   * Default is true.
   */
  public boolean sizeAttenuation;

  @JsConstructor
  public PointsMaterial() {}

  @JsConstructor
  public PointsMaterial(PointsMaterialParameters params) {}

  /**
   * Sets the colour from a hex value such as {@code 0x2da6d7}, keeping the same {@link Color}
   * object.
   *
   * @param color the colour as {@code 0xRRGGBB}
   * @return this material
   */
  @JsOverlay
  public final PointsMaterial setColor(int color) {
    this.color.setHex(color);
    return this;
  }

  /**
   * Copies {@code color} into this material's colour, so later changes to {@code color} do not
   * affect the material.
   *
   * @param color the colour to copy
   * @return this material
   */
  @JsOverlay
  public final PointsMaterial setColor(Color color) {
    this.color.copy(color);
    return this;
  }
}
