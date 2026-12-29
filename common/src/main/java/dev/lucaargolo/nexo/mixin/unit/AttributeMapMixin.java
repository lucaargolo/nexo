package dev.lucaargolo.nexo.mixin.unit;

import dev.lucaargolo.nexo.mixed.AttributeOwnerMixed;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(AttributeMap.class)
public abstract class AttributeMapMixin implements AttributeOwnerMixed {

    @SuppressWarnings("MismatchedQueryAndUpdateOfCollection")
    @Shadow
    @Final
    private Map<Holder<Attribute>, AttributeInstance> attributes;

    @Unique
    private @Nullable LivingEntity nexo$owner;

    @Override
    public @Nullable LivingEntity nexo$getOwner() {
        return this.nexo$owner;
    }

    @Override
    public void nexo$setOwner(@Nullable LivingEntity owner) {
        this.nexo$owner = owner;
        for (AttributeInstance instance : this.attributes.values()) {
            ((AttributeOwnerMixed) instance).nexo$setOwner(owner);
        }
    }

    @Override
    public void nexo$copyPermanentModifiersTo(@NotNull AttributeMap target) {
        for (Map.Entry<Holder<Attribute>, AttributeInstance> entry : this.attributes.entrySet()) {
            Map<ResourceLocation, AttributeModifier> permanent = ((AttributeInstanceAccessor) entry.getValue()).nexo$getPermanentModifiers();
            if (permanent.isEmpty()) {
                continue;
            }
            AttributeInstance targetInstance = target.getInstance(entry.getKey());
            if (targetInstance != null) {
                for (AttributeModifier modifier : permanent.values()) {
                    targetInstance.removeModifier(modifier.id());
                    targetInstance.addPermanentModifier(modifier);
                }
            }
        }
    }

    @Inject(method = "getInstance", at = @At("RETURN"))
    private void nexo$bindInstanceOwner(Holder<Attribute> attribute, CallbackInfoReturnable<AttributeInstance> cir) {
        AttributeInstance instance = cir.getReturnValue();
        if (instance != null && this.nexo$owner != null) {
            ((AttributeOwnerMixed) instance).nexo$setOwner(this.nexo$owner);
        }
    }

    @Inject(method = "getValue", at = @At("RETURN"), cancellable = true)
    private void nexo$applyUninstantiatedAttributeModifiers(Holder<Attribute> attribute, CallbackInfoReturnable<Double> cir) {
        if (this.nexo$owner != null && !this.attributes.containsKey(attribute)) {
            Double modified = MinecraftDataModifiers.applyAttribute(this.nexo$owner, attribute, cir.getReturnValueD());
            if (modified != null) {
                cir.setReturnValue(attribute.value().sanitizeValue(modified));
            }
        }
    }

}
