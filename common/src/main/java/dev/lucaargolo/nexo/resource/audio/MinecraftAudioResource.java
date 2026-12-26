package dev.lucaargolo.nexo.resource.audio;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.audio.Audio;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.audio.AudioResource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.function.Supplier;

public final class MinecraftAudioResource extends AudioResource {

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
        Map<Location, AudioResource> resources = nexo.getResources(Resource.Type.AUDIO);
        AudioResource registered = resources.get(location);
        if (registered != null) {
            return registered;
        }

        Audio loaded = Audio.load(nexo, location);
        return resources.computeIfAbsent(location, key -> new MinecraftAudioResource(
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
        nexo.getResources(Resource.Type.AUDIO).put(location, resource);
        nexo.getAudioHandler().registerResource(resource);
        return resource;
    }

}
