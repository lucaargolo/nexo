package dev.lucaargolo.nexo.api.resource.shader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.MinecraftShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.NexoShaderLoader;
import dev.lucaargolo.nexo.api.resource.shader.loader.ShaderLoader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public final class Shader {

    private static final @NotNull List<@NotNull ShaderLoader> LOADERS = new CopyOnWriteArrayList<>();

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

    static {
        registerLoader(new MinecraftShaderLoader());
        registerLoader(new NexoShaderLoader());
    }

    private final byte @NotNull [] data;
    private final @NotNull String vertexSource;
    private final @NotNull String fragmentSource;
    private final @NotNull Map<@NotNull String, @NotNull UniformDefault> defaults;
    private final @NotNull List<@NotNull String> samplers;

    public Shader(@NotNull String vertexSource, @NotNull String fragmentSource) {
        this(new byte[0], vertexSource, fragmentSource, Map.of(), List.of());
    }

    public Shader(
            byte @NotNull [] data,
            @NotNull String vertexSource,
            @NotNull String fragmentSource,
            @NotNull Map<@NotNull String, @NotNull UniformDefault> defaults,
            @NotNull List<@NotNull String> samplers
    ) {
        this.data = Objects.requireNonNull(data, "data").clone();
        this.vertexSource = Objects.requireNonNull(vertexSource, "vertexSource");
        this.fragmentSource = Objects.requireNonNull(fragmentSource, "fragmentSource");
        Map<String, UniformDefault> defaultsCopy = new LinkedHashMap<>();
        for (Map.Entry<String, UniformDefault> entry : Objects.requireNonNull(defaults, "defaults").entrySet()) {
            defaultsCopy.put(Objects.requireNonNull(entry.getKey(), "default key"), Objects.requireNonNull(entry.getValue(), "default value"));
        }
        this.defaults = Collections.unmodifiableMap(defaultsCopy);
        this.samplers = List.copyOf(Objects.requireNonNull(samplers, "samplers"));
    }

    public byte @NotNull [] data() {
        return data.clone();
    }

    public @NotNull String vertexSource() {
        return vertexSource;
    }

    public @NotNull String fragmentSource() {
        return fragmentSource;
    }

    public @NotNull Map<@NotNull String, @NotNull UniformDefault> defaults() {
        return defaults;
    }

    public @NotNull List<@NotNull String> samplers() {
        return samplers;
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Shader other)) {
            return false;
        }
        return Arrays.equals(data, other.data)
                && vertexSource.equals(other.vertexSource)
                && fragmentSource.equals(other.fragmentSource)
                && defaults.equals(other.defaults)
                && samplers.equals(other.samplers);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(vertexSource, fragmentSource, defaults, samplers);
        return 31 * result + Arrays.hashCode(data);
    }

    @Override
    public @NotNull String toString() {
        return "Shader[bytes=" + data.length + ", defaults=" + defaults.size() + ", samplers=" + samplers.size() + "]";
    }

    public static @Nullable Shader load(@NotNull Nexo nexo, @NotNull Location path) {
        return ResourceLoader.load(nexo, path, "shaders/", "shader", LOADERS);
    }

    public static @Nullable Shader load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        return ResourceLoader.load(nexo, path, data, "shader", LOADERS, false);
    }

    public static void registerLoader(@NotNull ShaderLoader loader) {
        LOADERS.add(Objects.requireNonNull(loader, "loader"));
    }

    public sealed interface UniformDefault permits Ints, Floats {}

    public static final class Ints implements UniformDefault {

        private final int @NotNull [] values;

        public Ints(int @NotNull ... values) {
            this.values = Objects.requireNonNull(values, "values").clone();
        }

        public int @NotNull [] values() {
            return values.clone();
        }

        @Override
        public boolean equals(@Nullable Object o) {
            return this == o || (o instanceof Ints other && Arrays.equals(values, other.values));
        }

        @Override
        public int hashCode() {
            return Arrays.hashCode(values);
        }

        @Override
        public @NotNull String toString() {
            return "Ints" + Arrays.toString(values);
        }

    }

    public static final class Floats implements UniformDefault {

        private final float @NotNull [] values;

        public Floats(float @NotNull ... values) {
            this.values = Objects.requireNonNull(values, "values").clone();
        }

        public float @NotNull [] values() {
            return values.clone();
        }

        @Override
        public boolean equals(@Nullable Object o) {
            return this == o || (o instanceof Floats other && Arrays.equals(values, other.values));
        }

        @Override
        public int hashCode() {
            return Arrays.hashCode(values);
        }

        @Override
        public @NotNull String toString() {
            return "Floats" + Arrays.toString(values);
        }

    }

}
