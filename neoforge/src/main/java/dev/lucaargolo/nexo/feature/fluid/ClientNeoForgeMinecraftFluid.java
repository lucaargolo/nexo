package dev.lucaargolo.nexo.feature.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.unit.fluid.MinecraftFluidUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SideExclusive(Side.CLIENT)
public final class ClientNeoForgeMinecraftFluid extends NeoForgeMinecraftFluid {

    public ClientNeoForgeMinecraftFluid(@NotNull NexoMinecraft nexo, @NotNull Holder<Fluid> holder) {
        super(nexo, holder);
    }

    @Override
    public @NotNull Location sprite() {
        Fluid fluid = this.fluid();
        IClientFluidTypeExtensions extensions = extensions(fluid);
        if (extensions != IClientFluidTypeExtensions.DEFAULT) {
            @Nullable ResourceLocation still = extensions.getStillTexture();
            if (still != null) {
                return NexoMinecraft.id(still);
            }
        }
        return super.sprite();
    }

    @Override
    public @NotNull Color color(@NotNull FluidUnit unit) {
        Fluid fluid = this.fluid();
        IClientFluidTypeExtensions extensions = extensions(fluid);
        if (extensions != IClientFluidTypeExtensions.DEFAULT) {
            if (unit instanceof MinecraftFluidUnit minecraftFluidUnit) {
                Level level = minecraftFluidUnit.level();
                BlockPos blockPos = minecraftFluidUnit.blockPos();
                if (level != null && blockPos != null) {
                    int tint = extensions.getTintColor(level.getFluidState(blockPos), level, blockPos);
                    return (tint & 0xFF000000) == 0 ? Color.ofRgb(tint) : Color.ofArgb(tint);
                }
            }
            int tint = extensions.getTintColor();
            return (tint & 0xFF000000) == 0 ? Color.ofRgb(tint) : Color.ofArgb(tint);
        }
        return super.color(unit);
    }

    private static @NotNull IClientFluidTypeExtensions extensions(@NotNull Fluid fluid) {
        try {
            return IClientFluidTypeExtensions.of(fluid);
        } catch (NullPointerException ignored) {
            return IClientFluidTypeExtensions.DEFAULT;
        }
    }

}
