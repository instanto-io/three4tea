package org.treblereel.gwt.three4g.objects;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.AbstractGeometry;
import org.treblereel.gwt.three4g.core.Object3D;
import org.treblereel.gwt.three4g.core.PropertyHolder;
import org.treblereel.gwt.three4g.materials.Material;
import org.treblereel.gwt.three4g.math.Vector3;

/**
 * A visible object made of a geometry, which gives its shape, and a material, which gives its look.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 3/8/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class Mesh extends Object3D {

  /**
   * Used to check whether this or derived classes are meshes. Default is true.
   *
   * <p>You should not change this, as it is used internally for optimisation.
   */
  public boolean isMesh;

  /**
   * An instance of Geometry or BufferGeometry (or derived classes), defining the object's
   * structure.
   *
   * <p>It's recommended to always use a BufferGeometry if possible for best performance.
   */
  public AbstractGeometry geometry;

  /**
   * An instance of material derived from the Material base class or an array of materials, defining
   * the object's appearance. Default is a MeshBasicMaterial with a random color.
   */
  public Material material;

  /**
   * An array of weights typically from 0-1 that specify how much of the morph is applied. Undefined
   * by default, but reset to a blank array by updateMorphTargets.
   */
  public float[] morphTargetInfluences;

  /**
   * A dictionary of morphTargets based on the morphTarget.name property. Undefined by default, but
   * rebuilt updateMorphTargets.
   */
  public PropertyHolder morphTargetDictionary;

  /** The number of elements in the geometry. */
  public int count;

  @JsConstructor
  public Mesh() {}

  /**
   * @param geometry — an instance of Geometry or BufferGeometry. Default is a new BufferGeometry.
   */
  @JsConstructor
  public Mesh(AbstractGeometry geometry) {}

  /**
   * @param geometry — an instance of Geometry or BufferGeometry. Default is a new BufferGeometry.
   * @param material — a material. Default is a new MeshBasicMaterial with a random color.
   */
  @JsConstructor
  public Mesh(AbstractGeometry geometry, Material material) {}

  /**
   * @param geometry — an instance of Geometry or BufferGeometry. Default is a new BufferGeometry.
   * @param material — an array of Material. Default is a new MeshBasicMaterial with a random color.
   */
  @JsConstructor
  public Mesh(AbstractGeometry geometry, Material[] material) {}

  /**
   * Returns a clone of this Mesh object and its descendants.
   *
   * @return Mesh
   */
  @Override
  public native Mesh clone();

  /** Copies another mesh into this one, optionally including its children. */
  public native Mesh copy(Mesh mesh, boolean recursive);

  /** Writes the vertex position at the supplied index into the target. */
  public native Vector3 getVertexPosition(int index, Vector3 target);

  /**
   * Updates the morphTargets to have no influence on the object. Resets the morphTargetInfluences
   * and morphTargetDictionary properties.
   */
  public native void updateMorphTargets();
}
