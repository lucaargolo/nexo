package dev.lucaargolo.nexo.api.feature.sound;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public abstract class SoundBase extends Feature<SoundBase, SoundUnit> {

    public SoundBase(@NotNull Feature.Identity<?> identity) {
        super(identity);
    }

    public SoundBase(@NotNull Feature.Identity<?> identity, @NotNull Supplier<Role> role) {
        super(identity, role);
    }

    @Override
    public final @NotNull Type<SoundBase, SoundUnit> type() {
        return Type.SOUND;
    }

    public @NotNull List<@NotNull Clip> clips() {
        return List.of();
    }

    public @Nullable Key<Key.SoundChannel> channel() {
        return null;
    }

    public @Nullable Text subtitle() {
        return null;
    }

    public @Nullable Float fixedRange() {
        return null;
    }

    public record Clip(@NotNull Location audio, float volume, float pitch, int weight, boolean stream, boolean preload, int attenuationDistance) {

        public static final int DEFAULT_ATTENUATION_DISTANCE = 16;

        public Clip {
            Objects.requireNonNull(audio, "audio");
            if (volume < 0.0F) {
                throw new IllegalArgumentException("volume cannot be negative: " + volume);
            }
            if (pitch <= 0.0F) {
                throw new IllegalArgumentException("pitch must be positive: " + pitch);
            }
            if (weight <= 0) {
                throw new IllegalArgumentException("weight must be positive: " + weight);
            }
            if (attenuationDistance <= 0) {
                throw new IllegalArgumentException("attenuationDistance must be positive: " + attenuationDistance);
            }
        }

        public static @NotNull Clip of(@NotNull Location audio) {
            return new Clip(audio, 1.0F, 1.0F, 1, false, false, DEFAULT_ATTENUATION_DISTANCE);
        }

        public static @NotNull Clip of(@NotNull Location audio, float volume, float pitch) {
            return new Clip(audio, volume, pitch, 1, false, false, DEFAULT_ATTENUATION_DISTANCE);
        }

        public static @NotNull Clip of(@NotNull Location audio, float volume, float pitch, int weight) {
            return new Clip(audio, volume, pitch, weight, false, false, DEFAULT_ATTENUATION_DISTANCE);
        }

        public static @NotNull Clip streaming(@NotNull Location audio) {
            return new Clip(audio, 1.0F, 1.0F, 1, true, false, DEFAULT_ATTENUATION_DISTANCE);
        }

    }

}
