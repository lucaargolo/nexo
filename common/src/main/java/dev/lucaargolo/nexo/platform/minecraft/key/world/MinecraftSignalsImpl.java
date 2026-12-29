package dev.lucaargolo.nexo.platform.minecraft.key.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.MinecraftSignals;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftSignalsImpl implements MinecraftSignals {

    private final @NotNull Key<Key.Signal> redstoneWeak;
    private final @NotNull Key<Key.Signal> redstoneStrong;
    private final @NotNull Key<Key.Signal> analog;

    public MinecraftSignalsImpl(@NotNull NexoMinecraft nexo) {
        this.redstoneWeak = nexo.createKey("minecraft", "redstone_weak");
        this.redstoneStrong = nexo.createKey("minecraft", "redstone_strong");
        this.analog = nexo.createKey("minecraft", "analog");
    }

    @Override
    public @NotNull Key<Key.Signal> redstoneWeak() {
        return this.redstoneWeak;
    }

    @Override
    public @NotNull Key<Key.Signal> redstoneStrong() {
        return this.redstoneStrong;
    }

    @Override
    public @NotNull Key<Key.Signal> analog() {
        return this.analog;
    }

}
