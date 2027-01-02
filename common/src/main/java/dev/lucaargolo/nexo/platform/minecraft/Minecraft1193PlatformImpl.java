package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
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

public final class Minecraft1193PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1193Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1190Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1190Platform.Biomes biomes;
    private @Nullable Minecraft1190Platform.Decorations decorations;
    private @Nullable Minecraft1190Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft1190Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable Minecraft1190Platform.EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft1190Platform.BiomeTags biomeTags;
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

    public Minecraft1193PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.19.3";
    }

    @Override
    public int dataVersion() {
        return 3218;
    }

    @Override
    public int assetVersion() {
        return 12;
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
    public @NotNull ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new ItemCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft1190Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1190PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft1190Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1190PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1190Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1190PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1190Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1190PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Properties properties() {
        if (this.properties == null) {
            this.properties = new PropertiesImpl(this.nexo);
        }
        return this.properties;
    }

    @Override
    public @NotNull Minecraft1190Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1190PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Minecraft1190Platform.EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new Minecraft1190PlatformImpl.EntityTagsImpl();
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
    public @NotNull Minecraft1190Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft1190PlatformImpl.BiomeTagsImpl();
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
        result.put(Feature.Type.BLOCK, buildMap(972, Minecraft1193PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1186, Minecraft1193PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(119, Minecraft1193PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1392, Minecraft1193PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(92, Minecraft1190PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1054, Minecraft1193PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(63, Minecraft1190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(227, Minecraft1190PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(32, Minecraft1190PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(77, Minecraft1193PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1511, Minecraft1193PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "acacia_hanging_sign", "acacia_wall_hanging_sign", "bamboo_block", "bamboo_button", "bamboo_door", "bamboo_fence", "bamboo_fence_gate", "bamboo_hanging_sign",
                "bamboo_mosaic", "bamboo_mosaic_slab", "bamboo_mosaic_stairs", "bamboo_planks", "bamboo_pressure_plate", "bamboo_sign", "bamboo_slab", "bamboo_stairs",
                "bamboo_trapdoor", "bamboo_wall_hanging_sign", "bamboo_wall_sign", "birch_hanging_sign", "birch_wall_hanging_sign", "chiseled_bookshelf", "crimson_hanging_sign", "crimson_wall_hanging_sign",
                "dark_oak_hanging_sign", "dark_oak_wall_hanging_sign", "jungle_hanging_sign", "jungle_wall_hanging_sign", "mangrove_hanging_sign", "mangrove_wall_hanging_sign", "oak_hanging_sign", "oak_wall_hanging_sign",
                "piglin_head", "piglin_wall_head", "spruce_hanging_sign", "spruce_wall_hanging_sign", "stripped_bamboo_block", "warped_hanging_sign", "warped_wall_hanging_sign"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyItemsMap(map);
        putSame(map,
                "acacia_hanging_sign", "bamboo_block", "bamboo_button", "bamboo_chest_raft", "bamboo_door", "bamboo_fence", "bamboo_fence_gate", "bamboo_hanging_sign",
                "bamboo_mosaic", "bamboo_mosaic_slab", "bamboo_mosaic_stairs", "bamboo_planks", "bamboo_pressure_plate", "bamboo_raft", "bamboo_sign", "bamboo_slab",
                "bamboo_stairs", "bamboo_trapdoor", "birch_hanging_sign", "camel_spawn_egg", "chiseled_bookshelf", "crimson_hanging_sign", "dark_oak_hanging_sign", "ender_dragon_spawn_egg",
                "iron_golem_spawn_egg", "jungle_hanging_sign", "mangrove_hanging_sign", "oak_hanging_sign", "piglin_head", "snow_golem_spawn_egg", "spruce_hanging_sign", "stripped_bamboo_block",
                "warped_hanging_sign", "wither_spawn_egg"
        );
    }

    static void applyItemCategoriesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applyItemCategoriesMap(map);
        removeAll(map, "brewing", "decorations", "food", "misc", "redstone", "tools", "transportation");
        putSame(map, "colored_blocks", "functional_blocks", "op_blocks", "spawn_eggs");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyEntitiesMap(map);
        putSame(map, "camel");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.bamboo_wood.break", "block.bamboo_wood.fall", "block.bamboo_wood.hit", "block.bamboo_wood.place", "block.bamboo_wood.step", "block.bamboo_wood_button.click_off", "block.bamboo_wood_button.click_on", "block.bamboo_wood_door.close",
                "block.bamboo_wood_door.open", "block.bamboo_wood_fence_gate.close", "block.bamboo_wood_fence_gate.open", "block.bamboo_wood_hanging_sign.break", "block.bamboo_wood_hanging_sign.fall", "block.bamboo_wood_hanging_sign.hit", "block.bamboo_wood_hanging_sign.place", "block.bamboo_wood_hanging_sign.step",
                "block.bamboo_wood_pressure_plate.click_off", "block.bamboo_wood_pressure_plate.click_on", "block.bamboo_wood_trapdoor.close", "block.bamboo_wood_trapdoor.open", "block.chiseled_bookshelf.break", "block.chiseled_bookshelf.fall", "block.chiseled_bookshelf.hit", "block.chiseled_bookshelf.insert",
                "block.chiseled_bookshelf.insert.enchanted", "block.chiseled_bookshelf.pickup", "block.chiseled_bookshelf.pickup.enchanted", "block.chiseled_bookshelf.place", "block.chiseled_bookshelf.step", "block.hanging_sign.break", "block.hanging_sign.fall", "block.hanging_sign.hit",
                "block.hanging_sign.place", "block.hanging_sign.step", "block.nether_wood.break", "block.nether_wood.fall", "block.nether_wood.hit", "block.nether_wood.place", "block.nether_wood.step", "block.nether_wood_button.click_off",
                "block.nether_wood_button.click_on", "block.nether_wood_door.close", "block.nether_wood_door.open", "block.nether_wood_fence_gate.close", "block.nether_wood_fence_gate.open", "block.nether_wood_hanging_sign.break", "block.nether_wood_hanging_sign.fall", "block.nether_wood_hanging_sign.hit",
                "block.nether_wood_hanging_sign.place", "block.nether_wood_hanging_sign.step", "block.nether_wood_pressure_plate.click_off", "block.nether_wood_pressure_plate.click_on", "block.nether_wood_trapdoor.close", "block.nether_wood_trapdoor.open", "block.note_block.imitate.creeper", "block.note_block.imitate.ender_dragon",
                "block.note_block.imitate.piglin", "block.note_block.imitate.skeleton", "block.note_block.imitate.wither_skeleton", "block.note_block.imitate.zombie", "entity.camel.ambient", "entity.camel.dash", "entity.camel.dash_ready", "entity.camel.death",
                "entity.camel.eat", "entity.camel.hurt", "entity.camel.saddle", "entity.camel.sit", "entity.camel.stand", "entity.camel.step", "entity.camel.step_sand"
        );
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/acacia_hanging_sign", "blocks/bamboo_block", "blocks/bamboo_button", "blocks/bamboo_door", "blocks/bamboo_fence", "blocks/bamboo_fence_gate", "blocks/bamboo_hanging_sign", "blocks/bamboo_mosaic",
                "blocks/bamboo_mosaic_slab", "blocks/bamboo_mosaic_stairs", "blocks/bamboo_planks", "blocks/bamboo_pressure_plate", "blocks/bamboo_sign", "blocks/bamboo_slab", "blocks/bamboo_stairs", "blocks/bamboo_trapdoor",
                "blocks/birch_hanging_sign", "blocks/chiseled_bookshelf", "blocks/crimson_hanging_sign", "blocks/dark_oak_hanging_sign", "blocks/jungle_hanging_sign", "blocks/mangrove_hanging_sign", "blocks/oak_hanging_sign", "blocks/piglin_head",
                "blocks/spruce_hanging_sign", "blocks/stripped_bamboo_block", "blocks/warped_hanging_sign", "entities/camel"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyCommandsMap(map);
        putSame(map, "fillbiome");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyDataMap(map);
        putSame(map,
                "acacia_hanging_sign/attached", "acacia_hanging_sign/rotation", "acacia_hanging_sign/waterlogged", "acacia_wall_hanging_sign/facing", "acacia_wall_hanging_sign/waterlogged", "bamboo_block/axis", "bamboo_button/face", "bamboo_button/facing",
                "bamboo_button/powered", "bamboo_door/facing", "bamboo_door/half", "bamboo_door/hinge", "bamboo_door/open", "bamboo_door/powered", "bamboo_fence/east", "bamboo_fence/north",
                "bamboo_fence/south", "bamboo_fence/waterlogged", "bamboo_fence/west", "bamboo_fence_gate/facing", "bamboo_fence_gate/in_wall", "bamboo_fence_gate/open", "bamboo_fence_gate/powered", "bamboo_hanging_sign/attached",
                "bamboo_hanging_sign/rotation", "bamboo_hanging_sign/waterlogged", "bamboo_mosaic_slab/type", "bamboo_mosaic_slab/waterlogged", "bamboo_mosaic_stairs/facing", "bamboo_mosaic_stairs/half", "bamboo_mosaic_stairs/shape", "bamboo_mosaic_stairs/waterlogged",
                "bamboo_pressure_plate/powered", "bamboo_sign/rotation", "bamboo_sign/waterlogged", "bamboo_slab/type", "bamboo_slab/waterlogged", "bamboo_stairs/facing", "bamboo_stairs/half", "bamboo_stairs/shape",
                "bamboo_stairs/waterlogged", "bamboo_trapdoor/facing", "bamboo_trapdoor/half", "bamboo_trapdoor/open", "bamboo_trapdoor/powered", "bamboo_trapdoor/waterlogged", "bamboo_wall_hanging_sign/facing", "bamboo_wall_hanging_sign/waterlogged",
                "bamboo_wall_sign/facing", "bamboo_wall_sign/waterlogged", "birch_hanging_sign/attached", "birch_hanging_sign/rotation", "birch_hanging_sign/waterlogged", "birch_wall_hanging_sign/facing", "birch_wall_hanging_sign/waterlogged", "chiseled_bookshelf/facing",
                "chiseled_bookshelf/slot_0_occupied", "chiseled_bookshelf/slot_1_occupied", "chiseled_bookshelf/slot_2_occupied", "chiseled_bookshelf/slot_3_occupied", "chiseled_bookshelf/slot_4_occupied", "chiseled_bookshelf/slot_5_occupied", "crimson_hanging_sign/attached", "crimson_hanging_sign/rotation",
                "crimson_hanging_sign/waterlogged", "crimson_wall_hanging_sign/facing", "crimson_wall_hanging_sign/waterlogged", "dark_oak_hanging_sign/attached", "dark_oak_hanging_sign/rotation", "dark_oak_hanging_sign/waterlogged", "dark_oak_wall_hanging_sign/facing", "dark_oak_wall_hanging_sign/waterlogged",
                "jungle_hanging_sign/attached", "jungle_hanging_sign/rotation", "jungle_hanging_sign/waterlogged", "jungle_wall_hanging_sign/facing", "jungle_wall_hanging_sign/waterlogged", "mangrove_hanging_sign/attached", "mangrove_hanging_sign/rotation", "mangrove_hanging_sign/waterlogged",
                "mangrove_wall_hanging_sign/facing", "mangrove_wall_hanging_sign/waterlogged", "oak_hanging_sign/attached", "oak_hanging_sign/rotation", "oak_hanging_sign/waterlogged", "oak_wall_hanging_sign/facing", "oak_wall_hanging_sign/waterlogged", "piglin_head/rotation",
                "piglin_wall_head/facing", "spruce_hanging_sign/attached", "spruce_hanging_sign/rotation", "spruce_hanging_sign/waterlogged", "spruce_wall_hanging_sign/facing", "spruce_wall_hanging_sign/waterlogged", "stripped_bamboo_block/axis", "warped_hanging_sign/attached",
                "warped_hanging_sign/rotation", "warped_hanging_sign/waterlogged", "warped_wall_hanging_sign/facing", "warped_wall_hanging_sign/waterlogged"
        );
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        Map<String, String> biomeTags = new HashMap<>();
        biomeTags.put("only_allows_snow_and_gold_rabbits", "spawns_gold_rabbits");
        result.put(Feature.Type.BIOME, Map.copyOf(biomeTags));
        return Map.copyOf(result);
    }

    static class BlocksImpl extends Minecraft1190PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaHangingSign() {
            return get("acacia_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaWallHangingSign() {
            return get("acacia_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooBlock() {
            return get("bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooButton() {
            return get("bamboo_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooDoor() {
            return get("bamboo_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooFence() {
            return get("bamboo_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooFenceGate() {
            return get("bamboo_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooHangingSign() {
            return get("bamboo_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooMosaic() {
            return get("bamboo_mosaic");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooMosaicSlab() {
            return get("bamboo_mosaic_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooMosaicStairs() {
            return get("bamboo_mosaic_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooPlanks() {
            return get("bamboo_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooPressurePlate() {
            return get("bamboo_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooSign() {
            return get("bamboo_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooSlab() {
            return get("bamboo_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooStairs() {
            return get("bamboo_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooTrapdoor() {
            return get("bamboo_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooWallHangingSign() {
            return get("bamboo_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooWallSign() {
            return get("bamboo_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchHangingSign() {
            return get("birch_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchWallHangingSign() {
            return get("birch_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledBookshelf() {
            return get("chiseled_bookshelf");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonHangingSign() {
            return get("crimson_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonWallHangingSign() {
            return get("crimson_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakHangingSign() {
            return get("dark_oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakWallHangingSign() {
            return get("dark_oak_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleHangingSign() {
            return get("jungle_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleWallHangingSign() {
            return get("jungle_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveHangingSign() {
            return get("mangrove_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveWallHangingSign() {
            return get("mangrove_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakHangingSign() {
            return get("oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakWallHangingSign() {
            return get("oak_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> piglinHead() {
            return get("piglin_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> piglinWallHead() {
            return get("piglin_wall_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceHangingSign() {
            return get("spruce_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceWallHangingSign() {
            return get("spruce_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedBambooBlock() {
            return get("stripped_bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedHangingSign() {
            return get("warped_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedWallHangingSign() {
            return get("warped_wall_hanging_sign");
        }

    }

    static class ItemsImpl extends Minecraft1190PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaHangingSign() {
            return get("acacia_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooBlock() {
            return get("bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooButton() {
            return get("bamboo_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooChestRaft() {
            return get("bamboo_chest_raft");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooDoor() {
            return get("bamboo_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooFence() {
            return get("bamboo_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooFenceGate() {
            return get("bamboo_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooHangingSign() {
            return get("bamboo_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooMosaic() {
            return get("bamboo_mosaic");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooMosaicSlab() {
            return get("bamboo_mosaic_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooMosaicStairs() {
            return get("bamboo_mosaic_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooPlanks() {
            return get("bamboo_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooPressurePlate() {
            return get("bamboo_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooRaft() {
            return get("bamboo_raft");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooSign() {
            return get("bamboo_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooSlab() {
            return get("bamboo_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooStairs() {
            return get("bamboo_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooTrapdoor() {
            return get("bamboo_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchHangingSign() {
            return get("birch_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> camelSpawnEgg() {
            return get("camel_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledBookshelf() {
            return get("chiseled_bookshelf");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonHangingSign() {
            return get("crimson_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakHangingSign() {
            return get("dark_oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleHangingSign() {
            return get("jungle_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveHangingSign() {
            return get("mangrove_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakHangingSign() {
            return get("oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> piglinHead() {
            return get("piglin_head");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceHangingSign() {
            return get("spruce_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedBambooBlock() {
            return get("stripped_bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedHangingSign() {
            return get("warped_hanging_sign");
        }

    }

    static class ItemCategoriesImpl extends Minecraft1120PlatformImpl.ItemCategoriesImpl implements ItemCategories {

        public ItemCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> coloredBlocks() {
            return get("colored_blocks");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> functionalBlocks() {
            return get("functional_blocks");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> opBlocks() {
            return get("op_blocks");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> spawnEggs() {
            return get("spawn_eggs");
        }

    }

    static class EntitiesImpl extends Minecraft1190PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> camel() {
            return get("camel");
        }

    }

    static class SoundsImpl extends Minecraft1190PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodBreak() {
            return get("block.bamboo_wood.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodFall() {
            return get("block.bamboo_wood.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodHit() {
            return get("block.bamboo_wood.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodPlace() {
            return get("block.bamboo_wood.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodStep() {
            return get("block.bamboo_wood.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodButtonClickOff() {
            return get("block.bamboo_wood_button.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodButtonClickOn() {
            return get("block.bamboo_wood_button.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodDoorClose() {
            return get("block.bamboo_wood_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodDoorOpen() {
            return get("block.bamboo_wood_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodFenceGateClose() {
            return get("block.bamboo_wood_fence_gate.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodFenceGateOpen() {
            return get("block.bamboo_wood_fence_gate.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignBreak() {
            return get("block.bamboo_wood_hanging_sign.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignFall() {
            return get("block.bamboo_wood_hanging_sign.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignHit() {
            return get("block.bamboo_wood_hanging_sign.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignPlace() {
            return get("block.bamboo_wood_hanging_sign.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignStep() {
            return get("block.bamboo_wood_hanging_sign.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodPressurePlateClickOff() {
            return get("block.bamboo_wood_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodPressurePlateClickOn() {
            return get("block.bamboo_wood_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodTrapdoorClose() {
            return get("block.bamboo_wood_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooWoodTrapdoorOpen() {
            return get("block.bamboo_wood_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfBreak() {
            return get("block.chiseled_bookshelf.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfFall() {
            return get("block.chiseled_bookshelf.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfHit() {
            return get("block.chiseled_bookshelf.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfInsert() {
            return get("block.chiseled_bookshelf.insert");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfInsertEnchanted() {
            return get("block.chiseled_bookshelf.insert.enchanted");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPickup() {
            return get("block.chiseled_bookshelf.pickup");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPickupEnchanted() {
            return get("block.chiseled_bookshelf.pickup.enchanted");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPlace() {
            return get("block.chiseled_bookshelf.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfStep() {
            return get("block.chiseled_bookshelf.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingSignBreak() {
            return get("block.hanging_sign.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingSignFall() {
            return get("block.hanging_sign.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingSignHit() {
            return get("block.hanging_sign.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingSignPlace() {
            return get("block.hanging_sign.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingSignStep() {
            return get("block.hanging_sign.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodBreak() {
            return get("block.nether_wood.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodFall() {
            return get("block.nether_wood.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodHit() {
            return get("block.nether_wood.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodPlace() {
            return get("block.nether_wood.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodStep() {
            return get("block.nether_wood.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodButtonClickOff() {
            return get("block.nether_wood_button.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodButtonClickOn() {
            return get("block.nether_wood_button.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodDoorClose() {
            return get("block.nether_wood_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodDoorOpen() {
            return get("block.nether_wood_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodFenceGateClose() {
            return get("block.nether_wood_fence_gate.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodFenceGateOpen() {
            return get("block.nether_wood_fence_gate.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignBreak() {
            return get("block.nether_wood_hanging_sign.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignFall() {
            return get("block.nether_wood_hanging_sign.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignHit() {
            return get("block.nether_wood_hanging_sign.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignPlace() {
            return get("block.nether_wood_hanging_sign.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignStep() {
            return get("block.nether_wood_hanging_sign.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodPressurePlateClickOff() {
            return get("block.nether_wood_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodPressurePlateClickOn() {
            return get("block.nether_wood_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodTrapdoorClose() {
            return get("block.nether_wood_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWoodTrapdoorOpen() {
            return get("block.nether_wood_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateCreeper() {
            return get("block.note_block.imitate.creeper");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateEnderDragon() {
            return get("block.note_block.imitate.ender_dragon");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitatePiglin() {
            return get("block.note_block.imitate.piglin");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateSkeleton() {
            return get("block.note_block.imitate.skeleton");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateWitherSkeleton() {
            return get("block.note_block.imitate.wither_skeleton");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateZombie() {
            return get("block.note_block.imitate.zombie");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelAmbient() {
            return get("entity.camel.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelDash() {
            return get("entity.camel.dash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelDashReady() {
            return get("entity.camel.dash_ready");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelDeath() {
            return get("entity.camel.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelEat() {
            return get("entity.camel.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelHurt() {
            return get("entity.camel.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelSaddle() {
            return get("entity.camel.saddle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelSit() {
            return get("entity.camel.sit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelStand() {
            return get("entity.camel.stand");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelStep() {
            return get("entity.camel.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCamelStepSand() {
            return get("entity.camel.step_sand");
        }

    }

    static class LootsImpl extends Minecraft1190PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaHangingSign() {
            return get("blocks/acacia_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooBlock() {
            return get("blocks/bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooButton() {
            return get("blocks/bamboo_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooDoor() {
            return get("blocks/bamboo_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooFence() {
            return get("blocks/bamboo_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooFenceGate() {
            return get("blocks/bamboo_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooHangingSign() {
            return get("blocks/bamboo_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooMosaic() {
            return get("blocks/bamboo_mosaic");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooMosaicSlab() {
            return get("blocks/bamboo_mosaic_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooMosaicStairs() {
            return get("blocks/bamboo_mosaic_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooPlanks() {
            return get("blocks/bamboo_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooPressurePlate() {
            return get("blocks/bamboo_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooSign() {
            return get("blocks/bamboo_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooSlab() {
            return get("blocks/bamboo_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooStairs() {
            return get("blocks/bamboo_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooTrapdoor() {
            return get("blocks/bamboo_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchHangingSign() {
            return get("blocks/birch_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledBookshelf() {
            return get("blocks/chiseled_bookshelf");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonHangingSign() {
            return get("blocks/crimson_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakHangingSign() {
            return get("blocks/dark_oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleHangingSign() {
            return get("blocks/jungle_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveHangingSign() {
            return get("blocks/mangrove_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOakHangingSign() {
            return get("blocks/oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPiglinHead() {
            return get("blocks/piglin_head");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceHangingSign() {
            return get("blocks/spruce_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedBambooBlock() {
            return get("blocks/stripped_bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedHangingSign() {
            return get("blocks/warped_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesCamel() {
            return get("entities/camel");
        }

    }

    static class CommandsImpl extends Minecraft1190PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> fillbiome() {
            return get("fillbiome");
        }

    }

    static class PropertiesImpl extends Minecraft1190PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignAttached() {
            return getConstrained("acacia_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignRotation() {
            return getConstrained("acacia_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignWaterlogged() {
            return getConstrained("acacia_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignFacing() {
            return getConstrained("acacia_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignWaterlogged() {
            return getConstrained("acacia_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooBlockAxis() {
            return getConstrained("bamboo_block/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonFace() {
            return getConstrained("bamboo_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonFacing() {
            return getConstrained("bamboo_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonPowered() {
            return getConstrained("bamboo_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorFacing() {
            return getConstrained("bamboo_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorHalf() {
            return getConstrained("bamboo_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorHinge() {
            return getConstrained("bamboo_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorOpen() {
            return getConstrained("bamboo_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorPowered() {
            return getConstrained("bamboo_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceEast() {
            return getConstrained("bamboo_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceNorth() {
            return getConstrained("bamboo_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceSouth() {
            return getConstrained("bamboo_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceWaterlogged() {
            return getConstrained("bamboo_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceWest() {
            return getConstrained("bamboo_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateFacing() {
            return getConstrained("bamboo_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateInWall() {
            return getConstrained("bamboo_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateOpen() {
            return getConstrained("bamboo_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGatePowered() {
            return getConstrained("bamboo_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignAttached() {
            return getConstrained("bamboo_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignRotation() {
            return getConstrained("bamboo_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignWaterlogged() {
            return getConstrained("bamboo_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicSlabType() {
            return getConstrained("bamboo_mosaic_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicSlabWaterlogged() {
            return getConstrained("bamboo_mosaic_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsFacing() {
            return getConstrained("bamboo_mosaic_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsHalf() {
            return getConstrained("bamboo_mosaic_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsShape() {
            return getConstrained("bamboo_mosaic_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsWaterlogged() {
            return getConstrained("bamboo_mosaic_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooPressurePlatePowered() {
            return getConstrained("bamboo_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSignRotation() {
            return getConstrained("bamboo_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSignWaterlogged() {
            return getConstrained("bamboo_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSlabType() {
            return getConstrained("bamboo_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSlabWaterlogged() {
            return getConstrained("bamboo_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsFacing() {
            return getConstrained("bamboo_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsHalf() {
            return getConstrained("bamboo_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsShape() {
            return getConstrained("bamboo_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsWaterlogged() {
            return getConstrained("bamboo_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorFacing() {
            return getConstrained("bamboo_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorHalf() {
            return getConstrained("bamboo_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorOpen() {
            return getConstrained("bamboo_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorPowered() {
            return getConstrained("bamboo_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorWaterlogged() {
            return getConstrained("bamboo_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallHangingSignFacing() {
            return getConstrained("bamboo_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallHangingSignWaterlogged() {
            return getConstrained("bamboo_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallSignFacing() {
            return getConstrained("bamboo_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallSignWaterlogged() {
            return getConstrained("bamboo_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignAttached() {
            return getConstrained("birch_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignRotation() {
            return getConstrained("birch_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignWaterlogged() {
            return getConstrained("birch_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignFacing() {
            return getConstrained("birch_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignWaterlogged() {
            return getConstrained("birch_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfFacing() {
            return getConstrained("chiseled_bookshelf/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot0Occupied() {
            return getConstrained("chiseled_bookshelf/slot_0_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot1Occupied() {
            return getConstrained("chiseled_bookshelf/slot_1_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot2Occupied() {
            return getConstrained("chiseled_bookshelf/slot_2_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot3Occupied() {
            return getConstrained("chiseled_bookshelf/slot_3_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot4Occupied() {
            return getConstrained("chiseled_bookshelf/slot_4_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot5Occupied() {
            return getConstrained("chiseled_bookshelf/slot_5_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignAttached() {
            return getConstrained("crimson_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignRotation() {
            return getConstrained("crimson_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignWaterlogged() {
            return getConstrained("crimson_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignFacing() {
            return getConstrained("crimson_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignWaterlogged() {
            return getConstrained("crimson_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignAttached() {
            return getConstrained("dark_oak_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignRotation() {
            return getConstrained("dark_oak_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignWaterlogged() {
            return getConstrained("dark_oak_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignFacing() {
            return getConstrained("dark_oak_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignWaterlogged() {
            return getConstrained("dark_oak_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignAttached() {
            return getConstrained("jungle_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignRotation() {
            return getConstrained("jungle_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignWaterlogged() {
            return getConstrained("jungle_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignFacing() {
            return getConstrained("jungle_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignWaterlogged() {
            return getConstrained("jungle_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignAttached() {
            return getConstrained("mangrove_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignRotation() {
            return getConstrained("mangrove_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignWaterlogged() {
            return getConstrained("mangrove_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignFacing() {
            return getConstrained("mangrove_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignWaterlogged() {
            return getConstrained("mangrove_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignAttached() {
            return getConstrained("oak_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignRotation() {
            return getConstrained("oak_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignWaterlogged() {
            return getConstrained("oak_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignFacing() {
            return getConstrained("oak_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignWaterlogged() {
            return getConstrained("oak_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadRotation() {
            return getConstrained("piglin_head/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadFacing() {
            return getConstrained("piglin_wall_head/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignAttached() {
            return getConstrained("spruce_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignRotation() {
            return getConstrained("spruce_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignWaterlogged() {
            return getConstrained("spruce_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignFacing() {
            return getConstrained("spruce_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignWaterlogged() {
            return getConstrained("spruce_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBambooBlockAxis() {
            return getConstrained("stripped_bamboo_block/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignAttached() {
            return getConstrained("warped_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignRotation() {
            return getConstrained("warped_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignWaterlogged() {
            return getConstrained("warped_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignFacing() {
            return getConstrained("warped_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignWaterlogged() {
            return getConstrained("warped_wall_hanging_sign/waterlogged");
        }

    }

    static class ImagesImpl extends Minecraft1191PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockBambooBlock() {
            return get("textures/block/bamboo_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooBlockTop() {
            return get("textures/block/bamboo_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooDoorBottom() {
            return get("textures/block/bamboo_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooDoorTop() {
            return get("textures/block/bamboo_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooFence() {
            return get("textures/block/bamboo_fence.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooFenceGate() {
            return get("textures/block/bamboo_fence_gate.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooFenceGateParticle() {
            return get("textures/block/bamboo_fence_gate_particle.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooFenceParticle() {
            return get("textures/block/bamboo_fence_particle.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooMosaic() {
            return get("textures/block/bamboo_mosaic.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooPlanks() {
            return get("textures/block/bamboo_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooTrapdoor() {
            return get("textures/block/bamboo_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledBookshelfEmpty() {
            return get("textures/block/chiseled_bookshelf_empty.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledBookshelfOccupied() {
            return get("textures/block/chiseled_bookshelf_occupied.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledBookshelfSide() {
            return get("textures/block/chiseled_bookshelf_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledBookshelfTop() {
            return get("textures/block/chiseled_bookshelf_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedBambooBlock() {
            return get("textures/block/stripped_bamboo_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedBambooBlockTop() {
            return get("textures/block/stripped_bamboo_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> entityBoatBamboo() {
            return get("textures/entity/boat/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> entityCamelCamel() {
            return get("textures/entity/camel/camel.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatBamboo() {
            return get("textures/entity/chest_boat/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerSlimAlex() {
            return get("textures/entity/player/slim/alex.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerSlimAri() {
            return get("textures/entity/player/slim/ari.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerSlimEfe() {
            return get("textures/entity/player/slim/efe.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerSlimKai() {
            return get("textures/entity/player/slim/kai.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerSlimMakena() {
            return get("textures/entity/player/slim/makena.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerSlimNoor() {
            return get("textures/entity/player/slim/noor.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerSlimSteve() {
            return get("textures/entity/player/slim/steve.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerSlimSunny() {
            return get("textures/entity/player/slim/sunny.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerSlimZuri() {
            return get("textures/entity/player/slim/zuri.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerWideAlex() {
            return get("textures/entity/player/wide/alex.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerWideAri() {
            return get("textures/entity/player/wide/ari.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerWideEfe() {
            return get("textures/entity/player/wide/efe.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerWideKai() {
            return get("textures/entity/player/wide/kai.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerWideMakena() {
            return get("textures/entity/player/wide/makena.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerWideNoor() {
            return get("textures/entity/player/wide/noor.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerWideSteve() {
            return get("textures/entity/player/wide/steve.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerWideSunny() {
            return get("textures/entity/player/wide/sunny.png");
        }

        @Override
        public @Nullable Resource<Image> entityPlayerWideZuri() {
            return get("textures/entity/player/wide/zuri.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsBamboo() {
            return get("textures/entity/signs/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingAcacia() {
            return get("textures/entity/signs/hanging/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingBamboo() {
            return get("textures/entity/signs/hanging/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingBirch() {
            return get("textures/entity/signs/hanging/birch.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingCrimson() {
            return get("textures/entity/signs/hanging/crimson.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingDarkOak() {
            return get("textures/entity/signs/hanging/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingJungle() {
            return get("textures/entity/signs/hanging/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingMangrove() {
            return get("textures/entity/signs/hanging/mangrove.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingOak() {
            return get("textures/entity/signs/hanging/oak.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingSpruce() {
            return get("textures/entity/signs/hanging/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingWarped() {
            return get("textures/entity/signs/hanging/warped.png");
        }

        @Override
        public @Nullable Resource<Image> guiCheckmark() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsAcacia() {
            return get("textures/gui/hanging_signs/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsBamboo() {
            return get("textures/gui/hanging_signs/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsBirch() {
            return get("textures/gui/hanging_signs/birch.png");
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsCrimson() {
            return get("textures/gui/hanging_signs/crimson.png");
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsDarkOak() {
            return get("textures/gui/hanging_signs/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsJungle() {
            return get("textures/gui/hanging_signs/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsMangrove() {
            return get("textures/gui/hanging_signs/mangrove.png");
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsOak() {
            return get("textures/gui/hanging_signs/oak.png");
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsSpruce() {
            return get("textures/gui/hanging_signs/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsWarped() {
            return get("textures/gui/hanging_signs/warped.png");
        }

        @Override
        public @Nullable Resource<Image> itemAcaciaHangingSign() {
            return get("textures/item/acacia_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemBambooChestRaft() {
            return get("textures/item/bamboo_chest_raft.png");
        }

        @Override
        public @Nullable Resource<Image> itemBambooDoor() {
            return get("textures/item/bamboo_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemBambooHangingSign() {
            return get("textures/item/bamboo_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemBambooRaft() {
            return get("textures/item/bamboo_raft.png");
        }

        @Override
        public @Nullable Resource<Image> itemBambooSign() {
            return get("textures/item/bamboo_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemBirchHangingSign() {
            return get("textures/item/birch_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemCrimsonHangingSign() {
            return get("textures/item/crimson_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemDarkOakHangingSign() {
            return get("textures/item/dark_oak_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemJungleHangingSign() {
            return get("textures/item/jungle_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemMangroveHangingSign() {
            return get("textures/item/mangrove_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemOakHangingSign() {
            return get("textures/item/oak_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpruceHangingSign() {
            return get("textures/item/spruce_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemWarpedHangingSign() {
            return get("textures/item/warped_hanging_sign.png");
        }

    }

    static class ModelsImpl extends Minecraft1190PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaHangingSign() {
            return get("models/block/acacia_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooBlock() {
            return get("models/block/bamboo_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooBlockX() {
            return get("models/block/bamboo_block_x.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooBlockY() {
            return get("models/block/bamboo_block_y.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooBlockZ() {
            return get("models/block/bamboo_block_z.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooButton() {
            return get("models/block/bamboo_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooButtonInventory() {
            return get("models/block/bamboo_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooButtonPressed() {
            return get("models/block/bamboo_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooDoorBottomLeft() {
            return get("models/block/bamboo_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooDoorBottomLeftOpen() {
            return get("models/block/bamboo_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooDoorBottomRight() {
            return get("models/block/bamboo_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooDoorBottomRightOpen() {
            return get("models/block/bamboo_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooDoorTopLeft() {
            return get("models/block/bamboo_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooDoorTopLeftOpen() {
            return get("models/block/bamboo_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooDoorTopRight() {
            return get("models/block/bamboo_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooDoorTopRightOpen() {
            return get("models/block/bamboo_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooFenceGate() {
            return get("models/block/bamboo_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooFenceGateOpen() {
            return get("models/block/bamboo_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooFenceGateWall() {
            return get("models/block/bamboo_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooFenceGateWallOpen() {
            return get("models/block/bamboo_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooFenceInventory() {
            return get("models/block/bamboo_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooFencePost() {
            return get("models/block/bamboo_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooFenceSideEast() {
            return get("models/block/bamboo_fence_side_east.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooFenceSideNorth() {
            return get("models/block/bamboo_fence_side_north.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooFenceSideSouth() {
            return get("models/block/bamboo_fence_side_south.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooFenceSideWest() {
            return get("models/block/bamboo_fence_side_west.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooHangingSign() {
            return get("models/block/bamboo_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooMosaic() {
            return get("models/block/bamboo_mosaic.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooMosaicSlab() {
            return get("models/block/bamboo_mosaic_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooMosaicSlabTop() {
            return get("models/block/bamboo_mosaic_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooMosaicStairs() {
            return get("models/block/bamboo_mosaic_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooMosaicStairsInner() {
            return get("models/block/bamboo_mosaic_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooMosaicStairsOuter() {
            return get("models/block/bamboo_mosaic_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooPlanks() {
            return get("models/block/bamboo_planks.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooPressurePlate() {
            return get("models/block/bamboo_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooPressurePlateDown() {
            return get("models/block/bamboo_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooSign() {
            return get("models/block/bamboo_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooSlab() {
            return get("models/block/bamboo_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooSlabTop() {
            return get("models/block/bamboo_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooStairs() {
            return get("models/block/bamboo_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooStairsInner() {
            return get("models/block/bamboo_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooStairsOuter() {
            return get("models/block/bamboo_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooTrapdoorBottom() {
            return get("models/block/bamboo_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooTrapdoorOpen() {
            return get("models/block/bamboo_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooTrapdoorTop() {
            return get("models/block/bamboo_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchHangingSign() {
            return get("models/block/birch_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelf() {
            return get("models/block/chiseled_bookshelf.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotBottomLeft() {
            return get("models/block/chiseled_bookshelf_empty_slot_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotBottomMid() {
            return get("models/block/chiseled_bookshelf_empty_slot_bottom_mid.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotBottomRight() {
            return get("models/block/chiseled_bookshelf_empty_slot_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotTopLeft() {
            return get("models/block/chiseled_bookshelf_empty_slot_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotTopMid() {
            return get("models/block/chiseled_bookshelf_empty_slot_top_mid.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotTopRight() {
            return get("models/block/chiseled_bookshelf_empty_slot_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfInventory() {
            return get("models/block/chiseled_bookshelf_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotBottomLeft() {
            return get("models/block/chiseled_bookshelf_occupied_slot_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotBottomMid() {
            return get("models/block/chiseled_bookshelf_occupied_slot_bottom_mid.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotBottomRight() {
            return get("models/block/chiseled_bookshelf_occupied_slot_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotTopLeft() {
            return get("models/block/chiseled_bookshelf_occupied_slot_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotTopMid() {
            return get("models/block/chiseled_bookshelf_occupied_slot_top_mid.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotTopRight() {
            return get("models/block/chiseled_bookshelf_occupied_slot_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonHangingSign() {
            return get("models/block/crimson_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeColumnUvLockedX() {
            return get("models/block/cube_column_uv_locked_x.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeColumnUvLockedY() {
            return get("models/block/cube_column_uv_locked_y.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeColumnUvLockedZ() {
            return get("models/block/cube_column_uv_locked_z.json");
        }

        @Override
        public @Nullable Resource<Model> blockCustomFenceInventory() {
            return get("models/block/custom_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockCustomFencePost() {
            return get("models/block/custom_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockCustomFenceSideEast() {
            return get("models/block/custom_fence_side_east.json");
        }

        @Override
        public @Nullable Resource<Model> blockCustomFenceSideNorth() {
            return get("models/block/custom_fence_side_north.json");
        }

        @Override
        public @Nullable Resource<Model> blockCustomFenceSideSouth() {
            return get("models/block/custom_fence_side_south.json");
        }

        @Override
        public @Nullable Resource<Model> blockCustomFenceSideWest() {
            return get("models/block/custom_fence_side_west.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakHangingSign() {
            return get("models/block/dark_oak_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleHangingSign() {
            return get("models/block/jungle_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveHangingSign() {
            return get("models/block/mangrove_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakHangingSign() {
            return get("models/block/oak_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceHangingSign() {
            return get("models/block/spruce_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedBambooBlock() {
            return get("models/block/stripped_bamboo_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedBambooBlockX() {
            return get("models/block/stripped_bamboo_block_x.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedBambooBlockY() {
            return get("models/block/stripped_bamboo_block_y.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedBambooBlockZ() {
            return get("models/block/stripped_bamboo_block_z.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomLeft() {
            return get("models/block/template_chiseled_bookshelf_slot_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomMid() {
            return get("models/block/template_chiseled_bookshelf_slot_bottom_mid.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomRight() {
            return get("models/block/template_chiseled_bookshelf_slot_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopLeft() {
            return get("models/block/template_chiseled_bookshelf_slot_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopMid() {
            return get("models/block/template_chiseled_bookshelf_slot_top_mid.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopRight() {
            return get("models/block/template_chiseled_bookshelf_slot_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCustomFenceGate() {
            return get("models/block/template_custom_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCustomFenceGateOpen() {
            return get("models/block/template_custom_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCustomFenceGateWall() {
            return get("models/block/template_custom_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCustomFenceGateWallOpen() {
            return get("models/block/template_custom_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedHangingSign() {
            return get("models/block/warped_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaHangingSign() {
            return get("models/item/acacia_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooBlock() {
            return get("models/item/bamboo_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooButton() {
            return get("models/item/bamboo_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooChestRaft() {
            return get("models/item/bamboo_chest_raft.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooDoor() {
            return get("models/item/bamboo_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooFence() {
            return get("models/item/bamboo_fence.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooFenceGate() {
            return get("models/item/bamboo_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooHangingSign() {
            return get("models/item/bamboo_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooMosaic() {
            return get("models/item/bamboo_mosaic.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooMosaicSlab() {
            return get("models/item/bamboo_mosaic_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooMosaicStairs() {
            return get("models/item/bamboo_mosaic_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooPlanks() {
            return get("models/item/bamboo_planks.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooPressurePlate() {
            return get("models/item/bamboo_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooRaft() {
            return get("models/item/bamboo_raft.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooSign() {
            return get("models/item/bamboo_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooSlab() {
            return get("models/item/bamboo_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooStairs() {
            return get("models/item/bamboo_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemBambooTrapdoor() {
            return get("models/item/bamboo_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchHangingSign() {
            return get("models/item/birch_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemCamelSpawnEgg() {
            return get("models/item/camel_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemChiseledBookshelf() {
            return get("models/item/chiseled_bookshelf.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonHangingSign() {
            return get("models/item/crimson_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakHangingSign() {
            return get("models/item/dark_oak_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleHangingSign() {
            return get("models/item/jungle_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveHangingSign() {
            return get("models/item/mangrove_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemOakHangingSign() {
            return get("models/item/oak_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemPiglinHead() {
            return get("models/item/piglin_head.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceHangingSign() {
            return get("models/item/spruce_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedBambooBlock() {
            return get("models/item/stripped_bamboo_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedHangingSign() {
            return get("models/item/warped_hanging_sign.json");
        }

    }

    static class LanguagesImpl extends Minecraft1180PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> beLatn() {
            return get("lang/be_latn.json");
        }

        @Override
        public @Nullable Resource<Language> cbkZam() {
            return get("lang/cbk_zam.json");
        }

        @Override
        public @Nullable Resource<Language> cvCu() {
            return get("lang/cv_cu.json");
        }

        @Override
        public @Nullable Resource<Language> frCh() {
            return get("lang/fr_ch.json");
        }

        @Override
        public @Nullable Resource<Language> goFr() {
            return get("lang/go_fr.json");
        }

        @Override
        public @Nullable Resource<Language> halUa() {
            return get("lang/hal_ua.json");
        }

        @Override
        public @Nullable Resource<Language> hnNo() {
            return get("lang/hn_no.json");
        }

        @Override
        public @Nullable Resource<Language> jvId() {
            return get("lang/jv_id.json");
        }

        @Override
        public @Nullable Resource<Language> loLa() {
            return get("lang/lo_la.json");
        }

        @Override
        public @Nullable Resource<Language> nah() {
            return get("lang/nah.json");
        }

        @Override
        public @Nullable Resource<Language> pls() {
            return get("lang/pls.json");
        }

        @Override
        public @Nullable Resource<Language> qcbEs() {
            return get("lang/qcb_es.json");
        }

        @Override
        public @Nullable Resource<Language> qid() {
            return get("lang/qid.json");
        }

        @Override
        public @Nullable Resource<Language> sahSah() {
            return get("lang/sah_sah.json");
        }

        @Override
        public @Nullable Resource<Language> srCs() {
            return get("lang/sr_cs.json");
        }

        @Override
        public @Nullable Resource<Language> tzoMx() {
            return get("lang/tzo_mx.json");
        }

        @Override
        public @Nullable Resource<Language> uzUz() {
            return get("lang/uz_uz.json");
        }

        @Override
        public @Nullable Resource<Language> vpVl() {
            return get("lang/vp_vl.json");
        }

        @Override
        public @Nullable Resource<Language> vro() {
            return get("lang/vro.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1190PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag allSigns() {
            return Feature.Tag.of("minecraft", "all_signs");
        }

        @Override
        public @NotNull Feature.Tag invalidSpawnInside() {
            return Feature.Tag.of("minecraft", "invalid_spawn_inside");
        }

    }

    static class ItemTagsImpl extends Minecraft1190PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag creeperIgniters() {
            return Feature.Tag.of("minecraft", "creeper_igniters");
        }

        @Override
        public @NotNull Feature.Tag fenceGates() {
            return Feature.Tag.of("minecraft", "fence_gates");
        }

    }

}
