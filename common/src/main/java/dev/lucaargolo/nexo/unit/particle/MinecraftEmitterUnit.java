package dev.lucaargolo.nexo.unit.particle;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public abstract class MinecraftEmitterUnit extends EmitterUnit {

    protected final @NotNull UUID id;

    protected MinecraftEmitterUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull EmitterBase feature,
            @Nullable Role role,
            @NotNull UUID id
    ) {
        super(nexo, feature, role);
        this.id = id;
    }

    @Override
    public @NotNull UUID id() {
        return id;
    }

}
