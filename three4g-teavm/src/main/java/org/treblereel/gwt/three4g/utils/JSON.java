package org.treblereel.gwt.three4g.utils;

import static jsinterop.annotations.JsPackage.GLOBAL;

import jsinterop.annotations.JsType;

/**
 * @author Dmitrii Tikhomirov Created by treblereel on 12/7/17.
 */
@JsType(isNative = true, namespace = GLOBAL)
public class JSON {

  public static native String stringify(Object obj);

  public static native Object parse(String obj);
}
