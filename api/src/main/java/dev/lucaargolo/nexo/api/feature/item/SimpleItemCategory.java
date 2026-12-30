package dev.lucaargolo.nexo.api.feature.item;

import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class SimpleItemCategory extends ItemCategoryBase {

    private final @Nullable Supplier<@Nullable ItemUnit> icon;

    public SimpleItemCategory(@NotNull Identity<?> identity) {
        this(identity, null);
    }

    public SimpleItemCategory(@NotNull Identity<?> identity, @Nullable Supplier<@Nullable ItemUnit> icon) {
        super(identity);
        this.icon = icon;
    }

    @Override
    public @Nullable ItemUnit icon() {
        return this.icon != null ? this.icon.get() : null;
    }

}
