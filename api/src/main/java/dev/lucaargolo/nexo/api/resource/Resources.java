package dev.lucaargolo.nexo.api.resource;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

@ApiStatus.NonExtendable
public interface Resources {

    byte @Nullable [] read(@NotNull Location location);

    default @Nullable <V> V load(@NotNull Resource.Type<V> type, @NotNull Location location) {
        return load(type, location, Resource.Options.DEFAULT);
    }

    default @Nullable <V> V load(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Nexo.Platform platform) {
        return load(type, location, Resource.Options.of(platform));
    }

    @Nullable <V> V load(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Resource.Options options);

    default @Nullable <V> Resource<V> get(@NotNull Resource.Type<V> type, @NotNull Location location) {
        return get(type, location, Resource.Options.DEFAULT);
    }

    default @Nullable <V> Resource<V> get(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Nexo.Platform platform) {
        return get(type, location, Resource.Options.of(platform));
    }

    @Nullable <V> Resource<V> get(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Resource.Options options);

    default @NotNull <V> Resource<V> register(@NotNull Resource.Type<V> type, @NotNull Location location) {
        return register(type, location, Resource.Options.DEFAULT);
    }

    default @NotNull <V> Resource<V> register(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Nexo.Platform platform) {
        return register(type, location, Resource.Options.of(platform));
    }

    @NotNull <V> Resource<V> register(@NotNull Resource.Type<V> type, @NotNull Location location, @NotNull Resource.Options options);

    <V> void registerLoader(@NotNull Resource.Type<V> type, @NotNull ResourceLoader<V> loader);

    <V> @NotNull List<@NotNull ResourceLoader<V>> loaders(@NotNull Resource.Type<V> type);

}
