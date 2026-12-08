/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g.loaders;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.JsPropertyMap;
import org.treblereel.gwt.three4g.animation.AnimationClip;
import org.treblereel.gwt.three4g.cameras.Camera;
import org.treblereel.gwt.three4g.objects.Group;

/**
 * The result returned by {@link GLTFLoader#loadAsync(String)}: the default scene, every scene,
 * animation clips, cameras and asset metadata from the glTF document.
 *
 * <p>This is a plain JavaScript object, not a constructor exported by three.js.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class GLTF {

  /** The default scene, or the scene named by the glTF document's {@code scene} index. */
  public Group scene;

  /** Every scene in the document. */
  public Group[] scenes;

  /** Animation clips defined by the document. */
  public AnimationClip[] animations;

  /** Cameras defined by the document. */
  public Camera[] cameras;

  /** The {@code asset} block: version, generator and copyright. */
  public GLTFAsset asset;

  /** The parser that produced this result, for extensions that need it. */
  public Object parser;

  /** Application metadata, including unknown-extension data added by the loader. */
  public JsPropertyMap<Object> userData;
}
