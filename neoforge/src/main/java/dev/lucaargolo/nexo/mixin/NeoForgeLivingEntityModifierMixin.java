package dev.lucaargolo.nexo.mixin;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.mixed.DataModifierTargetMixed;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LivingEntity.class)
public abstract class NeoForgeLivingEntityModifierMixin implements DataModifierTargetMixed {

    @Override
    public @Nullable MinecraftDataModifiers.Store nexo$persistentModifiers() {
        AttachmentType<?> raw = NeoForgeRegistries.ATTACHMENT_TYPES.get(NexoMinecraft.rl(MinecraftDataModifiers.LOCATION));
        if (raw == null) {
            return null;
        }
        Class<AttachmentType<MinecraftDataModifiers.Store>> clazz = Nexo.type(AttachmentType.class);
        return ((IAttachmentHolder) this).getExistingDataOrNull(clazz.cast(raw));
    }

}
