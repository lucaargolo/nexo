package dev.lucaargolo.nexo.resource.image;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.image.ImageResource;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.function.Supplier;

public final class MinecraftImageResource extends ImageResource {

    private MinecraftImageResource(@NotNull Location location, @NotNull Image image) {
        super(location, image);
    }

    private MinecraftImageResource(@NotNull Location location, @NotNull Supplier<@Nullable Image> supplier) {
        super(location, supplier);
    }

    public static @NotNull ImageResource lookup(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        ImageResource registered = nexo.getResources(Resource.Type.IMAGE).get(location);
        if (registered != null) {
            return registered;
        }
        Map<Location, ImageResource> cache = nexo.getResourceCache(Resource.Type.IMAGE);
        ImageResource cached = cache.get(location);
        if (cached != null) {
            return cached;
        }

        Image loaded = Image.load(nexo, location);
        return cache.computeIfAbsent(location, key -> loaded != null
                ? new MinecraftImageResource(location, loaded)
                : new MinecraftImageResource(location, () -> Image.load(nexo, location))
        );
    }

    public static @NotNull ImageResource register(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        return register(nexo, location, Image.load(nexo, location));
    }

    public static @NotNull ImageResource register(@NotNull NexoMinecraft nexo, @NotNull Location location, byte @NotNull [] data) {
        return register(nexo, location, Image.load(nexo, location, data));
    }

    private static @NotNull ImageResource register(@NotNull NexoMinecraft nexo, @NotNull Location location, @Nullable Image loaded) {
        if (loaded == null) {
            throw new IllegalArgumentException("Could not load image " + location);
        }

        ImageResource resource = new MinecraftImageResource(location, loaded);
        nexo.getResources(Resource.Type.IMAGE).put(location, resource);
        nexo.getResourceCache(Resource.Type.IMAGE).remove(location);
        if (nexo.getSide() == Side.CLIENT) {
            nexo.getRenderingHandler().atlasHandler().register(resource);
        }
        return resource;
    }

}
