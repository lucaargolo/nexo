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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1194Platform;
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

public final class Minecraft1194PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1194Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1190Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1190Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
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

    public Minecraft1194PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.19.4";
    }

    @Override
    public int dataVersion() {
        return 3337;
    }

    @Override
    public int assetVersion() {
        return 13;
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
    public @NotNull Minecraft1190Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1190PlatformImpl.BiomesImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(998, Minecraft1194PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1228, Minecraft1194PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(124, Minecraft1194PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1454, Minecraft1194PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(92, Minecraft1190PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1079, Minecraft1194PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(63, Minecraft1190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(231, Minecraft1194PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(32, Minecraft1190PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(79, Minecraft1194PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1563, Minecraft1194PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "cherry_button", "cherry_door", "cherry_fence", "cherry_fence_gate", "cherry_hanging_sign", "cherry_leaves", "cherry_log", "cherry_planks",
                "cherry_pressure_plate", "cherry_sapling", "cherry_sign", "cherry_slab", "cherry_stairs", "cherry_trapdoor", "cherry_wall_hanging_sign", "cherry_wall_sign",
                "cherry_wood", "decorated_pot", "pink_petals", "potted_cherry_sapling", "potted_torchflower", "stripped_cherry_log", "stripped_cherry_wood", "suspicious_sand",
                "torchflower", "torchflower_crop"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyItemsMap(map);
        putSame(map,
                "brush", "cherry_boat", "cherry_button", "cherry_chest_boat", "cherry_door", "cherry_fence", "cherry_fence_gate", "cherry_hanging_sign",
                "cherry_leaves", "cherry_log", "cherry_planks", "cherry_pressure_plate", "cherry_sapling", "cherry_sign", "cherry_slab", "cherry_stairs",
                "cherry_trapdoor", "cherry_wood", "coast_armor_trim_smithing_template", "decorated_pot", "dune_armor_trim_smithing_template", "eye_armor_trim_smithing_template", "netherite_upgrade_smithing_template", "pink_petals",
                "rib_armor_trim_smithing_template", "sentry_armor_trim_smithing_template", "sniffer_spawn_egg", "snout_armor_trim_smithing_template", "spire_armor_trim_smithing_template", "stripped_cherry_log", "stripped_cherry_wood", "suspicious_sand",
                "tide_armor_trim_smithing_template", "torchflower", "torchflower_seeds", "vex_armor_trim_smithing_template", "ward_armor_trim_smithing_template", "wild_armor_trim_smithing_template"
        );
        map.put("pottery_shard_archer", "archer_pottery_sherd");
        map.put("pottery_shard_arms_up", "arms_up_pottery_sherd");
        map.put("pottery_shard_prize", "prize_pottery_sherd");
        map.put("pottery_shard_skull", "skull_pottery_sherd");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyEntitiesMap(map);
        putSame(map, "block_display", "interaction", "item_display", "sniffer", "text_display");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.cherry_leaves.break", "block.cherry_leaves.fall", "block.cherry_leaves.hit", "block.cherry_leaves.place", "block.cherry_leaves.step", "block.cherry_sapling.break", "block.cherry_sapling.fall", "block.cherry_sapling.hit",
                "block.cherry_sapling.place", "block.cherry_sapling.step", "block.cherry_wood.break", "block.cherry_wood.fall", "block.cherry_wood.hit", "block.cherry_wood.place", "block.cherry_wood.step", "block.cherry_wood_button.click_off",
                "block.cherry_wood_button.click_on", "block.cherry_wood_door.close", "block.cherry_wood_door.open", "block.cherry_wood_fence_gate.close", "block.cherry_wood_fence_gate.open", "block.cherry_wood_hanging_sign.break", "block.cherry_wood_hanging_sign.fall", "block.cherry_wood_hanging_sign.hit",
                "block.cherry_wood_hanging_sign.place", "block.cherry_wood_hanging_sign.step", "block.cherry_wood_pressure_plate.click_off", "block.cherry_wood_pressure_plate.click_on", "block.cherry_wood_trapdoor.close", "block.cherry_wood_trapdoor.open", "block.decorated_pot.break", "block.decorated_pot.fall",
                "block.decorated_pot.hit", "block.decorated_pot.place", "block.decorated_pot.shatter", "block.decorated_pot.step", "block.pink_petals.break", "block.pink_petals.fall", "block.pink_petals.hit", "block.pink_petals.place",
                "block.pink_petals.step", "block.suspicious_sand.break", "block.suspicious_sand.fall", "block.suspicious_sand.hit", "block.suspicious_sand.place", "block.suspicious_sand.step", "entity.sniffer.death", "entity.sniffer.digging",
                "entity.sniffer.digging_stop", "entity.sniffer.drop_seed", "entity.sniffer.eat", "entity.sniffer.happy", "entity.sniffer.hurt", "entity.sniffer.idle", "entity.sniffer.scenting", "entity.sniffer.searching",
                "entity.sniffer.sniffing", "entity.sniffer.step", "intentionally_empty", "music.overworld.cherry_grove"
        );
        map.put("item.brush.brush_sand_completed", "item.brush.brushing.sand.complete");
        map.put("item.brush.brushing", "item.brush.brushing.generic");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/cherry_button", "blocks/cherry_door", "blocks/cherry_fence", "blocks/cherry_fence_gate", "blocks/cherry_hanging_sign", "blocks/cherry_leaves", "blocks/cherry_log", "blocks/cherry_planks",
                "blocks/cherry_pressure_plate", "blocks/cherry_sapling", "blocks/cherry_sign", "blocks/cherry_slab", "blocks/cherry_stairs", "blocks/cherry_trapdoor", "blocks/cherry_wood", "blocks/decorated_pot",
                "blocks/pink_petals", "blocks/potted_cherry_sapling", "blocks/potted_torchflower", "blocks/stripped_cherry_log", "blocks/stripped_cherry_wood", "blocks/suspicious_sand", "blocks/torchflower", "blocks/torchflower_crop",
                "entities/sniffer"
        );
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyDecorationsMap(map);
        putSame(map, "cherry_bees_005", "cherry_checked", "flower_cherry", "trees_cherry");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyCommandsMap(map);
        putSame(map, "damage", "ride");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyDataMap(map);
        putSame(map,
                "cherry_button/face", "cherry_button/facing", "cherry_button/powered", "cherry_door/facing", "cherry_door/half", "cherry_door/hinge", "cherry_door/open", "cherry_door/powered",
                "cherry_fence/east", "cherry_fence/north", "cherry_fence/south", "cherry_fence/waterlogged", "cherry_fence/west", "cherry_fence_gate/facing", "cherry_fence_gate/in_wall", "cherry_fence_gate/open",
                "cherry_fence_gate/powered", "cherry_hanging_sign/attached", "cherry_hanging_sign/rotation", "cherry_hanging_sign/waterlogged", "cherry_leaves/distance", "cherry_leaves/persistent", "cherry_leaves/waterlogged", "cherry_log/axis",
                "cherry_pressure_plate/powered", "cherry_sapling/stage", "cherry_sign/rotation", "cherry_sign/waterlogged", "cherry_slab/type", "cherry_slab/waterlogged", "cherry_stairs/facing", "cherry_stairs/half",
                "cherry_stairs/shape", "cherry_stairs/waterlogged", "cherry_trapdoor/facing", "cherry_trapdoor/half", "cherry_trapdoor/open", "cherry_trapdoor/powered", "cherry_trapdoor/waterlogged", "cherry_wall_hanging_sign/facing",
                "cherry_wall_hanging_sign/waterlogged", "cherry_wall_sign/facing", "cherry_wall_sign/waterlogged", "cherry_wood/axis", "decorated_pot/facing", "decorated_pot/waterlogged", "pink_petals/facing", "pink_petals/flower_amount",
                "stripped_cherry_log/axis", "stripped_cherry_wood/axis", "suspicious_sand/dusted", "torchflower_crop/age"
        );
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class BlocksImpl extends Minecraft1193PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryButton() {
            return get("cherry_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryDoor() {
            return get("cherry_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryFence() {
            return get("cherry_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryFenceGate() {
            return get("cherry_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryHangingSign() {
            return get("cherry_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryLeaves() {
            return get("cherry_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryLog() {
            return get("cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryPlanks() {
            return get("cherry_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryPressurePlate() {
            return get("cherry_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherrySapling() {
            return get("cherry_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherrySign() {
            return get("cherry_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherrySlab() {
            return get("cherry_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryStairs() {
            return get("cherry_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryTrapdoor() {
            return get("cherry_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryWallHangingSign() {
            return get("cherry_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryWallSign() {
            return get("cherry_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryWood() {
            return get("cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> decoratedPot() {
            return get("decorated_pot");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkPetals() {
            return get("pink_petals");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedCherrySapling() {
            return get("potted_cherry_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedTorchflower() {
            return get("potted_torchflower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedCherryLog() {
            return get("stripped_cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedCherryWood() {
            return get("stripped_cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> suspiciousSand() {
            return get("suspicious_sand");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> torchflower() {
            return get("torchflower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> torchflowerCrop() {
            return get("torchflower_crop");
        }

    }

    static class ItemsImpl extends Minecraft1193PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brush() {
            return get("brush");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryBoat() {
            return get("cherry_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryButton() {
            return get("cherry_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryChestBoat() {
            return get("cherry_chest_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryDoor() {
            return get("cherry_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryFence() {
            return get("cherry_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryFenceGate() {
            return get("cherry_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryHangingSign() {
            return get("cherry_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryLeaves() {
            return get("cherry_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryLog() {
            return get("cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryPlanks() {
            return get("cherry_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryPressurePlate() {
            return get("cherry_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherrySapling() {
            return get("cherry_sapling");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherrySign() {
            return get("cherry_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherrySlab() {
            return get("cherry_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryStairs() {
            return get("cherry_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryTrapdoor() {
            return get("cherry_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryWood() {
            return get("cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> coastArmorTrimSmithingTemplate() {
            return get("coast_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> decoratedPot() {
            return get("decorated_pot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> duneArmorTrimSmithingTemplate() {
            return get("dune_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> eyeArmorTrimSmithingTemplate() {
            return get("eye_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteUpgradeSmithingTemplate() {
            return get("netherite_upgrade_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkPetals() {
            return get("pink_petals");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potteryShardArcher() {
            return get("archer_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potteryShardArmsUp() {
            return get("arms_up_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potteryShardPrize() {
            return get("prize_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potteryShardSkull() {
            return get("skull_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ribArmorTrimSmithingTemplate() {
            return get("rib_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sentryArmorTrimSmithingTemplate() {
            return get("sentry_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snifferSpawnEgg() {
            return get("sniffer_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snoutArmorTrimSmithingTemplate() {
            return get("snout_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spireArmorTrimSmithingTemplate() {
            return get("spire_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedCherryLog() {
            return get("stripped_cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedCherryWood() {
            return get("stripped_cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> suspiciousSand() {
            return get("suspicious_sand");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tideArmorTrimSmithingTemplate() {
            return get("tide_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> torchflower() {
            return get("torchflower");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> torchflowerSeeds() {
            return get("torchflower_seeds");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> vexArmorTrimSmithingTemplate() {
            return get("vex_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wardArmorTrimSmithingTemplate() {
            return get("ward_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wildArmorTrimSmithingTemplate() {
            return get("wild_armor_trim_smithing_template");
        }

    }

    static class EntitiesImpl extends Minecraft1193PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> blockDisplay() {
            return get("block_display");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> interaction() {
            return get("interaction");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> itemDisplay() {
            return get("item_display");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> sniffer() {
            return get("sniffer");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> textDisplay() {
            return get("text_display");
        }

    }

    static class SoundsImpl extends Minecraft1193PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryLeavesBreak() {
            return get("block.cherry_leaves.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryLeavesFall() {
            return get("block.cherry_leaves.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryLeavesHit() {
            return get("block.cherry_leaves.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryLeavesPlace() {
            return get("block.cherry_leaves.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryLeavesStep() {
            return get("block.cherry_leaves.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherrySaplingBreak() {
            return get("block.cherry_sapling.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherrySaplingFall() {
            return get("block.cherry_sapling.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherrySaplingHit() {
            return get("block.cherry_sapling.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherrySaplingPlace() {
            return get("block.cherry_sapling.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherrySaplingStep() {
            return get("block.cherry_sapling.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodBreak() {
            return get("block.cherry_wood.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodFall() {
            return get("block.cherry_wood.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodHit() {
            return get("block.cherry_wood.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodPlace() {
            return get("block.cherry_wood.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodStep() {
            return get("block.cherry_wood.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodButtonClickOff() {
            return get("block.cherry_wood_button.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodButtonClickOn() {
            return get("block.cherry_wood_button.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodDoorClose() {
            return get("block.cherry_wood_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodDoorOpen() {
            return get("block.cherry_wood_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodFenceGateClose() {
            return get("block.cherry_wood_fence_gate.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodFenceGateOpen() {
            return get("block.cherry_wood_fence_gate.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignBreak() {
            return get("block.cherry_wood_hanging_sign.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignFall() {
            return get("block.cherry_wood_hanging_sign.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignHit() {
            return get("block.cherry_wood_hanging_sign.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignPlace() {
            return get("block.cherry_wood_hanging_sign.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignStep() {
            return get("block.cherry_wood_hanging_sign.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodPressurePlateClickOff() {
            return get("block.cherry_wood_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodPressurePlateClickOn() {
            return get("block.cherry_wood_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodTrapdoorClose() {
            return get("block.cherry_wood_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCherryWoodTrapdoorOpen() {
            return get("block.cherry_wood_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDecoratedPotBreak() {
            return get("block.decorated_pot.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDecoratedPotFall() {
            return get("block.decorated_pot.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDecoratedPotHit() {
            return get("block.decorated_pot.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDecoratedPotPlace() {
            return get("block.decorated_pot.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDecoratedPotShatter() {
            return get("block.decorated_pot.shatter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDecoratedPotStep() {
            return get("block.decorated_pot.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPinkPetalsBreak() {
            return get("block.pink_petals.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPinkPetalsFall() {
            return get("block.pink_petals.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPinkPetalsHit() {
            return get("block.pink_petals.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPinkPetalsPlace() {
            return get("block.pink_petals.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPinkPetalsStep() {
            return get("block.pink_petals.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSuspiciousSandBreak() {
            return get("block.suspicious_sand.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSuspiciousSandFall() {
            return get("block.suspicious_sand.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSuspiciousSandHit() {
            return get("block.suspicious_sand.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSuspiciousSandPlace() {
            return get("block.suspicious_sand.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSuspiciousSandStep() {
            return get("block.suspicious_sand.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferDeath() {
            return get("entity.sniffer.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferDigging() {
            return get("entity.sniffer.digging");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferDiggingStop() {
            return get("entity.sniffer.digging_stop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferDropSeed() {
            return get("entity.sniffer.drop_seed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferEat() {
            return get("entity.sniffer.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferHappy() {
            return get("entity.sniffer.happy");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferHurt() {
            return get("entity.sniffer.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferIdle() {
            return get("entity.sniffer.idle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferScenting() {
            return get("entity.sniffer.scenting");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferSearching() {
            return get("entity.sniffer.searching");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferSniffing() {
            return get("entity.sniffer.sniffing");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnifferStep() {
            return get("entity.sniffer.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> intentionallyEmpty() {
            return get("intentionally_empty");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBrushBrushSandCompleted() {
            return get("item.brush.brushing.sand.complete");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBrushBrushing() {
            return get("item.brush.brushing.generic");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldCherryGrove() {
            return get("music.overworld.cherry_grove");
        }

    }

    static class ParticlesImpl extends Minecraft1190PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> drippingCherryLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dripping_cherry_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingCherryLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "falling_cherry_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> landingCherryLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "landing_cherry_leaves"));
        }

    }

    static class LootsImpl extends Minecraft1193PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryButton() {
            return get("blocks/cherry_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryDoor() {
            return get("blocks/cherry_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryFence() {
            return get("blocks/cherry_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryFenceGate() {
            return get("blocks/cherry_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryHangingSign() {
            return get("blocks/cherry_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryLeaves() {
            return get("blocks/cherry_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryLog() {
            return get("blocks/cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryPlanks() {
            return get("blocks/cherry_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryPressurePlate() {
            return get("blocks/cherry_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherrySapling() {
            return get("blocks/cherry_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherrySign() {
            return get("blocks/cherry_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherrySlab() {
            return get("blocks/cherry_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryStairs() {
            return get("blocks/cherry_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryTrapdoor() {
            return get("blocks/cherry_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCherryWood() {
            return get("blocks/cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDecoratedPot() {
            return get("blocks/decorated_pot");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkPetals() {
            return get("blocks/pink_petals");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedCherrySapling() {
            return get("blocks/potted_cherry_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedTorchflower() {
            return get("blocks/potted_torchflower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedCherryLog() {
            return get("blocks/stripped_cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedCherryWood() {
            return get("blocks/stripped_cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSuspiciousSand() {
            return get("blocks/suspicious_sand");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTorchflower() {
            return get("blocks/torchflower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTorchflowerCrop() {
            return get("blocks/torchflower_crop");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSniffer() {
            return get("entities/sniffer");
        }

    }

    static class DecorationsImpl extends Minecraft1190PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> cherryBees005() {
            return get("cherry_bees_005");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> cherryChecked() {
            return get("cherry_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerCherry() {
            return get("flower_cherry");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesCherry() {
            return get("trees_cherry");
        }

    }

    static class CommandsImpl extends Minecraft1193PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> damage() {
            return get("damage");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> ride() {
            return get("ride");
        }

    }

    static class PropertiesImpl extends Minecraft1193PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonFace() {
            return getConstrained("cherry_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonFacing() {
            return getConstrained("cherry_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonPowered() {
            return getConstrained("cherry_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorFacing() {
            return getConstrained("cherry_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorHalf() {
            return getConstrained("cherry_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorHinge() {
            return getConstrained("cherry_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorOpen() {
            return getConstrained("cherry_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorPowered() {
            return getConstrained("cherry_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceEast() {
            return getConstrained("cherry_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceNorth() {
            return getConstrained("cherry_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceSouth() {
            return getConstrained("cherry_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceWaterlogged() {
            return getConstrained("cherry_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceWest() {
            return getConstrained("cherry_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateFacing() {
            return getConstrained("cherry_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateInWall() {
            return getConstrained("cherry_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateOpen() {
            return getConstrained("cherry_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGatePowered() {
            return getConstrained("cherry_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignAttached() {
            return getConstrained("cherry_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignRotation() {
            return getConstrained("cherry_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignWaterlogged() {
            return getConstrained("cherry_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesDistance() {
            return getConstrained("cherry_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesPersistent() {
            return getConstrained("cherry_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesWaterlogged() {
            return getConstrained("cherry_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLogAxis() {
            return getConstrained("cherry_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryPressurePlatePowered() {
            return getConstrained("cherry_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySaplingStage() {
            return getConstrained("cherry_sapling/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySignRotation() {
            return getConstrained("cherry_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySignWaterlogged() {
            return getConstrained("cherry_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySlabType() {
            return getConstrained("cherry_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySlabWaterlogged() {
            return getConstrained("cherry_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsFacing() {
            return getConstrained("cherry_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsHalf() {
            return getConstrained("cherry_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsShape() {
            return getConstrained("cherry_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsWaterlogged() {
            return getConstrained("cherry_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorFacing() {
            return getConstrained("cherry_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorHalf() {
            return getConstrained("cherry_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorOpen() {
            return getConstrained("cherry_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorPowered() {
            return getConstrained("cherry_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorWaterlogged() {
            return getConstrained("cherry_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallHangingSignFacing() {
            return getConstrained("cherry_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallHangingSignWaterlogged() {
            return getConstrained("cherry_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallSignFacing() {
            return getConstrained("cherry_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallSignWaterlogged() {
            return getConstrained("cherry_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWoodAxis() {
            return getConstrained("cherry_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotFacing() {
            return getConstrained("decorated_pot/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotWaterlogged() {
            return getConstrained("decorated_pot/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFacing() {
            return getConstrained("pink_petals/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFlowerAmount() {
            return getConstrained("pink_petals/flower_amount");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryLogAxis() {
            return getConstrained("stripped_cherry_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryWoodAxis() {
            return getConstrained("stripped_cherry_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousSandDusted() {
            return getConstrained("suspicious_sand/dusted");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> torchflowerCropAge() {
            return getConstrained("torchflower_crop/age");
        }

    }

    static class ShadersImpl extends Minecraft1190PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTextBackground() {
            return get("shaders/core/rendertype_text_background");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTextBackgroundSeeThrough() {
            return get("shaders/core/rendertype_text_background_see_through");
        }

    }

    static class ImagesImpl extends Minecraft1193PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockCherryDoorBottom() {
            return get("textures/block/cherry_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockCherryDoorTop() {
            return get("textures/block/cherry_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCherryLeaves() {
            return get("textures/block/cherry_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockCherryLog() {
            return get("textures/block/cherry_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockCherryLogTop() {
            return get("textures/block/cherry_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCherryPlanks() {
            return get("textures/block/cherry_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockCherrySapling() {
            return get("textures/block/cherry_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blockCherryTrapdoor() {
            return get("textures/block/cherry_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkPetals() {
            return get("textures/block/pink_petals.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkPetalsStem() {
            return get("textures/block/pink_petals_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedCherryLog() {
            return get("textures/block/stripped_cherry_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedCherryLogTop() {
            return get("textures/block/stripped_cherry_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSuspiciousSand0() {
            return get("textures/block/suspicious_sand_0.png");
        }

        @Override
        public @Nullable Resource<Image> blockSuspiciousSand1() {
            return get("textures/block/suspicious_sand_1.png");
        }

        @Override
        public @Nullable Resource<Image> blockSuspiciousSand2() {
            return get("textures/block/suspicious_sand_2.png");
        }

        @Override
        public @Nullable Resource<Image> blockSuspiciousSand3() {
            return get("textures/block/suspicious_sand_3.png");
        }

        @Override
        public @Nullable Resource<Image> blockTorchflower() {
            return get("textures/block/torchflower.png");
        }

        @Override
        public @Nullable Resource<Image> blockTorchflowerCropStage0() {
            return get("textures/block/torchflower_crop_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blockTorchflowerCropStage1() {
            return get("textures/block/torchflower_crop_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blockTorchflowerCropStage2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBoatCherry() {
            return get("textures/entity/boat/cherry.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatCherry() {
            return get("textures/entity/chest_boat/cherry.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotDecoratedPotBase() {
            return get("textures/entity/decorated_pot/decorated_pot_base.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotDecoratedPotSide() {
            return get("textures/entity/decorated_pot/decorated_pot_side.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotPotteryPatternArcher() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotPotteryPatternArmsUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotPotteryPatternPrize() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotPotteryPatternSkull() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySignsCherry() {
            return get("textures/entity/signs/cherry.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsHangingCherry() {
            return get("textures/entity/signs/hanging/cherry.png");
        }

        @Override
        public @Nullable Resource<Image> entitySnifferSniffer() {
            return get("textures/entity/sniffer/sniffer.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerLegacySmithing() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiFooterSeparator() {
            return get("textures/gui/footer_separator.png");
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsCherry() {
            return get("textures/gui/hanging_signs/cherry.png");
        }

        @Override
        public @Nullable Resource<Image> guiHeaderSeparator() {
            return get("textures/gui/header_separator.png");
        }

        @Override
        public @Nullable Resource<Image> guiInfoIcon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiLightDirtBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSlider() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiTabButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiUnseenNotification() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBrush() {
            return get("textures/item/brush.png");
        }

        @Override
        public @Nullable Resource<Image> itemCherryBoat() {
            return get("textures/item/cherry_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemCherryChestBoat() {
            return get("textures/item/cherry_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemCherryDoor() {
            return get("textures/item/cherry_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemCherryHangingSign() {
            return get("textures/item/cherry_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemCherrySign() {
            return get("textures/item/cherry_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemCoastArmorTrimSmithingTemplate() {
            return get("textures/item/coast_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemDuneArmorTrimSmithingTemplate() {
            return get("textures/item/dune_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotAmethystShard() {
            return get("textures/item/empty_slot_amethyst_shard.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotAxe() {
            return get("textures/item/empty_slot_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotDiamond() {
            return get("textures/item/empty_slot_diamond.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotEmerald() {
            return get("textures/item/empty_slot_emerald.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotHoe() {
            return get("textures/item/empty_slot_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotIngot() {
            return get("textures/item/empty_slot_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotLapisLazuli() {
            return get("textures/item/empty_slot_lapis_lazuli.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotPickaxe() {
            return get("textures/item/empty_slot_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotQuartz() {
            return get("textures/item/empty_slot_quartz.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotRedstoneDust() {
            return get("textures/item/empty_slot_redstone_dust.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotShovel() {
            return get("textures/item/empty_slot_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotSmithingTemplateArmorTrim() {
            return get("textures/item/empty_slot_smithing_template_armor_trim.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotSmithingTemplateNetheriteUpgrade() {
            return get("textures/item/empty_slot_smithing_template_netherite_upgrade.png");
        }

        @Override
        public @Nullable Resource<Image> itemEmptySlotSword() {
            return get("textures/item/empty_slot_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemEyeArmorTrimSmithingTemplate() {
            return get("textures/item/eye_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteUpgradeSmithingTemplate() {
            return get("textures/item/netherite_upgrade_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemPinkPetals() {
            return get("textures/item/pink_petals.png");
        }

        @Override
        public @Nullable Resource<Image> itemPotteryShardArcher() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPotteryShardArmsUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPotteryShardPrize() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPotteryShardSkull() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRibArmorTrimSmithingTemplate() {
            return get("textures/item/rib_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemSentryArmorTrimSmithingTemplate() {
            return get("textures/item/sentry_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemSnoutArmorTrimSmithingTemplate() {
            return get("textures/item/snout_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpireArmorTrimSmithingTemplate() {
            return get("textures/item/spire_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemTideArmorTrimSmithingTemplate() {
            return get("textures/item/tide_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemTorchflowerSeeds() {
            return get("textures/item/torchflower_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> itemVexArmorTrimSmithingTemplate() {
            return get("textures/item/vex_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemWardArmorTrimSmithingTemplate() {
            return get("textures/item/ward_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemWildArmorTrimSmithingTemplate() {
            return get("textures/item/wild_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> miscEnchantedGlintEntity() {
            return get("textures/misc/enchanted_glint_entity.png");
        }

        @Override
        public @Nullable Resource<Image> miscEnchantedGlintItem() {
            return get("textures/misc/enchanted_glint_item.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesAmethyst() {
            return get("textures/trims/color_palettes/amethyst.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesCopper() {
            return get("textures/trims/color_palettes/copper.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesDiamond() {
            return get("textures/trims/color_palettes/diamond.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesDiamondDarker() {
            return get("textures/trims/color_palettes/diamond_darker.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesEmerald() {
            return get("textures/trims/color_palettes/emerald.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesGold() {
            return get("textures/trims/color_palettes/gold.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesGoldDarker() {
            return get("textures/trims/color_palettes/gold_darker.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesIron() {
            return get("textures/trims/color_palettes/iron.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesIronDarker() {
            return get("textures/trims/color_palettes/iron_darker.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesLapis() {
            return get("textures/trims/color_palettes/lapis.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesNetherite() {
            return get("textures/trims/color_palettes/netherite.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesNetheriteDarker() {
            return get("textures/trims/color_palettes/netherite_darker.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesQuartz() {
            return get("textures/trims/color_palettes/quartz.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesRedstone() {
            return get("textures/trims/color_palettes/redstone.png");
        }

        @Override
        public @Nullable Resource<Image> trimsColorPalettesTrimPalette() {
            return get("textures/trims/color_palettes/trim_palette.png");
        }

        @Override
        public @Nullable Resource<Image> trimsItemsBootsTrim() {
            return get("textures/trims/items/boots_trim.png");
        }

        @Override
        public @Nullable Resource<Image> trimsItemsChestplateTrim() {
            return get("textures/trims/items/chestplate_trim.png");
        }

        @Override
        public @Nullable Resource<Image> trimsItemsHelmetTrim() {
            return get("textures/trims/items/helmet_trim.png");
        }

        @Override
        public @Nullable Resource<Image> trimsItemsLeggingsTrim() {
            return get("textures/trims/items/leggings_trim.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorCoast() {
            return get("textures/trims/models/armor/coast.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorCoastLeggings() {
            return get("textures/trims/models/armor/coast_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorDune() {
            return get("textures/trims/models/armor/dune.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorDuneLeggings() {
            return get("textures/trims/models/armor/dune_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorEye() {
            return get("textures/trims/models/armor/eye.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorEyeLeggings() {
            return get("textures/trims/models/armor/eye_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorRib() {
            return get("textures/trims/models/armor/rib.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorRibLeggings() {
            return get("textures/trims/models/armor/rib_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorSentry() {
            return get("textures/trims/models/armor/sentry.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorSentryLeggings() {
            return get("textures/trims/models/armor/sentry_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorSnout() {
            return get("textures/trims/models/armor/snout.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorSnoutLeggings() {
            return get("textures/trims/models/armor/snout_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorSpire() {
            return get("textures/trims/models/armor/spire.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorSpireLeggings() {
            return get("textures/trims/models/armor/spire_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorTide() {
            return get("textures/trims/models/armor/tide.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorTideLeggings() {
            return get("textures/trims/models/armor/tide_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorVex() {
            return get("textures/trims/models/armor/vex.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorVexLeggings() {
            return get("textures/trims/models/armor/vex_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorWard() {
            return get("textures/trims/models/armor/ward.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorWardLeggings() {
            return get("textures/trims/models/armor/ward_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorWild() {
            return get("textures/trims/models/armor/wild.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorWildLeggings() {
            return get("textures/trims/models/armor/wild_leggings.png");
        }

    }

    static class ModelsImpl extends Minecraft1193PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockCherryButton() {
            return get("models/block/cherry_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryButtonInventory() {
            return get("models/block/cherry_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryButtonPressed() {
            return get("models/block/cherry_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryDoorBottomLeft() {
            return get("models/block/cherry_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryDoorBottomLeftOpen() {
            return get("models/block/cherry_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryDoorBottomRight() {
            return get("models/block/cherry_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryDoorBottomRightOpen() {
            return get("models/block/cherry_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryDoorTopLeft() {
            return get("models/block/cherry_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryDoorTopLeftOpen() {
            return get("models/block/cherry_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryDoorTopRight() {
            return get("models/block/cherry_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryDoorTopRightOpen() {
            return get("models/block/cherry_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryFenceGate() {
            return get("models/block/cherry_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryFenceGateOpen() {
            return get("models/block/cherry_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryFenceGateWall() {
            return get("models/block/cherry_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryFenceGateWallOpen() {
            return get("models/block/cherry_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryFenceInventory() {
            return get("models/block/cherry_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryFencePost() {
            return get("models/block/cherry_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryFenceSide() {
            return get("models/block/cherry_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryHangingSign() {
            return get("models/block/cherry_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryLeaves() {
            return get("models/block/cherry_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryLog() {
            return get("models/block/cherry_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryLogX() {
            return get("models/block/cherry_log_x.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryLogY() {
            return get("models/block/cherry_log_y.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryLogZ() {
            return get("models/block/cherry_log_z.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryPlanks() {
            return get("models/block/cherry_planks.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryPressurePlate() {
            return get("models/block/cherry_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryPressurePlateDown() {
            return get("models/block/cherry_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherrySapling() {
            return get("models/block/cherry_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherrySign() {
            return get("models/block/cherry_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherrySlab() {
            return get("models/block/cherry_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherrySlabTop() {
            return get("models/block/cherry_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryStairs() {
            return get("models/block/cherry_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryStairsInner() {
            return get("models/block/cherry_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryStairsOuter() {
            return get("models/block/cherry_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryTrapdoorBottom() {
            return get("models/block/cherry_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryTrapdoorOpen() {
            return get("models/block/cherry_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryTrapdoorTop() {
            return get("models/block/cherry_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCherryWood() {
            return get("models/block/cherry_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockDecoratedPot() {
            return get("models/block/decorated_pot.json");
        }

        @Override
        public @Nullable Resource<Model> blockFlowerbed1() {
            return get("models/block/flowerbed_1.json");
        }

        @Override
        public @Nullable Resource<Model> blockFlowerbed2() {
            return get("models/block/flowerbed_2.json");
        }

        @Override
        public @Nullable Resource<Model> blockFlowerbed3() {
            return get("models/block/flowerbed_3.json");
        }

        @Override
        public @Nullable Resource<Model> blockFlowerbed4() {
            return get("models/block/flowerbed_4.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkPetals1() {
            return get("models/block/pink_petals_1.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkPetals2() {
            return get("models/block/pink_petals_2.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkPetals3() {
            return get("models/block/pink_petals_3.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkPetals4() {
            return get("models/block/pink_petals_4.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedCherrySapling() {
            return get("models/block/potted_cherry_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedTorchflower() {
            return get("models/block/potted_torchflower.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedCherryLog() {
            return get("models/block/stripped_cherry_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedCherryLogX() {
            return get("models/block/stripped_cherry_log_x.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedCherryLogY() {
            return get("models/block/stripped_cherry_log_y.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedCherryLogZ() {
            return get("models/block/stripped_cherry_log_z.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedCherryWood() {
            return get("models/block/stripped_cherry_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockSuspiciousSand0() {
            return get("models/block/suspicious_sand_0.json");
        }

        @Override
        public @Nullable Resource<Model> blockSuspiciousSand1() {
            return get("models/block/suspicious_sand_1.json");
        }

        @Override
        public @Nullable Resource<Model> blockSuspiciousSand2() {
            return get("models/block/suspicious_sand_2.json");
        }

        @Override
        public @Nullable Resource<Model> blockSuspiciousSand3() {
            return get("models/block/suspicious_sand_3.json");
        }

        @Override
        public @Nullable Resource<Model> blockTorchflower() {
            return get("models/block/torchflower.json");
        }

        @Override
        public @Nullable Resource<Model> blockTorchflowerCropStage0() {
            return get("models/block/torchflower_crop_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> blockTorchflowerCropStage1() {
            return get("models/block/torchflower_crop_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> blockTorchflowerCropStage2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBrush() {
            return get("models/item/brush.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrushBrushing0() {
            return get("models/item/brush_brushing_0.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrushBrushing1() {
            return get("models/item/brush_brushing_1.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrushBrushing2() {
            return get("models/item/brush_brushing_2.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsAmethystTrim() {
            return get("models/item/chainmail_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsCopperTrim() {
            return get("models/item/chainmail_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsDiamondTrim() {
            return get("models/item/chainmail_boots_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsEmeraldTrim() {
            return get("models/item/chainmail_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsGoldTrim() {
            return get("models/item/chainmail_boots_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsIronTrim() {
            return get("models/item/chainmail_boots_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsLapisTrim() {
            return get("models/item/chainmail_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsNetheriteTrim() {
            return get("models/item/chainmail_boots_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsQuartzTrim() {
            return get("models/item/chainmail_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailBootsRedstoneTrim() {
            return get("models/item/chainmail_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateAmethystTrim() {
            return get("models/item/chainmail_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateCopperTrim() {
            return get("models/item/chainmail_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateDiamondTrim() {
            return get("models/item/chainmail_chestplate_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateEmeraldTrim() {
            return get("models/item/chainmail_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateGoldTrim() {
            return get("models/item/chainmail_chestplate_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateIronTrim() {
            return get("models/item/chainmail_chestplate_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateLapisTrim() {
            return get("models/item/chainmail_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateNetheriteTrim() {
            return get("models/item/chainmail_chestplate_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateQuartzTrim() {
            return get("models/item/chainmail_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailChestplateRedstoneTrim() {
            return get("models/item/chainmail_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetAmethystTrim() {
            return get("models/item/chainmail_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetCopperTrim() {
            return get("models/item/chainmail_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetDiamondTrim() {
            return get("models/item/chainmail_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetEmeraldTrim() {
            return get("models/item/chainmail_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetGoldTrim() {
            return get("models/item/chainmail_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetIronTrim() {
            return get("models/item/chainmail_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetLapisTrim() {
            return get("models/item/chainmail_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetNetheriteTrim() {
            return get("models/item/chainmail_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetQuartzTrim() {
            return get("models/item/chainmail_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailHelmetRedstoneTrim() {
            return get("models/item/chainmail_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsAmethystTrim() {
            return get("models/item/chainmail_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsCopperTrim() {
            return get("models/item/chainmail_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsDiamondTrim() {
            return get("models/item/chainmail_leggings_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsEmeraldTrim() {
            return get("models/item/chainmail_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsGoldTrim() {
            return get("models/item/chainmail_leggings_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsIronTrim() {
            return get("models/item/chainmail_leggings_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsLapisTrim() {
            return get("models/item/chainmail_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsNetheriteTrim() {
            return get("models/item/chainmail_leggings_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsQuartzTrim() {
            return get("models/item/chainmail_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemChainmailLeggingsRedstoneTrim() {
            return get("models/item/chainmail_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryBoat() {
            return get("models/item/cherry_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryButton() {
            return get("models/item/cherry_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryChestBoat() {
            return get("models/item/cherry_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryDoor() {
            return get("models/item/cherry_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryFence() {
            return get("models/item/cherry_fence.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryFenceGate() {
            return get("models/item/cherry_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryHangingSign() {
            return get("models/item/cherry_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryLeaves() {
            return get("models/item/cherry_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryLog() {
            return get("models/item/cherry_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryPlanks() {
            return get("models/item/cherry_planks.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryPressurePlate() {
            return get("models/item/cherry_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherrySapling() {
            return get("models/item/cherry_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherrySign() {
            return get("models/item/cherry_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherrySlab() {
            return get("models/item/cherry_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryStairs() {
            return get("models/item/cherry_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryTrapdoor() {
            return get("models/item/cherry_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemCherryWood() {
            return get("models/item/cherry_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemCoastArmorTrimSmithingTemplate() {
            return get("models/item/coast_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemDecoratedPot() {
            return get("models/item/decorated_pot.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsAmethystTrim() {
            return get("models/item/diamond_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsCopperTrim() {
            return get("models/item/diamond_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsDiamondDarkerTrim() {
            return get("models/item/diamond_boots_diamond_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsEmeraldTrim() {
            return get("models/item/diamond_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsGoldTrim() {
            return get("models/item/diamond_boots_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsIronTrim() {
            return get("models/item/diamond_boots_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsLapisTrim() {
            return get("models/item/diamond_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsNetheriteTrim() {
            return get("models/item/diamond_boots_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsQuartzTrim() {
            return get("models/item/diamond_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondBootsRedstoneTrim() {
            return get("models/item/diamond_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateAmethystTrim() {
            return get("models/item/diamond_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateCopperTrim() {
            return get("models/item/diamond_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateDiamondDarkerTrim() {
            return get("models/item/diamond_chestplate_diamond_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateEmeraldTrim() {
            return get("models/item/diamond_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateGoldTrim() {
            return get("models/item/diamond_chestplate_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateIronTrim() {
            return get("models/item/diamond_chestplate_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateLapisTrim() {
            return get("models/item/diamond_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateNetheriteTrim() {
            return get("models/item/diamond_chestplate_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateQuartzTrim() {
            return get("models/item/diamond_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondChestplateRedstoneTrim() {
            return get("models/item/diamond_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetAmethystTrim() {
            return get("models/item/diamond_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetCopperTrim() {
            return get("models/item/diamond_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetDiamondDarkerTrim() {
            return get("models/item/diamond_helmet_diamond_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetEmeraldTrim() {
            return get("models/item/diamond_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetGoldTrim() {
            return get("models/item/diamond_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetIronTrim() {
            return get("models/item/diamond_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetLapisTrim() {
            return get("models/item/diamond_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetNetheriteTrim() {
            return get("models/item/diamond_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetQuartzTrim() {
            return get("models/item/diamond_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondHelmetRedstoneTrim() {
            return get("models/item/diamond_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsAmethystTrim() {
            return get("models/item/diamond_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsCopperTrim() {
            return get("models/item/diamond_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsDiamondDarkerTrim() {
            return get("models/item/diamond_leggings_diamond_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsEmeraldTrim() {
            return get("models/item/diamond_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsGoldTrim() {
            return get("models/item/diamond_leggings_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsIronTrim() {
            return get("models/item/diamond_leggings_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsLapisTrim() {
            return get("models/item/diamond_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsNetheriteTrim() {
            return get("models/item/diamond_leggings_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsQuartzTrim() {
            return get("models/item/diamond_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiamondLeggingsRedstoneTrim() {
            return get("models/item/diamond_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemDuneArmorTrimSmithingTemplate() {
            return get("models/item/dune_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemEyeArmorTrimSmithingTemplate() {
            return get("models/item/eye_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsAmethystTrim() {
            return get("models/item/golden_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsCopperTrim() {
            return get("models/item/golden_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsDiamondTrim() {
            return get("models/item/golden_boots_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsEmeraldTrim() {
            return get("models/item/golden_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsGoldDarkerTrim() {
            return get("models/item/golden_boots_gold_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsIronTrim() {
            return get("models/item/golden_boots_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsLapisTrim() {
            return get("models/item/golden_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsNetheriteTrim() {
            return get("models/item/golden_boots_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsQuartzTrim() {
            return get("models/item/golden_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenBootsRedstoneTrim() {
            return get("models/item/golden_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateAmethystTrim() {
            return get("models/item/golden_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateCopperTrim() {
            return get("models/item/golden_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateDiamondTrim() {
            return get("models/item/golden_chestplate_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateEmeraldTrim() {
            return get("models/item/golden_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateGoldDarkerTrim() {
            return get("models/item/golden_chestplate_gold_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateIronTrim() {
            return get("models/item/golden_chestplate_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateLapisTrim() {
            return get("models/item/golden_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateNetheriteTrim() {
            return get("models/item/golden_chestplate_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateQuartzTrim() {
            return get("models/item/golden_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenChestplateRedstoneTrim() {
            return get("models/item/golden_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetAmethystTrim() {
            return get("models/item/golden_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetCopperTrim() {
            return get("models/item/golden_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetDiamondTrim() {
            return get("models/item/golden_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetEmeraldTrim() {
            return get("models/item/golden_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetGoldDarkerTrim() {
            return get("models/item/golden_helmet_gold_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetIronTrim() {
            return get("models/item/golden_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetLapisTrim() {
            return get("models/item/golden_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetNetheriteTrim() {
            return get("models/item/golden_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetQuartzTrim() {
            return get("models/item/golden_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenHelmetRedstoneTrim() {
            return get("models/item/golden_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsAmethystTrim() {
            return get("models/item/golden_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsCopperTrim() {
            return get("models/item/golden_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsDiamondTrim() {
            return get("models/item/golden_leggings_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsEmeraldTrim() {
            return get("models/item/golden_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsGoldDarkerTrim() {
            return get("models/item/golden_leggings_gold_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsIronTrim() {
            return get("models/item/golden_leggings_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsLapisTrim() {
            return get("models/item/golden_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsNetheriteTrim() {
            return get("models/item/golden_leggings_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsQuartzTrim() {
            return get("models/item/golden_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoldenLeggingsRedstoneTrim() {
            return get("models/item/golden_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsAmethystTrim() {
            return get("models/item/iron_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsCopperTrim() {
            return get("models/item/iron_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsDiamondTrim() {
            return get("models/item/iron_boots_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsEmeraldTrim() {
            return get("models/item/iron_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsGoldTrim() {
            return get("models/item/iron_boots_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsIronDarkerTrim() {
            return get("models/item/iron_boots_iron_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsLapisTrim() {
            return get("models/item/iron_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsNetheriteTrim() {
            return get("models/item/iron_boots_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsQuartzTrim() {
            return get("models/item/iron_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronBootsRedstoneTrim() {
            return get("models/item/iron_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateAmethystTrim() {
            return get("models/item/iron_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateCopperTrim() {
            return get("models/item/iron_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateDiamondTrim() {
            return get("models/item/iron_chestplate_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateEmeraldTrim() {
            return get("models/item/iron_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateGoldTrim() {
            return get("models/item/iron_chestplate_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateIronDarkerTrim() {
            return get("models/item/iron_chestplate_iron_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateLapisTrim() {
            return get("models/item/iron_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateNetheriteTrim() {
            return get("models/item/iron_chestplate_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateQuartzTrim() {
            return get("models/item/iron_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronChestplateRedstoneTrim() {
            return get("models/item/iron_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetAmethystTrim() {
            return get("models/item/iron_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetCopperTrim() {
            return get("models/item/iron_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetDiamondTrim() {
            return get("models/item/iron_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetEmeraldTrim() {
            return get("models/item/iron_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetGoldTrim() {
            return get("models/item/iron_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetIronDarkerTrim() {
            return get("models/item/iron_helmet_iron_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetLapisTrim() {
            return get("models/item/iron_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetNetheriteTrim() {
            return get("models/item/iron_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetQuartzTrim() {
            return get("models/item/iron_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronHelmetRedstoneTrim() {
            return get("models/item/iron_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsAmethystTrim() {
            return get("models/item/iron_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsCopperTrim() {
            return get("models/item/iron_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsDiamondTrim() {
            return get("models/item/iron_leggings_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsEmeraldTrim() {
            return get("models/item/iron_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsGoldTrim() {
            return get("models/item/iron_leggings_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsIronDarkerTrim() {
            return get("models/item/iron_leggings_iron_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsLapisTrim() {
            return get("models/item/iron_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsNetheriteTrim() {
            return get("models/item/iron_leggings_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsQuartzTrim() {
            return get("models/item/iron_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronLeggingsRedstoneTrim() {
            return get("models/item/iron_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsAmethystTrim() {
            return get("models/item/leather_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsCopperTrim() {
            return get("models/item/leather_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsDiamondTrim() {
            return get("models/item/leather_boots_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsEmeraldTrim() {
            return get("models/item/leather_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsGoldTrim() {
            return get("models/item/leather_boots_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsIronTrim() {
            return get("models/item/leather_boots_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsLapisTrim() {
            return get("models/item/leather_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsNetheriteTrim() {
            return get("models/item/leather_boots_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsQuartzTrim() {
            return get("models/item/leather_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherBootsRedstoneTrim() {
            return get("models/item/leather_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateAmethystTrim() {
            return get("models/item/leather_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateCopperTrim() {
            return get("models/item/leather_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateDiamondTrim() {
            return get("models/item/leather_chestplate_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateEmeraldTrim() {
            return get("models/item/leather_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateGoldTrim() {
            return get("models/item/leather_chestplate_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateIronTrim() {
            return get("models/item/leather_chestplate_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateLapisTrim() {
            return get("models/item/leather_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateNetheriteTrim() {
            return get("models/item/leather_chestplate_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateQuartzTrim() {
            return get("models/item/leather_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherChestplateRedstoneTrim() {
            return get("models/item/leather_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetAmethystTrim() {
            return get("models/item/leather_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetCopperTrim() {
            return get("models/item/leather_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetDiamondTrim() {
            return get("models/item/leather_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetEmeraldTrim() {
            return get("models/item/leather_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetGoldTrim() {
            return get("models/item/leather_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetIronTrim() {
            return get("models/item/leather_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetLapisTrim() {
            return get("models/item/leather_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetNetheriteTrim() {
            return get("models/item/leather_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetQuartzTrim() {
            return get("models/item/leather_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHelmetRedstoneTrim() {
            return get("models/item/leather_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsAmethystTrim() {
            return get("models/item/leather_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsCopperTrim() {
            return get("models/item/leather_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsDiamondTrim() {
            return get("models/item/leather_leggings_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsEmeraldTrim() {
            return get("models/item/leather_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsGoldTrim() {
            return get("models/item/leather_leggings_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsIronTrim() {
            return get("models/item/leather_leggings_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsLapisTrim() {
            return get("models/item/leather_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsNetheriteTrim() {
            return get("models/item/leather_leggings_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsQuartzTrim() {
            return get("models/item/leather_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherLeggingsRedstoneTrim() {
            return get("models/item/leather_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsAmethystTrim() {
            return get("models/item/netherite_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsCopperTrim() {
            return get("models/item/netherite_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsDiamondTrim() {
            return get("models/item/netherite_boots_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsEmeraldTrim() {
            return get("models/item/netherite_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsGoldTrim() {
            return get("models/item/netherite_boots_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsIronTrim() {
            return get("models/item/netherite_boots_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsLapisTrim() {
            return get("models/item/netherite_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsNetheriteDarkerTrim() {
            return get("models/item/netherite_boots_netherite_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsQuartzTrim() {
            return get("models/item/netherite_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBootsRedstoneTrim() {
            return get("models/item/netherite_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateAmethystTrim() {
            return get("models/item/netherite_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateCopperTrim() {
            return get("models/item/netherite_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateDiamondTrim() {
            return get("models/item/netherite_chestplate_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateEmeraldTrim() {
            return get("models/item/netherite_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateGoldTrim() {
            return get("models/item/netherite_chestplate_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateIronTrim() {
            return get("models/item/netherite_chestplate_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateLapisTrim() {
            return get("models/item/netherite_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateNetheriteDarkerTrim() {
            return get("models/item/netherite_chestplate_netherite_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateQuartzTrim() {
            return get("models/item/netherite_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplateRedstoneTrim() {
            return get("models/item/netherite_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetAmethystTrim() {
            return get("models/item/netherite_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetCopperTrim() {
            return get("models/item/netherite_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetDiamondTrim() {
            return get("models/item/netherite_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetEmeraldTrim() {
            return get("models/item/netherite_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetGoldTrim() {
            return get("models/item/netherite_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetIronTrim() {
            return get("models/item/netherite_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetLapisTrim() {
            return get("models/item/netherite_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetNetheriteDarkerTrim() {
            return get("models/item/netherite_helmet_netherite_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetQuartzTrim() {
            return get("models/item/netherite_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmetRedstoneTrim() {
            return get("models/item/netherite_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsAmethystTrim() {
            return get("models/item/netherite_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsCopperTrim() {
            return get("models/item/netherite_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsDiamondTrim() {
            return get("models/item/netherite_leggings_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsEmeraldTrim() {
            return get("models/item/netherite_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsGoldTrim() {
            return get("models/item/netherite_leggings_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsIronTrim() {
            return get("models/item/netherite_leggings_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsLapisTrim() {
            return get("models/item/netherite_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsNetheriteDarkerTrim() {
            return get("models/item/netherite_leggings_netherite_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsQuartzTrim() {
            return get("models/item/netherite_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggingsRedstoneTrim() {
            return get("models/item/netherite_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteUpgradeSmithingTemplate() {
            return get("models/item/netherite_upgrade_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkPetals() {
            return get("models/item/pink_petals.json");
        }

        @Override
        public @Nullable Resource<Model> itemPotteryShardArcher() {
            return get("models/item/archer_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemPotteryShardArmsUp() {
            return get("models/item/arms_up_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemPotteryShardPrize() {
            return get("models/item/prize_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemPotteryShardSkull() {
            return get("models/item/skull_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemRibArmorTrimSmithingTemplate() {
            return get("models/item/rib_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemSentryArmorTrimSmithingTemplate() {
            return get("models/item/sentry_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemSnifferSpawnEgg() {
            return get("models/item/sniffer_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSnoutArmorTrimSmithingTemplate() {
            return get("models/item/snout_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpireArmorTrimSmithingTemplate() {
            return get("models/item/spire_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedCherryLog() {
            return get("models/item/stripped_cherry_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedCherryWood() {
            return get("models/item/stripped_cherry_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemSuspiciousSand() {
            return get("models/item/suspicious_sand.json");
        }

        @Override
        public @Nullable Resource<Model> itemTideArmorTrimSmithingTemplate() {
            return get("models/item/tide_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemTorchflower() {
            return get("models/item/torchflower.json");
        }

        @Override
        public @Nullable Resource<Model> itemTorchflowerSeeds() {
            return get("models/item/torchflower_seeds.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetAmethystTrim() {
            return get("models/item/turtle_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetCopperTrim() {
            return get("models/item/turtle_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetDiamondTrim() {
            return get("models/item/turtle_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetEmeraldTrim() {
            return get("models/item/turtle_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetGoldTrim() {
            return get("models/item/turtle_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetIronTrim() {
            return get("models/item/turtle_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetLapisTrim() {
            return get("models/item/turtle_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetNetheriteTrim() {
            return get("models/item/turtle_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetQuartzTrim() {
            return get("models/item/turtle_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmetRedstoneTrim() {
            return get("models/item/turtle_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> itemVexArmorTrimSmithingTemplate() {
            return get("models/item/vex_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemWardArmorTrimSmithingTemplate() {
            return get("models/item/ward_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemWildArmorTrimSmithingTemplate() {
            return get("models/item/wild_armor_trim_smithing_template.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1193PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag smeltsToGlass() {
            return Feature.Tag.of("minecraft", "smelts_to_glass");
        }

    }

    static class ItemTagsImpl extends Minecraft1193PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag axes() {
            return Feature.Tag.of("minecraft", "axes");
        }

        @Override
        public @NotNull Feature.Tag hoes() {
            return Feature.Tag.of("minecraft", "hoes");
        }

        @Override
        public @NotNull Feature.Tag pickaxes() {
            return Feature.Tag.of("minecraft", "pickaxes");
        }

        @Override
        public @NotNull Feature.Tag shovels() {
            return Feature.Tag.of("minecraft", "shovels");
        }

        @Override
        public @NotNull Feature.Tag smeltsToGlass() {
            return Feature.Tag.of("minecraft", "smelts_to_glass");
        }

        @Override
        public @NotNull Feature.Tag swords() {
            return Feature.Tag.of("minecraft", "swords");
        }

        @Override
        public @NotNull Feature.Tag tools() {
            return Feature.Tag.of("minecraft", "tools");
        }

    }

    static class EntityTagsImpl extends Minecraft1190PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag dismountsUnderwater() {
            return Feature.Tag.of("minecraft", "dismounts_underwater");
        }

        @Override
        public @NotNull Feature.Tag fallDamageImmune() {
            return Feature.Tag.of("minecraft", "fall_damage_immune");
        }

    }

    static class BiomeTagsImpl extends Minecraft1190PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag increasedFireBurnout() {
            return Feature.Tag.of("minecraft", "increased_fire_burnout");
        }

        @Override
        public @NotNull Feature.Tag snowGolemMelts() {
            return Feature.Tag.of("minecraft", "snow_golem_melts");
        }

        @Override
        public @NotNull Feature.Tag spawnsGoldRabbits() {
            return Feature.Tag.of("minecraft", "spawns_gold_rabbits");
        }

        @Override
        public @NotNull Feature.Tag spawnsSnowFoxes() {
            return Feature.Tag.of("minecraft", "spawns_snow_foxes");
        }

        @Override
        public @NotNull Feature.Tag spawnsWhiteRabbits() {
            return Feature.Tag.of("minecraft", "spawns_white_rabbits");
        }

    }

}
