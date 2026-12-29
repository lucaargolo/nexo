package dev.lucaargolo.nexo.api.platform.minecraft.tool;

import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftTool {

    default float extractability(@Nullable ItemUnit item) {
        return 1.0F;
    }

    default float extractability(@Nullable ItemUnit item, @NotNull MinecraftTools.Tier minTier) {
        return 1.0F;
    }

    default boolean matches(@Nullable ItemUnit item) {
        return false;
    }

    default boolean matches(@Nullable ItemUnit item, @NotNull MinecraftTools.Tier minTier) {
        return false;
    }

}
