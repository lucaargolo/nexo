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
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1210Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft12111Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1216Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1219Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2610Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2620Platform;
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

public final class Minecraft2620PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft2620Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft2610Platform.FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft12111Platform.BiomeTags biomeTags;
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
    private @Nullable Minecraft2610Platform.RenderLayers renderLayers;
    private @Nullable Minecraft1219Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft2620PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "26.2";
    }

    @Override
    public int dataVersion() {
        return 4903;
    }

    @Override
    public int assetVersion() {
        return 88;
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
    public @NotNull Data data() {
        if (this.data == null) {
            this.data = new DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new AttributesImpl(this.nexo);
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
    public @NotNull Minecraft2610Platform.FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new Minecraft2610PlatformImpl.FluidTagsImpl();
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
    public @NotNull Minecraft12111Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft12111PlatformImpl.BiomeTagsImpl();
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

    static class BlocksImpl extends Minecraft2610PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledCinnabar() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledSulfur() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabar() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCinnabar() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedSulfur() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedSulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedSulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedSulfurWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> potentSulfur() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potent_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfur() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurSpike() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_spike"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_wall"));
        }

    }

    static class ItemsImpl extends Minecraft2610PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledCinnabar() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledSulfur() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabar() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscBounce() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_bounce"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCinnabar() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedSulfur() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedSulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedSulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedSulfurWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potentSulfur() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "potent_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfur() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurCubeBucket() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_cube_bucket"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurCubeSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_cube_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurSpike() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_spike"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_wall"));
        }

    }

    static class EntitiesImpl extends Minecraft12111PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> sulfurCube() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "sulfur_cube"));
        }

    }

    static class SoundsImpl extends Minecraft2610PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCinnabarBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cinnabar.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCinnabarFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cinnabar.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCinnabarHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cinnabar.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCinnabarPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cinnabar.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCinnabarStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cinnabar.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPotentSulfurBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPotentSulfurFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserContinuousEruption() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.geyser_continuous_eruption"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserContinuousEruptionActive() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.geyser_continuous_eruption_active"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserEruption() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.geyser_eruption"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserEruptionActive() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.geyser_eruption_active"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPotentSulfurHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPotentSulfurNoxiousGas() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.noxious_gas"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPotentSulfurPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPotentSulfurStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurSpikeBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurSpikeFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurSpikeHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurSpikeLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurSpikePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSulfurSpikeStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.small_sulfur_cube.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.small_sulfur_cube.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.small_sulfur_cube.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeJump() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.small_sulfur_cube.jump"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeSquish() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.small_sulfur_cube.squish"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeAbsorb() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.absorb"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeBounce() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.bounce"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeBouncyHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.bouncy.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeBouncyPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.bouncy.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeEject() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.eject"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeExplosiveHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.explosive.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeExplosivePush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.explosive.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastFlatHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.fast_flat.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastFlatPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.fast_flat.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastSlidingHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.fast_sliding.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastSlidingPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.fast_sliding.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeHighResistanceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.high_resistance.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeHighResistancePush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.high_resistance.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeHotHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.hot.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeHotPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.hot.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeJump() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.jump"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeLightHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.light.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeLightPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.light.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeRegularHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.regular.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeRegularPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.regular.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowBouncyHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_bouncy.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowBouncyPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_bouncy.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowFlatHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_flat.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowFlatPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_flat.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowSlidingHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_sliding.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowSlidingPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_sliding.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeSquish() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.squish"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeStickyHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.sticky.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySulfurCubeStickyPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.sticky.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketEmptySulfurCube() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.bucket.empty_sulfur_cube"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketFillSulfurCube() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.bucket.fill_sulfur_cube"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldSulfurCaves() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music.overworld.sulfur_caves"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscBounce() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc.bounce"));
        }

    }

    static class ParticlesImpl extends Minecraft2610PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> geyser() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> geyserBase() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser_base"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> geyserPlume() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser_plume"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> geyserPoof() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser_poof"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> noxiousGas() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "noxious_gas"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> noxiousGasCloud() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "noxious_gas_cloud"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sulfurBubbles() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sulfur_bubbles"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sulfurCubeGoo() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sulfur_cube_goo"));
        }

    }

    static class LootsImpl extends Minecraft2610PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledCinnabar() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chiseled_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledSulfur() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chiseled_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCinnabar() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCinnabarBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCinnabarBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCinnabarBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCinnabarBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCinnabar() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedCinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedSulfur() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedSulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedSulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedSulfurWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_sulfur_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPotentSulfur() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potent_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSulfur() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSulfurBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSulfurBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSulfurBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSulfurBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSulfurSpike() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_spike"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSulfurWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSulfurCube() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/sulfur_cube"));
        }

    }

    static class BiomesImpl extends Minecraft1214PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> sulfurCaves() {
            return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "sulfur_caves"));
        }

    }

    static class DecorationsImpl extends Minecraft1215PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> rootedSulfurSpring() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "rooted_sulfur_spring"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> sulfurPool() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sulfur_pool"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> sulfurSpike() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sulfur_spike"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> sulfurSpikeCluster() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sulfur_spike_cluster"));
        }

    }

    static class CommandsImpl extends Minecraft2610PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> unpublish() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "unpublish"));
        }

    }

    static class DataImpl extends Minecraft2610PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> sulfurCubeContent() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_cube_content"));
        }

    }

    static class AttributesImpl extends Minecraft1216PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> airDragModifier() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "air_drag_modifier"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> belowNameDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "below_name_distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> bounciness() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bounciness"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> frictionModifier() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "friction_modifier"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> nameTagDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "name_tag_distance"));
        }

    }

    static class PropertiesImpl extends Minecraft1219PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> potentSulfurPotentSulfurState() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "potent_sulfur/potent_sulfur_state"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeThickness() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_spike/thickness"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeVerticalDirection() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_spike/vertical_direction"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_spike/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/west"));
        }

    }

    static class ShadersImpl extends Minecraft2610PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> text() {
            return get("shaders/core/text");
        }

        @Override
        public @Nullable Resource<Shader> textBackground() {
            return get("shaders/core/text_background");
        }

    }

    static class ImagesImpl extends Minecraft2610PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBambooHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBambooSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBedDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBedHeadNorth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBirchHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBirchSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlackBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlackBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlackBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlackBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlackBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlackBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlackBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlueBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlueBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlueBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlueBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlueBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlueBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBlueBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBrownBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBrownBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBrownBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBrownBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBrownBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBrownBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockBrownBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCherryHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCherrySign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockChiseledCinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockChiseledSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCinnabarBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCyanBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCyanBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCyanBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCyanBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCyanBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCyanBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCyanBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrayBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrayBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrayBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrayBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrayBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrayBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrayBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGreenBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGreenBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGreenBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGreenBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGreenBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGreenBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGreenBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockJungleHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockJungleSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLimeBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLimeBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLimeBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLimeBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLimeBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLimeBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLimeBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMagentaBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMagentaBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMagentaBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMagentaBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMagentaBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMagentaBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMagentaBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMangroveHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockMangroveSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOrangeBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOrangeBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOrangeBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOrangeBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOrangeBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOrangeBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOrangeBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPaleOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPinkBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPinkBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPinkBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPinkBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPinkBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPinkBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPinkBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPolishedCinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPolishedSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPotentSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPurpleBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPurpleBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPurpleBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPurpleBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPurpleBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPurpleBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPurpleBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPurpurPillarSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockQuartzPillarSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSpruceHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSpruceSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurSpikeDownBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurSpikeDownFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurSpikeDownMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurSpikeDownTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurSpikeDownTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurSpikeUpBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurSpikeUpFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurSpikeUpMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurSpikeUpTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSulfurSpikeUpTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWarpedHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWarpedSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWhiteBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWhiteBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWhiteBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWhiteBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWhiteBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWhiteBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWhiteBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockYellowBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockYellowBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockYellowBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockYellowBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockYellowBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockYellowBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockYellowBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySulfurCubeSulfurCubeInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySulfurCubeSulfurCubeInnerSmall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySulfurCubeSulfurCubeOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySulfurCubeSulfurCubeOuterSmall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsBamboo() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsCherry() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsCrimson() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsDarkOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsMangrove() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsWarped() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsAccept() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsAcceptHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsBackgroundDark() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsButtonDisabled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsButtonHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsCancel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsFriends() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsIllustrations00() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsListSeparatorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsLoading() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsReject() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsRejectHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsRemove() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsSendRequest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesFriendsToastBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPauseMenuBug() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPauseMenuPlayerReporting() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPauseMenuSocialInteractions() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscBounce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSulfurCubeBucket() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSulfurCubeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSulfurSpike() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleBubbleWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserBase01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserBase02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserBase03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserBase04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserBase05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserBase06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserBase07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserBase08() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPlume01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPlume02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPlume03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPlume04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPlume05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPlume06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPlume07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPlume08() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPoof01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPoof02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPoof03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPoof04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPoof05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPoof06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPoof07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleGeyserPoof08() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleNoxiousGas01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleNoxiousGas02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleNoxiousGas03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleNoxiousGas04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleNoxiousGas05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleNoxiousGas06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleNoxiousGas07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleNoxiousGas08() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleSulfurCubeGoo() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft2610PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBambooWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherrySignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherrySignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherrySignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherrySignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCherryWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockChiseledCinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockChiseledSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCinnabarWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMangroveWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaleOakWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCinnabarSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCinnabarSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCinnabarStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCinnabarStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCinnabarStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCinnabarWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCinnabarWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCinnabarWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedCinnabarWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedSulfurSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedSulfurSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedSulfurStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedSulfurStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedSulfurStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedSulfurWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedSulfurWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedSulfurWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPolishedSulfurWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPotentSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSpikeDownBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSpikeDownFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSpikeDownMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSpikeDownTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSpikeDownTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSpikeUpBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSpikeUpFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSpikeUpMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSpikeUpTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurSpikeUpTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSulfurWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateAttachedHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateAttachedHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateAttachedHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateAttachedHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateBed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMusicDiscBounce() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSulfurCubeBucket() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSulfurCubeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSulfurSpike() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft2610PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag causesContinuousGeyserEruptions() {
            return Feature.Tag.of("minecraft", "causes_continuous_geyser_eruptions");
        }

        @Override
        public @NotNull Feature.Tag causesPeriodicGeyserEruptions() {
            return Feature.Tag.of("minecraft", "causes_periodic_geyser_eruptions");
        }

        @Override
        public @NotNull Feature.Tag concrete() {
            return Feature.Tag.of("minecraft", "concrete");
        }

        @Override
        public @NotNull Feature.Tag concretePowders() {
            return Feature.Tag.of("minecraft", "concrete_powders");
        }

        @Override
        public @NotNull Feature.Tag defaultImmuneTo() {
            return Feature.Tag.of("minecraft", "default_immune_to");
        }

        @Override
        public @NotNull Feature.Tag foxImmuneTo() {
            return Feature.Tag.of("minecraft", "fox_immune_to");
        }

        @Override
        public @NotNull Feature.Tag glazedTerracotta() {
            return Feature.Tag.of("minecraft", "glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Tag polarBearImmuneTo() {
            return Feature.Tag.of("minecraft", "polar_bear_immune_to");
        }

        @Override
        public @NotNull Feature.Tag shearsExtremeBreakingSpeed() {
            return Feature.Tag.of("minecraft", "shears_extreme_breaking_speed");
        }

        @Override
        public @NotNull Feature.Tag shearsMajorBreakingSpeed() {
            return Feature.Tag.of("minecraft", "shears_major_breaking_speed");
        }

        @Override
        public @NotNull Feature.Tag shearsMinorBreakingSpeed() {
            return Feature.Tag.of("minecraft", "shears_minor_breaking_speed");
        }

        @Override
        public @NotNull Feature.Tag snowGolemImmuneTo() {
            return Feature.Tag.of("minecraft", "snow_golem_immune_to");
        }

        @Override
        public @NotNull Feature.Tag speleothems() {
            return Feature.Tag.of("minecraft", "speleothems");
        }

        @Override
        public @NotNull Feature.Tag strayImmuneTo() {
            return Feature.Tag.of("minecraft", "stray_immune_to");
        }

        @Override
        public @NotNull Feature.Tag sulfurSpikeReplaceableBlocks() {
            return Feature.Tag.of("minecraft", "sulfur_spike_replaceable_blocks");
        }

        @Override
        public @NotNull Feature.Tag suppressesBounce() {
            return Feature.Tag.of("minecraft", "suppresses_bounce");
        }

        @Override
        public @NotNull Feature.Tag witherImmuneTo() {
            return Feature.Tag.of("minecraft", "wither_immune_to");
        }

        @Override
        public @NotNull Feature.Tag witherSkeletonImmuneTo() {
            return Feature.Tag.of("minecraft", "wither_skeleton_immune_to");
        }

    }

    static class ItemTagsImpl extends Minecraft2610PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag concrete() {
            return Feature.Tag.of("minecraft", "concrete");
        }

        @Override
        public @NotNull Feature.Tag concretePowders() {
            return Feature.Tag.of("minecraft", "concrete_powders");
        }

        @Override
        public @NotNull Feature.Tag glazedTerracotta() {
            return Feature.Tag.of("minecraft", "glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeBouncy() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/bouncy");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeExplosive() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/explosive");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeFastFlat() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/fast_flat");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeFastSliding() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/fast_sliding");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeHighResistance() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/high_resistance");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeHot() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/hot");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeLight() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/light");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeRegular() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/regular");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeSlowBouncy() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/slow_bouncy");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeSlowFlat() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/slow_flat");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeSlowSliding() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/slow_sliding");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeSticky() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/sticky");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeFood() {
            return Feature.Tag.of("minecraft", "sulfur_cube_food");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeSwallowable() {
            return Feature.Tag.of("minecraft", "sulfur_cube_swallowable");
        }

    }

    static class EntityTagsImpl extends Minecraft2610PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag notAffectedByGeysers() {
            return Feature.Tag.of("minecraft", "not_affected_by_geysers");
        }

    }

}
