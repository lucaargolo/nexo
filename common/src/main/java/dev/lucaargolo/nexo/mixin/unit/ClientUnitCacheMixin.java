package dev.lucaargolo.nexo.mixin.unit;

import dev.lucaargolo.nexo.mixed.UnitCacheMixed;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import net.minecraft.client.gui.screens.Screen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Screen.class)
public abstract class ClientUnitCacheMixin implements UnitCacheMixed {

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
