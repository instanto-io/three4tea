/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package io.instanto.three4g.site;

import elemental2.dom.DomGlobal;
import elemental2.dom.Element;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;
import org.treblereel.gwt.three4g.ThreeResources;
import org.treblereel.gwt.three4g.animation.AnimationClip;
import org.treblereel.gwt.three4g.animation.AnimationMixer;
import org.treblereel.gwt.three4g.animation.KeyframeTrack;
import org.treblereel.gwt.three4g.animation.tracks.NumberKeyframeTrack;
import org.treblereel.gwt.three4g.core.Raycaster;
import org.treblereel.gwt.three4g.core.extra.Intersect;
import org.treblereel.gwt.three4g.extensions.controls.OrbitControls;
import org.treblereel.gwt.three4g.extras.core.Path;
import org.treblereel.gwt.three4g.extras.core.Shape;
import org.treblereel.gwt.three4g.geometries.BoxGeometry;
import org.treblereel.gwt.three4g.materials.MeshBasicMaterial;
import org.treblereel.gwt.three4g.materials.parameters.Uniforms;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.math.HSL;
import org.treblereel.gwt.three4g.math.Vector3;
import org.treblereel.gwt.three4g.objects.Mesh;

/**
 * Checks the bindings against the real three.js in a browser. Each check appends a line to {@code
 * #checks} with {@code data-result="pass"} or {@code "fail"}; at the end {@code #status} says how
 * many passed. The browser test reads both.
 */
public final class BindingChecks {

  private static final String THREE = "../" + ThreeResources.DEFAULT_BASE_URL;

  private final List<String> failures = new ArrayList<>();
  private int passed;

  private BindingChecks() {}

  public static void main(String[] args) {
    new BindingChecks().loadWithAMissingAddon();
  }

  /** A missing addon must fail with its own name, and must not stop a later call working. */
  private void loadWithAMissingAddon() {
    ThreeResources.whenReady(
        THREE,
        List.of("examples/jsm/does-not-exist.js"),
        () -> {
          check("a missing addon fails", () -> false);
          loadFromAnotherDirectory();
        },
        message -> {
          check("a failed addon names its file", () -> message.contains("does-not-exist.js"));
          loadFromAnotherDirectory();
        });
  }

  /** Once three.js has a directory, another directory is refused. */
  private void loadFromAnotherDirectory() {
    ThreeResources.whenReady(
        "elsewhere/",
        List.of(),
        () -> {
          check("a second directory is refused", () -> false);
          loadNormally();
        },
        message -> {
          check("a second directory is refused", () -> message.contains("already loaded"));
          loadNormally();
        });
  }

  private void loadNormally() {
    ThreeResources.whenReady(
        THREE,
        List.of(OrbitControls.MODULE),
        this::runChecks,
        message -> {
          check("three.js loads after a failed addon: " + message, () -> false);
          finish();
        });
  }

  private void runChecks() {
    check(
        "OrbitControls joined THREE",
        () ->
            Js.global().get("THREE") != null
                && Js.asPropertyMap(Js.global().get("THREE")).has("OrbitControls"));
    check("raycast distance keeps its fraction", this::raycastDistance);
    check(
        "raycaster line threshold defaults to 1", () -> new Raycaster().params.Line.threshold == 1);
    check("animation clip duration keeps its fraction", this::clipDuration);
    check("mixer time scale keeps its fraction", this::mixerTimeScale);
    check("track type names come from three.js", this::trackTypeName);
    check("uniforms round-trip their values", this::uniforms);
    check("shape holes are returned", this::shapeHoles);
    check("colours convert to HSL", this::hsl);
    check("setColor keeps the material's Color", this::setColorKeepsObject);
    finish();
  }

  private boolean raycastDistance() {
    Mesh box = new Mesh(new BoxGeometry(1, 1, 1), new MeshBasicMaterial());
    box.position.z = -3;
    box.updateMatrixWorld();
    Raycaster raycaster = new Raycaster();
    raycaster.set(new Vector3(0, 0, 0), new Vector3(0, 0, -1));
    Intersect[] hits = raycaster.intersectObject(box);
    return hits.length > 0 && hits[0].distance == 2.5 && hits[0].object == box;
  }

  private boolean clipDuration() {
    return new AnimationClip("half", 1.5, new KeyframeTrack[0]).duration == 1.5;
  }

  private boolean mixerTimeScale() {
    AnimationMixer mixer = new AnimationMixer(new Mesh());
    mixer.timeScale = 0.5;
    mixer.update(2);
    return mixer.timeScale == 0.5 && mixer.time == 1.0;
  }

  private boolean trackTypeName() {
    KeyframeTrack track = new NumberKeyframeTrack(".x", new float[] {0}, new float[] {0});
    return "number".equals(track.ValueTypeName) && "number".equals(track.getType());
  }

  private boolean uniforms() {
    Uniforms uniforms = Js.uncheckedCast(JsPropertyMap.of());
    uniforms.set("scale", 2.5);
    Double scale = uniforms.get("scale");
    Object missing = uniforms.get("missing");
    return scale != null && scale == 2.5 && missing == null;
  }

  private boolean shapeHoles() {
    Shape square = new Shape();
    square.moveTo(0, 0);
    square.lineTo(4, 0);
    square.lineTo(4, 4);
    square.lineTo(0, 4);
    Path hole = new Path();
    hole.moveTo(1, 1);
    hole.lineTo(2, 1);
    hole.lineTo(2, 2);
    square.holes.push(hole);
    return square.getHoles(4).length == 1;
  }

  private boolean hsl() {
    HSL red = new Color(1, 0, 0).getHSL(new HSL());
    return red.h == 0 && red.s == 1 && red.l == 0.5;
  }

  private boolean setColorKeepsObject() {
    MeshBasicMaterial material = new MeshBasicMaterial();
    Color before = material.color;
    material.setColor(0x336699);
    return material.color == before && material.color.getHex() == 0x336699;
  }

  private void check(String name, BooleanSupplier test) {
    boolean ok;
    String detail = "";
    try {
      ok = test.getAsBoolean();
    } catch (RuntimeException e) {
      ok = false;
      detail = ": " + e.getMessage();
    }
    if (ok) {
      passed++;
    } else {
      failures.add(name + detail);
    }
    Element item = DomGlobal.document.createElement("li");
    item.setAttribute("data-result", ok ? "pass" : "fail");
    item.textContent = name + detail;
    DomGlobal.document.getElementById("checks").appendChild(item);
  }

  private void finish() {
    Element status = DomGlobal.document.getElementById("status");
    if (failures.isEmpty()) {
      status.textContent = passed + " checks passed";
      status.setAttribute("data-state", "ready");
    } else {
      status.textContent = failures.size() + " checks failed: " + String.join("; ", failures);
      status.setAttribute("data-state", "error");
    }
  }
}
