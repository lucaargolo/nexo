package dev.lucaargolo.nexo.mixin.test;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.lucaargolo.nexo.MinecraftTestHandler;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    @Inject(method = "getFov", at = @At("HEAD"), cancellable = true)
    private void nexo$forceTestFov(Camera activeRenderInfo, float partialTicks, boolean useFOVSetting, CallbackInfoReturnable<Double> cir) {
        cir.setReturnValue((double) MinecraftTestHandler.fov());
    }

    @Inject(method = "bobView", at = @At("HEAD"), cancellable = true)
    private void nexo$disableBobView(PoseStack poseStack, float partialTicks, CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "bobHurt", at = @At("HEAD"), cancellable = true)
    private void nexo$disableBobHurt(PoseStack poseStack, float partialTicks, CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "renderItemInHand", at = @At("HEAD"), cancellable = true)
    private void nexo$controlHandRendering(Camera camera, float partialTick, Matrix4f projectionMatrix, CallbackInfo ci) {
        if (!MinecraftTestHandler.renderHand()) {
            ci.cancel();
        }
    }

}
