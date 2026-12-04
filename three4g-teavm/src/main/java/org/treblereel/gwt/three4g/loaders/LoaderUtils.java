package org.treblereel.gwt.three4g.loaders;

import jsinterop.annotations.JsType;

/**
 * An object with several loader utility functions.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 4/26/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class LoaderUtils {

  /**
   * Extract the base from the URL.
   *
   * @param url — The url to extract the base url from.
   * @return url base as String value
   */
  public native String extractUrlBase(String url);

  /** Resolves a URL against a path. */
  public static native String resolveURL(String url, String path);
}
