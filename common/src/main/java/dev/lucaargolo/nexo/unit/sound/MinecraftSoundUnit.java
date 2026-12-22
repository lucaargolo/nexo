package dev.lucaargolo.nexo.unit.sound;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.audio.SoundAttenuation;
import dev.lucaargolo.nexo.api.audio.SoundChannel;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.feature.sound.MinecraftSound;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import net.minecraft.sounds.SoundEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import java.util.Objects;
import java.util.UUID;

public final class MinecraftSoundUnit extends SoundUnit implements MinecraftUnit<SoundEvent> {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull UUID playbackId;
    private final @NotNull SoundChannel channel;
    private float volume;
    private float pitch;
    private boolean looping;
    private final int repeatDelay;
    private final @NotNull SoundAttenuation attenuation;
    private @Nullable Vector3d position;
    private final @Nullable EntityUnit entity;
    private final long seed;
    private final boolean serverOwned;

    private volatile boolean playing;
    private volatile boolean paused;

    public MinecraftSoundUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull SoundBase feature,
            @Nullable Role role,
            @NotNull UUID playbackId,
            @NotNull SoundChannel channel,
            float volume,
            float pitch,
            boolean looping,
            int repeatDelay,
            @NotNull SoundAttenuation attenuation,
            @Nullable Vector3d position,
            @Nullable EntityUnit entity,
            long seed,
            boolean serverOwned
    ) {
        super(nexo, feature, role);
        this.nexo = nexo;
        this.playbackId = Objects.requireNonNull(playbackId, "playbackId");
        this.channel = Objects.requireNonNull(channel, "channel");
        this.volume = Math.max(0.0F, volume);
        this.pitch = Math.max(0.01F, pitch);
        this.looping = looping;
        this.repeatDelay = Math.max(0, repeatDelay);
        this.attenuation = Objects.requireNonNull(attenuation, "attenuation");
        this.position = position != null ? new Vector3d(position) : null;
        this.entity = entity;
        this.seed = seed;
        this.serverOwned = serverOwned;
        this.playing = false;
        this.paused = false;
    }

    @Override
    public @NotNull SoundEvent get() {
        return MinecraftSound.event(this.feature);
    }

    @Override
    public @NotNull UUID playbackId() {
        return playbackId;
    }

    @Override
    public @NotNull SoundChannel channel() {
        return channel;
    }

    @Override
    public float volume() {
        return volume;
    }

    @Override
    public void volume(float volume) {
        this.volume = Math.max(0.0F, volume);
    }

    @Override
    public float pitch() {
        return pitch;
    }

    @Override
    public void pitch(float pitch) {
        this.pitch = Math.max(0.01F, pitch);
    }

    @Override
    public boolean looping() {
        return looping;
    }

    @Override
    public void looping(boolean looping) {
        this.looping = looping;
    }

    @Override
    public int repeatDelay() {
        return repeatDelay;
    }

    @Override
    public @NotNull SoundAttenuation attenuation() {
        return attenuation;
    }

    @Override
    public @Nullable Vector3d position() {
        return position != null ? new Vector3d(position) : null;
    }

    @Override
    public void position(@NotNull Vector3d position) {
        this.position = new Vector3d(Objects.requireNonNull(position, "position"));
    }

    @Override
    public @Nullable EntityUnit entity() {
        return entity;
    }

    @Override
    public long seed() {
        return seed;
    }

    @Override
    public boolean isPlaying() {
        if (!serverOwned && nexo.getSide().isClient()) {
            return nexo.getAudioHandler().isClientPlaying(playbackId);
        }
        return playing && !paused;
    }

    public boolean isPaused() {
        return paused;
    }

    public void markPlaying(boolean playing) {
        this.playing = playing;
        if (!playing) {
            this.paused = false;
        }
    }

    @Override
    public void stop() {
        this.playing = false;
        this.paused = false;
        nexo.getAudioHandler().stopUnit(this, serverOwned);
    }

    @Override
    public void pause() {
        if (playing && !paused) {
            this.paused = true;
        }
    }

    @Override
    public void resume() {
        if (playing && paused) {
            this.paused = false;
        }
    }

}
