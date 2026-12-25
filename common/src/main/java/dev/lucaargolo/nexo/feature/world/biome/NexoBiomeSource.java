package dev.lucaargolo.nexo.feature.world.biome;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeProvider;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.world.MinecraftWorldGen;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.dimension.DimensionType;
import org.jetbrains.annotations.NotNull;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.stream.Stream;

public final class NexoBiomeSource extends BiomeSource {

    public static final MapCodec<NexoBiomeSource> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ResourceLocation.CODEC.fieldOf("world").forGetter(source -> NexoMinecraft.rl(source.world.location())),
            RegistryOps.retrieveGetter(Registries.BIOME)
    ).apply(instance, NexoBiomeSource::new));

    private final WorldBase world;
    private final BiomeProvider provider;
    private final Map<BiomeBase, Holder<Biome>> holders = new IdentityHashMap<>();
    private volatile long seed;
    private ResourceKey<DimensionType> dimensionType;

    public NexoBiomeSource(ResourceLocation id, HolderGetter<Biome> lookup) {
        this.dimensionType = ResourceKey.create(Registries.DIMENSION_TYPE, id);
        this.world = MinecraftFeature.WORLD.lookup(NexoMinecraft.id(id));
        if (this.world == null) {
            throw new IllegalStateException("Missing Nexo world " + id);
        }
        BiomeProvider configured = this.world.biomeProvider();
        this.provider = configured != null ? configured : BiomeProvider.fixed(MinecraftFeature.BIOME.index(MinecraftWorldGen.nexo(), lookup.getOrThrow(Biomes.THE_VOID)));
        for (BiomeBase biome : this.provider.possibleBiomes()) {
            this.holders.put(biome, lookup.getOrThrow(ResourceKey.create(Registries.BIOME, NexoMinecraft.rl(biome.location()))));
        }
    }

    public ResourceKey<DimensionType> biolith$getDimensionType() {
        return dimensionType;
    }

    public void biolith$setDimensionType(Holder<DimensionType> type) {
        type.unwrapKey().ifPresent(this::biolith$setDimensionType);
    }

    public void biolith$setDimensionType(ResourceKey<DimensionType> type) {
        dimensionType = type;
    }

    public @NotNull WorldBase world() {
        return world;
    }

    public void bindSeed(long seed) {
        this.seed = seed;
    }

    public @NotNull BiomeBase biomeAt(int x, int y, int z) {
        return provider.biomeAt(x, y, z, seed);
    }

    @Override
    protected MapCodec<NexoBiomeSource> codec() {
        return CODEC;
    }

    @Override
    protected Stream<Holder<Biome>> collectPossibleBiomes() {
        return holders.values().stream();
    }

    @Override
    public Holder<Biome> getNoiseBiome(int x, int y, int z, Climate.Sampler sampler) {
        return holders.get(biomeAt(x << 2, y << 2, z << 2));
    }

}
