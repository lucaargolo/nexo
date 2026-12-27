package dev.lucaargolo.nexo.unit.world.biome;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.unit.world.biome.BiomeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

public final class MinecraftBiomeUnit extends BiomeUnit {

    private final @Nullable WorldUnit world;
    private final @Nullable Vector3i position;

    public MinecraftBiomeUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull BiomeBase feature,
            @Nullable Role role,
            @Nullable WorldUnit world,
            @Nullable Vector3i position
    ) {
        super(nexo, feature, role);
        this.world = world;
        this.position = position != null ? new Vector3i(position) : null;
    }

    @Override
    public @Nullable WorldUnit world() {
        return this.world;
    }

    @Override
    public @Nullable Vector3i position() {
        return this.position != null ? new Vector3i(this.position) : null;
    }

}
