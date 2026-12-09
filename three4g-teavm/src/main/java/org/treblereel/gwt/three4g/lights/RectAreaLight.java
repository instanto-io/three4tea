package org.treblereel.gwt.three4g.lights;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/**
 * RectAreaLight emits light uniformly across the face a rectangular plane. This light type can be
 * used to simulate light sources such as bright windows or strip lighting.
 *
 * <p>Important Notes:
 *
 * <p>There is no shadow support. Only MeshStandardMaterial and MeshPhysicalMaterial are supported.
 * You have to include RectAreaLightUniformsLib into your scene.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 4/25/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class RectAreaLight extends Light {

  /** Used to check whether this or derived classes are RectAreaLights. Default is true. */
  public boolean isRectAreaLight;

  /** The light width. Default is 10. */
  public double width;

  /** The light height. Default is 10. */
  public double height;

  /** The light power in lumens. */
  public double power;

  /**
   * Creates a new RectAreaLight. * @param intensity - the light's intensity, or brightness. Default
   * is 1.
   */
  @JsConstructor
  public RectAreaLight() {}

  /**
   * @param color - hexadecimal color of the light. Default is 0xffffff (white).
   */
  @JsConstructor
  public RectAreaLight(int color) {}

  /**
   * @param color - hexadecimal color of the light. Default is 0xffffff (white).
   * @param intensity - the light's intensity, or brightness. Default is 1.
   */
  @JsConstructor
  public RectAreaLight(int color, double intensity) {}

  /**
   * @param color - hexadecimal color of the light. Default is 0xffffff (white).
   * @param intensity - the light's intensity, or brightness. Default is 1.
   * @param width - width of the light. Default is 10.
   */
  @JsConstructor
  public RectAreaLight(int color, double intensity, double width) {}

  /**
   * @param color - hexadecimal color of the light. Default is 0xffffff (white).
   * @param intensity - the light's intensity, or brightness. Default is 1.
   * @param width - width of the light. Default is 10.
   * @param height - height of the light. Default is 10.
   */
  @JsConstructor
  public RectAreaLight(int color, double intensity, double width, double height) {}

  /**
   * Copies value of all the properties from the source to this RectAreaLight.
   *
   * @param source RectAreaLight
   * @return RectAreaLight
   */
  public native RectAreaLight copy(RectAreaLight source);
}
