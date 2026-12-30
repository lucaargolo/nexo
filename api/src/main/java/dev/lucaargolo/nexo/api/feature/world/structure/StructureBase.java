package dev.lucaargolo.nexo.api.feature.world.structure;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.world.structure.StructureUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Orientation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.Set;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;

public abstract class StructureBase extends Feature<StructureBase, StructureUnit> {

    public StructureBase(@NotNull Feature.Identity<?> identity) {
        super(identity);
    }

    public StructureBase(@NotNull Feature.Identity<?> identity, @NotNull Supplier<Role> role) {
        super(identity, role);
    }

    @Override
    public final @NotNull Type<StructureBase, StructureUnit> type() {
        return Type.STRUCTURE;
    }

    public abstract boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull Orientation orientation, @NotNull RandomGenerator random);

    public abstract @NotNull Vector3i size();

    public @NotNull Anchor anchor() {
        return Anchor.SURFACE;
    }

    public @NotNull Adaptation adaptation() {
        return Adaptation.NONE;
    }

    public @Nullable Integer minY() {
        return null;
    }

    public @Nullable Integer maxY() {
        return null;
    }

    public int spacing() {
        return 384;
    }

    public int separation() {
        return 128;
    }

    public @NotNull Set<@NotNull Location> biomes() {
        return Set.of();
    }

    public @NotNull Set<@NotNull Location> worlds() {
        return Set.of();
    }

    public @NotNull Set<Feature.@NotNull Tag> biomeTags() {
        return Set.of();
    }

    public static @NotNull Vector3i offset(@NotNull Vector3i origin, int x, int y, int z, @NotNull Orientation orientation) {
        return switch (orientation) {
            case NORTH -> new Vector3i(origin).add(x, y, z);
            case EAST -> new Vector3i(origin).add(-z, y, x);
            case SOUTH -> new Vector3i(origin).add(-x, y, -z);
            case WEST -> new Vector3i(origin).add(z, y, -x);
            default -> throw new IllegalArgumentException("Expected horizontal orientation");
        };
    }

    public enum Anchor {
        SURFACE,
        UNDERGROUND,
        AIR
    }

    public enum Adaptation {
        NONE,
        BURY,
        BASE,
        FULL
    }

    @FunctionalInterface
    public interface Generator {

        boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull Orientation orientation, @NotNull RandomGenerator random);

    }

}
