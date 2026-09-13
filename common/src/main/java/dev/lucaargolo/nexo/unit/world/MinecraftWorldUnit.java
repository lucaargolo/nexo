package dev.lucaargolo.nexo.unit.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.fluid.MinecraftFluidUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

public abstract class MinecraftWorldUnit extends WorldUnit implements MinecraftUnit<Level> {

    @NotNull
    protected final NexoMinecraft nexo;
    @NotNull
    protected final Level level;

    public MinecraftWorldUnit(@NotNull NexoMinecraft nexo, @NotNull WorldBase feature, @Nullable Role role, @NotNull Level level) {
        super(nexo, feature, role);
        this.nexo = nexo;
        this.level = level;
    }

    @Override
    public @NotNull Level get() {
        return this.level;
    }

    @Override
    public @NotNull Side side() {
        return this.level.isClientSide ? Side.CLIENT : Side.SERVER;
    }

    @Override
    public @Nullable BlockUnit getBlock(@NotNull Vector3i pos) {
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        BlockState state = level.getBlockState(mcPos);
        if (state.isAir()) {
            return null;
        }
        return this.nexo.blockToUnit(level, mcPos, state);
    }

    @Override
    public boolean setBlock(@NotNull Vector3i pos, @NotNull BlockUnit block) {
        if (!(block instanceof MinecraftBlockUnit minecraftBlock)) {
            throw new IllegalArgumentException("MinecraftWorldUnit only accepts MinecraftBlockUnit instances");
        }
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        return level.setBlockAndUpdate(mcPos, minecraftBlock.get());
    }

    @Override
    public @Nullable FluidUnit getFluid(@NotNull Vector3i pos) {
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        FluidState state = level.getFluidState(mcPos);
        if (state.isEmpty()) {
            return null;
        }
        return this.nexo.fluidToUnit(level, mcPos, state);
    }

    @Override
    public boolean setFluid(@NotNull Vector3i pos, @NotNull FluidUnit fluid) {
        if (!(fluid instanceof MinecraftFluidUnit minecraftFluid)) {
            throw new IllegalArgumentException("MinecraftWorldUnit only accepts MinecraftFluidUnit instances");
        }
        BlockPos mcPos = new BlockPos(pos.x, pos.y, pos.z);
        FluidState fluidState = minecraftFluid.getState();
        return setFluid(level, mcPos, fluidState);
    }

    public static boolean setFluid(Level level, BlockPos pos, FluidState fluidState) {
        Fluid mcFluid = fluidState.getType();
        BlockState blockState = level.getBlockState(pos);
        // Removing fluid from a waterlogged block
        if (fluidState.isEmpty()) {
            if (blockState.hasProperty(BlockStateProperties.WATERLOGGED) && blockState.getValue(BlockStateProperties.WATERLOGGED)) {

                return level.setBlockAndUpdate(
                        pos,
                        blockState.setValue(BlockStateProperties.WATERLOGGED, false)
                );
            }

            return false;
        }

        // Respect waterlogging / fluid-container behavior
        if (blockState.getBlock() instanceof LiquidBlockContainer container) {
            if (container.canPlaceLiquid(null, level, pos, blockState, mcFluid)) {
                return container.placeLiquid(level, pos, blockState, fluidState);
            }
        }

        // If the block can simply be replaced by the fluid
        if (blockState.canBeReplaced(mcFluid)) {
            return level.setBlockAndUpdate(pos, fluidState.createLegacyBlock());
        }

        return false;
    }
}
