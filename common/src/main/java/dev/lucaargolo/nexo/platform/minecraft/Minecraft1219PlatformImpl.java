package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1210Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1214Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1216Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1219Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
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

public final class Minecraft1219PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1219Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1214Platform.Biomes biomes;
    private @Nullable Minecraft1215Platform.Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft1215Platform.Data data;
    private @Nullable Minecraft1216Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft1215Platform.BiomeTags biomeTags;
    private @Nullable Minecraft1215Platform.StructureTags structureTags;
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
    private @Nullable Minecraft1160Platform.RenderLayers renderLayers;
    private @Nullable ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1219PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.9";
    }

    @Override
    public int dataVersion() {
        return 4554;
    }

    @Override
    public int assetVersion() {
        return 69;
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
    public @NotNull Minecraft1130Platform.Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new Minecraft1130PlatformImpl.FluidsImpl(this.nexo);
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
    public @NotNull Minecraft1214Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1214PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1215Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1215PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1210Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1210PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1215Platform.Data data() {
        if (this.data == null) {
            this.data = new Minecraft1215PlatformImpl.DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Minecraft1216Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1216PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft1130Platform.FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new Minecraft1130PlatformImpl.FluidTagsImpl();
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
    public @NotNull Minecraft1160Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft1160PlatformImpl.RecipeTagsImpl();
        }
        return this.recipeTags;
    }

    @Override
    public @NotNull Minecraft1215Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft1215PlatformImpl.BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft1215Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft1215PlatformImpl.StructureTagsImpl();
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
    public @NotNull Minecraft1160Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft1160PlatformImpl.RenderLayersImpl(this.nexo);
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
    public @NotNull Minecraft1170Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1170PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1219PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1219PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(127, Minecraft1215PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1605, Minecraft1216PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1219PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(229, Minecraft1215PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1811, Minecraft1219PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyBlocksMap(map);
        removeAll(map, "chain");
        map.put("iron_chain", "chain");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1210PlatformImpl.applyItemsMap(map);
        removeAll(map, "chain");
        map.put("iron_chain", "chain");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyLootsMap(map);
        removeAll(map, "blocks/chain");
        map.put("blocks/iron_chain", "blocks/chain");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1215PlatformImpl.applyDataMap(map);
        removeAll(map, "chain/axis", "chain/waterlogged");
        map.put("iron_chain/axis", "chain/axis");
        map.put("iron_chain/waterlogged", "chain/waterlogged");
    }

    static class BlocksImpl extends Minecraft1216PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperTorch() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_torch"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperWallTorch() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_wall_torch"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ironChain() {
            return get("chain");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_lightning_rod"));
        }

    }

    static class ItemsImpl extends Minecraft1217PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperAxe() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_axe"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperBoots() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_boots"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperChestplate() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_chestplate"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperGolemSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_golem_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperHelmet() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_helmet"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperHoe() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_hoe"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperHorseArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_horse_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperLeggings() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_leggings"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperNugget() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_nugget"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperPickaxe() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_pickaxe"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperShovel() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_shovel"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperSword() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_sword"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperTorch() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_torch"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironChain() {
            return get("chain");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_lightning_rod"));
        }

    }

    static class EntitiesImpl extends Minecraft1216PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> copperGolem() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "copper_golem"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> mannequin() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mannequin"));
        }

    }

    static class SoundsImpl extends Minecraft1217PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperChestClose() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest.close"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperChestOpen() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest.open"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperChestOxidizedClose() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest_oxidized.close"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperChestOxidizedOpen() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest_oxidized.open"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperChestWeatheredClose() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest_weathered.close"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperChestWeatheredOpen() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest_weathered.open"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_golem_statue.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_golem_statue.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_golem_statue.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperGolemStatuePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_golem_statue.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_golem_statue.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfActivate() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.activate"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfDeactivate() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.deactivate"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfMultiSwap() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.multi_swap"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfPlaceItem() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.place_item"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfSingleSwap() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.single_swap"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfTakeItem() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.take_item"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemItemDrop() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.item_drop"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemItemNoDrop() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.item_no_drop"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemNoItemGet() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.no_item_get"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemNoItemNoGet() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.no_item_no_get"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemShear() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.shear"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemSpawn() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.spawn"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemSpin() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.spin"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemBecomeStatue() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_become_statue"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_oxidized.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_oxidized.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedSpin() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_oxidized.spin"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_oxidized.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_weathered.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_weathered.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredSpin() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_weathered.spin"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_weathered.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipCopper() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.armor.equip_copper"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> weatherEndFlash() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "weather.end_flash"));
        }

    }

    static class ParticlesImpl extends Minecraft1215PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> copperFireFlame() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "copper_fire_flame"));
        }

    }

    static class LootsImpl extends Minecraft1216PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/acacia_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/bamboo_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/birch_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cherry_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperTorch() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_torch"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/crimson_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dark_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksIronChain() {
            return get("blocks/chain");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/jungle_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/mangrove_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOakShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPaleOakShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/spruce_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/warped_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brushArmadillo() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "brush/armadillo"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> carvePumpkin() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "carve/pumpkin"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chargedCreeperCreeper() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/creeper"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chargedCreeperPiglin() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/piglin"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chargedCreeperRoot() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/root"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chargedCreeperSkeleton() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/skeleton"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chargedCreeperWitherSkeleton() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/wither_skeleton"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chargedCreeperZombie() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/zombie"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesCopperGolem() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/copper_golem"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesMannequin() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/mannequin"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayTurtleGrow() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay/turtle_grow"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> harvestBeehive() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "harvest/beehive"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> harvestCaveVine() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "harvest/cave_vine"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> harvestSweetBerryBush() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "harvest/sweet_berry_bush"));
        }

    }

    static class CommandsImpl extends Minecraft1216PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> fetchprofile() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "fetchprofile"));
        }

    }

    static class PropertiesImpl extends Minecraft1216PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperWallTorchFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_wall_torch/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainAxis() {
            return getConstrained("chain/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainWaterlogged() {
            return getConstrained("chain/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_lightning_rod/waterlogged"));
        }

    }

    static class ShadersImpl extends Minecraft1216PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> screenquad() {
            return get("shaders/core/screenquad");
        }

    }

    static class ImagesImpl extends Minecraft1217PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBambooShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBirchShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCherryShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCopperTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockExposedLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIronChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockJungleShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMangroveShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSpruceShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWarpedShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperExposed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperExposedLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperExposedRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperOxidized() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperOxidizedLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperOxidizedRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperWeathered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperWeatheredLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestCopperWeatheredRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemCopperGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemCopperGolemEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemExposedCopperGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemExposedCopperGolemEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemOxidizedCopperGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemOxidizedCopperGolemEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemWeatheredCopperGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemWeatheredCopperGolemEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHorseBodyCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidLeggingsCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentEndFlash() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperAxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperBoots() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperChestplate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperGolemSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperHelmet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperHoe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperLeggings() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperNugget() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperPickaxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperShovel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCopperSword() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemExposedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemExposedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemIronChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemOxidizedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemOxidizedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWeatheredCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWeatheredCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleCopperFireFlame() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesCopperDarker() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft1217PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperBarsCap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperBarsCapAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperBarsPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperBarsPostEnds() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperBarsSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperBarsSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperGolemStatue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperLanternHanging() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCopperWallTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperBarsCap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperBarsCapAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperBarsPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperBarsPostEnds() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperBarsSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperBarsSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperGolemStatue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperLanternHanging() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockExposedLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIronChain() {
            return get("models/block/chain.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperBarsCap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperBarsCapAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperBarsPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperBarsPostEnds() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperBarsSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperBarsSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperGolemStatue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperLanternHanging() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateBarsCap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateBarsCapAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateBarsPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateBarsPostEnds() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateBarsSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateBarsSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateShelfBody() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperBarsCap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperBarsCapAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperBarsPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperBarsPostEnds() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperBarsSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperBarsSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperGolemStatue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperLanternHanging() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperAxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBoots() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsAmethystTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsCopperTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsEmeraldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsLapisTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsQuartzTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsRedstoneTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateAmethystTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateCopperTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateEmeraldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateLapisTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateQuartzTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateRedstoneTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperGolemSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetAmethystTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetCopperTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetEmeraldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetLapisTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetQuartzTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetRedstoneTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHoe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggings() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsAmethystTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsCopperTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsEmeraldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsLapisTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsQuartzTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsRedstoneTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperNugget() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperPickaxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperShovel() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperSword() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCopperTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemExposedCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemExposedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemExposedCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemExposedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronChain() {
            return get("models/item/chain.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemTemplateCopperGolemStatue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCopperLantern() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1216PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag bars() {
            return Feature.Tag.of("minecraft", "bars");
        }

        @Override
        public @NotNull Feature.Tag chains() {
            return Feature.Tag.of("minecraft", "chains");
        }

        @Override
        public @NotNull Feature.Tag copper() {
            return Feature.Tag.of("minecraft", "copper");
        }

        @Override
        public @NotNull Feature.Tag copperChests() {
            return Feature.Tag.of("minecraft", "copper_chests");
        }

        @Override
        public @NotNull Feature.Tag copperGolemStatues() {
            return Feature.Tag.of("minecraft", "copper_golem_statues");
        }

        @Override
        public @NotNull Feature.Tag incorrectForCopperTool() {
            return Feature.Tag.of("minecraft", "incorrect_for_copper_tool");
        }

        @Override
        public @NotNull Feature.Tag lanterns() {
            return Feature.Tag.of("minecraft", "lanterns");
        }

        @Override
        public @NotNull Feature.Tag lightningRods() {
            return Feature.Tag.of("minecraft", "lightning_rods");
        }

        @Override
        public @NotNull Feature.Tag woodenShelves() {
            return Feature.Tag.of("minecraft", "wooden_shelves");
        }

    }

    static class ItemTagsImpl extends Minecraft1216PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag bars() {
            return Feature.Tag.of("minecraft", "bars");
        }

        @Override
        public @NotNull Feature.Tag chains() {
            return Feature.Tag.of("minecraft", "chains");
        }

        @Override
        public @NotNull Feature.Tag copper() {
            return Feature.Tag.of("minecraft", "copper");
        }

        @Override
        public @NotNull Feature.Tag copperChests() {
            return Feature.Tag.of("minecraft", "copper_chests");
        }

        @Override
        public @NotNull Feature.Tag copperGolemStatues() {
            return Feature.Tag.of("minecraft", "copper_golem_statues");
        }

        @Override
        public @NotNull Feature.Tag copperToolMaterials() {
            return Feature.Tag.of("minecraft", "copper_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag lanterns() {
            return Feature.Tag.of("minecraft", "lanterns");
        }

        @Override
        public @NotNull Feature.Tag lightningRods() {
            return Feature.Tag.of("minecraft", "lightning_rods");
        }

        @Override
        public @NotNull Feature.Tag repairsCopperArmor() {
            return Feature.Tag.of("minecraft", "repairs_copper_armor");
        }

        @Override
        public @NotNull Feature.Tag shearableFromCopperGolem() {
            return Feature.Tag.of("minecraft", "shearable_from_copper_golem");
        }

        @Override
        public @NotNull Feature.Tag woodenShelves() {
            return Feature.Tag.of("minecraft", "wooden_shelves");
        }

    }

    static class EntityTagsImpl extends Minecraft1216PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag acceptsIronGolemGift() {
            return Feature.Tag.of("minecraft", "accepts_iron_golem_gift");
        }

        @Override
        public @NotNull Feature.Tag candidateForIronGolemGift() {
            return Feature.Tag.of("minecraft", "candidate_for_iron_golem_gift");
        }

        @Override
        public @NotNull Feature.Tag cannotBePushedOntoBoats() {
            return Feature.Tag.of("minecraft", "cannot_be_pushed_onto_boats");
        }

    }

    static class ModelTransformsImpl extends Minecraft190PlatformImpl.ModelTransformsImpl implements ModelTransforms {

        public ModelTransformsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Key<Key.ModelTransform> onShelf() {
            return null;
        }

    }

}
