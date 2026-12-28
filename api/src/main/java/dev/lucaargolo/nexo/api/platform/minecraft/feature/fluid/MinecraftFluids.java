package dev.lucaargolo.nexo.api.platform.minecraft.feature.fluid;

import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftFluids {

    default @Nullable FluidBase empty() {
        return null;
    }

    default @Nullable FluidBase flowingLava() {
        return null;
    }

    default @Nullable FluidBase flowingWater() {
        return null;
    }

    default @Nullable FluidBase lava() {
        return null;
    }

    default @Nullable FluidBase water() {
        return null;
    }

}
