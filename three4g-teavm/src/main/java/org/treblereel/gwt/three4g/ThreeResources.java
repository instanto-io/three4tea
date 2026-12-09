/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g;

import elemental2.core.Global;
import elemental2.dom.DomGlobal;
import elemental2.dom.HTMLScriptElement;
import elemental2.dom.URL;
import elemental2.promise.Promise;
import java.util.List;
import java.util.function.Consumer;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;
import org.teavm.jso.JSBody;

/**
 * Loads three.js into the page before you use any binding.
 *
 * <p>Call {@link #whenReady} once at start-up, and build your scene in its callback. It does three
 * things:
 *
 * <ol>
 *   <li>imports three.js from a directory you choose, by default {@link #DEFAULT_BASE_URL} next to
 *       the page, which your build must serve;
 *   <li>copies everything three.js exports onto one global object, {@code THREE}, which the
 *       bindings use;
 *   <li>loads any addons you list, such as {@link
 *       org.treblereel.gwt.three4g.extensions.controls.OrbitControls#MODULE}, and adds them to
 *       {@code THREE} too.
 * </ol>
 *
 * <p>Call it before the page loads any other JavaScript module. It adds an import map so that
 * addons find three.js by the name {@code three}, and browsers ignore import maps added after
 * module loading has started. For the same reason the directory is fixed by the first call: later
 * calls reuse the first load and must use the same directory. If a file fails to load, for example
 * because the network dropped, the next call tries it again.
 *
 * <p>Browser code runs on one thread, so the shared state here needs no locking.
 */
public final class ThreeResources {

  /** The WebJar's three.js directory, relative to the page: {@code webjars/three/0.187.0/}. */
  public static final String DEFAULT_BASE_URL = ThreeVersion.WEBJAR_DIRECTORY;

  private static final String MODULE = "build/three.module.js";

  private static String importedBase;
  private static Promise<Object> core;

  private ThreeResources() {}

  /**
   * Loads three.js from {@link #DEFAULT_BASE_URL}, then runs {@code ready}.
   *
   * @param ready runs once three.js is loaded
   * @param error receives a message if loading fails
   */
  public static void whenReady(Runnable ready, Consumer<String> error) {
    whenReady(DEFAULT_BASE_URL, List.of(), ready, error);
  }

  /**
   * Loads three.js from {@code baseUrl} and each addon, then runs {@code ready}.
   *
   * @param baseUrl the three.js directory, absolute or relative to the page
   * @param addons addon modules as paths under {@code baseUrl}, such as {@code
   *     OrbitControls.MODULE}
   * @param ready runs once three.js and every addon are loaded
   * @param error receives a message naming the file that failed
   * @throws NullPointerException if any argument is null
   */
  public static void whenReady(
      String baseUrl, List<String> addons, Runnable ready, Consumer<String> error) {
    if (baseUrl == null || addons == null || ready == null || error == null) {
      throw new NullPointerException("A directory, the addons and both callbacks are required");
    }
    String base = absolute(baseUrl.endsWith("/") ? baseUrl : baseUrl + "/");
    if (importedBase != null && !importedBase.equals(base)) {
      error.accept("three.js is already loaded from " + importedBase);
      return;
    }
    if (importedBase == null) {
      importedBase = base;
      writeImportMap(base);
    }
    if (core == null) {
      core = load(base + MODULE);
    }
    Promise<Object> three = core;
    Promise<?>[] parts = new Promise<?>[addons.size() + 1];
    parts[0] = three;
    for (int i = 0; i < addons.size(); i++) {
      String addon = base + addons.get(i);
      parts[i + 1] = three.then(ignored -> load(addon));
    }
    Promise.all(parts)
        .then(
            ignored -> {
              ready.run();
              return null;
            },
            failure -> {
              forgetFailedCore(three);
              error.accept(String.valueOf(failure));
              return null;
            });
  }

  /** Clears a failed import of three.js so that the next call loads it again. */
  private static void forgetFailedCore(Promise<Object> failed) {
    failed.then(
        ignored -> null,
        reason -> {
          if (core == failed) {
            core = null;
          }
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
            },
            failure -> Promise.reject("Could not load " + url + ": " + message(failure)));
  }

  /** Lets addons import three.js by its name, resolved to the module loaded here. */
  private static void writeImportMap(String base) {
    JsPropertyMap<Object> imports = JsPropertyMap.of();
    imports.set("three", base + MODULE);
    imports.set("three/addons/", base + "examples/jsm/");
    HTMLScriptElement map = Js.uncheckedCast(DomGlobal.document.createElement("script"));
    map.type = "importmap";
    map.textContent = Global.JSON.stringify(JsPropertyMap.of("imports", imports));
    DomGlobal.document.head.appendChild(map);
  }

  private static String message(Object failure) {
    Object text = failure == null ? null : Js.asPropertyMap(failure).get("message");
    return String.valueOf(text != null ? text : failure);
  }

  private static String absolute(String url) {
    return new URL(url, DomGlobal.document.baseURI).href;
  }

  @JSBody(params = "url", script = "return import(url);")
  private static native Promise<Object> importModule(String url);
}
