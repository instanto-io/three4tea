package org.treblereel.gwt.three4g.materials;

import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.materials.parameters.MeshPhysicalMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.math.Vector2;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * An extension of the MeshStandardMaterial that allows for greater control over reflectivity.
 *
 * <p>Note that for best results you should always specify an environment map when using this
 * material.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 5/3/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class MeshPhysicalMaterial extends MeshStandardMaterial {

  /** Anisotropy strength, from 0.0 to 1.0. Default is 0.0. */
  public double anisotropy;

  /** The rotation of the anisotropy in radians. Default is 0. */
  public double anisotropyRotation;

  /** The anisotropy map. Default is null. */
  public Texture anisotropyMap;

  /** ClearCoat level, from 0.0 to 1.0. Default is 0.0. */
  public double clearcoat;

  /** The clearcoat map. Default is null. */
  public Texture clearcoatMap;

  /** The clearcoat normal map. Default is null. */
  public Texture clearcoatNormalMap;

  /** The scale of the clearcoat normal map. */
  public Vector2 clearcoatNormalScale;

  /** The clearcoat roughness map. Default is null. */
  public Texture clearcoatRoughnessMap;

  /** Dispersion strength. Default is 0. */
  public double dispersion;

  /** Index of refraction, from 1.0 to 2.333. Default is 1.5. */
  public double ior;

  /** Iridescence strength, from 0.0 to 1.0. Default is 0.0. */
  public double iridescence;

  /** The iridescence map. Default is null. */
  public Texture iridescenceMap;

  /** The index of refraction for iridescence. Default is 1.3. */
  public double iridescenceIOR;

  /** The minimum and maximum thickness for iridescence, in nanometres. */
  public int[] iridescenceThicknessRange;

  /** The iridescence thickness map. Default is null. */
  public Texture iridescenceThicknessMap;

  /** Sheen strength, from 0.0 to 1.0. Default is 0.0. */
  public double sheen;

  /** The sheen colour. */
  public Color sheenColor;

  /** The sheen colour map. Default is null. */
  public Texture sheenColorMap;

  /** The sheen roughness. Default is 1.0. */
  public double sheenRoughness;

  /** The sheen roughness map. Default is null. */
  public Texture sheenRoughnessMap;

  /** Transmission strength, from 0.0 to 1.0. Default is 0.0. */
  public double transmission;

  /** The transmission map. Default is null. */
  public Texture transmissionMap;

  /** The thickness of the material, for transmission. Default is 0. */
  public double thickness;

  /** The thickness map. Default is null. */
  public Texture thicknessMap;

  /** The distance at which the attenuation colour is reached. */
  public double attenuationDistance;

  /** The colour the material attenuates towards. */
  public Color attenuationColor;

  /** Specular intensity. Default is 1.0. */
  public double specularIntensity;

  /** The specular intensity map. Default is null. */
  public Texture specularIntensityMap;

  /** Specular colour. */
  public Color specularColor;

  /** The specular colour map. Default is null. */
  public Texture specularColorMap;

  /** How rough the clearCoat appears, from 0.0 to 1.0. Default is 0.0. */
  public double clearcoatRoughness;

  /**
   * Used to check whether this or derived classes are mesh physical materials. Default is true. You
   * should not change this, as it used internally for optimisation.
   */
  public boolean isMeshPhysicalMaterial;

  /**
   * An object of the form: { 'PHYSICAL': '' }; This is used by the WebGLRenderer for selecting
   * shaders.
   */
  public Object defines;

  /**
   * Degree of reflectivity, from 0.0 to 1.0. Default is 0.5. This models the reflectivity of
   * non-metallic materials. It has no effect when metalness is 1.0
   */
  public double reflectivity;

  public MeshPhysicalMaterial() {}

  /**
   * @param parameters - (optional) an object with one or more properties defining the material's
   *     appearance. Any property of the material (including any property inherited from Material
   *     and MeshStandardMaterial) can be passed in here.
   *     <p>The exception is the property color, which can be passed in as a hexadecimal string and
   *     is 0xffffff (white) by default. Color.set( color ) is called internally.
   */
  public MeshPhysicalMaterial(MeshPhysicalMaterialParameters parameters) {}
}
