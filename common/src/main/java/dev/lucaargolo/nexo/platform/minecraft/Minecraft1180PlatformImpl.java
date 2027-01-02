package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1162Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1180PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1180Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1170Platform.Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1170Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Minecraft1170Platform.Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1162Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Minecraft1170Platform.Properties properties;
    private @Nullable Minecraft1170Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable Minecraft1170Platform.EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft1160Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable Minecraft1130Platform.BiomeColors biomeColors;
    private @Nullable Minecraft1160Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable SpawnCategories spawnCategories;
    private @Nullable Minecraft1160Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1180PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.18";
    }

    @Override
    public int dataVersion() {
        return 2860;
    }

    @Override
    public int assetVersion() {
        return 8;
    }

    @Override
    public @NotNull Minecraft1170Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1170PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft1130Platform.Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new Minecraft1130PlatformImpl.FluidsImpl(this.nexo);
        }
        return this.fluids;
    }

    @Override
    public @NotNull Minecraft1120Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft1120PlatformImpl.ItemCategoriesImpl(this.nexo);
        }
        return this.itemCategories;
    }

    @Override
    public @NotNull Minecraft1170Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1170PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft1170Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1170PlatformImpl.LootsImpl(this.nexo);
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
    public @NotNull Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1162Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1162PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1140PlatformImpl.AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Minecraft1170Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1170PlatformImpl.PropertiesImpl(this.nexo);
        }
        return this.properties;
    }

    @Override
    public @NotNull Minecraft1170Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1170PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new FontsImpl(this.nexo);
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
    public @NotNull BlockTags blockTags() {
        if (this.blockTags == null) {
            this.blockTags = new BlockTagsImpl();
        }
        return this.blockTags;
    }

    @Override
    public @NotNull ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new ItemTagsImpl();
        }
        return this.itemTags;
    }

    @Override
    public @NotNull Minecraft1130Platform.FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new Minecraft1130PlatformImpl.FluidTagsImpl();
        }
        return this.fluidTags;
    }

    @Override
    public @NotNull Minecraft1170Platform.EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new Minecraft1170PlatformImpl.EntityTagsImpl();
        }
        return this.entityTags;
    }

    @Override
    public @NotNull Minecraft1160Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft1160PlatformImpl.RecipeTagsImpl();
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
    public @NotNull Minecraft1160Platform.BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new Minecraft1160PlatformImpl.BlockShapesImpl(this.nexo);
        }
        return this.blockShapes;
    }

    @Override
    public @NotNull Minecraft190Platform.BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new Minecraft190PlatformImpl.BlockSoundsImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new Minecraft1120PlatformImpl.BlockMobilitiesImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.FluidSounds fluidSounds() {
        if (this.fluidSounds == null) {
            this.fluidSounds = new Minecraft190PlatformImpl.FluidSoundsImpl(this.nexo);
        }
        return this.fluidSounds;
    }

    @Override
    public @NotNull Minecraft190Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft190PlatformImpl.SoundChannelsImpl(this.nexo);
        }
        return this.soundChannels;
    }

    @Override
    public @NotNull Minecraft1130Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft1130PlatformImpl.BiomeColorsImpl(this.nexo);
        }
        return this.biomeColors;
    }

    @Override
    public @NotNull Minecraft1160Platform.BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new Minecraft1160PlatformImpl.BiomeSoundsImpl(this.nexo);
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
    public @NotNull SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull Minecraft1160Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft1160PlatformImpl.RenderLayersImpl(this.nexo);
        }
        return this.renderLayers;
    }

    @Override
    public @NotNull Minecraft190Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft190PlatformImpl.ModelTransformsImpl(this.nexo);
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
    public @NotNull Minecraft1170Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1170PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(898, Minecraft1170PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1101, Minecraft1180PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(113, Minecraft1170PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1203, Minecraft1180PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(87, Minecraft1180PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(986, Minecraft1170PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(61, Minecraft1180PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(220, Minecraft1180PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(31, Minecraft1162PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(75, Minecraft1180PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1331, Minecraft1170PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyItemsMap(map);
        putSame(map, "music_disc_otherside");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.growing_plant.crop", "item.bundle.drop_contents", "item.bundle.insert", "item.bundle.remove_one", "music.overworld.dripstone_caves", "music.overworld.frozen_peaks", "music.overworld.grove", "music.overworld.jagged_peaks",
                "music.overworld.lush_caves", "music.overworld.meadow", "music.overworld.snowy_slopes", "music.overworld.stony_peaks", "music_disc.otherside"
        );
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyParticlesMap(map);
        putSame(map, "block_marker");
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyBiomesMap(map);
        removeAll(map,
                "badlands_plateau", "bamboo_jungle_hills", "birch_forest_hills", "dark_forest_hills", "deep_warm_ocean", "desert_hills", "desert_lakes", "giant_spruce_taiga",
                "giant_spruce_taiga_hills", "giant_tree_taiga", "giant_tree_taiga_hills", "gravelly_mountains", "jungle_edge", "jungle_hills", "modified_badlands_plateau", "modified_gravelly_mountains",
                "modified_jungle", "modified_jungle_edge", "modified_wooded_badlands_plateau", "mountain_edge", "mountains", "mushroom_field_shore", "shattered_savanna", "shattered_savanna_plateau",
                "snowy_mountains", "snowy_taiga_hills", "snowy_taiga_mountains", "snowy_tundra", "stone_shore", "swamp_hills", "taiga_hills", "taiga_mountains",
                "tall_birch_forest", "tall_birch_hills", "wooded_badlands_plateau", "wooded_hills", "wooded_mountains"
        );
        putSame(map,
                "frozen_peaks", "grove", "jagged_peaks", "meadow", "old_growth_birch_forest", "old_growth_pine_taiga", "old_growth_spruce_taiga", "snowy_plains",
                "snowy_slopes", "sparse_jungle", "stony_peaks", "stony_shore", "windswept_forest", "windswept_gravelly_hills", "windswept_hills", "windswept_savanna",
                "wooded_badlands"
        );
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyDecorationsMap(map);
        putSame(map,
                "acacia", "acacia_checked", "birch_bees_0002", "birch_bees_002", "birch_checked", "dark_oak_checked", "fancy_oak_bees", "fancy_oak_bees_0002",
                "fancy_oak_bees_002", "fancy_oak_checked", "flower_meadow", "flower_plain", "fossil_lower", "grass_bonemeal", "jungle_bush", "jungle_tree",
                "mega_jungle_tree_checked", "mega_pine_checked", "mega_spruce_checked", "monster_room_deep", "oak", "oak_bees_0002", "oak_bees_002", "oak_checked",
                "ore_andesite_upper", "ore_coal_upper", "ore_copper_large", "ore_diamond_buried", "ore_diamond_large", "ore_diorite_upper", "ore_gold_lower", "ore_granite_upper",
                "ore_iron_small", "ore_iron_upper", "ore_lapis_buried", "ore_redstone", "patch_berry_bush", "patch_cactus", "patch_melon_sparse", "patch_taiga_grass",
                "pile_hay", "pile_ice", "pile_melon", "pile_pumpkin", "pile_snow", "pine", "pine_checked", "pine_on_snow",
                "spring_lava_frozen", "spruce", "spruce_checked", "spruce_on_snow", "super_birch_bees", "super_birch_bees_0002", "trees_grove", "trees_meadow",
                "underwater_magma"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyCommandsMap(map);
        putSame(map, "jfr");
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> blockTags = new HashMap<>();
        blockTags.put("carpets", "wool_carpets");
        blockTags.put("polar_bears_spawnable_on_in_frozen_ocean", "polar_bears_spawnable_on_alternate");
        result.put(Feature.Type.BLOCK, Map.copyOf(blockTags));
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        itemTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class ItemsImpl extends Minecraft1170PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscOtherside() {
            return get("music_disc_otherside");
        }

    }

    static class SoundsImpl extends Minecraft1170PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGrowingPlantCrop() {
            return get("block.growing_plant.crop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBundleDropContents() {
            return get("item.bundle.drop_contents");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBundleInsert() {
            return get("item.bundle.insert");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBundleRemoveOne() {
            return get("item.bundle.remove_one");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldDripstoneCaves() {
            return get("music.overworld.dripstone_caves");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldFrozenPeaks() {
            return get("music.overworld.frozen_peaks");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldGrove() {
            return get("music.overworld.grove");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldJaggedPeaks() {
            return get("music.overworld.jagged_peaks");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldLushCaves() {
            return get("music.overworld.lush_caves");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldMeadow() {
            return get("music.overworld.meadow");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldSnowySlopes() {
            return get("music.overworld.snowy_slopes");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldStonyPeaks() {
            return get("music.overworld.stony_peaks");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscOtherside() {
            return get("music_disc.otherside");
        }

    }

    static class ParticlesImpl extends Minecraft1170PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> blockMarker() {
            return get("block_marker");
        }

    }

    static class BiomesImpl extends Minecraft1170PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> frozenPeaks() {
            return get("frozen_peaks");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> grove() {
            return get("grove");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> jaggedPeaks() {
            return get("jagged_peaks");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> meadow() {
            return get("meadow");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowySlopes() {
            return get("snowy_slopes");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> stonyPeaks() {
            return get("stony_peaks");
        }

    }

    static class DecorationsImpl extends Minecraft1170PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> acacia() {
            return get("acacia");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> acaciaChecked() {
            return get("acacia_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchBees0002() {
            return get("birch_bees_0002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchBees002() {
            return get("birch_bees_002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchChecked() {
            return get("birch_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> darkOakChecked() {
            return get("dark_oak_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakBees() {
            return get("fancy_oak_bees");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakBees0002() {
            return get("fancy_oak_bees_0002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakBees002() {
            return get("fancy_oak_bees_002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakChecked() {
            return get("fancy_oak_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerMeadow() {
            return get("flower_meadow");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerPlain() {
            return get("flower_plain");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fossilLower() {
            return get("fossil_lower");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> grassBonemeal() {
            return get("grass_bonemeal");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> jungleBush() {
            return get("jungle_bush");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> jungleTree() {
            return get("jungle_tree");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> megaJungleTreeChecked() {
            return get("mega_jungle_tree_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> megaPineChecked() {
            return get("mega_pine_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> megaSpruceChecked() {
            return get("mega_spruce_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> monsterRoomDeep() {
            return get("monster_room_deep");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oak() {
            return get("oak");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oakBees0002() {
            return get("oak_bees_0002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oakBees002() {
            return get("oak_bees_002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oakChecked() {
            return get("oak_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreAndesiteUpper() {
            return get("ore_andesite_upper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreCoalUpper() {
            return get("ore_coal_upper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreCopperLarge() {
            return get("ore_copper_large");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDiamondBuried() {
            return get("ore_diamond_buried");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDiamondLarge() {
            return get("ore_diamond_large");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDioriteUpper() {
            return get("ore_diorite_upper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreGoldLower() {
            return get("ore_gold_lower");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreGraniteUpper() {
            return get("ore_granite_upper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreIronSmall() {
            return get("ore_iron_small");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreIronUpper() {
            return get("ore_iron_upper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreLapisBuried() {
            return get("ore_lapis_buried");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreRedstone() {
            return get("ore_redstone");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchBerryBush() {
            return get("patch_berry_bush");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchCactus() {
            return get("patch_cactus");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchTaigaGrass() {
            return get("patch_taiga_grass");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pileHay() {
            return get("pile_hay");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pileIce() {
            return get("pile_ice");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pileMelon() {
            return get("pile_melon");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pilePumpkin() {
            return get("pile_pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pileSnow() {
            return get("pile_snow");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pine() {
            return get("pine");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pineChecked() {
            return get("pine_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pineOnSnow() {
            return get("pine_on_snow");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springLavaFrozen() {
            return get("spring_lava_frozen");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> spruce() {
            return get("spruce");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> spruceChecked() {
            return get("spruce_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> spruceOnSnow() {
            return get("spruce_on_snow");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> superBirchBees() {
            return get("super_birch_bees");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> superBirchBees0002() {
            return get("super_birch_bees_0002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesGrove() {
            return get("trees_grove");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesMeadow() {
            return get("trees_meadow");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> underwaterMagma() {
            return get("underwater_magma");
        }

    }

    static class CommandsImpl extends Minecraft1170PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> jfr() {
            return get("jfr");
        }

    }

    static class ImagesImpl extends Minecraft1170PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> fontAsciillager() {
            return get("textures/font/asciillager.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscOtherside() {
            return get("textures/item/music_disc_otherside.png");
        }

    }

    static class ModelsImpl extends Minecraft1170PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockLight00() {
            return get("models/block/light_00.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight01() {
            return get("models/block/light_01.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight02() {
            return get("models/block/light_02.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight03() {
            return get("models/block/light_03.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight04() {
            return get("models/block/light_04.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight05() {
            return get("models/block/light_05.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight06() {
            return get("models/block/light_06.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight07() {
            return get("models/block/light_07.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight08() {
            return get("models/block/light_08.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight09() {
            return get("models/block/light_09.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight10() {
            return get("models/block/light_10.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight11() {
            return get("models/block/light_11.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight12() {
            return get("models/block/light_12.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight13() {
            return get("models/block/light_13.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight14() {
            return get("models/block/light_14.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight15() {
            return get("models/block/light_15.json");
        }

        @Override
        public @Nullable Resource<Model> itemMusicDiscOtherside() {
            return get("models/item/music_disc_otherside.json");
        }

    }

    static class FontsImpl extends Minecraft110PlatformImpl.FontsImpl implements Fonts {

        public FontsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Font> illageralt() {
            return get("font/illageralt.json");
        }

    }

    static class LanguagesImpl extends Minecraft1170PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> ryUa() {
            return get("lang/ry_ua.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1170PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag animalsSpawnableOn() {
            return Feature.Tag.of("minecraft", "animals_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag axolotlsSpawnableOn() {
            return Feature.Tag.of("minecraft", "axolotls_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag azaleaGrowsOn() {
            return Feature.Tag.of("minecraft", "azalea_grows_on");
        }

        @Override
        public @NotNull Feature.Tag azaleaRootReplaceable() {
            return Feature.Tag.of("minecraft", "azalea_root_replaceable");
        }

        @Override
        public @NotNull Feature.Tag bigDripleafPlaceable() {
            return Feature.Tag.of("minecraft", "big_dripleaf_placeable");
        }

        @Override
        public @NotNull Feature.Tag foxesSpawnableOn() {
            return Feature.Tag.of("minecraft", "foxes_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag goatsSpawnableOn() {
            return Feature.Tag.of("minecraft", "goats_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag lavaPoolStoneCannotReplace() {
            return Feature.Tag.of("minecraft", "lava_pool_stone_cannot_replace");
        }

        @Override
        public @NotNull Feature.Tag mooshroomsSpawnableOn() {
            return Feature.Tag.of("minecraft", "mooshrooms_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag parrotsSpawnableOn() {
            return Feature.Tag.of("minecraft", "parrots_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag polarBearsSpawnableOnInFrozenOcean() {
            return Feature.Tag.of("minecraft", "polar_bears_spawnable_on_alternate");
        }

        @Override
        public @NotNull Feature.Tag rabbitsSpawnableOn() {
            return Feature.Tag.of("minecraft", "rabbits_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag replaceablePlants() {
            return Feature.Tag.of("minecraft", "replaceable_plants");
        }

        @Override
        public @NotNull Feature.Tag terracotta() {
            return Feature.Tag.of("minecraft", "terracotta");
        }

        @Override
        public @NotNull Feature.Tag wolvesSpawnableOn() {
            return Feature.Tag.of("minecraft", "wolves_spawnable_on");
        }

    }

    static class ItemTagsImpl extends Minecraft1170PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag dirt() {
            return Feature.Tag.of("minecraft", "dirt");
        }

        @Override
        public @NotNull Feature.Tag terracotta() {
            return Feature.Tag.of("minecraft", "terracotta");
        }

    }

    static class SpawnCategoriesImpl extends Minecraft1170PlatformImpl.SpawnCategoriesImpl implements SpawnCategories {

        public SpawnCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> axolotls() {
            return this.nexo.createKey("minecraft", "axolotls");
        }

    }

}
