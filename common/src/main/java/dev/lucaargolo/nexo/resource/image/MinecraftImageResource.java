package dev.lucaargolo.nexo.resource.image;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.render.image.Image;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.ImageResource;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.function.Supplier;

public final class MinecraftImageResource extends ImageResource {

    private final boolean resolved;

    private MinecraftImageResource(@NotNull Location location, boolean resolved, @NotNull Supplier<@NotNull Image> supplier) {
        super(location, supplier);
        this.resolved = resolved;
    }

    @Override
    public boolean resolved() {
        return image != null || resolved;
    }

    public static @NotNull ImageResource lookup(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        Map<Location, ImageResource> resources = nexo.getResources(Resource.Type.IMAGE);
        ImageResource registered = resources.get(location);
        if (registered != null) {
            return registered;
        }

        Image loaded = Image.load(nexo, location);
        return resources.computeIfAbsent(location, key -> new MinecraftImageResource(
                location,
                loaded != null,
                loaded != null ? () -> loaded : () -> Image.load(nexo, location)
        ));
    }

    public static @NotNull ImageResource register(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        return register(nexo, location, Image.load(nexo, location));
    }

    public static @NotNull ImageResource register(
            @NotNull NexoMinecraft nexo,
            @NotNull Location location,
            byte @NotNull [] data
    ) {
        return register(nexo, location, Image.load(nexo, location, data));
    }

    private static @NotNull ImageResource register(
            @NotNull NexoMinecraft nexo,
            @NotNull Location location,
            @Nullable Image loaded
    ) {
        if (loaded == null) {
            throw new IllegalArgumentException("Could not load image " + location);
        }

        ImageResource resource = new MinecraftImageResource(location, true, () -> loaded);
        nexo.getResources(Resource.Type.IMAGE).put(location, resource);
        if (nexo.getSide() == Side.CLIENT) {
            nexo.getRenderingHandler().atlasHandler().register(resource);
        }
        return resource;
    }

}
