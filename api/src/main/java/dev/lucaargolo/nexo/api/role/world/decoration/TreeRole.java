package dev.lucaargolo.nexo.api.role.world.decoration;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.role.Role;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public record TreeRole(
        @NotNull Feature.Identity<? extends BlockBase> trunk,
        @NotNull Feature.Identity<? extends BlockBase> foliage,
        @NotNull Shape shape,
        int minHeight,
        int maxHeight,
        @Nullable Feature.Identity<? extends BlockBase> soil
) implements Role {

    public TreeRole {
        if (minHeight < 1 || maxHeight < minHeight) {
            throw new IllegalArgumentException("Invalid tree height range");
        }
    }

    public enum Shape {
        ROUND,
        CONICAL,
        SPREADING,
        WEEPING,
        TALL,
        GIANT
    }

}
