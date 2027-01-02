package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1144Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftColors;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1144PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1144Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1140Platform.Blocks blocks;
    private @Nullable Minecraft1140Platform.Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1140Platform.Entities entities;
    private @Nullable Minecraft1140Platform.Sounds sounds;
    private @Nullable Minecraft1140Platform.Particles particles;
    private @Nullable Minecraft1140Platform.Loots loots;
    private @Nullable Minecraft1140Platform.Biomes biomes;
    private @Nullable Minecraft1140Platform.Decorations decorations;
    private @Nullable Minecraft1140Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1140Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Minecraft1140Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Minecraft1140Platform.Images images;
    private @Nullable Minecraft1140Platform.Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft1140Platform.Languages languages;
    private @Nullable Minecraft1140Platform.BlockTags blockTags;
    private @Nullable Minecraft1140Platform.ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable Minecraft1140Platform.EntityTags entityTags;
    private @Nullable Minecraft1140Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft1130Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable Minecraft1130Platform.BiomeColors biomeColors;
    private @Nullable Minecraft172Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft1140Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft180Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Colors colors;

    public Minecraft1144PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.14.4";
    }

    @Override
    public int dataVersion() {
        return 1976;
    }

    @Override
    public int assetVersion() {
        return 4;
    }

    @Override
    public @NotNull Minecraft1140Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1140PlatformImpl.BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Minecraft1140Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft1140PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1140PlatformImpl.EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Minecraft1140Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft1140PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft1140Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1140PlatformImpl.ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Minecraft1140Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1140PlatformImpl.LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Minecraft1140Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1140PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1140Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1140PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1140Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1140PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1140PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1140PlatformImpl.PropertiesImpl(this.nexo);
        }
        return this.properties;
    }

    @Override
    public @NotNull Minecraft180Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft180PlatformImpl.ShadersImpl(this.nexo);
        }
        return this.shaders;
    }

    @Override
    public @NotNull Minecraft1140Platform.Images images() {
        if (this.images == null) {
            this.images = new Minecraft1140PlatformImpl.ImagesImpl(this.nexo);
        }
        return this.images;
    }

    @Override
    public @NotNull Minecraft1140Platform.Models models() {
        if (this.models == null) {
            this.models = new Minecraft1140PlatformImpl.ModelsImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1140PlatformImpl.LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Minecraft1140Platform.BlockTags blockTags() {
        if (this.blockTags == null) {
            this.blockTags = new Minecraft1140PlatformImpl.BlockTagsImpl();
        }
        return this.blockTags;
    }

    @Override
    public @NotNull Minecraft1140Platform.ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new Minecraft1140PlatformImpl.ItemTagsImpl();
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
    public @NotNull Minecraft1140Platform.EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new Minecraft1140PlatformImpl.EntityTagsImpl();
        }
        return this.entityTags;
    }

    @Override
    public @NotNull Minecraft1140Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft1140PlatformImpl.RecipeTagsImpl();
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
    public @NotNull Minecraft1130Platform.BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new Minecraft1130PlatformImpl.BlockShapesImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft1140PlatformImpl.SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull Minecraft180Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft180PlatformImpl.RenderLayersImpl(this.nexo);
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
    public @NotNull Colors colors() {
        if (this.colors == null) {
            this.colors = new ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(676, Minecraft1140PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(877, Minecraft1140PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(102, Minecraft1140PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(794, Minecraft1140PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(56, Minecraft1140PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(751, Minecraft1140PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(75, Minecraft1140PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(123, Minecraft1140PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(15, Minecraft1140PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(70, Minecraft1140PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(924, Minecraft1140PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> blockTags = new HashMap<>();
        blockTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.BLOCK, Map.copyOf(blockTags));
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class ColorsImpl extends Minecraft1140PlatformImpl.ColorsImpl implements Colors {

        @Override
        public @Nullable Color clayMap() {
            return MinecraftColors.resolve("clay_map");
        }

        @Override
        public @Nullable Color colorBlackMap() {
            return MinecraftColors.resolve("color_black_map");
        }

        @Override
        public @Nullable Color colorBlueMap() {
            return MinecraftColors.resolve("color_blue_map");
        }

        @Override
        public @Nullable Color colorBrownMap() {
            return MinecraftColors.resolve("color_brown_map");
        }

        @Override
        public @Nullable Color colorCyanMap() {
            return MinecraftColors.resolve("color_cyan_map");
        }

        @Override
        public @Nullable Color colorGrayMap() {
            return MinecraftColors.resolve("color_gray_map");
        }

        @Override
        public @Nullable Color colorGreenMap() {
            return MinecraftColors.resolve("color_green_map");
        }

        @Override
        public @Nullable Color colorLightBlueMap() {
            return MinecraftColors.resolve("color_light_blue_map");
        }

        @Override
        public @Nullable Color colorLightGrayMap() {
            return MinecraftColors.resolve("color_light_gray_map");
        }

        @Override
        public @Nullable Color colorLightGreenMap() {
            return MinecraftColors.resolve("color_light_green_map");
        }

        @Override
        public @Nullable Color colorMagentaMap() {
            return MinecraftColors.resolve("color_magenta_map");
        }

        @Override
        public @Nullable Color colorOrangeMap() {
            return MinecraftColors.resolve("color_orange_map");
        }

        @Override
        public @Nullable Color colorPinkMap() {
            return MinecraftColors.resolve("color_pink_map");
        }

        @Override
        public @Nullable Color colorPurpleMap() {
            return MinecraftColors.resolve("color_purple_map");
        }

        @Override
        public @Nullable Color colorRedMap() {
            return MinecraftColors.resolve("color_red_map");
        }

        @Override
        public @Nullable Color colorYellowMap() {
            return MinecraftColors.resolve("color_yellow_map");
        }

        @Override
        public @Nullable Color diamondMap() {
            return MinecraftColors.resolve("diamond_map");
        }

        @Override
        public @Nullable Color dirtMap() {
            return MinecraftColors.resolve("dirt_map");
        }

        @Override
        public @Nullable Color emeraldMap() {
            return MinecraftColors.resolve("emerald_map");
        }

        @Override
        public @Nullable Color fireMap() {
            return MinecraftColors.resolve("fire_map");
        }

        @Override
        public @Nullable Color goldMap() {
            return MinecraftColors.resolve("gold_map");
        }

        @Override
        public @Nullable Color grassMap() {
            return MinecraftColors.resolve("grass_map");
        }

        @Override
        public @Nullable Color iceMap() {
            return MinecraftColors.resolve("ice_map");
        }

        @Override
        public @Nullable Color lapisMap() {
            return MinecraftColors.resolve("lapis_map");
        }

        @Override
        public @Nullable Color metalMap() {
            return MinecraftColors.resolve("metal_map");
        }

        @Override
        public @Nullable Color netherMap() {
            return MinecraftColors.resolve("nether_map");
        }

        @Override
        public @Nullable Color plantMap() {
            return MinecraftColors.resolve("plant_map");
        }

        @Override
        public @Nullable Color podzolMap() {
            return MinecraftColors.resolve("podzol_map");
        }

        @Override
        public @Nullable Color quartzMap() {
            return MinecraftColors.resolve("quartz_map");
        }

        @Override
        public @Nullable Color sandMap() {
            return MinecraftColors.resolve("sand_map");
        }

        @Override
        public @Nullable Color snowMap() {
            return MinecraftColors.resolve("snow_map");
        }

        @Override
        public @Nullable Color stoneMap() {
            return MinecraftColors.resolve("stone_map");
        }

        @Override
        public @Nullable Color terracottaBlackMap() {
            return MinecraftColors.resolve("terracotta_black_map");
        }

        @Override
        public @Nullable Color terracottaBlueMap() {
            return MinecraftColors.resolve("terracotta_blue_map");
        }

        @Override
        public @Nullable Color terracottaBrownMap() {
            return MinecraftColors.resolve("terracotta_brown_map");
        }

        @Override
        public @Nullable Color terracottaCyanMap() {
            return MinecraftColors.resolve("terracotta_cyan_map");
        }

        @Override
        public @Nullable Color terracottaGrayMap() {
            return MinecraftColors.resolve("terracotta_gray_map");
        }

        @Override
        public @Nullable Color terracottaGreenMap() {
            return MinecraftColors.resolve("terracotta_green_map");
        }

        @Override
        public @Nullable Color terracottaLightBlueMap() {
            return MinecraftColors.resolve("terracotta_light_blue_map");
        }

        @Override
        public @Nullable Color terracottaLightGrayMap() {
            return MinecraftColors.resolve("terracotta_light_gray_map");
        }

        @Override
        public @Nullable Color terracottaLightGreenMap() {
            return MinecraftColors.resolve("terracotta_light_green_map");
        }

        @Override
        public @Nullable Color terracottaMagentaMap() {
            return MinecraftColors.resolve("terracotta_magenta_map");
        }

        @Override
        public @Nullable Color terracottaOrangeMap() {
            return MinecraftColors.resolve("terracotta_orange_map");
        }

        @Override
        public @Nullable Color terracottaPinkMap() {
            return MinecraftColors.resolve("terracotta_pink_map");
        }

        @Override
        public @Nullable Color terracottaPurpleMap() {
            return MinecraftColors.resolve("terracotta_purple_map");
        }

        @Override
        public @Nullable Color terracottaRedMap() {
            return MinecraftColors.resolve("terracotta_red_map");
        }

        @Override
        public @Nullable Color terracottaWhiteMap() {
            return MinecraftColors.resolve("terracotta_white_map");
        }

        @Override
        public @Nullable Color terracottaYellowMap() {
            return MinecraftColors.resolve("terracotta_yellow_map");
        }

        @Override
        public @Nullable Color waterMap() {
            return MinecraftColors.resolve("water_map");
        }

        @Override
        public @Nullable Color woodMap() {
            return MinecraftColors.resolve("wood_map");
        }

        @Override
        public @Nullable Color woolMap() {
            return MinecraftColors.resolve("wool_map");
        }

    }

}
