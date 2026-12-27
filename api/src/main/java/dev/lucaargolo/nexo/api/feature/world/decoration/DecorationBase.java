package dev.lucaargolo.nexo.api.feature.world.decoration;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.world.decoration.DecorationUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.Objects;
import java.util.Set;
import java.util.random.RandomGenerator;

public abstract class DecorationBase extends Feature<DecorationBase, DecorationUnit> {

    private final @NotNull Stage stage;
    private final @NotNull Placement placement;
    private final @NotNull Set<@NotNull Location> biomes;
    private final @NotNull Set<@NotNull Location> worlds;
    private final @NotNull Set<Feature.@NotNull Tag> biomeTags;

    protected DecorationBase(
            @Nullable Role role,
            @NotNull Stage stage,
            @NotNull Placement placement,
            @NotNull Set<@NotNull Location> biomes,
            @NotNull Set<@NotNull Location> worlds,
            @NotNull Set<Feature.@NotNull Tag> biomeTags
    ) {
        super(() -> role);
        this.stage = Objects.requireNonNull(stage, "stage");
        this.placement = Objects.requireNonNull(placement, "placement");
        this.biomes = Set.copyOf(biomes);
        this.worlds = Set.copyOf(worlds);
        this.biomeTags = Set.copyOf(biomeTags);
    }

    public final @NotNull Stage stage() {
        return stage;
    }

    public final @NotNull Placement placement() {
        return placement;
    }

    public final @NotNull Set<@NotNull Location> biomes() {
        return biomes;
    }

    public final @NotNull Set<@NotNull Location> worlds() {
        return worlds;
    }

    public final @NotNull Set<Feature.@NotNull Tag> biomeTags() {
        return biomeTags;
    }

    @Override
    public final @NotNull Type<DecorationBase, DecorationUnit> type() {
        return Type.DECORATION;
    }

    public abstract boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull RandomGenerator random);

    public enum Stage {
        UNDERGROUND,
        SURFACE,
        VEGETATION,
        TOP
    }

    @FunctionalInterface
    public interface Generator {

        boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull RandomGenerator random);

    }

    public record Placement(
            int count,
            int rarity,
            @Nullable Integer minY,
            @Nullable Integer maxY,
            @NotNull Distribution distribution
    ) {

        public Placement {
            Objects.requireNonNull(distribution, "distribution");
            if (count < 1 || rarity < 1) {
                throw new IllegalArgumentException("Expected positive placement count and rarity");
            }
            if (minY != null && maxY != null && minY >= maxY) {
                throw new IllegalArgumentException("Empty placement height range");
            }
            if (distribution == Distribution.SURFACE && (minY != null || maxY != null)) {
                throw new IllegalArgumentException("Surface placement does not use explicit height bounds");
            }
        }

        public boolean surface() {
            return distribution == Distribution.SURFACE;
        }

        public static @NotNull Placement surface(int count) {
            return new Placement(count, 1, null, null, Distribution.SURFACE);
        }

        public static @NotNull Placement surfaceChance(int oneIn) {
            return new Placement(1, oneIn, null, null, Distribution.SURFACE);
        }

        public static @NotNull Placement uniform(int count) {
            return new Placement(count, 1, null, null, Distribution.UNIFORM);
        }

        public static @NotNull Placement uniform(int count, int minY, int maxY) {
            return new Placement(count, 1, minY, maxY, Distribution.UNIFORM);
        }

        public static @NotNull Placement uniformChance(int oneIn, int minY, int maxY) {
            return new Placement(1, oneIn, minY, maxY, Distribution.UNIFORM);
        }

        public static @NotNull Placement triangle(int count, int minY, int maxY) {
            return new Placement(count, 1, minY, maxY, Distribution.TRIANGLE);
        }

        public static @NotNull Placement triangleChance(int oneIn, int minY, int maxY) {
            return new Placement(1, oneIn, minY, maxY, Distribution.TRIANGLE);
        }

        public static @NotNull Placement cave(int count, int minY, int maxY) {
            return new Placement(count, 1, minY, maxY, Distribution.CAVE);
        }

        public static @NotNull Placement cave(int count) {
            return new Placement(count, 1, null, null, Distribution.CAVE);
        }

        public enum Distribution {
            SURFACE,
            UNIFORM,
            TRIANGLE,
            CAVE
        }

    }

}
