package dev.lucaargolo.nexo.api.unit.sound;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import java.util.UUID;

@ApiStatus.NonExtendable
public abstract class SoundUnit extends Unit<SoundBase> {

    @ApiStatus.Internal
    protected SoundUnit(@NotNull Nexo.Platform platform, @NotNull SoundBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @NotNull UUID playbackId();

    public abstract @Nullable Key<Key.SoundChannel> channel();

    public abstract float volume();

    public abstract void volume(float volume);

    public abstract float pitch();

    public abstract void pitch(float pitch);

    public abstract boolean looping();

    public abstract void looping(boolean looping);

    public abstract int repeatDelay();

    public abstract @NotNull FloatCurve falloff();

    public abstract @Nullable Vector3d position();

    public abstract void position(@NotNull Vector3d position);

    public abstract @Nullable EntityUnit entity();

    public abstract long seed();

    public abstract boolean isPlaying();

    public abstract void stop();

    public abstract void pause();

    public abstract void resume();

}
