package dev.lucaargolo.nexo.mixin;

import com.mojang.blaze3d.audio.SoundBuffer;
import dev.lucaargolo.nexo.event.SoundEngineCallback;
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
        CompletableFuture<SoundBuffer> resolved = SoundEngineCallback.COMPLETE_BUFFER.invoker().resolve(soundId);
        if (resolved != null) {
            cir.setReturnValue(resolved);
        }
    }

    @Inject(method = "getStream", at = @At("HEAD"), cancellable = true)
    private void nexo$getStream(
            ResourceLocation resourceLocation,
            boolean isWrapper,
            CallbackInfoReturnable<CompletableFuture<AudioStream>> cir
    ) {
        CompletableFuture<AudioStream> resolved = SoundEngineCallback.STREAM.invoker().resolve(resourceLocation, isWrapper);
        if (resolved != null) {
            cir.setReturnValue(resolved);
        }
    }

}
