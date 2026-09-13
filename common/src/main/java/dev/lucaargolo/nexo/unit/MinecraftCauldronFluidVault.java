package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.unit.Stackable;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeatureType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public final class MinecraftCauldronFluidVault implements Vault.Slotted<FluidUnit> {

    private static final int WATER_LEVELS = 3;

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull Level level;
    private final @NotNull BlockPos position;
    private final @NotNull FluidUnit empty;

    public MinecraftCauldronFluidVault(@NotNull NexoMinecraft nexo, @NotNull Level level, @NotNull BlockPos position) {
        this.nexo = nexo;
        this.level = level;
        this.position = position;
        FluidUnit water = nexo.unit(MinecraftFeatureType.FLUID.convert(nexo, Fluids.WATER));
        this.empty = water.decrement(water.amount(), water.divisor());
    }

    @Override
    public @NotNull FluidUnit empty() {
        return this.empty.copy();
    }

    @Override
    public boolean canInsert() {
        Fluid fluid = this.currentFluid();
        return this.isEmptyCauldron() || fluid != null && this.currentLevel(fluid) < this.maxLevel(fluid);
    }

    @Override
    public boolean canInsert(int slot) {
        Objects.checkIndex(slot, this.slots());
        return this.canInsert();
    }

    @Override
    public boolean canInsert(@NotNull FluidUnit value) {
        Fluid fluid = this.fluid(value);
        Fluid current = this.currentFluid();
        return this.canInsert() && (current == null || current.isSame(fluid));
    }

    @Override
    public boolean canInsert(int slot, @NotNull FluidUnit value) {
        Objects.checkIndex(slot, this.slots());
        return this.canInsert(value);
    }

    @Override
    public boolean canExtract() {
        Fluid fluid = this.currentFluid();
        return fluid != null && this.currentLevel(fluid) > 0;
    }

    @Override
    public boolean canExtract(int slot) {
        Objects.checkIndex(slot, this.slots());
        return this.canExtract();
    }

    public boolean canExtract(@NotNull FluidUnit value) {
        Fluid current = this.currentFluid();
        return this.canExtract() && current != null && current.isSame(this.fluid(value));
    }

    public boolean canExtract(int slot, @NotNull FluidUnit value) {
        Objects.checkIndex(slot, this.slots());
        return this.canExtract(value);
    }

    @Override
    public void clear() {
        if (this.canExtract()) {
            this.level.setBlockAndUpdate(this.position, Blocks.CAULDRON.defaultBlockState());
        }
    }

    @Override
    public int maxStackAmount() {
        return 1;
    }

    @Override
    public int slots() {
        return 1;
    }

    @Override
    public @NotNull FluidUnit get(int slot) {
        Objects.checkIndex(slot, this.slots());
        Fluid fluid = this.currentFluid();
        if (fluid == null) {
            if (!this.isEmptyCauldron()) {
                throw new IllegalStateException("Cauldron state does not store a supported fluid");
            }
            return this.empty();
        }
        FluidUnit full = this.nexo.unit(MinecraftFeatureType.FLUID.convert(this.nexo, fluid));
        int level = this.currentLevel(fluid);
        long numerator = (long) level * full.amount();
        if (numerator % full.divisor() != 0) {
            throw new IllegalStateException("Cauldron fluid cannot be represented by " + full.getClass().getSimpleName());
        }
        int amount = Math.toIntExact(numerator / full.divisor());
        return full.decrement(full.amount() - amount, full.divisor());
    }

    @Override
    public @NotNull FluidUnit set(int slot, @NotNull FluidUnit value) {
        Objects.checkIndex(slot, this.slots());
        FluidUnit previous = this.get(slot);
        if (value.amount() == 0) {
            this.clear();
            return previous;
        }

        Fluid fluid = this.fluid(value);
        Fluid current = this.currentFluid();
        if (current == null && !this.isEmptyCauldron()) {
            throw new IllegalStateException("Cauldron state does not store a supported fluid");
        }
        if (current != null && !current.isSame(fluid)) {
            throw new IllegalArgumentException("Cauldron fluid does not match " + value.feature().location());
        }
        int levels = this.toLevels(value, fluid);
        if (levels <= 0 || levels > this.maxLevel(fluid)) {
            throw new IllegalArgumentException("Fluid amount does not fit in cauldron");
        }
        this.set(fluid, 0, levels);
        return previous;
    }

    @Override
    public int insert(@NotNull FluidUnit value, int max, boolean simulate) {
        if (max < 0) {
            throw new IllegalArgumentException("Insertion amount cannot be negative");
        }
        return max == 0 ? 0 : this.insert(0, value, max, simulate);
    }

    @Override
    public int insert(int slot, @NotNull FluidUnit value, int max, boolean simulate) {
        Objects.checkIndex(slot, this.slots());
        if (max < 0) {
            throw new IllegalArgumentException("Insertion amount cannot be negative");
        }
        if (max == 0 || !this.canInsert(value)) {
            return 0;
        }

        Fluid fluid = this.fluid(value);
        int levelsPerBucket = this.levelsPerBucket(fluid);
        int currentLevel = this.currentFluid() == null ? 0 : this.currentLevel(fluid);
        int availableLevels = this.maxLevel(fluid) - currentLevel;
        int levels = (int) Math.min(availableLevels, (long) max * levelsPerBucket / value.divisor());
        levels -= levels % (levelsPerBucket / Stackable.greatestCommonDivisor(levelsPerBucket, value.divisor()));
        int inserted = (int) ((long) levels * value.divisor() / levelsPerBucket);
        if (inserted <= 0) {
            return 0;
        }
        if (!simulate) {
            this.set(fluid, currentLevel, levels);
        }
        return inserted;
    }

    @Override
    public int extract(int slot, @NotNull FluidUnit value, int max, boolean simulate) {
        Objects.checkIndex(slot, this.slots());
        if (max < 0) {
            throw new IllegalArgumentException("Extraction amount cannot be negative");
        }
        if (max == 0 || !this.canExtract(value)) {
            return 0;
        }

        Fluid fluid = this.currentFluid();
        if(fluid == null) {
            return 0;
        }
        int levelsPerBucket = this.levelsPerBucket(fluid);
        int currentLevel = this.currentLevel(fluid);
        int levels = (int) Math.min(currentLevel, (long) max * levelsPerBucket / value.divisor());
        levels -= levels % (levelsPerBucket / Stackable.greatestCommonDivisor(levelsPerBucket, value.divisor()));
        int extracted = (int) ((long) levels * value.divisor() / levelsPerBucket);
        if (extracted <= 0) {
            return 0;
        }
        if (!simulate) {
            this.set(fluid, currentLevel, -levels);
        }
        return extracted;
    }

    @Override
    public int extract(@NotNull FluidUnit value, int max, boolean simulate) {
        if (max < 0) {
            throw new IllegalArgumentException("Extraction amount cannot be negative");
        }
        return max == 0 ? 0 : this.extract(0, value, max, simulate);
    }

    @Override
    public boolean isEmpty(int slot) {
        Objects.checkIndex(slot, this.slots());
        return this.isEmptyCauldron();
    }

    @Override
    public int maxStackAmount(int slot, @NotNull FluidUnit value) {
        Objects.checkIndex(slot, this.slots());
        Fluid fluid = this.fluid(value);
        Fluid current = this.currentFluid();
        if (current != null && !current.isSame(fluid)) {
            return 0;
        }
        long capacity = (long) this.maxLevel(fluid) * value.divisor() / this.levelsPerBucket(fluid);
        return (int) Math.min(Integer.MAX_VALUE, capacity);
    }

    private boolean isEmptyCauldron() {
        return this.level.getBlockState(this.position).is(Blocks.CAULDRON);
    }

    private @Nullable Fluid currentFluid() {
        Block block = this.level.getBlockState(this.position).getBlock();
        if (block == Blocks.WATER_CAULDRON) {
            return Fluids.WATER;
        }
        if (block == Blocks.LAVA_CAULDRON) {
            return Fluids.LAVA;
        }
        return null;
    }

    private int currentLevel(@NotNull Fluid fluid) {
        BlockState state = this.level.getBlockState(this.position);
        return fluid.isSame(Fluids.WATER) ? state.getValue(LayeredCauldronBlock.LEVEL) : 1;
    }

    private int maxLevel(@NotNull Fluid fluid) {
        return fluid.isSame(Fluids.WATER) ? WATER_LEVELS : 1;
    }

    private int levelsPerBucket(@NotNull Fluid fluid) {
        return this.maxLevel(fluid);
    }

    private @NotNull Fluid fluid(@NotNull FluidUnit value) {
        Fluid fluid = MinecraftFeatureType.FLUID.convert(value.feature());
        if (!fluid.isSame(Fluids.WATER) && !fluid.isSame(Fluids.LAVA)) {
            throw new IllegalArgumentException("Cauldron does not support fluid " + value.feature().location());
        }
        return fluid;
    }

    private int toLevels(@NotNull FluidUnit value, @NotNull Fluid fluid) {
        long numerator = (long) value.amount() * this.levelsPerBucket(fluid);
        if (numerator % value.divisor() != 0) {
            throw new IllegalArgumentException("Fluid amount cannot be represented by cauldron levels");
        }
        return Math.toIntExact(numerator / value.divisor());
    }

    private void set(@NotNull Fluid fluid, int currentLevel, int change) {
        int level = currentLevel + change;
        if (level == 0) {
            this.level.setBlockAndUpdate(this.position, Blocks.CAULDRON.defaultBlockState());
            return;
        }
        BlockState state = fluid.isSame(Fluids.WATER)
                ? Blocks.WATER_CAULDRON.defaultBlockState().setValue(LayeredCauldronBlock.LEVEL, level)
                : Blocks.LAVA_CAULDRON.defaultBlockState();
        this.level.setBlockAndUpdate(this.position, state);
    }

    public static @Nullable <U extends Unit<?>> Vault<U> create(@NotNull NexoMinecraft nexo, @NotNull Class<U> type, @Nullable Level level, @Nullable BlockPos position) {
        if (level == null || position == null) {
            return null;
        }
        if (type != FluidUnit.class) {
            throw new IllegalArgumentException("Tried to create non FluidUnit MinecraftCauldronFluidVault");
        }
        Block block = level.getBlockState(position).getBlock();
        if (block != Blocks.CAULDRON && block != Blocks.WATER_CAULDRON && block != Blocks.LAVA_CAULDRON) {
            return null;
        }
        if (block == Blocks.WATER_CAULDRON) {
            int levelAmount = level.getBlockState(position).getValue(LayeredCauldronBlock.LEVEL);
            FluidUnit full = nexo.unit(MinecraftFeatureType.FLUID.convert(nexo, Fluids.WATER));
            if ((long) levelAmount * full.amount() % full.divisor() != 0) {
                return null;
            }
        }
        return Nexo.<Vault<U>>type(Vault.class).cast(new MinecraftCauldronFluidVault(nexo, level, position));
    }

}
