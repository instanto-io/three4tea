/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.loaders;

import elemental2.core.ArrayBuffer;
import elemental2.promise.Promise;
import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.loaders.managers.LoadingManager;

/**
 * Loads glTF 2.0 and GLB assets, including meshes, materials, textures, skins, morph targets,
 * animations, cameras and lights. This is a three.js addon; load {@link #MODULE} with {@code
 * ThreeResources} before using it.
 *
 * <p>Unity assets are exported offline to GLB (see {@code UNITY.md} at the root of the repository);
 * the application then loads the GLB with this loader. Draco, KTX2 and meshopt decoders are
 * optional and must be bound and supplied separately when the asset uses them.
 */
@JsType(isNative = true, namespace = "THREE")
public class GLTFLoader extends Loader<GLTFLoader, GLTF> {

  /** Addon module path relative to the three.js base URL. */
  @JsOverlay public static final String MODULE = "examples/jsm/loaders/GLTFLoader.js";

  @JsConstructor
  public GLTFLoader() {}

  @JsConstructor
  public GLTFLoader(LoadingManager manager) {}

  /**
   * Sets the Draco decoder for {@code KHR_draco_mesh_compression}.
   *
   * @param dracoLoader a {@code DRACOLoader} instance
   * @return this loader
   */
  public native GLTFLoader setDRACOLoader(Object dracoLoader);

  /**
   * Sets the KTX2 decoder for {@code KHR_texture_basisu}.
   *
   * @param ktx2Loader a {@code KTX2Loader} instance
   * @return this loader
   */
  public native GLTFLoader setKTX2Loader(Object ktx2Loader);

  /**
   * Sets the meshopt decoder for {@code EXT_meshopt_compression}.
   *
   * @param meshoptDecoder a meshopt decoder instance
   * @return this loader
   */
  public native GLTFLoader setMeshoptDecoder(Object meshoptDecoder);

  /**
   * Registers a plugin callback before parsing.
   *
   * @param callback called with the internal parser
   * @return this loader
   */
  public native GLTFLoader register(GLTFParserCallback callback);

  /**
   * Parses a glTF or GLB document already held in memory.
   *
   * @param data the document bytes
   * @param path the base path used to resolve external buffers and textures
   * @param onLoad called with the parsed result
   * @param onError called when parsing fails
   */
  public native void parse(
      ArrayBuffer data, String path, OnLoadCallback<GLTF> onLoad, OnErrorCallback onError);

  /**
   * Parses a glTF or GLB document already held in memory.
   *
   * @param data the document bytes
   * @param path the base path used to resolve external buffers and textures
   * @return a promise for the parsed result
   */
  public native Promise<GLTF> parseAsync(ArrayBuffer data, String path);
}
