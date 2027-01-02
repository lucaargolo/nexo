package dev.lucaargolo.nexo.api.feature.item;

import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.render.*;
import dev.lucaargolo.nexo.api.role.item.BlockItemRole;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;
import java.util.Map;

public class BlockItem extends ItemBase {

    private final @NotNull Identity<? extends BlockBase> block;
    private final @Nullable Identity<? extends ItemCategoryBase> category;
    private @Nullable BlockBase resolvedBlock;
    private @Nullable Renderer<Graphics3D, ItemUnit> renderer;

    public BlockItem(@NotNull Identity<?> identity, @NotNull Identity<? extends BlockBase> block, @Nullable Identity<? extends ItemCategoryBase> category) {
        this(identity, block, category, null);
    }

    public BlockItem(
            @NotNull Identity<?> identity,
            @NotNull Identity<? extends BlockBase> block,
            @Nullable Identity<? extends ItemCategoryBase> category,
            @Nullable Identity<? extends ItemBase> template
    ) {
        super(identity, () -> {
            BlockBase resolved = block.orElse(null);
            return resolved != null ? new BlockItemRole(resolved) : null;
        }, template);
        this.block = block;
        this.category = category;
    }

    @Override
    public @Nullable ItemCategoryBase category() {
        return category != null ? category.orElse(null) : null;
    }

    @Override
    public @Nullable Renderer<Graphics3D, ItemUnit> renderer() {
        BlockBase current = this.block.orElse(null);
        if (current != this.resolvedBlock) {
            this.resolvedBlock = current;
            this.renderer = current != null ? renderer(current.renderer()) : null;
        }
        return this.renderer;
    }

    @Override
    public @NotNull List<@NotNull Identity<? extends DataBase<?>>> initialData() {
        return List.of();
    }

    public static @Nullable Renderer<Graphics3D, ItemUnit> renderer(@Nullable Renderer<Graphics3D, BlockUnit> renderer) {
        if (renderer == null) {
            return null;
        }
        if (renderer instanceof StaticRenderer<?, ?>) {
            StaticRenderer<Graphics3D, BlockUnit> staticRenderer = (StaticRenderer<Graphics3D, BlockUnit>) renderer;
            return new StaticBlockItemRenderer(staticRenderer);
        }
        return new BlockItemRenderer(renderer);
    }

    private static class BlockItemRenderer implements Renderer<Graphics3D, ItemUnit> {

        protected final @NotNull Renderer<Graphics3D, BlockUnit> delegate;

        private BlockItemRenderer(@NotNull Renderer<Graphics3D, BlockUnit> delegate) {
            this.delegate = delegate;
        }

        @Override
        public void render(@NotNull ItemUnit unit, @NotNull Graphics3D graphics) {
            BlockUnit block = block(unit);
            if (block != null) {
                delegate.render(block, graphics);
            }
        }

        @Override
        public @NotNull Map<String, Material<?>> materials() {
            return delegate.materials();
        }

        @Override
        public @NotNull Transform transform(@NotNull Key<Key.ModelTransform> key) {
            return delegate.transform(key);
        }

        @Override
        public boolean resolved() {
            return delegate.resolved();
        }

        @Override
        public boolean shaded() {
            return delegate.shaded();
        }

        @Override
        public @Nullable Vector3f light(@NotNull Key<Key.ModelLight> key) {
            return delegate.light(key);
        }

        protected static @Nullable BlockUnit block(@NotNull ItemUnit unit) {
            return unit.role() instanceof BlockItemRole(BlockBase block) ? unit.nexo().units().create(block.identity()) : null;
        }
    }

    private static final class StaticBlockItemRenderer extends BlockItemRenderer implements StaticRenderer<Graphics3D, ItemUnit> {

        private final @NotNull StaticRenderer<Graphics3D, BlockUnit> staticDelegate;

        private StaticBlockItemRenderer(@NotNull StaticRenderer<Graphics3D, BlockUnit> delegate) {
            super(delegate);
            this.staticDelegate = delegate;
        }

        @Override
        public @NotNull List<@NotNull DrawCall<Graphics3D>> calls(@NotNull ItemUnit unit) {
            BlockUnit block = block(unit);
            return block != null ? staticDelegate.calls(block) : List.of();
        }
    }

}
