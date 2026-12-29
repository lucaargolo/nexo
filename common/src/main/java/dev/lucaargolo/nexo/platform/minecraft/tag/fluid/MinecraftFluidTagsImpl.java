package dev.lucaargolo.nexo.platform.minecraft.tag.fluid;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.fluid.MinecraftFluidTags;
import org.jetbrains.annotations.NotNull;

public final class MinecraftFluidTagsImpl implements MinecraftFluidTags {

    @Override
    public @NotNull Feature.Tag lava() {
        return get("lava");
    }

    @Override
    public @NotNull Feature.Tag water() {
        return get("water");
    }

    private static @NotNull Feature.Tag get(@NotNull String id) {
        return Feature.Tag.of("minecraft", id);
    }

}
