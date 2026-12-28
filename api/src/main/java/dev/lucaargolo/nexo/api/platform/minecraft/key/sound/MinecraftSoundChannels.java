package dev.lucaargolo.nexo.api.platform.minecraft.key.sound;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftSoundChannels {

    default @Nullable Key<Key.SoundChannel> master() {
        return null;
    }

    default @Nullable Key<Key.SoundChannel> music() {
        return null;
    }

    default @Nullable Key<Key.SoundChannel> records() {
        return null;
    }

    default @Nullable Key<Key.SoundChannel> weather() {
        return null;
    }

    default @Nullable Key<Key.SoundChannel> blocks() {
        return null;
    }

    default @Nullable Key<Key.SoundChannel> hostile() {
        return null;
    }

    default @Nullable Key<Key.SoundChannel> neutral() {
        return null;
    }

    default @Nullable Key<Key.SoundChannel> players() {
        return null;
    }

    default @Nullable Key<Key.SoundChannel> ambient() {
        return null;
    }

    default @Nullable Key<Key.SoundChannel> voice() {
        return null;
    }

    default @Nullable Key<Key.SoundChannel> ui() {
        return null;
    }

}
