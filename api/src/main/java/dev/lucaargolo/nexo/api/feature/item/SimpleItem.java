package dev.lucaargolo.nexo.api.feature.item;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.render.ModelRenderer;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SimpleItem extends ItemBase {

    private final @Nullable Renderer<Graphics3D, ItemUnit> renderer;
    private final @Nullable Identity<? extends ItemCategoryBase> category;

    public SimpleItem(@NotNull Identity<?> identity, @Nullable Resource<Model> resource, @Nullable Identity<? extends ItemCategoryBase> category) {
        this(identity, resource, category, null);
    }

    public SimpleItem(
            @NotNull Identity<?> identity,
            @Nullable Resource<Model> resource,
            @Nullable Identity<? extends ItemCategoryBase> category,
            @Nullable Identity<? extends ItemBase> template
    ) {
        super(identity, template);
        this.renderer = resource != null ? new ModelRenderer<>(resource) : null;
        this.category = category;
    }

    public SimpleItem(@NotNull Identity<?> identity, @NotNull Renderer<Graphics3D, ItemUnit> renderer, @Nullable Identity<? extends ItemCategoryBase> category) {
        this(identity, renderer, category, null);
    }

    public SimpleItem(
            @NotNull Identity<?> identity,
            @NotNull Renderer<Graphics3D, ItemUnit> renderer,
            @Nullable Identity<? extends ItemCategoryBase> category,
            @Nullable Identity<? extends ItemBase> template
    ) {
        super(identity, template);
        this.renderer = renderer;
        this.category = category;
    }

    @Override
    public @Nullable Renderer<Graphics3D, ItemUnit> renderer() {
        return renderer;
    }

    @Override
    public @Nullable ItemCategoryBase category() {
        return category != null ? category.orElse(null) : null;
    }

    @Override
    public @NotNull List<@NotNull Identity<? extends DataBase<?>>> initialData() {
        return List.of();
    }

}
