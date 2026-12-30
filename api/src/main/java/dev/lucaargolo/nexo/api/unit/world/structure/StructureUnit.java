package dev.lucaargolo.nexo.api.unit.world.structure;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@ApiStatus.NonExtendable
public abstract class StructureUnit extends Unit<StructureBase> {

    @ApiStatus.Internal
    protected StructureUnit(@NotNull Nexo.Platform platform, @NotNull StructureBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @Nullable WorldUnit world();

    public abstract @NotNull Vector3i min();

    public abstract @NotNull Vector3i max();

    public abstract @NotNull List<@NotNull Piece> pieces();

    public abstract @NotNull Map<@NotNull Vector3i, @NotNull BlockUnit> previous();

    public abstract boolean restore();

    public record Piece(@NotNull Vector3i min, @NotNull Vector3i max) {

        public Piece {
            min = new Vector3i(Objects.requireNonNull(min, "min"));
            max = new Vector3i(Objects.requireNonNull(max, "max"));
        }

        @Override
        public @NotNull Vector3i min() {
            return new Vector3i(this.min);
        }

        @Override
        public @NotNull Vector3i max() {
            return new Vector3i(this.max);
        }

    }

}
