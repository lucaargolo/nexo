package dev.lucaargolo.nexo.api.feature.world.structure;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Orientation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.random.RandomGenerator;

public final class SimpleStructure extends StructureBase {

    private final @NotNull Vector3i size;
    private final @NotNull Anchor anchor;
    private final @NotNull Adaptation adaptation;
    private final @Nullable Integer minY;
    private final @Nullable Integer maxY;
    private final int spacing;
    private final int separation;
    private final @NotNull Set<@NotNull Location> biomes;
    private final @NotNull Set<@NotNull Location> worlds;
    private final @NotNull Set<Feature.@NotNull Tag> biomeTags;
    private final @NotNull Generator generator;

    public SimpleStructure(
            @NotNull Feature.Identity<?> identity,
            @NotNull Vector3i size,
            @NotNull Anchor anchor,
            @Nullable Integer minY,
            @Nullable Integer maxY,
            int spacing,
            int separation,
            @NotNull Set<@NotNull Location> biomes,
            @NotNull Set<@NotNull Location> worlds,
            @NotNull Set<Feature.@NotNull Tag> biomeTags,
            @NotNull Generator generator
    ) {
        super(identity);
        if (size.x <= 0 || size.y <= 0 || size.z <= 0) {
            throw new IllegalArgumentException("Structure size must be positive");
        }
        if (spacing <= separation || separation < 0) {
            throw new IllegalArgumentException("Invalid structure spacing");
        }
        if (minY != null && maxY != null && maxY - minY < size.y) {
            throw new IllegalArgumentException("Structure exceeds height range");
        }
        this.size = new Vector3i(size);
        this.anchor = Objects.requireNonNull(anchor, "anchor");
        this.adaptation = Adaptation.NONE;
        this.minY = minY;
        this.maxY = maxY;
        this.spacing = spacing;
        this.separation = separation;
        this.biomes = Set.copyOf(biomes);
        this.worlds = Set.copyOf(worlds);
        this.biomeTags = Set.copyOf(biomeTags);
        this.generator = Objects.requireNonNull(generator, "generator");
    }

    public SimpleStructure(@NotNull Feature.Identity<?> identity, @NotNull Vector3i size, @NotNull Generator generator) {
        this(identity, size, Anchor.SURFACE, null, null, 384, 128, Set.of(), Set.of(), Set.of(), generator);
    }

    private SimpleStructure(@NotNull Feature.Identity<?> identity, @NotNull Builder builder) {
        super(identity);
        if (builder.size.x <= 0 || builder.size.y <= 0 || builder.size.z <= 0) {
            throw new IllegalArgumentException("Structure size must be positive");
        }
        if (builder.spacing <= builder.separation || builder.separation < 0) {
            throw new IllegalArgumentException("Invalid structure spacing");
        }
        if (builder.minY != null && builder.maxY != null && builder.maxY - builder.minY < builder.size.y) {
            throw new IllegalArgumentException("Structure exceeds height range");
        }
        this.size = new Vector3i(builder.size);
        this.anchor = Objects.requireNonNull(builder.anchor, "anchor");
        this.adaptation = Objects.requireNonNull(builder.adaptation, "adaptation");
        this.minY = builder.minY;
        this.maxY = builder.maxY;
        this.spacing = builder.spacing;
        this.separation = builder.separation;
        this.biomes = Set.copyOf(builder.biomes);
        this.worlds = Set.copyOf(builder.worlds);
        this.biomeTags = Set.copyOf(builder.biomeTags);
        this.generator = Objects.requireNonNull(builder.generator, "generator");
    }

    @Override
    public @NotNull Vector3i size() {
        return new Vector3i(size);
    }

    @Override
    public @NotNull Anchor anchor() {
        return anchor;
    }

    @Override
    public @NotNull Adaptation adaptation() {
        return adaptation;
    }

    @Override
    public @Nullable Integer minY() {
        return minY;
    }

    @Override
    public @Nullable Integer maxY() {
        return maxY;
    }

    @Override
    public int spacing() {
        return spacing;
    }

    @Override
    public int separation() {
        return separation;
    }

    @Override
    public @NotNull Set<@NotNull Location> biomes() {
        return biomes;
    }

    @Override
    public @NotNull Set<@NotNull Location> worlds() {
        return worlds;
    }

    @Override
    public @NotNull Set<Feature.@NotNull Tag> biomeTags() {
        return biomeTags;
    }

    @Override
    public boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull Orientation orientation, @NotNull RandomGenerator random) {
        return generator.generate(world, origin, orientation, random);
    }

    public static @NotNull Builder builder(@NotNull Vector3i size, @NotNull Generator generator) {
        return new Builder(size, generator);
    }

    public static @NotNull Builder builder(@NotNull StructureTemplate template) {
        return builder(template, null);
    }

    public static @NotNull Builder builder(@NotNull StructureTemplate template, @Nullable StructureTemplate.BlockCallback callback) {
        Objects.requireNonNull(template, "template");
        return new Builder(template.size(), (world, origin, orientation, random) -> template.place(world, origin, orientation, random, callback));
    }

    public static final class Builder {

        private final @NotNull Vector3i size;
        private final @NotNull Generator generator;
        private @NotNull Anchor anchor = Anchor.SURFACE;
        private @NotNull Adaptation adaptation = Adaptation.NONE;
        private @Nullable Integer minY;
        private @Nullable Integer maxY;
        private int spacing = 384;
        private int separation = 128;
        private final @NotNull Set<@NotNull Location> biomes = new LinkedHashSet<>();
        private final @NotNull Set<@NotNull Location> worlds = new LinkedHashSet<>();
        private final @NotNull Set<Feature.@NotNull Tag> biomeTags = new LinkedHashSet<>();

        private Builder(@NotNull Vector3i size, @NotNull Generator generator) {
            this.size = new Vector3i(Objects.requireNonNull(size, "size"));
            this.generator = Objects.requireNonNull(generator, "generator");
        }

        public @NotNull Builder anchor(@NotNull Anchor anchor) {
            this.anchor = Objects.requireNonNull(anchor, "anchor");
            return this;
        }

        public @NotNull Builder adaptation(@NotNull Adaptation adaptation) {
            this.adaptation = Objects.requireNonNull(adaptation, "adaptation");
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

        public @NotNull Builder heightRange(@Nullable Integer minY, @Nullable Integer maxY) {
            this.minY = minY;
            this.maxY = maxY;
            return this;
        }

        public @NotNull Builder spacing(int spacing, int separation) {
            this.spacing = spacing;
            this.separation = separation;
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

        public @NotNull SimpleStructure build(@NotNull Feature.Identity<?> identity) {
            return new SimpleStructure(identity, this);
        }

    }

}
