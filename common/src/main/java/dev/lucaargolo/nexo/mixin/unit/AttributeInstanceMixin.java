package dev.lucaargolo.nexo.mixin.unit;

import dev.lucaargolo.nexo.mixed.AttributeOwnerMixed;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AttributeInstance.class)
public abstract class AttributeInstanceMixin implements AttributeOwnerMixed {

    @Shadow
    @Final
    private Holder<Attribute> attribute;

    @Unique
    private @Nullable LivingEntity nexo$owner;

    @Override
    public @Nullable LivingEntity nexo$getOwner() {
        return this.nexo$owner;
    }

    @Override
    public void nexo$setOwner(@Nullable LivingEntity owner) {
        this.nexo$owner = owner;
    }

    @Inject(method = "getValue", at = @At("RETURN"), cancellable = true)
    private void nexo$applyExtraAttributeModifiers(CallbackInfoReturnable<Double> cir) {
        if (this.nexo$owner != null) {
            Double modified = MinecraftDataModifiers.applyAttribute(this.nexo$owner, this.attribute, cir.getReturnValueD());
            if (modified != null) {
                cir.setReturnValue(this.attribute.value().sanitizeValue(modified));
            }
        }
    }

}
