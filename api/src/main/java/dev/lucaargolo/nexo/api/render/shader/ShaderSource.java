package dev.lucaargolo.nexo.api.render.shader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.render.shader.loader.MinecraftShaderLoader;
import dev.lucaargolo.nexo.api.render.shader.loader.NexoShaderLoader;
import dev.lucaargolo.nexo.api.render.shader.loader.ShaderLoader;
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

public record ShaderSource(
        byte @NotNull [] data,
        @NotNull String vertexSource,
        @NotNull String fragmentSource,
        @NotNull Map<@NotNull String, @NotNull UniformDefault> defaults,
        @NotNull List<@NotNull String> samplers
) {

    private static final @NotNull List<ShaderLoader> LOADERS = new CopyOnWriteArrayList<>();

    static {
        registerLoader(new MinecraftShaderLoader());
        registerLoader(new NexoShaderLoader());
    }

    public ShaderSource(@NotNull String vertexSource, @NotNull String fragmentSource) {
        this(new byte[0], vertexSource, fragmentSource, Map.of(), List.of());
    }

    public ShaderSource(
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
            defaultsCopy.put(
                    Objects.requireNonNull(entry.getKey(), "default key"),
                    Objects.requireNonNull(entry.getValue(), "default value")
            );
        }
        this.defaults = Collections.unmodifiableMap(defaultsCopy);
        this.samplers = List.copyOf(Objects.requireNonNull(samplers, "samplers"));
    }

    @Override
    public byte @NotNull [] data() {
        return data.clone();
    }

    public static @Nullable ShaderSource load(@NotNull Nexo nexo, @NotNull Location path) {
        ShaderSource source = loadResource(nexo, path);
        if (source != null) {
            return source;
        }

        if (!path.path().contains("shaders/")) {
            source = loadResource(nexo, path.withPathPrefix("shaders/"));
            if (source != null) {
                return source;
            }
        }

        nexo.getLogger().debug("Could not find shader for location {}", path);
        return null;
    }

    public static @Nullable ShaderSource load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        for (ShaderLoader loader : LOADERS) {
            if (!loader.supports(path)) {
                continue;
            }
            ShaderSource source = load(loader, nexo, path, data);
            if (source != null) {
                return source;
            }
        }
        return null;
    }

    public static void registerLoader(@NotNull ShaderLoader loader) {
        LOADERS.add(Objects.requireNonNull(loader, "loader"));
    }

    private static @Nullable ShaderSource loadResource(@NotNull Nexo nexo, @NotNull Location path) {
        for (ShaderLoader loader : LOADERS) {
            for (Location resolvedPath : loader.resolve(path)) {
                byte[] data = nexo.loadResource(resolvedPath);
                if (data == null) {
                    continue;
                }
                ShaderSource source = load(loader, nexo, resolvedPath, data);
                if (source != null) {
                    return source;
                }
            }
        }
        return null;
    }

    private static @Nullable ShaderSource load(
            @NotNull ShaderLoader loader,
            @NotNull Nexo nexo,
            @NotNull Location path,
            byte @NotNull [] data
    ) {
        try {
            return loader.load(nexo, path, data);
        } catch (Exception e) {
            nexo.getLogger().error("Failed to parse shader {} with {}", path, loader.getClass().getSimpleName(), e);
            return null;
        }
    }

    public sealed interface UniformDefault permits Ints, Floats {

    }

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
