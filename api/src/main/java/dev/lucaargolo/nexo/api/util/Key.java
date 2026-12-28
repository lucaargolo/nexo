package dev.lucaargolo.nexo.api.util;

import dev.lucaargolo.nexo.api.Nexo;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public final class Key<T> extends Location {

    private static final @NotNull Map<String, Map<String, Key<?>>> CACHE = new ConcurrentHashMap<>();

    private Key(@NotNull String namespace, @NotNull String path) {
        super(namespace, path);
    }

    public @NotNull Class<Key<T>> type() {
        return Nexo.type(Key.class);
    }

    @ApiStatus.Internal
    public static <T> @NotNull Key<T> create(@NotNull String namespace, @NotNull String path) {
        Objects.requireNonNull(namespace, "namespace");
        Objects.requireNonNull(path, "path");
        if (!Location.valid(namespace, false) || !Location.valid(path, true)) {
            throw new IllegalArgumentException("Invalid key: " + namespace + ":" + path);
        }
        Key<?> key = CACHE
            .computeIfAbsent(namespace, ns -> new ConcurrentHashMap<>())
            .computeIfAbsent(path, p -> new Key<>(namespace, path));
        Class<Key<T>> type = Nexo.type(Key.class);
        return type.cast(key);
    }

    @ApiStatus.Internal
    public static <T> @NotNull Key<T> create(@NotNull Location location) {
        Objects.requireNonNull(location, "location");
        if (location instanceof Key<?> key) {
            Class<Key<T>> type = Nexo.type(Key.class);
            return type.cast(key);
        }
        return create(location.namespace(), location.path());
    }

    public interface BlockShape { }

    public interface BlockSound { }

    public interface FluidSound { }

    public interface SoundChannel { }

    public interface BiomeColor { }

    public interface BiomeSound { }

    public interface BiomePrecipitation { }

    public interface SpawnCategory { }

    public interface RenderLayer { }

    public interface ModelTransform { }

    public interface ModelLight { }

    public interface LightLayer { }

    public interface Signal { }

}
