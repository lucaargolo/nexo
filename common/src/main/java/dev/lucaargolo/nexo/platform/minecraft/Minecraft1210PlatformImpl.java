package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1205Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1210Platform;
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

public final class Minecraft1210PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1210Platform {

    private @Nullable Minecraft1205Platform.Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1205Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1205Platform.Particles particles;
    private @Nullable Minecraft1205Platform.Loots loots;
    private @Nullable Minecraft1200Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1205Platform.Commands commands;
    private @Nullable Data data;
    private @Nullable Attributes attributes;
    private @Nullable Minecraft1205Platform.Properties properties;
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

    public Minecraft1210PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21";
    }

    @Override
    public int dataVersion() {
        return 3953;
    }

    @Override
    public int assetVersion() {
        return 34;
    }

    @Override
    public @NotNull Minecraft1205Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1205PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft1205Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1205PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft1205Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1205PlatformImpl.ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Minecraft1205Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1205PlatformImpl.LootsImpl(this.nexo);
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
    public @NotNull Minecraft1205Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1205PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft1205Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1205PlatformImpl.PropertiesImpl(this.nexo);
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
        result.put(Feature.Type.ENTITY, buildMap(130, Minecraft1205PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1611, Minecraft1210PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1205PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(233, Minecraft1210PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1812, Minecraft1210PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyItemsMap(map);
        putSame(map, "music_disc_creator", "music_disc_creator_music_box", "music_disc_precipice");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applySoundsMap(map);
        removeAll(map, "block.trial_spawner.ambient_charged", "block.trial_spawner.charge_activate");
        putSame(map, "block.trial_spawner.ambient_ominous", "block.trial_spawner.ominous_activate", "block.vault.reject_rewarded_player", "music_disc.creator", "music_disc.creator_music_box", "music_disc.precipice");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1202PlatformImpl.applyDecorationsMap(map);
        putSame(map, "end_platform");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyStructuresMap(map);
        putSame(map, "trial_chambers");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyDataMap(map);
        putSame(map, "jukebox_playable");
        map.put("generic.burning_time", "generic/burning_time");
        map.put("generic.explosion_knockback_resistance", "generic/explosion_knockback_resistance");
        map.put("generic.movement_efficiency", "generic/movement_efficiency");
        map.put("generic.oxygen_bonus", "generic/oxygen_bonus");
        map.put("generic.water_movement_efficiency", "generic/water_movement_efficiency");
        map.put("player.mining_efficiency", "player/mining_efficiency");
        map.put("player.sneaking_speed", "player/sneaking_speed");
        map.put("player.submerged_mining_speed", "player/submerged_mining_speed");
        map.put("player.sweeping_damage_ratio", "player/sweeping_damage_ratio");
    }

    static class ItemsImpl extends Minecraft1205PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscCreator() {
            return get("music_disc_creator");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscCreatorMusicBox() {
            return get("music_disc_creator_music_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscPrecipice() {
            return get("music_disc_precipice");
        }

    }

    static class SoundsImpl extends Minecraft1205PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAmbientOminous() {
            return get("block.trial_spawner.ambient_ominous");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerOminousActivate() {
            return get("block.trial_spawner.ominous_activate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultRejectRewardedPlayer() {
            return get("block.vault.reject_rewarded_player");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscCreator() {
            return get("music_disc.creator");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscCreatorMusicBox() {
            return get("music_disc.creator_music_box");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscPrecipice() {
            return get("music_disc.precipice");
        }

    }

    static class DecorationsImpl extends Minecraft1202PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class StructuresImpl extends Minecraft1200PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> trialChambers() {
            return get("trial_chambers");
        }

    }

    static class DataImpl extends Minecraft1205PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> jukeboxPlayable() {
            return get("jukebox_playable");
        }

    }

    static class AttributesImpl extends Minecraft1205PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericBurningTime() {
            return getDouble("generic/burning_time");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericExplosionKnockbackResistance() {
            return getDouble("generic/explosion_knockback_resistance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericMovementEfficiency() {
            return getDouble("generic/movement_efficiency");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericOxygenBonus() {
            return getDouble("generic/oxygen_bonus");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericWaterMovementEfficiency() {
            return getDouble("generic/water_movement_efficiency");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerMiningEfficiency() {
            return getDouble("player/mining_efficiency");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerSneakingSpeed() {
            return getDouble("player/sneaking_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerSubmergedMiningSpeed() {
            return getDouble("player/submerged_mining_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerSweepingDamageRatio() {
            return getDouble("player/sweeping_damage_ratio");
        }

    }

    static class ShadersImpl extends Minecraft1205PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class ImagesImpl extends Minecraft1205PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscCreator() {
            return get("textures/item/music_disc_creator.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscCreatorMusicBox() {
            return get("textures/item/music_disc_creator_music_box.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscPrecipice() {
            return get("textures/item/music_disc_precipice.png");
        }

        @Override
        public @Nullable Resource<Image> paintingBackyard() {
            return get("textures/painting/backyard.png");
        }

        @Override
        public @Nullable Resource<Image> paintingBaroque() {
            return get("textures/painting/baroque.png");
        }

        @Override
        public @Nullable Resource<Image> paintingBouquet() {
            return get("textures/painting/bouquet.png");
        }

        @Override
        public @Nullable Resource<Image> paintingCavebird() {
            return get("textures/painting/cavebird.png");
        }

        @Override
        public @Nullable Resource<Image> paintingChanging() {
            return get("textures/painting/changing.png");
        }

        @Override
        public @Nullable Resource<Image> paintingCotan() {
            return get("textures/painting/cotan.png");
        }

        @Override
        public @Nullable Resource<Image> paintingEndboss() {
            return get("textures/painting/endboss.png");
        }

        @Override
        public @Nullable Resource<Image> paintingFern() {
            return get("textures/painting/fern.png");
        }

        @Override
        public @Nullable Resource<Image> paintingFinding() {
            return get("textures/painting/finding.png");
        }

        @Override
        public @Nullable Resource<Image> paintingHumble() {
            return get("textures/painting/humble.png");
        }

        @Override
        public @Nullable Resource<Image> paintingLowmist() {
            return get("textures/painting/lowmist.png");
        }

        @Override
        public @Nullable Resource<Image> paintingMeditative() {
            return get("textures/painting/meditative.png");
        }

        @Override
        public @Nullable Resource<Image> paintingOrb() {
            return get("textures/painting/orb.png");
        }

        @Override
        public @Nullable Resource<Image> paintingOwlemons() {
            return get("textures/painting/owlemons.png");
        }

        @Override
        public @Nullable Resource<Image> paintingPassage() {
            return get("textures/painting/passage.png");
        }

        @Override
        public @Nullable Resource<Image> paintingPond() {
            return get("textures/painting/pond.png");
        }

        @Override
        public @Nullable Resource<Image> paintingPrairieRide() {
            return get("textures/painting/prairie_ride.png");
        }

        @Override
        public @Nullable Resource<Image> paintingSunflowers() {
            return get("textures/painting/sunflowers.png");
        }

        @Override
        public @Nullable Resource<Image> paintingTides() {
            return get("textures/painting/tides.png");
        }

        @Override
        public @Nullable Resource<Image> paintingUnpacked() {
            return get("textures/painting/unpacked.png");
        }

    }

    static class ModelsImpl extends Minecraft1205PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> itemMusicDiscCreator() {
            return get("models/item/music_disc_creator.json");
        }

        @Override
        public @Nullable Resource<Model> itemMusicDiscCreatorMusicBox() {
            return get("models/item/music_disc_creator_music_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemMusicDiscPrecipice() {
            return get("models/item/music_disc_precipice.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1205PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag air() {
            return Feature.Tag.of("minecraft", "air");
        }

        @Override
        public @NotNull Feature.Tag blocksWindChargeExplosions() {
            return Feature.Tag.of("minecraft", "blocks_wind_charge_explosions");
        }

        @Override
        public @NotNull Feature.Tag mobInteractableDoors() {
            return Feature.Tag.of("minecraft", "mob_interactable_doors");
        }

    }

    static class ItemTagsImpl extends Minecraft1205PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag enchantableMace() {
            return Feature.Tag.of("minecraft", "enchantable/mace");
        }

    }

    static class EntityTagsImpl extends Minecraft1205PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag canTurnInBoats() {
            return Feature.Tag.of("minecraft", "can_turn_in_boats");
        }

        @Override
        public @NotNull Feature.Tag deflectsProjectiles() {
            return Feature.Tag.of("minecraft", "deflects_projectiles");
        }

        @Override
        public @NotNull Feature.Tag immuneToInfested() {
            return Feature.Tag.of("minecraft", "immune_to_infested");
        }

        @Override
        public @NotNull Feature.Tag immuneToOozing() {
            return Feature.Tag.of("minecraft", "immune_to_oozing");
        }

        @Override
        public @NotNull Feature.Tag noAngerFromWindCharge() {
            return Feature.Tag.of("minecraft", "no_anger_from_wind_charge");
        }

    }

    static class BiomeTagsImpl extends Minecraft1200PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag hasStructureTrialChambers() {
            return Feature.Tag.of("minecraft", "has_structure/trial_chambers");
        }

    }

    static class StructureTagsImpl extends Minecraft1190PlatformImpl.StructureTagsImpl implements StructureTags {

        @Override
        public @NotNull Feature.Tag onTrialChambersMaps() {
            return Feature.Tag.of("minecraft", "on_trial_chambers_maps");
        }

    }

}
