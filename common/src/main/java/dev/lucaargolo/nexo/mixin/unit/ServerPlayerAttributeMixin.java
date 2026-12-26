package dev.lucaargolo.nexo.mixin.unit;

import dev.lucaargolo.nexo.mixed.AttributeOwnerMixed;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerAttributeMixin {

    @Inject(method = "restoreFrom", at = @At("TAIL"))
    private void nexo$preservePermanentModifiers(ServerPlayer that, boolean keepEverything, CallbackInfo ci) {
        if (!keepEverything) {
            ((AttributeOwnerMixed) that.getAttributes()).nexo$copyPermanentModifiersTo(((ServerPlayer) (Object) this).getAttributes());
        }
    }

}
