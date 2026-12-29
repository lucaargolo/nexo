package dev.lucaargolo.nexo.resource.font;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.font.FontResource;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.function.Supplier;

public final class MinecraftFontResource extends FontResource {

    private final boolean resolved;

    private MinecraftFontResource(@NotNull Location location, boolean resolved, @NotNull Supplier<@Nullable Font> supplier) {
        super(location, supplier);
        this.resolved = resolved;
    }

    @Override
    public boolean resolved() {
        return font != null || resolved;
    }

    public static @NotNull FontResource lookup(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        FontResource registered = nexo.getResources(Resource.Type.FONT).get(location);
        if (registered != null) {
            return registered;
        }
        Map<Location, FontResource> cache = nexo.getResourceCache(Resource.Type.FONT);
        FontResource cached = cache.get(location);
        if (cached != null) {
            return cached;
        }

        Font loaded = Font.load(nexo, location);
        return cache.computeIfAbsent(location, key -> new MinecraftFontResource(
                location,
                loaded != null,
                loaded != null ? () -> loaded : () -> Font.load(nexo, location)
        ));
    }

    public static @NotNull FontResource register(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        return register(nexo, location, Font.load(nexo, location));
    }

    public static @NotNull FontResource register(@NotNull NexoMinecraft nexo, @NotNull Location location, byte @NotNull [] data) {
        return register(nexo, location, Font.load(nexo, location, data));
    }

    private static @NotNull FontResource register(@NotNull NexoMinecraft nexo, @NotNull Location location, @Nullable Font loaded) {
        if (loaded == null) {
            throw new IllegalArgumentException("Could not load font " + location);
        }

        FontResource resource = new MinecraftFontResource(location, true, () -> loaded);
        nexo.getResources(Resource.Type.FONT).put(location, resource);
        nexo.getResourceCache(Resource.Type.FONT).remove(location);
        if (nexo.getSide() == Side.CLIENT) {
            nexo.getRenderingHandler().fontHandler().register(location, loaded);
        }
        return resource;
    }

}
