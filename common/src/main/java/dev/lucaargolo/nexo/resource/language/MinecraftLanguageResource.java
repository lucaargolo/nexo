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
        Map<Location, LanguageResource> resources = nexo.getResources(Resource.Type.LANGUAGE);
        LanguageResource registered = resources.get(location);
        if (registered != null) {
            return registered;
        }

        Language loaded = Language.load(nexo, location);
        return resources.computeIfAbsent(location, key -> new MinecraftLanguageResource(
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
        nexo.getLanguageHandler().register(resource);
        return resource;
    }

}
