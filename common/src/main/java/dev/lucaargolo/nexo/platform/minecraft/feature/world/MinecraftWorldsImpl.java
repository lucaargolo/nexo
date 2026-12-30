package dev.lucaargolo.nexo.platform.minecraft.feature.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.MinecraftWorlds;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.feature.Feature;
import org.jetbrains.annotations.NotNull;

public final class MinecraftWorldsImpl implements MinecraftWorlds {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftWorldsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<WorldBase> overworld() {
        return get("overworld");
    }

    @Override
    public @NotNull Feature.Identity<WorldBase> theEnd() {
        return get("the_end");
    }

    @Override
    public @NotNull Feature.Identity<WorldBase> theNether() {
        return get("the_nether");
    }

    private @NotNull Feature.Identity<WorldBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.WORLD, Location.of("minecraft", id));
    }

}
