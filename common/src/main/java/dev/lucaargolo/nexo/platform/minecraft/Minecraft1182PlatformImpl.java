package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1162Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1182Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1182PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1182Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1170Platform.Blocks blocks;
    private @Nullable Minecraft1180Platform.Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1170Platform.Entities entities;
    private @Nullable Minecraft1180Platform.Sounds sounds;
    private @Nullable Minecraft1180Platform.Particles particles;
    private @Nullable Minecraft1170Platform.Loots loots;
    private @Nullable Minecraft1180Platform.Biomes biomes;
    private @Nullable Minecraft1180Platform.Decorations decorations;
    private @Nullable Minecraft1162Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Minecraft1170Platform.Properties properties;
    private @Nullable Minecraft1170Platform.Shaders shaders;
    private @Nullable Minecraft1180Platform.Images images;
    private @Nullable Minecraft1180Platform.Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1180Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable Minecraft1180Platform.ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable Minecraft1170Platform.EntityTags entityTags;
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

    public Minecraft1182PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.18.2";
    }

    @Override
    public int dataVersion() {
        return 2975;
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
    public @NotNull Minecraft1180Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft1180PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft1180PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft1180Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1180PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1180PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1180Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1180PlatformImpl.DecorationsImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.Images images() {
        if (this.images == null) {
            this.images = new Minecraft1180PlatformImpl.ImagesImpl(this.nexo);
        }
        return this.images;
    }

    @Override
    public @NotNull Minecraft1180Platform.Models models() {
        if (this.models == null) {
            this.models = new Minecraft1180PlatformImpl.ModelsImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1180PlatformImpl.LanguagesImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new Minecraft1180PlatformImpl.ItemTagsImpl();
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

    static class CommandsImpl extends Minecraft1180PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> placefeature() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "placefeature"));
        }

    }

    static class BlockTagsImpl extends Minecraft1180PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag fallDamageResetting() {
            return Feature.Tag.of("minecraft", "fall_damage_resetting");
        }

    }

    static class BiomeTagsImpl extends Minecraft100PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag hasStructureBastionRemnant() {
            return Feature.Tag.of("minecraft", "has_structure/bastion_remnant");
        }

        @Override
        public @NotNull Feature.Tag hasStructureBuriedTreasure() {
            return Feature.Tag.of("minecraft", "has_structure/buried_treasure");
        }

        @Override
        public @NotNull Feature.Tag hasStructureDesertPyramid() {
            return Feature.Tag.of("minecraft", "has_structure/desert_pyramid");
        }

        @Override
        public @NotNull Feature.Tag hasStructureEndCity() {
            return Feature.Tag.of("minecraft", "has_structure/end_city");
        }

        @Override
        public @NotNull Feature.Tag hasStructureIgloo() {
            return Feature.Tag.of("minecraft", "has_structure/igloo");
        }

        @Override
        public @NotNull Feature.Tag hasStructureJungleTemple() {
            return Feature.Tag.of("minecraft", "has_structure/jungle_temple");
        }

        @Override
        public @NotNull Feature.Tag hasStructureMineshaft() {
            return Feature.Tag.of("minecraft", "has_structure/mineshaft");
        }

        @Override
        public @NotNull Feature.Tag hasStructureMineshaftMesa() {
            return Feature.Tag.of("minecraft", "has_structure/mineshaft_mesa");
        }

        @Override
        public @NotNull Feature.Tag hasStructureNetherFortress() {
            return Feature.Tag.of("minecraft", "has_structure/nether_fortress");
        }

        @Override
        public @NotNull Feature.Tag hasStructureNetherFossil() {
            return Feature.Tag.of("minecraft", "has_structure/nether_fossil");
        }

        @Override
        public @NotNull Feature.Tag hasStructureOceanMonument() {
            return Feature.Tag.of("minecraft", "has_structure/ocean_monument");
        }

        @Override
        public @NotNull Feature.Tag hasStructureOceanRuinCold() {
            return Feature.Tag.of("minecraft", "has_structure/ocean_ruin_cold");
        }

        @Override
        public @NotNull Feature.Tag hasStructureOceanRuinWarm() {
            return Feature.Tag.of("minecraft", "has_structure/ocean_ruin_warm");
        }

        @Override
        public @NotNull Feature.Tag hasStructurePillagerOutpost() {
            return Feature.Tag.of("minecraft", "has_structure/pillager_outpost");
        }

        @Override
        public @NotNull Feature.Tag hasStructureRuinedPortalDesert() {
            return Feature.Tag.of("minecraft", "has_structure/ruined_portal_desert");
        }

        @Override
        public @NotNull Feature.Tag hasStructureRuinedPortalJungle() {
            return Feature.Tag.of("minecraft", "has_structure/ruined_portal_jungle");
        }

        @Override
        public @NotNull Feature.Tag hasStructureRuinedPortalMountain() {
            return Feature.Tag.of("minecraft", "has_structure/ruined_portal_mountain");
        }

        @Override
        public @NotNull Feature.Tag hasStructureRuinedPortalNether() {
            return Feature.Tag.of("minecraft", "has_structure/ruined_portal_nether");
        }

        @Override
        public @NotNull Feature.Tag hasStructureRuinedPortalOcean() {
            return Feature.Tag.of("minecraft", "has_structure/ruined_portal_ocean");
        }

        @Override
        public @NotNull Feature.Tag hasStructureRuinedPortalStandard() {
            return Feature.Tag.of("minecraft", "has_structure/ruined_portal_standard");
        }

        @Override
        public @NotNull Feature.Tag hasStructureRuinedPortalSwamp() {
            return Feature.Tag.of("minecraft", "has_structure/ruined_portal_swamp");
        }

        @Override
        public @NotNull Feature.Tag hasStructureShipwreck() {
            return Feature.Tag.of("minecraft", "has_structure/shipwreck");
        }

        @Override
        public @NotNull Feature.Tag hasStructureShipwreckBeached() {
            return Feature.Tag.of("minecraft", "has_structure/shipwreck_beached");
        }

        @Override
        public @NotNull Feature.Tag hasStructureStronghold() {
            return Feature.Tag.of("minecraft", "has_structure/stronghold");
        }

        @Override
        public @NotNull Feature.Tag hasStructureSwampHut() {
            return Feature.Tag.of("minecraft", "has_structure/swamp_hut");
        }

        @Override
        public @NotNull Feature.Tag hasStructureVillageDesert() {
            return Feature.Tag.of("minecraft", "has_structure/village_desert");
        }

        @Override
        public @NotNull Feature.Tag hasStructureVillagePlains() {
            return Feature.Tag.of("minecraft", "has_structure/village_plains");
        }

        @Override
        public @NotNull Feature.Tag hasStructureVillageSavanna() {
            return Feature.Tag.of("minecraft", "has_structure/village_savanna");
        }

        @Override
        public @NotNull Feature.Tag hasStructureVillageSnowy() {
            return Feature.Tag.of("minecraft", "has_structure/village_snowy");
        }

        @Override
        public @NotNull Feature.Tag hasStructureVillageTaiga() {
            return Feature.Tag.of("minecraft", "has_structure/village_taiga");
        }

        @Override
        public @NotNull Feature.Tag hasStructureWoodlandMansion() {
            return Feature.Tag.of("minecraft", "has_structure/woodland_mansion");
        }

        @Override
        public @NotNull Feature.Tag isBadlands() {
            return Feature.Tag.of("minecraft", "is_badlands");
        }

        @Override
        public @NotNull Feature.Tag isBeach() {
            return Feature.Tag.of("minecraft", "is_beach");
        }

        @Override
        public @NotNull Feature.Tag isDeepOcean() {
            return Feature.Tag.of("minecraft", "is_deep_ocean");
        }

        @Override
        public @NotNull Feature.Tag isForest() {
            return Feature.Tag.of("minecraft", "is_forest");
        }

        @Override
        public @NotNull Feature.Tag isHill() {
            return Feature.Tag.of("minecraft", "is_hill");
        }

        @Override
        public @NotNull Feature.Tag isJungle() {
            return Feature.Tag.of("minecraft", "is_jungle");
        }

        @Override
        public @NotNull Feature.Tag isMountain() {
            return Feature.Tag.of("minecraft", "is_mountain");
        }

        @Override
        public @NotNull Feature.Tag isNether() {
            return Feature.Tag.of("minecraft", "is_nether");
        }

        @Override
        public @NotNull Feature.Tag isOcean() {
            return Feature.Tag.of("minecraft", "is_ocean");
        }

        @Override
        public @NotNull Feature.Tag isRiver() {
            return Feature.Tag.of("minecraft", "is_river");
        }

        @Override
        public @NotNull Feature.Tag isTaiga() {
            return Feature.Tag.of("minecraft", "is_taiga");
        }

    }

    static class StructureTagsImpl extends Minecraft100PlatformImpl.StructureTagsImpl implements StructureTags {

        @Override
        public @NotNull Feature.Tag dolphinLocated() {
            return Feature.Tag.of("minecraft", "dolphin_located");
        }

        @Override
        public @NotNull Feature.Tag eyeOfEnderLocated() {
            return Feature.Tag.of("minecraft", "eye_of_ender_located");
        }

        @Override
        public @NotNull Feature.Tag mineshaft() {
            return Feature.Tag.of("minecraft", "mineshaft");
        }

        @Override
        public @NotNull Feature.Tag oceanRuin() {
            return Feature.Tag.of("minecraft", "ocean_ruin");
        }

        @Override
        public @NotNull Feature.Tag onOceanExplorerMaps() {
            return Feature.Tag.of("minecraft", "on_ocean_explorer_maps");
        }

        @Override
        public @NotNull Feature.Tag onTreasureMaps() {
            return Feature.Tag.of("minecraft", "on_treasure_maps");
        }

        @Override
        public @NotNull Feature.Tag onWoodlandExplorerMaps() {
            return Feature.Tag.of("minecraft", "on_woodland_explorer_maps");
        }

        @Override
        public @NotNull Feature.Tag ruinedPortal() {
            return Feature.Tag.of("minecraft", "ruined_portal");
        }

        @Override
        public @NotNull Feature.Tag shipwreck() {
            return Feature.Tag.of("minecraft", "shipwreck");
        }

        @Override
        public @NotNull Feature.Tag village() {
            return Feature.Tag.of("minecraft", "village");
        }

    }

}
