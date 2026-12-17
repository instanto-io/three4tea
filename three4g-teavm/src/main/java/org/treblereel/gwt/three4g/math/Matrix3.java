package org.treblereel.gwt.three4g.math;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;

/**
 * A class representing a 3x3 matrix.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 3/1/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class Matrix3 implements Matrix {

  /** A column-major list of matrix values. */
  public float[] elements;

  /**
   * Used to check whether this or derived classes are Matrix3s. Default is true.
   *
   * <p>You should not change this, as it used internally for optimisation.
   */
  public boolean isMatrix3;

  @JsConstructor
  public Matrix3() {}

  /**
   * Creates a new Matrix3 with identical elements to this one.
   *
   * @return clone of this Matrix
   */
  public native Matrix3 clone();

  /**
   * Copies the elements of matrix m into this matrix.
   *
   * @param m original matrix
   * @return Matrix3
   */
  public native Matrix3 copy(Matrix3 m);

  /**
   * Computes and returns the determinant of this matrix.
   *
   * @return determinant of this matrix
   */
  public native double determinant();

  /**
   * Return true if this matrix and m are equal.
   *
   * <p>This is three.js's own comparison. It does not override {@link Object#equals(Object)}, which
   * still compares identity, so call it with this type, not {@code Object}.
   *
   * @param m - matrix to compare
   * @return is equal
   */
  public native boolean equals(Matrix3 m);

  /**
   * Sets the elements of this matrix based on an array in column-major format.
   *
   * @param array - the array to read the elements from.
   * @return instance of Matrix3
   */
  public native Matrix3 fromArray(float[] array);

  /**
   * Sets the elements of this matrix based on an array in column-major format.
   *
   * @param array - the array to read the elements from.
   * @param offset - offset into the array. Default is 0.
   * @return instance of Matrix3
   */
  public native Matrix3 fromArray(float[] array, double offset);

  /**
   * Inverts this matrix in place, or sets it to zero if it has no inverse. Since three.js r123 this
   * replaces getInverse(m): copy the matrix first, then invert the copy.
   *
   * @return this
   */
  public native Matrix3 invert();

  /**
   * Sets this matrix as the upper left 3x3 of the normal matrix of the passed matrix4. The normal
   * matrix is the inverse transpose of the matrix m.
   *
   * @param m - Matrix4
   * @return instance of Matrix3
   */
  public native Matrix3 getNormalMatrix(Matrix4 m);

  /**
   * Resets this matrix to the identity matrix: 1, 0, 0 0, 1, 0 0, 0, 1
   *
   * @return instance of Matrix3
   */
  public native Matrix3 identity();

  /**
   * Post-multiplies this matrix by m.
   *
   * @param m instance of Matrix3
   * @return instance of Matrix3
   */
  public native Matrix3 multiply(Matrix3 m);

  /**
   * Sets this matrix to a x b.
   *
   * @param a instance of Matrix3
   * @param b instance of Matrix3
   * @return instance of Matrix3
   */
  public native Matrix3 multiplyMatrices(Matrix3 a, Matrix3 b);

  /**
   * Multiplies every component of the matrix by a scalar value s.
   *
   * @param s scalar
   * @return instance of Matrix3
   */
  public native Matrix3 multiplyScalar(double s);

  /**
   * Sets the 3x3 matrix values to the given row-major sequence of values.
   *
   * @param n11 double value
   * @param n12 double value
   * @param n13 double value
   * @param n21 double value
   * @param n22 double value
   * @param n23 double value
   * @param n31 double value
   * @param n32 double value
   * @param n33 double value
   * @return instance of Matrix3
   */
  public native Matrix3 set(
      double n11,
      double n12,
      double n13,
      double n21,
      double n22,
      double n23,
      double n31,
      double n32,
      double n33);

  /**
   * Pre-multiplies this matrix by m.
   *
   * @param m instance of Matrix3
   * @return instance of Matrix3
   */
  public native Matrix3 premultiply(Matrix3 m);

  /**
   * Set this matrix to the upper 3x3 matrix of the Matrix4 m.
   *
   * @param m instance of Matrix4
   * @return instance of Matrix3
   */
  public native Matrix3 setFromMatrix4(Matrix4 m);

  /**
   * Sets the UV transform matrix from offset, repeat, rotation, and center.
   *
   * @param tx - offset x
   * @param ty - offset y
   * @param sx - repeat x
   * @param sy - repeat y
   * @param rotation - rotation (in radians)
   * @param cx - center x of rotation
   * @param cy - center y of rotation
   * @return instance of Matrix3
   */
  public native Matrix3 setUvTransform(
      double tx, double ty, double sx, double sy, double rotation, double cx, double cy);

  /**
   * Writes the elements of this matrix to an array in column-major format.
   *
   * @return array of a float[] representing this instance of Matrix3
   */
  public native float[] toArray();

  /**
   * Writes the elements of this matrix to an array in column-major format.
   *
   * @param array - array to store the resulting vector in.
   * @return array of a float[] representing this instance of Matrix3
   */
  public native float[] toArray(float[] array);

  /**
   * Writes the elements of this matrix to an array in column-major format.
   *
   * @param array - array to store the resulting vector in.
   * @param offset - offset in the array at which to put the result.
   * @return array of a float[] representing this instance of Matrix3
   */
  public native float[] toArray(float[] array, int offset);

  /**
   * Transposes this matrix.
   *
   * @return instance of Matrix3
   */
  /** Extracts the basis vectors from this matrix into the supplied column vectors. */
  public native Matrix3 extractBasis(Vector3 xAxis, Vector3 yAxis, Vector3 zAxis);

  /** Sets this matrix as a rotation matrix. */
  public native Matrix3 makeRotation(double theta);

  /** Sets this matrix as a scale matrix. */
  public native Matrix3 makeScale(double x, double y);

  /** Sets this matrix as a translation matrix. */
  public native Matrix3 makeTranslation(double x, double y);

  /** Post-multiplies this matrix by a rotation matrix. */
  public native Matrix3 rotate(double theta);

  /** Post-multiplies this matrix by a translation matrix. */
  public native Matrix3 translate(double x, double y);

  public native Matrix3 transpose();

  /**
   * Transposes this matrix into the supplied array, and returns itself unchanged.
   *
   * @param array - array to store the resulting vector in.
   * @return instance of Matrix3
   */
  public native Matrix3 transposeIntoArray(float[] array);
}
