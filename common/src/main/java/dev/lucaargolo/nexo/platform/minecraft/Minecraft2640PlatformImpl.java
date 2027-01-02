package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1216Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1219Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2610Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2620Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2630Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2640Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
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

public final class Minecraft2640PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft2640Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft2630Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft2630Platform.Commands commands;
    private @Nullable Data data;
    private @Nullable Minecraft2620Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable Minecraft2630Platform.RecipeTags recipeTags;
    private @Nullable BiomeTags biomeTags;
    private @Nullable Minecraft2630Platform.StructureTags structureTags;
    private @Nullable Minecraft1160Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft1216Platform.SoundChannels soundChannels;
    private @Nullable Minecraft1215Platform.BiomeColors biomeColors;
    private @Nullable Minecraft1160Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft1180Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft2610Platform.RenderLayers renderLayers;
    private @Nullable Minecraft1219Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Colors colors;

    public Minecraft2640PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "26.4";
    }

    @Override
    public int dataVersion() {
        return 5136;
    }

    @Override
    public int assetVersion() {
        return 104;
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
    public @NotNull Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new FluidsImpl(this.nexo);
        }
        return this.fluids;
    }

    @Override
    public @NotNull Minecraft1193Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft1193PlatformImpl.ItemCategoriesImpl(this.nexo);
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
    public @NotNull Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft2630Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft2630PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft2630Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft2630PlatformImpl.CommandsImpl(this.nexo);
        }
        return this.commands;
    }

    @Override
    public @NotNull Data data() {
        if (this.data == null) {
            this.data = new DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Minecraft2620Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft2620PlatformImpl.AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Properties properties() {
        if (this.properties == null) {
            this.properties = new PropertiesImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new Minecraft1180PlatformImpl.FontsImpl(this.nexo);
        }
        return this.fonts;
    }

    @Override
    public @NotNull Minecraft1193Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1193PlatformImpl.LanguagesImpl(this.nexo);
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
    public @NotNull FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new FluidTagsImpl();
        }
        return this.fluidTags;
    }

    @Override
    public @NotNull EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new EntityTagsImpl();
        }
        return this.entityTags;
    }

    @Override
    public @NotNull Minecraft2630Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft2630PlatformImpl.RecipeTagsImpl();
        }
        return this.recipeTags;
    }

    @Override
    public @NotNull BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft2630Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft2630PlatformImpl.StructureTagsImpl();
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
    public @NotNull Minecraft1216Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft1216PlatformImpl.SoundChannelsImpl(this.nexo);
        }
        return this.soundChannels;
    }

    @Override
    public @NotNull Minecraft1215Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft1215PlatformImpl.BiomeColorsImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft1180PlatformImpl.SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull Minecraft2610Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft2610PlatformImpl.RenderLayersImpl(this.nexo);
        }
        return this.renderLayers;
    }

    @Override
    public @NotNull Minecraft1219Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft1219PlatformImpl.ModelTransformsImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1219PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1219PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(3, Minecraft2640PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(127, Minecraft1215PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1604, Minecraft2640PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(108, Minecraft2640PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1219PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(229, Minecraft1215PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1798, Minecraft2640PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyFluidsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyFluidsMap(map);
        removeAll(map, "flowing_lava", "flowing_water");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1216PlatformImpl.applySoundsMap(map);
        removeAll(map, "intentionally_empty");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyParticlesMap(map);
        removeAll(map, "item_snowball");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft2630PlatformImpl.applyDataMap(map);
        removeAll(map,
                "flowing_lava/falling", "flowing_lava/level", "flowing_water/falling", "flowing_water/level", "fluid/flowing_lava/falling", "fluid/flowing_lava/level", "fluid/flowing_water/falling", "fluid/flowing_water/level",
                "fluid/lava/falling", "fluid/water/falling", "lava/falling", "water/falling"
        );
    }

    static class BlocksImpl extends Minecraft2630PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brittleIce() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brittle_ice"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calcitePillar() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_pillar"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calciteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calciteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calciteWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledPackedIce() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_packed_ice"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledSoulshale() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_soulshale"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> iceCrystal() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "ice_crystal"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> icicle() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "icicle"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedIceBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedIceBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedIceBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedIceBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalcite() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snowBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snowBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snowBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snowBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_bricks"));
        }

    }

    static class ItemsImpl extends Minecraft2630PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brittleIce() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brittle_ice"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calcitePillar() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_pillar"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calciteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calciteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calciteWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledPackedIce() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_packed_ice"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledSoulshale() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_soulshale"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> frostbiteSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "frostbite_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> iceBall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ice_ball"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> iceCrystal() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ice_crystal"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> icicle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "icicle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscFlurry() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_flurry"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedIceBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedIceBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedIceBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedIceBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalcite() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_bricks"));
        }

    }

    static class FluidsImpl extends Minecraft1130PlatformImpl.FluidsImpl implements Fluids {

        public FluidsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class EntitiesImpl extends Minecraft2630PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> frostbite() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "frostbite"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> iceBall() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "ice_ball"));
        }

    }

    static class SoundsImpl extends Minecraft2630PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBlueIceBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.blue_ice.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBlueIceFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.blue_ice.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBlueIceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.blue_ice.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBlueIcePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.blue_ice.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBlueIceStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.blue_ice.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBrittleIceBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBrittleIceCrack() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.crack"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBrittleIceFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBrittleIceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBrittleIcePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBrittleIceStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.chiseled_soulshale.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.chiseled_soulshale.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.chiseled_soulshale.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledSoulshalePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.chiseled_soulshale.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.chiseled_soulshale.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrostedIceBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.frosted_ice.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrostedIceFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.frosted_ice.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrostedIceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.frosted_ice.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrostedIcePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.frosted_ice.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrostedIceStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.frosted_ice.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIcePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceCrystalAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceCrystalBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceCrystalFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceCrystalHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceCrystalPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIceCrystalStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIcicleBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIcicleFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIcicleHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIcicleLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIciclePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIcicleStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPackedIceBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.packed_ice.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPackedIceFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.packed_ice.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPackedIceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.packed_ice.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPackedIcePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.packed_ice.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPackedIceStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.packed_ice.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityChickenPickyStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.chicken_picky.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDrownedConvertedToZombie() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.drowned.converted_to_zombie"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrostbiteAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrostbiteConvertedToZombie() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.converted_to_zombie"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrostbiteDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrostbiteHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrostbiteStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrostbiteThrow() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.throw"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIceBallBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ice_ball.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIceBallThrow() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ice_ball.throw"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateFrostbite() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.frostbite"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieConvertedToFrostbite() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie.converted_to_frostbite"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieNautilusRiding() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.riding"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eventMobEffectFreezing() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "event.mob_effect.freezing"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscFlurry() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc.flurry"));
        }

    }

    static class ParticlesImpl extends Minecraft2630PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> freezing() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "freezing"));
        }

    }

    static class LootsImpl extends Minecraft2630PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrittleIce() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brittle_ice"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCalcitePillar() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/calcite_pillar"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCalciteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCalciteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCalciteWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledPackedIce() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chiseled_packed_ice"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledSoulshale() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chiseled_soulshale"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksIceCrystal() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/ice_crystal"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksIcicle() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/icicle"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPackedIceBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/packed_ice_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPackedIceBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/packed_ice_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPackedIceBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/packed_ice_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPackedIceBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/packed_ice_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCalcite() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCalciteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCalciteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCalciteWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSnowBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/snow_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSnowBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/snow_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSnowBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/snow_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSnowBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/snow_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesFrostbite() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/frostbite"));
        }

    }

    static class BiomesImpl extends Minecraft2630PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> iceCaves() {
            return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "ice_caves"));
        }

    }

    static class DecorationsImpl extends Minecraft2630PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreAndesiteLower() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_andesite_lower"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreAndesiteUpper() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_andesite_upper"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreCoalLower() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_coal_lower"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreCoalUpper() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_coal_upper"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreCopper() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_copper"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamond() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondBuried() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond_buried"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondLarge() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond_large"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondMedium() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond_medium"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDioriteLower() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diorite_lower"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDioriteUpper() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diorite_upper"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreGold() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_gold"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreGoldLower() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_gold_lower"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreGravel() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_gravel"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreIronMiddle() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_iron_middle"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreIronSmall() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_iron_small"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreIronUpper() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_iron_upper"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreLapis() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_lapis"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreLapisBuried() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_lapis_buried"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreRedstone() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_redstone"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreRedstoneLower() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_redstone_lower"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCrevasse() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_crevasse"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCrystals() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_crystals"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> icicleCluster() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "icicle_cluster"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> largeIcicle() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "large_icicle"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> snowLayers() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "snow_layers"));
        }

    }

    static class DataImpl extends Minecraft2630PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> dispenseBehavior() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dispense_behavior"));
        }

    }

    static class PropertiesImpl extends Minecraft2630PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brittleIceAge() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brittle_ice/age"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calcitePillarAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_pillar/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fluidLavaLevel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fluid/lava/level"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fluidLavaSource() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fluid/lava/source"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fluidWaterLevel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fluid/water/level"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fluidWaterSource() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fluid/water/source"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> iceCrystalFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ice_crystal/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> iceCrystalWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ice_crystal/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> icicleAttached() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle/attached"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> icicleThickness() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle/thickness"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> icicleVerticalDirection() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle/vertical_direction"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> icicleWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jukeboxPlaylistMode() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jukebox/playlist_mode"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lavaSource() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lava/source"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waterSource() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "water/source"));
        }

    }

    static class ShadersImpl extends Minecraft2630PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> blitClouds() {
            return get("shaders/core/blit_clouds");
        }

        @Override
        public @Nullable Resource<Shader> blitDepthBounds() {
            return get("shaders/core/blit_depth_bounds");
        }

        @Override
        public @Nullable Resource<Shader> screentriangle() {
            return get("shaders/core/screentriangle");
        }

        @Override
        public @Nullable Resource<Shader> skyOccluder() {
            return get("shaders/core/sky_occluder");
        }

    }

    static class ImagesImpl extends Minecraft2630PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockBrittleIce0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBrittleIce1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBrittleIce2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBrittleIce3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCalcitePillarSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCalcitePillarTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockChiseledPackedIce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockChiseledSoulshale() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIceCrystal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIcicleBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIcicleFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIcicleMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIcicleSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIcicleTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIcicleTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIcicleTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockJukeboxBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPackedIceBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPolishedCalcite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPolishedCalciteBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPolishedCalciteSlabSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSnowBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieFrostbite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieFrostbiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieFrostbiteOuterLayer() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsBackgroundLight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsPresenceAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsPresenceLimited() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsPresenceNone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsProfile() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsProfileHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsSortAlphabetical() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsSortPresence() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsTab() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsTabFocused() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsTabHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsTabSelected() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPauseMenuFeedback() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPauseMenuOtherPlayers() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookSlotHighlightBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookSlotHighlightFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetLoading() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFrostbiteSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemIceBall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemIceCrystal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemIcicle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscFlurry() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobEffectFreezing() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleFreezing0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleFreezing1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleFreezing2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleFreezing3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleFreezing4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleFreezing5() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft2630PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockBrittleIce0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrittleIce1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrittleIce2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrittleIce3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalcitePillar() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalcitePillarHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalciteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalciteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalciteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalciteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalciteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalciteWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalciteWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalciteWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCalciteWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockChiseledPackedIce() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockChiseledSoulshale() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIceCrystal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIcicleBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIcicleBaseBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIcicleBaseFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIcicleBaseMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIcicleBaseTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIcicleBaseTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIcicleFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIcicleMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIcicleTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIcicleTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPackedIceBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPackedIceBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPackedIceBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPackedIceBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPackedIceBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPackedIceBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPackedIceBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPackedIceBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPackedIceBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPackedIceBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalcite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteSlabDouble() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCalciteWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSnowBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSnowBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSnowBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSnowBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSnowBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSnowBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSnowBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSnowBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSnowBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSnowBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateIcicle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateIcicleBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemFrostbiteSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIceBall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIceCrystal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIcicle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMusicDiscFlurry() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft2630PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag faceOccludingIceBlocks() {
            return Feature.Tag.of("minecraft", "face_occluding_ice_blocks");
        }

        @Override
        public @NotNull Feature.Tag iceCaveOreReplaceables() {
            return Feature.Tag.of("minecraft", "ice_cave_ore_replaceables");
        }

        @Override
        public @NotNull Feature.Tag iceCrevasseReplaceables() {
            return Feature.Tag.of("minecraft", "ice_crevasse_replaceables");
        }

        @Override
        public @NotNull Feature.Tag jukeboxContainers() {
            return Feature.Tag.of("minecraft", "jukebox_containers");
        }

        @Override
        public @NotNull Feature.Tag largeIcicleReplaceable() {
            return Feature.Tag.of("minecraft", "large_icicle_replaceable");
        }

        @Override
        public @NotNull Feature.Tag meltsIcicleAbove() {
            return Feature.Tag.of("minecraft", "melts_icicle_above");
        }

        @Override
        public @NotNull Feature.Tag pathfindingAvoidInAir() {
            return Feature.Tag.of("minecraft", "pathfinding/avoid_in_air");
        }

        @Override
        public @NotNull Feature.Tag pathfindingDamageCautious() {
            return Feature.Tag.of("minecraft", "pathfinding/damage_cautious");
        }

        @Override
        public @NotNull Feature.Tag pathfindingDamaging() {
            return Feature.Tag.of("minecraft", "pathfinding/damaging");
        }

        @Override
        public @NotNull Feature.Tag pathfindingDropDown() {
            return Feature.Tag.of("minecraft", "pathfinding/drop_down");
        }

        @Override
        public @NotNull Feature.Tag pathfindingLeaves() {
            return Feature.Tag.of("minecraft", "pathfinding/leaves");
        }

        @Override
        public @NotNull Feature.Tag pathfindingOpen() {
            return Feature.Tag.of("minecraft", "pathfinding/open");
        }

        @Override
        public @NotNull Feature.Tag pathfindingPowderSnow() {
            return Feature.Tag.of("minecraft", "pathfinding/powder_snow");
        }

        @Override
        public @NotNull Feature.Tag pathfindingRails() {
            return Feature.Tag.of("minecraft", "pathfinding/rails");
        }

        @Override
        public @NotNull Feature.Tag pathfindingSticky() {
            return Feature.Tag.of("minecraft", "pathfinding/sticky");
        }

        @Override
        public @NotNull Feature.Tag triggersAmbientIceBlockSounds() {
            return Feature.Tag.of("minecraft", "triggers_ambient_ice_block_sounds");
        }

        @Override
        public @NotNull Feature.Tag triggersAmbientIceCrystalSounds() {
            return Feature.Tag.of("minecraft", "triggers_ambient_ice_crystal_sounds");
        }

        @Override
        public @NotNull Feature.Tag wallSideShapeOverride() {
            return Feature.Tag.of("minecraft", "wall_side_shape_override");
        }

    }

    static class ItemTagsImpl extends Minecraft2630PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag frostbitePreferredWeapons() {
            return Feature.Tag.of("minecraft", "frostbite_preferred_weapons");
        }

        @Override
        public @NotNull Feature.Tag jukeboxContainers() {
            return Feature.Tag.of("minecraft", "jukebox_containers");
        }

        @Override
        public @NotNull Feature.Tag knocksBackPlayersEvenWithZeroDamage() {
            return Feature.Tag.of("minecraft", "knocks_back_players_even_with_zero_damage");
        }

        @Override
        public @NotNull Feature.Tag sheepWoolDyes() {
            return Feature.Tag.of("minecraft", "sheep_wool_dyes");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeCold() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/cold");
        }

    }

    static class FluidTagsImpl extends Minecraft2630PlatformImpl.FluidTagsImpl implements FluidTags {

        @Override
        public @NotNull Feature.Tag swimmable() {
            return Feature.Tag.of("minecraft", "swimmable");
        }

    }

    static class EntityTagsImpl extends Minecraft2630PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag doesNotBreakBrittleIce() {
            return Feature.Tag.of("minecraft", "does_not_break_brittle_ice");
        }

        @Override
        public @NotNull Feature.Tag immuneToFreezing() {
            return Feature.Tag.of("minecraft", "immune_to_freezing");
        }

        @Override
        public @NotNull Feature.Tag immuneToPoison() {
            return Feature.Tag.of("minecraft", "immune_to_poison");
        }

        @Override
        public @NotNull Feature.Tag immuneToRegeneration() {
            return Feature.Tag.of("minecraft", "immune_to_regeneration");
        }

        @Override
        public @NotNull Feature.Tag immuneToWeakness() {
            return Feature.Tag.of("minecraft", "immune_to_weakness");
        }

        @Override
        public @NotNull Feature.Tag immuneToWither() {
            return Feature.Tag.of("minecraft", "immune_to_wither");
        }

    }

    static class BiomeTagsImpl extends Minecraft2630PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag generatedInBelowZeroRetrogen() {
            return Feature.Tag.of("minecraft", "generated_in_below_zero_retrogen");
        }

        @Override
        public @NotNull Feature.Tag isCave() {
            return Feature.Tag.of("minecraft", "is_cave");
        }

        @Override
        public @NotNull Feature.Tag spawnsColdVariantsUnderground() {
            return Feature.Tag.of("minecraft", "spawns_cold_variants_underground");
        }

    }

    static class ColorsImpl implements Colors {

        @Override
        public @Nullable Color aquaText() {
            return MinecraftColors.resolve("aqua_text");
        }

        @Override
        public @Nullable Color blackDye() {
            return MinecraftColors.resolve("black_dye");
        }

        @Override
        public @Nullable Color blackFirework() {
            return MinecraftColors.resolve("black_firework");
        }

        @Override
        public @Nullable Color blackText() {
            return MinecraftColors.resolve("black_text");
        }

        @Override
        public @Nullable Color blueDye() {
            return MinecraftColors.resolve("blue_dye");
        }

        @Override
        public @Nullable Color blueFirework() {
            return MinecraftColors.resolve("blue_firework");
        }

        @Override
        public @Nullable Color blueText() {
            return MinecraftColors.resolve("blue_text");
        }

        @Override
        public @Nullable Color brownDye() {
            return MinecraftColors.resolve("brown_dye");
        }

        @Override
        public @Nullable Color brownFirework() {
            return MinecraftColors.resolve("brown_firework");
        }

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
        public @Nullable Color crimsonHyphaeMap() {
            return MinecraftColors.resolve("crimson_hyphae_map");
        }

        @Override
        public @Nullable Color crimsonNyliumMap() {
            return MinecraftColors.resolve("crimson_nylium_map");
        }

        @Override
        public @Nullable Color crimsonStemMap() {
            return MinecraftColors.resolve("crimson_stem_map");
        }

        @Override
        public @Nullable Color cyanDye() {
            return MinecraftColors.resolve("cyan_dye");
        }

        @Override
        public @Nullable Color cyanFirework() {
            return MinecraftColors.resolve("cyan_firework");
        }

        @Override
        public @Nullable Color darkAquaText() {
            return MinecraftColors.resolve("dark_aqua_text");
        }

        @Override
        public @Nullable Color darkBlueText() {
            return MinecraftColors.resolve("dark_blue_text");
        }

        @Override
        public @Nullable Color darkGrayText() {
            return MinecraftColors.resolve("dark_gray_text");
        }

        @Override
        public @Nullable Color darkGreenText() {
            return MinecraftColors.resolve("dark_green_text");
        }

        @Override
        public @Nullable Color darkPurpleText() {
            return MinecraftColors.resolve("dark_purple_text");
        }

        @Override
        public @Nullable Color darkRedText() {
            return MinecraftColors.resolve("dark_red_text");
        }

        @Override
        public @Nullable Color deepslateMap() {
            return MinecraftColors.resolve("deepslate_map");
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
        public @Nullable Color glowLichenMap() {
            return MinecraftColors.resolve("glow_lichen_map");
        }

        @Override
        public @Nullable Color goldMap() {
            return MinecraftColors.resolve("gold_map");
        }

        @Override
        public @Nullable Color goldText() {
            return MinecraftColors.resolve("gold_text");
        }

        @Override
        public @Nullable Color grassMap() {
            return MinecraftColors.resolve("grass_map");
        }

        @Override
        public @Nullable Color grayDye() {
            return MinecraftColors.resolve("gray_dye");
        }

        @Override
        public @Nullable Color grayFirework() {
            return MinecraftColors.resolve("gray_firework");
        }

        @Override
        public @Nullable Color grayText() {
            return MinecraftColors.resolve("gray_text");
        }

        @Override
        public @Nullable Color greenDye() {
            return MinecraftColors.resolve("green_dye");
        }

        @Override
        public @Nullable Color greenFirework() {
            return MinecraftColors.resolve("green_firework");
        }

        @Override
        public @Nullable Color greenText() {
            return MinecraftColors.resolve("green_text");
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
        public @Nullable Color lightBlueDye() {
            return MinecraftColors.resolve("light_blue_dye");
        }

        @Override
        public @Nullable Color lightBlueFirework() {
            return MinecraftColors.resolve("light_blue_firework");
        }

        @Override
        public @Nullable Color lightGrayDye() {
            return MinecraftColors.resolve("light_gray_dye");
        }

        @Override
        public @Nullable Color lightGrayFirework() {
            return MinecraftColors.resolve("light_gray_firework");
        }

        @Override
        public @Nullable Color lightPurpleText() {
            return MinecraftColors.resolve("light_purple_text");
        }

        @Override
        public @Nullable Color limeDye() {
            return MinecraftColors.resolve("lime_dye");
        }

        @Override
        public @Nullable Color limeFirework() {
            return MinecraftColors.resolve("lime_firework");
        }

        @Override
        public @Nullable Color magentaDye() {
            return MinecraftColors.resolve("magenta_dye");
        }

        @Override
        public @Nullable Color magentaFirework() {
            return MinecraftColors.resolve("magenta_firework");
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
        public @Nullable Color orangeDye() {
            return MinecraftColors.resolve("orange_dye");
        }

        @Override
        public @Nullable Color orangeFirework() {
            return MinecraftColors.resolve("orange_firework");
        }

        @Override
        public @Nullable Color pinkDye() {
            return MinecraftColors.resolve("pink_dye");
        }

        @Override
        public @Nullable Color pinkFirework() {
            return MinecraftColors.resolve("pink_firework");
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
        public @Nullable Color purpleDye() {
            return MinecraftColors.resolve("purple_dye");
        }

        @Override
        public @Nullable Color purpleFirework() {
            return MinecraftColors.resolve("purple_firework");
        }

        @Override
        public @Nullable Color quartzMap() {
            return MinecraftColors.resolve("quartz_map");
        }

        @Override
        public @Nullable Color rawIronMap() {
            return MinecraftColors.resolve("raw_iron_map");
        }

        @Override
        public @Nullable Color redDye() {
            return MinecraftColors.resolve("red_dye");
        }

        @Override
        public @Nullable Color redFirework() {
            return MinecraftColors.resolve("red_firework");
        }

        @Override
        public @Nullable Color redText() {
            return MinecraftColors.resolve("red_text");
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
        public @Nullable Color warpedHyphaeMap() {
            return MinecraftColors.resolve("warped_hyphae_map");
        }

        @Override
        public @Nullable Color warpedNyliumMap() {
            return MinecraftColors.resolve("warped_nylium_map");
        }

        @Override
        public @Nullable Color warpedStemMap() {
            return MinecraftColors.resolve("warped_stem_map");
        }

        @Override
        public @Nullable Color warpedWartBlockMap() {
            return MinecraftColors.resolve("warped_wart_block_map");
        }

        @Override
        public @Nullable Color waterMap() {
            return MinecraftColors.resolve("water_map");
        }

        @Override
        public @Nullable Color whiteDye() {
            return MinecraftColors.resolve("white_dye");
        }

        @Override
        public @Nullable Color whiteFirework() {
            return MinecraftColors.resolve("white_firework");
        }

        @Override
        public @Nullable Color whiteText() {
            return MinecraftColors.resolve("white_text");
        }

        @Override
        public @Nullable Color woodMap() {
            return MinecraftColors.resolve("wood_map");
        }

        @Override
        public @Nullable Color woolMap() {
            return MinecraftColors.resolve("wool_map");
        }

        @Override
        public @Nullable Color yellowDye() {
            return MinecraftColors.resolve("yellow_dye");
        }

        @Override
        public @Nullable Color yellowFirework() {
            return MinecraftColors.resolve("yellow_firework");
        }

        @Override
        public @Nullable Color yellowText() {
            return MinecraftColors.resolve("yellow_text");
        }

    }

}
