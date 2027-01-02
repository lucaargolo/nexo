package dev.lucaargolo.nexo.api.resource;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public sealed interface ResourceLoader<T> permits ResourceLoader.Standalone, ResourceLoader.Platform {

    boolean supports(@NotNull Location path);

    default @NotNull List<@NotNull String> extensions() {
        return List.of();
    }

    default @NotNull List<@NotNull Location> resolve(@NotNull Location path) {
        if (supports(path)) {
            return List.of(path);
        }

        int slash = path.path().lastIndexOf('/');
        if (path.path().indexOf('.', slash + 1) >= 0) {
            return List.of();
        }
        return extensions().stream().map(path::withPathSuffix).toList();
    }

    non-sealed interface Standalone<T> extends ResourceLoader<T> {

        @Nullable T load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception;

        default @Nullable T load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data, @NotNull Resource.Policy policy) throws Exception {
            return load(nexo, path, data);
        }

    }

    non-sealed interface Platform<T, P extends Nexo.Platform> extends ResourceLoader<T> {

        @NotNull Class<P> platform();

        default boolean supports(@NotNull P platform) {
            return true;
        }

        @Nullable T load(@NotNull Nexo nexo, @NotNull P platform, @NotNull Location path, byte @NotNull [] data) throws Exception;

        default @Nullable T load(
                @NotNull Nexo nexo,
                @NotNull P platform,
                @NotNull Location path,
                byte @NotNull [] data,
                @NotNull Resource.Policy policy
        ) throws Exception {
            return load(nexo, platform, path, data);
        }

    }

}
