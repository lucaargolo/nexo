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
