package dev.lucaargolo.nexo.platform.minecraft.key.block;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.block.MinecraftBlockSounds;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBlockSoundsImpl implements MinecraftBlockSounds {

    private final @NotNull Key<Key.BlockSound> breakSound;
    private final @NotNull Key<Key.BlockSound> step;
    private final @NotNull Key<Key.BlockSound> place;
    private final @NotNull Key<Key.BlockSound> hit;
    private final @NotNull Key<Key.BlockSound> fall;

    public MinecraftBlockSoundsImpl(@NotNull NexoMinecraft nexo) {
        this.breakSound = nexo.createKey("minecraft", "break");
        this.step = nexo.createKey("minecraft", "step");
        this.place = nexo.createKey("minecraft", "place");
        this.hit = nexo.createKey("minecraft", "hit");
        this.fall = nexo.createKey("minecraft", "fall");
    }

    @Override
    public @NotNull Key<Key.BlockSound> breakSound() {
        return this.breakSound;
    }

    @Override
    public @NotNull Key<Key.BlockSound> step() {
        return this.step;
    }

    @Override
    public @NotNull Key<Key.BlockSound> place() {
        return this.place;
    }

    @Override
    public @NotNull Key<Key.BlockSound> hit() {
        return this.hit;
    }

    @Override
    public @NotNull Key<Key.BlockSound> fall() {
        return this.fall;
    }

}
