package org.treblereel.gwt.three4g.materials.parameters;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.math.Vector2;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * @author Dmitrii Tikhomirov Created by treblereel on 5/3/18.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class MeshToonMaterialParameters extends MaterialParameters {

  /** Gradient map for the toon shading. Default is null. */
  public Texture gradientMap;

  public Color color;
  public Texture map;
  public Texture lightMap;
  public double lightMapIntensity;
  public Texture aoMap;
  public double aoMapIntensity;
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
   * An object of the form: { 'TOON': '' }; This is used by the WebGLRenderer for selecting shaders.
   */
  public Object defines;
}
