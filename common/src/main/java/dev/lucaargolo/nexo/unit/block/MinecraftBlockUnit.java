package dev.lucaargolo.nexo.unit.block;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.mixed.DataModifierTargetMixed;
import dev.lucaargolo.nexo.unit.MinecraftContainerVault;
import dev.lucaargolo.nexo.unit.MinecraftCauldronFluidVault;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;

public abstract class MinecraftBlockUnit extends BlockUnit implements MinecraftUnit<BlockState>, DataModifierTargetMixed {

    protected final @NotNull NexoMinecraft nexo;
    protected final @Nullable Level level;
    protected final @Nullable MinecraftWorldUnit world;
    protected final @Nullable BlockPos position;
    protected final @Nullable BlockEntity entity;
    protected final @Nullable Direction direction;
    protected final @NotNull BlockState state;

    private @Nullable Map<Location, Map<Location, DataModifier<?>>> transientModifiers;

    public MinecraftBlockUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull BlockBase feature,
            @Nullable Role role,
            @Nullable MinecraftWorldUnit world,
            @Nullable BlockPos position,
            @NotNull BlockState state,
            @Nullable BlockEntity entity,
            @Nullable Direction direction
    ) {
        super(nexo.minecraft(), feature, role);
        this.nexo = nexo;
        this.world = world;
        this.level = world != null ? world.liveLevel() : null;
        this.position = position;
        this.state = state;
        this.entity = entity;
        this.direction = direction;
    }

    @Override
    public @Nullable MinecraftWorldUnit world() {
        return world;
    }

    @Override
    public @Nullable Vector3i position() {
        return this.position != null ? new Vector3i(this.position.getX(), this.position.getY(), this.position.getZ()) : null;
    }

    @Override
    public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
        Map<String, Function<BlockUnit, Vault.Slotted<U>>> featureVaults = this.feature.vaults(type);
        if (!featureVaults.isEmpty()) {
            Set<String> keys = new LinkedHashSet<>(featureVaults.keySet());
            if (type == ItemUnit.class && this.container() != null) {
                keys.add("inventory");
            }
            if (type == FluidUnit.class && MinecraftCauldronFluidVault.create(this.nexo, type, this.level, this.position) != null) {
                keys.add("fluid");
            }
            return Collections.unmodifiableSet(keys);
        }
        if (type == ItemUnit.class) {
            if (this.container() != null) {
                return Set.of("inventory");
            }
        }
        if (type == FluidUnit.class && MinecraftCauldronFluidVault.create(this.nexo, type, this.level, this.position) != null) {
            return Set.of("fluid");
        }
        return Set.of();
    }

    @Override
    public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
        Function<BlockUnit, Vault.Slotted<U>> factory = this.feature.vaults(type).get(key);
        if (factory != null) {
            return factory.apply(this);
        }
        if (type == ItemUnit.class) {
            if (key.equals("inventory")) {
                return MinecraftContainerVault.create(this.nexo, type, this.container());
            }
        }
        if (type == FluidUnit.class && key.equals("fluid")) {
            return MinecraftCauldronFluidVault.create(this.nexo, type, this.level, this.position);
        }
        return null;
    }

    @Override
    public void drop(@NotNull ItemUnit item) {
        if (!(item instanceof MinecraftItemUnit minecraftItem)) {
            throw new IllegalArgumentException("MinecraftBlockUnit only accepts MinecraftItemUnit instances");
        }
        if (this.level != null && this.position != null) {
            ItemStack stack = minecraftItem.get();
            if (!stack.isEmpty()) {
                Block.popResource(this.level, this.position, stack.copy());
            }
        }
    }

    @Override
    public @Nullable Map<Location, Map<Location, DataModifier<?>>> nexo$transientModifiers(boolean create) {
        if (this.transientModifiers == null && create) {
            this.transientModifiers = new LinkedHashMap<>();
        }
        return this.transientModifiers;
    }

    public @NotNull BlockState get() {
        return this.state;
    }

    public @Nullable BlockEntity blockEntity() {
        return this.entity;
    }

    protected final @NotNull BlockUnit applyState(@NotNull BlockState updated) {
        if (world != null && position != null) {
            world.setBlock(position, updated);
            if (level == null) {
                Vector3i blockPos = new Vector3i(this.position.getX(), this.position.getY(), this.position.getZ());
                return Objects.requireNonNull(world.getBlock(blockPos));
            }
        }
        return nexo.stateToUnit(updated);
    }

    private @Nullable Container container() {
        return this.entity instanceof Container container ? container : null;
    }

}
