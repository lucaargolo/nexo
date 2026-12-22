package dev.lucaargolo.nexo.api.role.loot;

import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import org.jetbrains.annotations.Nullable;

public record EntityLootRole(
        @Nullable EntityUnit target,
        @Nullable EntityUnit attacker,
        @Nullable ItemUnit weapon
) implements Role {

    public EntityLootRole() {
        this(null, null, null);
    }

}
