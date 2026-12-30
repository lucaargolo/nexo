package dev.lucaargolo.nexo.platform.minecraft.feature.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.fluid.MinecraftFluids;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftFluidsImpl implements MinecraftFluids {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftFluidsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<FluidBase> empty() {
        return get("empty");
    }

    @Override
    public @NotNull Feature.Identity<FluidBase> flowingLava() {
        return get("flowing_lava");
    }

    @Override
    public @NotNull Feature.Identity<FluidBase> flowingWater() {
        return get("flowing_water");
    }

    @Override
    public @NotNull Feature.Identity<FluidBase> lava() {
        return get("lava");
    }

    @Override
    public @NotNull Feature.Identity<FluidBase> water() {
        return get("water");
    }

    private @NotNull Feature.Identity<FluidBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", id));
    }

}
