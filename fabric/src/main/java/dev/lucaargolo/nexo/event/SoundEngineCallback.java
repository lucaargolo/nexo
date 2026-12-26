package dev.lucaargolo.nexo.event;

import com.mojang.blaze3d.audio.SoundBuffer;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@SideExclusive(Side.CLIENT)
public final class SoundEngineCallback {

    public static final Event<CompleteBuffer> COMPLETE_BUFFER = EventFactory.createArrayBacked(CompleteBuffer.class, callbacks -> soundId -> {
        for (CompleteBuffer callback : callbacks) {
            CompletableFuture<SoundBuffer> resolved = callback.resolve(soundId);
            if (resolved != null) {
                return resolved;
            }
        }
        return null;
    });

    public static final Event<Stream> STREAM = EventFactory.createArrayBacked(Stream.class, callbacks -> (location, loop) -> {
        for (Stream callback : callbacks) {
            CompletableFuture<AudioStream> resolved = callback.resolve(location, loop);
            if (resolved != null) {
                return resolved;
            }
        }
        return null;
    });

    public static final Event<Inject> INJECT = EventFactory.createArrayBacked(Inject.class, callbacks -> (registry, soundEngine) -> {
        for (Inject callback : callbacks) {
            callback.onInject(registry, soundEngine);
        }
    });

    private SoundEngineCallback() {
    }

    public interface CompleteBuffer {

        @Nullable CompletableFuture<SoundBuffer> resolve(@NotNull ResourceLocation soundId);

    }

    public interface Stream {

        @Nullable CompletableFuture<AudioStream> resolve(@NotNull ResourceLocation location, boolean loop);

    }

    public interface Inject {

        void onInject(@NotNull Map<ResourceLocation, WeighedSoundEvents> registry, @NotNull SoundEngine soundEngine);

    }

}
