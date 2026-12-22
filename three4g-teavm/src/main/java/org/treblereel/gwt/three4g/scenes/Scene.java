package org.treblereel.gwt.three4g.scenes;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.Object3D;
import org.treblereel.gwt.three4g.materials.Material;
import org.treblereel.gwt.three4g.math.Euler;

/**
 * The root of everything to draw: add meshes, lights and cameras to a scene, then pass it to {@link
 * org.treblereel.gwt.three4g.renderers.WebGLRenderer#render}. It can also hold a background and
 * fog.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 12/5/17.
 */
@JsType(isNative = true, namespace = "THREE")
public class Scene extends Object3D {

  /**
   * A fog instance defining the type of fog that affects everything rendered in the scene. Default
   * is null.
   */
  public Fog fog;

  /**
   * If not null, it will force everything in the scene to be rendered with that material. Default
   * is null.
   */
  public Material overrideMaterial;

  /**
   * Used to check whether this or derived classes are Scene. Default is true.
   *
   * <p>You should not change this, as it used internally for optimisation.
   */
  public boolean isScene;

  /**
   * If not null, sets the background used when rendering the scene, and is always rendered first.
   * Can be set to a Color which sets the clear color, a Texture covering the canvas, or a
   * CubeTexture. Default is null.
   */
  public Object background;

  /** How much the background is blurred when used as an environment map. Default is 0. */
  public double backgroundBlurriness;

  /** How intense the background is when used as an environment map. Default is 1. */
  public double backgroundIntensity;

  /** The rotation of an equirectangular background. */
  public Euler backgroundRotation;

  /**
   * If not null, sets the environment map used when rendering the scene. Can be a Texture or a
   * CubeTexture. Default is null.
   */
  public Object environment;

  /** How intense the environment map is. Default is 1. */
  public double environmentIntensity;

  /** The rotation of an equirectangular environment map. */
  public Euler environmentRotation;

  @JsConstructor
  public Scene() {}

  /** Copies the scene's properties and, optionally, its children. */
  public native Scene copy(Scene scene, boolean recursive);

  /**
   * Return the scene data in JSON format.
   *
   * @return to JSON String
   */
  @Override
  public native String toJSON();

  /** Return the scene data in JSON format using the supplied metadata. */
  public native String toJSON(Object meta);
}
