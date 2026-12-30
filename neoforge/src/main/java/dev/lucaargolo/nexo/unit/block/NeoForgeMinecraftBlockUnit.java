package dev.lucaargolo.nexo.unit.block;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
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
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.NeoForgeAttachmentData;
import dev.lucaargolo.nexo.unit.NeoForgeFluidHandlerVault;
import dev.lucaargolo.nexo.unit.NeoForgeItemHandlerVault;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

public class NeoForgeMinecraftBlockUnit extends MinecraftBlockUnit {

    public NeoForgeMinecraftBlockUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull BlockBase feature,
            @Nullable Role role,
            @Nullable MinecraftWorldUnit world,
            @Nullable BlockPos position,
            @NotNull BlockState state,
            @Nullable BlockEntity entity,
            @Nullable Direction direction
    ) {
        super(nexo, feature, role, world, position, state, entity, direction);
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
        return NeoForgeAttachmentData.data(this.nexo, this.entity, componentData, tag, MinecraftFeature.DATA.convert(this.nexo, DataComponents.BLOCK_ENTITY_DATA));
    }

    @Override
    public <D> @Nullable D getBaseData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return null;
        }
        if (resolved instanceof DataBase.Constrained<?> constrained && this.feature.initialData().contains(data)) {
            return Nexo.<D>type(constrained.valueClass()).cast(MinecraftUnit.getStateData(this.state, constrained));
        } else if (this.entity != null) {
            return NeoForgeAttachmentData.getData(this.nexo, this.feature.initialData(), this.entity, resolved);
        } else if (resolved instanceof DataBase.Constrained<?>) {
            throw new IllegalArgumentException("Tried to get non-initial constrained data " + resolved + " from non-dynamic MinecraftBlockUnit");
        } else {
            throw new IllegalArgumentException("Tried to get non-constrained data " + resolved + " from non-dynamic MinecraftBlockUnit");
        }
    }

    @Override
    public <D> @Nullable D getData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return null;
        }
        D base = this.getBaseData(data);
        if (this.entity != null) {
            return NeoForgeAttachmentData.applyModifiers(this.nexo, this.entity, resolved, base);
        }
        return MinecraftDataModifiers.apply(this, null, resolved, base);
    }

    @Override
    public <D> @NotNull BlockUnit setData(@NotNull Feature.Identity<? extends DataBase<D>> data, @Nullable D d) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        if (resolved instanceof DataBase.Constrained<?> constrained && this.feature.initialData().contains(data)) {
            if (d == null) {
                throw new IllegalArgumentException("Constrained state data cannot be null: " + constrained);
            }
            BlockState state = MinecraftUnit.setStateData(this.state, constrained, d);
            return this.applyState(state);
        } else if (this.entity != null) {
            NeoForgeAttachmentData.setData(this.nexo, this.entity, resolved, d);
            return this;
        } else if (resolved instanceof DataBase.Constrained<?>) {
            throw new IllegalArgumentException("Tried to set non-initial constrained data " + resolved + " to non-dynamic MinecraftBlockUnit");
        } else {
            throw new IllegalArgumentException("Tried to set non-constrained data " + resolved + " to non-dynamic MinecraftBlockUnit");
        }
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return List.of();
        }
        if (this.entity != null) {
            return NeoForgeAttachmentData.getModifiers(this.nexo, this.entity, resolved);
        }
        return MinecraftDataModifiers.getModifiers(this, null, resolved);
    }

    @Override
    public <D> @NotNull BlockUnit addModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull DataModifier<D> modifier) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        if (this.entity != null) {
            NeoForgeAttachmentData.addModifier(this.nexo, this.entity, resolved, modifier);
            return this;
        }
        if (modifier.persistent()) {
            throw new IllegalArgumentException("Cannot add persistent modifier to non-dynamic MinecraftBlockUnit");
        }
        MinecraftDataModifiers.addTransient(this, resolved, modifier);
        return this;
    }

    @Override
    public <D> @NotNull BlockUnit removeModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        if (this.entity != null) {
            NeoForgeAttachmentData.removeModifier(this.nexo, this.entity, resolved, id);
        } else {
            MinecraftDataModifiers.removeTransient(this, resolved, id);
        }
        return this;
    }

    @Override
    public <D> @NotNull BlockUnit clearModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        if (this.entity != null) {
            NeoForgeAttachmentData.clearModifiers(this.nexo, this.entity, resolved);
        } else {
            MinecraftDataModifiers.clearTransient(this, resolved);
        }
        return this;
    }

    @Override
    public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
        Set<String> base = super.vaults(type);
        if (!base.isEmpty()) {
            return base;
        }
        if (type == ItemUnit.class) {
            if (this.itemHandler() != null) {
                return Set.of("inventory");
            }
        }
        if (type == FluidUnit.class && this.fluidHandler() != null) {
            return Set.of("fluid");
        }
        return base;
    }

    @Override
    public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
        if (type == ItemUnit.class) {
            if (key.equals("inventory")) {
                Vault<U> vault = NeoForgeItemHandlerVault.create(this.nexo, type, this.itemHandler());
                return vault != null ? vault : super.vault(type, key);
            }
        }
        if (type == FluidUnit.class && key.equals("fluid")) {
            Vault<U> vault = super.vault(type, key);
            if (vault != null) {
                return vault;
            }
            Vault<U> fluidVault = NeoForgeFluidHandlerVault.create(this.nexo, type, this.fluidHandler());
            return fluidVault != null ? fluidVault : super.vault(type, key);
        }
        return super.vault(type, key);
    }

    private @Nullable IItemHandler itemHandler() {
        if (this.level == null || this.position == null) {
            return null;
        }
        if (level instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(this::itemHandler).join();
        }
        return this.level.getCapability(Capabilities.ItemHandler.BLOCK, this.position, this.state, this.entity, this.direction);
    }

    private @Nullable IFluidHandler fluidHandler() {
        if (this.level == null || this.position == null) {
            return null;
        }
        if (level instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(this::fluidHandler).join();
        }
        return this.level.getCapability(Capabilities.FluidHandler.BLOCK, this.position, this.state, this.entity, this.direction);
    }

}
