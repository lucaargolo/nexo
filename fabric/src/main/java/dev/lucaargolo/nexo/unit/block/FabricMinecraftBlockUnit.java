package dev.lucaargolo.nexo.unit.block;

import com.google.common.collect.ImmutableSet;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.unit.FabricAttachmentData;
import dev.lucaargolo.nexo.unit.FabricFluidStorageVault;
import dev.lucaargolo.nexo.unit.FabricItemStorageVault;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

public class FabricMinecraftBlockUnit extends MinecraftBlockUnit{

    public FabricMinecraftBlockUnit(@NotNull NexoMinecraft nexo, @NotNull BlockBase feature, @Nullable Role role, @Nullable Level level, @Nullable BlockPos position, @NotNull BlockState state, @Nullable BlockEntity entity) {
        this(nexo, feature, role, level, position, state, entity, null);
    }

    public FabricMinecraftBlockUnit(@NotNull NexoMinecraft nexo, @NotNull BlockBase feature, @Nullable Role role, @Nullable Level level, @Nullable BlockPos position, @NotNull BlockState state, @Nullable BlockEntity entity, @Nullable Direction direction) {
        super(nexo, feature, role, level, position, state, entity, direction);
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> data() {
        if (this.entity == null) {
            return List.of();
        }
        List<@NotNull DataBase<?>> componentData = new ArrayList<>();
        this.entity.collectComponents().forEach(component -> componentData.add(MinecraftFeature.DATA.convert(this.nexo, component.type())));
        CompoundTag tag = this.entity.saveWithFullMetadata(this.nexo.getRegistryHandler().access());
        this.entity.removeComponentsFromTag(tag);
        return FabricAttachmentData.data(this.nexo, this.entity, componentData, tag, MinecraftFeature.DATA.convert(this.nexo, DataComponents.BLOCK_ENTITY_DATA));
    }

    @Override
    public <D> D getBaseData(@NotNull DataBase<D> data) {
        if (data instanceof DataBase.Constrained<?> constrained && this.feature.initialData().contains(constrained)) {
            return data.cast(MinecraftUnit.getStateData(this.state, constrained));
        } else if (this.entity != null) {
            return FabricAttachmentData.getData(this.nexo, this.feature.initialData(), this.entity, data);
        } else if (data instanceof DataBase.Constrained<?>) {
            throw new IllegalArgumentException("Tried to get non-initial constrained data " + data + " from non-dynamic MinecraftBlockUnit");
        } else {
            throw new IllegalArgumentException("Tried to get non-constrained data " + data + " from non-dynamic MinecraftBlockUnit");
        }
    }

    @Override
    public <D> D getData(@NotNull DataBase<D> data) {
        D base = this.getBaseData(data);
        if (this.entity != null) {
            return FabricAttachmentData.applyModifiers(this.nexo, this.entity, data, base);
        }
        return MinecraftDataModifiers.apply(this, null, data, base);
    }

    @NotNull
    @Override
    public <D> BlockUnit setData(@NotNull DataBase<D> data, @Nullable D d) {
        if (data instanceof DataBase.Constrained<?> constrained && this.feature.initialData().contains(constrained)) {
            BlockState state = MinecraftUnit.setStateData(this.state, constrained, d);
            if (this.level != null && this.position != null) {
                this.level.setBlockAndUpdate(this.position, state);
            }
            return this.nexo.stateToUnit(state);
        } else if (this.entity != null) {
            FabricAttachmentData.setData(this.nexo, this.entity, data, d);
            return this;
        } else if (data instanceof DataBase.Constrained<?>) {
            throw new IllegalArgumentException("Tried to set non-initial constrained data " + data + " to non-dynamic MinecraftBlockUnit");
        } else {
            throw new IllegalArgumentException("Tried to set non-constrained data " + data + " to non-dynamic MinecraftBlockUnit");
        }
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull DataBase<D> data) {
        if (this.entity != null) {
            return FabricAttachmentData.getModifiers(this.nexo, this.entity, data);
        }
        return MinecraftDataModifiers.getModifiers(this, null, data);
    }

    @Override
    public <D> @NotNull BlockUnit addModifier(@NotNull DataBase<D> data, @NotNull DataModifier<D> modifier) {
        if (this.entity != null) {
            FabricAttachmentData.addModifier(this.nexo, this.entity, data, modifier);
            return this;
        }
        if (modifier.persistent()) {
            throw new IllegalArgumentException("Cannot add persistent modifier to non-dynamic MinecraftBlockUnit");
        }
        MinecraftDataModifiers.addTransient(this, data, modifier);
        return this;
    }

    @Override
    public <D> @NotNull BlockUnit removeModifier(@NotNull DataBase<D> data, @NotNull Location id) {
        if (this.entity != null) {
            FabricAttachmentData.removeModifier(this.nexo, this.entity, data, id);
        } else {
            MinecraftDataModifiers.removeTransient(this, data, id);
        }
        return this;
    }

    @Override
    public <D> @NotNull BlockUnit clearModifiers(@NotNull DataBase<D> data) {
        if (this.entity != null) {
            FabricAttachmentData.clearModifiers(this.nexo, this.entity, data);
        } else {
            MinecraftDataModifiers.clearTransient(this, data);
        }
        return this;
    }

    @Override
    public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
        Set<String> base = super.vaults(type);
        if (!base.isEmpty()) {
            return base;
        }
        if(type == ItemUnit.class) {
            if (this.itemStorage() != null) {
                return Set.of("inventory");
            }
        }
        if (type == FluidUnit.class && this.fluidStorage() != null) {
            return Set.of("fluid");
        }
        return base;
    }

    @Override
    public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
        if(type == ItemUnit.class) {
            if (key.equals("inventory")) {
                Vault<U> vault = FabricItemStorageVault.create(this.nexo, type, this.itemStorage());
                return vault != null ? vault : super.vault(type, key);
            }
        }
        if (type == FluidUnit.class && key.equals("fluid")) {
            Vault<U> vanilla = super.vault(type, key);
            if (vanilla != null) {
                return vanilla;
            }
            Vault<U> vault = FabricFluidStorageVault.create(this.nexo, type, this.fluidStorage());
            return vault != null ? vault : super.vault(type, key);
        }
        return super.vault(type, key);
    }

    private @Nullable Storage<ItemVariant> itemStorage() {
        if (this.level == null || this.position == null) {
            return null;
        }
        return ItemStorage.SIDED.find(this.level, this.position, this.state, this.entity, this.direction);
    }

    private @Nullable Storage<FluidVariant> fluidStorage() {
        if (this.level == null || this.position == null) {
            return null;
        }
        return FluidStorage.SIDED.find(this.level, this.position, this.state, this.entity, this.direction);
    }

}
