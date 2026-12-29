package dev.lucaargolo.nexo.mixin.unit;

import dev.lucaargolo.nexo.mixed.AttributeOwnerMixed;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityAttributeMixin {

    @Shadow
    @Final
    private AttributeMap attributes;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void nexo$bindAttributeOwner(CallbackInfo ci) {
        ((AttributeOwnerMixed) this.attributes).nexo$setOwner(LivingEntity.class.cast(this));
    }

}
