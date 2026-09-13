package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeatureType;
import dev.lucaargolo.nexo.unit.fluid.FabricMinecraftFluidUnit;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.SlottedStorage;
import net.fabricmc.fabric.api.transfer.v1.storage.StoragePreconditions;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.fabricmc.fabric.api.transfer.v1.transaction.base.SnapshotParticipant;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.IntStream;

public final class FabricVaultFluidStorage extends SnapshotParticipant<FabricVaultFluidStorage.State> implements SlottedStorage<FluidVariant> {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull Vault.Slotted<FluidUnit> vault;
    private final @NotNull List<SingleSlotStorage<FluidVariant>> slots;

    private boolean changed;
    private long version;

    public FabricVaultFluidStorage(@NotNull NexoMinecraft nexo, @NotNull Vault.Slotted<FluidUnit> vault) {
        this.nexo = nexo;
        this.vault = vault;
        List<SingleSlotStorage<FluidVariant>> slots = new ArrayList<>(vault.slots());
        for (int slot = 0; slot < vault.slots(); slot++) {
            slots.add(new Slot(slot));
        }
        this.slots = List.copyOf(slots);
    }

    @Override
    public boolean supportsInsertion() {
        return this.vault.canInsert();
    }

    @Override
    public long insert(@NotNull FluidVariant resource, long maxAmount, @NotNull TransactionContext transaction) {
        StoragePreconditions.notBlankNotNegative(resource, maxAmount);
        if (maxAmount == 0 || !this.vault.canInsert()) {
            return 0;
        }

        long inserted = 0;
        for (int slot = 0; slot < this.vault.slots() && inserted < maxAmount; slot++) {
            int divisor = this.divisor(slot, resource);
            int requested = FabricFluidStorageVault.unitsForExternalAmount(maxAmount - inserted, divisor);
            if (requested == 0) {
                continue;
            }
            FluidUnit value = this.value(slot, resource, divisor);
            if (!this.vault.canInsert(slot, value)) {
                continue;
            }

            int simulated = checkedAmount("insert", this.vault.insert(slot, value, requested, true), requested);
            if (simulated == 0) {
                continue;
            }
            this.updateSnapshots(transaction);
            int transferred = checkedAmount("insert", this.vault.insert(slot, value, simulated, false), simulated);
            if (transferred > 0) {
                this.changed = true;
                inserted += FabricFluidStorageVault.externalAmountForUnits(transferred, divisor);
            }
        }
        return inserted;
    }

    @Override
    public boolean supportsExtraction() {
        return this.vault.canExtract();
    }

    @Override
    public long extract(@NotNull FluidVariant resource, long maxAmount, @NotNull TransactionContext transaction) {
        StoragePreconditions.notBlankNotNegative(resource, maxAmount);
        if (maxAmount == 0 || !this.vault.canExtract()) {
            return 0;
        }

        long extracted = 0;
        for (int slot = 0; slot < this.vault.slots() && extracted < maxAmount; slot++) {
            FluidUnit current = this.vault.get(slot);
            if (current.amount() == 0 || !resource.equals(this.variant(current))) {
                continue;
            }
            int divisor = current.divisor();
            int requested = FabricFluidStorageVault.unitsForExternalAmount(maxAmount - extracted, divisor);
            if (requested == 0 || !this.vault.canExtract(slot)) {
                continue;
            }
            FluidUnit value = current.copy();
            int simulated = checkedAmount("extract", this.vault.extract(slot, value, requested, true), requested);
            if (simulated == 0) {
                continue;
            }
            this.updateSnapshots(transaction);
            int transferred = checkedAmount("extract", this.vault.extract(slot, value, simulated, false), simulated);
            if (transferred > 0) {
                this.changed = true;
                extracted += FabricFluidStorageVault.externalAmountForUnits(transferred, divisor);
            }
        }
        return extracted;
    }

    @Override
    public @NotNull Iterator<StorageView<FluidVariant>> iterator() {
        return new Iterator<>() {
            private int index;

            @Override
            public boolean hasNext() {
                return this.index < FabricVaultFluidStorage.this.slots.size();
            }

            @Override
            public @NotNull StorageView<FluidVariant> next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                return FabricVaultFluidStorage.this.slots.get(this.index++);
            }
        };
    }

    @Override
    public long getVersion() {
        return this.version;
    }

    @Override
    public int getSlotCount() {
        return this.slots.size();
    }

    @Override
    public @NotNull SingleSlotStorage<FluidVariant> getSlot(int slot) {
        return this.slots.get(Objects.checkIndex(slot, this.slots.size()));
    }

    private int divisor(int slot, @NotNull FluidVariant resource) {
        FluidUnit current = this.vault.get(slot);
        if (current.amount() > 0 && resource.equals(this.variant(current))) {
            return current.divisor();
        }
        return this.vault.empty().divisor();
    }

    private @NotNull FluidUnit unit(@NotNull FluidVariant resource, int divisor, int amount) {
        long externalAmount = FabricFluidStorageVault.externalAmountForUnits(amount, divisor);
        return FabricMinecraftFluidUnit.fromVariant(this.nexo, resource, externalAmount);
    }

    private @NotNull FluidVariant variant(@NotNull FluidUnit value) {
        if (value.amount() == 0) {
            return FluidVariant.blank();
        }
        if (value instanceof FabricMinecraftFluidUnit unit) {
            return unit.get();
        }
        Fluid fluid = MinecraftFeatureType.FLUID.convert(value.feature());
        return FluidVariant.of(fluid);
    }

    private long capacity(int slot) {
        FluidUnit empty = this.vault.empty();
        return FabricFluidStorageVault.externalAmountForUnits(this.vault.maxStackAmount(slot), empty.divisor());
    }

    @Override
    protected @NotNull State createSnapshot() {
        return new State(this.vault, this.changed);
    }

    @Override
    protected void readSnapshot(@NotNull State state) {
        state.restore(this.vault);
        this.changed = state.changed();
    }

    @Override
    protected void onFinalCommit() {
        if (this.changed) {
            this.changed = false;
            this.version++;
            this.vault.changed();
        }
    }

    private static int checkedAmount(@NotNull String operation, int amount, int maximum) {
        if (amount < 0 || amount > maximum) {
            throw new IllegalStateException("Vault " + operation + " returned " + amount + " for a maximum of " + maximum);
        }
        return amount;
    }

    public record State(@NotNull List<FluidUnit> slots, boolean changed) {

        State(@NotNull Vault.Slotted<FluidUnit> vault, boolean changed) {
            this(IntStream.range(0, vault.slots()).mapToObj(slot -> vault.get(slot).copy()).toList(), changed);
        }

        void restore(@NotNull Vault.Slotted<FluidUnit> vault) {
            if (this.slots.size() != vault.slots()) {
                throw new IllegalStateException("Vault slot count changed during a Fabric transaction");
            }
            for (int slot = 0; slot < this.slots.size(); slot++) {
                vault.set(slot, this.slots.get(slot).copy());
            }
        }

    }

    private final class Slot implements SingleSlotStorage<FluidVariant> {

        private final int slot;

        private Slot(int slot) {
            this.slot = slot;
        }

        @Override
        public boolean supportsInsertion() {
            return FabricVaultFluidStorage.this.vault.canInsert(this.slot);
        }

        @Override
        public long insert(@NotNull FluidVariant resource, long maxAmount, @NotNull TransactionContext transaction) {
            StoragePreconditions.notBlankNotNegative(resource, maxAmount);
            if (maxAmount == 0 || !this.supportsInsertion()) {
                return 0;
            }
            return FabricVaultFluidStorage.this.insertSlot(this.slot, resource, maxAmount, transaction);
        }

        @Override
        public boolean supportsExtraction() {
            return FabricVaultFluidStorage.this.vault.canExtract(this.slot);
        }

        @Override
        public long extract(@NotNull FluidVariant resource, long maxAmount, @NotNull TransactionContext transaction) {
            StoragePreconditions.notBlankNotNegative(resource, maxAmount);
            if (maxAmount == 0 || !this.supportsExtraction()) {
                return 0;
            }
            return FabricVaultFluidStorage.this.extractSlot(this.slot, resource, maxAmount, transaction);
        }

        @Override
        public boolean isResourceBlank() {
            return this.getResource().isBlank();
        }

        @Override
        public @NotNull FluidVariant getResource() {
            return FabricVaultFluidStorage.this.variant(FabricVaultFluidStorage.this.vault.get(this.slot));
        }

        @Override
        public long getAmount() {
            return FabricVaultFluidStorage.this.amount(FabricVaultFluidStorage.this.vault.get(this.slot));
        }

        @Override
        public long getCapacity() {
            return FabricVaultFluidStorage.this.capacity(this.slot);
        }
    }

    private long insertSlot(int slot, @NotNull FluidVariant resource, long maxAmount, @NotNull TransactionContext transaction) {
        int divisor = this.divisor(slot, resource);
        int requested = FabricFluidStorageVault.unitsForExternalAmount(maxAmount, divisor);
        if (requested == 0) {
            return 0;
        }
        FluidUnit value = this.value(slot, resource, divisor);
        int simulated = checkedAmount("insert", this.vault.insert(slot, value, requested, true), requested);
        if (simulated == 0) {
            return 0;
        }
        this.updateSnapshots(transaction);
        int transferred = checkedAmount("insert", this.vault.insert(slot, value, simulated, false), simulated);
        if (transferred > 0) {
            this.changed = true;
        }
        return FabricFluidStorageVault.externalAmountForUnits(transferred, divisor);
    }

    private long extractSlot(int slot, @NotNull FluidVariant resource, long maxAmount, @NotNull TransactionContext transaction) {
        FluidUnit current = this.vault.get(slot);
        if (current.amount() == 0 || !resource.equals(this.variant(current))) {
            return 0;
        }
        int divisor = current.divisor();
        int requested = FabricFluidStorageVault.unitsForExternalAmount(maxAmount, divisor);
        if (requested == 0) {
            return 0;
        }
        FluidUnit value = current.copy();
        int simulated = checkedAmount("extract", this.vault.extract(slot, value, requested, true), requested);
        if (simulated == 0) {
            return 0;
        }
        this.updateSnapshots(transaction);
        int transferred = checkedAmount("extract", this.vault.extract(slot, value, simulated, false), simulated);
        if (transferred > 0) {
            this.changed = true;
        }
        return FabricFluidStorageVault.externalAmountForUnits(transferred, divisor);
    }

    private long amount(@NotNull FluidUnit value) {
        if (value.amount() == 0) {
            return 0;
        }
        return FabricFluidStorageVault.externalAmountForUnits(value.amount(), value.divisor());
    }

    private @NotNull FluidUnit value(int slot, @NotNull FluidVariant resource, int divisor) {
        FluidUnit current = this.vault.get(slot);
        return current.amount() > 0 && resource.equals(this.variant(current)) ? current.copy() : this.unit(resource, divisor, 1);
    }

}
