package dev.lucaargolo.nexo.platform.minecraft.feature.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.MinecraftWorlds;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.world.MinecraftWorld;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftWorldsImpl implements MinecraftWorlds {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftWorldsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable WorldBase overworld() {
        return get("overworld");
    }

    @Override
    public @Nullable WorldBase theEnd() {
        return get("the_end");
    }

    @Override
    public @Nullable WorldBase theNether() {
        return get("the_nether");
    }

    private @Nullable WorldBase get(@NotNull String id) {
        return MinecraftWorld.reference(this.nexo, Location.of("minecraft", id));
    }

}
