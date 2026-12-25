package dev.lucaargolo.nexo.api.feature.world.biome;

import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class SimpleBiome extends BiomeBase {

    private final float temperature;
    private final float humidity;
    private final int fog;
    private final int water;
    private final int waterFog;
    private final int sky;
    private final @Nullable Integer foliage;
    private final @Nullable Integer grass;
    private final @Nullable SoundBase ambient;
    private final @Nullable BlockBase surface;
    private final @Nullable BlockBase subsurface;
    private final int depth;
    private final @NotNull List<@NotNull Spawn> spawns;
    private final @NotNull List<@NotNull Placement> placements;

    private SimpleBiome(@NotNull Builder builder) {
        this.temperature = builder.temperature;
        this.humidity = builder.humidity;
        this.fog = builder.fog;
        this.water = builder.water;
        this.waterFog = builder.waterFog;
        this.sky = builder.sky;
        this.foliage = builder.foliage;
        this.grass = builder.grass;
        this.ambient = builder.ambient;
        this.surface = builder.surface;
        this.subsurface = builder.subsurface;
        this.depth = builder.depth;
        this.spawns = List.copyOf(builder.spawns);
        this.placements = List.copyOf(builder.placements);
    }

    @Override
    public float temperature() {
        return temperature;
    }

    @Override
    public float humidity() {
        return humidity;
    }

    @Override
    public int fogColor() {
        return fog;
    }

    @Override
    public int waterColor() {
        return water;
    }

    @Override
    public int waterFogColor() {
        return waterFog;
    }

    @Override
    public int skyColor() {
        return sky;
    }

    @Override
    public @Nullable Integer foliageColor() {
        return foliage;
    }

    @Override
    public @Nullable Integer grassColor() {
        return grass;
    }

    @Override
    public @Nullable SoundBase ambientSound() {
        return ambient;
    }

    @Override
    public @Nullable BlockBase surface() {
        return surface;
    }

    @Override
    public @Nullable BlockBase subsurface() {
        return subsurface;
    }

    @Override
    public int surfaceDepth() {
        return depth;
    }

    @Override
    public @NotNull List<@NotNull Spawn> spawns() {
        return spawns;
    }

    @Override
    public @NotNull List<@NotNull Placement> placements() {
        return placements;
    }

    public static @NotNull Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private float temperature = 10.0F;
        private float humidity = 0.5F;
        private int fog = 0xC0D8FF;
        private int water = 0x3F76E4;
        private int waterFog = 0x050533;
        private int sky = 0x78A7FF;
        private @Nullable Integer foliage;
        private @Nullable Integer grass;
        private @Nullable SoundBase ambient;
        private @Nullable BlockBase surface;
        private @Nullable BlockBase subsurface;
        private int depth = 3;
        private final @NotNull List<@NotNull Spawn> spawns = new ArrayList<>();
        private final @NotNull List<@NotNull Placement> placements = new ArrayList<>();

        public @NotNull Builder climate(float temperature, float humidity) {
            this.temperature = temperature;
            this.humidity = humidity;
            return this;
        }

        public @NotNull Builder surface(@NotNull BlockBase surface, @Nullable BlockBase subsurface, int depth) {
            if (depth < 0) {
                throw new IllegalArgumentException("Negative subsurface depth");
            }
            this.surface = surface;
            this.subsurface = subsurface;
            this.depth = depth;
            return this;
        }

        public @NotNull Builder skyColor(int value) {
            this.sky = value;
            return this;
        }

        public @NotNull Builder fogColor(int value) {
            this.fog = value;
            return this;
        }

        public @NotNull Builder waterColor(int value) {
            this.water = value;
            return this;
        }

        public @NotNull Builder waterFogColor(int value) {
            this.waterFog = value;
            return this;
        }

        public @NotNull Builder foliageColor(int value) {
            this.foliage = value;
            return this;
        }

        public @NotNull Builder grassColor(int value) {
            this.grass = value;
            return this;
        }

        public @NotNull Builder ambientSound(@NotNull SoundBase value) {
            this.ambient = value;
            return this;
        }

        public @NotNull Builder spawn(@NotNull Spawn spawn) {
            this.spawns.add(Objects.requireNonNull(spawn, "spawn"));
            return this;
        }

        public @NotNull Builder spawn(@NotNull Location entity, @NotNull Spawn.Category category, int weight, int minCount, int maxCount) {
            return spawn(new Spawn(entity, category, weight, minCount, maxCount));
        }

        public @NotNull Builder spawn(@NotNull EntityBase entity, @NotNull Spawn.Category category, int weight, int minCount, int maxCount) {
            return spawn(new Spawn(entity.location(), category, weight, minCount, maxCount));
        }

        public @NotNull Builder inject(@NotNull Placement placement) {
            this.placements.add(Objects.requireNonNull(placement, "placement"));
            return this;
        }

        public @NotNull SimpleBiome build() {
            return new SimpleBiome(this);
        }

    }

}
