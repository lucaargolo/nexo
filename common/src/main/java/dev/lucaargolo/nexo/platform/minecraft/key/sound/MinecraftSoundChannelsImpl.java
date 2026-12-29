package dev.lucaargolo.nexo.platform.minecraft.key.sound;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.sound.MinecraftSoundChannels;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftSoundChannelsImpl implements MinecraftSoundChannels {

    private final @NotNull Key<Key.SoundChannel> master;
    private final @NotNull Key<Key.SoundChannel> music;
    private final @NotNull Key<Key.SoundChannel> records;
    private final @NotNull Key<Key.SoundChannel> weather;
    private final @NotNull Key<Key.SoundChannel> blocks;
    private final @NotNull Key<Key.SoundChannel> hostile;
    private final @NotNull Key<Key.SoundChannel> neutral;
    private final @NotNull Key<Key.SoundChannel> players;
    private final @NotNull Key<Key.SoundChannel> ambient;
    private final @NotNull Key<Key.SoundChannel> voice;

    public MinecraftSoundChannelsImpl(@NotNull NexoMinecraft nexo) {
        this.master = nexo.createKey("minecraft", "master");
        this.music = nexo.createKey("minecraft", "music");
        this.records = nexo.createKey("minecraft", "records");
        this.weather = nexo.createKey("minecraft", "weather");
        this.blocks = nexo.createKey("minecraft", "blocks");
        this.hostile = nexo.createKey("minecraft", "hostile");
        this.neutral = nexo.createKey("minecraft", "neutral");
        this.players = nexo.createKey("minecraft", "players");
        this.ambient = nexo.createKey("minecraft", "ambient");
        this.voice = nexo.createKey("minecraft", "voice");
    }

    @Override
    public @NotNull Key<Key.SoundChannel> master() {
        return this.master;
    }

    @Override
    public @NotNull Key<Key.SoundChannel> music() {
        return this.music;
    }

    @Override
    public @NotNull Key<Key.SoundChannel> records() {
        return this.records;
    }

    @Override
    public @NotNull Key<Key.SoundChannel> weather() {
        return this.weather;
    }

    @Override
    public @NotNull Key<Key.SoundChannel> blocks() {
        return this.blocks;
    }

    @Override
    public @NotNull Key<Key.SoundChannel> hostile() {
        return this.hostile;
    }

    @Override
    public @NotNull Key<Key.SoundChannel> neutral() {
        return this.neutral;
    }

    @Override
    public @NotNull Key<Key.SoundChannel> players() {
        return this.players;
    }

    @Override
    public @NotNull Key<Key.SoundChannel> ambient() {
        return this.ambient;
    }

    @Override
    public @NotNull Key<Key.SoundChannel> voice() {
        return this.voice;
    }

}
