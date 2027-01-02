package dev.lucaargolo.nexo.api;

import dev.lucaargolo.nexo.api.event.Events;
import dev.lucaargolo.nexo.api.feature.Features;
import dev.lucaargolo.nexo.api.feature.particle.Particles;
import dev.lucaargolo.nexo.api.feature.sound.Sounds;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resources;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.unit.Units;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

@ApiStatus.NonExtendable
public interface Nexo {

    @NotNull String MOD_ID = "nexo";

    @NotNull Logger logger();

    @NotNull Platform platform();

    @Nullable Mod mod(@NotNull String id);

    @NotNull Collection<@NotNull Mod> mods();

    @Nullable Universe universe(@NotNull Side side);

    @Nullable Universe universe();

    @NotNull Events events();

    @NotNull Resources resources();

    @NotNull Features features();

    @NotNull Units units();

    @NotNull Language language();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull MinecraftPlatform minecraft();

    @ApiStatus.Internal
    boolean validate(@NotNull Platform platform);

    @SuppressWarnings("unchecked")
    static <T> @NotNull Class<T> type(@NotNull Class<?> type) {
        return (Class<T>) type;
    }

    @ApiStatus.NonExtendable
    interface Platform {

        @NotNull Nexo nexo();

        @NotNull String id();

        @NotNull String name();

        @NotNull String version();

        default boolean is(@NotNull String id) {
            return id().equals(id);
        }

    }

    record Mod(
            @NotNull String value,
            @NotNull String name,
            @NotNull String description,
            @NotNull String version,
            @NotNull List<@NotNull String> authors,
            @NotNull Path path
    ) {

        public Mod {
            Objects.requireNonNull(value, "value");
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(description, "description");
            Objects.requireNonNull(version, "version");
            authors = List.copyOf(Objects.requireNonNull(authors, "authors"));
            Objects.requireNonNull(path, "path");
        }

    }

}
