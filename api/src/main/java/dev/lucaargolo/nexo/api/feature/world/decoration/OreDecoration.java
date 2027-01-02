package dev.lucaargolo.nexo.api.feature.world.decoration;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.role.world.decoration.OreRole;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.random.RandomGenerator;

public final class OreDecoration extends DecorationBase {

    public OreDecoration(
            @NotNull Feature.Identity<?> identity,
            @NotNull Placement placement,
            @NotNull OreRole role,
            @NotNull Set<@NotNull Location> biomes,
            @NotNull Set<@NotNull Location> worlds,
            @NotNull Set<Feature.@NotNull Tag> biomeTags
    ) {
        super(identity, role, Stage.UNDERGROUND, placement, biomes, worlds, biomeTags);
    }

    private OreDecoration(@NotNull Feature.Identity<?> identity, @NotNull Builder builder) {
        this(identity, builder.placement, new OreRole(builder.targets, builder.veinSize, builder.airExposureDiscard), builder.biomes, builder.worlds, builder.biomeTags);
    }

    @Override
    public boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull RandomGenerator random) {
        OreRole ore = get(OreRole.class);
        Vector3i pos = new Vector3i(origin);
        boolean placed = false;
        for (int i = 0; i < ore.veinSize(); i++) {
            BlockUnit current = world.getBlock(pos);
            if (current != null) {
                for (Map.Entry<Feature.Tag, Feature.Identity<? extends BlockBase>> entry : ore.targets().entrySet()) {
                    if (!current.feature().is(entry.getKey())) {
                        continue;
                    }
                    if (random.nextFloat() >= ore.airExposureDiscard() || !exposed(world, pos)) {
                        BlockUnit unit = world.nexo().units().create(entry.getValue());
                        if (unit != null) {
                            placed |= world.setBlock(pos, unit);
                        }
                    }
                    break;
                }
            }
            int axis = random.nextInt(3);
            pos.setComponent(axis, pos.get(axis) + (random.nextBoolean() ? 1 : -1));
        }
        return placed;
    }

    public static @NotNull Builder builder() {
        return new Builder();
    }

    private static boolean exposed(@NotNull WorldUnit world, @NotNull Vector3i pos) {
        Vector3i adjacent = new Vector3i();
        for (int axis = 0; axis < 3; axis++) {
            if (world.getBlock(adjacent.set(pos).setComponent(axis, pos.get(axis) - 1)) == null
                    || world.getBlock(adjacent.set(pos).setComponent(axis, pos.get(axis) + 1)) == null) {
                return true;
            }
        }
        return false;
    }

    public static final class Builder {

        private final @NotNull Map<Feature.@NotNull Tag, Feature.@NotNull Identity<? extends BlockBase>> targets = new LinkedHashMap<>();
        private int veinSize = 8;
        private float airExposureDiscard = 0.0F;
        private @NotNull Placement placement = Placement.uniform(8);
        private final @NotNull Set<@NotNull Location> biomes = new LinkedHashSet<>();
        private final @NotNull Set<@NotNull Location> worlds = new LinkedHashSet<>();
        private final @NotNull Set<Feature.@NotNull Tag> biomeTags = new LinkedHashSet<>();

        public @NotNull Builder targets(@NotNull Map<Feature.@NotNull Tag, Feature.@NotNull Identity<? extends BlockBase>> targets) {
            this.targets.putAll(Objects.requireNonNull(targets, "targets"));
            return this;
        }

        public @NotNull Builder veinSize(int veinSize) {
            this.veinSize = veinSize;
            return this;
        }

        public @NotNull Builder airExposureDiscard(float discardChance) {
            this.airExposureDiscard = discardChance;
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

        public @NotNull Builder target(@NotNull Feature.Tag replaceTag, @NotNull Feature.Identity<? extends BlockBase> ore) {
            this.targets.put(Objects.requireNonNull(replaceTag, "replaceTag"), Objects.requireNonNull(ore, "ore"));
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

        public @NotNull OreDecoration build(@NotNull Feature.Identity<?> identity) {
            return new OreDecoration(identity, this);
        }

    }

}
