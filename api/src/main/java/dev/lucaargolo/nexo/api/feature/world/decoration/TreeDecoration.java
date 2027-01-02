package dev.lucaargolo.nexo.api.feature.world.decoration;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.role.world.decoration.TreeRole;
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

public final class TreeDecoration extends DecorationBase {

    public TreeDecoration(
            @NotNull Feature.Identity<?> identity,
            @NotNull Placement placement,
            @NotNull TreeRole role,
            @NotNull Set<@NotNull Location> biomes,
            @NotNull Set<@NotNull Location> worlds,
            @NotNull Set<Feature.@NotNull Tag> biomeTags
    ) {
        super(identity, role, Stage.VEGETATION, placement, biomes, worlds, biomeTags);
    }

    private TreeDecoration(@NotNull Feature.Identity<?> identity, @NotNull Builder builder) {
        this(
                identity,
                builder.placement,
                new TreeRole(builder.trunk, builder.foliage, builder.shape, builder.minHeight, builder.maxHeight, builder.soil),
                builder.biomes,
                builder.worlds,
                builder.biomeTags
        );
    }

    @Override
    public boolean generate(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull RandomGenerator random) {
        TreeRole tree = get(TreeRole.class);
        int height = random.nextInt(tree.minHeight(), tree.maxHeight() + 1);
        if (origin.y <= world.minY() || origin.y + height >= world.maxY()) {
            return false;
        }
        Vector3i pos = new Vector3i();
        if (world.getBlock(pos.set(origin).add(0, -1, 0)) == null) {
            return false;
        }
        for (int y = 0; y < height; y++) {
            if (world.getBlock(pos.set(origin).add(0, y, 0)) != null) {
                return false;
            }
        }
        BlockUnit trunk = world.nexo().units().create(tree.trunk());
        BlockUnit leaves = world.nexo().units().create(tree.foliage());
        if (trunk == null || leaves == null) {
            return false;
        }
        if (tree.soil() != null) {
            BlockUnit soil = world.nexo().units().create(tree.soil());
            if (soil != null) {
                world.setBlock(pos.set(origin).add(0, -1, 0), soil);
            }
        }
        for (int y = 0; y < height; y++) {
            world.setBlock(pos.set(origin).add(0, y, 0), trunk);
        }
        for (int layer = 0; layer <= Math.min(height - 1, 4); layer++) {
            int radius = switch (tree.shape()) {
                case CONICAL -> (layer + 1) / 2;
                case TALL -> layer == 0 ? 0 : 1;
                case ROUND -> layer == 0 || layer == 4 ? 1 : 2;
                case SPREADING -> layer > 2 ? 0 : layer + 1;
                case WEEPING -> Math.min(3, layer + 1);
                case GIANT -> layer + 1;
            };
            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    if (x * x + z * z > radius * radius + 1) {
                        continue;
                    }
                    if (tree.shape() == TreeRole.Shape.WEEPING && layer == 4 && (x * x + z * z < 7 || random.nextBoolean())) {
                        continue;
                    }
                    pos.set(origin).add(x, height - layer, z);
                    if (world.getBlock(pos) == null) {
                        world.setBlock(pos, leaves);
                    }
                }
            }
        }
        return true;
    }

    public static @NotNull Builder builder(@NotNull Feature.Identity<? extends BlockBase> trunk, @NotNull Feature.Identity<? extends BlockBase> foliage) {
        return new Builder(trunk, foliage);
    }

    public static final class Builder {

        private final @NotNull Feature.Identity<? extends BlockBase> trunk;
        private final @NotNull Feature.Identity<? extends BlockBase> foliage;
        private @NotNull TreeRole.Shape shape = TreeRole.Shape.ROUND;
        private int minHeight = 4;
        private int maxHeight = 6;
        private @Nullable Feature.Identity<? extends BlockBase> soil;
        private @NotNull Placement placement = Placement.surface(1);
        private final @NotNull Set<@NotNull Location> biomes = new LinkedHashSet<>();
        private final @NotNull Set<@NotNull Location> worlds = new LinkedHashSet<>();
        private final @NotNull Set<Feature.@NotNull Tag> biomeTags = new LinkedHashSet<>();

        private Builder(@NotNull Feature.Identity<? extends BlockBase> trunk, @NotNull Feature.Identity<? extends BlockBase> foliage) {
            this.trunk = Objects.requireNonNull(trunk, "trunk");
            this.foliage = Objects.requireNonNull(foliage, "foliage");
        }

        public @NotNull Builder shape(@NotNull TreeRole.Shape shape) {
            this.shape = Objects.requireNonNull(shape, "shape");
            return this;
        }

        public @NotNull Builder soil(@Nullable Feature.Identity<? extends BlockBase> soil) {
            this.soil = soil;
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

        public @NotNull Builder height(int minHeight, int maxHeight) {
            this.minHeight = minHeight;
            this.maxHeight = maxHeight;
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

        public @NotNull TreeDecoration build(@NotNull Feature.Identity<?> identity) {
            return new TreeDecoration(identity, this);
        }

    }

}
