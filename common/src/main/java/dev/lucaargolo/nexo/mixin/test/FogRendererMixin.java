package dev.lucaargolo.nexo.mixin.test;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.lucaargolo.nexo.MinecraftTestHandler;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {

    @Shadow
    private static float fogRed;

    @Shadow
    private static float fogGreen;

    @Shadow
    private static float fogBlue;

    @Inject(method = "setupColor", at = @At("HEAD"), cancellable = true)
    private static void nexo$flatBackgroundColor(
            Camera activeRenderInfo,
            float partialTicks,
            ClientLevel level,
            int renderDistanceChunks,
            float bossColorModifier,
            CallbackInfo ci
    ) {
        fogRed = MinecraftTestHandler.backgroundRed();
        fogGreen = MinecraftTestHandler.backgroundGreen();
        fogBlue = MinecraftTestHandler.backgroundBlue();
        RenderSystem.clearColor(fogRed, fogGreen, fogBlue, 1.0F);
        ci.cancel();
    }

    @Inject(method = "setupFog", at = @At("HEAD"), cancellable = true)
    private static void nexo$disableFog(
            Camera camera,
            FogRenderer.FogMode fogMode,
            float farPlaneDistance,
            boolean shouldCreateFog,
            float partialTick,
            CallbackInfo ci
    ) {
        FogRenderer.setupNoFog();
        ci.cancel();
    }

}
