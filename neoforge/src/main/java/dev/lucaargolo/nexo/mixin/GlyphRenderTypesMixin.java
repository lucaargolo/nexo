package dev.lucaargolo.nexo.mixin;

import dev.lucaargolo.nexo.event.FontEvent;
import net.minecraft.client.gui.font.GlyphRenderTypes;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.NeoForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GlyphRenderTypes.class)
public abstract class GlyphRenderTypesMixin {

    @Inject(method = "createForIntensityTexture", at = @At("RETURN"), cancellable = true)
    private static void useLinearFiltering(
            ResourceLocation fontId,
            CallbackInfoReturnable<GlyphRenderTypes> callbackInfo
    ) {
        GlyphRenderTypes original = callbackInfo.getReturnValue();
        FontEvent.GlyphTypes event = new FontEvent.GlyphTypes(fontId, original);
        NeoForge.EVENT_BUS.post(event);
        if (event.renderTypes() != original) {
            callbackInfo.setReturnValue(event.renderTypes());
        }
    }

}
