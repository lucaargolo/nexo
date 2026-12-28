package dev.lucaargolo.nexo.api.platform.minecraft.tag.fluid;

import dev.lucaargolo.nexo.api.feature.Feature;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftFluidTags {

    default @Nullable Feature.Tag axolotlTriesToFind() {
        return null;
    }

    default @Nullable Feature.Tag bubbleColumnCanOccupy() {
        return null;
    }

    default @Nullable Feature.Tag dolphinTriesToFind() {
        return null;
    }

    default @Nullable Feature.Tag entityFloatable() {
        return null;
    }

    default @Nullable Feature.Tag frogTriesToFindLandNear() {
        return null;
    }

    default @Nullable Feature.Tag lava() {
        return null;
    }

    default @Nullable Feature.Tag supportsFrogspawn() {
        return null;
    }

    default @Nullable Feature.Tag supportsLilyPad() {
        return null;
    }

    default @Nullable Feature.Tag supportsSugarCaneAdjacently() {
        return null;
    }

    default @Nullable Feature.Tag swimmable() {
        return null;
    }

    default @Nullable Feature.Tag water() {
        return null;
    }

}
