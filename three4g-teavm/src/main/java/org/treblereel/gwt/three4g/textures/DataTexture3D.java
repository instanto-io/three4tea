package org.treblereel.gwt.three4g.textures;

import elemental2.core.ArrayBufferView;
import jsinterop.annotations.JsType;

/**
 * initial implementation
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 10/9/18.
 */
@JsType(isNative = true, namespace = "DataTexture3D")
public class DataTexture3D extends Texture {

  /**
   * Used to check whether this or derived classes are DataTexture3D's. Default is true.
   *
   * <p>You should not change this, as it used internally for optimisation.
   */
  public boolean isDataTexture3D;

  public DataTexture3D(ArrayBufferView data, double width, double height, double depth) {}
}
