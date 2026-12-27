package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.unit.Stackable;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.unit.fluid.FabricMinecraftFluidUnit;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidConstants;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Iterator;
import java.util.Objects;

public class FabricFluidStorageVault implements Vault<FluidUnit> {

    protected final @NotNull NexoMinecraft nexo;
    protected final @NotNull Storage<FluidVariant> storage;
    protected final @NotNull FluidUnit empty;
    protected final @Nullable ItemStack itemStack;

    public FabricFluidStorageVault(@NotNull NexoMinecraft nexo, @NotNull Storage<FluidVariant> storage) {
        this(nexo, storage, null);
    }

    public FabricFluidStorageVault(@NotNull NexoMinecraft nexo, @NotNull Storage<FluidVariant> storage, @Nullable ItemStack itemStack) {
        this.nexo = nexo;
        this.storage = storage;
        FluidUnit water = nexo.unit(MinecraftFeature.FLUID.convert(nexo, Fluids.WATER));
        this.empty = water.decrement(water.amount(), water.divisor());
        this.itemStack = itemStack;
    }

    public @NotNull Storage<FluidVariant> storage() {
        return this.storage;
    }

    public @Nullable ItemStack itemStack() {
        return this.itemStack;
    }

    @Override
    public @NotNull FluidUnit empty() {
        return this.empty.copy();
    }

    @Override
    public boolean isEmpty() {
        return !this.storage.nonEmptyIterator().hasNext();
    }

    @Override
    public boolean canInsert() {
        return this.storage.supportsInsertion();
    }

    @Override
    public int insert(@NotNull FluidUnit value, int max, boolean simulate) {
        if (max < 0) {
            throw new IllegalArgumentException("Insertion amount cannot be negative");
        }
        if (max == 0 || !this.canInsert(value)) {
            return 0;
        }

        FluidVariant variant = this.variant(value);
        long maximum = externalAmount(value.divisor(), max);
        if (maximum <= 0) {
            return 0;
        }

        try (Transaction transaction = openTransaction()) {
            long inserted = this.storage.insert(variant, maximum, transaction);
            int amount = apiAmount(inserted, value.divisor());
            if (amount == 0 || externalAmount(value.divisor(), amount) != inserted) {
                return 0;
            }
            if (!simulate) {
                transaction.commit();
            }
            return amount;
        }
    }

    @Override
    public boolean canExtract() {
        return this.storage.supportsExtraction();
    }

    @Override
    public int extract(@NotNull FluidUnit value, int max, boolean simulate) {
        if (max < 0) {
            throw new IllegalArgumentException("Extraction amount cannot be negative");
        }
        if (max == 0 || !this.canExtract(value)) {
            return 0;
        }

        FluidVariant variant = this.variant(value);
        long maximum = externalAmount(value.divisor(), max);
        if (maximum <= 0) {
            return 0;
        }

        try (Transaction transaction = openTransaction()) {
            long extracted = this.storage.extract(variant, maximum, transaction);
            int amount = apiAmount(extracted, value.divisor());
            if (amount == 0 || externalAmount(value.divisor(), amount) != extracted) {
                return 0;
            }
            if (!simulate) {
                transaction.commit();
            }
            return amount;
        }
    }

    @Override
    public void clear() {
        if (!this.canExtract()) {
            return;
        }

        try (Transaction transaction = openTransaction()) {
            for (StorageView<FluidVariant> view : this.storage) {
                if (view.isResourceBlank() || view.getAmount() == 0) {
                    continue;
                }
                long amount = view.getAmount();
                long extracted = view.extract(view.getResource(), amount, transaction);
                if (extracted != amount) {
                    throw new IllegalStateException("Could not clear Fabric fluid storage view");
                }
            }
            transaction.commit();
        }
    }

    @Override
    public int maxStackAmount() {
        return Integer.MAX_VALUE;
    }

    @Override
    public @NotNull Iterator<FluidUnit> iterator() {
        Iterator<StorageView<FluidVariant>> iterator = this.storage.iterator();
        return new Iterator<>() {
            @Override
            public boolean hasNext() {
                return iterator.hasNext();
            }

            @Override
            public @NotNull FluidUnit next() {
                return FabricFluidStorageVault.this.unit(iterator.next());
            }
        };
    }

    public boolean canInsert(@NotNull FluidUnit value) {
        return this.canInsert() && !this.variant(value).isBlank();
    }

    public boolean canExtract(@NotNull FluidUnit value) {
        return this.canExtract() && !this.variant(value).isBlank();
    }

    protected @NotNull FluidUnit unit(@NotNull StorageView<FluidVariant> view) {
        if (view.isResourceBlank() || view.getAmount() == 0) {
            return this.empty();
        }
        return this.unit(view.getResource(), view.getAmount());
    }

    protected @NotNull FluidUnit unit(@NotNull FluidVariant variant, long amount) {
        if (variant.isBlank() || amount == 0) {
            return this.empty();
        }
        if (variant.hasComponents()) {
            throw new IllegalArgumentException(this.getClass().getSimpleName() + " does not support fluid components");
        }
        return FabricMinecraftFluidUnit.fromVariant(this.nexo, variant, amount);
    }

    protected @NotNull FluidVariant variant(@NotNull FluidUnit value) {
        if (value.amount() == 0) {
            return FluidVariant.blank();
        }
        if (value instanceof FabricMinecraftFluidUnit unit) {
            return unit.get();
        }
        Fluid fluid = MinecraftFeature.FLUID.convert(value.feature());
        return FluidVariant.of(fluid);
    }

    public static @Nullable <U extends Unit<?>> Vault<U> create(
            @NotNull NexoMinecraft nexo,
            @NotNull Class<U> type,
            @Nullable Storage<FluidVariant> storage
    ) {
        return create(nexo, type, storage, null);
    }

    public static @Nullable <U extends Unit<?>> Vault<U> create(
            @NotNull NexoMinecraft nexo,
            @NotNull Class<U> type,
            @Nullable Storage<FluidVariant> storage,
            @Nullable ItemStack itemStack
    ) {
        if (storage == null) {
            return null;
        }
        if (type != FluidUnit.class) {
            throw new IllegalArgumentException("Tried to create non FluidUnit FabricFluidStorageVault");
        }

        Vault<FluidUnit> vault;
        if (storage instanceof SlottedStorage<?> slottedStorage) {
            Class<SlottedStorage<FluidVariant>> slottedStorageType = Nexo.type(SlottedStorage.class);
            vault = new Slotted(nexo, slottedStorageType.cast(slottedStorage), itemStack);
        } else {
            vault = new FabricFluidStorageVault(nexo, storage, itemStack);
        }
        return Nexo.<Vault<U>>type(Vault.class).cast(vault);
    }

    protected static long externalAmount(int divisor, long amount) {
        if (divisor <= 0 || amount < 0) {
            throw new IllegalArgumentException("Fluid divisor must be positive and amount cannot be negative");
        }
        long numerator = Math.multiplyExact(amount, FluidConstants.BUCKET);
        return numerator % divisor == 0 ? numerator / divisor : -1;
    }

    protected static int apiAmount(long externalAmount, int divisor) {
        if (externalAmount < 0 || divisor <= 0) {
            throw new IllegalArgumentException("Fluid external amount must be non-negative and divisor must be positive");
        }
        long numerator = Math.multiplyExact(externalAmount, divisor);
        if (numerator % FluidConstants.BUCKET != 0) {
            return 0;
        }
        return Math.toIntExact(numerator / FluidConstants.BUCKET);
    }

    protected static int unitsForExternalAmount(long amount, int divisor) {
        if (amount <= 0) {
            return 0;
        }
        long quotient = amount / FluidConstants.BUCKET;
        long remainder = amount % FluidConstants.BUCKET;
        long units = quotient > Integer.MAX_VALUE / (long) divisor
                ? Integer.MAX_VALUE
                : quotient * divisor + remainder * divisor / FluidConstants.BUCKET;
        units = Math.min(Integer.MAX_VALUE, units);
        long period = divisor / Stackable.greatestCommonDivisor(divisor, (int) FluidConstants.BUCKET);
        units -= units % period;
        return Math.toIntExact(Math.min(Integer.MAX_VALUE, units));
    }

    protected static long externalAmountForUnits(int amount, int divisor) {
        if (amount < 0 || divisor <= 0) {
            throw new IllegalArgumentException("Fluid amount must be non-negative and divisor must be positive");
        }
        long numerator = Math.multiplyExact((long) amount, FluidConstants.BUCKET);
        if (numerator % divisor != 0) {
            throw new IllegalArgumentException("Fluid amount cannot be represented by Fabric droplets");
        }
        return numerator / divisor;
    }

    @SuppressWarnings("deprecation")
    protected static @NotNull Transaction openTransaction() {
        return Transaction.openNested(Transaction.getCurrentUnsafe());
    }

    public static final class Slotted extends FabricFluidStorageVault implements Vault.Slotted<FluidUnit> {

        private final @NotNull SlottedStorage<FluidVariant> slottedStorage;

        public Slotted(@NotNull NexoMinecraft nexo, @NotNull SlottedStorage<FluidVariant> storage) {
            this(nexo, storage, null);
        }

        public Slotted(@NotNull NexoMinecraft nexo, @NotNull SlottedStorage<FluidVariant> storage, @Nullable ItemStack itemStack) {
            super(nexo, storage, itemStack);
            this.slottedStorage = storage;
        }

        @Override
        public int slots() {
            return this.slottedStorage.getSlotCount();
        }

        @Override
        public @NotNull FluidUnit get(int slot) {
            Objects.checkIndex(slot, this.slots());
            return this.unit(this.slottedStorage.getSlot(slot));
        }

        @Override
        public @NotNull FluidUnit set(int slot, @NotNull FluidUnit value) {
            Objects.checkIndex(slot, this.slots());
            StorageView<FluidVariant> view = this.slottedStorage.getSlot(slot);
            FluidUnit previous = this.unit(view);
            FluidVariant oldVariant = view.getResource();
            long oldAmount = view.getAmount();
            FluidVariant newVariant = value.amount() == 0 ? FluidVariant.blank() : this.variant(value);
            long newAmount = value.amount() == 0 ? 0 : externalAmount(value.divisor(), value.amount());
            if (newAmount < 0) {
                throw new IllegalArgumentException("Fluid amount cannot be represented by Fabric droplets");
            }

            try (Transaction transaction = openTransaction()) {
                if (!oldVariant.isBlank() && oldAmount > 0) {
                    long extracted = view.extract(oldVariant, oldAmount, transaction);
                    if (extracted != oldAmount) {
                        throw new IllegalStateException("Could not clear Fabric fluid storage slot " + slot);
                    }
                }
                if (!newVariant.isBlank() && newAmount > 0) {
                    long inserted = this.slottedStorage.getSlot(slot).insert(newVariant, newAmount, transaction);
                    if (inserted != newAmount) {
                        throw new IllegalStateException("Could not set Fabric fluid storage slot " + slot);
                    }
                }
                transaction.commit();
            }
            return previous;
        }

        @Override
        public int insert(int slot, @NotNull FluidUnit value, int max, boolean simulate) {
            Objects.checkIndex(slot, this.slots());
            if (max < 0) {
                throw new IllegalArgumentException("Insertion amount cannot be negative");
            }
            if (max == 0 || !this.canInsert(slot, value)) {
                return 0;
            }
            long maximum = externalAmount(value.divisor(), max);
            if (maximum <= 0) {
                return 0;
            }
            try (Transaction transaction = openTransaction()) {
                long inserted = this.slottedStorage.getSlot(slot).insert(this.variant(value), maximum, transaction);
                int amount = apiAmount(inserted, value.divisor());
                if (amount == 0 || externalAmount(value.divisor(), amount) != inserted) {
                    return 0;
                }
                if (!simulate) {
                    transaction.commit();
                }
                return amount;
            }
        }

        @Override
        public int extract(int slot, @NotNull FluidUnit value, int max, boolean simulate) {
            Objects.checkIndex(slot, this.slots());
            if (max < 0) {
                throw new IllegalArgumentException("Extraction amount cannot be negative");
            }
            if (max == 0 || !this.canExtract(slot)) {
                return 0;
            }
            long maximum = externalAmount(value.divisor(), max);
            if (maximum <= 0) {
                return 0;
            }
            try (Transaction transaction = openTransaction()) {
                long extracted = this.slottedStorage.getSlot(slot).extract(this.variant(value), maximum, transaction);
                int amount = apiAmount(extracted, value.divisor());
                if (amount == 0 || externalAmount(value.divisor(), amount) != extracted) {
                    return 0;
                }
                if (!simulate) {
                    transaction.commit();
                }
                return amount;
            }
        }

        @Override
        public boolean canInsert(int slot) {
            Objects.checkIndex(slot, this.slots());
            return this.slottedStorage.getSlot(slot).supportsInsertion();
        }

        @Override
        public boolean canInsert(int slot, @NotNull FluidUnit value) {
            Objects.checkIndex(slot, this.slots());
            if (!this.canInsert(slot) || value.amount() == 0) {
                return false;
            }
            long amount = externalAmount(value.divisor(), 1);
            if (amount <= 0) {
                return false;
            }
            FluidVariant variant = this.variant(value);
            try (Transaction transaction = openTransaction()) {
                return this.slottedStorage.getSlot(slot).insert(variant, amount, transaction) == amount;
            }
        }

        @Override
        public boolean canExtract(int slot) {
            Objects.checkIndex(slot, this.slots());
            return this.slottedStorage.getSlot(slot).supportsExtraction();
        }

        @Override
        public boolean isEmpty(int slot) {
            Objects.checkIndex(slot, this.slots());
            StorageView<FluidVariant> view = this.slottedStorage.getSlot(slot);
            return view.isResourceBlank() || view.getAmount() == 0;
        }

        @Override
        public int maxStackAmount(int slot) {
            Objects.checkIndex(slot, this.slots());
            return unitsForExternalAmount(this.slottedStorage.getSlot(slot).getCapacity(), this.empty.divisor());
        }

        @Override
        public int maxStackAmount(int slot, @NotNull FluidUnit value) {
            Objects.checkIndex(slot, this.slots());
            return unitsForExternalAmount(this.slottedStorage.getSlot(slot).getCapacity(), value.divisor());
        }
    }

}
