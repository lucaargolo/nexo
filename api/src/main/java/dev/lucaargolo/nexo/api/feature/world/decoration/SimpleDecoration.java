package dev.lucaargolo.nexo.api.feature.world.decoration;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.random.RandomGenerator;

public final class SimpleDecoration extends DecorationBase {

    private final @NotNull Generator generator;

    public SimpleDecoration(
            @NotNull Feature.Identity<?> identity,
            @NotNull Stage stage,
            @NotNull Placement placement,
            @NotNull Set<@NotNull Location> biomes,
            @NotNull Set<@NotNull Location> worlds,
            @NotNull Set<Feature.@NotNull Tag> biomeTags,
            @NotNull Generator generator
    ) {
        super(identity, null, stage, placement, biomes, worlds, biomeTags);
        this.generator = Objects.requireNonNull(generator, "generator");
    }

    private SimpleDecoration(@NotNull Feature.Identity<?> identity, @NotNull Builder builder) {
        this(identity, builder.stage, builder.placement, builder.biomes, builder.worlds, builder.biomeTags, builder.generator);
    }

    @Override
    public boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull RandomGenerator random) {
        return generator.generate(world, origin, random);
    }

    public static @NotNull Builder builder(@NotNull Generator generator) {
        return new Builder(generator);
    }

    public static final class Builder {

        private final @NotNull Generator generator;
        private @NotNull Stage stage = Stage.SURFACE;
        private @NotNull Placement placement = Placement.surface(1);
        private final @NotNull Set<@NotNull Location> biomes = new LinkedHashSet<>();
        private final @NotNull Set<@NotNull Location> worlds = new LinkedHashSet<>();
        private final @NotNull Set<Feature.@NotNull Tag> biomeTags = new LinkedHashSet<>();

        private Builder(@NotNull Generator generator) {
            this.generator = Objects.requireNonNull(generator, "generator");
        }

        public @NotNull Builder stage(@NotNull Stage stage) {
            this.stage = Objects.requireNonNull(stage, "stage");
            return this;
        }

        public @NotNull Builder placement(@NotNull Placement placement) {
            this.placement = Objects.requireNonNull(placement, "placement");
            return this;
        }

        public @NotNull Builder biomes(@NotNull Set<@NotNull Location> biomes) {
            this.biomes.addAll(Objects.requireNonNull(biomes, "biomes"));
            return this;
        }

        public @NotNull Builder worlds(@NotNull Set<@NotNull Location> worlds) {
            this.worlds.addAll(Objects.requireNonNull(worlds, "worlds"));
            return this;
        }

        public @NotNull Builder biomeTags(@NotNull Set<Feature.@NotNull Tag> tags) {
            this.biomeTags.addAll(Objects.requireNonNull(tags, "tags"));
            return this;
        }

        public @NotNull Builder biome(@NotNull Location biome) {
            this.biomes.add(Objects.requireNonNull(biome, "biome"));
            return this;
        }

        public @NotNull Builder world(@NotNull Location world) {
            this.worlds.add(Objects.requireNonNull(world, "world"));
            return this;
        }

        public @NotNull Builder biomeTag(@NotNull Feature.Tag tag) {
            this.biomeTags.add(Objects.requireNonNull(tag, "tag"));
            return this;
        }

        public @NotNull SimpleDecoration build(@NotNull Feature.Identity<?> identity) {
            return new SimpleDecoration(identity, this);
        }

    }

}
