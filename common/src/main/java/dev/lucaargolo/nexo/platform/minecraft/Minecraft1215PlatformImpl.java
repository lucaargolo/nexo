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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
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

public final class Minecraft1215PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1215Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1214Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Minecraft1212Platform.Attributes attributes;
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
    private @Nullable BiomeTags biomeTags;
    private @Nullable StructureTags structureTags;
    private @Nullable Minecraft1160Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable BiomeColors biomeColors;
    private @Nullable Minecraft1160Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft1180Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft1160Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1215PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.5";
    }

    @Override
    public int dataVersion() {
        return 4325;
    }

    @Override
    public int assetVersion() {
        return 55;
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
    public @NotNull BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new StructureTagsImpl();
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
    public @NotNull BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new BiomeColorsImpl(this.nexo);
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
        result.put(Feature.Type.ENTITY, buildMap(127, Minecraft1215PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1608, Minecraft1215PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1205PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(229, Minecraft1215PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1811, Minecraft1215PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1212PlatformImpl.applyEntitiesMap(map);
        removeAll(map, "potion");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1212PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.wolf.howl");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1212PlatformImpl.applyDecorationsMap(map);
        removeAll(map, "fancy_oak_bees_0002", "oak_bees_0002", "trees_birch_and_oak");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1212PlatformImpl.applyDataMap(map);
        removeAll(map, "hide_additional_tooltip", "hide_tooltip");
        map.put("tooltip_display", "hide_tooltip");
    }

    static class BlocksImpl extends Minecraft1214PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bush() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bush"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cactusFlower() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cactus_flower"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> fireflyBush() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "firefly_bush"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> leafLitter() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> shortDryGrass() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "short_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tallDryGrass() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tall_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> testBlock() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "test_block"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> testInstanceBlock() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "test_instance_block"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> wildflowers() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "wildflowers"));
        }

    }

    static class ItemsImpl extends Minecraft1214PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bush() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bush"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cactusFlower() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cactus_flower"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fireflyBush() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "firefly_bush"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> leafLitter() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shortDryGrass() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "short_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tallDryGrass() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tall_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> testBlock() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "test_block"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> testInstanceBlock() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "test_instance_block"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wildflowers() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wildflowers"));
        }

    }

    static class EntitiesImpl extends Minecraft1214PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> lingeringPotion() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "lingering_potion"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> splashPotion() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "splash_potion"));
        }

    }

    static class SoundsImpl extends Minecraft1214PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCactusFlowerBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cactus_flower.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCactusFlowerPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cactus_flower.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeadbushIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.deadbush.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFireflyBushIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.firefly_bush.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIronBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.iron.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIronFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.iron.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIronHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.iron.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIronPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.iron.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockIronStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.iron.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLeafLitterBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.leaf_litter.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLeafLitterFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.leaf_litter.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLeafLitterHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.leaf_litter.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLeafLitterPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.leaf_litter.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLeafLitterStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.leaf_litter.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSandIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sand.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSandWind() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sand.wind"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfAngryAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfAngryDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfAngryGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfAngryHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfAngryPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfAngryWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfBigAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfBigDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfBigGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfBigHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfBigPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfBigWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfCuteAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfCuteDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfCuteGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfCuteHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfCutePant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfCuteWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfGrumpyAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfGrumpyDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfGrumpyGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfGrumpyHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfGrumpyPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfGrumpyWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfPuglinAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfPuglinDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfPuglinGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfPuglinHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfPuglinPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfPuglinWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfSadAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfSadDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfSadGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfSadHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfSadPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfSadWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.whine"));
        }

    }

    static class ParticlesImpl extends Minecraft1214PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> firefly() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "firefly"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> tintedLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "tinted_leaves"));
        }

    }

    static class LootsImpl extends Minecraft1214PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBush() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/bush"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCactusFlower() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cactus_flower"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFireflyBush() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/firefly_bush"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksShortDryGrass() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/short_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTallDryGrass() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/tall_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWildflowers() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/wildflowers"));
        }

    }

    static class DecorationsImpl extends Minecraft1214PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchBees0002LeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "birch_bees_0002_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "birch_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> darkOakLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "dark_oak_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenBirchTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_birch_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenJungleTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_jungle_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenOakTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_oak_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenSpruceTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_spruce_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenSuperBirchTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_super_birch_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakBees0002LeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fancy_oak_bees_0002_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fancy_oak_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oakBees0002LeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "oak_bees_0002_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oakLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "oak_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchBush() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_bush"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchDryGrassBadlands() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_dry_grass_badlands"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchDryGrassDesert() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_dry_grass_desert"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchFireflyBushNearWater() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_firefly_bush_near_water"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchFireflyBushNearWaterSwamp() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_firefly_bush_near_water_swamp"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchFireflyBushSwamp() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_firefly_bush_swamp"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassMeadow() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_meadow"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesBirchAndOakLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_birch_and_oak_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> wildflowersBirchForest() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "wildflowers_birch_forest"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> wildflowersMeadow() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "wildflowers_meadow"));
        }

    }

    static class CommandsImpl extends Minecraft1212PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> test() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "test"));
        }

    }

    static class DataImpl extends Minecraft1212PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> axolotlVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "axolotl/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> blocksAttacks() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blocks_attacks"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> breakSound() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "break_sound"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> catCollar() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cat/collar"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> catVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cat/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> chickenVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chicken/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> cowVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cow/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> foxVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fox/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> frogVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "frog/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> horseVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "horse/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> llamaVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "llama/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> mooshroomVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mooshroom/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> paintingVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "painting/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> parrotVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "parrot/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> pigVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pig/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> potionDurationScale() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "potion_duration_scale"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> providesBannerPatterns() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "provides_banner_patterns"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> providesTrimMaterial() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "provides_trim_material"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> rabbitVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "rabbit/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> salmonSize() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "salmon/size"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> sheepColor() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sheep/color"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> shulkerColor() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "shulker/color"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tooltipDisplay() {
            return get("hide_tooltip");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tropicalFishBaseColor() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tropical_fish/base_color"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tropicalFishPattern() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tropical_fish/pattern"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tropicalFishPatternColor() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tropical_fish/pattern_color"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> villagerVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "villager/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> weapon() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weapon"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> wolfCollar() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wolf/collar"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> wolfSoundVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wolf/sound_variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> wolfVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wolf/variant"));
        }

    }

    static class PropertiesImpl extends Minecraft1214PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartCreakingHeartState() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart/creaking_heart_state"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> leafLitterFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "leaf_litter/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> leafLitterSegmentAmount() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "leaf_litter/segment_amount"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> testBlockMode() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "test_block/mode"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> wildflowersFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wildflowers/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> wildflowersFlowerAmount() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wildflowers/flower_amount"));
        }

    }

    static class ShadersImpl extends Minecraft1212PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> rendertypeWorldBorder() {
            return get("shaders/core/rendertype_world_border");
        }

    }

    static class ImagesImpl extends Minecraft1214PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCactusFlower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCreakingHeartAwake() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCreakingHeartDormant() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCreakingHeartTopAwake() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockCreakingHeartTopDormant() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFireflyBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFireflyBushEmissive() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeafLitter() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShortDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTallDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTestBlockAccept() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTestBlockFail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTestBlockLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTestBlockStart() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockTestInstanceBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWildflowers() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockWildflowersStem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> colormapDryFoliage() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChickenColdChicken() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChickenTemperateChicken() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChickenWarmChicken() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowColdCow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowTemperateCow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowWarmCow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentCamelSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentDonkeySaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHorseSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentMuleSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentPigSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentSkeletonHorseSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentStriderSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentZombieHorseSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPigColdPig() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPigTemperatePig() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPigWarmPig() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySheepSheepWool() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySheepSheepWoolUndercoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemAllaySpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemArmadilloSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemAxolotlSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBatSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBeeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlazeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlueEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBoggedSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBreezeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBrownEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCamelSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCatSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCaveSpiderSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemChickenSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCodSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCowSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCreakingSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCreeperSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDolphinSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDonkeySpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDrownedSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemElderGuardianSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemEnderDragonSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemEndermanSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemEndermiteSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemEvokerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFireflyBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFoxSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFrogSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGhastSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGlowSquidSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGoatSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGuardianSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemHoglinSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemHorseSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemHuskSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemIronGolemSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLeafLitter() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLlamaSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMagmaCubeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMooshroomSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMuleSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemOcelotSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPandaSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemParrotSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPhantomSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPigSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPiglinBruteSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPiglinSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPillagerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPolarBearSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPufferfishSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRabbitSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRavagerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSalmonSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSheepSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemShulkerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSilverfishSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSkeletonHorseSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSkeletonSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSlimeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSnifferSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSnowGolemSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSpiderSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSquidSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemStraySpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemStriderSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemTadpoleSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemTraderLlamaSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemTropicalFishSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemTurtleSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemVexSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemVillagerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemVindicatorSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWanderingTraderSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWardenSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWildflowers() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWitchSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWitherSkeletonSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWitherSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWolfSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemZoglinSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemZombieHorseSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemZombieSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemZombieVillagerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemZombifiedPiglinSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> miscEnchantedGlintArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleFirefly() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf10() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleLeaf9() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft1214PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCactusFlower() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCreakingHeartAwake() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCreakingHeartAwakeHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCreakingHeartDormant() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCreakingHeartDormantHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockFireflyBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLeafLitter1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLeafLitter2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLeafLitter3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLeafLitter4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockShortDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTallDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateLeafLitter1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateLeafLitter2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateLeafLitter3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateLeafLitter4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTestBlockAccept() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTestBlockFail() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTestBlockLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTestBlockStart() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTestInstanceBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWildflowers1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWildflowers2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWildflowers3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWildflowers4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlueEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBrownEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCactusFlower() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemFireflyBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLeafLitter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemShortDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemTallDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWildflowers() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1214PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag camelsSpawnableOn() {
            return Feature.Tag.of("minecraft", "camels_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag dryVegetationMayPlaceOn() {
            return Feature.Tag.of("minecraft", "dry_vegetation_may_place_on");
        }

        @Override
        public @NotNull Feature.Tag edibleForSheep() {
            return Feature.Tag.of("minecraft", "edible_for_sheep");
        }

        @Override
        public @NotNull Feature.Tag playsAmbientDesertBlockSounds() {
            return Feature.Tag.of("minecraft", "plays_ambient_desert_block_sounds");
        }

        @Override
        public @NotNull Feature.Tag replaceableByMushrooms() {
            return Feature.Tag.of("minecraft", "replaceable_by_mushrooms");
        }

        @Override
        public @NotNull Feature.Tag swordInstantlyMines() {
            return Feature.Tag.of("minecraft", "sword_instantly_mines");
        }

    }

    static class ItemTagsImpl extends Minecraft1214PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag bookCloningTarget() {
            return Feature.Tag.of("minecraft", "book_cloning_target");
        }

        @Override
        public @NotNull Feature.Tag eggs() {
            return Feature.Tag.of("minecraft", "eggs");
        }

    }

    static class EntityTagsImpl extends Minecraft1212PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag canEquipSaddle() {
            return Feature.Tag.of("minecraft", "can_equip_saddle");
        }

        @Override
        public @NotNull Feature.Tag canWearHorseArmor() {
            return Feature.Tag.of("minecraft", "can_wear_horse_armor");
        }

    }

    static class BiomeTagsImpl extends Minecraft1210PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag spawnsColdVariantFarmAnimals() {
            return Feature.Tag.of("minecraft", "spawns_cold_variant_farm_animals");
        }

        @Override
        public @NotNull Feature.Tag spawnsWarmVariantFarmAnimals() {
            return Feature.Tag.of("minecraft", "spawns_warm_variant_farm_animals");
        }

    }

    static class StructureTagsImpl extends Minecraft1210PlatformImpl.StructureTagsImpl implements StructureTags {

        @Override
        public @NotNull Feature.Tag onDesertVillageMaps() {
            return Feature.Tag.of("minecraft", "on_desert_village_maps");
        }

        @Override
        public @NotNull Feature.Tag onJungleExplorerMaps() {
            return Feature.Tag.of("minecraft", "on_jungle_explorer_maps");
        }

        @Override
        public @NotNull Feature.Tag onPlainsVillageMaps() {
            return Feature.Tag.of("minecraft", "on_plains_village_maps");
        }

        @Override
        public @NotNull Feature.Tag onSavannaVillageMaps() {
            return Feature.Tag.of("minecraft", "on_savanna_village_maps");
        }

        @Override
        public @NotNull Feature.Tag onSnowyVillageMaps() {
            return Feature.Tag.of("minecraft", "on_snowy_village_maps");
        }

        @Override
        public @NotNull Feature.Tag onSwampExplorerMaps() {
            return Feature.Tag.of("minecraft", "on_swamp_explorer_maps");
        }

        @Override
        public @NotNull Feature.Tag onTaigaVillageMaps() {
            return Feature.Tag.of("minecraft", "on_taiga_village_maps");
        }

    }

    static class BiomeColorsImpl extends Minecraft1130PlatformImpl.BiomeColorsImpl implements BiomeColors {

        public BiomeColorsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Key<Key.BiomeColor> dryFoliage() {
            return null;
        }

    }

}
