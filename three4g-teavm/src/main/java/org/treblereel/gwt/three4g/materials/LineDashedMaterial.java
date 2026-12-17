package org.treblereel.gwt.three4g.materials;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.materials.parameters.LineDashedMaterialParameters;

/**
 * A material for drawing wireframe-style geometries with dashed lines.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 4/25/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class LineDashedMaterial extends LineBasicMaterial {

  /** The size of the dash. This is both the gap with the stroke. Default is 3. */
  public double dashSize;

  /** The size of the gap. Default is 1. */
  public double gapSize;

  /** Used to check whether this or derived classes are line dashed materials. Default is true. */
  public boolean isLineDashedMaterial;

  /** The scale of the dashed part of a line. Default is 1. */
  public double scale;

  @JsConstructor
  public LineDashedMaterial(LineDashedMaterialParameters lineDashedMaterialParameters) {}
}
