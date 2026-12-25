package dev.lucaargolo.nexo.api.feature.world.biome;

import dev.lucaargolo.nexo.api.util.math.Noise;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

public final class BiomeProvider {

    private final @NotNull Set<@NotNull BiomeBase> possibleBiomes;
    private final @NotNull Sampler sampler;

    private BiomeProvider(@NotNull Set<@NotNull BiomeBase> possibleBiomes, @NotNull Sampler sampler) {
        if (possibleBiomes.isEmpty()) {
            throw new IllegalArgumentException("A biome provider must declare at least one biome");
        }
        this.possibleBiomes = Set.copyOf(possibleBiomes);
        this.sampler = sampler;
    }

    public @NotNull Set<@NotNull BiomeBase> possibleBiomes() {
        return possibleBiomes;
    }

    public @NotNull BiomeBase biomeAt(int x, int y, int z, long seed) {
        BiomeBase biome = sampler.sample(x, y, z, seed);
        if (!possibleBiomes.contains(biome)) {
            throw new IllegalStateException("Provider returned undeclared biome " + biome.location());
        }
        return biome;
    }

    public static @NotNull BiomeProvider of(@NotNull Set<@NotNull BiomeBase> biomes, @NotNull Sampler sampler) {
        return new BiomeProvider(biomes, sampler);
    }

    public static @NotNull BiomeProvider fixed(@NotNull BiomeBase biome) {
        return of(Set.of(biome), (x, y, z, seed) -> biome);
    }

    public static @NotNull BiomeProvider noise(@NotNull List<@NotNull BiomeBase> biomes, double scale) {
        if (!(scale > 0) || !Double.isFinite(scale)) {
            throw new IllegalArgumentException("Noise scale must be finite and positive");
        }
        List<BiomeBase> ordered = List.copyOf(biomes);
        return of(Set.copyOf(ordered), new Sampler() {

            private volatile Field field = new Field(0, Noise.simplex(0));

            @Override
            public @NotNull BiomeBase sample(int x, int y, int z, long seed) {
                Field current = field;
                if (current.seed != seed) {
                    current = new Field(seed, Noise.simplex(seed));
                    field = current;
                }
                double value = current.noise.sample(x * scale, z * scale);
                return ordered.get(Math.min(ordered.size() - 1, (int) ((value + 1) * 0.5 * ordered.size())));
            }

        });
    }

    @FunctionalInterface
    public interface Sampler {

        @NotNull BiomeBase sample(int x, int y, int z, long seed);

    }

    private record Field(long seed, @NotNull Noise noise) {

    }

}
