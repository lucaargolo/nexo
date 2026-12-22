package dev.lucaargolo.nexo.api.role.loot;

import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

public record ContainerLootRole(
        @Nullable Vector3i position,
        @Nullable EntityUnit opener
) implements Role {

    public ContainerLootRole() {
        this(null, null);
    }

}
