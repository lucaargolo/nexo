package dev.lucaargolo.nexo.api.feature.item;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.item.ItemCategoryUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public abstract class ItemCategoryBase extends Feature<ItemCategoryBase, ItemCategoryUnit> {

    public ItemCategoryBase(@NotNull Feature.Identity<?> identity) {
        super(identity);
    }

    public ItemCategoryBase(@NotNull Feature.Identity<?> identity, @NotNull Supplier<Role> role) {
        super(identity, role);
    }

    @Override
    public final @NotNull Type<ItemCategoryBase, ItemCategoryUnit> type() {
        return Type.ITEM_CATEGORY;
    }

    public @Nullable ItemUnit icon() {
        return null;
    }

}
