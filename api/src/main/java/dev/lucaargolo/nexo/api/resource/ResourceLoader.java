package dev.lucaargolo.nexo.api.resource;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public interface ResourceLoader<T> {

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

    @Nullable T load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception;

    default @Nullable T load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data, @NotNull Resource.Policy policy) throws Exception {
        return load(nexo, path, data);
    }

    static <V> @Nullable V load(@NotNull Nexo nexo, @NotNull Resource.Type<V> type, @NotNull Location path) {
        return load(nexo, type, path, Resource.Policy.LENIENT);
    }

    static <V> @Nullable V load(@NotNull Nexo nexo, @NotNull Resource.Type<V> type, @NotNull Location path, @NotNull Resource.Policy policy) {
        return load(nexo, path, type.prefixes(), type.name(), nexo.getLoaders(type), policy);
    }

    static <V> @Nullable V load(@NotNull Nexo nexo, @NotNull Resource.Type<V> type, @NotNull Location path, byte @NotNull [] data) {
        return load(nexo, type, path, data, Resource.Policy.LENIENT);
    }

    static <V> @Nullable V load(@NotNull Nexo nexo, @NotNull Resource.Type<V> type, @NotNull Location path, byte @NotNull [] data, @NotNull Resource.Policy policy) {
        return load(nexo, path, data, type.name(), nexo.getLoaders(type), type.fallbackAll(), policy);
    }

    static <T> @Nullable T load(
            @NotNull Nexo nexo,
            @NotNull Location path,
            @NotNull List<@NotNull String> prefixes,
            @NotNull String kind,
            @NotNull List<? extends ResourceLoader<T>> loaders
    ) {
        return load(nexo, path, prefixes, kind, loaders, Resource.Policy.LENIENT);
    }

    static <T> @Nullable T load(
            @NotNull Nexo nexo,
            @NotNull Location path,
            @NotNull List<@NotNull String> prefixes,
            @NotNull String kind,
            @NotNull List<? extends ResourceLoader<T>> loaders,
            @NotNull Resource.Policy policy
    ) {
        List<Exception> failures = new ArrayList<>();
        T resource = loadResource(nexo, path, kind, loaders, policy, failures);
        if (resource != null) {
            return resource;
        }

        for (String prefix : prefixes) {
            if (!path.path().startsWith(prefix)) {
                resource = loadResource(nexo, path.withPathPrefix(prefix), kind, loaders, policy, failures);
                if (resource != null) {
                    return resource;
                }
            }
        }

        if (policy == Resource.Policy.STRICT && !failures.isEmpty()) {
            throw new IllegalStateException("Failed to parse " + kind + " " + path, failures.getFirst());
        }

        nexo.getLogger().debug("Could not find {} for location {}", kind, path);
        return null;
    }

    static <T> @Nullable T load(
            @NotNull Nexo nexo,
            @NotNull Location path,
            byte @NotNull [] data,
            @NotNull String kind,
            @NotNull List<? extends ResourceLoader<T>> loaders,
            boolean fallbackAll
    ) {
        return load(nexo, path, data, kind, loaders, fallbackAll, Resource.Policy.LENIENT);
    }

    static <T> @Nullable T load(
            @NotNull Nexo nexo,
            @NotNull Location path,
            byte @NotNull [] data,
            @NotNull String kind,
            @NotNull List<? extends ResourceLoader<T>> loaders,
            boolean fallbackAll,
            @NotNull Resource.Policy policy
    ) {
        List<Exception> failures = new ArrayList<>();
        for (ResourceLoader<T> loader : loaders) {
            if (!loader.supports(path)) {
                continue;
            }
            T resource = tryLoad(loader, nexo, path, data, kind, fallbackAll, policy, failures);
            if (resource != null) {
                return resource;
            }
        }
        if (fallbackAll) {
            for (ResourceLoader<T> loader : loaders) {
                T resource = tryLoad(loader, nexo, path, data, kind, true, policy, failures);
                if (resource != null) {
                    return resource;
                }
            }
        }
        if (policy == Resource.Policy.STRICT && !failures.isEmpty()) {
            throw new IllegalStateException("Failed to parse " + kind + " " + path, failures.getFirst());
        }
        return null;
    }

    private static <T> @Nullable T loadResource(
            @NotNull Nexo nexo,
            @NotNull Location path,
            @NotNull String kind,
            @NotNull List<? extends ResourceLoader<T>> loaders,
            @NotNull Resource.Policy policy,
            @NotNull List<@NotNull Exception> failures
    ) {
        for (ResourceLoader<T> loader : loaders) {
            for (Location resolvedPath : loader.resolve(path)) {
                byte[] data = nexo.loadResource(resolvedPath);
                if (data == null) {
                    continue;
                }
                T resource = tryLoad(loader, nexo, resolvedPath, data, kind, false, policy, failures);
                if (resource != null) {
                    return resource;
                }
            }
        }
        return null;
    }

    private static <T> @Nullable T tryLoad(
            @NotNull ResourceLoader<T> loader,
            @NotNull Nexo nexo,
            @NotNull Location path,
            byte @NotNull [] data,
            @NotNull String kind,
            boolean debugOnly,
            @NotNull Resource.Policy policy,
            @NotNull List<@NotNull Exception> failures
    ) {
        try {
            return loader.load(nexo, path, data, policy);
        } catch (Exception e) {
            if (policy == Resource.Policy.STRICT) {
                failures.add(e);
            }
            if (debugOnly) {
                nexo.getLogger().debug("Failed to parse {} {} with {}: {}", kind, path, loader.getClass().getSimpleName(), e.getMessage());
            } else {
                nexo.getLogger().error("Failed to parse {} {} with {}", kind, path, loader.getClass().getSimpleName(), e);
            }
            return null;
        }
    }

}
