package org.treblereel.gwt.three4g.math;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import jsinterop.base.JsArrayLike;
import org.treblereel.gwt.three4g.core.BufferAttribute;
import org.treblereel.gwt.three4g.core.PropertyHolder;

/**
 * A colour as red, green and blue values from 0 to 1. Create one from a hex value such as {@code
 * 0x2da6d7}, a CSS colour string or separate components.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 2/28/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class Color extends PropertyHolder {

  /**
   * Used to check whether this or derived classes are Colors. Default is true. You should not
   * change this, as it used internally for optimisation.
   */
  public boolean isColor;

  /** Red channel value between 0 and 1. Default is 1. */
  public double r;

  /** Green channel value between 0 and 1. Default is 1. */
  public double g;

  /** Blue channel value between 0 and 1. Default is 1. */
  public double b;

  /** The named CSS colour table, keyed by lower-case colour name. */
  public static PropertyHolder NAMES;

  /**
   * r - (optional) If arguments g and b are defined, the red component of the color. If they are
   * not defined, it can be a hexadecimal triplet (recommended), a CSS-style string, or another
   * Color instance. g - (optional) If it is defined, the green component of the color. b -
   * (optional) If it is defined, the blue component of the color.
   *
   * <p>Note that standard method of specifying color in three.js is with a hexadecimal triplet, and
   * that method is used throughout the rest of the documentation.
   *
   * <p>When all arguments are defined then r is the red component, g is the green component and b
   * is the blue component of the color. When only r is defined: It can be a hexadecimal triplet
   * representing the color (recommended). It can be an another Color instance. It can be a
   * CSS-style string. For example: 'rgb(250, 0,0)' 'rgb(100%,0%,0%)' 'hsl(0, 100%, 50%)' '#ff0000'
   * '#f00' 'red'
   */
  @JsConstructor
  public Color() {}

  @JsConstructor
  public Color(double r) {}

  @JsConstructor
  public Color(String color) {}

  @JsConstructor
  public Color(double r, double g, double b) {}

  /** Multiplies this colour's RGB components by a Matrix3. */
  public native Color applyMatrix3(Matrix3 matrix3);

  /**
   * Adds the RGB values of color to the RGB values of this color.
   *
   * @param color Color
   * @return Color
   */
  public native Color add(Color color);

  /**
   * Sets this color's RGB values to the sum of the RGB values of color1 and color2.
   *
   * @param color1 Color1
   * @param color2 Color2
   * @return Color
   */
  public native Color addColors(Color color1, Color color2);

  /**
   * Adds s to the RGB values of this color.
   *
   * @param s double
   * @return Color
   */
  public native Color addScalar(double s);

  /**
   * Returns a new Color with the same r, g and b values as this one.
   *
   * @return Color
   */
  public native Color clone();

  /**
   * Copies the r, g and b parameters from color in to this color.
   *
   * @param color Color
   * @return Color
   */
  public native Color copy(Color color);

  /**
   * Converts this color from linear space to sRGB space.
   *
   * @return Color
   */
  public native Color convertLinearToSRGB();

  /**
   * Converts this color from sRGB space to linear space.
   *
   * @return Color
   */
  public native Color convertSRGBToLinear();

  /**
   * Copies the given color into this color, and then converts this color from linear space to sRGB
   * space.
   *
   * @param color — Color to copy.
   * @return Color
   */
  public native Color copyLinearToSRGB(Color color);

  /**
   * Copies the given color into this color, and then converts this color from sRGB space to linear
   * space.
   *
   * @param color — Color to copy.
   * @return Color
   */
  public native Color copySRGBToLinear(Color color);

  /**
   * Compares the RGB values of color with those of this object. Returns true if they are the same,
   * false otherwise.
   *
   * <p>This is three.js's own comparison. It does not override {@link Object#equals(Object)}, which
   * still compares identity, so call it with this type, not {@code Object}.
   *
   * @param color Colot to compare
   * @return boolean
   */
  public native boolean equals(Color color);

  /** Sets this colour from a buffer attribute's components. */
  public native Color fromBufferAttribute(BufferAttribute attribute, int index);

  /**
   * Sets this color's components based on an array formatted like [ r, g, b ].
   *
   * @param array - Array of floats in the form [ r, g, b ].
   * @return Color
   */
  public native Color fromArray(float[] array);

  /**
   * Sets this color's components based on an array formatted like [ r, g, b ].
   *
   * @param array - Array of floats in the form [ r, g, b ].
   * @param offset - An optional offset into the array.
   * @return Color
   */
  public native Color fromArray(float[] array, int offset);

  /**
   * Returns the hexadecimal value of this color
   *
   * @return int
   */
  public native int getHex();

  /**
   * Returns the hexadecimal value of this color as a string (for example, 'FFFFFF').
   *
   * @return int
   */
  public native String getHexString();

  /**
   * Writes this colour as hue, saturation and lightness, each from 0 to 1, into {@code target}.
   *
   * @param target the object to fill, for example {@code new HSL()}
   * @return {@code target}
   */
  public native HSL getHSL(HSL target);

  /** Writes this colour's linear RGB values into the supplied target object. */
  public native Object getRGB(Object target);

  /** Writes this colour's RGB values in the supplied colour space into the target object. */
  public native Object getRGB(Object target, String colorSpace);

  /**
   * Returns the value of this color as a CSS style string. Example: 'rgb(255,0,0)'.
   *
   * @return CSS style string
   */
  public native String getStyle();

  /**
   * Linearly interpolates this color's RGB values toward the RGB values of the passed argument. The
   * alpha argument can be thought of as the ratio between the two colors, where 0.0 is this color
   * and 1.0 is the first argument.
   *
   * @param color - color to converge on.
   * @param alpha - interpolation factor in the closed interval [0, 1].
   * @return Color
   */
  public native Color lerp(Color color, double alpha);

  /**
   * Linearly interpolates this color's HSL values toward the HSL values of the passed argument. It
   * differs from the classic .lerp by not interpolating straight from one color to the other, but
   * instead going through all the hues in between those two colors. The alpha argument can be
   * thought of as the ratio between the two colors, where 0.0 is this color and 1.0 is the first
   * argument.
   *
   * @param color - color to converge on.
   * @param alpha - interpolation factor in the closed interval [0, 1].
   * @return Color
   */
  public native Color lerpHSL(Color color, double alpha);

  /** Sets this colour to the interpolation of two colours. */
  public native Color lerpColors(Color color1, Color color2, double alpha);

  /**
   * Multiplies this color's RGB values by the given color's RGB values.
   *
   * @param color Color
   * @return Color
   */
  public native Color multiply(Color color);

  /**
   * Multiplies this color's RGB values by s.
   *
   * @param scalar Scalar
   * @return Color
   */
  public native Color multiplyScalar(double scalar);

  /**
   * Adds the given h, s, and l to this color's values. Internally, this converts the color's r, g
   * and b values to HSL, adds h, s, and l, and then converts the color back to RGB.
   *
   * @param h hue
   * @param s saturation
   * @param l lightness
   * @return Color
   */
  public native Color offsetHSL(double h, double s, double l);

  /**
   * Color, Hex or String
   *
   * <p>See the Constructor above for full details of what value can be. Delegates to .copy,
   * .setStyle, or .setHex depending on input type.
   *
   * @param value - Value to set this color to.
   * @return Color
   */
  public native Color set(Object value);

  /**
   * Sets this color from a hexadecimal value.
   *
   * @param hex — hexadecimal triplet format.
   * @return Color
   */
  public native Color setHex(int hex);

  /**
   * Sets color from HSL values.
   *
   * @param h hue
   * @param s saturation
   * @param l lightness
   * @return Color
   */
  public native Color setHSL(double h, double s, double l);

  /**
   * Sets this color from RGB values.
   *
   * @param r — Red channel value between 0.0 and 1.0.
   * @param g — Green channel value between 0.0 and 1.0.
   * @param b — Blue channel value between 0.0 and 1.0.
   * @return Color
   */
  public native Color setRGB(double r, double g, double b);

  /** Sets this colour from a named CSS colour. */
  public native Color setColorName(String style);

  /** Sets this colour from a named CSS colour, interpreting it in the supplied colour space. */
  public native Color setColorName(String style, String colorSpace);

  /** Sets this colour from a Vector3's x, y and z components. */
  public native Color setFromVector3(Vector3 vector3);

  /** Sets all RGB components to the same scalar value. */
  public native Color setScalar(double scalar);

  /**
   * Sets this color from a CSS-style string. For example, "rgb(250, 0,0)", "rgb(100%, 0%, 0%)",
   * "hsl(0, 100%, 50%)", "#ff0000", "#f00", or "red" ( or any X11 color name - all 140 color names
   * are supported ). Translucent colors such as "rgba(255, 0, 0, 0.5)" and "hsla(0, 100%, 50%,
   * 0.5)" are also accepted, but the alpha-channel coordinate will be discarded.
   *
   * <p>Note that for X11 color names, multiple words such as Dark Orange become the string
   * 'darkorange' (all lowercase).
   *
   * @param style — color as a CSS-style string.
   * @return Color
   */
  public native Color setStyle(String style);

  /**
   * Subtracts the RGB components of the given color from the RGB components of this color. If this
   * results in a negative component, that component is set to zero.
   *
   * @param color input Color
   * @return Color
   */
  public native Color sub(Color color);

  /**
   * Returns an array of the form [ r, g, b ].
   *
   * @return Color
   */
  public native float[] toArray();

  /**
   * Returns an array of the form [ r, g, b ].
   *
   * @param array - An array to store the color to.
   * @return Color
   */
  public native float[] toArray(float[] array);

  /**
   * Returns an array of the form [ r, g, b ].
   *
   * @param array - An array to store the color to.
   * @param offset - An offset into the array.
   * @return Color
   */
  public native float[] toArray(float[] array, int offset);

  /**
   * Returns an array of the form [ r, g, b ].
   *
   * @param array - An array to store the color to.
   * @return Color
   */
  public native float[] toArray(JsArrayLike array);

  /**
   * Returns an array of the form [ r, g, b ].
   *
   * @param array - An array to store the color to.
   * @param offset - An offset into the array.
   * @return Color
   */
  public native float[] toArray(JsArrayLike array, int offset);

  /** Converts this colour to three.js JSON format. */
  @Override
  public native String toJSON();
}
