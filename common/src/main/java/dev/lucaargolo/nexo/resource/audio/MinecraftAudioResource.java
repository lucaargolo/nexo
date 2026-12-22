package dev.lucaargolo.nexo.resource.audio;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.audio.Audio;
import dev.lucaargolo.nexo.api.resource.audio.AudioResource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public final class MinecraftAudioResource extends AudioResource {

    private static final Map<Location, AudioResource> RESOURCE_MAP = new ConcurrentHashMap<>();

    private final boolean resolved;

    private MinecraftAudioResource(@NotNull Location location, boolean resolved, @NotNull Supplier<@NotNull Audio> supplier) {
        super(location, supplier);
        this.resolved = resolved;
    }

    @Override
    public boolean resolved() {
        return audio != null || resolved;
    }

    public static @NotNull AudioResource lookup(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        AudioResource registered = RESOURCE_MAP.get(location);
        if (registered != null) {
            return registered;
        }

        Audio loaded = Audio.load(nexo, location);
        return RESOURCE_MAP.computeIfAbsent(location, key -> new MinecraftAudioResource(
                location,
                loaded != null,
                loaded != null ? () -> loaded : () -> Audio.load(nexo, location)
        ));
    }

    public static @NotNull AudioResource register(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        return register(nexo, location, Audio.load(nexo, location));
    }

    public static @NotNull AudioResource register(
            @NotNull NexoMinecraft nexo,
            @NotNull Location location,
            byte @NotNull [] data
    ) {
        return register(nexo, location, Audio.load(nexo, location, data));
    }

    private static @NotNull AudioResource register(
            @NotNull NexoMinecraft nexo,
            @NotNull Location location,
            @Nullable Audio loaded
    ) {
        if (loaded == null) {
            throw new IllegalArgumentException("Could not load audio " + location);
        }

        AudioResource resource = new MinecraftAudioResource(location, true, () -> loaded);
        RESOURCE_MAP.put(location, resource);
        nexo.getAudioHandler().registerResource(resource);
        return resource;
    }

    public static @Nullable AudioResource getRegistered(@NotNull Location location) {
        return RESOURCE_MAP.get(location);
    }

    public static @NotNull Collection<@NotNull AudioResource> all() {
        return Collections.unmodifiableCollection(RESOURCE_MAP.values());
    }

}
