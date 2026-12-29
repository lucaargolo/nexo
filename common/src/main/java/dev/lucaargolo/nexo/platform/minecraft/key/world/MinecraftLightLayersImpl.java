package dev.lucaargolo.nexo.platform.minecraft.key.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.MinecraftLightLayers;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftLightLayersImpl implements MinecraftLightLayers {

    private final @NotNull Key<Key.LightLayer> block;
    private final @NotNull Key<Key.LightLayer> sky;

    public MinecraftLightLayersImpl(@NotNull NexoMinecraft nexo) {
        this.block = nexo.createKey("minecraft", "block");
        this.sky = nexo.createKey("minecraft", "sky");
    }

    @Override
    public @NotNull Key<Key.LightLayer> block() {
        return this.block;
    }

    @Override
    public @NotNull Key<Key.LightLayer> sky() {
        return this.sky;
    }

}
