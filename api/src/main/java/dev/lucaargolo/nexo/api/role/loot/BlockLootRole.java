package dev.lucaargolo.nexo.api.role.loot;

import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

public record BlockLootRole(
        @Nullable BlockUnit block,
        @Nullable Vector3i position,
        @Nullable EntityUnit entity,
        @Nullable ItemUnit tool
) implements Role {

    public BlockLootRole() {
        this(null, null, null, null);
    }

}
