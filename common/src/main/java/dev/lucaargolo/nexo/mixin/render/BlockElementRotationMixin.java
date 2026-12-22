package dev.lucaargolo.nexo.mixin.render;

import dev.lucaargolo.nexo.mixed.BlockElementRotationMixed;
import net.minecraft.client.renderer.block.model.BlockElementRotation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BlockElementRotation.class)
public class BlockElementRotationMixin implements BlockElementRotationMixed {

    @Unique
    private @Nullable Vector3f nexo$eulerRotation;

    @Override
    public @Nullable Vector3f nexo$getEulerRotation() {
        return this.nexo$eulerRotation;
    }

    @Override
    public void nexo$setEulerRotation(@NotNull Vector3f euler) {
        this.nexo$eulerRotation = euler;
    }
}
