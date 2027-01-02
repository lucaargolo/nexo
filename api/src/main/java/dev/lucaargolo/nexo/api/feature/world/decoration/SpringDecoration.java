package dev.lucaargolo.nexo.api.feature.world.decoration;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.role.world.decoration.SpringRole;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.random.RandomGenerator;

public final class SpringDecoration extends DecorationBase {

    public SpringDecoration(
            @NotNull Feature.Identity<?> identity,
            @NotNull Placement placement,
            @NotNull SpringRole role,
            @NotNull Set<@NotNull Location> biomes,
            @NotNull Set<@NotNull Location> worlds,
            @NotNull Set<Feature.@NotNull Tag> biomeTags
    ) {
        super(identity, role, Stage.UNDERGROUND, placement, biomes, worlds, biomeTags);
    }

    private SpringDecoration(@NotNull Feature.Identity<?> identity, @NotNull Builder builder) {
        this(identity, builder.placement, new SpringRole(builder.fluid, builder.validBlocks, builder.requiresBlockBelow), builder.biomes, builder.worlds, builder.biomeTags);
    }

    @Override
    public boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull RandomGenerator random) {
        SpringRole spring = get(SpringRole.class);
        BlockUnit above = world.getBlock(new Vector3i(origin.x, origin.y + 1, origin.z));
        if (above == null || !above.feature().is(spring.validBlocks())) {
            return false;
        }
        if (spring.requiresBlockBelow()) {
            BlockUnit below = world.getBlock(new Vector3i(origin.x, origin.y - 1, origin.z));
            if (below == null || !below.feature().is(spring.validBlocks())) {
                return false;
            }
        }
        BlockUnit current = world.getBlock(origin);
        if (current != null && !current.feature().is(spring.validBlocks())) {
            return false;
        }
        int rockCount = 0;
        int airCount = 0;
        Vector3i[] sides = {
            new Vector3i(origin.x - 1, origin.y, origin.z),
            new Vector3i(origin.x + 1, origin.y, origin.z),
            new Vector3i(origin.x, origin.y, origin.z - 1),
            new Vector3i(origin.x, origin.y, origin.z + 1)
        };
        for (Vector3i side : sides) {
            BlockUnit neighbor = world.getBlock(side);
            if (neighbor == null) {
                airCount++;
            } else if (neighbor.feature().is(spring.validBlocks())) {
                rockCount++;
            }
        }
        if (rockCount == 3 && airCount == 1) {
            FluidUnit fluid = world.nexo().units().create(spring.fluid());
            return fluid != null && world.setFluid(origin, fluid);
        }
        return false;
    }

    public static @NotNull Builder builder(@NotNull Feature.Identity<? extends FluidBase> fluid, @NotNull Feature.Tag validBlocks) {
        return new Builder(fluid, validBlocks);
    }

    public static final class Builder {

        private final @NotNull Feature.Identity<? extends FluidBase> fluid;
        private final @NotNull Feature.Tag validBlocks;
        private boolean requiresBlockBelow = true;
        private @NotNull Placement placement = Placement.uniform(4);
        private final @NotNull Set<@NotNull Location> biomes = new LinkedHashSet<>();
        private final @NotNull Set<@NotNull Location> worlds = new LinkedHashSet<>();
        private final @NotNull Set<Feature.@NotNull Tag> biomeTags = new LinkedHashSet<>();

        private Builder(@NotNull Feature.Identity<? extends FluidBase> fluid, @NotNull Feature.Tag validBlocks) {
            this.fluid = Objects.requireNonNull(fluid, "fluid");
            this.validBlocks = Objects.requireNonNull(validBlocks, "validBlocks");
        }

        public @NotNull Builder requiresBlockBelow(boolean requiresBlockBelow) {
            this.requiresBlockBelow = requiresBlockBelow;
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

        public @NotNull SpringDecoration build(@NotNull Feature.Identity<?> identity) {
            return new SpringDecoration(identity, this);
        }

    }

}
