package dev.lucaargolo.nexo.feature.world.biome;

import com.terraformersmc.biolith.api.biome.BiomePlacement;
import com.terraformersmc.biolith.api.surface.SurfaceGeneration;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.sound.MinecraftSound;
import dev.lucaargolo.nexo.mixin.world.BiomeAccessor;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.AmbientAdditionsSettings;
import net.minecraft.world.level.biome.AmbientMoodSettings;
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

    private static final int DEFAULT_FOG_COLOR = 0xC0D8FF;
    private static final int DEFAULT_WATER_COLOR = 0x3F76E4;
    private static final int DEFAULT_WATER_FOG_COLOR = 0x050533;
    private static final int DEFAULT_SKY_COLOR = 0x78A7FF;

    //TODO: Replace these with proper api provided keys when those are available
    private static final @NotNull Key<Key.BiomeColor> FOG_COLOR = Key.create("minecraft", "fog");
    private static final @NotNull Key<Key.BiomeColor> WATER_COLOR = Key.create("minecraft", "water");
    private static final @NotNull Key<Key.BiomeColor> WATER_FOG_COLOR = Key.create("minecraft", "water_fog");
    private static final @NotNull Key<Key.BiomeColor> SKY_COLOR = Key.create("minecraft", "sky");
    private static final @NotNull Key<Key.BiomeColor> FOLIAGE_COLOR = Key.create("minecraft", "foliage");
    private static final @NotNull Key<Key.BiomeColor> GRASS_COLOR = Key.create("minecraft", "grass");

    private static final @NotNull Key<Key.BiomePrecipitation> PRECIPITATION_NONE = Key.create("minecraft", "none");
    private static final @NotNull Key<Key.BiomePrecipitation> PRECIPITATION_RAIN = Key.create("minecraft", "rain");
    private static final @NotNull Key<Key.BiomePrecipitation> PRECIPITATION_SNOW = Key.create("minecraft", "snow");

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
    public @Nullable Key<Key.BiomePrecipitation> precipitation() {
        Biome biome = MinecraftFeature.BIOME.convert(this);
        if (!biome.hasPrecipitation()) {
            return PRECIPITATION_NONE;
        }
        return biome.getBaseTemperature() < 0.15F ? PRECIPITATION_SNOW : PRECIPITATION_RAIN;
    }

    @Override
    public @Nullable Integer color(@NotNull Key<Key.BiomeColor> type) {
        Biome biome = MinecraftFeature.BIOME.convert(this);
        if (type.equals(FOG_COLOR)) {
            return biome.getFogColor();
        }
        if (type.equals(WATER_COLOR)) {
            return biome.getWaterColor();
        }
        if (type.equals(WATER_FOG_COLOR)) {
            return biome.getWaterFogColor();
        }
        if (type.equals(SKY_COLOR)) {
            return biome.getSkyColor();
        }
        if (type.equals(FOLIAGE_COLOR)) {
            return biome.getFoliageColor();
        }
        if (type.equals(GRASS_COLOR)) {
            return biome.getGrassColor(0, 0);
        }
        return null;
    }

    @Override
    public @Nullable SoundUnit sound(@NotNull Key<Key.BiomeSound> type) {
        Biome biome = MinecraftFeature.BIOME.convert(this);
        Holder<SoundEvent> holder = null;
        if (type.equals(MinecraftSound.BIOME_AMBIENT)) {
            holder = biome.getAmbientLoop().orElse(null);
        } else if (type.equals(MinecraftSound.BIOME_MOOD)) {
            holder = biome.getAmbientMood().map(mood -> mood.getSoundEvent()).orElse(null);
        } else if (type.equals(MinecraftSound.BIOME_ADDITIONS)) {
            holder = biome.getAmbientAdditions().map(additions -> additions.getSoundEvent()).orElse(null);
        } else if (type.equals(MinecraftSound.BIOME_MUSIC)) {
            holder = biome.getBackgroundMusic().map(music -> music.getEvent()).orElse(null);
        }
        if (holder == null) {
            return null;
        }
        SoundBase sound = MinecraftFeature.SOUND.convert((NexoMinecraft) nexo(), holder.value());
        return nexo().unit(sound);
    }

    @Override
    public @NotNull List<@NotNull Spawn> spawns() {
        MobSpawnSettings settings = MinecraftFeature.BIOME.convert(this).getMobSettings();
        List<Spawn> result = new ArrayList<>();
        for (MobCategory mcCategory : MobCategory.values()) {
            Key<Key.SpawnCategory> category = fromMobCategory(mcCategory);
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
        Integer fog = biome.color(FOG_COLOR);
        Integer water = biome.color(WATER_COLOR);
        Integer waterFog = biome.color(WATER_FOG_COLOR);
        Integer sky = biome.color(SKY_COLOR);
        BiomeSpecialEffects.Builder effects = new BiomeSpecialEffects.Builder()
                .fogColor(fog != null ? fog : DEFAULT_FOG_COLOR)
                .waterColor(water != null ? water : DEFAULT_WATER_COLOR)
                .waterFogColor(waterFog != null ? waterFog : DEFAULT_WATER_FOG_COLOR)
                .skyColor(sky != null ? sky : DEFAULT_SKY_COLOR);
        Integer foliage = biome.color(FOLIAGE_COLOR);
        if (foliage != null) {
            effects.foliageColorOverride(foliage);
        }
        Integer grass = biome.color(GRASS_COLOR);
        if (grass != null) {
            effects.grassColorOverride(grass);
        }
        SoundUnit ambient = biome.sound(MinecraftSound.BIOME_AMBIENT);
        if (ambient != null) {
            effects.ambientLoopSound(MinecraftFeature.SOUND.holder(ambient.feature()));
        }
        SoundUnit mood = biome.sound(MinecraftSound.BIOME_MOOD);
        if (mood != null) {
            effects.ambientMoodSound(new AmbientMoodSettings(MinecraftFeature.SOUND.holder(mood.feature()), 6000, 8, 2.0));
        }
        SoundUnit additions = biome.sound(MinecraftSound.BIOME_ADDITIONS);
        if (additions != null) {
            effects.ambientAdditionsSound(new AmbientAdditionsSettings(MinecraftFeature.SOUND.holder(additions.feature()), 0.0111));
        }
        SoundUnit music = biome.sound(MinecraftSound.BIOME_MUSIC);
        if (music != null) {
            effects.backgroundMusic(Musics.createGameMusic(MinecraftFeature.SOUND.holder(music.feature())));
        }
        MobSpawnSettings.Builder spawns = new MobSpawnSettings.Builder();
        for (Spawn spawn : biome.spawns()) {
            BuiltInRegistries.ENTITY_TYPE.getOptional(NexoMinecraft.rl(spawn.entity())).ifPresent(entityType -> {
                spawns.addSpawn(toMobCategory(spawn.category()), new MobSpawnSettings.SpawnerData(entityType, spawn.weight(), spawn.minCount(), spawn.maxCount()));
            });
        }
        Key<Key.BiomePrecipitation> precipitation = biome.precipitation();
        if (precipitation == null) {
            if (biome.humidity() <= 0.0F) {
                precipitation = PRECIPITATION_NONE;
            } else {
                precipitation = biome.temperature() < 0.0F ? PRECIPITATION_SNOW : PRECIPITATION_RAIN;
            }
        }
        float temperature = (float) toMinecraft(biome.temperature());
        if (precipitation.equals(PRECIPITATION_SNOW)) {
            temperature = Math.min(0.14F, temperature);
        }
        return new Biome.BiomeBuilder()
                .hasPrecipitation(!precipitation.equals(PRECIPITATION_NONE))
                .temperature(temperature)
                .downfall(biome.humidity())
                .specialEffects(effects.build())
                .mobSpawnSettings(spawns.build())
                .generationSettings(BiomeGenerationSettings.EMPTY)
                .build();
    }

    private static @NotNull MobCategory toMobCategory(@NotNull Key<Key.SpawnCategory> category) {
        if (category.namespace().equals("minecraft")) {
            for (MobCategory mcCategory : MobCategory.values()) {
                if (mcCategory.getName().equals(category.path())) {
                    return mcCategory;
                }
            }
        }
        return MobCategory.MISC;
    }

    private static @NotNull Key<Key.SpawnCategory> fromMobCategory(@NotNull MobCategory category) {
        return Key.create("minecraft", category.getName());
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
