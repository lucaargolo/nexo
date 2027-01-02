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

public final class Minecraft1216PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1216Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1215Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1214Platform.Biomes biomes;
    private @Nullable Minecraft1215Platform.Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft1215Platform.Data data;
    private @Nullable Attributes attributes;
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
    private @Nullable SoundChannels soundChannels;
    private @Nullable Minecraft1215Platform.BiomeColors biomeColors;
    private @Nullable Minecraft1160Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft1180Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft1160Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1216PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.6";
    }

    @Override
    public int dataVersion() {
        return 4435;
    }

    @Override
    public int assetVersion() {
        return 63;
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
    public @NotNull Minecraft1215Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1215PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new SoundChannelsImpl(this.nexo);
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
        result.put(Feature.Type.SOUND, buildMap(1605, Minecraft1216PlatformImpl::applySoundsMap));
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

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1215PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.leash_knot.break", "entity.leash_knot.place", "entity.puffer_fish.ambient");
    }

    static class BlocksImpl extends Minecraft1215PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> driedGhast() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dried_ghast"));
        }

    }

    static class ItemsImpl extends Minecraft1215PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> driedGhast() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dried_ghast"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> happyGhastSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "happy_ghast_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscTears() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_tears"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_harness"));
        }

    }

    static class EntitiesImpl extends Minecraft1215PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> happyGhast() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "happy_ghast"));
        }

    }

    static class SoundsImpl extends Minecraft1215PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDriedGhastAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDriedGhastAmbientWater() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.ambient_water"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDriedGhastBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDriedGhastFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDriedGhastPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDriedGhastPlaceInWater() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.place_in_water"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDriedGhastStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDriedGhastTransition() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.transition"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDryGrassAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dry_grass.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGhastlingAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ghastling.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGhastlingDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ghastling.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGhastlingHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ghastling.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGhastlingSpawn() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ghastling.spawn"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHappyGhastAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHappyGhastDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHappyGhastEquip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.equip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHappyGhastHarnessGogglesDown() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.harness_goggles_down"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHappyGhastHarnessGogglesUp() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.harness_goggles_up"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHappyGhastHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHappyGhastRiding() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.riding"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHappyGhastUnequip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.unequip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemHorseArmorUnequip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.horse_armor.unequip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemLeadBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.lead.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemLeadTied() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.lead.tied"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemLeadUntied() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.lead.untied"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemLlamaCarpetUnequip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.llama_carpet.unequip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSaddleUnequip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.saddle.unequip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemShearsSnip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.shears.snip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscTears() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc.tears"));
        }

    }

    static class LootsImpl extends Minecraft1215PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDriedGhast() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dried_ghast"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesHappyGhast() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/happy_ghast"));
        }

    }

    static class CommandsImpl extends Minecraft1215PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> dialog() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "dialog"));
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> version() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "version"));
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> waypoint() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "waypoint"));
        }

    }

    static class AttributesImpl extends Minecraft1212PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> cameraDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "camera_distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> waypointReceiveRange() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waypoint_receive_range"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> waypointTransmitRange() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waypoint_transmit_range"));
        }

    }

    static class PropertiesImpl extends Minecraft1215PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dried_ghast/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastHydration() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dried_ghast/hydration"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dried_ghast/waterlogged"));
        }

    }

    static class ShadersImpl extends Minecraft1215PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> panorama() {
            return get("shaders/core/panorama");
        }

        @Override
        public @Nullable Resource<Shader> sky() {
            return get("shaders/core/sky");
        }

        @Override
        public @Nullable Resource<Shader> stars() {
            return get("shaders/core/stars");
        }

    }

    static class ImagesImpl extends Minecraft1215PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration0Bottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration0East() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration0North() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration0South() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration0Tentacles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration0Top() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration0West() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration1Bottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration1East() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration1North() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration1South() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration1Tentacles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration1Top() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration1West() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration2Bottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration2East() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration2North() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration2South() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration2Tentacles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration2Top() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration2West() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration3Bottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration3East() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration3North() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration3South() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration3Tentacles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration3Top() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDriedGhastHydration3West() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyBlackHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyBlueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyBrownHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyCyanHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyGrayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyGreenHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyLightBlueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyLightGrayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyLimeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyMagentaHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyOrangeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyPinkHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyPurpleHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyRedHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyWhiteHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHappyGhastBodyYellowHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityGhastHappyGhast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityGhastHappyGhastBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityGhastHappyGhastRopes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesDialogWarningButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesDialogWarningButtonDisabled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesDialogWarningButtonHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudLocatorBarArrowDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudLocatorBarArrowUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudLocatorBarBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudLocatorBarDotBowtie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconMusicNotes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastNowPlaying() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlackHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBrownHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCyanHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGrayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGreenHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemHappyGhastSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLightBlueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLightGrayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLimeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMagentaHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscTears() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemOrangeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPinkHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPurpleHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRedHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWhiteHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemYellowHarness() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft1215PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockDriedGhast() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDriedGhastHydration0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDriedGhastHydration1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDriedGhastHydration2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDriedGhastHydration3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlackHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBrownHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCyanHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGrayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGreenHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemHappyGhastSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLimeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMagentaHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMusicDiscTears() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOrangeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPinkHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPurpleHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemRedHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWhiteHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemYellowHarness() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1215PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag happyGhastAvoids() {
            return Feature.Tag.of("minecraft", "happy_ghast_avoids");
        }

        @Override
        public @NotNull Feature.Tag triggersAmbientDesertDryVegetationBlockSounds() {
            return Feature.Tag.of("minecraft", "triggers_ambient_desert_dry_vegetation_block_sounds");
        }

        @Override
        public @NotNull Feature.Tag triggersAmbientDesertSandBlockSounds() {
            return Feature.Tag.of("minecraft", "triggers_ambient_desert_sand_block_sounds");
        }

        @Override
        public @NotNull Feature.Tag triggersAmbientDriedGhastBlockSounds() {
            return Feature.Tag.of("minecraft", "triggers_ambient_dried_ghast_block_sounds");
        }

    }

    static class ItemTagsImpl extends Minecraft1215PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag happyGhastFood() {
            return Feature.Tag.of("minecraft", "happy_ghast_food");
        }

        @Override
        public @NotNull Feature.Tag happyGhastTemptItems() {
            return Feature.Tag.of("minecraft", "happy_ghast_tempt_items");
        }

        @Override
        public @NotNull Feature.Tag harnesses() {
            return Feature.Tag.of("minecraft", "harnesses");
        }

    }

    static class EntityTagsImpl extends Minecraft1215PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag canEquipHarness() {
            return Feature.Tag.of("minecraft", "can_equip_harness");
        }

        @Override
        public @NotNull Feature.Tag followableFriendlyMobs() {
            return Feature.Tag.of("minecraft", "followable_friendly_mobs");
        }

    }

    static class SoundChannelsImpl extends Minecraft190PlatformImpl.SoundChannelsImpl implements SoundChannels {

        public SoundChannelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Key<Key.SoundChannel> ui() {
            return null;
        }

    }

}
