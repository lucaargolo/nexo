package dev.lucaargolo.nexo.builtin.network;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.BooleanData;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DoubleData;
import dev.lucaargolo.nexo.api.feature.data.FloatData;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.data.LongData;
import dev.lucaargolo.nexo.api.feature.data.SimpleData;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public record PlaySoundPayload(
        @NotNull UUID playbackId,
        @NotNull Location sound,
        @Nullable Location channel,
        float volume,
        float pitch,
        boolean looping,
        boolean hasPosition,
        double x,
        double y,
        double z,
        int entityId,
        long seed
) {

    public static final @NotNull PlaySoundPayload INITIAL = PlaySoundPayload.global(
            new UUID(0L, 0L),
            Location.of(Nexo.MOD_ID, "empty"),
            null,
            1.0F,
            1.0F,
            false,
            0L
    );

    public static @NotNull DataBase<PlaySoundPayload> data() {
        return SimpleData.builder(INITIAL)
                .field("playbackId", SimpleData.UUID, PlaySoundPayload::playbackId)
                .field("sound", SimpleData.LOCATION, PlaySoundPayload::sound)
                .nullableField("channel", SimpleData.LOCATION, PlaySoundPayload::channel)
                .field("volume", FloatData.FLOAT, PlaySoundPayload::volume)
                .field("pitch", FloatData.FLOAT, PlaySoundPayload::pitch)
                .field("looping", BooleanData.BOOLEAN, PlaySoundPayload::looping)
                .field("hasPosition", BooleanData.BOOLEAN, PlaySoundPayload::hasPosition)
                .field("x", DoubleData.DOUBLE, PlaySoundPayload::x)
                .field("y", DoubleData.DOUBLE, PlaySoundPayload::y)
                .field("z", DoubleData.DOUBLE, PlaySoundPayload::z)
                .field("entityId", IntegerData.INT, PlaySoundPayload::entityId)
                .field("seed", LongData.LONG, PlaySoundPayload::seed)
                .apply(PlaySoundPayload::new)
                .build();
    }

    public static @NotNull PlaySoundPayload global(
            @NotNull UUID id,
            @NotNull Location sound,
            @Nullable Location channel,
            float volume,
            float pitch,
            boolean looping,
            long seed
    ) {
        return new PlaySoundPayload(id, sound, channel, volume, pitch, looping, false, 0.0, 0.0, 0.0, -1, seed);
    }

    public static @NotNull PlaySoundPayload positional(
            @NotNull UUID id,
            @NotNull Location sound,
            @Nullable Location channel,
            float volume,
            float pitch,
            boolean looping,
            double x,
            double y,
            double z,
            long seed
    ) {
        return new PlaySoundPayload(id, sound, channel, volume, pitch, looping, true, x, y, z, -1, seed);
    }

    public static @NotNull PlaySoundPayload entity(
            @NotNull UUID id,
            @NotNull Location sound,
            @Nullable Location channel,
            float volume,
            float pitch,
            boolean looping,
            int entityId,
            long seed
    ) {
        return new PlaySoundPayload(id, sound, channel, volume, pitch, looping, false, 0.0, 0.0, 0.0, entityId, seed);
    }

    public static void handle(@NotNull PacketUnit<PlaySoundPayload, EntityUnit> unit, @NotNull EntityUnit receiver) {
        ((NexoMinecraft) unit.nexo()).getAudioHandler().handleClientPlay(unit.value());
    }

}
