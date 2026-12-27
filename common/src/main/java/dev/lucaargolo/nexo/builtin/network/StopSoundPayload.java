package dev.lucaargolo.nexo.builtin.network;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.SimpleData;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public record StopSoundPayload(
        @Nullable UUID playbackId,
        @Nullable Location sound,
        @Nullable Location channel
) {

    public static final @NotNull StopSoundPayload INITIAL = new StopSoundPayload(null, null, null);

    public static @NotNull DataBase<StopSoundPayload> data() {
        return SimpleData.builder(INITIAL)
                .nullableField("playbackId", SimpleData.UUID, StopSoundPayload::playbackId)
                .nullableField("sound", SimpleData.LOCATION, StopSoundPayload::sound)
                .nullableField("channel", SimpleData.LOCATION, StopSoundPayload::channel)
                .apply(StopSoundPayload::new)
                .build();
    }

    public static void handle(@NotNull PacketUnit<StopSoundPayload, EntityUnit> unit, @NotNull EntityUnit receiver) {
        ((NexoMinecraft) unit.nexo()).getAudioHandler().handleClientStop(unit.value());
    }

}
