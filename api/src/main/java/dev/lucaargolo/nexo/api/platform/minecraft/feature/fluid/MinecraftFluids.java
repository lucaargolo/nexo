package dev.lucaargolo.nexo.api.platform.minecraft.feature.fluid;

import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftFluids {

    default @NotNull Feature.Identity<FluidBase> empty() {
        return Feature.Identity.unbound(Feature.Type.FLUID, Location.of("minecraft", "empty"));
    }

    default @NotNull Feature.Identity<FluidBase> flowingLava() {
        return Feature.Identity.unbound(Feature.Type.FLUID, Location.of("minecraft", "flowing_lava"));
    }

    default @NotNull Feature.Identity<FluidBase> flowingWater() {
        return Feature.Identity.unbound(Feature.Type.FLUID, Location.of("minecraft", "flowing_water"));
    }

    default @NotNull Feature.Identity<FluidBase> lava() {
        return Feature.Identity.unbound(Feature.Type.FLUID, Location.of("minecraft", "lava"));
    }

    default @NotNull Feature.Identity<FluidBase> water() {
        return Feature.Identity.unbound(Feature.Type.FLUID, Location.of("minecraft", "water"));
    }

}
