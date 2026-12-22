package dev.lucaargolo.nexo.mixin.test;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.ShaderInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderSystem.class)
public abstract class RenderSystemMixin {

    @Inject(method = "setupShaderLights", at = @At("HEAD"), cancellable = true)
    private static void nexo$disableDirectionalEntityAndItemLighting(ShaderInstance shader, CallbackInfo ci) {
        if (shader.LIGHT0_DIRECTION != null) {
            shader.LIGHT0_DIRECTION.set(1000.0F, 1373.0F, 1789.0F);
        }
        if (shader.LIGHT1_DIRECTION != null) {
            shader.LIGHT1_DIRECTION.set(-1000.0F, -1373.0F, -1789.0F);
        }
        ci.cancel();
    }

}
