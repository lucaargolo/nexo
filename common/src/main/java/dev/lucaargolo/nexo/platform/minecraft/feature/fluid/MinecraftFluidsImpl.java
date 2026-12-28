package dev.lucaargolo.nexo.platform.minecraft.feature.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.fluid.MinecraftFluids;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftFluidsImpl implements MinecraftFluids {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftFluidsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable FluidBase empty() {
        return get("empty");
    }

    @Override
    public @Nullable FluidBase flowingLava() {
        return get("flowing_lava");
    }

    @Override
    public @Nullable FluidBase flowingWater() {
        return get("flowing_water");
    }

    @Override
    public @Nullable FluidBase lava() {
        return get("lava");
    }

    @Override
    public @Nullable FluidBase water() {
        return get("water");
    }

    private @Nullable FluidBase get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", id));
    }

}
