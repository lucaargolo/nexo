package dev.lucaargolo.nexo.api.render.shader;

import org.jetbrains.annotations.NotNull;

/**
 * Stable GLSL identifiers supplied or understood by every Nexo rendering
 * backend. Uniform names follow ShaderToy's {@code i*} convention; vertex
 * inputs use semantic {@code a*} names and are mapped to backend attributes.
 */
public final class ShaderBuiltins {

    public static final @NotNull String POSITION = "aPosition";
    public static final @NotNull String COLOR = "aColor";
    public static final @NotNull String TEX_COORD_0 = "aTexCoord0";
    public static final @NotNull String TEX_COORD_1 = "aTexCoord1";
    public static final @NotNull String TEX_COORD_2 = "aTexCoord2";
    public static final @NotNull String NORMAL = "aNormal";

    /** {@code mat4}: transforms Nexo vertex positions into view space. */
    public static final @NotNull String MODEL_VIEW = "iModelView";
    /** {@code mat4}: transforms view-space positions into clip space. */
    public static final @NotNull String PROJECTION = "iProjection";
    /** {@code mat4}: transforms primary texture coordinates. */
    public static final @NotNull String TEXTURE_MATRIX = "iTextureMatrix";
    /** {@code vec4}: global RGBA color multiplier. */
    public static final @NotNull String COLOR_MODULATOR = "iColorModulator";
    /** {@code vec3}: per-draw model or chunk origin offset. */
    public static final @NotNull String MODEL_OFFSET = "iModelOffset";
    /** {@code vec3}: viewport width, height, and pixel aspect ratio. */
    public static final @NotNull String RESOLUTION = "iResolution";
    /** {@code float}: seconds elapsed since the renderer started. */
    public static final @NotNull String TIME = "iTime";
    /** {@code float}: seconds elapsed since the previous rendered frame. */
    public static final @NotNull String TIME_DELTA = "iTimeDelta";
    /** {@code int}: rendered frame index. */
    public static final @NotNull String FRAME = "iFrame";

    /** {@code vec4}: current fog RGBA color. */
    public static final @NotNull String FOG_COLOR = "iFogColor";
    /** {@code float}: distance where fog begins. */
    public static final @NotNull String FOG_START = "iFogStart";
    /** {@code float}: distance where fog reaches full density. */
    public static final @NotNull String FOG_END = "iFogEnd";
    /** {@code int}: fog distance shape identifier (0 = sphere, 1 = cylinder). */
    public static final @NotNull String FOG_SHAPE = "iFogShape";

    /** {@code vec3}: primary directional light vector. */
    public static final @NotNull String LIGHT_0_DIRECTION = "iLight0Direction";
    /** {@code vec3}: secondary directional light vector. */
    public static final @NotNull String LIGHT_1_DIRECTION = "iLight1Direction";
    /** {@code float}: current line width in pixels. */
    public static final @NotNull String LINE_WIDTH = "iLineWidth";
    /** {@code float}: overlay/glint effect alpha strength. */
    public static final @NotNull String EFFECT_ALPHA = "iEffectAlpha";
    /** {@code ivec3}: integer block coordinates of the active camera. */
    public static final @NotNull String CAMERA_BLOCK_POS = "iCameraBlockPos";
    /** {@code vec3}: fractional camera offset within the camera block. */
    public static final @NotNull String CAMERA_OFFSET = "iCameraOffset";

    public static final @NotNull String CHANNEL_0 = "iChannel0";
    public static final @NotNull String CHANNEL_1 = "iChannel1";
    public static final @NotNull String CHANNEL_2 = "iChannel2";
    public static final @NotNull String CHANNEL_3 = "iChannel3";

    private ShaderBuiltins() {

    }

}
