package dev.lucaargolo.nexo.mixin;

import dev.lucaargolo.nexo.mixed.DataModifierTargetMixed;
import dev.lucaargolo.nexo.unit.FabricAttachmentData;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LivingEntity.class)
@SuppressWarnings("UnstableApiUsage")
public abstract class FabricLivingEntityModifierMixin implements DataModifierTargetMixed {

    @Override
    public @Nullable MinecraftDataModifiers.Store nexo$persistentModifiers() {
        return ((AttachmentTarget) this).getAttached(FabricAttachmentData.MODIFIER_ATTACHMENT);
    }

}
