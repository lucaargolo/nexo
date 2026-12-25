package dev.lucaargolo.nexo.feature.world.biome;

import com.terraformersmc.biolith.api.biome.BiomePlacement;
import com.terraformersmc.biolith.api.surface.SurfaceGeneration;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.mixin.world.BiomeAccessor;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MinecraftBiome extends BiomeBase {

    private MinecraftBiome(@NotNull NexoMinecraft nexo, @NotNull Holder<Biome> holder) {
        super(MinecraftRoleType.uncraft(nexo, Type.BIOME, holder));
        MinecraftFeature.BIOME.identifyMinecraft(nexo, this, holder);
    }

    @Override
    public float temperature() {
        return (float) toCelsius(MinecraftFeature.BIOME.convert(this).getBaseTemperature());
    }

    @Override
    public float humidity() {
        return ((BiomeAccessor) (Object) MinecraftFeature.BIOME.convert(this)).nexo$getClimateSettings().downfall();
    }

    @Override
    public int fogColor() {
        return MinecraftFeature.BIOME.convert(this).getFogColor();
    }

    @Override
    public int waterColor() {
        return MinecraftFeature.BIOME.convert(this).getWaterColor();
    }

    @Override
    public int waterFogColor() {
        return MinecraftFeature.BIOME.convert(this).getWaterFogColor();
    }

    @Override
    public int skyColor() {
        return MinecraftFeature.BIOME.convert(this).getSkyColor();
    }

    @Override
    public @Nullable Integer foliageColor() {
        return MinecraftFeature.BIOME.convert(this).getFoliageColor();
    }

    @Override
    public @Nullable Integer grassColor() {
        return MinecraftFeature.BIOME.convert(this).getGrassColor(0, 0);
    }

    @Override
    public @Nullable SoundBase ambientSound() {
        return MinecraftFeature.BIOME.convert(this).getAmbientLoop()
                .map(holder -> MinecraftFeature.SOUND.convert((NexoMinecraft) nexo(), holder.value()))
                .orElse(null);
    }

    @Override
    public @NotNull List<@NotNull Spawn> spawns() {
        MobSpawnSettings settings = MinecraftFeature.BIOME.convert(this).getMobSettings();
        List<Spawn> result = new ArrayList<>();
        for (MobCategory mcCategory : MobCategory.values()) {
            Spawn.Category category = fromMobCategory(mcCategory);
            for (MobSpawnSettings.SpawnerData data : settings.getMobs(mcCategory).unwrap()) {
                ResourceLocation key = BuiltInRegistries.ENTITY_TYPE.getKey(data.type);
                result.add(new Spawn(NexoMinecraft.id(key), category, data.getWeight().asInt(), data.minCount, data.maxCount));
            }
        }
        return List.copyOf(result);
    }

    public static BiomeBase register(NexoMinecraft nexo, BiomeBase biome) {
        ResourceLocation id = NexoMinecraft.rl(biome.location());
        nexo.getRegistryHandler().registerDynamicFeature(Registries.BIOME, id, MinecraftFeature.BIOME.craft(nexo, biome));
        ResourceKey<Biome> key = ResourceKey.create(Registries.BIOME, id);
        Set<ResourceLocation> worlds = new HashSet<>();
        for (Placement placement : biome.placements()) {
            ResourceLocation world = NexoMinecraft.rl(placement.world());
            if (!world.equals(Level.OVERWORLD.location()) && !world.equals(Level.NETHER.location()) && !world.equals(Level.END.location())) {
                throw new IllegalArgumentException("Use a biome provider for custom world " + world);
            }
            worlds.add(world);
            if (placement instanceof Placement.Replace replace) {
                ResourceKey<Biome> target = ResourceKey.create(Registries.BIOME, NexoMinecraft.rl(replace.targetBiome()));
                if (world.equals(Level.OVERWORLD.location())) {
                    BiomePlacement.replaceOverworld(target, key, replace.proportion());
                } else if (world.equals(Level.NETHER.location())) {
                    BiomePlacement.replaceNether(target, key, replace.proportion());
                } else {
                    BiomePlacement.replaceEnd(target, key, replace.proportion());
                }
            } else if (placement instanceof Placement.Climate climate) {
                float noiseTemp = Math.clamp((climate.temperature() - 10.0F) / 25.0F, -1.0F, 1.0F);
                float noiseHumidity = Math.clamp(climate.humidity() * 2.0F - 1.0F, -1.0F, 1.0F);
                float continentalness = Math.clamp(climate.elevation(), -1.0F, 1.0F);
                float erosion = Math.clamp(-climate.ruggedness(), -1.0F, 1.0F);
                float depth = Math.clamp(climate.depth(), 0.0F, 1.0F);
                Climate.ParameterPoint point = Climate.parameters(noiseTemp, noiseHumidity, continentalness, erosion, depth, 0.0F, 0.0F);
                if (world.equals(Level.OVERWORLD.location())) {
                    BiomePlacement.addOverworld(key, point);
                } else if (world.equals(Level.NETHER.location())) {
                    BiomePlacement.addNether(key, point);
                } else {
                    BiomePlacement.addEnd(key, point);
                }
            }
        }
        if (!worlds.isEmpty()) {
            registerSurface(biome, key, worlds);
        }
        return biome;
    }

    public static BiomeBase index(NexoMinecraft nexo, Holder<Biome> holder) {
        return new MinecraftBiome(nexo, holder);
    }

    public static Biome craft(NexoMinecraft nexo, BiomeBase biome) {
        BiomeSpecialEffects.Builder effects = new BiomeSpecialEffects.Builder()
                .fogColor(biome.fogColor())
                .waterColor(biome.waterColor())
                .waterFogColor(biome.waterFogColor())
                .skyColor(biome.skyColor());
        if (biome.foliageColor() != null) {
            effects.foliageColorOverride(biome.foliageColor());
        }
        if (biome.grassColor() != null) {
            effects.grassColorOverride(biome.grassColor());
        }
        if (biome.ambientSound() != null) {
            effects.ambientLoopSound(MinecraftFeature.SOUND.holder(biome.ambientSound()));
        }
        MobSpawnSettings.Builder spawns = new MobSpawnSettings.Builder();
        for (Spawn spawn : biome.spawns()) {
            BuiltInRegistries.ENTITY_TYPE.getOptional(NexoMinecraft.rl(spawn.entity())).ifPresent(entityType -> {
                spawns.addSpawn(toMobCategory(spawn.category()), new MobSpawnSettings.SpawnerData(entityType, spawn.weight(), spawn.minCount(), spawn.maxCount()));
            });
        }
        Precipitation precipitation = biome.precipitation();
        float temperature = (float) toMinecraft(biome.temperature());
        if (precipitation == Precipitation.SNOW) {
            temperature = Math.min(0.14F, temperature);
        }
        return new Biome.BiomeBuilder()
                .hasPrecipitation(precipitation != Precipitation.NONE)
                .temperature(temperature)
                .downfall(biome.humidity())
                .specialEffects(effects.build())
                .mobSpawnSettings(spawns.build())
                .generationSettings(BiomeGenerationSettings.EMPTY)
                .build();
    }

    private static @NotNull MobCategory toMobCategory(@NotNull Spawn.Category category) {
        return switch (category) {
            case CREATURE -> MobCategory.CREATURE;
            case MONSTER -> MobCategory.MONSTER;
            case AMBIENT -> MobCategory.AMBIENT;
            case WATER -> MobCategory.WATER_CREATURE;
            case MISC -> MobCategory.MISC;
        };
    }

    private static @NotNull Spawn.Category fromMobCategory(@NotNull MobCategory category) {
        return switch (category) {
            case CREATURE -> Spawn.Category.CREATURE;
            case MONSTER -> Spawn.Category.MONSTER;
            case AMBIENT -> Spawn.Category.AMBIENT;
            case WATER_CREATURE, WATER_AMBIENT, UNDERGROUND_WATER_CREATURE, AXOLOTLS -> Spawn.Category.WATER;
            case MISC -> Spawn.Category.MISC;
        };
    }

    private static void registerSurface(BiomeBase biome, ResourceKey<Biome> key, Set<ResourceLocation> worlds) {
        List<SurfaceRules.RuleSource> rules = new ArrayList<>();
        if (biome.surface() != null) {
            rules.add(SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, SurfaceRules.state(MinecraftFeature.BLOCK.convert(biome.surface()).defaultBlockState())));
        }
        if (biome.subsurface() != null && biome.surfaceDepth() > 0) {
            rules.add(SurfaceRules.ifTrue(SurfaceRules.stoneDepthCheck(biome.surfaceDepth(), false, CaveSurface.FLOOR), SurfaceRules.state(MinecraftFeature.BLOCK.convert(biome.subsurface()).defaultBlockState())));
        }
        if (rules.isEmpty()) {
            return;
        }
        SurfaceRules.RuleSource rule = SurfaceRules.ifTrue(SurfaceRules.isBiome(key), SurfaceRules.sequence(rules.toArray(SurfaceRules.RuleSource[]::new)));
        if (worlds.contains(Level.OVERWORLD.location())) {
            SurfaceGeneration.addOverworldSurfaceRules(key.location(), rule);
        }
        if (worlds.contains(Level.NETHER.location())) {
            SurfaceGeneration.addNetherSurfaceRules(key.location(), rule);
        }
        if (worlds.contains(Level.END.location())) {
            SurfaceGeneration.addEndSurfaceRules(key.location(), rule);
        }
    }

    private static double toCelsius(double temperature) {
        double x2 = temperature * temperature;
        return 1.02557113 * x2 * x2 - 2.5249755 * x2 * temperature + 0.61120004 * x2 + 28.51377 * temperature - 4.2984804;
    }

    private static double toMinecraft(double celsius) {
        double x = 0.5;
        for (int i = 0; i < 20; i++) {
            double error = toCelsius(x) - celsius;
            if (Math.abs(error) < 0.0001) {
                break;
            }
            double x2 = x * x;
            double slope = 4 * 1.02557113 * x2 * x - 3 * 2.5249755 * x2 + 2 * 0.61120004 * x + 28.51377;
            x -= error / slope;
        }
        return x;
    }

}
