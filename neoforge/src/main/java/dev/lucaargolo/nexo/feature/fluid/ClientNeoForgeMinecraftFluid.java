package dev.lucaargolo.nexo.feature.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.unit.fluid.MinecraftFluidUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClientNeoForgeMinecraftFluid extends NeoForgeMinecraftFluid {

    public ClientNeoForgeMinecraftFluid(@NotNull NexoMinecraft nexo, @NotNull Holder<Fluid> holder) {
        super(nexo, holder);
    }

    @Override
    public @NotNull Location sprite() {
        Fluid fluid = this.fluid();
        IClientFluidTypeExtensions extensions = IClientFluidTypeExtensions.of(fluid);
        if (extensions != IClientFluidTypeExtensions.DEFAULT) {
            ResourceLocation still = extensions.getStillTexture();
            if (still != null) {
                return NexoMinecraft.id(still);
            }
        }
        return super.sprite();
    }

    @Override
    public int color(@Nullable FluidUnit unit) {
        Fluid fluid = this.fluid();
        IClientFluidTypeExtensions extensions = IClientFluidTypeExtensions.of(fluid);
        if (extensions != IClientFluidTypeExtensions.DEFAULT) {
            BlockAndTintGetter getter = null;
            BlockPos pos = null;
            FluidState state = fluid.defaultFluidState();
            if (unit instanceof MinecraftFluidUnit minecraftFluidUnit) {
                if (unit.amount() > 0) {
                    state = minecraftFluidUnit.getState();
                }
                getter = minecraftFluidUnit.level();
                pos = minecraftFluidUnit.blockPos();
            }
            int tint = extensions.getTintColor(state, getter, pos);
            return (tint & 0xFF000000) == 0 ? (0xFF000000 | tint) : tint;
        }
        return super.color(unit);
    }

}
