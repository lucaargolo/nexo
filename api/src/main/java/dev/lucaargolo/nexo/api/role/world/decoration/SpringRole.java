package dev.lucaargolo.nexo.api.role.world.decoration;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Feature.Tag;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.role.Role;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public record SpringRole(@NotNull Feature.Identity<? extends FluidBase> fluid, @NotNull Tag validBlocks, boolean requiresBlockBelow) implements Role {

    public SpringRole {
        Objects.requireNonNull(fluid, "fluid");
        Objects.requireNonNull(validBlocks, "validBlocks");
    }

}
