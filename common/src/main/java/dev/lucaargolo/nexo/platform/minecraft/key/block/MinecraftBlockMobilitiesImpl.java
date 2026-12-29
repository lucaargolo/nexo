package dev.lucaargolo.nexo.platform.minecraft.key.block;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.block.MinecraftBlockMobilities;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBlockMobilitiesImpl implements MinecraftBlockMobilities {

    private final @NotNull Key<Key.BlockMobility> normal;
    private final @NotNull Key<Key.BlockMobility> destroy;
    private final @NotNull Key<Key.BlockMobility> block;
    private final @NotNull Key<Key.BlockMobility> ignore;
    private final @NotNull Key<Key.BlockMobility> pushOnly;

    public MinecraftBlockMobilitiesImpl(@NotNull NexoMinecraft nexo) {
        this.normal = nexo.createKey("minecraft", "normal");
        this.destroy = nexo.createKey("minecraft", "destroy");
        this.block = nexo.createKey("minecraft", "block");
        this.ignore = nexo.createKey("minecraft", "ignore");
        this.pushOnly = nexo.createKey("minecraft", "push_only");
    }

    @Override
    public @NotNull Key<Key.BlockMobility> normal() {
        return this.normal;
    }

    @Override
    public @NotNull Key<Key.BlockMobility> destroy() {
        return this.destroy;
    }

    @Override
    public @NotNull Key<Key.BlockMobility> block() {
        return this.block;
    }

    @Override
    public @NotNull Key<Key.BlockMobility> ignore() {
        return this.ignore;
    }

    @Override
    public @NotNull Key<Key.BlockMobility> pushOnly() {
        return this.pushOnly;
    }

}
