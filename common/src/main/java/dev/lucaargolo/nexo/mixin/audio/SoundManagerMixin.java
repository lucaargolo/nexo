package dev.lucaargolo.nexo.mixin.audio;

import dev.lucaargolo.nexo.audio.ClientMinecraftAudioHandler;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(SoundManager.class)
public abstract class SoundManagerMixin {

    @Shadow
    @Final
    private Map<ResourceLocation, WeighedSoundEvents> registry;

    @Shadow
    @Final
    private SoundEngine soundEngine;

    @Inject(
            method = "apply(Lnet/minecraft/client/sounds/SoundManager$Preparations;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/sounds/SoundManager$Preparations;apply(Ljava/util/Map;Ljava/util/Map;Lnet/minecraft/client/sounds/SoundEngine;)V",
                    shift = At.Shift.AFTER
            )
    )
    private void nexo$injectSounds(@Coerce Object preparations, ResourceManager resourceManager, ProfilerFiller profiler, CallbackInfo ci) {
        ClientMinecraftAudioHandler handler = ClientMinecraftAudioHandler.instance();
        if (handler != null) {
            handler.injectSounds(this.registry, this.soundEngine);
        }
    }

}
