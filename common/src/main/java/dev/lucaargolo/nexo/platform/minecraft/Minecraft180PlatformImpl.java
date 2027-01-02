package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft180PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft180Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Minecraft172Platform.Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft172Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Minecraft100Platform.BlockTags blockTags;
    private @Nullable Minecraft100Platform.ItemTags itemTags;
    private @Nullable Minecraft100Platform.FluidTags fluidTags;
    private @Nullable Minecraft100Platform.EntityTags entityTags;
    private @Nullable Minecraft100Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft100Platform.BlockShapes blockShapes;
    private @Nullable Minecraft100Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft100Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft100Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft172Platform.SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable Minecraft172Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft142Platform.SpawnCategories spawnCategories;
    private @Nullable RenderLayers renderLayers;
    private @Nullable ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft172Platform.Colors colors;

    public Minecraft180PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.8";
    }

    @Override
    public int dataVersion() {
        return 100;
    }

    @Override
    public int assetVersion() {
        return 1;
    }

    @Override
    public @NotNull Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Items items() {
        if (this.items == null) {
            this.items = new ItemsImpl(this.nexo);
        }
        return this.items;
    }

    @Override
    public @NotNull Minecraft100Platform.Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new Minecraft100PlatformImpl.FluidsImpl(this.nexo);
        }
        return this.fluids;
    }

    @Override
    public @NotNull Minecraft131Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft131PlatformImpl.ItemCategoriesImpl(this.nexo);
        }
        return this.itemCategories;
    }

    @Override
    public @NotNull Entities entities() {
        if (this.entities == null) {
            this.entities = new EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Particles particles() {
        if (this.particles == null) {
            this.particles = new ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Loots loots() {
        if (this.loots == null) {
            this.loots = new LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft172Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft172PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Structures structures() {
        if (this.structures == null) {
            this.structures = new StructuresImpl(this.nexo);
        }
        return this.structures;
    }

    @Override
    public @NotNull Minecraft100Platform.Worlds worlds() {
        if (this.worlds == null) {
            this.worlds = new Minecraft100PlatformImpl.WorldsImpl(this.nexo);
        }
        return this.worlds;
    }

    @Override
    public @NotNull Commands commands() {
        if (this.commands == null) {
            this.commands = new CommandsImpl(this.nexo);
        }
        return this.commands;
    }

    @Override
    public @NotNull Minecraft100Platform.Data data() {
        if (this.data == null) {
            this.data = new Minecraft100PlatformImpl.DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Minecraft172Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft172PlatformImpl.AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Minecraft100Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft100PlatformImpl.PropertiesImpl(this.nexo);
        }
        return this.properties;
    }

    @Override
    public @NotNull Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new ShadersImpl(this.nexo);
        }
        return this.shaders;
    }

    @Override
    public @NotNull Images images() {
        if (this.images == null) {
            this.images = new ImagesImpl(this.nexo);
        }
        return this.images;
    }

    @Override
    public @NotNull Models models() {
        if (this.models == null) {
            this.models = new ModelsImpl(this.nexo);
        }
        return this.models;
    }

    @Override
    public @NotNull Minecraft110Platform.Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new Minecraft110PlatformImpl.FontsImpl(this.nexo);
        }
        return this.fonts;
    }

    @Override
    public @NotNull Languages languages() {
        if (this.languages == null) {
            this.languages = new LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockTags blockTags() {
        if (this.blockTags == null) {
            this.blockTags = new Minecraft100PlatformImpl.BlockTagsImpl();
        }
        return this.blockTags;
    }

    @Override
    public @NotNull Minecraft100Platform.ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new Minecraft100PlatformImpl.ItemTagsImpl();
        }
        return this.itemTags;
    }

    @Override
    public @NotNull Minecraft100Platform.FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new Minecraft100PlatformImpl.FluidTagsImpl();
        }
        return this.fluidTags;
    }

    @Override
    public @NotNull Minecraft100Platform.EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new Minecraft100PlatformImpl.EntityTagsImpl();
        }
        return this.entityTags;
    }

    @Override
    public @NotNull Minecraft100Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft100PlatformImpl.RecipeTagsImpl();
        }
        return this.recipeTags;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft100PlatformImpl.BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft100Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft100PlatformImpl.StructureTagsImpl();
        }
        return this.structureTags;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new Minecraft100PlatformImpl.BlockShapesImpl(this.nexo);
        }
        return this.blockShapes;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new Minecraft100PlatformImpl.BlockSoundsImpl(this.nexo);
        }
        return this.blockSounds;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockColors blockColors() {
        if (this.blockColors == null) {
            this.blockColors = new Minecraft100PlatformImpl.BlockColorsImpl(this.nexo);
        }
        return this.blockColors;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new Minecraft100PlatformImpl.BlockMobilitiesImpl(this.nexo);
        }
        return this.blockMobilities;
    }

    @Override
    public @NotNull Minecraft100Platform.ItemRarities itemRarities() {
        if (this.itemRarities == null) {
            this.itemRarities = new Minecraft100PlatformImpl.ItemRaritiesImpl(this.nexo);
        }
        return this.itemRarities;
    }

    @Override
    public @NotNull Minecraft100Platform.FluidSounds fluidSounds() {
        if (this.fluidSounds == null) {
            this.fluidSounds = new Minecraft100PlatformImpl.FluidSoundsImpl(this.nexo);
        }
        return this.fluidSounds;
    }

    @Override
    public @NotNull Minecraft172Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft172PlatformImpl.SoundChannelsImpl(this.nexo);
        }
        return this.soundChannels;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft100PlatformImpl.BiomeColorsImpl(this.nexo);
        }
        return this.biomeColors;
    }

    @Override
    public @NotNull Minecraft172Platform.BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new Minecraft172PlatformImpl.BiomeSoundsImpl(this.nexo);
        }
        return this.biomeSounds;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations() {
        if (this.biomePrecipitations == null) {
            this.biomePrecipitations = new Minecraft100PlatformImpl.BiomePrecipitationsImpl(this.nexo);
        }
        return this.biomePrecipitations;
    }

    @Override
    public @NotNull Minecraft142Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft142PlatformImpl.SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new RenderLayersImpl(this.nexo);
        }
        return this.renderLayers;
    }

    @Override
    public @NotNull ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new ModelTransformsImpl(this.nexo);
        }
        return this.modelTransforms;
    }

    @Override
    public @NotNull Minecraft100Platform.ModelLights modelLights() {
        if (this.modelLights == null) {
            this.modelLights = new Minecraft100PlatformImpl.ModelLightsImpl(this.nexo);
        }
        return this.modelLights;
    }

    @Override
    public @NotNull Minecraft100Platform.LightLayers lightLayers() {
        if (this.lightLayers == null) {
            this.lightLayers = new Minecraft100PlatformImpl.LightLayersImpl(this.nexo);
        }
        return this.lightLayers;
    }

    @Override
    public @NotNull Minecraft150Platform.Signals signals() {
        if (this.signals == null) {
            this.signals = new Minecraft150PlatformImpl.SignalsImpl(this.nexo);
        }
        return this.signals;
    }

    @Override
    public @NotNull Minecraft172Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft172PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(431, Minecraft180PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(622, Minecraft180PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(102, Minecraft180PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(481, Minecraft180PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(62, Minecraft180PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(404, Minecraft180PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(72, Minecraft180PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(89, Minecraft172PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(8, Minecraft180PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(52, Minecraft180PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(7, Minecraft172PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyBlocksMap(map);
        removeAll(map, "large_flowers", "wood_planks");
        putSame(map,
                "acacia_door", "acacia_fence", "acacia_fence_gate", "andesite", "barrier", "birch_door", "birch_fence", "birch_fence_gate",
                "chiseled_red_sandstone", "coarse_dirt", "cut_red_sandstone", "dark_oak_door", "dark_oak_fence", "dark_oak_fence_gate", "dark_prismarine", "diorite",
                "granite", "iron_trapdoor", "jungle_door", "jungle_fence", "jungle_fence_gate", "polished_andesite", "polished_diorite", "polished_granite",
                "prismarine", "prismarine_bricks", "red_sandstone", "red_sandstone_slab", "red_sandstone_stairs", "sea_lantern", "smooth_red_sandstone", "spruce_door",
                "spruce_fence", "spruce_fence_gate", "wet_sponge", "white_banner", "white_wall_banner"
        );
        map.put("daylight_detector_inverted", "daylight_detector");
        map.put("double_plant", "sunflower");
        map.put("double_stone_slab2", "red_sandstone_slab");
        map.put("planks", "oak_planks");
        map.put("standing_banner", "white_banner");
        map.put("stone_slab2", "red_sandstone_slab");
        map.put("wall_banner", "white_wall_banner");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyItemsMap(map);
        putSame(map,
                "acacia_door", "acacia_fence", "acacia_fence_gate", "andesite", "armor_stand", "barrier", "birch_door", "birch_fence",
                "birch_fence_gate", "black_banner", "blue_banner", "brown_banner", "chiseled_red_sandstone", "coarse_dirt", "cooked_mutton", "cooked_rabbit",
                "cut_red_sandstone", "cyan_banner", "dark_oak_door", "dark_oak_fence", "dark_oak_fence_gate", "dark_prismarine", "diorite", "endermite_spawn_egg",
                "granite", "gray_banner", "green_banner", "guardian_spawn_egg", "iron_trapdoor", "jungle_door", "jungle_fence", "jungle_fence_gate",
                "light_blue_banner", "light_gray_banner", "lime_banner", "magenta_banner", "mutton", "orange_banner", "pink_banner", "polished_andesite",
                "polished_diorite", "polished_granite", "prismarine", "prismarine_bricks", "prismarine_crystals", "prismarine_shard", "purple_banner", "rabbit",
                "rabbit_foot", "rabbit_hide", "rabbit_spawn_egg", "rabbit_stew", "red_banner", "red_sandstone", "red_sandstone_slab", "red_sandstone_stairs",
                "sea_lantern", "slime_block", "spruce_door", "spruce_fence", "spruce_fence_gate", "wet_sponge", "white_banner", "yellow_banner"
        );
        map.put("banner", "black_banner");
        map.put("slime", "slime_block");
        map.put("stone_slab2", "red_sandstone_slab");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyEntitiesMap(map);
        removeAll(map, "Fishing Float", "fishing_bobber");
        putSame(map, "armor_stand", "endermite", "firework_rocket", "guardian", "leash_knot", "rabbit");
        map.put("ArmorStand", "armor_stand");
        map.put("Endermite", "endermite");
        map.put("FireworksRocketEntity", "firework_rocket");
        map.put("Guardian", "guardian");
        map.put("LeashKnot", "leash_knot");
        map.put("Rabbit", "rabbit");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applySoundsMap(map);
        putSame(map,
                "entity.elder_guardian.ambient", "entity.elder_guardian.curse", "entity.elder_guardian.death", "entity.elder_guardian.hurt", "entity.guardian.ambient", "entity.guardian.ambient_land", "entity.guardian.attack", "entity.guardian.death",
                "entity.guardian.death_land", "entity.guardian.flop", "entity.guardian.hurt", "entity.guardian.hurt_land", "entity.rabbit.ambient", "entity.rabbit.death", "entity.rabbit.hurt", "entity.rabbit.jump",
                "item.firecharge.use"
        );
        map.put("item.fireCharge.use", "item.firecharge.use");
        map.put("mob.guardian.attack", "entity.guardian.attack");
        map.put("mob.guardian.curse", "entity.elder_guardian.curse");
        map.put("mob.guardian.death", "entity.guardian.death");
        map.put("mob.guardian.elder.death", "entity.elder_guardian.death");
        map.put("mob.guardian.elder.hit", "entity.elder_guardian.hurt");
        map.put("mob.guardian.elder.idle", "entity.elder_guardian.ambient");
        map.put("mob.guardian.flop", "entity.guardian.flop");
        map.put("mob.guardian.hit", "entity.guardian.hurt");
        map.put("mob.guardian.idle", "entity.guardian.ambient");
        map.put("mob.guardian.land.death", "entity.guardian.death_land");
        map.put("mob.guardian.land.hit", "entity.guardian.hurt_land");
        map.put("mob.guardian.land.idle", "entity.guardian.ambient_land");
        map.put("mob.rabbit.death", "entity.rabbit.death");
        map.put("mob.rabbit.hop", "entity.rabbit.jump");
        map.put("mob.rabbit.hurt", "entity.rabbit.hurt");
        map.put("mob.rabbit.idle", "entity.rabbit.ambient");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyParticlesMap(map);
        putSame(map, "elder_guardian", "rain");
        map.put("droplet", "rain");
        map.put("mobappearance", "elder_guardian");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/acacia_door", "blocks/acacia_fence", "blocks/acacia_fence_gate", "blocks/andesite", "blocks/birch_door", "blocks/birch_fence", "blocks/birch_fence_gate", "blocks/chiseled_red_sandstone",
                "blocks/coarse_dirt", "blocks/cut_red_sandstone", "blocks/dark_oak_door", "blocks/dark_oak_fence", "blocks/dark_oak_fence_gate", "blocks/dark_prismarine", "blocks/diorite", "blocks/granite",
                "blocks/iron_trapdoor", "blocks/jungle_door", "blocks/jungle_fence", "blocks/jungle_fence_gate", "blocks/polished_andesite", "blocks/polished_diorite", "blocks/polished_granite", "blocks/prismarine",
                "blocks/prismarine_bricks", "blocks/red_sandstone", "blocks/red_sandstone_slab", "blocks/red_sandstone_stairs", "blocks/sea_lantern", "blocks/smooth_red_sandstone", "blocks/spruce_door", "blocks/spruce_fence",
                "blocks/spruce_fence_gate", "blocks/wet_sponge", "blocks/white_banner", "entities/armor_stand", "entities/endermite", "entities/guardian", "entities/rabbit"
        );
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyBiomesMap(map);
        putSame(map, "eroded_badlands", "flower_forest", "ice_spikes", "old_growth_birch_forest", "old_growth_spruce_taiga", "sunflower_plains", "windswept_gravelly_hills", "windswept_savanna");
        map.put("dark_forest_hills", "dark_forest");
        map.put("desert_lakes", "desert");
        map.put("giant_spruce_taiga", "old_growth_spruce_taiga");
        map.put("giant_spruce_taiga_hills", "old_growth_spruce_taiga");
        map.put("gravelly_mountains", "windswept_gravelly_hills");
        map.put("modified_badlands_plateau", "badlands");
        map.put("modified_gravelly_mountains", "windswept_gravelly_hills");
        map.put("modified_jungle", "jungle");
        map.put("modified_jungle_edge", "sparse_jungle");
        map.put("modified_wooded_badlands_plateau", "wooded_badlands");
        map.put("shattered_savanna", "windswept_savanna");
        map.put("shattered_savanna_plateau", "windswept_savanna");
        map.put("snowy_taiga_mountains", "snowy_taiga");
        map.put("swamp_hills", "swamp");
        map.put("taiga_mountains", "taiga");
        map.put("tall_birch_forest", "old_growth_birch_forest");
        map.put("tall_birch_hills", "old_growth_birch_forest");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft142PlatformImpl.applyStructuresMap(map);
        putSame(map, "monument");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyCommandsMap(map);
        putSame(map, "clone", "execute", "fill", "particle", "title", "trigger", "worldborder");
    }

    static class BlocksImpl extends Minecraft172PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaDoor() {
            return get("acacia_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaFence() {
            return get("acacia_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaFenceGate() {
            return get("acacia_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> andesite() {
            return get("andesite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> barrier() {
            return get("barrier");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchDoor() {
            return get("birch_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchFence() {
            return get("birch_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchFenceGate() {
            return get("birch_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledRedSandstone() {
            return get("chiseled_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> coarseDirt() {
            return get("coarse_dirt");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cutRedSandstone() {
            return get("cut_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakDoor() {
            return get("dark_oak_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakFence() {
            return get("dark_oak_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakFenceGate() {
            return get("dark_oak_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkPrismarine() {
            return get("dark_prismarine");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> diorite() {
            return get("diorite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> granite() {
            return get("granite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ironTrapdoor() {
            return get("iron_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleDoor() {
            return get("jungle_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleFence() {
            return get("jungle_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleFenceGate() {
            return get("jungle_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedAndesite() {
            return get("polished_andesite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedDiorite() {
            return get("polished_diorite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedGranite() {
            return get("polished_granite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> prismarine() {
            return get("prismarine");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> prismarineBricks() {
            return get("prismarine_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redSandstone() {
            return get("red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redSandstoneSlab() {
            return get("red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redSandstoneStairs() {
            return get("red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> seaLantern() {
            return get("sea_lantern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothRedSandstone() {
            return get("smooth_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceDoor() {
            return get("spruce_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceFence() {
            return get("spruce_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceFenceGate() {
            return get("spruce_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> wetSponge() {
            return get("wet_sponge");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteBanner() {
            return get("white_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteWallBanner() {
            return get("white_wall_banner");
        }

    }

    static class ItemsImpl extends Minecraft172PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaDoor() {
            return get("acacia_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaFence() {
            return get("acacia_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaFenceGate() {
            return get("acacia_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> andesite() {
            return get("andesite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> armorStand() {
            return get("armor_stand");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> barrier() {
            return get("barrier");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchDoor() {
            return get("birch_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchFence() {
            return get("birch_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchFenceGate() {
            return get("birch_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackBanner() {
            return get("black_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueBanner() {
            return get("blue_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownBanner() {
            return get("brown_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledRedSandstone() {
            return get("chiseled_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> coarseDirt() {
            return get("coarse_dirt");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookedMutton() {
            return get("cooked_mutton");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookedRabbit() {
            return get("cooked_rabbit");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cutRedSandstone() {
            return get("cut_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanBanner() {
            return get("cyan_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakDoor() {
            return get("dark_oak_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakFence() {
            return get("dark_oak_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakFenceGate() {
            return get("dark_oak_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkPrismarine() {
            return get("dark_prismarine");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diorite() {
            return get("diorite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endermiteSpawnEgg() {
            return get("endermite_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> granite() {
            return get("granite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayBanner() {
            return get("gray_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenBanner() {
            return get("green_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> guardianSpawnEgg() {
            return get("guardian_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironTrapdoor() {
            return get("iron_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleDoor() {
            return get("jungle_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleFence() {
            return get("jungle_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleFenceGate() {
            return get("jungle_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueBanner() {
            return get("light_blue_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayBanner() {
            return get("light_gray_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeBanner() {
            return get("lime_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaBanner() {
            return get("magenta_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mutton() {
            return get("mutton");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeBanner() {
            return get("orange_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkBanner() {
            return get("pink_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedAndesite() {
            return get("polished_andesite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedDiorite() {
            return get("polished_diorite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedGranite() {
            return get("polished_granite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarine() {
            return get("prismarine");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineBricks() {
            return get("prismarine_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineCrystals() {
            return get("prismarine_crystals");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineShard() {
            return get("prismarine_shard");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleBanner() {
            return get("purple_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rabbit() {
            return get("rabbit");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rabbitFoot() {
            return get("rabbit_foot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rabbitHide() {
            return get("rabbit_hide");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rabbitSpawnEgg() {
            return get("rabbit_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rabbitStew() {
            return get("rabbit_stew");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redBanner() {
            return get("red_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redSandstone() {
            return get("red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redSandstoneSlab() {
            return get("red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redSandstoneStairs() {
            return get("red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> seaLantern() {
            return get("sea_lantern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> slimeBlock() {
            return get("slime_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceDoor() {
            return get("spruce_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceFence() {
            return get("spruce_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceFenceGate() {
            return get("spruce_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wetSponge() {
            return get("wet_sponge");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteBanner() {
            return get("white_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowBanner() {
            return get("yellow_banner");
        }

    }

    static class EntitiesImpl extends Minecraft172PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> armorStand() {
            return get("armor_stand");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> endermite() {
            return get("endermite");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> guardian() {
            return get("guardian");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> rabbit() {
            return get("rabbit");
        }

    }

    static class SoundsImpl extends Minecraft172PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityElderGuardianAmbient() {
            return get("entity.elder_guardian.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityElderGuardianCurse() {
            return get("entity.elder_guardian.curse");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityElderGuardianDeath() {
            return get("entity.elder_guardian.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityElderGuardianHurt() {
            return get("entity.elder_guardian.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGuardianAmbient() {
            return get("entity.guardian.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGuardianAmbientLand() {
            return get("entity.guardian.ambient_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGuardianAttack() {
            return get("entity.guardian.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGuardianDeath() {
            return get("entity.guardian.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGuardianDeathLand() {
            return get("entity.guardian.death_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGuardianFlop() {
            return get("entity.guardian.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGuardianHurt() {
            return get("entity.guardian.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGuardianHurtLand() {
            return get("entity.guardian.hurt_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRabbitAmbient() {
            return get("entity.rabbit.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRabbitDeath() {
            return get("entity.rabbit.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRabbitHurt() {
            return get("entity.rabbit.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRabbitJump() {
            return get("entity.rabbit.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemFirechargeUse() {
            return get("item.firecharge.use");
        }

    }

    static class ParticlesImpl extends Minecraft172PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> elderGuardian() {
            return get("elder_guardian");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> rain() {
            return get("rain");
        }

    }

    static class LootsImpl extends Minecraft172PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaDoor() {
            return get("blocks/acacia_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaFence() {
            return get("blocks/acacia_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaFenceGate() {
            return get("blocks/acacia_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAndesite() {
            return get("blocks/andesite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchDoor() {
            return get("blocks/birch_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchFence() {
            return get("blocks/birch_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchFenceGate() {
            return get("blocks/birch_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledRedSandstone() {
            return get("blocks/chiseled_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCoarseDirt() {
            return get("blocks/coarse_dirt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCutRedSandstone() {
            return get("blocks/cut_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakDoor() {
            return get("blocks/dark_oak_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakFence() {
            return get("blocks/dark_oak_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakFenceGate() {
            return get("blocks/dark_oak_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkPrismarine() {
            return get("blocks/dark_prismarine");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDiorite() {
            return get("blocks/diorite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGranite() {
            return get("blocks/granite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksIronTrapdoor() {
            return get("blocks/iron_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleDoor() {
            return get("blocks/jungle_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleFence() {
            return get("blocks/jungle_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleFenceGate() {
            return get("blocks/jungle_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedAndesite() {
            return get("blocks/polished_andesite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedDiorite() {
            return get("blocks/polished_diorite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedGranite() {
            return get("blocks/polished_granite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPrismarine() {
            return get("blocks/prismarine");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPrismarineBricks() {
            return get("blocks/prismarine_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedSandstone() {
            return get("blocks/red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedSandstoneSlab() {
            return get("blocks/red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedSandstoneStairs() {
            return get("blocks/red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSeaLantern() {
            return get("blocks/sea_lantern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstone() {
            return get("blocks/smooth_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceDoor() {
            return get("blocks/spruce_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceFence() {
            return get("blocks/spruce_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceFenceGate() {
            return get("blocks/spruce_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWetSponge() {
            return get("blocks/wet_sponge");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteBanner() {
            return get("blocks/white_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesArmorStand() {
            return get("entities/armor_stand");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesEndermite() {
            return get("entities/endermite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesGuardian() {
            return get("entities/guardian");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesRabbit() {
            return get("entities/rabbit");
        }

    }

    static class BiomesImpl extends Minecraft172PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> erodedBadlands() {
            return get("eroded_badlands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> flowerForest() {
            return get("flower_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> iceSpikes() {
            return get("ice_spikes");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> oldGrowthBirchForest() {
            return get("old_growth_birch_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> oldGrowthSpruceTaiga() {
            return get("old_growth_spruce_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> sunflowerPlains() {
            return get("sunflower_plains");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> windsweptGravellyHills() {
            return get("windswept_gravelly_hills");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> windsweptSavanna() {
            return get("windswept_savanna");
        }

    }

    static class StructuresImpl extends Minecraft142PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> monument() {
            return get("monument");
        }

    }

    static class CommandsImpl extends Minecraft172PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> cloneCommand() {
            return get("clone");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> execute() {
            return get("execute");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> fill() {
            return get("fill");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> particle() {
            return get("particle");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> title() {
            return get("title");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> trigger() {
            return get("trigger");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> worldborder() {
            return get("worldborder");
        }

    }

    static class ShadersImpl extends Minecraft174PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> entityOutline() {
            return get("shaders/program/entity_outline");
        }

        @Override
        public @Nullable Resource<Shader> spider() {
            return get("shaders/program/spider");
        }

    }

    static class ImagesImpl extends Minecraft174PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockCoarseDirt() {
            return get("textures/block/coarse_dirt.png");
        }

        @Override
        public @Nullable Resource<Image> blockDaylightDetectorInvertedTop() {
            return get("textures/block/daylight_detector_inverted_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockDoorAcaciaLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorAcaciaUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorBirchLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorBirchUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorDarkOakLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorDarkOakUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorJungleLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorJungleUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorSpruceLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoorSpruceUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIronTrapdoor() {
            return get("textures/block/iron_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockPrismarineBricks() {
            return get("textures/block/prismarine_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockPrismarineDark() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPrismarineRough() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedSandstoneBottom() {
            return get("textures/block/red_sandstone_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedSandstoneCarved() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedSandstoneNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedSandstoneSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedSandstoneTop() {
            return get("textures/block/red_sandstone_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSeaLantern() {
            return get("textures/block/sea_lantern.png");
        }

        @Override
        public @Nullable Resource<Image> blockSlime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSpongeWet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStoneAndesite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStoneAndesiteSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStoneDiorite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStoneDioriteSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStoneGranite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStoneGraniteSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityAlex() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityArmorstandWood() {
            return get("textures/entity/armorstand/wood.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerBase() {
            return get("textures/entity/banner/base.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerBorder() {
            return get("textures/entity/banner/border.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerBricks() {
            return get("textures/entity/banner/bricks.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerCircle() {
            return get("textures/entity/banner/circle.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerCreeper() {
            return get("textures/entity/banner/creeper.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerCross() {
            return get("textures/entity/banner/cross.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerCurlyBorder() {
            return get("textures/entity/banner/curly_border.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerDiagonalLeft() {
            return get("textures/entity/banner/diagonal_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerDiagonalRight() {
            return get("textures/entity/banner/diagonal_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerDiagonalUpLeft() {
            return get("textures/entity/banner/diagonal_up_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerDiagonalUpRight() {
            return get("textures/entity/banner/diagonal_up_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerFlower() {
            return get("textures/entity/banner/flower.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerGradient() {
            return get("textures/entity/banner/gradient.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerGradientUp() {
            return get("textures/entity/banner/gradient_up.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerHalfHorizontal() {
            return get("textures/entity/banner/half_horizontal.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerHalfHorizontalBottom() {
            return get("textures/entity/banner/half_horizontal_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerHalfVertical() {
            return get("textures/entity/banner/half_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerHalfVerticalRight() {
            return get("textures/entity/banner/half_vertical_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerMojang() {
            return get("textures/entity/banner/mojang.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerRhombus() {
            return get("textures/entity/banner/rhombus.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerSkull() {
            return get("textures/entity/banner/skull.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerSmallStripes() {
            return get("textures/entity/banner/small_stripes.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerSquareBottomLeft() {
            return get("textures/entity/banner/square_bottom_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerSquareBottomRight() {
            return get("textures/entity/banner/square_bottom_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerSquareTopLeft() {
            return get("textures/entity/banner/square_top_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerSquareTopRight() {
            return get("textures/entity/banner/square_top_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerStraightCross() {
            return get("textures/entity/banner/straight_cross.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerStripeBottom() {
            return get("textures/entity/banner/stripe_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerStripeCenter() {
            return get("textures/entity/banner/stripe_center.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerStripeDownleft() {
            return get("textures/entity/banner/stripe_downleft.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerStripeDownright() {
            return get("textures/entity/banner/stripe_downright.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerStripeLeft() {
            return get("textures/entity/banner/stripe_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerStripeMiddle() {
            return get("textures/entity/banner/stripe_middle.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerStripeRight() {
            return get("textures/entity/banner/stripe_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerStripeTop() {
            return get("textures/entity/banner/stripe_top.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerTriangleBottom() {
            return get("textures/entity/banner/triangle_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerTriangleTop() {
            return get("textures/entity/banner/triangle_top.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerTrianglesBottom() {
            return get("textures/entity/banner/triangles_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerTrianglesTop() {
            return get("textures/entity/banner/triangles_top.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerBase_2() {
            return get("textures/entity/banner_base.png");
        }

        @Override
        public @Nullable Resource<Image> entityEndermite() {
            return get("textures/entity/endermite.png");
        }

        @Override
        public @Nullable Resource<Image> entityGuardian() {
            return get("textures/entity/guardian.png");
        }

        @Override
        public @Nullable Resource<Image> entityGuardianBeam() {
            return get("textures/entity/guardian_beam.png");
        }

        @Override
        public @Nullable Resource<Image> entityGuardianElder() {
            return get("textures/entity/guardian_elder.png");
        }

        @Override
        public @Nullable Resource<Image> entityRabbitBlack() {
            return get("textures/entity/rabbit/black.png");
        }

        @Override
        public @Nullable Resource<Image> entityRabbitBrown() {
            return get("textures/entity/rabbit/brown.png");
        }

        @Override
        public @Nullable Resource<Image> entityRabbitCaerbannog() {
            return get("textures/entity/rabbit/caerbannog.png");
        }

        @Override
        public @Nullable Resource<Image> entityRabbitGold() {
            return get("textures/entity/rabbit/gold.png");
        }

        @Override
        public @Nullable Resource<Image> entityRabbitSalt() {
            return get("textures/entity/rabbit/salt.png");
        }

        @Override
        public @Nullable Resource<Image> entityRabbitToast() {
            return get("textures/entity/rabbit/toast.png");
        }

        @Override
        public @Nullable Resource<Image> entityRabbitWhite() {
            return get("textures/entity/rabbit/white.png");
        }

        @Override
        public @Nullable Resource<Image> entityRabbitWhiteSplotched() {
            return get("textures/entity/rabbit/white_splotched.png");
        }

        @Override
        public @Nullable Resource<Image> guiPresetsChaos() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiPresetsDelight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiPresetsDrought() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiPresetsIsles() {
            return get("textures/gui/presets/isles.png");
        }

        @Override
        public @Nullable Resource<Image> guiPresetsLuck() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiPresetsMadness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiPresetsWater() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiServerSelection() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpectatorWidgets() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBannerBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBannerOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBarrier() {
            return get("textures/item/barrier.png");
        }

        @Override
        public @Nullable Resource<Image> itemDoorAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDoorBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDoorDarkOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDoorJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDoorSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMuttonCooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMuttonRaw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPrismarineCrystals() {
            return get("textures/item/prismarine_crystals.png");
        }

        @Override
        public @Nullable Resource<Image> itemPrismarineShard() {
            return get("textures/item/prismarine_shard.png");
        }

        @Override
        public @Nullable Resource<Image> itemRabbitCooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRabbitFoot() {
            return get("textures/item/rabbit_foot.png");
        }

        @Override
        public @Nullable Resource<Image> itemRabbitHide() {
            return get("textures/item/rabbit_hide.png");
        }

        @Override
        public @Nullable Resource<Image> itemRabbitRaw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRabbitStew() {
            return get("textures/item/rabbit_stew.png");
        }

        @Override
        public @Nullable Resource<Image> itemWoodenArmorstand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> miscForcefield() {
            return get("textures/misc/forcefield.png");
        }

        @Override
        public @Nullable Resource<Image> miscUnknownServer() {
            return get("textures/misc/unknown_server.png");
        }

    }

    static class ModelsImpl extends Minecraft172PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaBark() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorBottomRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorTopRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceGateOpen() {
            return get("models/block/acacia_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceInventory() {
            return get("models/block/acacia_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFencePost() {
            return get("models/block/acacia_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaLogSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaWallGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaWallGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockActivatorRailActiveFlat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockActivatorRailActiveRaisedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockActivatorRailActiveRaisedSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockActivatorRailFlat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockActivatorRailRaisedNe() {
            return get("models/block/activator_rail_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> blockActivatorRailRaisedSw() {
            return get("models/block/activator_rail_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesite() {
            return get("models/block/andesite.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesiteSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAnvilSlightlyDamaged() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAnvilUndamaged() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAnvilVeryDamaged() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBarsN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBarsNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBarsNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBarsNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBarsNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBedrockMirrored() {
            return get("models/block/bedrock_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchBark() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorBottomRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorTopRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceGateOpen() {
            return get("models/block/birch_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceInventory() {
            return get("models/block/birch_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchFencePost() {
            return get("models/block/birch_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchLogSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchWallGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchWallGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandBottles1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandBottles12() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandBottles123() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandBottles13() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandBottles2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandBottles23() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandBottles3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStandEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrickInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrickOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockC() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockCapAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockE() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockInsideAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockStem() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockStemAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockW() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockButton() {
            return get("models/block/button.json");
        }

        @Override
        public @Nullable Resource<Model> blockButtonInventory() {
            return get("models/block/button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockButtonPressed() {
            return get("models/block/button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockCakeSlice1() {
            return get("models/block/cake_slice1.json");
        }

        @Override
        public @Nullable Resource<Model> blockCakeSlice2() {
            return get("models/block/cake_slice2.json");
        }

        @Override
        public @Nullable Resource<Model> blockCakeSlice3() {
            return get("models/block/cake_slice3.json");
        }

        @Override
        public @Nullable Resource<Model> blockCakeSlice4() {
            return get("models/block/cake_slice4.json");
        }

        @Override
        public @Nullable Resource<Model> blockCakeSlice5() {
            return get("models/block/cake_slice5.json");
        }

        @Override
        public @Nullable Resource<Model> blockCakeSlice6() {
            return get("models/block/cake_slice6.json");
        }

        @Override
        public @Nullable Resource<Model> blockCakeUneaten() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpet() {
            return get("models/block/carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockCarpetBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarpetYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCarrotsStage0() {
            return get("models/block/carrots_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> blockCarrotsStage1() {
            return get("models/block/carrots_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> blockCarrotsStage2() {
            return get("models/block/carrots_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> blockCarrotsStage3() {
            return get("models/block/carrots_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> blockCauldronEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCauldronLevel1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCauldronLevel2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCauldronLevel3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCoarseDirt() {
            return get("models/block/coarse_dirt.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallInventory() {
            return get("models/block/cobblestone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallMossyInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallNsAbove() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallPost() {
            return get("models/block/cobblestone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockCocoaAge0S() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCocoaAge1S() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCocoaAge2S() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockColumnSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockComparatorLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockComparatorLitSubtract() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockComparatorUnlit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockComparatorUnlitSubtract() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrop() {
            return get("models/block/crop.json");
        }

        @Override
        public @Nullable Resource<Model> blockCross() {
            return get("models/block/cross.json");
        }

        @Override
        public @Nullable Resource<Model> blockCube() {
            return get("models/block/cube.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeAll() {
            return get("models/block/cube_all.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeBottomTop() {
            return get("models/block/cube_bottom_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeColumn() {
            return get("models/block/cube_column.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeMirrored() {
            return get("models/block/cube_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeMirroredAll() {
            return get("models/block/cube_mirrored_all.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeTop() {
            return get("models/block/cube_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDaisy() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakBark() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorBottomRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorTopRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceGateOpen() {
            return get("models/block/dark_oak_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceInventory() {
            return get("models/block/dark_oak_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFencePost() {
            return get("models/block/dark_oak_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakLogSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakWallGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakWallGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDaylightDetectorInverted() {
            return get("models/block/daylight_detector_inverted.json");
        }

        @Override
        public @Nullable Resource<Model> blockDetectorRailFlat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDetectorRailPoweredFlat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDetectorRailPoweredRaisedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDetectorRailPoweredRaisedSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDetectorRailRaisedNe() {
            return get("models/block/detector_rail_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> blockDetectorRailRaisedSw() {
            return get("models/block/detector_rail_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> blockDiorite() {
            return get("models/block/diorite.json");
        }

        @Override
        public @Nullable Resource<Model> blockDioriteSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDispenserVertical() {
            return get("models/block/dispenser_vertical.json");
        }

        @Override
        public @Nullable Resource<Model> blockDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoorBottomRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoorTopRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleFernBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleFernTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleGrassBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleGrassTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoublePaeoniaBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoublePaeoniaTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleRoseBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleRoseTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleStone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleStoneTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleSunflowerBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleSunflowerTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleSyringaBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDoubleSyringaTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDropperVertical() {
            return get("models/block/dropper_vertical.json");
        }

        @Override
        public @Nullable Resource<Model> blockEnchantingTableBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockEndPortalFrameEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockEndPortalFrameFilled() {
            return get("models/block/end_portal_frame_filled.json");
        }

        @Override
        public @Nullable Resource<Model> blockFarmlandDry() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFarmlandMoist() {
            return get("models/block/farmland_moist.json");
        }

        @Override
        public @Nullable Resource<Model> blockFenceGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFenceGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFenceInventory() {
            return get("models/block/fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFencePost() {
            return get("models/block/fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireFloor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireFloorMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNAltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNFlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeAltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeFlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu1Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu1AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu1Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu1FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu2Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu2AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu2Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu2FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNeu2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsAltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsFlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseAltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseFlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu1Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu1AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu1Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu1FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu2Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu2AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu2Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu2FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNseu2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewAltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewFlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu1Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu1AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu1Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu1FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu2Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu2AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu2Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu2FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsewu2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu1Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu1AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu1Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu1FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu2Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu2AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu2Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu2FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNsu2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu1Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu1AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu1FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu2Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu2AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu2Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu2FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireNu2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireU1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireU1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireU2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireU2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotAllium() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotCactus() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotCross() {
            return get("models/block/flower_pot_cross.json");
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotDaisy() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotDandelion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotDarkOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotDeadBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotFern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotHoustonia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotMushroomBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotMushroomRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotOrchid() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotRose() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotTulipOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotTulipPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotTulipRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotTulipWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGoldenRailActiveFlat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGoldenRailActiveRaisedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGoldenRailActiveRaisedSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGoldenRailFlat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGoldenRailRaisedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGoldenRailRaisedSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGranite() {
            return get("models/block/granite.json");
        }

        @Override
        public @Nullable Resource<Model> blockGraniteSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrass() {
            return get("models/block/grass_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrassNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrassSnowed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabCobblestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabDarkOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabNetherBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabQuartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabRedSandstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabSandstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabStone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHalfSlabStoneBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClay() {
            return get("models/block/terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClaySilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHardenedClayYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHaySide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHeavyPressurePlateDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHeavyPressurePlateInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHeavyPressurePlateUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHopperDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockHopperSide() {
            return get("models/block/hopper_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockHoustonia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockInnerStairs() {
            return get("models/block/inner_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorBottomRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorTopRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIronTrapdoorBottom() {
            return get("models/block/iron_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronTrapdoorOpen() {
            return get("models/block/iron_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronTrapdoorTop() {
            return get("models/block/iron_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockItemFrame() {
            return get("models/block/item_frame.json");
        }

        @Override
        public @Nullable Resource<Model> blockItemFrameMap() {
            return get("models/block/item_frame_map.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleBark() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorBottomRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorTopRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceGateOpen() {
            return get("models/block/jungle_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceInventory() {
            return get("models/block/jungle_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleFencePost() {
            return get("models/block/jungle_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleLogSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleWallGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleWallGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLeaves() {
            return get("models/block/leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockLeverOff() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightPressurePlateDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightPressurePlateInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightPressurePlateUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLitFurnace() {
            return get("models/block/furnace.json");
        }

        @Override
        public @Nullable Resource<Model> blockLitPumpkin() {
            return get("models/block/jack_o_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> blockLitRedstoneLamp() {
            return get("models/block/redstone_lamp.json");
        }

        @Override
        public @Nullable Resource<Model> blockLitRedstoneOre() {
            return get("models/block/redstone_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockLitRedstoneTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLitRedstoneTorchWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemFruit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemGrowth0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemGrowth1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemGrowth2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemGrowth3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemGrowth4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemGrowth5() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemGrowth6() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemGrowth7() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMobSpawnerCage() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMossyWallN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMossyWallNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMossyWallNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMossyWallNsAbove() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMossyWallNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMossyWallNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMossyWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrick() {
            return get("models/block/nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickFenceInventory() {
            return get("models/block/nether_brick_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickFencePost() {
            return get("models/block/nether_brick_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNetherWartStage0() {
            return get("models/block/nether_wart_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherWartStage1() {
            return get("models/block/nether_wart_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherWartStage2() {
            return get("models/block/nether_wart_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> blockNormalRailCurved() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNormalRailFlat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNormalRailRaisedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNormalRailRaisedSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNormalTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNormalTorchWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNoteblock() {
            return get("models/block/note_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakBark() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceGateOpen() {
            return get("models/block/oak_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceInventory() {
            return get("models/block/oak_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakFencePost() {
            return get("models/block/oak_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakLogSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakWallGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakWallGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrchid() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrientable() {
            return get("models/block/orientable.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrientableVertical() {
            return get("models/block/orientable_vertical.json");
        }

        @Override
        public @Nullable Resource<Model> blockOuterStairs() {
            return get("models/block/outer_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPistonExtended() {
            return get("models/block/piston_extended.json");
        }

        @Override
        public @Nullable Resource<Model> blockPistonExtendedNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPistonHeadNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPistonHeadShort() {
            return get("models/block/piston_head_short.json");
        }

        @Override
        public @Nullable Resource<Model> blockPistonHeadShortNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPistonHeadShortSticky() {
            return get("models/block/piston_head_short_sticky.json");
        }

        @Override
        public @Nullable Resource<Model> blockPistonHeadSticky() {
            return get("models/block/piston_head_sticky.json");
        }

        @Override
        public @Nullable Resource<Model> blockPistonInventoryNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPistonInventorySticky() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPistonNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPortalEw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPortalNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPotatoesStage0() {
            return get("models/block/potatoes_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> blockPotatoesStage1() {
            return get("models/block/potatoes_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> blockPotatoesStage2() {
            return get("models/block/potatoes_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> blockPotatoesStage3() {
            return get("models/block/potatoes_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> blockPressurePlateDown() {
            return get("models/block/pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockPressurePlateInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPressurePlateUp() {
            return get("models/block/pressure_plate_up.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineBricks() {
            return get("models/block/prismarine_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineDark() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineRough() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPumpkin() {
            return get("models/block/pumpkin.json");
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemFruit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemGrowth0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemGrowth1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemGrowth2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemGrowth3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemGrowth4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemGrowth5() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemGrowth6() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemGrowth7() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockQuartzChiseled() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockQuartzInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockQuartzLines() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockQuartzNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockQuartzOre() {
            return get("models/block/nether_quartz_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockQuartzOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockQuartzTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRailCurved() {
            return get("models/block/rail_curved.json");
        }

        @Override
        public @Nullable Resource<Model> blockRailFlat() {
            return get("models/block/rail_flat.json");
        }

        @Override
        public @Nullable Resource<Model> blockRailRaisedNe() {
            return get("models/block/rail_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> blockRailRaisedSw() {
            return get("models/block/rail_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockC() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockCapAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockE() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockInsideAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockStem() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockStemAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockW() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneChiseled() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneStairs() {
            return get("models/block/red_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneNone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneNsue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneNue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneNuse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneNusue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUeuw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUne() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUns() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnsue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnsuew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnus() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnuse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnusew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnusue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnusueuw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneUnusuew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockReeds() {
            return get("models/block/sugar_cane.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater1tick() {
            return get("models/block/repeater_1tick.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater2tick() {
            return get("models/block/repeater_2tick.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater3tick() {
            return get("models/block/repeater_3tick.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater4tick() {
            return get("models/block/repeater_4tick.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterLocked1tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterLocked2tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterLocked3tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterLocked4tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterOn1tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterOn2tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterOn3tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterOn4tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterOnLocked1tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterOnLocked2tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterOnLocked3tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRepeaterOnLocked4tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneChiseled() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSeaLantern() {
            return get("models/block/sea_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverWool() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSlime() {
            return get("models/block/slime_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnowHeight10() {
            return get("models/block/snow_height10.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnowHeight12() {
            return get("models/block/snow_height12.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnowHeight14() {
            return get("models/block/snow_height14.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnowHeight2() {
            return get("models/block/snow_height2.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnowHeight4() {
            return get("models/block/snow_height4.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnowHeight6() {
            return get("models/block/snow_height6.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnowHeight8() {
            return get("models/block/snow_height8.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpongeWet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceBark() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorBottomRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorTopRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceGateOpen() {
            return get("models/block/spruce_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceInventory() {
            return get("models/block/spruce_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFencePost() {
            return get("models/block/spruce_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceLogSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceWallGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceWallGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStairs() {
            return get("models/block/stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockStemFruit() {
            return get("models/block/stem_fruit.json");
        }

        @Override
        public @Nullable Resource<Model> blockStemGrowth0() {
            return get("models/block/stem_growth0.json");
        }

        @Override
        public @Nullable Resource<Model> blockStemGrowth1() {
            return get("models/block/stem_growth1.json");
        }

        @Override
        public @Nullable Resource<Model> blockStemGrowth2() {
            return get("models/block/stem_growth2.json");
        }

        @Override
        public @Nullable Resource<Model> blockStemGrowth3() {
            return get("models/block/stem_growth3.json");
        }

        @Override
        public @Nullable Resource<Model> blockStemGrowth4() {
            return get("models/block/stem_growth4.json");
        }

        @Override
        public @Nullable Resource<Model> blockStemGrowth5() {
            return get("models/block/stem_growth5.json");
        }

        @Override
        public @Nullable Resource<Model> blockStemGrowth6() {
            return get("models/block/stem_growth6.json");
        }

        @Override
        public @Nullable Resource<Model> blockStemGrowth7() {
            return get("models/block/stem_growth7.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneBrickInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStoneBrickOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStoneButtonInventory() {
            return get("models/block/stone_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneButtonPressed() {
            return get("models/block/stone_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneInnerStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStoneMirrored() {
            return get("models/block/stone_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneOuterStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStonePressurePlateDown() {
            return get("models/block/stone_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockStonePressurePlateInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStonePressurePlateUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStoneStairs() {
            return get("models/block/stone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockStonebrickChiseled() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStonebrickCracked() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStonebrickMossy() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStonebrickNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTallgrass() {
            return get("models/block/dead_bush.json");
        }

        @Override
        public @Nullable Resource<Model> blockTorchWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTrapdoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTrapdoorOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTrapdoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireAttachedN() {
            return get("models/block/tripwire_attached_n.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireAttachedNe() {
            return get("models/block/tripwire_attached_ne.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireAttachedNs() {
            return get("models/block/tripwire_attached_ns.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireAttachedNse() {
            return get("models/block/tripwire_attached_nse.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireAttachedNsew() {
            return get("models/block/tripwire_attached_nsew.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireAttachedSuspendedN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireAttachedSuspendedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireAttachedSuspendedNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireAttachedSuspendedNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireAttachedSuspendedNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireHookAttached() {
            return get("models/block/tripwire_hook_attached.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireHookAttachedPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireHookAttachedSuspended() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireHookAttachedSuspendedPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireHookPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireN() {
            return get("models/block/tripwire_n.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireNe() {
            return get("models/block/tripwire_ne.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireNs() {
            return get("models/block/tripwire_ns.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireNse() {
            return get("models/block/tripwire_nse.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireNsew() {
            return get("models/block/tripwire_nsew.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireSuspendedN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireSuspendedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireSuspendedNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireSuspendedNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireSuspendedNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUnlitRedstoneLamp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUnlitRedstoneTorch() {
            return get("models/block/redstone_wall_torch.json");
        }

        @Override
        public @Nullable Resource<Model> blockUnlitRedstoneTorchWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabCobblestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabDarkOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabNetherBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabQuartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabRedSandstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabSandstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabStone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockUpperSlabStoneBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVine1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVine1u() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVine2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVine2Opposite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVine2u() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVine2uOpposite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVine3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVine3u() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVine4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVine4u() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockVineU() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallInventory() {
            return get("models/block/wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockWallN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallNsAbove() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWaterlily() {
            return get("models/block/lily_pad.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeb() {
            return get("models/block/cobweb.json");
        }

        @Override
        public @Nullable Resource<Model> blockWheatStage0() {
            return get("models/block/wheat_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> blockWheatStage1() {
            return get("models/block/wheat_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> blockWheatStage2() {
            return get("models/block/wheat_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> blockWheatStage3() {
            return get("models/block/wheat_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> blockWheatStage4() {
            return get("models/block/wheat_stage4.json");
        }

        @Override
        public @Nullable Resource<Model> blockWheatStage5() {
            return get("models/block/wheat_stage5.json");
        }

        @Override
        public @Nullable Resource<Model> blockWheatStage6() {
            return get("models/block/wheat_stage6.json");
        }

        @Override
        public @Nullable Resource<Model> blockWheatStage7() {
            return get("models/block/wheat_stage7.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenButton() {
            return get("models/block/oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockWoodenButtonInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenButtonPressed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenDoorBottomRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenDoorTopRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenPressurePlateDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenPressurePlateInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenPressurePlateUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenTrapdoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenTrapdoorOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWoodenTrapdoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaDoor() {
            return get("models/item/acacia_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaFence() {
            return get("models/item/acacia_fence.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaFenceGate() {
            return get("models/item/acacia_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> itemAndesite() {
            return get("models/item/andesite.json");
        }

        @Override
        public @Nullable Resource<Model> itemAndesiteSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemAnvilIntact() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemAnvilSlightlyDamaged() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemAnvilVeryDamaged() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemArmorStand() {
            return get("models/item/armor_stand.json");
        }

        @Override
        public @Nullable Resource<Model> itemBanner() {
            return get("models/item/black_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemBarrier() {
            return get("models/item/barrier.json");
        }

        @Override
        public @Nullable Resource<Model> itemBed() {
            return get("models/item/red_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchDoor() {
            return get("models/item/birch_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchFence() {
            return get("models/item/birch_fence.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchFenceGate() {
            return get("models/item/birch_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlueStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBoat() {
            return get("models/item/oak_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemBottleDrinkable() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBottleSplash() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBowPulling0() {
            return get("models/item/bow_pulling_0.json");
        }

        @Override
        public @Nullable Resource<Model> itemBowPulling1() {
            return get("models/item/bow_pulling_1.json");
        }

        @Override
        public @Nullable Resource<Model> itemBowPulling2() {
            return get("models/item/bow_pulling_2.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrickBlock() {
            return get("models/item/bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemChiseledBrickMonsterEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemChiseledRedSandstone() {
            return get("models/item/chiseled_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemChiseledStonebrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemClownfish() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCoarseDirt() {
            return get("models/item/coarse_dirt.json");
        }

        @Override
        public @Nullable Resource<Model> itemCobblestoneMonsterEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCookedMutton() {
            return get("models/item/cooked_mutton.json");
        }

        @Override
        public @Nullable Resource<Model> itemCookedRabbit() {
            return get("models/item/cooked_rabbit.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrackedBrickMonsterEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCrackedStonebrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCyanStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakDoor() {
            return get("models/item/dark_oak_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakFence() {
            return get("models/item/dark_oak_fence.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakFenceGate() {
            return get("models/item/dark_oak_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkPrismarine() {
            return get("models/item/dark_prismarine.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiorite() {
            return get("models/item/diorite.json");
        }

        @Override
        public @Nullable Resource<Model> itemDioriteSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDoubleFern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDoubleGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDoubleRose() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyePink() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyePurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDyeYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemFireworkCharge() {
            return get("models/item/firework_star.json");
        }

        @Override
        public @Nullable Resource<Model> itemFireworks() {
            return get("models/item/firework_rocket.json");
        }

        @Override
        public @Nullable Resource<Model> itemFishingRodCast() {
            return get("models/item/fishing_rod_cast.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenRail() {
            return get("models/item/powered_rail.json");
        }

        @Override
        public @Nullable Resource<Model> itemGranite() {
            return get("models/item/granite.json");
        }

        @Override
        public @Nullable Resource<Model> itemGraniteSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGrass() {
            return get("models/item/grass_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGreenStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemHardenedClay() {
            return get("models/item/terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemHoustonia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronTrapdoor() {
            return get("models/item/iron_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleDoor() {
            return get("models/item/jungle_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleFence() {
            return get("models/item/jungle_fence.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleFenceGate() {
            return get("models/item/jungle_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLimeStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLitFurnace() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLitPumpkin() {
            return get("models/item/jack_o_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMelonBlock() {
            return get("models/item/melon.json");
        }

        @Override
        public @Nullable Resource<Model> itemMobSpawner() {
            return get("models/item/spawner.json");
        }

        @Override
        public @Nullable Resource<Model> itemMossyBrickMonsterEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMossyStonebrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMutton() {
            return get("models/item/mutton.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetherbrick() {
            return get("models/item/nether_brick.json");
        }

        @Override
        public @Nullable Resource<Model> itemNoteblock() {
            return get("models/item/note_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemOldWoodSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOrangeStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPaeonia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPinkStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPrismarine() {
            return get("models/item/prismarine.json");
        }

        @Override
        public @Nullable Resource<Model> itemPrismarineBricks() {
            return get("models/item/prismarine_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemPrismarineCrystals() {
            return get("models/item/prismarine_crystals.json");
        }

        @Override
        public @Nullable Resource<Model> itemPrismarineShard() {
            return get("models/item/prismarine_shard.json");
        }

        @Override
        public @Nullable Resource<Model> itemPumpkin() {
            return get("models/item/pumpkin.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemQuartzColumn() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemQuartzOre() {
            return get("models/item/nether_quartz_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemRabbit() {
            return get("models/item/rabbit.json");
        }

        @Override
        public @Nullable Resource<Model> itemRabbitFoot() {
            return get("models/item/rabbit_foot.json");
        }

        @Override
        public @Nullable Resource<Model> itemRabbitHide() {
            return get("models/item/rabbit_hide.json");
        }

        @Override
        public @Nullable Resource<Model> itemRabbitStew() {
            return get("models/item/rabbit_stew.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecord11() {
            return get("models/item/music_disc_11.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecord13() {
            return get("models/item/music_disc_13.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecordBlocks() {
            return get("models/item/music_disc_blocks.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecordCat() {
            return get("models/item/music_disc_cat.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecordChirp() {
            return get("models/item/music_disc_chirp.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecordFar() {
            return get("models/item/music_disc_far.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecordMall() {
            return get("models/item/music_disc_mall.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecordMellohi() {
            return get("models/item/music_disc_mellohi.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecordStal() {
            return get("models/item/music_disc_stal.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecordStrad() {
            return get("models/item/music_disc_strad.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecordWait() {
            return get("models/item/music_disc_wait.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecordWard() {
            return get("models/item/music_disc_ward.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedSandstone() {
            return get("models/item/red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedSandstoneSlab() {
            return get("models/item/red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedSandstoneStairs() {
            return get("models/item/red_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemReeds() {
            return get("models/item/sugar_cane.json");
        }

        @Override
        public @Nullable Resource<Model> itemSeaLantern() {
            return get("models/item/sea_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> itemSign() {
            return get("models/item/oak_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemSilverCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSilverStainedGlass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSilverStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSilverStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSilverWool() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSkullChar() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSkullCreeper() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSkullSkeleton() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSkullWither() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSkullZombie() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSlime() {
            return get("models/item/slime_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothRedSandstone() {
            return get("models/item/smooth_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothSandstone() {
            return get("models/item/smooth_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemSnowLayer() {
            return get("models/item/snow.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpawnEgg() {
            return get("models/item/wither_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpeckledMelon() {
            return get("models/item/glistering_melon_slice.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpongeWet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSpruceDoor() {
            return get("models/item/spruce_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceFence() {
            return get("models/item/spruce_fence.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceFenceGate() {
            return get("models/item/spruce_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> itemStoneBrickMonsterEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemStoneMonsterEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemStoneSlab() {
            return get("models/item/stone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemStoneStairs() {
            return get("models/item/stone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemStonebrick() {
            return get("models/item/stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemSyringa() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemTrapdoor() {
            return get("models/item/oak_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaterlily() {
            return get("models/item/lily_pad.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeb() {
            return get("models/item/cobweb.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteStainedHardenedClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWoodOldSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWoodenButton() {
            return get("models/item/oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemWoodenPressurePlate() {
            return get("models/item/oak_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowStainedHardenedClay() {
            return null;
        }

    }

    static class LanguagesImpl extends Minecraft1710PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> seNo() {
            return get("lang/se_no.json");
        }

    }

    static class RenderLayersImpl extends Minecraft100PlatformImpl.RenderLayersImpl implements RenderLayers {

        public RenderLayersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.RenderLayer> cutoutMipped() {
            return this.nexo.createKey("minecraft", "cutout_mipped");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> solid() {
            return this.nexo.createKey("minecraft", "solid");
        }

    }

    static class ModelTransformsImpl implements ModelTransforms {

        protected final @NotNull NexoMinecraft nexo;

        public ModelTransformsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> firstperson() {
            return this.nexo.createKey("minecraft", "firstperson_righthand");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> fixed() {
            return this.nexo.createKey("minecraft", "fixed");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> gui() {
            return this.nexo.createKey("minecraft", "gui");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> thirdperson() {
            return this.nexo.createKey("minecraft", "thirdperson_righthand");
        }

    }

}
