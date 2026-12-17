package org.treblereel.gwt.three4g.materials;

import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.materials.parameters.MeshToonMaterialParameters;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.math.Vector2;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * A material with toon shading.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 5/3/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class MeshToonMaterial extends Material {

  /** Gradient map for the toon shading. Default is null. */
  public Texture gradientMap;

  public Texture map;
  public Texture lightMap;
  public double lightMapIntensity;
  public Texture aoMap;
  public double aoMapIntensity;
  public Color color;
  public Color emissive;
  public double emissiveIntensity;
  public Texture emissiveMap;
  public Texture bumpMap;
  public double bumpScale;
  public Texture normalMap;
  public int normalMapType;
  public Vector2 normalScale;
  public Texture displacementMap;
  public double displacementScale;
  public double displacementBias;
  public Texture alphaMap;

  /**
   * Used to check whether this or derived classes are mesh toon materials. Default is true.
   *
   * <p>You should not change this, as it used internally for optimisation.
   */
  public boolean isMeshToonMaterial;

  /**
   * An object of the form: { 'TOON': '' }; This is used by the WebGLRenderer for selecting shaders.
   */
  public Object defines;

  public MeshToonMaterial() {}

  /**
   * @param parameters - (optional) an object with one or more properties defining the material's
   *     appearance. Any property of the material (including any property inherited from Material
   *     and MeshStandardMaterial) can be passed in here.
   *     <p>The exception is the property color, which can be passed in as a hexadecimal string and
   *     is 0xffffff (white) by default. Color.set( color ) is called internally.
   */
  public MeshToonMaterial(MeshToonMaterialParameters parameters) {}
}
