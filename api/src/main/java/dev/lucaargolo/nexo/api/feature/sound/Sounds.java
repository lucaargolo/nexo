package dev.lucaargolo.nexo.api.feature.sound;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Sounds {

    @NotNull Sounds to(@NotNull PacketReceiver receiver);

    @Nullable SoundUnit play(
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    );

    default @Nullable SoundUnit play(@NotNull Feature.Identity<? extends SoundBase> sound, float volume, float pitch) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? play(sound, resolved.channel(), volume, pitch, false) : null;
    }

    default @Nullable SoundUnit play(@NotNull Feature.Identity<? extends SoundBase> sound) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? play(sound, resolved.channel(), 1.0F, 1.0F, false) : null;
    }

    void stop(@Nullable Feature.Identity<? extends SoundBase> sound, @Nullable Key<Key.SoundChannel> channel);

    default void stop(@Nullable Feature.Identity<? extends SoundBase> sound) {
        stop(sound, null);
    }

    default void stop() {
        stop(null, null);
    }

}
