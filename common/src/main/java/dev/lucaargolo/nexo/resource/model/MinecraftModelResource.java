package dev.lucaargolo.nexo.resource.model;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.render.model.Model;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.function.Supplier;

public final class MinecraftModelResource extends ModelResource {

    private final boolean resolved;

    private MinecraftModelResource(@NotNull Location location, boolean resolved, @NotNull Supplier<@NotNull Model> supplier) {
        super(location, supplier);
        this.resolved = resolved;
    }

    @Override
    public boolean resolved() {
        return model != null || resolved;
    }

    public static @NotNull ModelResource lookup(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        Map<Location, ModelResource> resources = nexo.getResources(Resource.Type.MODEL);
        ModelResource registered = resources.get(location);
        if (registered != null) {
            return registered;
        }

        Model loaded = Model.load(nexo, location);
        return resources.computeIfAbsent(location, key -> new MinecraftModelResource(
                location,
                loaded != null,
                loaded != null ? () -> loaded : () -> Model.load(nexo, location)
        ));
    }

    public static @NotNull ModelResource register(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        return register(nexo, location, Model.load(nexo, location));
    }

    public static @NotNull ModelResource register(
            @NotNull NexoMinecraft nexo,
            @NotNull Location location,
            byte @NotNull [] data
    ) {
        return register(nexo, location, Model.load(nexo, location, data));
    }

    private static @NotNull ModelResource register(
            @NotNull NexoMinecraft nexo,
            @NotNull Location location,
            @Nullable Model loaded
    ) {
        if (loaded == null) {
            throw new IllegalArgumentException("Could not load model " + location);
        }

        ModelResource resource = new MinecraftModelResource(location, true, () -> loaded);
        nexo.getResources(Resource.Type.MODEL).put(location, resource);
        if (nexo.getSide() == Side.CLIENT) {
            nexo.getRenderingHandler().registerModel(resource);
        }
        return resource;
    }

}
