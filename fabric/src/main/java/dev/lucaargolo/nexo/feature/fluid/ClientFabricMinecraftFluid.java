package dev.lucaargolo.nexo.feature.fluid;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.unit.fluid.MinecraftFluidUnit;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandler;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SideExclusive(Side.CLIENT)
public final class ClientFabricMinecraftFluid extends FabricMinecraftFluid {

    public ClientFabricMinecraftFluid(@NotNull NexoMinecraft nexo, @NotNull Holder<Fluid> holder) {
        super(nexo, holder);
    }

    @Override
    public @NotNull Location sprite() {
        Fluid fluid = this.fluid();
        FluidRenderHandler handler = FluidRenderHandlerRegistry.INSTANCE.get(fluid);
        if (handler != null) {
            TextureAtlasSprite[] sprites = handler.getFluidSprites(null, null, fluid.defaultFluidState());
            if (sprites != null && sprites.length > 0 && sprites[0] != null) {
                return NexoMinecraft.id(sprites[0].contents().name());
            }
        }
        return super.sprite();
    }

    @Override
    public @NotNull Color color(@Nullable FluidUnit unit) {
        Fluid fluid = this.fluid();
        FluidRenderHandler handler = FluidRenderHandlerRegistry.INSTANCE.get(fluid);
        if (handler != null) {
            if (unit instanceof MinecraftFluidUnit minecraftFluidUnit) {
                Level level = minecraftFluidUnit.level();
                BlockPos blockPos = minecraftFluidUnit.blockPos();
                if (level != null && blockPos != null) {
                    int color = handler.getFluidColor(level, blockPos, level.getFluidState(blockPos));
                    if (color != -1) {
                        return Color.ofRgb(color);
                    }
                }
            }
            int color = handler.getFluidColor(null, null, fluid.defaultFluidState());
            if (color != -1) {
                return Color.ofRgb(color);
            }
        }
        return super.color(unit);
    }

}
