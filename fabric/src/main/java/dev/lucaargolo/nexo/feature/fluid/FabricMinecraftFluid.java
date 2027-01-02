package dev.lucaargolo.nexo.feature.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.util.MinecraftLight;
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
    public @Nullable SoundUnit sound(@NotNull Key<Key.FluidSound> type, @NotNull FluidUnit unit) {
        FluidVariant variant = FluidVariant.of(this.fluid());
        if (variant.isBlank()) {
            return null;
        }
        var fluidSounds = this.nexo().minecraft().v1211().keys().fluidSound();
        if (type.equals(fluidSounds.fill())) {
            return this.wrapSound(FluidVariantAttributes.getFillSound(variant));
        }
        if (type.equals(fluidSounds.empty())) {
            return this.wrapSound(FluidVariantAttributes.getEmptySound(variant));
        }
        return null;
    }

    @Override
    public @NotNull Light light(@NotNull FluidUnit unit) {
        FluidVariant variant = FluidVariant.of(this.fluid());
        if (variant.isBlank()) {
            return Light.NONE;
        }
        return MinecraftLight.fromEmission(FluidVariantAttributes.getLuminance(variant));
    }

}
