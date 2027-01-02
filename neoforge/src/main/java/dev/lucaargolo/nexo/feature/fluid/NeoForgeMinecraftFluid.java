package dev.lucaargolo.nexo.feature.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import dev.lucaargolo.nexo.util.MinecraftLight;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class NeoForgeMinecraftFluid extends MinecraftFluid {

    public NeoForgeMinecraftFluid(@NotNull NexoMinecraft nexo, @NotNull Holder<Fluid> holder) {
        super(nexo, holder);
    }

    @Override
    public @Nullable SoundUnit sound(@NotNull Key<Key.FluidSound> type, @NotNull FluidUnit unit) {
        var fluidSounds = this.nexo().minecraft().v1211().keys().fluidSound();
        if (type.equals(fluidSounds.fill())) {
            return this.wrapSound(this.fluid().getFluidType().getSound(SoundActions.BUCKET_FILL));
        }
        if (type.equals(fluidSounds.empty())) {
            return this.wrapSound(this.fluid().getFluidType().getSound(SoundActions.BUCKET_EMPTY));
        }
        if (type.equals(fluidSounds.vaporize())) {
            return this.wrapSound(this.fluid().getFluidType().getSound(SoundActions.FLUID_VAPORIZE));
        }
        return null;
    }

    @Override
    public boolean evaporates(@NotNull WorldUnit world) {
        if (world instanceof MinecraftWorldUnit mcWorld) {
            Level live = mcWorld.liveLevel();
            if (live != null) {
                return this.fluid().getFluidType().isVaporizedOnPlacement(live, BlockPos.ZERO, new FluidStack(this.fluid(), FluidType.BUCKET_VOLUME));
            }
        }
        return super.evaporates(world);
    }

    @Override
    public @NotNull Light light(@NotNull FluidUnit unit) {
        return MinecraftLight.fromEmission(this.fluid().getFluidType().getLightLevel());
    }

}
