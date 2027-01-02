package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1194Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1202Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1202PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1202Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1200Platform.Blocks blocks;
    private @Nullable Minecraft1200Platform.Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1194Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1200Platform.Particles particles;
    private @Nullable Minecraft1200Platform.Loots loots;
    private @Nullable Minecraft1200Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1200Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft1200Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Minecraft1200Platform.Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable Minecraft1200Platform.ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft1200Platform.BiomeTags biomeTags;
    private @Nullable Minecraft1190Platform.StructureTags structureTags;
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

    public Minecraft1202PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.20.2";
    }

    @Override
    public int dataVersion() {
        return 3578;
    }

    @Override
    public int assetVersion() {
        return 18;
    }

    @Override
    public @NotNull Minecraft1200Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1200PlatformImpl.BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Minecraft1200Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft1200PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Minecraft1194Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1194PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft1200Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1200PlatformImpl.ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Minecraft1200Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1200PlatformImpl.LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Minecraft1200Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1200PlatformImpl.BiomesImpl(this.nexo);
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
    public @NotNull Minecraft1200Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1200PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1200Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1200PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Minecraft1200Platform.Models models() {
        if (this.models == null) {
            this.models = new Minecraft1200PlatformImpl.ModelsImpl(this.nexo);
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
    public @NotNull Minecraft1200Platform.ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new Minecraft1200PlatformImpl.ItemTagsImpl();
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
    public @NotNull Minecraft1200Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft1200PlatformImpl.BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft1190Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft1190PlatformImpl.StructureTagsImpl();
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
        result.put(Feature.Type.BLOCK, buildMap(1003, Minecraft1200PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1255, Minecraft1200PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(124, Minecraft1194PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1485, Minecraft1202PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(94, Minecraft1200PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1091, Minecraft1200PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(232, Minecraft1202PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(33, Minecraft1200PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(81, Minecraft1202PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1589, Minecraft1202PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.sponge.absorb", "block.sponge.break", "block.sponge.fall", "block.sponge.hit", "block.sponge.place", "block.sponge.step", "block.wet_sponge.break", "block.wet_sponge.fall",
                "block.wet_sponge.hit", "block.wet_sponge.place", "block.wet_sponge.step"
        );
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyDecorationsMap(map);
        putSame(map, "ore_diamond_medium");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyCommandsMap(map);
        putSame(map, "random");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyDataMap(map);
        putSame(map,
                "barrier/waterlogged", "creeper_head/powered", "creeper_wall_head/powered", "dragon_head/powered", "dragon_wall_head/powered", "piglin_head/powered", "piglin_wall_head/powered", "player_head/powered",
                "player_wall_head/powered", "skeleton_skull/powered", "skeleton_wall_skull/powered", "wither_skeleton_skull/powered", "wither_skeleton_wall_skull/powered", "zombie_head/powered", "zombie_wall_head/powered"
        );
        map.put("generic.max_absorption", "generic/max_absorption");
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class SoundsImpl extends Minecraft1200PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpongeAbsorb() {
            return get("block.sponge.absorb");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpongeBreak() {
            return get("block.sponge.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpongeFall() {
            return get("block.sponge.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpongeHit() {
            return get("block.sponge.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpongePlace() {
            return get("block.sponge.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSpongeStep() {
            return get("block.sponge.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetSpongeBreak() {
            return get("block.wet_sponge.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetSpongeFall() {
            return get("block.wet_sponge.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetSpongeHit() {
            return get("block.wet_sponge.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetSpongePlace() {
            return get("block.wet_sponge.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetSpongeStep() {
            return get("block.wet_sponge.step");
        }

    }

    static class DecorationsImpl extends Minecraft1194PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDiamondMedium() {
            return get("ore_diamond_medium");
        }

    }

    static class CommandsImpl extends Minecraft1200PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> random() {
            return get("random");
        }

    }

    static class AttributesImpl extends Minecraft1140PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericMaxAbsorption() {
            return getDouble("generic/max_absorption");
        }

    }

    static class PropertiesImpl extends Minecraft1200PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> barrierWaterlogged() {
            return getConstrained("barrier/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadPowered() {
            return getConstrained("creeper_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadPowered() {
            return getConstrained("creeper_wall_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadPowered() {
            return getConstrained("dragon_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadPowered() {
            return getConstrained("dragon_wall_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadPowered() {
            return getConstrained("piglin_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadPowered() {
            return getConstrained("piglin_wall_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> playerHeadPowered() {
            return getConstrained("player_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> playerWallHeadPowered() {
            return getConstrained("player_wall_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullPowered() {
            return getConstrained("skeleton_skull/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullPowered() {
            return getConstrained("skeleton_wall_skull/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonSkullPowered() {
            return getConstrained("wither_skeleton_skull/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonWallSkullPowered() {
            return getConstrained("wither_skeleton_wall_skull/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadPowered() {
            return getConstrained("zombie_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadPowered() {
            return getConstrained("zombie_wall_head/powered");
        }

    }

    static class ImagesImpl extends Minecraft1200PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> guiRealmsAdventure() {
            return get("textures/gui/realms/adventure.png");
        }

        @Override
        public @Nullable Resource<Image> guiRealmsEmptyFrame() {
            return get("textures/gui/realms/empty_frame.png");
        }

        @Override
        public @Nullable Resource<Image> guiRealmsExperience() {
            return get("textures/gui/realms/experience.png");
        }

        @Override
        public @Nullable Resource<Image> guiRealmsInspiration() {
            return get("textures/gui/realms/inspiration.png");
        }

        @Override
        public @Nullable Resource<Image> guiRealmsNewWorld() {
            return get("textures/gui/realms/new_world.png");
        }

        @Override
        public @Nullable Resource<Image> guiRealmsNoRealms() {
            return get("textures/gui/realms/no_realms.png");
        }

        @Override
        public @Nullable Resource<Image> guiRealmsSurvivalSpawn() {
            return get("textures/gui/realms/survival_spawn.png");
        }

        @Override
        public @Nullable Resource<Image> guiRealmsUpload() {
            return get("textures/gui/realms/upload.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsBoxObtained() {
            return get("textures/gui/sprites/advancements/box_obtained.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsBoxUnobtained() {
            return get("textures/gui/sprites/advancements/box_unobtained.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsChallengeFrameObtained() {
            return get("textures/gui/sprites/advancements/challenge_frame_obtained.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsChallengeFrameUnobtained() {
            return get("textures/gui/sprites/advancements/challenge_frame_unobtained.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsGoalFrameObtained() {
            return get("textures/gui/sprites/advancements/goal_frame_obtained.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsGoalFrameUnobtained() {
            return get("textures/gui/sprites/advancements/goal_frame_unobtained.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveLeft() {
            return get("textures/gui/sprites/advancements/tab_above_left.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveLeftSelected() {
            return get("textures/gui/sprites/advancements/tab_above_left_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveMiddle() {
            return get("textures/gui/sprites/advancements/tab_above_middle.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveMiddleSelected() {
            return get("textures/gui/sprites/advancements/tab_above_middle_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveRight() {
            return get("textures/gui/sprites/advancements/tab_above_right.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveRightSelected() {
            return get("textures/gui/sprites/advancements/tab_above_right_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowLeft() {
            return get("textures/gui/sprites/advancements/tab_below_left.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowLeftSelected() {
            return get("textures/gui/sprites/advancements/tab_below_left_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowMiddle() {
            return get("textures/gui/sprites/advancements/tab_below_middle.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowMiddleSelected() {
            return get("textures/gui/sprites/advancements/tab_below_middle_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowRight() {
            return get("textures/gui/sprites/advancements/tab_below_right.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowRightSelected() {
            return get("textures/gui/sprites/advancements/tab_below_right_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftBottom() {
            return get("textures/gui/sprites/advancements/tab_left_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftBottomSelected() {
            return get("textures/gui/sprites/advancements/tab_left_bottom_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftMiddle() {
            return get("textures/gui/sprites/advancements/tab_left_middle.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftMiddleSelected() {
            return get("textures/gui/sprites/advancements/tab_left_middle_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftTop() {
            return get("textures/gui/sprites/advancements/tab_left_top.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftTopSelected() {
            return get("textures/gui/sprites/advancements/tab_left_top_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabRightBottom() {
            return get("textures/gui/sprites/advancements/tab_right_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabRightBottomSelected() {
            return get("textures/gui/sprites/advancements/tab_right_bottom_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabRightMiddle() {
            return get("textures/gui/sprites/advancements/tab_right_middle.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabRightMiddleSelected() {
            return get("textures/gui/sprites/advancements/tab_right_middle_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabRightTop() {
            return get("textures/gui/sprites/advancements/tab_right_top.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTabRightTopSelected() {
            return get("textures/gui/sprites/advancements/tab_right_top_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTaskFrameObtained() {
            return get("textures/gui/sprites/advancements/task_frame_obtained.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTaskFrameUnobtained() {
            return get("textures/gui/sprites/advancements/task_frame_unobtained.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesAdvancementsTitleBox() {
            return get("textures/gui/sprites/advancements/title_box.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBackupChanges() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBackupChangesHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBackupRestore() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBackupRestoreHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarBlueBackground() {
            return get("textures/gui/sprites/boss_bar/blue_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarBlueProgress() {
            return get("textures/gui/sprites/boss_bar/blue_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarGreenBackground() {
            return get("textures/gui/sprites/boss_bar/green_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarGreenProgress() {
            return get("textures/gui/sprites/boss_bar/green_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarNotched10Background() {
            return get("textures/gui/sprites/boss_bar/notched_10_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarNotched10Progress() {
            return get("textures/gui/sprites/boss_bar/notched_10_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarNotched12Background() {
            return get("textures/gui/sprites/boss_bar/notched_12_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarNotched12Progress() {
            return get("textures/gui/sprites/boss_bar/notched_12_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarNotched20Background() {
            return get("textures/gui/sprites/boss_bar/notched_20_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarNotched20Progress() {
            return get("textures/gui/sprites/boss_bar/notched_20_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarNotched6Background() {
            return get("textures/gui/sprites/boss_bar/notched_6_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarNotched6Progress() {
            return get("textures/gui/sprites/boss_bar/notched_6_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarPinkBackground() {
            return get("textures/gui/sprites/boss_bar/pink_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarPinkProgress() {
            return get("textures/gui/sprites/boss_bar/pink_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarPurpleBackground() {
            return get("textures/gui/sprites/boss_bar/purple_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarPurpleProgress() {
            return get("textures/gui/sprites/boss_bar/purple_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarRedBackground() {
            return get("textures/gui/sprites/boss_bar/red_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarRedProgress() {
            return get("textures/gui/sprites/boss_bar/red_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarWhiteBackground() {
            return get("textures/gui/sprites/boss_bar/white_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarWhiteProgress() {
            return get("textures/gui/sprites/boss_bar/white_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarYellowBackground() {
            return get("textures/gui/sprites/boss_bar/yellow_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesBossBarYellowProgress() {
            return get("textures/gui/sprites/boss_bar/yellow_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerAnvilError() {
            return get("textures/gui/sprites/container/anvil/error.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerAnvilTextField() {
            return get("textures/gui/sprites/container/anvil/text_field.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerAnvilTextFieldDisabled() {
            return get("textures/gui/sprites/container/anvil/text_field_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBeaconButton() {
            return get("textures/gui/sprites/container/beacon/button.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBeaconButtonDisabled() {
            return get("textures/gui/sprites/container/beacon/button_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBeaconButtonHighlighted() {
            return get("textures/gui/sprites/container/beacon/button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBeaconButtonSelected() {
            return get("textures/gui/sprites/container/beacon/button_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBeaconCancel() {
            return get("textures/gui/sprites/container/beacon/cancel.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBeaconConfirm() {
            return get("textures/gui/sprites/container/beacon/confirm.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBlastFurnaceBurnProgress() {
            return get("textures/gui/sprites/container/blast_furnace/burn_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBlastFurnaceLitProgress() {
            return get("textures/gui/sprites/container/blast_furnace/lit_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBrewingStandBrewProgress() {
            return get("textures/gui/sprites/container/brewing_stand/brew_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBrewingStandBubbles() {
            return get("textures/gui/sprites/container/brewing_stand/bubbles.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBrewingStandFuelLength() {
            return get("textures/gui/sprites/container/brewing_stand/fuel_length.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBundleBackground() {
            return get("textures/gui/sprites/container/bundle/background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBundleBlockedSlot() {
            return get("textures/gui/sprites/container/bundle/blocked_slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerBundleSlot() {
            return get("textures/gui/sprites/container/bundle/slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCartographyTableDuplicatedMap() {
            return get("textures/gui/sprites/container/cartography_table/duplicated_map.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCartographyTableError() {
            return get("textures/gui/sprites/container/cartography_table/error.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCartographyTableLocked() {
            return get("textures/gui/sprites/container/cartography_table/locked.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCartographyTableMap() {
            return get("textures/gui/sprites/container/cartography_table/map.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCartographyTableScaledMap() {
            return get("textures/gui/sprites/container/cartography_table/scaled_map.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryScroller() {
            return get("textures/gui/sprites/container/creative_inventory/scroller.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryScrollerDisabled() {
            return get("textures/gui/sprites/container/creative_inventory/scroller_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected1() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_1.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected2() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_2.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected3() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_3.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected4() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_4.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected5() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_5.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected6() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_6.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected7() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_7.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected1() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_1.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected2() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_2.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected3() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_3.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected4() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_4.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected5() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_5.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected6() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_6.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected7() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_7.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected1() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_1.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected2() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_2.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected3() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_3.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected4() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_4.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected5() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_5.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected6() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_6.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected7() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_7.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected1() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_1.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected2() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_2.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected3() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_3.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected4() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_4.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected5() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_5.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected6() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_6.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected7() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_7.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerEnchantingTableEnchantmentSlot() {
            return get("textures/gui/sprites/container/enchanting_table/enchantment_slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerEnchantingTableEnchantmentSlotDisabled() {
            return get("textures/gui/sprites/container/enchanting_table/enchantment_slot_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerEnchantingTableEnchantmentSlotHighlighted() {
            return get("textures/gui/sprites/container/enchanting_table/enchantment_slot_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel1() {
            return get("textures/gui/sprites/container/enchanting_table/level_1.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel1Disabled() {
            return get("textures/gui/sprites/container/enchanting_table/level_1_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel2() {
            return get("textures/gui/sprites/container/enchanting_table/level_2.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel2Disabled() {
            return get("textures/gui/sprites/container/enchanting_table/level_2_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel3() {
            return get("textures/gui/sprites/container/enchanting_table/level_3.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel3Disabled() {
            return get("textures/gui/sprites/container/enchanting_table/level_3_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerFurnaceBurnProgress() {
            return get("textures/gui/sprites/container/furnace/burn_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerFurnaceLitProgress() {
            return get("textures/gui/sprites/container/furnace/lit_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerGrindstoneError() {
            return get("textures/gui/sprites/container/grindstone/error.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerHorseArmorSlot() {
            return get("textures/gui/sprites/container/horse/armor_slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerHorseChestSlots() {
            return get("textures/gui/sprites/container/horse/chest_slots.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerHorseLlamaArmorSlot() {
            return get("textures/gui/sprites/container/horse/llama_armor_slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerHorseSaddleSlot() {
            return get("textures/gui/sprites/container/horse/saddle_slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackgroundLarge() {
            return get("textures/gui/sprites/container/inventory/effect_background_large.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackgroundSmall() {
            return get("textures/gui/sprites/container/inventory/effect_background_small.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerLoomBannerSlot() {
            return get("textures/gui/sprites/container/loom/banner_slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerLoomDyeSlot() {
            return get("textures/gui/sprites/container/loom/dye_slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerLoomError() {
            return get("textures/gui/sprites/container/loom/error.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerLoomPattern() {
            return get("textures/gui/sprites/container/loom/pattern.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerLoomPatternHighlighted() {
            return get("textures/gui/sprites/container/loom/pattern_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerLoomPatternSelected() {
            return get("textures/gui/sprites/container/loom/pattern_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerLoomPatternSlot() {
            return get("textures/gui/sprites/container/loom/pattern_slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerLoomScroller() {
            return get("textures/gui/sprites/container/loom/scroller.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerLoomScrollerDisabled() {
            return get("textures/gui/sprites/container/loom/scroller_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSlot() {
            return get("textures/gui/sprites/container/slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSmithingError() {
            return get("textures/gui/sprites/container/smithing/error.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSmokerBurnProgress() {
            return get("textures/gui/sprites/container/smoker/burn_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerSmokerLitProgress() {
            return get("textures/gui/sprites/container/smoker/lit_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerStonecutterRecipe() {
            return get("textures/gui/sprites/container/stonecutter/recipe.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerStonecutterRecipeHighlighted() {
            return get("textures/gui/sprites/container/stonecutter/recipe_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerStonecutterRecipeSelected() {
            return get("textures/gui/sprites/container/stonecutter/recipe_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerStonecutterScroller() {
            return get("textures/gui/sprites/container/stonecutter/scroller.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerStonecutterScrollerDisabled() {
            return get("textures/gui/sprites/container/stonecutter/scroller_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerVillagerDiscountStrikethrough() {
            return get("textures/gui/sprites/container/villager/discount_strikethrough.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerVillagerExperienceBarBackground() {
            return get("textures/gui/sprites/container/villager/experience_bar_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerVillagerExperienceBarCurrent() {
            return get("textures/gui/sprites/container/villager/experience_bar_current.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerVillagerExperienceBarResult() {
            return get("textures/gui/sprites/container/villager/experience_bar_result.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerVillagerOutOfStock() {
            return get("textures/gui/sprites/container/villager/out_of_stock.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerVillagerScroller() {
            return get("textures/gui/sprites/container/villager/scroller.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerVillagerScrollerDisabled() {
            return get("textures/gui/sprites/container/villager/scroller_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerVillagerTradeArrow() {
            return get("textures/gui/sprites/container/villager/trade_arrow.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerVillagerTradeArrowOutOfStock() {
            return get("textures/gui/sprites/container/villager/trade_arrow_out_of_stock.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesGamemodeSwitcherSelection() {
            return get("textures/gui/sprites/gamemode_switcher/selection.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesGamemodeSwitcherSlot() {
            return get("textures/gui/sprites/gamemode_switcher/slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudAir() {
            return get("textures/gui/sprites/hud/air.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudAirBursting() {
            return get("textures/gui/sprites/hud/air_bursting.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudArmorEmpty() {
            return get("textures/gui/sprites/hud/armor_empty.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudArmorFull() {
            return get("textures/gui/sprites/hud/armor_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudArmorHalf() {
            return get("textures/gui/sprites/hud/armor_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudCrosshair() {
            return get("textures/gui/sprites/hud/crosshair.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudCrosshairAttackIndicatorBackground() {
            return get("textures/gui/sprites/hud/crosshair_attack_indicator_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudCrosshairAttackIndicatorFull() {
            return get("textures/gui/sprites/hud/crosshair_attack_indicator_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudCrosshairAttackIndicatorProgress() {
            return get("textures/gui/sprites/hud/crosshair_attack_indicator_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudEffectBackground() {
            return get("textures/gui/sprites/hud/effect_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudEffectBackgroundAmbient() {
            return get("textures/gui/sprites/hud/effect_background_ambient.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudExperienceBarBackground() {
            return get("textures/gui/sprites/hud/experience_bar_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudExperienceBarProgress() {
            return get("textures/gui/sprites/hud/experience_bar_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudFoodEmpty() {
            return get("textures/gui/sprites/hud/food_empty.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudFoodEmptyHunger() {
            return get("textures/gui/sprites/hud/food_empty_hunger.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudFoodFull() {
            return get("textures/gui/sprites/hud/food_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudFoodFullHunger() {
            return get("textures/gui/sprites/hud/food_full_hunger.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudFoodHalf() {
            return get("textures/gui/sprites/hud/food_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudFoodHalfHunger() {
            return get("textures/gui/sprites/hud/food_half_hunger.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingFull() {
            return get("textures/gui/sprites/hud/heart/absorbing_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingFullBlinking() {
            return get("textures/gui/sprites/hud/heart/absorbing_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHalf() {
            return get("textures/gui/sprites/hud/heart/absorbing_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/absorbing_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreFull() {
            return get("textures/gui/sprites/hud/heart/absorbing_hardcore_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreFullBlinking() {
            return get("textures/gui/sprites/hud/heart/absorbing_hardcore_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreHalf() {
            return get("textures/gui/sprites/hud/heart/absorbing_hardcore_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/absorbing_hardcore_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartContainer() {
            return get("textures/gui/sprites/hud/heart/container.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartContainerBlinking() {
            return get("textures/gui/sprites/hud/heart/container_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartContainerHardcore() {
            return get("textures/gui/sprites/hud/heart/container_hardcore.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartContainerHardcoreBlinking() {
            return get("textures/gui/sprites/hud/heart/container_hardcore_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartFrozenFull() {
            return get("textures/gui/sprites/hud/heart/frozen_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartFrozenFullBlinking() {
            return get("textures/gui/sprites/hud/heart/frozen_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartFrozenHalf() {
            return get("textures/gui/sprites/hud/heart/frozen_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartFrozenHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/frozen_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreFull() {
            return get("textures/gui/sprites/hud/heart/frozen_hardcore_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreFullBlinking() {
            return get("textures/gui/sprites/hud/heart/frozen_hardcore_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreHalf() {
            return get("textures/gui/sprites/hud/heart/frozen_hardcore_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/frozen_hardcore_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartFull() {
            return get("textures/gui/sprites/hud/heart/full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartFullBlinking() {
            return get("textures/gui/sprites/hud/heart/full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartHalf() {
            return get("textures/gui/sprites/hud/heart/half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartHardcoreFull() {
            return get("textures/gui/sprites/hud/heart/hardcore_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartHardcoreFullBlinking() {
            return get("textures/gui/sprites/hud/heart/hardcore_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartHardcoreHalf() {
            return get("textures/gui/sprites/hud/heart/hardcore_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartHardcoreHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/hardcore_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartPoisonedFull() {
            return get("textures/gui/sprites/hud/heart/poisoned_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartPoisonedFullBlinking() {
            return get("textures/gui/sprites/hud/heart/poisoned_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHalf() {
            return get("textures/gui/sprites/hud/heart/poisoned_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/poisoned_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreFull() {
            return get("textures/gui/sprites/hud/heart/poisoned_hardcore_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreFullBlinking() {
            return get("textures/gui/sprites/hud/heart/poisoned_hardcore_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreHalf() {
            return get("textures/gui/sprites/hud/heart/poisoned_hardcore_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/poisoned_hardcore_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartVehicleContainer() {
            return get("textures/gui/sprites/hud/heart/vehicle_container.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartVehicleFull() {
            return get("textures/gui/sprites/hud/heart/vehicle_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartVehicleHalf() {
            return get("textures/gui/sprites/hud/heart/vehicle_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartWitheredFull() {
            return get("textures/gui/sprites/hud/heart/withered_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartWitheredFullBlinking() {
            return get("textures/gui/sprites/hud/heart/withered_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartWitheredHalf() {
            return get("textures/gui/sprites/hud/heart/withered_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartWitheredHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/withered_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreFull() {
            return get("textures/gui/sprites/hud/heart/withered_hardcore_full.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreFullBlinking() {
            return get("textures/gui/sprites/hud/heart/withered_hardcore_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreHalf() {
            return get("textures/gui/sprites/hud/heart/withered_hardcore_half.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/withered_hardcore_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHotbar() {
            return get("textures/gui/sprites/hud/hotbar.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHotbarAttackIndicatorBackground() {
            return get("textures/gui/sprites/hud/hotbar_attack_indicator_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHotbarAttackIndicatorProgress() {
            return get("textures/gui/sprites/hud/hotbar_attack_indicator_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHotbarOffhandLeft() {
            return get("textures/gui/sprites/hud/hotbar_offhand_left.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHotbarOffhandRight() {
            return get("textures/gui/sprites/hud/hotbar_offhand_right.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudHotbarSelection() {
            return get("textures/gui/sprites/hud/hotbar_selection.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudJumpBarBackground() {
            return get("textures/gui/sprites/hud/jump_bar_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudJumpBarCooldown() {
            return get("textures/gui/sprites/hud/jump_bar_cooldown.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesHudJumpBarProgress() {
            return get("textures/gui/sprites/hud/jump_bar_progress.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconAccessibility() {
            return get("textures/gui/sprites/icon/accessibility.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconChatModified() {
            return get("textures/gui/sprites/icon/chat_modified.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconCheckmark() {
            return get("textures/gui/sprites/icon/checkmark.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconDraftReport() {
            return get("textures/gui/sprites/icon/draft_report.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconInfo() {
            return get("textures/gui/sprites/icon/info.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconInvite() {
            return get("textures/gui/sprites/icon/invite.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconLanguage() {
            return get("textures/gui/sprites/icon/language.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconLink() {
            return get("textures/gui/sprites/icon/link.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconLinkHighlighted() {
            return get("textures/gui/sprites/icon/link_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconNewRealm() {
            return get("textures/gui/sprites/icon/new_realm.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconNews() {
            return get("textures/gui/sprites/icon/news.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconPing1() {
            return get("textures/gui/sprites/icon/ping_1.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconPing2() {
            return get("textures/gui/sprites/icon/ping_2.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconPing3() {
            return get("textures/gui/sprites/icon/ping_3.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconPing4() {
            return get("textures/gui/sprites/icon/ping_4.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconPing5() {
            return get("textures/gui/sprites/icon/ping_5.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconPingUnknown() {
            return get("textures/gui/sprites/icon/ping_unknown.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconSearch() {
            return get("textures/gui/sprites/icon/search.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconTrialAvailable() {
            return get("textures/gui/sprites/icon/trial_available.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconUnseenNotification() {
            return get("textures/gui/sprites/icon/unseen_notification.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconVideoLink() {
            return get("textures/gui/sprites/icon/video_link.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesIconVideoLinkHighlighted() {
            return get("textures/gui/sprites/icon/video_link_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesNotification1() {
            return get("textures/gui/sprites/notification/1.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesNotification2() {
            return get("textures/gui/sprites/notification/2.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesNotification3() {
            return get("textures/gui/sprites/notification/3.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesNotification4() {
            return get("textures/gui/sprites/notification/4.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesNotification5() {
            return get("textures/gui/sprites/notification/5.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesNotificationMore() {
            return get("textures/gui/sprites/notification/more.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPendingInviteAccept() {
            return get("textures/gui/sprites/pending_invite/accept.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPendingInviteAcceptHighlighted() {
            return get("textures/gui/sprites/pending_invite/accept_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPendingInviteReject() {
            return get("textures/gui/sprites/pending_invite/reject.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPendingInviteRejectHighlighted() {
            return get("textures/gui/sprites/pending_invite/reject_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPlayerListMakeOperator() {
            return get("textures/gui/sprites/player_list/make_operator.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPlayerListMakeOperatorHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPlayerListRemoveOperator() {
            return get("textures/gui/sprites/player_list/remove_operator.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPlayerListRemoveOperatorHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPlayerListRemovePlayer() {
            return get("textures/gui/sprites/player_list/remove_player.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPlayerListRemovePlayerHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesPopupBackground() {
            return get("textures/gui/sprites/popup/background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRealmStatusClosed() {
            return get("textures/gui/sprites/realm_status/closed.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRealmStatusExpired() {
            return get("textures/gui/sprites/realm_status/expired.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRealmStatusExpiresSoon() {
            return get("textures/gui/sprites/realm_status/expires_soon.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRealmStatusOpen() {
            return get("textures/gui/sprites/realm_status/open.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookButton() {
            return get("textures/gui/sprites/recipe_book/button.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookButtonHighlighted() {
            return get("textures/gui/sprites/recipe_book/button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlay() {
            return get("textures/gui/sprites/recipe_book/crafting_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlayDisabled() {
            return get("textures/gui/sprites/recipe_book/crafting_overlay_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlayDisabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/crafting_overlay_disabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlayHighlighted() {
            return get("textures/gui/sprites/recipe_book/crafting_overlay_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFilterDisabled() {
            return get("textures/gui/sprites/recipe_book/filter_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFilterDisabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/filter_disabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFilterEnabled() {
            return get("textures/gui/sprites/recipe_book/filter_enabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFilterEnabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/filter_enabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterDisabled() {
            return get("textures/gui/sprites/recipe_book/furnace_filter_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterDisabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/furnace_filter_disabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterEnabled() {
            return get("textures/gui/sprites/recipe_book/furnace_filter_enabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterEnabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/furnace_filter_enabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlay() {
            return get("textures/gui/sprites/recipe_book/furnace_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlayDisabled() {
            return get("textures/gui/sprites/recipe_book/furnace_overlay_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlayDisabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/furnace_overlay_disabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlayHighlighted() {
            return get("textures/gui/sprites/recipe_book/furnace_overlay_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookOverlayRecipe() {
            return get("textures/gui/sprites/recipe_book/overlay_recipe.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookPageBackward() {
            return get("textures/gui/sprites/recipe_book/page_backward.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookPageBackwardHighlighted() {
            return get("textures/gui/sprites/recipe_book/page_backward_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookPageForward() {
            return get("textures/gui/sprites/recipe_book/page_forward.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookPageForwardHighlighted() {
            return get("textures/gui/sprites/recipe_book/page_forward_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookSlotCraftable() {
            return get("textures/gui/sprites/recipe_book/slot_craftable.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookSlotManyCraftable() {
            return get("textures/gui/sprites/recipe_book/slot_many_craftable.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookSlotManyUncraftable() {
            return get("textures/gui/sprites/recipe_book/slot_many_uncraftable.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookSlotUncraftable() {
            return get("textures/gui/sprites/recipe_book/slot_uncraftable.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookTab() {
            return get("textures/gui/sprites/recipe_book/tab.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesRecipeBookTabSelected() {
            return get("textures/gui/sprites/recipe_book/tab_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListIncompatible() {
            return get("textures/gui/sprites/server_list/incompatible.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListJoin() {
            return get("textures/gui/sprites/server_list/join.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListJoinHighlighted() {
            return get("textures/gui/sprites/server_list/join_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListMoveDown() {
            return get("textures/gui/sprites/server_list/move_down.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListMoveDownHighlighted() {
            return get("textures/gui/sprites/server_list/move_down_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListMoveUp() {
            return get("textures/gui/sprites/server_list/move_up.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListMoveUpHighlighted() {
            return get("textures/gui/sprites/server_list/move_up_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListPing1() {
            return get("textures/gui/sprites/server_list/ping_1.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListPing2() {
            return get("textures/gui/sprites/server_list/ping_2.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListPing3() {
            return get("textures/gui/sprites/server_list/ping_3.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListPing4() {
            return get("textures/gui/sprites/server_list/ping_4.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListPing5() {
            return get("textures/gui/sprites/server_list/ping_5.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListPinging1() {
            return get("textures/gui/sprites/server_list/pinging_1.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListPinging2() {
            return get("textures/gui/sprites/server_list/pinging_2.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListPinging3() {
            return get("textures/gui/sprites/server_list/pinging_3.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListPinging4() {
            return get("textures/gui/sprites/server_list/pinging_4.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListPinging5() {
            return get("textures/gui/sprites/server_list/pinging_5.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesServerListUnreachable() {
            return get("textures/gui/sprites/server_list/unreachable.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSocialInteractionsBackground() {
            return get("textures/gui/sprites/social_interactions/background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSocialInteractionsMuteButton() {
            return get("textures/gui/sprites/social_interactions/mute_button.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSocialInteractionsMuteButtonHighlighted() {
            return get("textures/gui/sprites/social_interactions/mute_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSocialInteractionsReportButton() {
            return get("textures/gui/sprites/social_interactions/report_button.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSocialInteractionsReportButtonDisabled() {
            return get("textures/gui/sprites/social_interactions/report_button_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSocialInteractionsReportButtonHighlighted() {
            return get("textures/gui/sprites/social_interactions/report_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSocialInteractionsUnmuteButton() {
            return get("textures/gui/sprites/social_interactions/unmute_button.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSocialInteractionsUnmuteButtonHighlighted() {
            return get("textures/gui/sprites/social_interactions/unmute_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSpectatorClose() {
            return get("textures/gui/sprites/spectator/close.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSpectatorScrollLeft() {
            return get("textures/gui/sprites/spectator/scroll_left.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSpectatorScrollRight() {
            return get("textures/gui/sprites/spectator/scroll_right.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSpectatorTeleportToPlayer() {
            return get("textures/gui/sprites/spectator/teleport_to_player.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesSpectatorTeleportToTeam() {
            return get("textures/gui/sprites/spectator/teleport_to_team.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesStatisticsBlockMined() {
            return get("textures/gui/sprites/statistics/block_mined.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesStatisticsHeader() {
            return get("textures/gui/sprites/statistics/header.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesStatisticsItemBroken() {
            return get("textures/gui/sprites/statistics/item_broken.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesStatisticsItemCrafted() {
            return get("textures/gui/sprites/statistics/item_crafted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesStatisticsItemDropped() {
            return get("textures/gui/sprites/statistics/item_dropped.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesStatisticsItemPickedUp() {
            return get("textures/gui/sprites/statistics/item_picked_up.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesStatisticsItemUsed() {
            return get("textures/gui/sprites/statistics/item_used.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesStatisticsSortDown() {
            return get("textures/gui/sprites/statistics/sort_down.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesStatisticsSortUp() {
            return get("textures/gui/sprites/statistics/sort_up.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastAdvancement() {
            return get("textures/gui/sprites/toast/advancement.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastMouse() {
            return get("textures/gui/sprites/toast/mouse.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastMovementKeys() {
            return get("textures/gui/sprites/toast/movement_keys.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastRecipe() {
            return get("textures/gui/sprites/toast/recipe.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastRecipeBook() {
            return get("textures/gui/sprites/toast/recipe_book.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastRightClick() {
            return get("textures/gui/sprites/toast/right_click.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastSocialInteractions() {
            return get("textures/gui/sprites/toast/social_interactions.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastSystem() {
            return get("textures/gui/sprites/toast/system.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastTree() {
            return get("textures/gui/sprites/toast/tree.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastTutorial() {
            return get("textures/gui/sprites/toast/tutorial.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesToastWoodenPlanks() {
            return get("textures/gui/sprites/toast/wooden_planks.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesTransferableListMoveDown() {
            return get("textures/gui/sprites/transferable_list/move_down.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesTransferableListMoveDownHighlighted() {
            return get("textures/gui/sprites/transferable_list/move_down_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesTransferableListMoveUp() {
            return get("textures/gui/sprites/transferable_list/move_up.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesTransferableListMoveUpHighlighted() {
            return get("textures/gui/sprites/transferable_list/move_up_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesTransferableListSelect() {
            return get("textures/gui/sprites/transferable_list/select.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesTransferableListSelectHighlighted() {
            return get("textures/gui/sprites/transferable_list/select_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesTransferableListUnselect() {
            return get("textures/gui/sprites/transferable_list/unselect.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesTransferableListUnselectHighlighted() {
            return get("textures/gui/sprites/transferable_list/unselect_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetButton() {
            return get("textures/gui/sprites/widget/button.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetButtonDisabled() {
            return get("textures/gui/sprites/widget/button_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetButtonHighlighted() {
            return get("textures/gui/sprites/widget/button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetCheckbox() {
            return get("textures/gui/sprites/widget/checkbox.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetCheckboxHighlighted() {
            return get("textures/gui/sprites/widget/checkbox_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetCheckboxSelected() {
            return get("textures/gui/sprites/widget/checkbox_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetCheckboxSelectedHighlighted() {
            return get("textures/gui/sprites/widget/checkbox_selected_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetCrossButton() {
            return get("textures/gui/sprites/widget/cross_button.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetCrossButtonHighlighted() {
            return get("textures/gui/sprites/widget/cross_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetLockedButton() {
            return get("textures/gui/sprites/widget/locked_button.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetLockedButtonDisabled() {
            return get("textures/gui/sprites/widget/locked_button_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetLockedButtonHighlighted() {
            return get("textures/gui/sprites/widget/locked_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetPageBackward() {
            return get("textures/gui/sprites/widget/page_backward.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetPageBackwardHighlighted() {
            return get("textures/gui/sprites/widget/page_backward_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetPageForward() {
            return get("textures/gui/sprites/widget/page_forward.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetPageForwardHighlighted() {
            return get("textures/gui/sprites/widget/page_forward_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetScroller() {
            return get("textures/gui/sprites/widget/scroller.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetSlider() {
            return get("textures/gui/sprites/widget/slider.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetSliderHandle() {
            return get("textures/gui/sprites/widget/slider_handle.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetSliderHandleHighlighted() {
            return get("textures/gui/sprites/widget/slider_handle_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetSliderHighlighted() {
            return get("textures/gui/sprites/widget/slider_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetSlotFrame() {
            return get("textures/gui/sprites/widget/slot_frame.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetTab() {
            return get("textures/gui/sprites/widget/tab.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetTabHighlighted() {
            return get("textures/gui/sprites/widget/tab_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetTabSelected() {
            return get("textures/gui/sprites/widget/tab_selected.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetTabSelectedHighlighted() {
            return get("textures/gui/sprites/widget/tab_selected_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetTextField() {
            return get("textures/gui/sprites/widget/text_field.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetTextFieldHighlighted() {
            return get("textures/gui/sprites/widget/text_field_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetUnlockedButton() {
            return get("textures/gui/sprites/widget/unlocked_button.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetUnlockedButtonDisabled() {
            return get("textures/gui/sprites/widget/unlocked_button_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetUnlockedButtonHighlighted() {
            return get("textures/gui/sprites/widget/unlocked_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWorldListError() {
            return get("textures/gui/sprites/world_list/error.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWorldListErrorHighlighted() {
            return get("textures/gui/sprites/world_list/error_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWorldListJoin() {
            return get("textures/gui/sprites/world_list/join.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWorldListJoinHighlighted() {
            return get("textures/gui/sprites/world_list/join_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWorldListMarkedJoin() {
            return get("textures/gui/sprites/world_list/marked_join.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWorldListMarkedJoinHighlighted() {
            return get("textures/gui/sprites/world_list/marked_join_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWorldListWarning() {
            return get("textures/gui/sprites/world_list/warning.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWorldListWarningHighlighted() {
            return get("textures/gui/sprites/world_list/warning_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> guiTitleRealms() {
            return get("textures/gui/title/realms.png");
        }

    }

    static class BlockTagsImpl extends Minecraft1200PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag camelSandStepSoundBlocks() {
            return Feature.Tag.of("minecraft", "camel_sand_step_sound_blocks");
        }

        @Override
        public @NotNull Feature.Tag concretePowder() {
            return Feature.Tag.of("minecraft", "concrete_powder");
        }

    }

    static class EntityTagsImpl extends Minecraft1194PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag nonControllingRider() {
            return Feature.Tag.of("minecraft", "non_controlling_rider");
        }

    }

}
