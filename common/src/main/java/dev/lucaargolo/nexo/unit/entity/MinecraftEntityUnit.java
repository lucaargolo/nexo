package dev.lucaargolo.nexo.unit.entity;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.audio.SoundChannel;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.mixin.unit.AbstractHorseAccessor;
import dev.lucaargolo.nexo.unit.MinecraftContainerVault;
import dev.lucaargolo.nexo.unit.MinecraftEquipmentVault;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;

public abstract class MinecraftEntityUnit<E extends Entity> extends EntityUnit implements MinecraftUnit<E> {

    @NotNull
    protected final NexoMinecraft nexo;
    @NotNull
    protected final E entity;

    public MinecraftEntityUnit(@NotNull NexoMinecraft nexo, @NotNull EntityBase feature, @Nullable Role role, @NotNull E entity) {
        super(nexo, feature, role);
        this.nexo = nexo;
        this.entity = entity;
    }

    @Override
    public @NotNull E get() {
        return this.entity;
    }

    @Override
    public @NotNull Side side() {
        return entity.level().isClientSide() ? Side.CLIENT : Side.SERVER;
    }

    @Override
    public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
        if(type == ItemUnit.class) {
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
        if(type == ItemUnit.class) {
            if(key.equals("inventory")) {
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
    public @Nullable SoundUnit playSound(@NotNull SoundBase sound, @NotNull SoundChannel channel, float volume, float pitch, boolean looping) {
        return this.nexo.getAudioHandler().playEntity(this.entity, this, sound, channel, volume, pitch, looping);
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

}
