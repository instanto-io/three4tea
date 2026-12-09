package org.treblereel.gwt.three4g.renderers;

import elemental2.core.Uint8Array;
import elemental2.dom.HTMLElement;
import elemental2.promise.Promise;
import elemental2.webgl.WebGLContextAttributes;
import elemental2.webgl.WebGLRenderingContext;
import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsType;
import org.treblereel.gwt.three4g.cameras.Camera;
import org.treblereel.gwt.three4g.core.BufferGeometry;
import org.treblereel.gwt.three4g.core.Object3D;
import org.treblereel.gwt.three4g.core.PropertyHolder;
import org.treblereel.gwt.three4g.materials.Material;
import org.treblereel.gwt.three4g.math.Color;
import org.treblereel.gwt.three4g.math.Plane;
import org.treblereel.gwt.three4g.math.Vector2;
import org.treblereel.gwt.three4g.math.Vector4;
import org.treblereel.gwt.three4g.renderers.parameters.WebGLRendererParameters;
import org.treblereel.gwt.three4g.renderers.webgl.WebGLShadowMap;
import org.treblereel.gwt.three4g.scenes.Scene;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * The WebGL renderer displays your beautifully crafted scenes using WebGL.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 2/27/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class WebGLRenderer {

  /**
   * Defines whether the renderer should automatically clear its output before rendering a frame.
   */
  public boolean autoClear;

  /**
   * If autoClear is true, defines whether the renderer should clear the color buffer. Default is
   * true.
   */
  public boolean autoClearColor;

  /**
   * If autoClear is true, defines whether the renderer should clear the depth buffer. Default is
   * true.
   */
  public boolean autoClearDepth;

  /**
   * If autoClear is true, defines whether the renderer should clear the stencil buffer. Default is
   * true.
   */
  public boolean autoClearStencil;

  public Capabilities capabilities;

  /**
   * User-defined clipping planes specified as THREE.Plane objects in world space. These planes
   * apply globally. Points in space whose dot product with the plane is negative are cut away.
   * Default is [].
   */
  public Plane[] clippingPlanes;

  /**
   * A canvas where the renderer draws its output. This is automatically created by the renderer in
   * the constructor (if not provided already); you just need to add it to your page like so:
   * document.body.appendChild( renderer.domElement );
   */
  public HTMLElement domElement;

  /**
   * A wrapper for the .extensions.get method, used to check whether various WebGL extensions are
   * supported.
   */
  public PropertyHolder extensions;

  /**
   * An object with a series of statistical information about the graphics board memory and the
   * rendering process. Useful for debugging or just for the sake of curiosity. The object contains
   * the following fields: memory: geometries textures render: calls vertices faces points programs
   * By default these data are reset at each render calls, but when using the composer or mirrors it
   * can be preferred to reset them with a custom pattern : renderer.info.autoReset = false;
   * renderer.info.reset();
   */
  public PropertyHolder info;

  /** Defines whether the renderer respects object-level clipping planes. Default is false. */
  public boolean localClippingEnabled;

  /** Used internally by the renderer to keep track of various sub object properties. */
  public PropertyHolder properties;

  /** The renderer's internal lists that order objects for drawing. For advanced use only. */
  public PropertyHolder renderLists;

  /** This contains the reference to the shadow map, if used. */
  public WebGLShadowMap shadowMap;

  /** The coordinate system used by the renderer, one of three.js's coordinate-system constants. */
  public int coordinateSystem;

  /** Debug settings exposed by the renderer. */
  public PropertyHolder debug;

  /** The scale of the transmission render target. Default is 1. */
  public double transmissionResolutionScale;

  /** WebXR state exposed by the renderer. */
  public PropertyHolder xr;

  /**
   * Defines whether the renderer should sort objects. Default is true. Note: Sorting is used to
   * attempt to properly render objects that have some degree of transparency. By definition,
   * sorting objects may not work in all cases. Depending on the needs of application, it may be
   * neccessary to turn off sorting and use other methods to deal with transparency rendering e.g.
   * manually determining each object's rendering order.
   */
  public boolean sortObjects;

  /** Contains functions for setting various properties of the WebGLRenderer.context state. */
  public PropertyHolder state;

  /** Default is LinearToneMapping. See the Renderer constants for other choices. */
  public int toneMapping;

  /**
   * The colour space the renderer writes to the canvas, "srgb" by default. Since three.js r152 this
   * replaces gammaOutput and outputEncoding.
   */
  public String outputColorSpace;

  /** Exposure level of tone mapping. Default is 1. */
  public double toneMappingExposure;

  @JsConstructor
  public WebGLRenderer() {}

  @JsConstructor
  public WebGLRenderer(WebGLRendererParameters params) {}

  /**
   * A build in function that can be used instead of requestAnimationFrame. For WebVR projects this
   * function must be used.
   *
   * @param callback — The function will be called every available frame. If `null` is passed it
   *     will stop any already ongoing animation.
   */
  public native void setAnimationLoop(OnAnimate callback);

  /**
   * Tells the renderer to clear its color, depth or stencil drawing buffer(s). This method
   * initializes the color buffer to the current clear color value. Arguments default to true.
   */
  public native void clear();

  /**
   * Tells the renderer to clear its color, depth or stencil drawing buffer(s). This method
   * initializes the color buffer to the current clear color value. Arguments default to true.
   *
   * @param color clear the color buffer
   */
  public native void clear(boolean color);

  /**
   * Tells the renderer to clear its color, depth or stencil drawing buffer(s). This method
   * initializes the color buffer to the current clear color value. Arguments default to true.
   *
   * @param color clear the color buffer
   * @param depth clear the depth buffer
   */
  public native void clear(boolean color, boolean depth);

  /**
   * Tells the renderer to clear its color, depth or stencil drawing buffer(s). This method
   * initializes the color buffer to the current clear color value. Arguments default to true.
   *
   * @param color clear the color buffer
   * @param depth clear the depth buffer
   * @param stencil clear the stencil buffer
   */
  public native void clear(boolean color, boolean depth, boolean stencil);

  /** Clear the color buffer. Equivalent to calling .clear( true, false, false ). */
  public native void clearColor();

  /** Clear the depth buffer. Equivalent to calling .clear( false, true, false ). */
  public native void clearDepth();

  /** Clear the stencil buffers. Equivalent to calling .clear( false, false, true ). */
  public native void clearStencil();

  /**
   * Compiles all materials in the scene with the camera. This is useful to precompile shaders
   * before the first rendering.
   *
   * @param scene instance of Scene
   * @param camera instance of Camera
   */
  public native void compile(Scene scene, Camera camera);

  /**
   * Copies pixels from the current WebGLFramebuffer into a 2D texture. Enables access to
   * WebGLRenderingContext.copyTexImage2D.
   *
   * @param position instance of Vector2
   * @param texture instance of Texture
   */
  public native void copyFramebufferToTexture(Vector2 position, Texture texture);

  /**
   * Copies pixels from the current WebGLFramebuffer into a 2D texture. Enables access to
   * WebGLRenderingContext.copyTexImage2D.
   *
   * @param position instance of Vector2
   * @param texture instance of Texture
   * @param level the level
   */
  public native void copyFramebufferToTexture(Vector2 position, Texture texture, int level);

  /**
   * Copies all pixels of a texture to an existing texture starting from the given position. Enables
   * access to WebGLRenderingContext.texSubImage2D.
   *
   * @param position instance of Vector2
   * @param srcTexture source Texture
   * @param dstTexture distinctional Texture
   */
  public native void copyTextureToTexture(Vector2 position, Texture srcTexture, Texture dstTexture);

  /**
   * Copies all pixels of a texture to an existing texture starting from the given position. Enables
   * access to WebGLRenderingContext.texSubImage2D.
   *
   * @param position instance of Vector2
   * @param srcTexture source Texture
   * @param dstTexture distinctional Texture
   * @param level the level
   */
  public native void copyTextureToTexture(
      Vector2 position, Texture srcTexture, Texture dstTexture, int level);

  /** Dispose of the current rendering context. */
  public native void dispose();

  /**
   * Simulate loss of the WebGL context. This requires support for the WEBGL_lose_context
   * extensions. According to WebGLStats, as of February 2016 90% of WebGL enabled devices support
   * this.
   */
  public native void forceContextLoss();

  /**
   * Returns a double with the current clear alpha. Ranges from 0 to 1.
   *
   * @return double
   */
  public native double getClearAlpha();

  /**
   * Sets the clear alpha. Valid input is a double between 0.0 and 1.0.
   *
   * @param alpha the clear alpha
   */
  public native void setClearAlpha(double alpha);

  /**
   * Returns a Color instance with the current clear color.
   *
   * @return Color
   */
  public native Color getClearColor();

  /**
   * Sets the clear color and opacity.
   *
   * @param color instance of String
   */
  public native void setClearColor(String color);

  /**
   * Sets the clear color and opacity.
   *
   * @param color instance of int
   */
  public native void setClearColor(int color);

  /**
   * Sets the clear color and opacity.
   *
   * @param color instance of Color
   */
  public native void setClearColor(Color color);

  /**
   * Return the current WebGL context.
   *
   * @return WebGLRenderingContext
   */
  public native WebGLRenderingContext getContext();

  /**
   * Returns an object that describes the attributes set on the WebGL context when it was created.
   *
   * @return a WebGLContextAttributes object that contains the actual context parameters
   */
  public native WebGLContextAttributes getContextAttributes();

  /**
   * Returns the current active cube face.
   *
   * @return int value
   */
  public native int getActiveCubeFace();

  /**
   * Returns the current active mipmap level.
   *
   * @return int value
   */
  public native int getActiveMipmapLevel();

  /**
   * Returns the current RenderTarget, if any.
   *
   * @return RenderTarget
   */
  public native RenderTarget getRenderTarget();

  /**
   * This method sets the active rendertarget. If the parameter is omitted the canvas is set as the
   * active rendertarget.
   *
   * @param renderTarget -- The renderTarget that needs to be activated (optional).
   */
  public native void setRenderTarget(WebGLRenderTarget renderTarget);

  /**
   * This method sets the active rendertarget. If the parameter is omitted the canvas is set as the
   * active rendertarget.
   *
   * @param renderTarget -- The renderTarget that needs to be activated (optional).
   * @param activeCubeFace -- Specifies the active cube side (PX 0, NX 1, PY 2, NY 3, PZ 4, NZ 5) of
   *     [page:WebGLCubeRenderTarget] (optional).
   */
  public native void setRenderTarget(WebGLRenderTarget renderTarget, int activeCubeFace);

  /**
   * This method sets the active rendertarget. If the parameter is omitted the canvas is set as the
   * active rendertarget.
   *
   * @param renderTarget -- The renderTarget that needs to be activated (optional).
   * @param activeCubeFace -- Specifies the active cube side (PX 0, NX 1, PY 2, NY 3, PZ 4, NZ 5) of
   *     [page:WebGLCubeRenderTarget] (optional).
   * @param activeMipmapLevel -- Specifies the active mipmap level (optional).
   */
  public native void setRenderTarget(
      WebGLRenderTarget renderTarget, int activeCubeFace, int activeMipmapLevel);

  /**
   * Returns the current CurrentViewport.
   *
   * @param target — the result will be copied into this Vector4.
   * @return RenderTarget
   */
  public native Vector4 getCurrentViewport(Vector4 target);

  /**
   * Returns the width and height of the renderer's drawing buffer, in pixels.
   *
   * @param target — the result will be copied into this Vector2.
   * @return HeightWidth as a holder for width and height
   */
  public native Vector2 getDrawingBufferSize(Vector2 target);

  /**
   * Returns current device pixel ratio used.
   *
   * @return in pixel
   */
  public native double getPixelRatio();

  /**
   * Sets device pixel ratio. This is usually used for HiDPI device to prevent bluring output
   * canvas.
   *
   * @param value pixel ratio
   */
  public native void setPixelRatio(double value);

  /**
   * Returns the scissor region.
   *
   * @param value — the result will be copied into this Vector4.
   * @return scissor region
   */
  public native Vector4 getScissor(Vector4 value);

  /**
   * Returns *true* if scissor test is enabled; returns *false* otherwise.
   *
   * @return *true* if scissor test is enabled
   */
  public native boolean getScissorTest();

  /**
   * Enable or disable the scissor test. When this is enabled, only the pixels within the defined
   * scissor area will be affected by further renderer actions.
   *
   * @param isTest Enable or disable the scissor test
   */
  public native void setScissorTest(boolean isTest);

  /**
   * Returns the width and height of the renderer's output canvas, in pixels.
   *
   * @param target — the result will be copied into this Vector2.
   * @return see getWidth and getHeight
   */
  public native Vector2 getSize(Vector2 target);

  /**
   * Returns the width of the output canvas, in CSS pixels. Each call allocates a {@link Vector2};
   * in a render loop, keep one and call {@link #getSize(Vector2)} instead.
   *
   * @return the width in CSS pixels
   */
  @JsOverlay
  public final double getWidth() {
    return getSize(new Vector2()).width;
  }

  /**
   * Returns the height of the output canvas, in CSS pixels. Each call allocates a {@link Vector2};
   * in a render loop, keep one and call {@link #getSize(Vector2)} instead.
   *
   * @return the height in CSS pixels
   */
  @JsOverlay
  public final double getHeight() {
    return getSize(new Vector2()).height;
  }

  /**
   * Copies the viewport into target.
   *
   * @param target — the result will be copied into this Vector4.
   * @return Returns the viewport.
   */
  public native Vector4 getViewport(Vector4 target);

  /**
   * Reads the pixel data from the renderTarget into the buffer you pass in. Buffer should be a
   * Javascript Uint8Array instantiated with new Uint8Array( renderTargetWidth * renderTargetWidth *
   * 4 ) to account for size and color information. This is a wrapper around gl.readPixels. See the
   * interactive / cubes / gpu example.
   *
   * @param renderTarget instance of WebGLRenderTarget
   * @param x as double
   * @param y as double
   * @param width as double
   * @param height as double
   * @param buffer instance of Uint8Array
   */
  public native void readRenderTargetPixels(
      WebGLRenderTarget renderTarget,
      double x,
      double y,
      double width,
      double height,
      Uint8Array buffer);

  /**
   * Reads the pixel data from the renderTarget into the buffer you pass in. Buffer should be a
   * Javascript Uint8Array instantiated with new Uint8Array( renderTargetWidth * renderTargetWidth *
   * 4 ) to account for size and color information. This is a wrapper around gl.readPixels. See the
   * interactive / cubes / gpu example.
   *
   * @param renderTarget instance of WebGLRenderTarget
   * @param x as double
   * @param y as double
   * @param width as double
   * @param height as double
   * @param buffer instance of Uint8Array
   * @param readRenderTargetPixels as int
   */
  public native void readRenderTargetPixels(
      WebGLRenderTarget renderTarget,
      double x,
      double y,
      double width,
      double height,
      Uint8Array buffer,
      int readRenderTargetPixels);

  /**
   * Render a scene using a camera. The render is done to a previously specified
   * [page:WebGLRenderTarget renderTarget] set by calling [page:WebGLRenderer.setRenderTarget
   * .setRenderTarget] or to the canvas as usual. By default render buffers are cleared before
   * rendering but you can prevent this by setting the property [page:WebGLRenderer.autoClear
   * autoClear] to false. If you want to prevent only certain buffers being cleared you can set
   * either the [page:WebGLRenderer.autoClearColor autoClearColor],
   * [page:WebGLRenderer.autoClearStencil autoClearStencil] or [page:WebGLRenderer.autoClearDepth
   * autoClearDepth] properties to false. To forcibly clear one ore more buffers call
   * [page:WebGLRenderer.clear .clear].*
   *
   * @param scene instance of Scene
   * @param camera instance of Camera
   */
  public native void render(Scene scene, Camera camera);

  /**
   * Draws one object's geometry with a material, outside the normal {@link #render} pass. For
   * advanced use, such as custom render passes.
   *
   * @param camera the camera to draw from
   * @param scene the scene, or {@code null}; it supplies lights and fog
   * @param geometry the geometry to draw
   * @param material the material to draw it with
   * @param object the object the geometry belongs to
   * @param group the geometry group to draw, or {@code null} for all of it
   */
  public native void renderBufferDirect(
      Camera camera,
      Scene scene,
      BufferGeometry<?> geometry,
      Material material,
      Object3D object,
      Object group);

  /**
   * Sets the clear color and opacity.
   *
   * @param alpha the clear alpha
   * @param color instance of String
   */
  public native void setClearColor(String color, double alpha);

  /**
   * Sets the clear color and opacity.
   *
   * @param alpha the clear alpha
   * @param color instance of int
   */
  public native void setClearColor(int color, double alpha);

  /**
   * Sets the clear color and opacity.
   *
   * @param alpha the clear alpha
   * @param color instance of Color
   */
  public native void setClearColor(Color color, double alpha);

  /**
   * This method sets the active rendertarget. If the parameter is omitted the canvas is set as the
   * active rendertarget.
   */
  public native void setRenderTarget();

  /**
   * a 4-component vector specifying the parameters of the region.
   *
   * @param vector a Vector4
   */
  public native void setScissor(Vector4 vector);

  /**
   * Sets the scissor area from (x, y) to (x + width, y + height)
   *
   * @param x as int
   * @param y as int
   * @param width as int
   * @param height as int
   */
  public native void setScissor(double x, double y, double width, double height);

  /**
   * Resizes the output canvas to (width, height) with device pixel ratio taken into account, and
   * also sets the viewport to fit that size, starting in (0, 0). Setting updateStyle to false
   * prevents any style changes to the output canvas.
   *
   * @param width as double
   * @param height as double
   */
  public native void setSize(double width, double height);

  /**
   * Resizes the output canvas to (width, height) with device pixel ratio taken into account, and
   * also sets the viewport to fit that size, starting in (0, 0). Setting updateStyle to false
   * prevents any style changes to the output canvas.
   *
   * @param width as double
   * @param height as double
   * @param updateStyle force style update
   */
  public native void setSize(double width, double height, boolean updateStyle);

  /**
   * 4-component vector specifying the parameters of a viewport
   *
   * @param viewport as Vector4 value
   */
  public native void setViewport(Vector4 viewport);

  /**
   * Sets the viewport to render from (x, y) to (x + width, y + height).
   *
   * @param x left edge, in CSS pixels
   * @param y bottom edge, in CSS pixels
   * @param width width, in CSS pixels
   * @param height height, in CSS pixels
   */
  public native void setViewport(double x, double y, double width, double height);

  /** Compiles every material in the scene asynchronously. */
  public native Promise<Object> compileAsync(Scene scene, Camera camera);

  /** Restores the WebGL context after {@link #forceContextLoss()}. */
  public native void forceContextRestore();

  /** Resets the renderer's internal state. */
  public native void resetState();

  /** Sets the drawing buffer size in pixels, independently of the CSS size. */
  public native void setDrawingBufferSize(double width, double height, double pixelRatio);

  /** Sets the opaque-object sort function. */
  public native void setOpaqueSort(Object sortFunction);

  /** Sets the transparent-object sort function. */
  public native void setTransparentSort(Object sortFunction);

  /** Reads pixels from a render target asynchronously. */
  public native Promise<Object> readRenderTargetPixelsAsync(
      WebGLRenderTarget renderTarget, int x, int y, int width, int height, Object buffer);

  /** Supplies a native framebuffer for a render target. */
  public native void setRenderTargetFramebuffer(WebGLRenderTarget renderTarget, Object framebuffer);

  /** Supplies native textures for a render target. */
  public native void setRenderTargetTextures(WebGLRenderTarget renderTarget, Object[] textures);
}
