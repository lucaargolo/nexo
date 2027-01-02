package dev.lucaargolo.nexo.unit.entity;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.role.entity.PlayerRole;
import dev.lucaargolo.nexo.api.unit.Stackable;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.feature.data.MinecraftAttributeData;
import dev.lucaargolo.nexo.mixin.unit.AbstractHorseAccessor;
import dev.lucaargolo.nexo.mixin.unit.AttributeInstanceAccessor;
import dev.lucaargolo.nexo.render.font.MinecraftText;
import dev.lucaargolo.nexo.unit.MinecraftContainerVault;
import dev.lucaargolo.nexo.unit.MinecraftEquipmentVault;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public abstract class MinecraftEntityUnit<E extends Entity> extends EntityUnit implements MinecraftUnit<E> {

    protected final @NotNull NexoMinecraft nexo;
    protected final @NotNull E entity;

    public MinecraftEntityUnit(@NotNull NexoMinecraft nexo, @NotNull EntityBase feature, @Nullable Role role, @NotNull E entity) {
        super(nexo.minecraft(), feature, role);
        this.nexo = nexo;
        this.entity = entity;
    }

    @Override
    public @NotNull E get() {
        return this.entity;
    }

    @Override
    public @Nullable Role role() {
        Role base = super.role();
        if (base != null) {
            return base;
        }
        if (this.entity instanceof Player player) {
            return new PlayerRole(player.getUUID(), player.getGameProfile().getName());
        }
        return null;
    }

    @Override
    public @NotNull Side side() {
        return this.entity.level().isClientSide() ? Side.CLIENT : Side.SERVER;
    }

    @Override
    public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
        if (type == ItemUnit.class) {
            Set<String> vaults = new HashSet<>();
            if (this.container() != null) {
                vaults.add("inventory");
            }
            if (this.entity instanceof LivingEntity) {
                for (EquipmentSlot slot : EquipmentSlot.values()) {
                    vaults.add(slot.getSerializedName());
                }
            }
            return Set.copyOf(vaults);
        }
        return Set.of();
    }

    @Override
    public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
        if (type == ItemUnit.class) {
            if (key.equals("inventory")) {
                return MinecraftContainerVault.create(this.nexo, type, this.container());
            }
            if (this.entity instanceof LivingEntity livingEntity) {
                for (EquipmentSlot slot : EquipmentSlot.values()) {
                    if (key.equals(slot.getSerializedName())) {
                        return MinecraftEquipmentVault.create(this.nexo, type, livingEntity, slot);
                    }
                }
            }
        }
        return null;
    }

    @Override
    public @Nullable WorldUnit world() {
        return nexo.levelToUnit(this.entity.level());
    }

    @Override
    public @NotNull Vector3d position() {
        return new Vector3d(this.entity.getX(), this.entity.getY(), this.entity.getZ());
    }

    @Override
    public @NotNull Vector3d eye() {
        return new Vector3d(0.0, this.entity.getEyeHeight(), 0.0);
    }

    @Override
    public @NotNull Vector3d look() {
        Vec3 look = this.entity.getLookAngle();
        return new Vector3d(look.x, look.y, look.z);
    }

    @Override
    public double range(@NotNull Feature.Type<?, ?> type) {
        if (this.entity instanceof Player player) {
            if (type == Feature.Type.ENTITY) {
                return player.entityInteractionRange();
            }
            return player.blockInteractionRange();
        }
        return type == Feature.Type.ENTITY ? 3.0 : 4.5;
    }

    @Override
    public boolean crouching() {
        return this.entity.isShiftKeyDown();
    }

    @Override
    public boolean infiniteResources() {
        return this.entity instanceof Player player && player.hasInfiniteMaterials();
    }

    @Override
    public <U extends Unit<?>> boolean interact(@NotNull Vault<U> vault, @NotNull Vault<U> other) {
        if (vault == other) {
            return false;
        }
        if (vault.empty() instanceof FluidUnit && this.entity instanceof Player player) {
            Class<Vault<FluidUnit>> fluidVaultType = Nexo.type(Vault.class);
            Boolean handled = this.interactFluidVault(fluidVaultType.cast(vault), player, fluidVaultType.cast(other));
            if (handled != null) {
                return handled;
            }
        }
        if (this.transferVaults(other, vault, true)) {
            return true;
        }
        return this.transferVaults(vault, other, false);
    }

    @Override
    public void sendMessage(@NotNull Text message, boolean overlay) {
        if (this.entity instanceof Player player) {
            player.displayClientMessage(MinecraftText.component(this.nexo, message), overlay);
        }
    }

    @Override
    public boolean teleport(@NotNull WorldUnit world, @NotNull Vector3d position) {
        if (!(world instanceof MinecraftWorldUnit targetWorld) || !(targetWorld.liveLevel() instanceof ServerLevel targetLevel)) {
            return false;
        }
        if (!targetLevel.getServer().isSameThread()) {
            return targetLevel.getServer().submit(() -> teleport(world, position)).join();
        }
        return this.entity.teleportTo(targetLevel, position.x, position.y, position.z, Set.of(), this.entity.getYRot(), this.entity.getXRot());
    }

    @Override
    public @Nullable SoundUnit playSound(
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? this.nexo.getAudioHandler().playEntity(this.entity, this, resolved, channel, volume, pitch, looping) : null;
    }

    @Override
    public @Nullable EmitterUnit spawnEmitter(@NotNull Feature.Identity<? extends EmitterBase> emitter, boolean force) {
        EmitterBase resolved = emitter.orElse(null);
        return resolved != null ? this.nexo.getParticleHandler().spawnEmitterEntity(this.entity, resolved, force) : null;
    }

    protected @NotNull List<@NotNull DataBase<?>> attributeData() {
        if (!(this.entity instanceof LivingEntity living)) {
            return List.of();
        }
        List<@NotNull DataBase<?>> list = new ArrayList<>();
        BuiltInRegistries.ATTRIBUTE.holders().forEach(holder -> {
            if (living.getAttributes().hasAttribute(holder)) {
                list.add(MinecraftAttributeData.index(this.nexo, holder));
            }
        });
        return list;
    }

    protected @Nullable AttributeInstance attributeInstance(@NotNull DataBase<?> data) {
        if (data instanceof MinecraftAttributeData attributeData && this.entity instanceof LivingEntity living) {
            return living.getAttribute(attributeData.attribute());
        }
        return null;
    }

    protected void markAttributeDirty(@NotNull AttributeInstance instance) {
        ((AttributeInstanceAccessor) instance).nexo$setDirty();
    }

    protected @NotNull Collection<@NotNull DataModifier<Double>> getAttributeModifiers(
            @NotNull AttributeInstance instance,
            @NotNull Collection<@NotNull DataModifier<Double>> extraModifiers
    ) {
        Map<Location, DataModifier<Double>> result = new LinkedHashMap<>();
        Map<ResourceLocation, AttributeModifier> permanent = ((AttributeInstanceAccessor) instance).nexo$getPermanentModifiers();
        for (AttributeModifier modifier : instance.getModifiers()) {
            DataModifier.Numeric<Double> converted = MinecraftAttributeData.fromMinecraft(modifier, permanent.containsKey(modifier.id()));
            result.put(converted.id(), converted);
        }
        for (DataModifier<Double> extra : extraModifiers) {
            result.put(extra.id(), extra);
        }
        return List.copyOf(result.values());
    }

    protected boolean addNativeAttributeModifier(@NotNull AttributeInstance instance, @NotNull DataModifier<?> modifier) {
        ResourceLocation id = NexoMinecraft.rl(modifier.id());
        instance.removeModifier(id);
        if (modifier instanceof DataModifier.Numeric<?> numeric) {
            AttributeModifier mcModifier = MinecraftAttributeData.toMinecraft(numeric);
            if (numeric.persistent()) {
                instance.addPermanentModifier(mcModifier);
            } else {
                instance.addTransientModifier(mcModifier);
            }
            return true;
        }
        return false;
    }

    protected void removeNativeAttributeModifier(@NotNull AttributeInstance instance, @NotNull Location id) {
        instance.removeModifier(NexoMinecraft.rl(id));
    }

    protected void clearNativeAttributeModifiers(@NotNull AttributeInstance instance) {
        for (AttributeModifier modifier : List.copyOf(instance.getModifiers())) {
            instance.removeModifier(modifier.id());
        }
    }

    protected @Nullable Boolean interactFluidVault(@NotNull Vault<FluidUnit> vault, @NotNull Player player, @NotNull Vault<FluidUnit> other) {
        return null;
    }

    protected void playFluidInteractSound(@NotNull Player player, @NotNull FluidUnit fluid, boolean emptying) {
        var fluidSounds = this.nexo.minecraft().v1211().keys().fluidSound();
        Key<Key.FluidSound> soundKey = emptying ? fluidSounds.empty() : fluidSounds.fill();
        SoundUnit sound = soundKey != null ? fluid.feature().sound(soundKey, fluid) : null;
        if (sound != null) {
            this.playSound(sound.feature().identity(), sound.channel(), sound.volume(), sound.pitch(), sound.looping());
        }
    }

    private <U extends Unit<?>> boolean transferVaults(@NotNull Vault<U> from, @NotNull Vault<U> to, boolean emptying) {
        if (!from.canExtract() || !to.canInsert()) {
            return false;
        }
        U empty = from.empty();
        for (U unit : from) {
            if (Objects.equals(unit, empty)) {
                continue;
            }
            int available = unit instanceof Stackable<?> stack ? stack.amount() : 1;
            if (available <= 0) {
                continue;
            }
            int canExtract = from.extract(unit, available, true);
            if (canExtract <= 0) {
                continue;
            }
            int canInsert = to.insert(unit, canExtract, true);
            if (canInsert <= 0) {
                continue;
            }
            int extracted = from.extract(unit, canInsert, false);
            if (extracted <= 0) {
                continue;
            }
            int inserted = to.insert(unit, extracted, false);
            if (inserted < extracted) {
                from.insert(unit, extracted - inserted, false);
            }
            if (inserted > 0) {
                from.changed();
                to.changed();
                if (unit instanceof FluidUnit fluid && this.entity instanceof Player player) {
                    this.playFluidInteractSound(player, fluid, emptying);
                }
                return true;
            }
        }
        return false;
    }

    private @Nullable Container container() {
        if (this.entity instanceof Player player) {
            return player.getInventory();
        }
        if (this.entity instanceof Container container) {
            return container;
        }
        return this.entity instanceof AbstractHorse horse ? ((AbstractHorseAccessor) horse).nexo$getInventory() : null;
    }

    protected static @Nullable InteractionHand findHeldHand(@NotNull Player player, @NotNull ItemStack stack) {
        if (player.getMainHandItem() == stack) {
            return InteractionHand.MAIN_HAND;
        }
        if (player.getOffhandItem() == stack) {
            return InteractionHand.OFF_HAND;
        }
        if (!stack.isEmpty() && ItemStack.isSameItemSameComponents(player.getMainHandItem(), stack) && player.getMainHandItem().getCount() == stack.getCount()) {
            return InteractionHand.MAIN_HAND;
        }
        if (!stack.isEmpty() && ItemStack.isSameItemSameComponents(player.getOffhandItem(), stack) && player.getOffhandItem().getCount() == stack.getCount()) {
            return InteractionHand.OFF_HAND;
        }
        return null;
    }

}
