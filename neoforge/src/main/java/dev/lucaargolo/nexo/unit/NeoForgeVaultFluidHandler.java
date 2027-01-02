package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.unit.Stackable;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.unit.fluid.NeoForgeMinecraftFluidUnit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandlerItem;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

public class NeoForgeVaultFluidHandler implements IFluidHandler {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull List<Vault.Slotted<FluidUnit>> vaults;
    private final @NotNull FluidUnit empty;
    private final int[] offsets;
    private final int tanks;

    public NeoForgeVaultFluidHandler(@NotNull NexoMinecraft nexo, @NotNull List<? extends Vault.Slotted<FluidUnit>> vaults) {
        this.nexo = nexo;
        this.vaults = List.copyOf(vaults);
        FluidUnit water = Objects.requireNonNull(nexo.units().create(MinecraftFeature.FLUID.convert(nexo, Fluids.WATER).identity()));
        this.empty = water.decrement(water.amount(), water.divisor());
        this.offsets = new int[this.vaults.size() + 1];
        for (int index = 0; index < this.vaults.size(); index++) {
            this.offsets[index + 1] = Math.addExact(this.offsets[index], this.vaults.get(index).slots());
        }
        this.tanks = this.offsets[this.offsets.length - 1];
    }

    @Override
    public int getTanks() {
        return this.tanks;
    }

    @Override
    public @NotNull FluidStack getFluidInTank(int tank) {
        int vaultIndex = this.vaultIndex(tank);
        Vault.Slotted<FluidUnit> vault = this.vaults.get(vaultIndex);
        return this.stack(vault.get(tank - this.offsets[vaultIndex]));
    }

    @Override
    public int getTankCapacity(int tank) {
        int vaultIndex = this.vaultIndex(tank);
        Vault.Slotted<FluidUnit> vault = this.vaults.get(vaultIndex);
        int slot = tank - this.offsets[vaultIndex];
        long capacity = externalAmount(vault.empty().divisor(), vault.maxStackAmount(slot));
        if (capacity < 0) {
            throw new IllegalStateException("Fluid vault capacity cannot be represented by NeoForge millibuckets");
        }
        return Math.toIntExact(Math.min(Integer.MAX_VALUE, capacity));
    }

    @Override
    public boolean isFluidValid(int tank, @NotNull FluidStack stack) {
        int vaultIndex = this.vaultIndex(tank);
        if (stack.isEmpty() || !stack.isComponentsPatchEmpty()) {
            return false;
        }
        Vault.Slotted<FluidUnit> vault = this.vaults.get(vaultIndex);
        return vault.canInsert(tank - this.offsets[vaultIndex], this.unit(stack));
    }

    @Override
    public int fill(@NotNull FluidStack resource, @NotNull FluidAction action) {
        if (resource.isEmpty() || !resource.isComponentsPatchEmpty()) {
            return 0;
        }
        FluidUnit value = this.unit(resource);
        int filled = 0;
        for (int tank = 0; tank < this.tanks && filled < value.amount(); tank++) {
            int vaultIndex = this.vaultIndex(tank);
            Vault.Slotted<FluidUnit> vault = this.vaults.get(vaultIndex);
            int slot = tank - this.offsets[vaultIndex];
            int maximum = value.amount() - filled;
            FluidUnit current = vault.get(slot);
            FluidUnit request = current.amount() > 0 && this.fluid(current) == resource.getFluid() ? current.copy() : value;
            if (!vault.canInsert(slot, request)) {
                continue;
            }
            int inserted = checkedAmount("insert", vault.insert(slot, request, maximum, action.simulate()), maximum);
            filled += inserted;
            if (inserted > 0 && action.execute()) {
                vault.changed();
            }
        }
        return Math.toIntExact(externalAmount(value.divisor(), filled));
    }

    @Override
    public @NotNull FluidStack drain(@NotNull FluidStack resource, @NotNull FluidAction action) {
        if (resource.isEmpty() || !resource.isComponentsPatchEmpty()) {
            return FluidStack.EMPTY;
        }
        FluidUnit value = this.unit(resource);
        int drained = 0;
        for (int tank = 0; tank < this.tanks && drained < value.amount(); tank++) {
            int vaultIndex = this.vaultIndex(tank);
            Vault.Slotted<FluidUnit> vault = this.vaults.get(vaultIndex);
            int slot = tank - this.offsets[vaultIndex];
            FluidUnit current = vault.get(slot);
            if (current.amount() == 0 || this.fluid(current) != resource.getFluid()) {
                continue;
            }
            int maximum = value.amount() - drained;
            int extracted = checkedAmount("extract", vault.extract(slot, current, maximum, action.simulate()), maximum);
            drained += extracted;
            if (extracted > 0 && action.execute()) {
                vault.changed();
            }
        }
        return drained == 0 ? FluidStack.EMPTY : new FluidStack(resource.getFluid(), Math.toIntExact(externalAmount(value.divisor(), drained)));
    }

    @Override
    public @NotNull FluidStack drain(int maxDrain, @NotNull FluidAction action) {
        if (maxDrain <= 0) {
            return FluidStack.EMPTY;
        }
        for (int tank = 0; tank < this.tanks; tank++) {
            int vaultIndex = this.vaultIndex(tank);
            Vault.Slotted<FluidUnit> vault = this.vaults.get(vaultIndex);
            int slot = tank - this.offsets[vaultIndex];
            FluidUnit current = vault.get(slot);
            if (current.amount() == 0) {
                continue;
            }
            int maximum = unitsForExternalAmount(maxDrain, current.divisor());
            if (maximum == 0) {
                continue;
            }
            int extracted = checkedAmount("extract", vault.extract(slot, current, maximum, action.simulate()), maximum);
            if (extracted > 0) {
                if (action.execute()) {
                    vault.changed();
                }
                return new FluidStack(this.fluid(current), Math.toIntExact(externalAmount(current.divisor(), extracted)));
            }
        }
        return FluidStack.EMPTY;
    }

    private int vaultIndex(int tank) {
        Objects.checkIndex(tank, this.tanks);
        for (int index = 0; index < this.vaults.size(); index++) {
            if (tank < this.offsets[index + 1]) {
                return index;
            }
        }
        throw new IllegalStateException("Vault tank index was not mapped");
    }

    private @NotNull FluidStack stack(@NotNull FluidUnit value) {
        if (value.amount() == 0) {
            return FluidStack.EMPTY;
        }
        long amount = externalAmount(value.divisor(), value.amount());
        if (amount < 0) {
            throw new IllegalStateException("Fluid amount cannot be represented by NeoForge millibuckets");
        }
        if (value instanceof NeoForgeMinecraftFluidUnit unit) {
            FluidStack stack = unit.get().copy();
            stack.setAmount(Math.toIntExact(amount));
            return stack;
        }
        return new FluidStack(this.fluid(value), Math.toIntExact(amount));
    }

    private @NotNull FluidUnit unit(@NotNull FluidStack stack) {
        if (stack.isEmpty()) {
            return this.empty.copy();
        }
        if (!stack.isComponentsPatchEmpty()) {
            throw new IllegalArgumentException(this.getClass().getSimpleName() + " does not support fluid components");
        }
        return NeoForgeMinecraftFluidUnit.fromStack(this.nexo, stack);
    }

    private @NotNull Fluid fluid(@NotNull FluidUnit value) {
        if (value instanceof NeoForgeMinecraftFluidUnit unit && !unit.get().isEmpty()) {
            return unit.get().getFluid();
        }
        return MinecraftFeature.FLUID.convert(value.feature());
    }

    private static long externalAmount(int divisor, long amount) {
        if (divisor <= 0 || amount < 0) {
            throw new IllegalArgumentException("Fluid divisor must be positive and amount cannot be negative");
        }
        long numerator = Math.multiplyExact(amount, FluidType.BUCKET_VOLUME);
        return numerator % divisor == 0 ? numerator / divisor : -1;
    }

    private static int unitsForExternalAmount(long amount, int divisor) {
        if (amount <= 0) {
            return 0;
        }
        long quotient = amount / FluidType.BUCKET_VOLUME;
        long remainder = amount % FluidType.BUCKET_VOLUME;
        long units = quotient > Integer.MAX_VALUE / (long) divisor
                ? Integer.MAX_VALUE
                : quotient * divisor + remainder * divisor / FluidType.BUCKET_VOLUME;
        units = Math.min(Integer.MAX_VALUE, units);
        long period = divisor / Stackable.greatestCommonDivisor(divisor, FluidType.BUCKET_VOLUME);
        units -= units % period;
        return Math.toIntExact(Math.min(Integer.MAX_VALUE, units));
    }

    private static int checkedAmount(@NotNull String operation, int amount, int maximum) {
        if (amount < 0 || amount > maximum) {
            throw new IllegalStateException("Vault " + operation + " returned " + amount + " for a maximum of " + maximum);
        }
        return amount;
    }

    public static final class Item extends NeoForgeVaultFluidHandler implements IFluidHandlerItem {

        private final @NotNull ItemStack container;

        public Item(@NotNull NexoMinecraft nexo, @NotNull ItemStack container, @NotNull List<? extends Vault.Slotted<FluidUnit>> vaults) {
            super(nexo, vaults);
            this.container = container;
        }

        @Override
        public @NotNull ItemStack getContainer() {
            return this.container;
        }

        @Override
        public int fill(@NotNull FluidStack resource, @NotNull FluidAction action) {
            return this.container.getCount() == 1 ? super.fill(resource, action) : 0;
        }

        @Override
        public @NotNull FluidStack drain(@NotNull FluidStack resource, @NotNull FluidAction action) {
            return this.container.getCount() == 1 ? super.drain(resource, action) : FluidStack.EMPTY;
        }

        @Override
        public @NotNull FluidStack drain(int maxDrain, @NotNull FluidAction action) {
            return this.container.getCount() == 1 ? super.drain(maxDrain, action) : FluidStack.EMPTY;
        }
    }

}
