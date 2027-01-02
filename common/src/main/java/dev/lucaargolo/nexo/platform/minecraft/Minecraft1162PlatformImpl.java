package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1162Platform;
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

public final class Minecraft1162PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1162Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1160Platform.Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1160Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1160Platform.Biomes biomes;
    private @Nullable Minecraft1160Platform.Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1160Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft1160Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft1160Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable Minecraft1160Platform.EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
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
    private @Nullable Minecraft1160Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft1160Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1160Platform.Colors colors;

    public Minecraft1162PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.16.2";
    }

    @Override
    public int dataVersion() {
        return 2578;
    }

    @Override
    public int assetVersion() {
        return 6;
    }

    @Override
    public @NotNull Minecraft1160Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1160PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft1120PlatformImpl.ItemCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1160PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1160PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1160Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1160PlatformImpl.DecorationsImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1160PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Properties properties() {
        if (this.properties == null) {
            this.properties = new PropertiesImpl(this.nexo);
        }
        return this.properties;
    }

    @Override
    public @NotNull Minecraft1160Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1160PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Minecraft110Platform.Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new Minecraft110PlatformImpl.FontsImpl(this.nexo);
        }
        return this.fonts;
    }

    @Override
    public @NotNull Minecraft1160Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1160PlatformImpl.LanguagesImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new Minecraft1160PlatformImpl.EntityTagsImpl();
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
    public @NotNull Minecraft1160Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft1160PlatformImpl.SpawnCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1160PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(763, Minecraft1160PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(976, Minecraft1162PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(108, Minecraft1162PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(992, Minecraft1162PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(70, Minecraft1160PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(849, Minecraft1162PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(79, Minecraft1160PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(148, Minecraft1160PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(31, Minecraft1162PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(72, Minecraft1160PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1116, Minecraft1162PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyItemsMap(map);
        putSame(map, "piglin_brute_spawn_egg");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyEntitiesMap(map);
        putSame(map, "piglin_brute");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applySoundsMap(map);
        putSame(map, "entity.parrot.imitate.piglin_brute", "entity.piglin_brute.ambient", "entity.piglin_brute.angry", "entity.piglin_brute.converted_to_zombified", "entity.piglin_brute.death", "entity.piglin_brute.hurt", "entity.piglin_brute.step");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyLootsMap(map);
        putSame(map, "entities/piglin_brute");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyStructuresMap(map);
        removeAll(map, "endcity", "ocean_ruin", "village");
        putSame(map,
                "end_city", "mineshaft_mesa", "ocean_ruin_cold", "ocean_ruin_warm", "ruined_portal_desert", "ruined_portal_jungle", "ruined_portal_mountain", "ruined_portal_nether",
                "ruined_portal_ocean", "ruined_portal_swamp", "shipwreck_beached", "village_desert", "village_plains", "village_savanna", "village_snowy", "village_taiga"
        );
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyDataMap(map);
        putSame(map, "chain/axis", "lantern/waterlogged", "soul_lantern/waterlogged");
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

    static class ItemsImpl extends Minecraft1160PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> piglinBruteSpawnEgg() {
            return get("piglin_brute_spawn_egg");
        }

    }

    static class EntitiesImpl extends Minecraft1160PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> piglinBrute() {
            return get("piglin_brute");
        }

    }

    static class SoundsImpl extends Minecraft1160PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitatePiglinBrute() {
            return get("entity.parrot.imitate.piglin_brute");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinBruteAmbient() {
            return get("entity.piglin_brute.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinBruteAngry() {
            return get("entity.piglin_brute.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinBruteConvertedToZombified() {
            return get("entity.piglin_brute.converted_to_zombified");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinBruteDeath() {
            return get("entity.piglin_brute.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinBruteHurt() {
            return get("entity.piglin_brute.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinBruteStep() {
            return get("entity.piglin_brute.step");
        }

    }

    static class LootsImpl extends Minecraft1160PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesPiglinBrute() {
            return get("entities/piglin_brute");
        }

    }

    static class StructuresImpl extends Minecraft1160PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalDesert() {
            return get("ruined_portal_desert");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalJungle() {
            return get("ruined_portal_jungle");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalMountain() {
            return get("ruined_portal_mountain");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalNether() {
            return get("ruined_portal_nether");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalOcean() {
            return get("ruined_portal_ocean");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalSwamp() {
            return get("ruined_portal_swamp");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> villageSnowy() {
            return get("village_snowy");
        }

    }

    static class PropertiesImpl extends Minecraft1160PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chainAxis() {
            return getConstrained("chain/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lanternWaterlogged() {
            return getConstrained("lantern/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternWaterlogged() {
            return getConstrained("soul_lantern/waterlogged");
        }

    }

    static class ImagesImpl extends Minecraft1160PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> entityPiglinPiglinBrute() {
            return get("textures/entity/piglin/piglin_brute.png");
        }

        @Override
        public @Nullable Resource<Image> miscNausea() {
            return get("textures/misc/nausea.png");
        }

    }

    static class ModelsImpl extends Minecraft1160PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> itemPiglinBruteSpawnEgg() {
            return get("models/item/piglin_brute_spawn_egg.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1160PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag baseStoneNether() {
            return Feature.Tag.of("minecraft", "base_stone_nether");
        }

        @Override
        public @NotNull Feature.Tag baseStoneOverworld() {
            return Feature.Tag.of("minecraft", "base_stone_overworld");
        }

        @Override
        public @NotNull Feature.Tag mushroomGrowBlock() {
            return Feature.Tag.of("minecraft", "mushroom_grow_block");
        }

    }

    static class ItemTagsImpl extends Minecraft1160PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag stoneCraftingMaterials() {
            return Feature.Tag.of("minecraft", "stone_crafting_materials");
        }

    }

}
