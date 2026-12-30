package dev.lucaargolo.nexo.api.feature.world;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

@FunctionalInterface
public interface TerrainGenerator {

    void generateColumn(int x, int z, @NotNull ColumnWriter column, @NotNull BiomeBase biome, long seed);

    default @NotNull TerrainGenerator carve(@NotNull CaveFunction carver) {
        Objects.requireNonNull(carver, "carver");
        return (x, z, column, biome, seed) -> {
            generateColumn(x, z, column, biome, seed);
            int min = column.minY();
            int max = column.maxY();
            for (int y = min; y < max; y++) {
                if (column.isSolid(y) && carver.shouldCarve(x, y, z, biome, seed)) {
                    column.clear(y);
                }
            }
        };
    }

    static @NotNull TerrainGenerator voidWorld() {
        return (x, z, column, biome, seed) -> {};
    }

    static @NotNull TerrainGenerator flat(@NotNull List<@NotNull Layer> layers) {
        Layer[] ordered = layers.toArray(Layer[]::new);
        return (x, z, column, biome, seed) -> {
            int y = column.minY();
            for (Layer layer : ordered) {
                int end = y + Math.min(column.maxY() - y, layer.height());
                column.fill(y, end, layer.block());
                if (end == column.maxY()) {
                    break;
                }
                y = end;
            }
        };
    }

    static @NotNull TerrainGenerator heightmap(
            @NotNull Feature.Identity<? extends BlockBase> base,
            @Nullable Feature.Identity<? extends FluidBase> sea,
            @NotNull HeightFunction height
    ) {
        return (x, z, column, biome, seed) -> {
            if (base.isEmpty()) {
                return;
            }
            int min = column.minY();
            int max = column.maxY();
            int top = Math.clamp(height.height(x, z, biome, seed), min - 1, max - 1);
            if (top >= min) {
                BlockBase surface = biome.surface();
                BlockBase sub = biome.subsurface();
                int start = sub == null ? top : top - Math.min(top - min, biome.surfaceDepth());
                column.fill(min, start, base);
                if (sub != null) {
                    column.fill(start, top, sub.identity());
                }
                column.setBlock(top, surface == null ? base : surface.identity());
            }
            if (sea != null && sea.isPresent() && column.seaLevel() > top) {
                column.fillFluid(top + 1, Math.min(max - 1, column.seaLevel()) + 1, sea);
            }
        };
    }

    static @NotNull TerrainGenerator density(
            @NotNull Feature.Identity<? extends BlockBase> base,
            @Nullable Feature.Identity<? extends FluidBase> sea,
            @NotNull DensityFunction density
    ) {
        Objects.requireNonNull(base, "base");
        Objects.requireNonNull(density, "density");
        return (x, z, column, biome, seed) -> {
            if (base.isEmpty()) {
                return;
            }
            int min = column.minY();
            int max = column.maxY();
            int seaLevel = column.seaLevel();
            BlockBase surface = biome.surface();
            BlockBase sub = biome.subsurface();
            int subDepth = biome.surfaceDepth();
            int depthBelowAir = -1;
            for (int y = max - 1; y >= min; y--) {
                if (density.sample(x, y, z, biome, seed) > 0.0) {
                    if (depthBelowAir == 0) {
                        column.setBlock(y, surface != null ? surface.identity() : base);
                        depthBelowAir = 1;
                    } else if (depthBelowAir > 0 && depthBelowAir <= subDepth && sub != null) {
                        column.setBlock(y, sub.identity());
                        depthBelowAir++;
                    } else {
                        column.setBlock(y, base);
                        if (depthBelowAir > 0) {
                            depthBelowAir++;
                        }
                    }
                } else {
                    if (sea != null && sea.isPresent() && y <= seaLevel) {
                        column.setFluid(y, sea);
                        depthBelowAir = -1;
                    } else {
                        depthBelowAir = 0;
                    }
                }
            }
        };
    }

    interface ColumnWriter {

        int minY();

        int maxY();

        int seaLevel();

        boolean isSolid(int y);

        void clear(int y);

        void setBlock(int y, @NotNull Feature.Identity<? extends BlockBase> block);

        void setFluid(int y, @NotNull Feature.Identity<? extends FluidBase> fluid);

        void fill(int from, int to, @NotNull Feature.Identity<? extends BlockBase> block);

        void fillFluid(int from, int to, @NotNull Feature.Identity<? extends FluidBase> fluid);

    }

    @FunctionalInterface
    interface HeightFunction {

        int height(int x, int z, @NotNull BiomeBase biome, long seed);

    }

    @FunctionalInterface
    interface DensityFunction {

        double sample(int x, int y, int z, @NotNull BiomeBase biome, long seed);

    }

    @FunctionalInterface
    interface CaveFunction {

        boolean shouldCarve(int x, int y, int z, @NotNull BiomeBase biome, long seed);

    }

    record Layer(@NotNull Feature.Identity<? extends BlockBase> block, int height) {

        public Layer {
            if (height < 1) {
                throw new IllegalArgumentException("Layer height must be positive");
            }
        }

    }

}
