package dev.lucaargolo.nexo.platform.minecraft.key.render;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.render.MinecraftModelLights;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftModelLightsImpl implements MinecraftModelLights {

    private final @NotNull Key<Key.ModelLight> gui;
    private final @NotNull Key<Key.ModelLight> block;

    public MinecraftModelLightsImpl(@NotNull NexoMinecraft nexo) {
        this.gui = nexo.createKey("minecraft", "gui");
        this.block = nexo.createKey("minecraft", "block");
    }

    @Override
    public @NotNull Key<Key.ModelLight> gui() {
        return this.gui;
    }

    @Override
    public @NotNull Key<Key.ModelLight> block() {
        return this.block;
    }

}
