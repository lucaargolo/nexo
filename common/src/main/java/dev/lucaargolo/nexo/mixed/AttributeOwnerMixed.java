package dev.lucaargolo.nexo.mixed;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface AttributeOwnerMixed {

    @Nullable LivingEntity nexo$getOwner();

    void nexo$setOwner(@Nullable LivingEntity owner);

    default void nexo$copyPermanentModifiersTo(@NotNull AttributeMap target) {
    }

}
