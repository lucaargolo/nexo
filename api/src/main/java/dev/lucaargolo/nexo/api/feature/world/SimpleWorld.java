package dev.lucaargolo.nexo.api.feature.world;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public class SimpleWorld extends WorldBase {

    private final int minY;
    private final int maxY;
    private final int seaLevel;
    private final boolean skyLight;
    private final boolean ceiling;
    private final float ambientLight;
    private final @Nullable Long fixedTime;
    private final double coordinateScale;
    private final @NotNull SkyType skyType;
    private final @Nullable BiomeProvider biomes;
    private final @NotNull TerrainGenerator terrain;

    public SimpleWorld(@NotNull Identity<?> identity) {
        this(identity, builder());
    }

    private SimpleWorld(@NotNull Identity<?> identity, @NotNull Builder builder) {
        super(identity);
        this.minY = builder.minY;
        this.maxY = builder.maxY;
        this.seaLevel = builder.seaLevel;
        this.skyLight = builder.skyLight;
        this.ceiling = builder.ceiling;
        this.ambientLight = builder.ambientLight;
        this.fixedTime = builder.fixedTime;
        this.coordinateScale = builder.coordinateScale;
        this.skyType = builder.skyType;
        this.biomes = builder.biomes;
        this.terrain = builder.terrain;
    }

    @Override
    public int minY() {
        return minY;
    }

    @Override
    public int maxY() {
        return maxY;
    }

    @Override
    public int seaLevel() {
        return seaLevel;
    }

    @Override
    public float ambientLight() {
        return ambientLight;
    }

    @Override
    public @Nullable Long fixedTime() {
        return fixedTime;
    }

    @Override
    public double coordinateScale() {
        return coordinateScale;
    }

    @Override
    public @NotNull SkyType skyType() {
        return skyType;
    }

    @Override
    public @NotNull List<@NotNull Identity<? extends DataBase<?>>> initialData() {
        return List.of();
    }

    @Override
    public boolean hasSkyLight() {
        return skyLight;
    }

    @Override
    public boolean hasCeiling() {
        return ceiling;
    }

    @Override
    public @Nullable BiomeProvider biomeProvider() {
        return biomes;
    }

    @Override
    public @NotNull TerrainGenerator terrainGenerator() {
        return terrain;
    }

    public static @NotNull Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private int minY = -64;
        private int maxY = 320;
        private int seaLevel = 63;
        private boolean skyLight = true;
        private boolean ceiling;
        private float ambientLight;
        private @Nullable Long fixedTime;
        private double coordinateScale = 1.0;
        private @NotNull SkyType skyType = SkyType.NORMAL;
        private @Nullable BiomeProvider biomes;
        private @NotNull TerrainGenerator terrain = TerrainGenerator.voidWorld();

        public @NotNull Builder seaLevel(int value) {
            this.seaLevel = value;
            return this;
        }

        public @NotNull Builder skyLight(boolean value) {
            this.skyLight = value;
            return this;
        }

        public @NotNull Builder ceiling(boolean value) {
            this.ceiling = value;
            return this;
        }

        public @NotNull Builder ambientLight(float value) {
            this.ambientLight = value;
            return this;
        }

        public @NotNull Builder fixedTime(@Nullable Long value) {
            this.fixedTime = value;
            return this;
        }

        public @NotNull Builder coordinateScale(double value) {
            if (!(value > 0) || !Double.isFinite(value)) {
                throw new IllegalArgumentException("Coordinate scale must be finite and positive");
            }
            this.coordinateScale = value;
            return this;
        }

        public @NotNull Builder skyType(@NotNull SkyType value) {
            this.skyType = Objects.requireNonNull(value, "skyType");
            return this;
        }

        public @NotNull Builder bounds(int minY, int maxY) {
            if (maxY <= minY) {
                throw new IllegalArgumentException("Empty world height range");
            }
            this.minY = minY;
            this.maxY = maxY;
            return this;
        }

        public @NotNull Builder biomeProvider(@NotNull BiomeProvider value) {
            this.biomes = Objects.requireNonNull(value, "biomeProvider");
            return this;
        }

        public @NotNull Builder terrainGenerator(@NotNull TerrainGenerator value) {
            this.terrain = Objects.requireNonNull(value, "terrainGenerator");
            return this;
        }

        public @NotNull SimpleWorld build(@NotNull Identity<?> identity) {
            return new SimpleWorld(identity, this);
        }

    }

}
