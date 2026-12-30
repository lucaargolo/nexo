package dev.lucaargolo.nexo.api.role.world.decoration;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Feature.Tag;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.role.Role;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public record PatchRole(@NotNull Feature.Identity<? extends BlockBase> block, int tries, int spreadXZ, int spreadY, @Nullable Tag groundTag) implements Role {

    public PatchRole {
        Objects.requireNonNull(block, "block");
        if (tries < 1) {
            throw new IllegalArgumentException("Patch tries must be positive");
        }
        if (spreadXZ < 0 || spreadY < 0) {
            throw new IllegalArgumentException("Patch spread cannot be negative");
        }
    }

}
