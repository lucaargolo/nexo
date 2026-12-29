package dev.lucaargolo.nexo.platform.minecraft.key.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.fluid.MinecraftFluidSounds;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftFluidSoundsImpl implements MinecraftFluidSounds {

    private final @NotNull Key<Key.FluidSound> fill;
    private final @NotNull Key<Key.FluidSound> empty;
    private final @NotNull Key<Key.FluidSound> vaporize;

    public MinecraftFluidSoundsImpl(@NotNull NexoMinecraft nexo) {
        this.fill = nexo.createKey("minecraft", "fill");
        this.empty = nexo.createKey("minecraft", "empty");
        this.vaporize = nexo.createKey("minecraft", "vaporize");
    }

    @Override
    public @NotNull Key<Key.FluidSound> fill() {
        return this.fill;
    }

    @Override
    public @NotNull Key<Key.FluidSound> empty() {
        return this.empty;
    }

    @Override
    public @NotNull Key<Key.FluidSound> vaporize() {
        return this.vaporize;
    }

}
