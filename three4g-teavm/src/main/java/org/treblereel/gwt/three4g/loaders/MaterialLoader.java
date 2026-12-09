package org.treblereel.gwt.three4g.loaders;

import jsinterop.annotations.JsConstructor;
import jsinterop.annotations.JsType;
import jsinterop.base.JsPropertyMap;
import org.treblereel.gwt.three4g.loaders.managers.LoadingManager;
import org.treblereel.gwt.three4g.materials.Material;
import org.treblereel.gwt.three4g.textures.Texture;

/**
 * A loader for loading a Material in JSON format. This uses the FileLoader internally for loading
 * files.
 *
 * @author Dmitrii Tikhomirov Created by treblereel on 4/26/18.
 */
@JsType(isNative = true, namespace = "THREE")
public class MaterialLoader extends Loader<MaterialLoader, Material> {

  /** The textures materials may use, by name. See {@link #setTextures}. */
  public JsPropertyMap<Texture> textures;

  @JsConstructor
  public MaterialLoader() {}

  @JsConstructor
  public MaterialLoader(LoadingManager loadingManager) {}

  /**
   * Supplies the textures materials refer to by name. Material JSON does not embed textures, so set
   * them before loading.
   *
   * @param textures the textures, by name
   * @return this loader
   */
  public native MaterialLoader setTextures(JsPropertyMap<Texture> textures);
}
