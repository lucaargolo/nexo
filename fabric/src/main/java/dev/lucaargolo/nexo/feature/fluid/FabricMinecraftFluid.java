package dev.lucaargolo.nexo.feature.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariantAttributes;
import net.minecraft.core.Holder;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FabricMinecraftFluid extends MinecraftFluid {

    public FabricMinecraftFluid(@NotNull NexoMinecraft nexo, @NotNull Holder<Fluid> holder) {
        super(nexo, holder);
    }

    @Override
    public @Nullable SoundBase fillSound() {
        FluidVariant variant = FluidVariant.of(this.fluid());
        return variant.isBlank() ? null : this.wrapSound(FluidVariantAttributes.getFillSound(variant));
    }

    @Override
    public @Nullable SoundBase emptySound() {
        FluidVariant variant = FluidVariant.of(this.fluid());
        return variant.isBlank() ? null : this.wrapSound(FluidVariantAttributes.getEmptySound(variant));
    }

}
