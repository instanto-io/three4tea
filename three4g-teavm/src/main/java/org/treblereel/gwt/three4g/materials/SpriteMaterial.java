package org.treblereel.gwt.three4g.materials;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.materials.parameters.SpriteMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * @author Dmitrii Tikhomirov Created by treblereel on 4/30/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class SpriteMaterial extends Material {

  /**
   * Color of the material, by default set to white (0xffffff). The .map is mutiplied by the color.
   */
  public Color color;

  /** Whether or not this material affected by the scene's fog. Default is false */
  public boolean fog;

  public boolean isSpriteMaterial;

  /** The texture map. Default is null. */
  public Texture map;

  /** The alpha map. Default is null. */
  public Texture alphaMap;

  /** The rotation of the sprite in radians. Default is 0. */
  public double rotation;

  /**
   * Whether the size of the sprite is attenuated by the camera depth. (Perspective camera only.)
   * Default is true.
   */
  public boolean sizeAttenuation;

  @JsConstructor
  public SpriteMaterial() {}

  @JsConstructor
  public SpriteMaterial(SpriteMaterialParameters parameters) {}

  /**
   * Sets the colour from a hex value such as {@code 0x2da6d7}, keeping the same {@link Color}
   * object.
   *
   * @param color the colour as {@code 0xRRGGBB}
   * @return this material
   */
  @JsOverlay
  public final SpriteMaterial setColor(int color) {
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
  public final SpriteMaterial setColor(Color color) {
    this.color.copy(color);
    return this;
  }
}
