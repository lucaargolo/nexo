package dev.lucaargolo.nexo.feature.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.unit.fluid.MinecraftFluidUnit;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandler;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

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
    public int color(@Nullable FluidUnit unit) {
        Fluid fluid = this.fluid();
        FluidRenderHandler handler = FluidRenderHandlerRegistry.INSTANCE.get(fluid);
        if (handler != null) {
            BlockAndTintGetter view = null;
            BlockPos pos = null;
            FluidState state = fluid.defaultFluidState();
            if (unit instanceof MinecraftFluidUnit minecraftFluidUnit) {
                if (unit.amount() > 0) {
                    state = minecraftFluidUnit.getState();
                }
                view = minecraftFluidUnit.level();
                pos = minecraftFluidUnit.blockPos();
            }
            int color = handler.getFluidColor(view, pos, state);
            if (color != -1) {
                return 0xFF000000 | color;
            }
        }
        return super.color(unit);
    }

}
