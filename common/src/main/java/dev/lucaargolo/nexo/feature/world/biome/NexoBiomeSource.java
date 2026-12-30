package dev.lucaargolo.nexo.feature.world.biome;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeProvider;
import dev.lucaargolo.nexo.api.util.Location;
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

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Stream;

public final class NexoBiomeSource extends BiomeSource {

    private final @NotNull NexoMinecraft nexo;
    private final WorldBase world;
    private final BiomeProvider provider;
    private final Map<Location, Holder<Biome>> holders = new LinkedHashMap<>();
    private final BiomeBase fallbackBiome;
    private volatile long seed;
    private ResourceKey<DimensionType> dimensionType;

    public NexoBiomeSource(@NotNull NexoMinecraft nexo, ResourceLocation id, HolderGetter<Biome> lookup) {
        this.nexo = nexo;
        this.dimensionType = ResourceKey.create(Registries.DIMENSION_TYPE, id);
        Location location = NexoMinecraft.id(id);
        WorldBase resolved = MinecraftFeature.WORLD.lookup(location);
        this.world = resolved != null ? resolved : MinecraftFeature.WORLD.registered(location);
        if (this.world == null) {
            throw new IllegalStateException("Missing Nexo world " + id);
        }
        Holder<Biome> voidHolder = lookup.getOrThrow(Biomes.THE_VOID);
        BiomeBase voidBiome = MinecraftFeature.BIOME.index(nexo, voidHolder);
        BiomeProvider configured = this.world.biomeProvider();
        this.provider = configured != null ? configured : BiomeProvider.fixed(voidBiome.identity());
        BiomeBase firstBound = null;
        for (Feature.Identity<? extends BiomeBase> biome : this.provider.possibleBiomes()) {
            ResourceKey<Biome> key = ResourceKey.create(Registries.BIOME, NexoMinecraft.rl(biome.location()));
            Holder.Reference<Biome> holder = lookup.get(key).orElse(null);
            if (holder != null) {
                this.holders.put(biome.location(), holder);
                if (firstBound == null) {
                    firstBound = biome.orElse(null);
                }
            } else {
                NexoMinecraft.LOGGER.warn("Skipping unbound biome {} in world {}", biome.location(), id);
            }
        }
        if (this.holders.isEmpty()) {
            this.holders.put(voidBiome.location(), voidHolder);
        }
        this.fallbackBiome = firstBound != null ? firstBound : voidBiome;
    }

    public @NotNull NexoMinecraft nexo() {
        return this.nexo;
    }

    public @NotNull WorldBase world() {
        return world;
    }

    @Override
    public @NotNull Holder<Biome> getNoiseBiome(int x, int y, int z, @NotNull Climate.Sampler sampler) {
        Holder<Biome> holder = holders.get(biomeAt(x << 2, y << 2, z << 2).location());
        return holder != null ? holder : holders.values().iterator().next();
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
        BiomeBase biome = provider.biomeAt(x, y, z, seed);
        return biome != null ? biome : fallbackBiome;
    }

    public static @NotNull MapCodec<NexoBiomeSource> codec(@NotNull NexoMinecraft nexo) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                ResourceLocation.CODEC.fieldOf("world").forGetter(source -> NexoMinecraft.rl(source.world.location())),
                RegistryOps.retrieveGetter(Registries.BIOME)
        ).apply(instance, (id, lookup) -> new NexoBiomeSource(nexo, id, lookup)));
    }

}
