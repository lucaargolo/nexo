package dev.lucaargolo.nexo.feature.world.biome;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeProvider;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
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

    private final @NotNull NexoMinecraft nexo;
    private final WorldBase world;
    private final BiomeProvider provider;
    private final Map<BiomeBase, Holder<Biome>> holders = new IdentityHashMap<>();
    private volatile long seed;
    private ResourceKey<DimensionType> dimensionType;

    public NexoBiomeSource(@NotNull NexoMinecraft nexo, ResourceLocation id, HolderGetter<Biome> lookup) {
        this.nexo = nexo;
        this.dimensionType = ResourceKey.create(Registries.DIMENSION_TYPE, id);
        this.world = MinecraftFeature.WORLD.lookup(NexoMinecraft.id(id));
        if (this.world == null) {
            throw new IllegalStateException("Missing Nexo world " + id);
        }
        BiomeProvider configured = this.world.biomeProvider();
        this.provider = configured != null ? configured : BiomeProvider.fixed(MinecraftFeature.BIOME.index(nexo, lookup.getOrThrow(Biomes.THE_VOID)));
        for (BiomeBase biome : this.provider.possibleBiomes()) {
            this.holders.put(biome, lookup.getOrThrow(ResourceKey.create(Registries.BIOME, NexoMinecraft.rl(biome.location()))));
        }
    }

    public @NotNull NexoMinecraft nexo() {
        return this.nexo;
    }

    public @NotNull WorldBase world() {
        return world;
    }

    @Override
    public @NotNull Holder<Biome> getNoiseBiome(int x, int y, int z, @NotNull Climate.Sampler sampler) {
        return holders.get(biomeAt(x << 2, y << 2, z << 2));
    }

    @Override
    protected @NotNull MapCodec<NexoBiomeSource> codec() {
        return this.nexo.getBuiltinHandler().biomeSourceCodec();
    }

    @Override
    protected @NotNull Stream<Holder<Biome>> collectPossibleBiomes() {
        return holders.values().stream();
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

    public void bindSeed(long seed) {
        this.seed = seed;
    }

    public @NotNull BiomeBase biomeAt(int x, int y, int z) {
        return provider.biomeAt(x, y, z, seed);
    }

    public static @NotNull MapCodec<NexoBiomeSource> codec(@NotNull NexoMinecraft nexo) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                ResourceLocation.CODEC.fieldOf("world").forGetter(source -> NexoMinecraft.rl(source.world.location())),
                RegistryOps.retrieveGetter(Registries.BIOME)
        ).apply(instance, (id, lookup) -> new NexoBiomeSource(nexo, id, lookup)));
    }

}
