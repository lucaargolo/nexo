package dev.lucaargolo.nexo.mixin.unit;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Map;

@Mixin(AttributeInstance.class)
public interface AttributeInstanceAccessor {

    @Accessor("permanentModifiers")
    Map<ResourceLocation, AttributeModifier> nexo$getPermanentModifiers();

    @Invoker("setDirty")
    void nexo$setDirty();

}
