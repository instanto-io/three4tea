package org.treblereel.gwt.three4g.materials.parameters;

import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;

/**
 * The uniforms of a {@code ShaderMaterial}: named values passed to its shaders. three.js stores
 * each one as {@code { value: ... }}; {@link #set} and {@link #get} hide that wrapper.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 6/7/18.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class Uniforms {

  /**
   * Sets a uniform, replacing any earlier value with that name.
   *
   * @param name the uniform's name in the shader
   * @param value its value, such as a number, a {@code Vector3} or a texture
   * @return these uniforms
   */
  @JsOverlay
  public final Uniforms set(String name, Object value) {
    JsPropertyMap<Object> uniforms = Js.asPropertyMap(this);
    uniforms.set(name, JsPropertyMap.of("value", value));
    return this;
  }

  /**
   * Returns a uniform's value. The type is not checked: assign the result to a variable of the type
   * you stored, and use an object type such as {@code Double} rather than {@code double}.
   *
   * @param name the uniform's name in the shader
   * @param <T> the type you stored
   * @return the value, or {@code null} if there is no uniform with that name
   */
  @JsOverlay
  public final <T> T get(String name) {
    Object uniform = Js.asPropertyMap(this).get(name);
    if (uniform == null) {
      return null;
    }
    return Js.uncheckedCast(Js.asPropertyMap(uniform).get("value"));
  }
}
