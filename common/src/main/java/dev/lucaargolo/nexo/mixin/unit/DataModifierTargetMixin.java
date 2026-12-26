package dev.lucaargolo.nexo.mixin.unit;

import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.mixed.DataModifierTargetMixed;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.LinkedHashMap;
import java.util.Map;

@Mixin({Entity.class, BlockEntity.class, Level.class, ItemStack.class})
public abstract class DataModifierTargetMixin implements DataModifierTargetMixed {

    @Unique
    private @Nullable Map<Location, Map<Location, DataModifier<?>>> nexo$transientModifiers;

    @Override
    public @Nullable Map<Location, Map<Location, DataModifier<?>>> nexo$transientModifiers(boolean create) {
        if (this.nexo$transientModifiers == null && create) {
            this.nexo$transientModifiers = new LinkedHashMap<>();
        }
        return this.nexo$transientModifiers;
    }

}
