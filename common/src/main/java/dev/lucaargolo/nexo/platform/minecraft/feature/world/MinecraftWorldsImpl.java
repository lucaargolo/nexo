package dev.lucaargolo.nexo.platform.minecraft.feature.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.MinecraftWorlds;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.world.MinecraftWorld;
import org.jetbrains.annotations.NotNull;

public final class MinecraftWorldsImpl implements MinecraftWorlds {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftWorldsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull WorldBase overworld() {
        return get("overworld");
    }

    @Override
    public @NotNull WorldBase theEnd() {
        return get("the_end");
    }

    @Override
    public @NotNull WorldBase theNether() {
        return get("the_nether");
    }

    private @NotNull WorldBase get(@NotNull String id) {
        return MinecraftWorld.reference(this.nexo, Location.of("minecraft", id));
    }

}
