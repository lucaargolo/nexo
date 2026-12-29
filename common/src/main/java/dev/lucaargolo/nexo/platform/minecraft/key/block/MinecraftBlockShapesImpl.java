package dev.lucaargolo.nexo.platform.minecraft.key.block;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.block.MinecraftBlockShapes;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBlockShapesImpl implements MinecraftBlockShapes {

    private final @NotNull Key<Key.BlockShape> outline;
    private final @NotNull Key<Key.BlockShape> collision;
    private final @NotNull Key<Key.BlockShape> occlusion;
    private final @NotNull Key<Key.BlockShape> support;
    private final @NotNull Key<Key.BlockShape> visual;
    private final @NotNull Key<Key.BlockShape> interaction;

    public MinecraftBlockShapesImpl(@NotNull NexoMinecraft nexo) {
        this.outline = nexo.createKey("minecraft", "outline");
        this.collision = nexo.createKey("minecraft", "collision");
        this.occlusion = nexo.createKey("minecraft", "occlusion");
        this.support = nexo.createKey("minecraft", "support");
        this.visual = nexo.createKey("minecraft", "visual");
        this.interaction = nexo.createKey("minecraft", "interaction");
    }

    @Override
    public @NotNull Key<Key.BlockShape> outline() {
        return this.outline;
    }

    @Override
    public @NotNull Key<Key.BlockShape> collision() {
        return this.collision;
    }

    @Override
    public @NotNull Key<Key.BlockShape> occlusion() {
        return this.occlusion;
    }

    @Override
    public @NotNull Key<Key.BlockShape> support() {
        return this.support;
    }

    @Override
    public @NotNull Key<Key.BlockShape> visual() {
        return this.visual;
    }

    @Override
    public @NotNull Key<Key.BlockShape> interaction() {
        return this.interaction;
    }

}
