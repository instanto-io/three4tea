/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g;

import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLScriptElement;
import elemental2.promise.Promise;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;
import org.teavm.jso.JSBody;

/**
 * Loads three.js and exposes it as the global {@code THREE} the bindings address.
 *
 * <p>three.js r187 is published only as ES modules, so it is imported rather than added as a
 * script, and its exports are copied onto one global {@code THREE} object. Addons, such as {@code
 * examples/jsm/controls/OrbitControls.js}, import three.js by the name {@code three}; an import map
 * written before anything is imported resolves that name to the same module, and each addon's
 * exports join the same object. Paths are relative to the three.js directory, by default the
 * WebJar's {@code webjars/three/0.187.0/} beside the page.
 */
public final class ThreeResources {

  public static final String DEFAULT_BASE_URL = "webjars/three/0.187.0/";

  private static final String MODULE = "build/three.module.js";

  private static String importedBase;
  private static Promise<Object> core;

  private ThreeResources() {}

  /** Loads three.js from the WebJar beside the page, then runs {@code ready}. */
  public static void whenReady(Runnable ready, Consumer<String> error) {
    whenReady(DEFAULT_BASE_URL, List.of(), ready, error);
  }

  /**
   * Loads three.js from {@code baseUrl} and each addon, given as a path under it, then runs {@code
   * ready}. Repeated calls share one import of three.js.
   */
  public static void whenReady(
      String baseUrl, List<String> addons, Runnable ready, Consumer<String> error) {
    if (baseUrl == null || addons == null || ready == null || error == null) {
      throw new IllegalArgumentException("A directory, the addons and both callbacks are required");
    }
    String base = absolute(baseUrl.endsWith("/") ? baseUrl : baseUrl + "/");
    if (importedBase != null && !importedBase.equals(base)) {
      error.accept("three.js is already loaded from " + importedBase);
      return;
    }
    if (core == null) {
      importedBase = base;
      mapThree(base);
      core = load(base + MODULE);
    }
    Promise<Object> all = core;
    List<Promise<Object>> parts = new ArrayList<>();
    for (String addon : addons) {
      parts.add(core.then(ignored -> load(base + addon)));
    }
    if (!parts.isEmpty()) {
      all = Promise.all(parts.toArray(new Promise[0])).then(ignored -> core);
    }
    all.then(
        ignored -> {
          ready.run();
          return null;
        },
        failure -> {
          error.accept("Could not load three.js from " + base + ": " + failure);
          return null;
        });
  }

  /** Imports one module and copies its exports onto the global {@code THREE}. */
  private static Promise<Object> load(String url) {
    return importModule(url)
        .then(
            module -> {
              JsPropertyMap<Object> three = Js.uncheckedCast(Js.global().get("THREE"));
              if (three == null) {
                three = JsPropertyMap.of();
                Js.global().set("THREE", three);
              }
              JsPropertyMap<Object> target = three;
              JsPropertyMap<Object> exports = Js.asPropertyMap(module);
              exports.forEach(name -> target.set(name, exports.get(name)));
              return Promise.resolve(module);
            });
  }

  /** Lets addons import three.js by its name, resolved to the module loaded here. */
  private static void mapThree(String base) {
    HTMLScriptElement map = (HTMLScriptElement) DomGlobal.document.createElement("script");
    map.type = "importmap";
    map.textContent =
        "{\"imports\":{\"three\":\""
            + base
            + MODULE
            + "\",\"three/addons/\":\""
            + base
            + "examples/jsm/\"}}";
    DomGlobal.document.head.appendChild(map);
  }

  private static String absolute(String url) {
    return new elemental2.dom.URL(url, DomGlobal.document.baseURI).href;
  }

  @JSBody(params = "url", script = "return import(url);")
  private static native Promise<Object> importModule(String url);
}
