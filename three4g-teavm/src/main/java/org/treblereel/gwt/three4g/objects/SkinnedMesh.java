package org.treblereel.gwt.three4g.objects;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.BufferGeometry;
import org.treblereel.gwt.three4g.materials.Material;
import org.treblereel.gwt.three4g.math.Matrix4;
import org.treblereel.gwt.three4g.math.Vector3;

/**
 * A mesh that has a Skeleton with bones that can then be used to animate the vertices of the
 * geometry.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 4/30/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class SkinnedMesh extends Mesh {

  /** The bounding box, if computed. */
  public org.treblereel.gwt.three4g.math.Box3 boundingBox;

  /** The bounding sphere, if computed. */
  public org.treblereel.gwt.three4g.math.Sphere boundingSphere;

  /**
   * Either "attached" or "detached". "attached" uses the SkinnedMesh.matrixWorld property for the
   * base transform matrix of the bones. "detached" uses the SkinnedMesh.bindMatrix. Default is
   * "attached".
   */
  public String bindMode;

  /** The base matrix that is used for the bound bone transforms. */
  public Matrix4 bindMatrix;

  /** The base matrix that is used for resetting the bound bone transforms. */
  public Matrix4 bindMatrixInverse;

  /** Used to check whether this or derived classes are skinned meshes. Default is true. */
  public boolean isSkinnedMesh;

  /** Skeleton created from the bones of the Geometry passed in the constructor. */
  public Skeleton skeleton;

  /**
   * @param geometry - an instance of Geometry or BufferGeometry (recommended). skinIndices and
   *     skinWeights should be set to true on the geometry.
   * @param material - (optional) an instance of Material. Default is a new MeshBasicMaterial.
   */
  @JsConstructor
  public SkinnedMesh(BufferGeometry geometry, Material material) {}

  /**
   * Bind a skeleton to the skinned mesh. The bindMatrix gets saved to .bindMatrix property and the
   * .bindMatrixInverse gets calculated. This is called automatically in the constructor, and the
   * skeleton is created from the bones of the Geometry passed in the constructor.
   *
   * @param skeleton - Skeleton created from a Bones tree.
   * @param bindMatrix - Matrix4 that represents the base transform of the skeleton.
   */
  public native void bind(Skeleton skeleton, Matrix4 bindMatrix);

  /**
   * Returns a clone of this SkinnedMesh object and any descendants.
   *
   * @return instance of SkinnedMesh
   */
  @Override
  public native SkinnedMesh clone();

  /** Computes the bounding box, taking the current pose into account. */
  public native void computeBoundingBox();

  /** Computes the bounding sphere, taking the current pose into account. */
  public native void computeBoundingSphere();

  /** Copies another skinned mesh into this one, optionally including its children. */
  public native SkinnedMesh copy(SkinnedMesh mesh, boolean recursive);

  /** Writes the vertex position at the supplied index into the target. */
  @Override
  public native Vector3 getVertexPosition(int index, Vector3 target);

  /** Applies the bone transform associated with the supplied index to a position. */
  public native Vector3 applyBoneTransform(int index, Vector3 target);

  /** Normalizes the Geometry.skinWeights vectors. Does not affect BufferGeometry. */
  public native void normalizeSkinWeights();

  /** This method sets the skinned mesh in the rest pose (resets the pose). */
  public native void pose();

  /** Updates the MatrixWorld. */
  @Override
  public native void updateMatrixWorld();

  /** Updates the MatrixWorld. */
  @Override
  public native void updateMatrixWorld(boolean force);
}
