package dev.lucaargolo.nexo.api.feature.item;

import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class SimpleItemCategory extends ItemCategoryBase {

    private final @Nullable Supplier<@Nullable ItemUnit> icon;

    public SimpleItemCategory() {
        this(null);
    }

    public SimpleItemCategory(@Nullable Supplier<@Nullable ItemUnit> icon) {
        this.icon = icon;
    }

    @Override
    public @Nullable ItemUnit icon() {
        return this.icon != null ? this.icon.get() : null;
    }

}
