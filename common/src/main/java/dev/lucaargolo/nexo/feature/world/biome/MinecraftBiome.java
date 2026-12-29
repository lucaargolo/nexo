package dev.lucaargolo.nexo.feature.world.biome;

import com.terraformersmc.biolith.api.biome.BiomePlacement;
import com.terraformersmc.biolith.api.surface.SurfaceGeneration;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.mixin.world.BiomeAccessor;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.Music;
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
import java.util.Objects;
import java.util.Set;

public class MinecraftBiome extends BiomeBase {

    private static final @NotNull Color DEFAULT_FOG_COLOR = Color.ofRgb(0xC0D8FF);
    private static final @NotNull Color DEFAULT_WATER_COLOR = Color.ofRgb(0x3F76E4);
    private static final @NotNull Color DEFAULT_WATER_FOG_COLOR = Color.ofRgb(0x050533);
    private static final @NotNull Color DEFAULT_SKY_COLOR = Color.ofRgb(0x78A7FF);

    private MinecraftBiome(@NotNull NexoMinecraft nexo, @NotNull Holder<Biome> holder) {
        super(MinecraftRoleType.uncraft(nexo, Type.BIOME, holder));
        MinecraftFeature.BIOME.identifyMinecraft(nexo, this, holder);
    }

    private MinecraftBiome(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        super(() -> null);
        MinecraftFeature.BIOME.identify(nexo, this, location, true);
    }

    @Override
    public float temperature() {
        return (float) toCelsius(MinecraftFeature.BIOME.convert(this).getBaseTemperature());
    }

    @Override
    public float humidity() {
        return BiomeAccessor.class.cast(MinecraftFeature.BIOME.convert(this)).nexo$getClimateSettings().downfall();
    }

    @Override
    public @Nullable Key<Key.BiomePrecipitation> precipitation() {
        Biome biome = MinecraftFeature.BIOME.convert(this);
        var precipitations = nexo().minecraft().biomePrecipitations();
        if (!biome.hasPrecipitation()) {
            return precipitations.none();
        }
        return biome.getBaseTemperature() < 0.15F ? precipitations.snow() : precipitations.rain();
    }

    @Override
    public @Nullable Color color(@NotNull Key<Key.BiomeColor> type) {
        Biome biome = MinecraftFeature.BIOME.convert(this);
        var colors = nexo().minecraft().biomeColors();
        if (type.equals(colors.fog())) {
            return Color.ofRgb(biome.getFogColor());
        }
        if (type.equals(colors.water())) {
            return Color.ofRgb(biome.getWaterColor());
        }
        if (type.equals(colors.waterFog())) {
            return Color.ofRgb(biome.getWaterFogColor());
        }
        if (type.equals(colors.sky())) {
            return Color.ofRgb(biome.getSkyColor());
        }
        if (type.equals(colors.foliage())) {
            return Color.ofRgb(biome.getFoliageColor());
        }
        if (type.equals(colors.grass())) {
            return Color.ofRgb(biome.getGrassColor(0, 0));
        }
        return null;
    }

    @Override
    public @Nullable SoundUnit sound(@NotNull Key<Key.BiomeSound> type) {
        Biome biome = MinecraftFeature.BIOME.convert(this);
        var sounds = nexo().minecraft().biomeSounds();
        Holder<SoundEvent> holder = null;
        if (type.equals(sounds.ambient())) {
            holder = biome.getAmbientLoop().orElse(null);
        } else if (type.equals(sounds.mood())) {
            holder = biome.getAmbientMood().map(AmbientMoodSettings::getSoundEvent).orElse(null);
        } else if (type.equals(sounds.additions())) {
            holder = biome.getAmbientAdditions().map(AmbientAdditionsSettings::getSoundEvent).orElse(null);
        } else if (type.equals(sounds.music())) {
            holder = biome.getBackgroundMusic().map(Music::getEvent).orElse(null);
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
            Key<Key.SpawnCategory> category = fromMobCategory(nexo(), mcCategory);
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

    /**
     * Returns an existing biome or creates and indexes a lazy reference for dynamic-registry lookup.
     * Does not validate against the biome registry (which is only loaded per-world), so callers must
     * only pass locations known to exist on the running Minecraft version.
     */
    public static @NotNull BiomeBase reference(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        BiomeBase existing = MinecraftFeature.BIOME.lookup(location);
        if (existing != null) {
            return existing;
        }
        return MinecraftFeature.BIOME.index(new MinecraftBiome(nexo, location));
    }

    public static Biome craft(NexoMinecraft nexo, BiomeBase biome) {
        var colors = nexo.minecraft().biomeColors();
        var sounds = nexo.minecraft().biomeSounds();
        var precipitations = nexo.minecraft().biomePrecipitations();
        Color fog = biome.color(Objects.requireNonNull(colors.fog()));
        Color water = biome.color(Objects.requireNonNull(colors.water()));
        Color waterFog = biome.color(Objects.requireNonNull(colors.waterFog()));
        Color sky = biome.color(Objects.requireNonNull(colors.sky()));
        BiomeSpecialEffects.Builder effects = new BiomeSpecialEffects.Builder()
                .fogColor((fog != null ? fog : DEFAULT_FOG_COLOR).rgb())
                .waterColor((water != null ? water : DEFAULT_WATER_COLOR).rgb())
                .waterFogColor((waterFog != null ? waterFog : DEFAULT_WATER_FOG_COLOR).rgb())
                .skyColor((sky != null ? sky : DEFAULT_SKY_COLOR).rgb());
        Color foliage = biome.color(Objects.requireNonNull(colors.foliage()));
        if (foliage != null) {
            effects.foliageColorOverride(foliage.rgb());
        }
        Color grass = biome.color(Objects.requireNonNull(colors.grass()));
        if (grass != null) {
            effects.grassColorOverride(grass.rgb());
        }
        SoundUnit ambient = biome.sound(Objects.requireNonNull(sounds.ambient()));
        if (ambient != null) {
            effects.ambientLoopSound(MinecraftFeature.SOUND.holder(ambient.feature()));
        }
        SoundUnit mood = biome.sound(Objects.requireNonNull(sounds.mood()));
        if (mood != null) {
            effects.ambientMoodSound(new AmbientMoodSettings(MinecraftFeature.SOUND.holder(mood.feature()), 6000, 8, 2.0));
        }
        SoundUnit additions = biome.sound(Objects.requireNonNull(sounds.additions()));
        if (additions != null) {
            effects.ambientAdditionsSound(new AmbientAdditionsSettings(MinecraftFeature.SOUND.holder(additions.feature()), 0.0111));
        }
        SoundUnit music = biome.sound(Objects.requireNonNull(sounds.music()));
        if (music != null) {
            effects.backgroundMusic(Musics.createGameMusic(MinecraftFeature.SOUND.holder(music.feature())));
        }
        MobSpawnSettings.Builder spawns = new MobSpawnSettings.Builder();
        for (Spawn spawn : biome.spawns()) {
            BuiltInRegistries.ENTITY_TYPE.getOptional(NexoMinecraft.rl(spawn.entity())).ifPresent(entityType ->
                    spawns.addSpawn(toMobCategory(spawn.category()), new MobSpawnSettings.SpawnerData(entityType, spawn.weight(), spawn.minCount(), spawn.maxCount()))
            );
        }
        Key<Key.BiomePrecipitation> precipitation = biome.precipitation();
        if (precipitation == null) {
            if (biome.humidity() <= 0.0F) {
                precipitation = Objects.requireNonNull(precipitations.none());
            } else {
                precipitation = Objects.requireNonNull(biome.temperature() < 0.0F ? precipitations.snow() : precipitations.rain());
            }
        }
        float temperature = (float) toMinecraft(biome.temperature());
        if (precipitation.equals(precipitations.snow())) {
            temperature = Math.min(0.14F, temperature);
        }
        return new Biome.BiomeBuilder()
                .hasPrecipitation(!precipitation.equals(precipitations.none()))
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

    private static @NotNull Key<Key.SpawnCategory> fromMobCategory(@NotNull Nexo nexo, @NotNull MobCategory category) {
        var categories = nexo.minecraft().spawnCategories();
        return Objects.requireNonNull(switch (category) {
            case MONSTER -> categories.monster();
            case CREATURE -> categories.creature();
            case AMBIENT -> categories.ambient();
            case AXOLOTLS -> categories.axolotls();
            case UNDERGROUND_WATER_CREATURE -> categories.undergroundWaterCreature();
            case WATER_CREATURE -> categories.waterCreature();
            case WATER_AMBIENT -> categories.waterAmbient();
            case MISC -> categories.misc();
        });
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
