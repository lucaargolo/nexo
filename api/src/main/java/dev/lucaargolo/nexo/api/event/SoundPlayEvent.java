package dev.lucaargolo.nexo.api.event;

import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public final class SoundPlayEvent implements Event<SoundUnit> {

    private final @NotNull SoundUnit sound;
    private @Nullable Key<Key.SoundChannel> channel;
    private float volume;
    private float pitch;

    public SoundPlayEvent(@NotNull SoundUnit sound) {
        this.sound = Objects.requireNonNull(sound, "sound");
        this.channel = sound.channel();
        this.volume = sound.volume();
        this.pitch = sound.pitch();
    }

    public @NotNull SoundUnit sound() {
        return sound;
    }

    public @Nullable Key<Key.SoundChannel> channel() {
        return channel;
    }

    public void channel(@Nullable Key<Key.SoundChannel> channel) {
        this.channel = channel;
    }

    public float volume() {
        return volume;
    }

    public void volume(float volume) {
        this.volume = Math.max(0.0F, volume);
    }

    public float pitch() {
        return pitch;
    }

    public void pitch(float pitch) {
        this.pitch = Math.max(0.01F, pitch);
    }

    @Override
    public @NotNull SoundUnit value() {
        return sound;
    }

    @Override
    public boolean cancelable() {
        return true;
    }

}
