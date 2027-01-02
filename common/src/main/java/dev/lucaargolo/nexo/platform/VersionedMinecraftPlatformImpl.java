package dev.lucaargolo.nexo.platform;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public abstract class VersionedMinecraftPlatformImpl implements MinecraftPlatform.Versioned {

    protected final @NotNull NexoMinecraft nexo;
    protected final @NotNull MinecraftPlatformImpl root;

    private final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> tagMap;
    private @Nullable Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> featureMap;

    protected VersionedMinecraftPlatformImpl(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftPlatformImpl root,
            @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> tagMap
    ) {
        this.nexo = nexo;
        this.root = root;
        this.tagMap = tagMap;
    }

    private @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> featureMap() {
        if (this.featureMap == null) {
            this.featureMap = buildFeatureMap();
        }
        return this.featureMap;
    }

    @Override
    public @NotNull Nexo nexo() {
        return this.nexo;
    }

    @Override
    public @NotNull String id() {
        return this.root.id();
    }

    @Override
    public @NotNull String name() {
        return this.root.name();
    }

    @Override
    public <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Identity<T> feature(@NotNull Feature.Type<T, U> type, @NotNull Location location) {
        if (!"minecraft".equals(location.namespace())) {
            return this.nexo.features().get(type, location);
        }
        Map<String, String> map = featureMap().get(type);
        String resolved = map == null ? null : map.get(location.path());
        if (resolved == null) {
            if (map == null) {
                return this.nexo.features().get(type, location);
            }
            return Feature.Identity.unbound(type, location);
        }
        return this.nexo.features().get(type, Location.of("minecraft", resolved));
    }

    @Override
    public <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Tag tag(@NotNull Feature.Type<T, U> type, @NotNull Location location) {
        if (!"minecraft".equals(location.namespace())) {
            return Feature.Tag.of(location);
        }
        Map<String, String> map = this.tagMap.get(type);
        String resolved = map != null ? map.get(location.path()) : null;
        return Feature.Tag.of("minecraft", resolved != null ? resolved : location.path());
    }

    protected abstract @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap();

    protected static @NotNull Map<@NotNull String, @NotNull String> buildMap(
            int capacity,
            @NotNull Consumer<@NotNull Map<@NotNull String, @NotNull String>> populator
    ) {
        Map<String, String> map = new HashMap<>(capacity);
        populator.accept(map);
        return Map.copyOf(map);
    }

    protected static void putSame(@NotNull Map<@NotNull String, @NotNull String> map, @NotNull String @NotNull ... keys) {
        for (String key : keys) {
            map.put(key, key);
        }
    }

    protected static void removeAll(@NotNull Map<@NotNull String, @NotNull String> map, @NotNull String @NotNull ... keys) {
        for (String key : keys) {
            map.remove(key);
        }
    }

}
