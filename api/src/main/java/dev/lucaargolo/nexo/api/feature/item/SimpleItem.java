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
    private final @Nullable ItemCategoryBase category;

    public SimpleItem(@Nullable Resource<Model> resource, @Nullable ItemCategoryBase category) {
        this(resource, category, null);
    }

    public SimpleItem(@Nullable Resource<Model> resource, @Nullable ItemCategoryBase category, @Nullable ItemBase template) {
        super(template);
        this.renderer = resource != null ? new ModelRenderer<>(resource) : null;
        this.category = category;
    }

    public SimpleItem(@NotNull Renderer<Graphics3D, ItemUnit> renderer, @Nullable ItemCategoryBase category) {
        this(renderer, category, null);
    }

    public SimpleItem(@NotNull Renderer<Graphics3D, ItemUnit> renderer, @Nullable ItemCategoryBase category, @Nullable ItemBase template) {
        super(template);
        this.renderer = renderer;
        this.category = category;
    }

    @Override
    public @Nullable Renderer<Graphics3D, ItemUnit> renderer() {
        return renderer;
    }

    @Override
    public @Nullable ItemCategoryBase category() {
        return category;
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return List.of();
    }

}
