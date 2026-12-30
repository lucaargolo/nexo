package dev.lucaargolo.nexo.api.unit.world.biome;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

@ApiStatus.NonExtendable
public abstract class BiomeUnit extends Unit<BiomeBase> {

    @ApiStatus.Internal
    protected BiomeUnit(@NotNull Nexo.Platform platform, @NotNull BiomeBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @Nullable WorldUnit world();

    public abstract @Nullable Vector3i position();

}
