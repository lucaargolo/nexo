package dev.lucaargolo.nexo.api.feature.world.biome;

import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class SimpleBiome extends BiomeBase {

    private final float temperature;
    private final float humidity;
    private final @Nullable Key<Key.BiomePrecipitation> precipitation;
    private final @NotNull Map<@NotNull Key<Key.BiomeColor>, @NotNull Color> colors;
    private final @NotNull Map<@NotNull Key<Key.BiomeSound>, @NotNull SoundUnit> sounds;
    private final @Nullable Identity<? extends BlockBase> surface;
    private final @Nullable Identity<? extends BlockBase> subsurface;
    private final int depth;
    private final @NotNull List<@NotNull Spawn> spawns;
    private final @NotNull List<@NotNull Placement> placements;

    private SimpleBiome(@NotNull Identity<?> identity, @NotNull Builder builder) {
        super(identity);
        this.temperature = builder.temperature;
        this.humidity = builder.humidity;
        this.precipitation = builder.precipitation;
        this.colors = Map.copyOf(builder.colors);
        this.sounds = Map.copyOf(builder.sounds);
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
    public @Nullable Key<Key.BiomePrecipitation> precipitation() {
        return precipitation;
    }

    @Override
    public @Nullable BlockBase surface() {
        return surface != null ? surface.orElse(null) : null;
    }

    @Override
    public @Nullable BlockBase subsurface() {
        return subsurface != null ? subsurface.orElse(null) : null;
    }

    @Override
    public @NotNull List<@NotNull Spawn> spawns() {
        return spawns;
    }

    @Override
    public @NotNull List<@NotNull Placement> placements() {
        return placements;
    }

    @Override
    public @Nullable Color color(@NotNull Key<Key.BiomeColor> type) {
        return colors.get(type);
    }

    @Override
    public @Nullable SoundUnit sound(@NotNull Key<Key.BiomeSound> type) {
        return sounds.get(type);
    }

    @Override
    public int surfaceDepth() {
        return depth;
    }

    public static @NotNull Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private float temperature = 10.0F;
        private float humidity = 0.5F;
        private @Nullable Key<Key.BiomePrecipitation> precipitation;
        private final @NotNull Map<@NotNull Key<Key.BiomeColor>, @NotNull Color> colors = new LinkedHashMap<>();
        private final @NotNull Map<@NotNull Key<Key.BiomeSound>, @NotNull SoundUnit> sounds = new LinkedHashMap<>();
        private @Nullable Identity<? extends BlockBase> surface;
        private @Nullable Identity<? extends BlockBase> subsurface;
        private int depth = 3;
        private final @NotNull List<@NotNull Spawn> spawns = new ArrayList<>();
        private final @NotNull List<@NotNull Placement> placements = new ArrayList<>();

        public @NotNull Builder precipitation(@Nullable Key<Key.BiomePrecipitation> value) {
            this.precipitation = value;
            return this;
        }

        public @NotNull Builder climate(float temperature, float humidity) {
            this.temperature = temperature;
            this.humidity = humidity;
            return this;
        }

        public @NotNull Builder surface(@NotNull Identity<? extends BlockBase> surface, @Nullable Identity<? extends BlockBase> subsurface, int depth) {
            if (depth < 0) {
                throw new IllegalArgumentException("Negative subsurface depth");
            }
            this.surface = surface;
            this.subsurface = subsurface;
            this.depth = depth;
            return this;
        }

        public @NotNull Builder color(@NotNull Key<Key.BiomeColor> type, @NotNull Color value) {
            this.colors.put(Objects.requireNonNull(type, "type"), Objects.requireNonNull(value, "value"));
            return this;
        }

        public @NotNull Builder sound(@NotNull Key<Key.BiomeSound> type, @NotNull SoundUnit value) {
            this.sounds.put(Objects.requireNonNull(type, "type"), Objects.requireNonNull(value, "value"));
            return this;
        }

        public @NotNull Builder spawn(@NotNull Spawn spawn) {
            this.spawns.add(Objects.requireNonNull(spawn, "spawn"));
            return this;
        }

        public @NotNull Builder spawn(@NotNull Location entity, @NotNull Key<Key.SpawnCategory> category, int weight, int minCount, int maxCount) {
            return spawn(new Spawn(entity, category, weight, minCount, maxCount));
        }

        public @NotNull Builder spawn(
                @NotNull Identity<? extends EntityBase> entity,
                @NotNull Key<Key.SpawnCategory> category,
                int weight,
                int minCount,
                int maxCount
        ) {
            return spawn(new Spawn(entity.location(), category, weight, minCount, maxCount));
        }

        public @NotNull Builder inject(@NotNull Placement placement) {
            this.placements.add(Objects.requireNonNull(placement, "placement"));
            return this;
        }

        public @NotNull SimpleBiome build(@NotNull Identity<?> identity) {
            return new SimpleBiome(identity, this);
        }

    }

}
