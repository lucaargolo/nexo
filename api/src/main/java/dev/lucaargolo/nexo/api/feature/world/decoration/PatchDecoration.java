package dev.lucaargolo.nexo.api.feature.world.decoration;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.role.world.decoration.PatchRole;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.random.RandomGenerator;

public final class PatchDecoration extends DecorationBase {

    public PatchDecoration(
            @NotNull Feature.Identity<?> identity,
            @NotNull Placement placement,
            @NotNull PatchRole role,
            @NotNull Set<@NotNull Location> biomes,
            @NotNull Set<@NotNull Location> worlds,
            @NotNull Set<Feature.@NotNull Tag> biomeTags
    ) {
        super(identity, role, Stage.VEGETATION, placement, biomes, worlds, biomeTags);
    }

    private PatchDecoration(@NotNull Feature.Identity<?> identity, @NotNull Builder builder) {
        this(
                identity,
                builder.placement,
                new PatchRole(builder.block, builder.tries, builder.spreadXZ, builder.spreadY, builder.groundTag),
                builder.biomes,
                builder.worlds,
                builder.biomeTags
        );
    }

    @Override
    public boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull RandomGenerator random) {
        PatchRole patch = get(PatchRole.class);
        BlockUnit unit = world.nexo().units().create(patch.block());
        if (unit == null) {
            return false;
        }
        Vector3i pos = new Vector3i();
        Vector3i below = new Vector3i();
        boolean placed = false;
        int boundXZ = patch.spreadXZ() + 1;
        int boundY = patch.spreadY() + 1;
        for (int i = 0; i < patch.tries(); i++) {
            int dx = randomOffset(random, boundXZ);
            int dy = randomOffset(random, boundY);
            int dz = randomOffset(random, boundXZ);
            pos.set(origin.x + dx, origin.y + dy, origin.z + dz);
            if (world.getBlock(pos) != null) {
                continue;
            }
            BlockUnit ground = world.getBlock(below.set(pos.x, pos.y - 1, pos.z));
            if (ground == null) {
                continue;
            }
            if (patch.groundTag() != null && !ground.feature().is(patch.groundTag())) {
                continue;
            }
            placed |= world.setBlock(pos, unit);
        }
        return placed;
    }

    public static @NotNull Builder builder(@NotNull Feature.Identity<? extends BlockBase> block) {
        return new Builder(block);
    }

    private static int randomOffset(@NotNull RandomGenerator random, int bound) {
        if (bound <= 1) {
            return 0;
        }
        int positive = random.nextInt(bound);
        int negative = random.nextInt(bound);
        return positive - negative;
    }

    public static final class Builder {

        private final @NotNull Feature.Identity<? extends BlockBase> block;
        private int tries = 32;
        private int spreadXZ = 6;
        private int spreadY = 3;
        private @Nullable Feature.Tag groundTag;
        private @NotNull Placement placement = Placement.surface(1);
        private final @NotNull Set<@NotNull Location> biomes = new LinkedHashSet<>();
        private final @NotNull Set<@NotNull Location> worlds = new LinkedHashSet<>();
        private final @NotNull Set<Feature.@NotNull Tag> biomeTags = new LinkedHashSet<>();

        private Builder(@NotNull Feature.Identity<? extends BlockBase> block) {
            this.block = Objects.requireNonNull(block, "block");
        }

        public @NotNull Builder tries(int tries) {
            this.tries = tries;
            return this;
        }

        public @NotNull Builder groundTag(@Nullable Feature.Tag groundTag) {
            this.groundTag = groundTag;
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

        public @NotNull Builder spread(int spreadXZ, int spreadY) {
            this.spreadXZ = spreadXZ;
            this.spreadY = spreadY;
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

        public @NotNull PatchDecoration build(@NotNull Feature.Identity<?> identity) {
            return new PatchDecoration(identity, this);
        }

    }

}
