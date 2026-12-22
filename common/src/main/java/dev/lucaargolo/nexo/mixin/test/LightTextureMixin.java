package dev.lucaargolo.nexo.mixin.test;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightTexture.class)
public abstract class LightTextureMixin {

    @Shadow
    @Final
    private DynamicTexture lightTexture;

    @Shadow
    @Final
    private NativeImage lightPixels;

    @Shadow
    private boolean updateLightTexture;

    @Unique
    private boolean nexo$uploadedFlatLightmap = false;

    @Inject(method = "updateLightTexture", at = @At("HEAD"), cancellable = true)
    private void nexo$forceFlatWhiteLightmap(float partialTicks, CallbackInfo ci) {
        if (!this.nexo$uploadedFlatLightmap || this.updateLightTexture) {
            for (int y = 0; y < 16; y++) {
                for (int x = 0; x < 16; x++) {
                    this.lightPixels.setPixelRGBA(x, y, 0xFFFFFFFF);
                }
            }
            this.lightTexture.upload();
            this.updateLightTexture = false;
            this.nexo$uploadedFlatLightmap = true;
        }
        ci.cancel();
    }

}
