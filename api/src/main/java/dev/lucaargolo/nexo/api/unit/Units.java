package dev.lucaargolo.nexo.api.unit;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Units {

    <T extends Feature<T, U>, U extends Unit<T>> @Nullable U create(@NotNull Feature.Identity<? extends T> feature);

    <T extends Feature<T, U>, U extends Unit<T>> @Nullable U create(@NotNull Feature.Identity<? extends T> feature, @NotNull VaultProvider vaults);

    @Nullable ItemUnit create(@NotNull Feature.Identity<? extends ItemBase> item, int amount);

    @Nullable <D, R extends PacketReceiver> PacketUnit<D, R> create(@NotNull Feature.Identity<? extends PacketBase<D, R>> packet, @NotNull D value);

    @Nullable LootUnit create(@NotNull Feature.Identity<? extends LootBase> loot, @NotNull VaultProvider vaults, @Nullable Role role);

    default @Nullable SoundUnit create(@NotNull Feature.Identity<? extends SoundBase> sound, float volume) {
        return create(sound, volume, 1.0F);
    }

    @Nullable SoundUnit create(@NotNull Feature.Identity<? extends SoundBase> sound, float volume, float pitch);

}
