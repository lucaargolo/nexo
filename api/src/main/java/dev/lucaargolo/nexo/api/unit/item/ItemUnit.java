package dev.lucaargolo.nexo.api.unit.item;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Stackable;
import dev.lucaargolo.nexo.api.unit.Unit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public abstract class ItemUnit extends Unit<ItemBase> implements DataProvider<ItemUnit>, VaultProvider, Stackable<ItemUnit> {

    @ApiStatus.Internal
    protected ItemUnit(@NotNull Nexo.Platform platform, @NotNull ItemBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    @Override
    public abstract @NotNull ItemUnit copy();

}
