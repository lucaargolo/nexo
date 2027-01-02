package dev.lucaargolo.nexo.api.feature.block;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.StaticRenderer;
import dev.lucaargolo.nexo.api.render.ModelRenderer;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SimpleBlock extends BlockBase {

    private final @Nullable StaticRenderer<Graphics3D, BlockUnit> renderer;
    private @Nullable Identity<ItemBase> item;
    private @Nullable Identity<LootBase> loot;

    public SimpleBlock(@NotNull Identity<?> identity, @Nullable Resource<Model> resource) {
        this(identity, resource, null);
    }

    public SimpleBlock(@NotNull Identity<?> identity, @Nullable Resource<Model> resource, @Nullable Identity<? extends BlockBase> template) {
        super(identity, template);
        this.renderer = resource != null ? new ModelRenderer<>(resource) : null;
    }

    @Override
    public @Nullable StaticRenderer<Graphics3D, BlockUnit> renderer() {
        return this.renderer;
    }

    @Override
    public @Nullable ItemBase item() {
        if (this.item == null) {
            this.item = this.nexo().features().get(Type.ITEM, this.location());
        }
        return this.item.orElse(null);
    }

    @Override
    public @Nullable LootBase loot() {
        if (this.loot == null) {
            this.loot = this.nexo().features().get(Type.LOOT, this.location());
        }
        return this.loot.orElse(null);
    }

    @Override
    public @NotNull List<@NotNull Identity<? extends DataBase<?>>> initialData() {
        return List.of();
    }

}
