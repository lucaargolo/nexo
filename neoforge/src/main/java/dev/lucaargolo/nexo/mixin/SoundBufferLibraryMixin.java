package dev.lucaargolo.nexo.mixin;

import com.mojang.blaze3d.audio.SoundBuffer;
import dev.lucaargolo.nexo.event.SoundEngineEvent;
import net.minecraft.client.sounds.AudioStream;
import net.minecraft.client.sounds.SoundBufferLibrary;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.NeoForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.CompletableFuture;

@Mixin(SoundBufferLibrary.class)
public abstract class SoundBufferLibraryMixin {

    @Inject(method = "getCompleteBuffer", at = @At("HEAD"), cancellable = true)
    private void nexo$getCompleteBuffer(ResourceLocation soundId, CallbackInfoReturnable<CompletableFuture<SoundBuffer>> cir) {
        SoundEngineEvent.CompleteBuffer event = new SoundEngineEvent.CompleteBuffer(soundId);
        NeoForge.EVENT_BUS.post(event);
        if (event.resolved() != null) {
            cir.setReturnValue(event.resolved());
        }
    }

    @Inject(method = "getStream", at = @At("HEAD"), cancellable = true)
    private void nexo$getStream(
            ResourceLocation resourceLocation,
            boolean isWrapper,
            CallbackInfoReturnable<CompletableFuture<AudioStream>> cir
    ) {
        SoundEngineEvent.Stream event = new SoundEngineEvent.Stream(resourceLocation, isWrapper);
        NeoForge.EVENT_BUS.post(event);
        if (event.resolved() != null) {
            cir.setReturnValue(event.resolved());
        }
    }

}
