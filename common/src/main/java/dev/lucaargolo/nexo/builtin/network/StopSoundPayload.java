package dev.lucaargolo.nexo.builtin.network;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.SimpleData;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public record StopSoundPayload(@Nullable UUID playbackId, @Nullable Location sound, @Nullable Location channel) {

    public static final @NotNull StopSoundPayload INITIAL = new StopSoundPayload(null, null, null);

    public static @NotNull DataBase<StopSoundPayload> data(@NotNull Feature.Identity<?> identity) {
        Nexo nexo = identity.nexo();
        return SimpleData.builder(INITIAL)
                .nullableField("playbackId", SimpleData.uuid(nexo), StopSoundPayload::playbackId)
                .nullableField("sound", SimpleData.location(nexo), StopSoundPayload::sound)
                .nullableField("channel", SimpleData.location(nexo), StopSoundPayload::channel)
                .apply(StopSoundPayload::new)
                .build(identity);
    }

    public static void handle(@NotNull PacketUnit<StopSoundPayload, EntityUnit> unit, @NotNull EntityUnit receiver) {
        ((NexoMinecraft) unit.nexo()).getAudioHandler().handleClientStop(unit.value());
    }

}
