package dev.lucaargolo.nexo.event;

import com.mojang.blaze3d.audio.SoundBuffer;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.Event;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@SideExclusive(Side.CLIENT)
public final class SoundEngineEvent {

    private SoundEngineEvent() {
    }

    public static final class CompleteBuffer extends Event {

        private final @NotNull ResourceLocation soundId;
        private @Nullable CompletableFuture<SoundBuffer> resolved;

        public CompleteBuffer(@NotNull ResourceLocation soundId) {
            this.soundId = soundId;
        }

        public @NotNull ResourceLocation soundId() {
            return this.soundId;
        }

        public @Nullable CompletableFuture<SoundBuffer> resolved() {
            return this.resolved;
        }

        public void resolved(@Nullable CompletableFuture<SoundBuffer> resolved) {
            if (resolved != null) {
                this.resolved = resolved;
            }
        }

    }

    public static final class Stream extends Event {

        private final @NotNull ResourceLocation location;
        private final boolean loop;
        private @Nullable CompletableFuture<AudioStream> resolved;

        public Stream(@NotNull ResourceLocation location, boolean loop) {
            this.location = location;
            this.loop = loop;
        }

        public @NotNull ResourceLocation location() {
            return this.location;
        }

        public boolean loop() {
            return this.loop;
        }

        public @Nullable CompletableFuture<AudioStream> resolved() {
            return this.resolved;
        }

        public void resolved(@Nullable CompletableFuture<AudioStream> resolved) {
            if (resolved != null) {
                this.resolved = resolved;
            }
        }

    }

    public static final class Inject extends Event {

        private final @NotNull Map<ResourceLocation, WeighedSoundEvents> registry;
        private final @NotNull SoundEngine soundEngine;

        public Inject(@NotNull Map<ResourceLocation, WeighedSoundEvents> registry, @NotNull SoundEngine soundEngine) {
            this.registry = registry;
            this.soundEngine = soundEngine;
        }

        public @NotNull Map<ResourceLocation, WeighedSoundEvents> registry() {
            return this.registry;
        }

        public @NotNull SoundEngine soundEngine() {
            return this.soundEngine;
        }

    }

}
