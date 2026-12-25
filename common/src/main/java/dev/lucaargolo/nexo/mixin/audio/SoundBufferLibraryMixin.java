package dev.lucaargolo.nexo.mixin.audio;

import com.mojang.blaze3d.audio.SoundBuffer;
import dev.lucaargolo.nexo.audio.ClientMinecraftAudioHandler;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.CompletableFuture;

@Mixin(SoundBufferLibrary.class)
public abstract class SoundBufferLibraryMixin {

    @Inject(method = "getCompleteBuffer", at = @At("HEAD"), cancellable = true)
    private void nexo$getCompleteBuffer(ResourceLocation soundId, CallbackInfoReturnable<CompletableFuture<SoundBuffer>> cir) {
        ClientMinecraftAudioHandler handler = ClientMinecraftAudioHandler.instance();
        CompletableFuture<SoundBuffer> resolved = handler != null ? handler.resolveCompleteBuffer(soundId) : null;
        if (resolved != null) {
            cir.setReturnValue(resolved);
        }
    }

    @Inject(method = "getStream", at = @At("HEAD"), cancellable = true)
    private void nexo$getStream(ResourceLocation resourceLocation, boolean isWrapper, CallbackInfoReturnable<CompletableFuture<AudioStream>> cir) {
        ClientMinecraftAudioHandler handler = ClientMinecraftAudioHandler.instance();
        CompletableFuture<AudioStream> resolved = handler != null ? handler.resolveAudioStream(resourceLocation, isWrapper) : null;
        if (resolved != null) {
            cir.setReturnValue(resolved);
        }
    }

}
