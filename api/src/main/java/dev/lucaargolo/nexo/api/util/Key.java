package dev.lucaargolo.nexo.api.util;

import dev.lucaargolo.nexo.api.Nexo;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public final class Key<T> extends Location {

    private Key(@NotNull String namespace, @NotNull String path) {
        super(namespace, path);
    }

    public @NotNull Class<Key<T>> type() {
        return Nexo.type(Key.class);
    }

    @ApiStatus.Internal
    public static <T> @NotNull Key<T> create(@NotNull Nexo.Platform platform, @NotNull String namespace, @NotNull String path) {
        Objects.requireNonNull(platform, "platform");
        Objects.requireNonNull(namespace, "namespace");
        Objects.requireNonNull(path, "path");
        if (!platform.nexo().validate(platform)) {
            throw new IllegalStateException("Platform " + platform + " is not valid for current Nexo instance");
        }
        if (!Location.valid(namespace, false) || !Location.valid(path, true)) {
            throw new IllegalArgumentException("Invalid key: " + namespace + ":" + path);
        }
        return new Key<>(namespace, path);
    }

    @ApiStatus.Internal
    public static <T> @NotNull Key<T> create(@NotNull Nexo.Platform platform, @NotNull Location location) {
        Objects.requireNonNull(location, "location");
        return create(platform, location.namespace(), location.path());
    }

    public interface BlockShape { }

    public interface BlockSound { }

    public interface BlockColor { }

    public interface BlockMobility { }

    public interface ItemRarity { }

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
