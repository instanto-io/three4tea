package org.treblereel.gwt.three4g.core.extra;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.Object3D;
import org.treblereel.gwt.three4g.math.Vector2;
import org.treblereel.gwt.three4g.math.Vector3;

/**
 * One hit found by {@link org.treblereel.gwt.three4g.core.Raycaster}: what the ray hit, where and
 * how far along the ray. This is a plain JavaScript object, not a three.js class.
 *
 * <p>Which fields are set depends on what was hit: meshes set {@link #face}, {@link #faceIndex} and
 * {@link #uv}; points and lines set {@link #index}; instanced meshes also set {@link #instanceId}.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 5/13/18.
 */
@JsType(namespace = JsPackage.GLOBAL, isNative = true, name = "Object")
public class Intersect {

  /** The index of the vertex or segment hit, for points and lines. */
  public int index;

  /** The distance from the ray's origin to the hit, in world units. */
  public double distance;

  /** The hit, in world coordinates. */
  public Vector3 point;

  /** The face hit, for meshes. */
  public Face face;

  /** The index of the face hit, for meshes. */
  public int faceIndex;

  /** The surface normal at the hit, for meshes. */
  public Vector3 normal;

  /** The object hit: a mesh, line, points or sprite. */
  public Object3D object;

  /** The texture coordinates at the hit. */
  public Vector2 uv;

  /** The second set of texture coordinates at the hit, when the geometry has them. */
  public Vector2 uv1;

  /** The instance hit, for instanced meshes. */
  public int instanceId;
}
