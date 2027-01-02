package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1212Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1214Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1214PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1214Platform {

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
    private @Nullable Minecraft1212Platform.Commands commands;
    private @Nullable Minecraft1212Platform.Data data;
    private @Nullable Minecraft1212Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft1212Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable Minecraft1212Platform.EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft1210Platform.BiomeTags biomeTags;
    private @Nullable Minecraft1210Platform.StructureTags structureTags;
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
    private @Nullable Minecraft1180Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft1160Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1214PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.4";
    }

    @Override
    public int dataVersion() {
        return 4189;
    }

    @Override
    public int assetVersion() {
        return 46;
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
    public @NotNull Minecraft1212Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1212PlatformImpl.CommandsImpl(this.nexo);
        }
        return this.commands;
    }

    @Override
    public @NotNull Minecraft1212Platform.Data data() {
        if (this.data == null) {
            this.data = new Minecraft1212PlatformImpl.DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Minecraft1212Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1212PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft1212Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1212PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Minecraft1212Platform.EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new Minecraft1212PlatformImpl.EntityTagsImpl();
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
    public @NotNull Minecraft1210Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft1210PlatformImpl.BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft1210Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft1210PlatformImpl.StructureTagsImpl();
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
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1205PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1210PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(128, Minecraft1212PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1609, Minecraft1212PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1205PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(232, Minecraft1212PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1812, Minecraft1212PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static class BlocksImpl extends Minecraft1212PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledResinBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> closedEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "closed_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> openEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "open_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedClosedEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_closed_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedOpenEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_open_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinBlock() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_block"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinClump() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_clump"));
        }

    }

    static class ItemsImpl extends Minecraft1212PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledResinBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> closedEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "closed_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> openEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "open_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBlock() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_block"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBrick() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinClump() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_clump"));
        }

    }

    static class EntitiesImpl extends Minecraft1212PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class SoundsImpl extends Minecraft1212PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockEyeblossomClose() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.eyeblossom.close"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockEyeblossomCloseLong() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.eyeblossom.close_long"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockEyeblossomIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.eyeblossom.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockEyeblossomOpen() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.eyeblossom.open"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockEyeblossomOpenLong() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.eyeblossom.open_long"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockResinBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockResinFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockResinPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockResinStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockResinBricksBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin_bricks.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockResinBricksFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin_bricks.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockResinBricksHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin_bricks.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockResinBricksPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin_bricks.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockResinBricksStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin_bricks.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCreakingTwitch() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.twitch"));
        }

    }

    static class ParticlesImpl extends Minecraft1212PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> paleOakLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "pale_oak_leaves"));
        }

    }

    static class LootsImpl extends Minecraft1212PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledResinBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chiseled_resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksClosedEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/closed_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOpenEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/open_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedClosedEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potted_closed_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedOpenEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potted_open_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksResinBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksResinBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksResinBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksResinBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksResinBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksResinClump() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_clump"));
        }

    }

    static class BiomesImpl extends Minecraft1200PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> paleGarden() {
            return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "pale_garden"));
        }

    }

    static class DecorationsImpl extends Minecraft1212PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerPaleGarden() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_pale_garden"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> paleGardenFlowers() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_garden_flowers"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> paleMossPatch() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_moss_patch"));
        }

    }

    static class PropertiesImpl extends Minecraft1212PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartActive() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart/active"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartNatural() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart/natural"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpDown() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/down"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/west"));
        }

    }

    static class ImagesImpl extends Minecraft1212PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockChiseledResinBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockClosedEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOpenEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOpenEyeblossomEmissive() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockResinBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockResinBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockResinClump() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotAmethystShard() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotAxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotBanner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotBannerPattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotBoots() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotBrewingFuel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotChestplate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotDye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotEmerald() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotHelmet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotHoe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotIngot() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotLapisLazuli() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotLeggings() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotLlamaArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotPickaxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotPotion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotQuartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotRedstoneDust() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotShield() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotShovel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotSmithingTemplateArmorTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotSmithingTemplateNetheriteUpgrade() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlotSword() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemElytraBroken() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemResinBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemResinClump() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak10() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlePaleOak9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesResin() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft1212PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockChiseledResinBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockClosedEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrossEmissive() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockEndGateway() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFlowerPotCrossEmissive() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOpenEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPottedClosedEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPottedOpenEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockResinClump() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemClock00() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemClosedEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCompass16() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemElytraBroken() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOpenEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass16() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemResinBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemResinClump() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemTemplateBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemTemplateBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemTemplateChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWolfArmorDyed() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1212PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag beeAttractive() {
            return Feature.Tag.of("minecraft", "bee_attractive");
        }

        @Override
        public @NotNull Feature.Tag paleOakLogs() {
            return Feature.Tag.of("minecraft", "pale_oak_logs");
        }

    }

    static class ItemTagsImpl extends Minecraft1212PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag drownedPreferredWeapons() {
            return Feature.Tag.of("minecraft", "drowned_preferred_weapons");
        }

        @Override
        public @NotNull Feature.Tag paleOakLogs() {
            return Feature.Tag.of("minecraft", "pale_oak_logs");
        }

        @Override
        public @NotNull Feature.Tag piglinPreferredWeapons() {
            return Feature.Tag.of("minecraft", "piglin_preferred_weapons");
        }

        @Override
        public @NotNull Feature.Tag pillagerPreferredWeapons() {
            return Feature.Tag.of("minecraft", "pillager_preferred_weapons");
        }

        @Override
        public @NotNull Feature.Tag skeletonPreferredWeapons() {
            return Feature.Tag.of("minecraft", "skeleton_preferred_weapons");
        }

        @Override
        public @NotNull Feature.Tag witherSkeletonDislikedWeapons() {
            return Feature.Tag.of("minecraft", "wither_skeleton_disliked_weapons");
        }

    }

}
