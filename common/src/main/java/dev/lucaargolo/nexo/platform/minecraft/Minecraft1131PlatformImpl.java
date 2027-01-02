package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1131PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1131Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1130Platform.Entities entities;
    private @Nullable Minecraft1130Platform.Sounds sounds;
    private @Nullable Minecraft1130Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1130Platform.Biomes biomes;
    private @Nullable Minecraft1120Platform.Decorations decorations;
    private @Nullable Minecraft1130Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1120Platform.Attributes attributes;
    private @Nullable Minecraft1130Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable Minecraft1130Platform.ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable Minecraft100Platform.EntityTags entityTags;
    private @Nullable Minecraft100Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft1130Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable Minecraft1130Platform.BiomeColors biomeColors;
    private @Nullable Minecraft172Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft142Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft180Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1130Platform.Colors colors;

    public Minecraft1131PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.13.1";
    }

    @Override
    public int dataVersion() {
        return 1628;
    }

    @Override
    public int assetVersion() {
        return 4;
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
    public @NotNull Minecraft1120Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft1120PlatformImpl.ItemCategoriesImpl(this.nexo);
        }
        return this.itemCategories;
    }

    @Override
    public @NotNull Minecraft1130Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1130PlatformImpl.EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Minecraft1130Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft1130PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft1130Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1130PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft1130Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1130PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1120Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1120PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1130Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1130PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1120PlatformImpl.AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Minecraft1130Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1130PlatformImpl.PropertiesImpl(this.nexo);
        }
        return this.properties;
    }

    @Override
    public @NotNull Minecraft180Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft180PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Languages languages() {
        if (this.languages == null) {
            this.languages = new LanguagesImpl(this.nexo);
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
    public @NotNull Minecraft1130Platform.ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new Minecraft1130PlatformImpl.ItemTagsImpl();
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
    public @NotNull Minecraft100Platform.EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new Minecraft100PlatformImpl.EntityTagsImpl();
        }
        return this.entityTags;
    }

    @Override
    public @NotNull Minecraft100Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft100PlatformImpl.RecipeTagsImpl();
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
    public @NotNull Minecraft1130Platform.BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new Minecraft1130PlatformImpl.BlockShapesImpl(this.nexo);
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
    public @NotNull Minecraft172Platform.BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new Minecraft172PlatformImpl.BiomeSoundsImpl(this.nexo);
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
    public @NotNull Minecraft142Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft142PlatformImpl.SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull Minecraft180Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft180PlatformImpl.RenderLayersImpl(this.nexo);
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
    public @NotNull Minecraft1130Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1130PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(598, Minecraft1131PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(789, Minecraft1131PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(93, Minecraft1130PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(661, Minecraft1130PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(48, Minecraft1130PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(640, Minecraft1131PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(73, Minecraft1130PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(98, Minecraft1120PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(20, Minecraft1130PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(66, Minecraft1131PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(751, Minecraft1130PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyBlocksMap(map);
        putSame(map, "dead_brain_coral", "dead_bubble_coral", "dead_fire_coral", "dead_horn_coral", "dead_tube_coral");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyItemsMap(map);
        putSame(map, "dead_brain_coral", "dead_bubble_coral", "dead_fire_coral", "dead_horn_coral", "dead_tube_coral");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyLootsMap(map);
        putSame(map, "blocks/dead_brain_coral", "blocks/dead_bubble_coral", "blocks/dead_fire_coral", "blocks/dead_horn_coral", "blocks/dead_tube_coral");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyCommandsMap(map);
        putSame(map, "forceload");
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

    static class BlocksImpl extends Minecraft1130PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBrainCoral() {
            return get("dead_brain_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBubbleCoral() {
            return get("dead_bubble_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadFireCoral() {
            return get("dead_fire_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadHornCoral() {
            return get("dead_horn_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadTubeCoral() {
            return get("dead_tube_coral");
        }

    }

    static class ItemsImpl extends Minecraft1130PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBrainCoral() {
            return get("dead_brain_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBubbleCoral() {
            return get("dead_bubble_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadFireCoral() {
            return get("dead_fire_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadHornCoral() {
            return get("dead_horn_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadTubeCoral() {
            return get("dead_tube_coral");
        }

    }

    static class LootsImpl extends Minecraft1130PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadBrainCoral() {
            return get("blocks/dead_brain_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoral() {
            return get("blocks/dead_bubble_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadFireCoral() {
            return get("blocks/dead_fire_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadHornCoral() {
            return get("blocks/dead_horn_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadTubeCoral() {
            return get("blocks/dead_tube_coral");
        }

    }

    static class CommandsImpl extends Minecraft1130PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> forceload() {
            return get("forceload");
        }

    }

    static class ImagesImpl extends Minecraft1130PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockDeadBrainCoral() {
            return get("textures/block/dead_brain_coral.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadBubbleCoral() {
            return get("textures/block/dead_bubble_coral.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadFireCoral() {
            return get("textures/block/dead_fire_coral.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadHornCoral() {
            return get("textures/block/dead_horn_coral.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadTubeCoral() {
            return get("textures/block/dead_tube_coral.png");
        }

    }

    static class ModelsImpl extends Minecraft1130PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockDeadBrainCoral() {
            return get("models/block/dead_brain_coral.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadBubbleCoral() {
            return get("models/block/dead_bubble_coral.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadFireCoral() {
            return get("models/block/dead_fire_coral.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadHornCoral() {
            return get("models/block/dead_horn_coral.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadTubeCoral() {
            return get("models/block/dead_tube_coral.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadBrainCoral() {
            return get("models/item/dead_brain_coral.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadBubbleCoral() {
            return get("models/item/dead_bubble_coral.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadFireCoral() {
            return get("models/item/dead_fire_coral.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadHornCoral() {
            return get("models/item/dead_horn_coral.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadTubeCoral() {
            return get("models/item/dead_tube_coral.json");
        }

    }

    static class LanguagesImpl extends Minecraft1130PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> bar() {
            return get("lang/bar.json");
        }

        @Override
        public @Nullable Resource<Language> fraDe() {
            return get("lang/fra_de.json");
        }

        @Override
        public @Nullable Resource<Language> kkKz() {
            return get("lang/kk_kz.json");
        }

        @Override
        public @Nullable Resource<Language> mohCa() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> ttRu() {
            return get("lang/tt_ru.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1130PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag coralPlants() {
            return Feature.Tag.of("minecraft", "coral_plants");
        }

        @Override
        public @NotNull Feature.Tag underwaterBonemeals() {
            return Feature.Tag.of("minecraft", "underwater_bonemeals");
        }

    }

}
