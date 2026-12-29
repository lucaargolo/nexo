package dev.lucaargolo.nexo.platform.minecraft.key.render;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.render.MinecraftRenderLayers;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftRenderLayersImpl implements MinecraftRenderLayers {

    private final @NotNull Key<Key.RenderLayer> solid;
    private final @NotNull Key<Key.RenderLayer> cutout;
    private final @NotNull Key<Key.RenderLayer> cutoutMipped;
    private final @NotNull Key<Key.RenderLayer> translucent;
    private final @NotNull Key<Key.RenderLayer> tripwire;

    public MinecraftRenderLayersImpl(@NotNull NexoMinecraft nexo) {
        this.solid = nexo.createKey("minecraft", "solid");
        this.cutout = nexo.createKey("minecraft", "cutout");
        this.cutoutMipped = nexo.createKey("minecraft", "cutout_mipped");
        this.translucent = nexo.createKey("minecraft", "translucent");
        this.tripwire = nexo.createKey("minecraft", "tripwire");
    }

    @Override
    public @NotNull Key<Key.RenderLayer> solid() {
        return this.solid;
    }

    @Override
    public @NotNull Key<Key.RenderLayer> cutout() {
        return this.cutout;
    }

    @Override
    public @NotNull Key<Key.RenderLayer> cutoutMipped() {
        return this.cutoutMipped;
    }

    @Override
    public @NotNull Key<Key.RenderLayer> translucent() {
        return this.translucent;
    }

    @Override
    public @NotNull Key<Key.RenderLayer> tripwire() {
        return this.tripwire;
    }

}
