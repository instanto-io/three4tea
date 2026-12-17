/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g;

/**
 * The three.js release these bindings were written for.
 *
 * <p>The build fills in the values from its {@code three.version} property, so they always match
 * the {@code org.webjars.npm:three} WebJar the bindings depend on.
 */
public final class ThreeVersion {

  /** The npm version of three.js, for example {@code 0.187.0}. */
  public static final String NPM = "${three.version}";

  /** The WebJar's directory for that version, relative to the page: {@code webjars/three/<NPM>/}. */
  public static final String WEBJAR_DIRECTORY = "webjars/three/" + NPM + "/";

  private ThreeVersion() {}
}
