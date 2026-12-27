package dev.lucaargolo.nexo.unit.entity;

import com.google.common.collect.ImmutableSet;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.data.MinecraftAttributeData;
import dev.lucaargolo.nexo.unit.NeoForgeAttachmentData;
import dev.lucaargolo.nexo.unit.NeoForgeFluidHandlerVault;
import dev.lucaargolo.nexo.unit.NeoForgeItemHandlerVault;
import dev.lucaargolo.nexo.unit.NeoForgeVaultFluidHandler;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.Set;

public class NeoForgeMinecraftEntityUnit<E extends Entity> extends MinecraftEntityUnit<E> {

    public NeoForgeMinecraftEntityUnit(@NotNull NexoMinecraft nexo, @NotNull EntityBase feature, @Nullable Role role, @NotNull E entity) {
        super(nexo, feature, role, entity);
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> data() {
        CompoundTag tag = this.entity.saveWithoutId(new CompoundTag());
        return NeoForgeAttachmentData.data(this.nexo, this.entity, this.attributeData(), tag, MinecraftFeature.DATA.convert(this.nexo, DataComponents.ENTITY_DATA));
    }

    @Override
    @SuppressWarnings("unchecked")
    public @Nullable <D> D getBaseData(@NotNull DataBase<D> data) {
        if (data instanceof MinecraftAttributeData) {
            AttributeInstance instance = this.attributeInstance(data);
            return instance != null ? (D) Double.valueOf(instance.getBaseValue()) : null;
        }
        return NeoForgeAttachmentData.getData(this.nexo, this.feature.initialData(), this.entity, data);
    }

    @Override
    @SuppressWarnings("unchecked")
    public @Nullable <D> D getData(@NotNull DataBase<D> data) {
        if (data instanceof MinecraftAttributeData) {
            AttributeInstance instance = this.attributeInstance(data);
            return instance != null ? (D) Double.valueOf(instance.getValue()) : null;
        }
        D base = this.getBaseData(data);
        return NeoForgeAttachmentData.applyModifiers(this.nexo, this.entity, data, base);
    }

    @Override
    public <D> @NotNull EntityUnit setData(@NotNull DataBase<D> data, @Nullable D d) {
        if (data instanceof MinecraftAttributeData attributeData) {
            AttributeInstance instance = this.attributeInstance(data);
            if (instance != null) {
                instance.setBaseValue(d != null ? ((Number) d).doubleValue() : attributeData.initial());
            }
            return this;
        }
        NeoForgeAttachmentData.setData(this.nexo, this.entity, data, d);
        return this;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull DataBase<D> data) {
        if (data instanceof MinecraftAttributeData attributeData) {
            AttributeInstance instance = this.attributeInstance(data);
            if (instance == null) {
                return List.of();
            }
            Collection<DataModifier<Double>> extra = NeoForgeAttachmentData.getModifiers(this.nexo, this.entity, attributeData);
            return (Collection<DataModifier<D>>) (Collection<?>) this.getAttributeModifiers(instance, extra);
        }
        return NeoForgeAttachmentData.getModifiers(this.nexo, this.entity, data);
    }

    @Override
    public <D> @NotNull EntityUnit addModifier(@NotNull DataBase<D> data, @NotNull DataModifier<D> modifier) {
        if (data instanceof MinecraftAttributeData) {
            AttributeInstance instance = this.attributeInstance(data);
            if (instance != null) {
                if (this.addNativeAttributeModifier(instance, modifier)) {
                    NeoForgeAttachmentData.removeModifier(this.nexo, this.entity, data, modifier.id());
                } else {
                    NeoForgeAttachmentData.addModifier(this.nexo, this.entity, data, modifier);
                    this.markAttributeDirty(instance);
                }
            }
            return this;
        }
        NeoForgeAttachmentData.addModifier(this.nexo, this.entity, data, modifier);
        return this;
    }

    @Override
    public <D> @NotNull EntityUnit removeModifier(@NotNull DataBase<D> data, @NotNull Location id) {
        if (data instanceof MinecraftAttributeData) {
            AttributeInstance instance = this.attributeInstance(data);
            if (instance != null) {
                this.removeNativeAttributeModifier(instance, id);
                this.markAttributeDirty(instance);
            }
        }
        NeoForgeAttachmentData.removeModifier(this.nexo, this.entity, data, id);
        return this;
    }

    @Override
    public <D> @NotNull EntityUnit clearModifiers(@NotNull DataBase<D> data) {
        if (data instanceof MinecraftAttributeData) {
            AttributeInstance instance = this.attributeInstance(data);
            if (instance != null) {
                this.clearNativeAttributeModifiers(instance);
                this.markAttributeDirty(instance);
            }
        }
        NeoForgeAttachmentData.clearModifiers(this.nexo, this.entity, data);
        return this;
    }

    @Override
    public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
        if(type == ItemUnit.class) {
            if (this.itemHandler() != null) {
                return ImmutableSet.<String>builder()
                        .addAll(super.vaults(type))
                        .add("inventory")
                        .build();
            }
        }
        if (type == FluidUnit.class && this.fluidHandler() != null) {
            return Set.of("fluid");
        }
        return super.vaults(type);
    }

    @Override
    public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
        if(type == ItemUnit.class) {
            if (key.equals("inventory")) {
                Vault<U> vault = NeoForgeItemHandlerVault.create(this.nexo, type, this.itemHandler());
                return vault != null ? vault : super.vault(type, key);
            }
        }
        if (type == FluidUnit.class && key.equals("fluid")) {
            Vault<U> fluidVault = NeoForgeFluidHandlerVault.create(this.nexo, type, this.fluidHandler());
            return fluidVault != null ? fluidVault : super.vault(type, key);
        }
        return super.vault(type, key);
    }

    @Override
    protected @Nullable Boolean interactFluidVault(@NotNull Vault<FluidUnit> vault, @NotNull Player player, @NotNull Vault<FluidUnit> other) {
        if (!(other instanceof NeoForgeFluidHandlerVault itemVault)) {
            return null;
        }
        ItemStack stack = itemVault.itemStack();
        if (stack == null) {
            return null;
        }
        InteractionHand hand = findHeldHand(player, stack);
        if (hand == null) {
            return null;
        }
        IFluidHandler targetHandler;
        if (vault instanceof NeoForgeFluidHandlerVault fluidHandlerVault) {
            targetHandler = fluidHandlerVault.handler();
        } else if (vault instanceof Vault.Slotted<FluidUnit> slotted) {
            targetHandler = new NeoForgeVaultFluidHandler(this.nexo, List.of(slotted));
        } else {
            return null;
        }
        return FluidUtil.interactWithFluidHandler(player, hand, targetHandler);
    }

    @Override
    protected void playFluidInteractSound(@NotNull Player player, @NotNull FluidUnit fluid, boolean emptying) {
        Fluid mcFluid = MinecraftFeature.FLUID.convert(fluid.feature());
        SoundEvent sound = mcFluid.getFluidType().getSound(emptying ? SoundActions.BUCKET_EMPTY : SoundActions.BUCKET_FILL);
        if (sound != null) {
            player.level().playSound(null, player.getX(), player.getY() + 0.5, player.getZ(), sound, SoundSource.BLOCKS, 1.0F, 1.0F);
        }
    }

    private @Nullable IItemHandler itemHandler() {
        return this.entity.getCapability(Capabilities.ItemHandler.ENTITY);
    }

    private @Nullable IFluidHandler fluidHandler() {
        return this.entity.getCapability(Capabilities.FluidHandler.ENTITY, null);
    }

}
