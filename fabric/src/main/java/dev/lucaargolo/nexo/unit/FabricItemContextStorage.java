package dev.lucaargolo.nexo.unit;

import net.fabricmc.fabric.api.transfer.v1.context.ContainerItemContext;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Iterator;

public final class FabricItemContextStorage<T> implements Storage<T> {

    private final @NotNull Storage<T> delegate;
    private final @NotNull ItemStack stack;
    private final @NotNull ContainerItemContext context;

    public FabricItemContextStorage(@NotNull Storage<T> delegate, @NotNull ItemStack stack, @NotNull ContainerItemContext context) {
        this.delegate = delegate;
        this.stack = stack;
        this.context = context;
    }

    @Override
    public boolean supportsInsertion() {
        return this.delegate.supportsInsertion();
    }

    @Override
    public long insert(@NotNull T resource, long maxAmount, @NotNull TransactionContext transaction) {
        if (this.context.getAmount() != 1) {
            return 0;
        }
        ItemVariant before = ItemVariant.of(this.stack);
        try (Transaction nested = transaction.openNested()) {
            long moved = this.delegate.insert(resource, maxAmount, nested);
            if (moved <= 0) {
                return 0;
            }
            ItemVariant after = ItemVariant.of(this.stack);
            if (!after.equals(before) && this.context.exchange(after, 1, nested) != 1) {
                return 0;
            }
            nested.commit();
            return moved;
        }
    }

    @Override
    public boolean supportsExtraction() {
        return this.delegate.supportsExtraction();
    }

    @Override
    public long extract(@NotNull T resource, long maxAmount, @NotNull TransactionContext transaction) {
        if (this.context.getAmount() != 1) {
            return 0;
        }
        ItemVariant before = ItemVariant.of(this.stack);
        try (Transaction nested = transaction.openNested()) {
            long moved = this.delegate.extract(resource, maxAmount, nested);
            if (moved <= 0) {
                return 0;
            }
            ItemVariant after = ItemVariant.of(this.stack);
            if (!after.equals(before) && this.context.exchange(after, 1, nested) != 1) {
                return 0;
            }
            nested.commit();
            return moved;
        }
    }

    @Override
    public @NotNull Iterator<StorageView<T>> iterator() {
        return this.delegate.iterator();
    }

    @Override
    public long getVersion() {
        return this.delegate.getVersion();
    }

}
