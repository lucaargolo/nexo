package dev.lucaargolo.nexo.mixin.unit;

import dev.lucaargolo.nexo.mixed.UnitCacheMixed;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({BlockEntity.class, BlockState.class, FluidState.class, CreativeModeTab.class, Entity.class, ItemStack.class, Level.class})
public abstract class UnitCacheMixin implements UnitCacheMixed {

    @Unique
    private @Nullable MinecraftUnit<?> nexo$unit;

    @Override
    public @Nullable MinecraftUnit<?> nexo$getUnit() {
        return this.nexo$unit;
    }

    @Override
    public void nexo$setUnit(@NotNull MinecraftUnit<?> unit) {
        this.nexo$unit = unit;
    }
}
