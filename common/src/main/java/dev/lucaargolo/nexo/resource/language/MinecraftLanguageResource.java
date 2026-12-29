package dev.lucaargolo.nexo.resource.language;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.language.LanguageResource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.function.Supplier;

public final class MinecraftLanguageResource extends LanguageResource {

    private final boolean resolved;

    private MinecraftLanguageResource(@NotNull Location location, boolean resolved, @NotNull Supplier<@Nullable Language> supplier) {
        super(location, supplier);
        this.resolved = resolved;
    }

    @Override
    public boolean resolved() {
        return this.language != null || this.resolved;
    }

    public static @NotNull LanguageResource lookup(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        LanguageResource registered = nexo.getResources(Resource.Type.LANGUAGE).get(location);
        if (registered != null) {
            return registered;
        }
        Map<Location, LanguageResource> cache = nexo.getResourceCache(Resource.Type.LANGUAGE);
        LanguageResource cached = cache.get(location);
        if (cached != null) {
            return cached;
        }

        Language loaded = Language.load(nexo, location);
        return cache.computeIfAbsent(location, key -> new MinecraftLanguageResource(
                location,
                loaded != null,
                loaded != null ? () -> loaded : () -> Language.load(nexo, location)
        ));
    }

    public static @NotNull LanguageResource register(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        return register(nexo, location, Language.load(nexo, location));
    }

    public static @NotNull LanguageResource register(@NotNull NexoMinecraft nexo, @NotNull Location location, byte @NotNull [] data) {
        return register(nexo, location, Language.load(nexo, location, data));
    }

    private static @NotNull LanguageResource register(@NotNull NexoMinecraft nexo, @NotNull Location location, @Nullable Language loaded) {
        if (loaded == null) {
            throw new IllegalArgumentException("Could not load language " + location);
        }

        LanguageResource resource = new MinecraftLanguageResource(location, true, () -> loaded);
        nexo.getResources(Resource.Type.LANGUAGE).put(location, resource);
        nexo.getResourceCache(Resource.Type.LANGUAGE).remove(location);
        nexo.getLanguageHandler().register(resource);
        return resource;
    }

}
