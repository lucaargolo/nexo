package dev.lucaargolo.nexo.api.feature;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.unit.Stackable;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import org.jetbrains.annotations.NotNull;

import java.util.Iterator;
import java.util.Objects;
import java.util.stream.IntStream;

public interface Vault<U extends Unit<?>> extends Iterable<U> {

    @NotNull U empty();

    boolean canInsert();

    int insert(@NotNull U value, int max, boolean simulate);

    boolean canExtract();

    int extract(@NotNull U value, int max, boolean simulate);

    void clear();

    boolean isEmpty();

    int maxStackAmount();

    default void changed() {

    }

    default boolean interact(@NotNull EntityUnit entity) {
        return false;
    }

    default boolean interact(@NotNull EntityUnit entity, @NotNull Vault<U> other) {
        return entity.interact(this, other);
    }

    interface Slotted<U extends Unit<?>> extends Vault<U> {

        @Override
        default boolean canInsert() {
            return true;
        }

        @Override
        default int insert(@NotNull U value, int max, boolean simulate) {
            if (max < 0) {
                throw new IllegalArgumentException("Insertion amount cannot be negative");
            }
            if (max == 0 || !this.canInsert(value) || Objects.equals(value, this.empty())) {
                return 0;
            }

            int inserted = 0;
            if (value instanceof Stackable<?>) {
                for (int slot = 0; slot < this.slots() && inserted < max; slot++) {
                    U current = this.get(slot);
                    if (!this.isEmpty(slot) && Objects.equals(current, value)) {
                        inserted += this.insert(slot, value, max - inserted, simulate);
                    }
                }
            }

            for (int slot = 0; slot < this.slots() && inserted < max; slot++) {
                if (this.isEmpty(slot)) {
                    inserted += this.insert(slot, value, max - inserted, simulate);
                }
            }
            return inserted;
        }

        @Override
        default boolean canExtract() {
            return true;
        }

        @Override
        default int extract(@NotNull U value, int max, boolean simulate) {
            if (max < 0) {
                throw new IllegalArgumentException("Extraction amount cannot be negative");
            }
            if (max == 0 || !this.canExtract() || Objects.equals(value, this.empty())) {
                return 0;
            }

            int extracted = 0;
            for (int slot = 0; slot < this.slots() && extracted < max; slot++) {
                extracted += this.extract(slot, value, max - extracted, simulate);
            }
            return extracted;
        }

        @Override
        default void clear() {
            for (int slot = 0; slot < this.slots(); slot++) {
                this.clear(slot);
            }
        }

        @Override
        default boolean isEmpty() {
            for (int slot = 0; slot < this.slots(); slot++) {
                if (!this.isEmpty(slot)) {
                    return false;
                }
            }
            return true;
        }

        @Override
        default @NotNull Iterator<U> iterator() {
            return IntStream.range(0, this.slots())
                    .mapToObj(this::get)
                    .iterator();
        }

        default @NotNull Vault.Slot<U> slot(int slot) {
            return new Vault.Slot<>(this, slot);
        }

        int slots();

        @NotNull U get(int slot);

        @NotNull U set(int slot, @NotNull U value);

        default boolean canInsert(int slot) {
            Objects.checkIndex(slot, this.slots());
            return this.canInsert();
        }

        default boolean canInsert(@NotNull U resource) {
            return this.canInsert();
        }

        default boolean canInsert(int slot, @NotNull U resource) {
            return this.canInsert(slot) && this.canInsert(resource);
        }

        default int insert(int slot, @NotNull U value, int max, boolean simulate) {
            Objects.checkIndex(slot, this.slots());
            if (max < 0) {
                throw new IllegalArgumentException("Insertion amount cannot be negative");
            }
            if (max == 0 || !this.canInsert(slot, value) || Objects.equals(value, this.empty())) {
                return 0;
            }

            U current = this.get(slot);
            if (this.isEmpty(slot)) {
                if (value instanceof Stackable<?> incoming) {
                    int amount = Math.min(max, this.maxStackAmount(slot, value));
                    if (amount <= 0) {
                        return 0;
                    }
                    if (!simulate) {
                        Stackable<?> result = incoming.copy();
                        int difference = amount - result.amount();
                        if (difference > 0) {
                            result = result.increment(difference, result.divisor());
                        } else if (difference < 0) {
                            result = result.decrement(-difference, result.divisor());
                        }
                        this.set(slot, Nexo.<U>type(value.getClass()).cast(result));
                    }
                    return amount;
                }
                if (!simulate) {
                    this.set(slot, value);
                }
                return 1;
            }

            if (!Objects.equals(current, value) || !(current instanceof Stackable<?> stack)) {
                return 0;
            }

            int amount = Math.min(max, this.maxStackAmount(slot, value) - stack.amount());
            if (amount <= 0) {
                return 0;
            }
            if (!simulate) {
                Stackable<?> result = stack.copy();
                result = result.increment(amount, result.divisor());
                this.set(slot, Nexo.<U>type(current.getClass()).cast(result));
            }
            return amount;
        }

        default boolean canExtract(int slot) {
            Objects.checkIndex(slot, this.slots());
            return this.canExtract();
        }

        default int extract(int slot, @NotNull U value, int max, boolean simulate) {
            Objects.checkIndex(slot, this.slots());
            if (max < 0) {
                throw new IllegalArgumentException("Extraction amount cannot be negative");
            }
            if (max == 0 || !this.canExtract(slot) || Objects.equals(value, this.empty())) {
                return 0;
            }

            U current = this.get(slot);
            if (this.isEmpty(slot) || !Objects.equals(current, value)) {
                return 0;
            }
            if (current instanceof Stackable<?> stack) {
                int amount = Math.min(max, stack.amount());
                if (amount == 0) {
                    return 0;
                }
                if (!simulate) {
                    if (amount == stack.amount()) {
                        this.clear(slot);
                    } else {
                        Stackable<?> result = stack.copy();
                        result = result.decrement(amount, result.divisor());
                        this.set(slot, Nexo.<U>type(current.getClass()).cast(result));
                    }
                }
                return amount;
            }

            if (!simulate) {
                this.clear(slot);
            }
            return 1;
        }

        default @NotNull U remove(int slot) {
            return this.remove(slot, Integer.MAX_VALUE);
        }

        default @NotNull U remove(int slot, int amount) {
            Objects.checkIndex(slot, this.slots());
            if (amount < 0) {
                throw new IllegalArgumentException("Removal amount cannot be negative");
            }
            if (amount == 0 || !this.canExtract(slot)) {
                return this.empty();
            }

            U unit = this.get(slot);
            if (this.isEmpty(slot)) {
                return this.empty();
            }
            if (unit instanceof Stackable<?> stack) {
                int removedAmount = this.extract(slot, unit, amount, false);
                if (removedAmount == 0) {
                    return this.empty();
                }
                Stackable<?> removed = stack.copy();
                int difference = removed.amount() - removedAmount;
                if (difference > 0) {
                    removed = removed.decrement(difference, removed.divisor());
                } else if (difference < 0) {
                    removed = removed.increment(-difference, removed.divisor());
                }
                return Nexo.<U>type(unit.getClass()).cast(removed);
            }
            return this.extract(slot, unit, 1, false) == 1 ? unit : this.empty();
        }

        default @NotNull U clear(int slot) {
            Objects.checkIndex(slot, this.slots());
            if (!this.canExtract(slot)) {
                return this.empty();
            }
            return this.set(slot, this.empty());
        }

        default boolean isEmpty(int slot) {
            Objects.checkIndex(slot, this.slots());
            return Objects.equals(this.get(slot), this.empty());
        }

        default int maxStackAmount(int slot) {
            Objects.checkIndex(slot, this.slots());
            return this.maxStackAmount();
        }

        default int maxStackAmount(int slot, @NotNull U resource) {
            if (resource instanceof Stackable<?> stack) {
                return Math.min(this.maxStackAmount(slot), stack.maxAmount());
            }
            return Math.min(this.maxStackAmount(slot), 1);
        }
    }

    interface Grid<U extends Unit<?>> extends Slotted<U> {

        @Override
        default int slots() {
            return this.width() * this.height();
        }

        int width();

        int height();

        default int index(int x, int y) {
            Objects.checkIndex(x, this.width());
            Objects.checkIndex(y, this.height());
            return y * this.width() + x;
        }

        default @NotNull U get(int x, int y) {
            return this.get(this.index(x, y));
        }

        default @NotNull U set(int x, int y, @NotNull U value) {
            return this.set(this.index(x, y), value);
        }

        default @NotNull Vault.Slot<U> slot(int x, int y) {
            return this.slot(this.index(x, y));
        }

        default boolean canInsert(int x, int y) {
            return this.canInsert(this.index(x, y));
        }

        default boolean canInsert(int x, int y, @NotNull U resource) {
            return this.canInsert(this.index(x, y), resource);
        }

        default boolean canExtract(int x, int y) {
            return this.canExtract(this.index(x, y));
        }

        default int insert(int x, int y, @NotNull U value, int max, boolean simulate) {
            return this.insert(this.index(x, y), value, max, simulate);
        }

        default int extract(int x, int y, @NotNull U value, int max, boolean simulate) {
            return this.extract(this.index(x, y), value, max, simulate);
        }

        default @NotNull U remove(int x, int y, int amount) {
            return this.remove(this.index(x, y), amount);
        }

        default @NotNull U clear(int x, int y) {
            return this.clear(this.index(x, y));
        }

        default boolean isEmpty(int x, int y) {
            return this.isEmpty(this.index(x, y));
        }

    }

    record Slot<U extends Unit<?>>(@NotNull Vault.Slotted<U> vault, int slot) implements Vault.Slotted<U> {

        public Slot {
            Objects.requireNonNull(vault, "vault");
            Objects.checkIndex(slot, vault.slots());
        }

        @Override
        public int slots() {
            return 1;
        }

        @Override
        public @NotNull U get(int slot) {
            Objects.checkIndex(slot, 1);
            return this.vault.get(this.slot);
        }

        @Override
        public @NotNull U set(int slot, @NotNull U value) {
            Objects.checkIndex(slot, 1);
            return this.vault.set(this.slot, value);
        }

        @Override
        public int maxStackAmount(int slot) {
            Objects.checkIndex(slot, 1);
            return this.vault.maxStackAmount(this.slot);
        }

        @Override
        public int maxStackAmount(int slot, @NotNull U resource) {
            Objects.checkIndex(slot, 1);
            return this.vault.maxStackAmount(this.slot, resource);
        }

        @Override
        public int maxStackAmount() {
            return this.vault.maxStackAmount(this.slot);
        }

        @Override
        public boolean canInsert(int slot) {
            Objects.checkIndex(slot, 1);
            return this.vault.canInsert(this.slot);
        }

        @Override
        public boolean canInsert(int slot, @NotNull U resource) {
            Objects.checkIndex(slot, 1);
            return this.vault.canInsert(this.slot, resource);
        }

        @Override
        public boolean canInsert(@NotNull U resource) {
            return this.vault.canInsert(this.slot, resource);
        }

        @Override
        public boolean canInsert() {
            return this.vault.canInsert(this.slot);
        }

        @Override
        public boolean canExtract(int slot) {
            Objects.checkIndex(slot, 1);
            return this.vault.canExtract(this.slot);
        }

        @Override
        public boolean canExtract() {
            return this.vault.canExtract(this.slot);
        }

        @Override
        public int insert(int slot, @NotNull U value, int max, boolean simulate) {
            Objects.checkIndex(slot, 1);
            return this.vault.insert(this.slot, value, max, simulate);
        }

        @Override
        public int insert(@NotNull U value, int max, boolean simulate) {
            return this.vault.insert(this.slot, value, max, simulate);
        }

        @Override
        public int extract(int slot, @NotNull U value, int max, boolean simulate) {
            Objects.checkIndex(slot, 1);
            return this.vault.extract(this.slot, value, max, simulate);
        }

        @Override
        public int extract(@NotNull U value, int max, boolean simulate) {
            return this.vault.extract(this.slot, value, max, simulate);
        }

        @Override
        public @NotNull U remove(int slot, int amount) {
            Objects.checkIndex(slot, 1);
            return this.vault.remove(this.slot, amount);
        }

        @Override
        public @NotNull U remove(int slot) {
            Objects.checkIndex(slot, 1);
            return this.vault.remove(this.slot);
        }

        @Override
        public @NotNull U clear(int slot) {
            Objects.checkIndex(slot, 1);
            return this.vault.clear(this.slot);
        }

        @Override
        public void clear() {
            this.vault.clear(this.slot);
        }

        @Override
        public boolean isEmpty(int slot) {
            Objects.checkIndex(slot, 1);
            return this.vault.isEmpty(this.slot);
        }

        @Override
        public boolean isEmpty() {
            return this.vault.isEmpty(this.slot);
        }

        @Override
        public @NotNull U empty() {
            return this.vault.empty();
        }

        @Override
        public void changed() {
            this.vault.changed();
        }

        @Override
        public boolean interact(@NotNull EntityUnit entity) {
            return this.vault.interact(entity);
        }

        public @NotNull U get() {
            return this.vault.get(this.slot);
        }

        public @NotNull U set(@NotNull U value) {
            return this.vault.set(this.slot, value);
        }

        public int maxStackAmount(@NotNull U resource) {
            return this.vault.maxStackAmount(this.slot, resource);
        }

        public @NotNull U remove() {
            return this.vault.remove(this.slot);
        }

    }
}
