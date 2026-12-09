/*
 * Copyright 2018 Dmitrii Tikhomirov (three4g)
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.treblereel.gwt.three4g;

import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.core.Mouse;
import org.treblereel.gwt.three4g.core.Touch;

/**
 * The constants three.js exports from its r187 module.
 *
 * <p>These are declared as static fields on the global {@code THREE} object, which {@link
 * ThreeResources} populates from the module's exports. Numeric constants use the primitive type
 * TeaVM passes to JavaScript; string constants such as the colour spaces keep the values r187
 * expects.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 3/5/18.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "THREE")
public class THREE {

  /** Mouse button and orbit-control identifiers. */
  public static Mouse MOUSE;

  /** Touch gesture identifiers. */
  public static Touch TOUCH;

  public static int ACESFilmicToneMapping;
  public static int AddEquation;
  public static int AdditiveAnimationBlendMode;
  public static int AdditiveBlending;
  public static int AddOperation;
  public static int AgXToneMapping;
  public static int AlphaFormat;
  public static int AlwaysCompare;
  public static int AlwaysDepth;
  public static int AlwaysStencilFunc;
  public static String AttachedBindMode;
  public static int BackSide;
  public static int BasicDepthPacking;
  public static int BasicShadowMap;
  public static int ByteType;
  public static int CineonToneMapping;
  public static int ClampToEdgeWrapping;
  public static int ConstantAlphaFactor;
  public static int ConstantColorFactor;
  public static int CubeReflectionMapping;
  public static int CubeRefractionMapping;
  public static int CullFaceBack;
  public static int CullFaceFront;
  public static int CullFaceFrontBack;
  public static int CullFaceNone;
  public static int CustomBlending;
  public static int CustomToneMapping;
  public static int DecrementStencilOp;
  public static int DecrementWrapStencilOp;
  public static int DepthFormat;
  public static int DepthStencilFormat;
  public static String DetachedBindMode;
  public static int DoubleSide;
  public static int DstAlphaFactor;
  public static int DstColorFactor;
  public static int DynamicCopyUsage;
  public static int DynamicDrawUsage;
  public static int DynamicReadUsage;
  public static int EqualCompare;
  public static int EqualDepth;
  public static int EqualStencilFunc;
  public static int EquirectangularReflectionMapping;
  public static int EquirectangularRefractionMapping;
  public static int FloatType;
  public static int FrontSide;
  public static String GLSL1;
  public static String GLSL3;
  public static int GreaterCompare;
  public static int GreaterDepth;
  public static int GreaterEqualCompare;
  public static int GreaterEqualDepth;
  public static int GreaterEqualStencilFunc;
  public static int GreaterStencilFunc;
  public static int HalfFloatType;
  public static int IncrementStencilOp;
  public static int IncrementWrapStencilOp;
  public static int InterpolateDiscrete;
  public static int InterpolateLinear;
  public static int InterpolateSmooth;
  public static int IntType;
  public static int InvertStencilOp;
  public static int KeepStencilOp;
  public static int LessCompare;
  public static int LessDepth;
  public static int LessEqualCompare;
  public static int LessEqualDepth;
  public static int LessEqualStencilFunc;
  public static int LessStencilFunc;
  public static int LinearFilter;
  public static int LinearMipmapLinearFilter;
  public static int LinearMipMapLinearFilter;
  public static int LinearMipmapNearestFilter;
  public static int LinearMipMapNearestFilter;
  public static String LinearSRGBColorSpace;
  public static int LinearToneMapping;
  public static String LinearTransfer;
  public static int LoopOnce;
  public static int LoopPingPong;
  public static int LoopRepeat;
  public static int MaxEquation;
  public static int MinEquation;
  public static int MirroredRepeatWrapping;
  public static int MixOperation;
  public static int MultiplyBlending;
  public static int MultiplyOperation;
  public static int NearestFilter;
  public static int NearestMipmapLinearFilter;
  public static int NearestMipMapLinearFilter;
  public static int NearestMipmapNearestFilter;
  public static int NearestMipMapNearestFilter;
  public static int NeutralToneMapping;
  public static int NeverCompare;
  public static int NeverDepth;
  public static int NeverStencilFunc;
  public static int NoBlending;
  public static String NoColorSpace;
  public static int NoNormalPacking;
  public static int NormalAnimationBlendMode;
  public static int NormalBlending;
  public static int NormalGAPacking;
  public static int NormalRGPacking;
  public static int NotEqualCompare;
  public static int NotEqualDepth;
  public static int NotEqualStencilFunc;
  public static int NoToneMapping;
  public static int ObjectSpaceNormalMap;
  public static int OneFactor;
  public static int OneMinusConstantAlphaFactor;
  public static int OneMinusConstantColorFactor;
  public static int OneMinusDstAlphaFactor;
  public static int OneMinusDstColorFactor;
  public static int OneMinusSrcAlphaFactor;
  public static int OneMinusSrcColorFactor;
  public static int PCFShadowMap;
  public static int PCFSoftShadowMap;
  public static int R11_EAC_Format;
  public static int RED_GREEN_RGTC2_Format;
  public static int RED_RGTC1_Format;
  public static int RedFormat;
  public static int RedIntegerFormat;
  public static int ReinhardToneMapping;
  public static int RepeatWrapping;
  public static int ReplaceStencilOp;
  public static int ReverseSubtractEquation;

  /** The three.js revision, a string such as "187". */
  public static String REVISION;

  public static int RGB_BPTC_SIGNED_Format;
  public static int RGB_BPTC_UNSIGNED_Format;
  public static int SIGNED_R11_EAC_Format;
  public static int SIGNED_RG11_EAC_Format;
  public static int RGB_ETC1_Format;
  public static int RGB_ETC2_Format;
  public static int RGB_PVRTC_2BPPV1_Format;
  public static int RGB_PVRTC_4BPPV1_Format;
  public static int RGB_S3TC_DXT1_Format;
  public static int RGBA_ASTC_10x10_Format;
  public static int RGBA_ASTC_10x5_Format;
  public static int RGBA_ASTC_10x6_Format;
  public static int RGBA_ASTC_10x8_Format;
  public static int RGBA_ASTC_12x10_Format;
  public static int RGBA_ASTC_12x12_Format;
  public static int RGBA_ASTC_4x4_Format;
  public static int RGBA_ASTC_5x4_Format;
  public static int RGBA_ASTC_5x5_Format;
  public static int RGBA_ASTC_6x5_Format;
  public static int RGBA_ASTC_6x6_Format;
  public static int RGBA_ASTC_8x5_Format;
  public static int RGBA_ASTC_8x6_Format;
  public static int RGBA_ASTC_8x8_Format;
  public static int RGBA_BPTC_Format;
  public static int RGBA_ETC2_EAC_Format;
  public static int RGBA_PVRTC_2BPPV1_Format;
  public static int RGBA_PVRTC_4BPPV1_Format;
  public static int RGBA_S3TC_DXT1_Format;
  public static int RGBA_S3TC_DXT3_Format;
  public static int RG11_EAC_Format;
  public static int RGBA_S3TC_DXT5_Format;
  public static int RGBADepthPacking;
  public static int RGBAFormat;
  public static int RGBAIntegerFormat;
  public static int RGBDepthPacking;
  public static int RGBFormat;
  public static int RGBIntegerFormat;
  public static int RGDepthPacking;
  public static int RGFormat;
  public static int RGIntegerFormat;
  public static int ShortType;
  public static int SIGNED_RED_GREEN_RGTC2_Format;
  public static int SIGNED_RED_RGTC1_Format;
  public static int SrcAlphaFactor;
  public static int SrcAlphaSaturateFactor;
  public static int SrcColorFactor;
  public static String SRGBColorSpace;
  public static String SRGBTransfer;
  public static int StaticCopyUsage;
  public static int StaticDrawUsage;
  public static int StaticReadUsage;
  public static int StreamCopyUsage;
  public static int StreamDrawUsage;
  public static int StreamReadUsage;
  public static int SubtractEquation;
  public static int SubtractiveBlending;
  public static int TangentSpaceNormalMap;
  public static int TriangleFanDrawMode;
  public static int TrianglesDrawMode;
  public static int TriangleStripDrawMode;
  public static int UnsignedByteType;
  public static int UnsignedInt101111Type;
  public static int UnsignedInt248Type;
  public static int UnsignedInt5999Type;
  public static int UnsignedIntType;
  public static int UnsignedShort4444Type;
  public static int UnsignedShort5551Type;
  public static int UnsignedShortType;
  public static int UVMapping;
  public static int VSMShadowMap;
  public static int WebGLCoordinateSystem;
  public static int WebGPUCoordinateSystem;
  public static int WrapAroundEnding;
  public static int ZeroCurvatureEnding;
  public static int ZeroFactor;
  public static int ZeroSlopeEnding;
  public static int ZeroStencilOp;
}
