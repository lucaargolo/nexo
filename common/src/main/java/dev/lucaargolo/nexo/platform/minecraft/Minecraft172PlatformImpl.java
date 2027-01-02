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
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftColors;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft172PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft172Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft142Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft161Platform.Languages languages;
    private @Nullable Minecraft100Platform.BlockTags blockTags;
    private @Nullable Minecraft100Platform.ItemTags itemTags;
    private @Nullable Minecraft100Platform.FluidTags fluidTags;
    private @Nullable Minecraft100Platform.EntityTags entityTags;
    private @Nullable Minecraft100Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft100Platform.BlockShapes blockShapes;
    private @Nullable Minecraft142Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft100Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft100Platform.FluidSounds fluidSounds;
    private @Nullable SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft142Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft100Platform.RenderLayers renderLayers;
    private @Nullable Minecraft142Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Colors colors;

    public Minecraft172PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.7.2";
    }

    @Override
    public int dataVersion() {
        return 0;
    }

    @Override
    public int assetVersion() {
        return 1;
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
    public @NotNull Minecraft100Platform.Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new Minecraft100PlatformImpl.FluidsImpl(this.nexo);
        }
        return this.fluids;
    }

    @Override
    public @NotNull Minecraft131Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft131PlatformImpl.ItemCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft142Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft142PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft100PlatformImpl.PropertiesImpl(this.nexo);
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
    public @NotNull Minecraft110Platform.Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new Minecraft110PlatformImpl.FontsImpl(this.nexo);
        }
        return this.fonts;
    }

    @Override
    public @NotNull Minecraft161Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft161PlatformImpl.LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockTags blockTags() {
        if (this.blockTags == null) {
            this.blockTags = new Minecraft100PlatformImpl.BlockTagsImpl();
        }
        return this.blockTags;
    }

    @Override
    public @NotNull Minecraft100Platform.ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new Minecraft100PlatformImpl.ItemTagsImpl();
        }
        return this.itemTags;
    }

    @Override
    public @NotNull Minecraft100Platform.FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new Minecraft100PlatformImpl.FluidTagsImpl();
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
    public @NotNull Minecraft100Platform.BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new Minecraft100PlatformImpl.BlockShapesImpl(this.nexo);
        }
        return this.blockShapes;
    }

    @Override
    public @NotNull Minecraft142Platform.BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new Minecraft142PlatformImpl.BlockSoundsImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new Minecraft100PlatformImpl.BlockMobilitiesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.FluidSounds fluidSounds() {
        if (this.fluidSounds == null) {
            this.fluidSounds = new Minecraft100PlatformImpl.FluidSoundsImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft100PlatformImpl.BiomeColorsImpl(this.nexo);
        }
        return this.biomeColors;
    }

    @Override
    public @NotNull BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new BiomeSoundsImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft100PlatformImpl.RenderLayersImpl(this.nexo);
        }
        return this.renderLayers;
    }

    @Override
    public @NotNull Minecraft142Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft142PlatformImpl.ModelTransformsImpl(this.nexo);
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
    public @NotNull Colors colors() {
        if (this.colors == null) {
            this.colors = new ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(389, Minecraft172PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(555, Minecraft172PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(92, Minecraft172PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(447, Minecraft172PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(58, Minecraft172PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(365, Minecraft172PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(47, Minecraft172PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(89, Minecraft172PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(7, Minecraft142PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(45, Minecraft172PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(7, Minecraft172PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft161PlatformImpl.applyBlocksMap(map);
        removeAll(map,
                "birch_wood_stairs", "block_coal", "block_diamond", "block_emerald", "block_gold", "block_iron", "block_lapis", "block_of_coal",
                "block_of_diamond", "block_of_emerald", "block_of_gold", "block_of_iron", "block_of_redstone", "block_redstone", "brick", "button",
                "chest_trap", "clay_hardened", "cobble_wall", "crops", "daylight_sensor", "door_iron", "door_wood", "enchantment_table",
                "fence_iron", "flower", "hay_bale", "hellrock", "hellsand", "jack_olantern", "jungle_wood_stairs", "lapis_lazuli_block",
                "lapis_lazuli_ore", "lightgem", "litpumpkin", "monster_spawner", "moss_stone", "mushroom", "music_block", "mycel",
                "nether_fence", "nether_stalk", "netherquartz", "not_gate", "oak_wood_stairs", "ore_coal", "ore_diamond", "ore_emerald",
                "ore_gold", "ore_iron", "ore_lapis", "ore_redstone", "piston_base", "piston_sticky_base", "planks", "pressure_plate",
                "redstone_dust", "redstone_light", "rose", "sand_stone", "sign", "spruce_wood_stairs", "stairs_brick", "stairs_nether_brick",
                "stairs_quartz", "stairs_sand_stone", "stairs_stone", "stairs_stone_brick_smooth", "stairs_wood", "stairs_wood_birch", "stairs_wood_jungle", "stairs_wood_spruce",
                "stone_moss", "stonebricksmooth", "thin_glass", "trip_wire", "trip_wire_source", "vines", "weighted_plate_heavy", "weighted_plate_light",
                "weighted_pressure_plate_heavy", "weighted_pressure_plate_light", "white_stone", "wood", "wooden_planks", "workbench"
        );
        putSame(map,
                "acacia_leaves", "acacia_log", "acacia_planks", "acacia_sapling", "acacia_slab", "acacia_stairs", "acacia_wood", "allium",
                "azure_bluet", "birch_wood", "black_stained_glass", "black_stained_glass_pane", "blue_orchid", "blue_stained_glass", "blue_stained_glass_pane", "brewing_stand",
                "brown_stained_glass", "brown_stained_glass_pane", "chipped_anvil", "chiseled_quartz_block", "comparator", "creeper_head", "cyan_stained_glass", "cyan_stained_glass_pane",
                "damaged_anvil", "dark_oak_leaves", "dark_oak_log", "dark_oak_planks", "dark_oak_sapling", "dark_oak_slab", "dark_oak_stairs", "dark_oak_wood",
                "end_portal_frame", "gray_stained_glass", "gray_stained_glass_pane", "green_stained_glass", "green_stained_glass_pane", "infested_chiseled_stone_bricks", "infested_cracked_stone_bricks", "infested_mossy_stone_bricks",
                "jungle_wood", "large_fern", "light_blue_stained_glass", "light_blue_stained_glass_pane", "light_gray_stained_glass", "light_gray_stained_glass_pane", "lilac", "lime_stained_glass",
                "lime_stained_glass_pane", "magenta_stained_glass", "magenta_stained_glass_pane", "melon_stem", "mushroom_stem", "oak_wall_sign", "oak_wood", "orange_stained_glass",
                "orange_stained_glass_pane", "orange_tulip", "oxeye_daisy", "packed_ice", "peony", "pink_stained_glass", "pink_stained_glass_pane", "pink_tulip",
                "player_head", "podzol", "potted_acacia_sapling", "potted_birch_sapling", "potted_brown_mushroom", "potted_cactus", "potted_dandelion", "potted_dark_oak_sapling",
                "potted_dead_bush", "potted_fern", "potted_jungle_sapling", "potted_oak_sapling", "potted_poppy", "potted_red_mushroom", "potted_spruce_sapling", "pumpkin_stem",
                "purple_stained_glass", "purple_stained_glass_pane", "quartz_pillar", "red_sand", "red_stained_glass", "red_stained_glass_pane", "red_tulip", "redstone_wall_torch",
                "repeater", "rose_bush", "skeleton_skull", "slime_block", "smooth_quartz", "smooth_sandstone", "smooth_stone", "spruce_wood",
                "sunflower", "tall_grass", "wall_torch", "water_cauldron"
        );
        putSame(map, "white_stained_glass", "white_stained_glass_pane", "white_tulip", "wither_skeleton_skull", "yellow_stained_glass", "yellow_stained_glass_pane", "zombie_head");
        map.put("brick_block", "bricks");
        map.put("double_stone_slab", "smooth_stone_slab");
        map.put("double_wooden_slab", "oak_slab");
        map.put("flowing_lava", "lava");
        map.put("flowing_water", "water");
        map.put("large_flowers", "sunflower");
        map.put("leaves2", "acacia_leaves");
        map.put("lit_furnace", "furnace");
        map.put("lit_pumpkin", "jack_o_lantern");
        map.put("lit_redstone_lamp", "redstone_lamp");
        map.put("lit_redstone_ore", "redstone_ore");
        map.put("log2", "acacia_log");
        map.put("melon_block", "melon");
        map.put("noteblock", "note_block");
        map.put("piston_extension", "moving_piston");
        map.put("powered_comparator", "comparator");
        map.put("powered_repeater", "repeater");
        map.put("quartz_ore", "nether_quartz_ore");
        map.put("red_flower", "poppy");
        map.put("skull", "skeleton_skull");
        map.put("slime", "slime_block");
        map.put("stained_glass", "white_stained_glass");
        map.put("stained_glass_pane", "white_stained_glass_pane");
        map.put("standing_sign", "oak_sign");
        map.put("stonebrick", "stone_bricks");
        map.put("unlit_redstone_torch", "redstone_wall_torch");
        map.put("unpowered_comparator", "comparator");
        map.put("unpowered_repeater", "repeater");
        map.put("wall_sign", "oak_wall_sign");
        map.put("wood_planks", "oak_planks");
        map.put("wooden_button", "oak_button");
        map.put("wooden_pressure_plate", "oak_pressure_plate");
        map.put("yellow_flower", "dandelion");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft161PlatformImpl.applyItemsMap(map);
        removeAll(map,
                "apple_gold", "beef_cooked", "beef_raw", "birch_wood_stairs", "block_coal", "block_diamond", "block_emerald", "block_gold",
                "block_iron", "block_lapis", "block_of_coal", "block_of_diamond", "block_of_emerald", "block_of_gold", "block_of_iron", "block_of_redstone",
                "block_redstone", "book_and_quill", "boots_chain", "boots_cloth", "boots_diamond", "boots_gold", "boots_iron", "bottle_o_enchanting",
                "bucket_lava", "bucket_water", "button", "carrot_golden", "carrot_on_astick", "carrots", "chain_boots", "chain_chestplate",
                "chain_helmet", "chain_leggings", "chest_trap", "chestplate_chain", "chestplate_cloth", "chestplate_diamond", "chestplate_gold", "chestplate_iron",
                "chicken_cooked", "chicken_raw", "clay_hardened", "cobble_wall", "daylight_sensor", "diode", "door_iron", "door_wood",
                "empty_map", "enchantment_table", "exp_bottle", "eye_of_ender", "fence_iron", "fireball", "fireworks_charge", "fish_cooked",
                "fish_raw", "flower", "frame", "glistering_melon", "gold_horse_armor", "hatchet_diamond", "hatchet_gold", "hatchet_iron",
                "hatchet_stone", "hatchet_wood", "hay_bale", "hellrock", "hellsand", "helmet_chain", "helmet_cloth", "helmet_diamond",
                "helmet_gold", "helmet_iron", "hoe_diamond", "hoe_gold", "hoe_iron", "hoe_stone", "hoe_wood", "horsearmordiamond",
                "horsearmorgold", "horsearmormetal", "ingot_gold", "ingot_iron", "jack_olantern", "jungle_wood_stairs", "lapis_lazuli_block", "lapis_lazuli_ore",
                "leash", "leather_cap", "leather_pants", "leather_tunic", "leggings_chain", "leggings_cloth", "leggings_diamond", "leggings_gold",
                "leggings_iron", "lightgem", "litpumpkin", "milk"
        );
        removeAll(map,
                "minecart_chest", "minecart_furnace", "minecart_hopper", "minecart_tnt", "minecart_with_chest", "minecart_with_furnace", "minecart_with_hopper", "minecart_with_tnt",
                "monster_spawner", "moss_stone", "mushroom", "music_block", "mycel", "nether_fence", "nether_quartz", "nether_stalk_seeds",
                "netherquartz", "not_gate", "oak_wood_stairs", "ore_coal", "ore_diamond", "ore_emerald", "ore_gold", "ore_iron",
                "ore_lapis", "ore_redstone", "pickaxe_diamond", "pickaxe_gold", "pickaxe_iron", "pickaxe_stone", "pickaxe_wood", "piston_base",
                "piston_sticky_base", "porkchop_cooked", "porkchop_raw", "potato_baked", "potato_poisonous", "pressure_plate", "raw_beef", "raw_chicken",
                "raw_fish", "raw_porkchop", "redstone_comparator", "redstone_light", "redstone_repeater", "rose", "sand_stone", "seeds",
                "seeds_melon", "seeds_pumpkin", "shovel_diamond", "shovel_gold", "shovel_iron", "shovel_stone", "shovel_wood", "slimeball",
                "spruce_wood_stairs", "stairs_brick", "stairs_nether_brick", "stairs_quartz", "stairs_sand_stone", "stairs_stone", "stairs_stone_brick_smooth", "stairs_wood",
                "stairs_wood_birch", "stairs_wood_jungle", "stairs_wood_spruce", "steak", "stone_moss", "stonebricksmooth", "sugar_canes", "sulphur",
                "sword_diamond", "sword_gold", "sword_iron", "sword_stone", "sword_wood", "thin_glass", "trip_wire_source", "vines",
                "weighted_plate_heavy", "weighted_plate_light", "weighted_pressure_plate_heavy", "weighted_pressure_plate_light", "white_stone", "wood", "wooden_planks", "workbench",
                "writing_book", "yellow_dust"
        );
        putSame(map,
                "acacia_leaves", "acacia_log", "acacia_planks", "acacia_sapling", "acacia_slab", "acacia_stairs", "allium", "azure_bluet",
                "black_stained_glass", "black_stained_glass_pane", "blue_orchid", "blue_stained_glass", "blue_stained_glass_pane", "brown_stained_glass", "brown_stained_glass_pane", "chipped_anvil",
                "chiseled_quartz_block", "command_block_minecart", "cooked_salmon", "cyan_stained_glass", "cyan_stained_glass_pane", "damaged_anvil", "dark_oak_leaves", "dark_oak_log",
                "dark_oak_planks", "dark_oak_sapling", "dark_oak_slab", "dark_oak_stairs", "enchanted_golden_apple", "end_portal_frame", "ender_dragon_spawn_egg", "gray_stained_glass",
                "gray_stained_glass_pane", "green_stained_glass", "green_stained_glass_pane", "infested_chiseled_stone_bricks", "infested_cracked_stone_bricks", "infested_mossy_stone_bricks", "iron_golem_spawn_egg", "large_fern",
                "light_blue_stained_glass", "light_blue_stained_glass_pane", "light_gray_stained_glass", "light_gray_stained_glass_pane", "lilac", "lime_stained_glass", "lime_stained_glass_pane", "magenta_stained_glass",
                "magenta_stained_glass_pane", "orange_stained_glass", "orange_stained_glass_pane", "orange_tulip", "oxeye_daisy", "packed_ice", "peony", "pink_stained_glass",
                "pink_stained_glass_pane", "pink_tulip", "podzol", "pufferfish", "purple_stained_glass", "purple_stained_glass_pane", "quartz_pillar", "red_sand",
                "red_stained_glass", "red_stained_glass_pane", "red_tulip", "rose_bush", "salmon", "snow_golem_spawn_egg", "sunflower", "tall_grass",
                "tropical_fish", "white_stained_glass", "white_stained_glass_pane", "white_tulip", "wither_spawn_egg", "yellow_stained_glass", "yellow_stained_glass_pane"
        );
        map.put("brick_block", "bricks");
        map.put("double_plant", "sunflower");
        map.put("firework_charge", "firework_star");
        map.put("fish", "cod");
        map.put("leaves2", "acacia_leaves");
        map.put("lit_pumpkin", "jack_o_lantern");
        map.put("log2", "acacia_log");
        map.put("melon_block", "melon");
        map.put("noteblock", "note_block");
        map.put("quartz_ore", "nether_quartz_ore");
        map.put("record_11", "music_disc_11");
        map.put("record_13", "music_disc_13");
        map.put("record_blocks", "music_disc_blocks");
        map.put("record_cat", "music_disc_cat");
        map.put("record_chirp", "music_disc_chirp");
        map.put("record_far", "music_disc_far");
        map.put("record_mall", "music_disc_mall");
        map.put("record_mellohi", "music_disc_mellohi");
        map.put("record_stal", "music_disc_stal");
        map.put("record_strad", "music_disc_strad");
        map.put("record_wait", "music_disc_wait");
        map.put("record_ward", "music_disc_ward");
        map.put("red_flower", "poppy");
        map.put("spawn_egg", "wither_spawn_egg");
        map.put("stained_glass", "white_stained_glass");
        map.put("stained_glass_pane", "white_stained_glass_pane");
        map.put("stonebrick", "stone_bricks");
        map.put("wooden_button", "oak_button");
        map.put("wooden_pressure_plate", "oak_pressure_plate");
        map.put("yellow_flower", "dandelion");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft161PlatformImpl.applyEntitiesMap(map);
        removeAll(map,
                "chest_minecart", "ender_crystal", "entity_horse", "experience_orb", "eye_of_ender_signal", "falling_sand", "firework_rocket", "fireworks_rocket_entity",
                "furnace_minecart", "hopper_minecart", "lava_slime", "leash_knot", "minecart_chest", "minecart_furnace", "minecart_hopper", "minecart_rideable",
                "minecart_spawner", "minecart_tnt", "mushroom_cow", "ozelot", "painting", "pig_zombie", "primed_tnt", "snow_man",
                "spawner_minecart", "thrown_enderpearl", "thrown_exp_bottle", "thrown_potion", "tnt_minecart", "villager_golem", "wither_boss", "xporb"
        );
        putSame(map, "fishing_bobber");
        map.put("Arrow", "arrow");
        map.put("Bat", "bat");
        map.put("Blaze", "blaze");
        map.put("Boat", "boat");
        map.put("CaveSpider", "cave_spider");
        map.put("Chicken", "chicken");
        map.put("Cow", "cow");
        map.put("Creeper", "creeper");
        map.put("EnderCrystal", "end_crystal");
        map.put("EnderDragon", "ender_dragon");
        map.put("Enderman", "enderman");
        map.put("EntityHorse", "horse");
        map.put("EyeOfEnderSignal", "eye_of_ender");
        map.put("FallingSand", "falling_block");
        map.put("Fireball", "fireball");
        map.put("Fishing Float", "fishing_bobber");
        map.put("Ghast", "ghast");
        map.put("Giant", "giant");
        map.put("Item", "item");
        map.put("ItemFrame", "item_frame");
        map.put("LavaSlime", "magma_cube");
        map.put("MinecartRideable", "minecart");
        map.put("MushroomCow", "mooshroom");
        map.put("Ozelot", "ocelot");
        map.put("Pig", "pig");
        map.put("PigZombie", "zombified_piglin");
        map.put("PrimedTnt", "tnt");
        map.put("Sheep", "sheep");
        map.put("Silverfish", "silverfish");
        map.put("Skeleton", "skeleton");
        map.put("Slime", "slime");
        map.put("SmallFireball", "small_fireball");
        map.put("SnowMan", "snow_golem");
        map.put("Snowball", "snowball");
        map.put("Spider", "spider");
        map.put("Squid", "squid");
        map.put("ThrownEnderpearl", "ender_pearl");
        map.put("ThrownExpBottle", "experience_bottle");
        map.put("ThrownPotion", "potion");
        map.put("Villager", "villager");
        map.put("VillagerGolem", "iron_golem");
        map.put("Witch", "witch");
        map.put("WitherBoss", "wither");
        map.put("WitherSkull", "wither_skull");
        map.put("Wolf", "wolf");
        map.put("Zombie", "zombie");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft161PlatformImpl.applySoundsMap(map);
        removeAll(map, "damage.fallbig", "damage.fallsmall", "damage.hit", "liquid.splash", "liquid.swim", "random.fuse", "random.glass");
        putSame(map,
                "block.glass.break", "block.ladder.step", "block.note_block.basedrum", "block.note_block.bass", "block.note_block.harp", "block.note_block.hat", "block.note_block.pling", "block.note_block.snare",
                "block.portal.travel", "entity.bat.loop", "entity.cat.hiss", "entity.firework_rocket.blast", "entity.firework_rocket.blast_far", "entity.firework_rocket.large_blast", "entity.firework_rocket.large_blast_far", "entity.firework_rocket.twinkle",
                "entity.firework_rocket.twinkle_far", "entity.generic.death", "entity.ghast.scream", "entity.hostile.big_fall", "entity.hostile.death", "entity.hostile.hurt", "entity.hostile.small_fall", "entity.hostile.splash",
                "entity.hostile.swim", "entity.magma_cube.jump", "entity.player.big_fall", "entity.player.death", "entity.player.hurt", "entity.player.small_fall", "entity.player.splash", "entity.player.swim",
                "entity.slime.attack", "entity.tnt.primed", "entity.wolf.howl", "music.creative", "music.credits", "music.dragon", "music.end", "music.game",
                "music.menu", "music_disc.11", "music_disc.13", "music_disc.blocks", "music_disc.cat", "music_disc.chirp", "music_disc.far", "music_disc.mall",
                "music_disc.mellohi", "music_disc.stal", "music_disc.strad", "music_disc.wait", "music_disc.ward", "ui.button.click"
        );
        map.put("creeper.primed", "entity.creeper.primed");
        map.put("dig.glass", "block.glass.break");
        map.put("fireworks.blast", "entity.firework_rocket.blast");
        map.put("fireworks.blast_far", "entity.firework_rocket.blast_far");
        map.put("fireworks.largeBlast", "entity.firework_rocket.large_blast");
        map.put("fireworks.largeBlast_far", "entity.firework_rocket.large_blast_far");
        map.put("fireworks.twinkle", "entity.firework_rocket.twinkle");
        map.put("fireworks.twinkle_far", "entity.firework_rocket.twinkle_far");
        map.put("game.hostile.die", "entity.hostile.death");
        map.put("game.hostile.hurt", "entity.hostile.hurt");
        map.put("game.hostile.hurt.fall.big", "entity.hostile.big_fall");
        map.put("game.hostile.hurt.fall.small", "entity.hostile.small_fall");
        map.put("game.hostile.swim", "entity.hostile.swim");
        map.put("game.hostile.swim.splash", "entity.hostile.splash");
        map.put("game.neutral.die", "entity.generic.death");
        map.put("game.neutral.hurt", "entity.generic.hurt");
        map.put("game.neutral.hurt.fall.big", "entity.generic.big_fall");
        map.put("game.neutral.hurt.fall.small", "entity.generic.small_fall");
        map.put("game.neutral.swim", "entity.generic.swim");
        map.put("game.neutral.swim.splash", "entity.generic.splash");
        map.put("game.player.die", "entity.player.death");
        map.put("game.player.hurt", "entity.player.hurt");
        map.put("game.player.hurt.fall.big", "entity.player.big_fall");
        map.put("game.player.hurt.fall.small", "entity.player.small_fall");
        map.put("game.player.swim", "entity.player.swim");
        map.put("game.player.swim.splash", "entity.player.splash");
        map.put("game.potion.smash", "entity.splash_potion.break");
        map.put("game.tnt.primed", "entity.tnt.primed");
        map.put("gui.button.press", "ui.button.click");
        map.put("mob.bat.loop", "entity.bat.loop");
        map.put("mob.cat.hiss", "entity.cat.hiss");
        map.put("mob.ghast.affectionate_scream", "entity.ghast.scream");
        map.put("mob.magmacube.jump", "entity.magma_cube.jump");
        map.put("mob.slime.attack", "entity.slime.attack");
        map.put("mob.wolf.howl", "entity.wolf.howl");
        map.put("music.game.creative", "music.creative");
        map.put("music.game.end", "music.end");
        map.put("music.game.end.credits", "music.credits");
        map.put("music.game.end.dragon", "music.dragon");
        map.put("note.bass", "block.note_block.bass");
        map.put("note.bassattack", "block.note_block.bass");
        map.put("note.bd", "block.note_block.basedrum");
        map.put("note.harp", "block.note_block.harp");
        map.put("note.hat", "block.note_block.hat");
        map.put("note.pling", "block.note_block.pling");
        map.put("note.snare", "block.note_block.snare");
        map.put("portal.travel", "block.portal.travel");
        map.put("records.11", "music_disc.11");
        map.put("records.13", "music_disc.13");
        map.put("records.blocks", "music_disc.blocks");
        map.put("records.cat", "music_disc.cat");
        map.put("records.chirp", "music_disc.chirp");
        map.put("records.far", "music_disc.far");
        map.put("records.mall", "music_disc.mall");
        map.put("records.mellohi", "music_disc.mellohi");
        map.put("records.stal", "music_disc.stal");
        map.put("records.strad", "music_disc.strad");
        map.put("records.wait", "music_disc.wait");
        map.put("records.ward", "music_disc.ward");
        map.put("step.ladder", "block.ladder.step");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft146PlatformImpl.applyParticlesMap(map);
        putSame(map, "block", "fishing", "item");
        map.put("blockcrack_", "block");
        map.put("blockdust_", "block");
        map.put("iconcrack_", "item");
        map.put("wake", "fishing");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft161PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/acacia_leaves", "blocks/acacia_log", "blocks/acacia_planks", "blocks/acacia_sapling", "blocks/acacia_slab", "blocks/acacia_stairs", "blocks/acacia_wood", "blocks/allium",
                "blocks/azure_bluet", "blocks/birch_wood", "blocks/black_stained_glass", "blocks/black_stained_glass_pane", "blocks/blue_orchid", "blocks/blue_stained_glass", "blocks/blue_stained_glass_pane", "blocks/brewing_stand",
                "blocks/brown_stained_glass", "blocks/brown_stained_glass_pane", "blocks/chipped_anvil", "blocks/chiseled_quartz_block", "blocks/comparator", "blocks/creeper_head", "blocks/cyan_stained_glass", "blocks/cyan_stained_glass_pane",
                "blocks/damaged_anvil", "blocks/dark_oak_leaves", "blocks/dark_oak_log", "blocks/dark_oak_planks", "blocks/dark_oak_sapling", "blocks/dark_oak_slab", "blocks/dark_oak_stairs", "blocks/dark_oak_wood",
                "blocks/gray_stained_glass", "blocks/gray_stained_glass_pane", "blocks/green_stained_glass", "blocks/green_stained_glass_pane", "blocks/infested_chiseled_stone_bricks", "blocks/infested_cracked_stone_bricks", "blocks/infested_mossy_stone_bricks", "blocks/jungle_wood",
                "blocks/large_fern", "blocks/light_blue_stained_glass", "blocks/light_blue_stained_glass_pane", "blocks/light_gray_stained_glass", "blocks/light_gray_stained_glass_pane", "blocks/lilac", "blocks/lime_stained_glass", "blocks/lime_stained_glass_pane",
                "blocks/magenta_stained_glass", "blocks/magenta_stained_glass_pane", "blocks/melon_stem", "blocks/mushroom_stem", "blocks/oak_wood", "blocks/orange_stained_glass", "blocks/orange_stained_glass_pane", "blocks/orange_tulip",
                "blocks/oxeye_daisy", "blocks/packed_ice", "blocks/peony", "blocks/pink_stained_glass", "blocks/pink_stained_glass_pane", "blocks/pink_tulip", "blocks/player_head", "blocks/podzol",
                "blocks/potted_acacia_sapling", "blocks/potted_birch_sapling", "blocks/potted_brown_mushroom", "blocks/potted_cactus", "blocks/potted_dandelion", "blocks/potted_dark_oak_sapling", "blocks/potted_dead_bush", "blocks/potted_fern",
                "blocks/potted_jungle_sapling", "blocks/potted_oak_sapling", "blocks/potted_poppy", "blocks/potted_red_mushroom", "blocks/potted_spruce_sapling", "blocks/pumpkin_stem", "blocks/purple_stained_glass", "blocks/purple_stained_glass_pane",
                "blocks/quartz_pillar", "blocks/red_sand", "blocks/red_stained_glass", "blocks/red_stained_glass_pane", "blocks/red_tulip", "blocks/repeater", "blocks/rose_bush", "blocks/skeleton_skull",
                "blocks/slime_block", "blocks/smooth_quartz", "blocks/smooth_sandstone", "blocks/smooth_stone", "blocks/spruce_wood", "blocks/sunflower", "blocks/tall_grass", "blocks/water_cauldron",
                "blocks/white_stained_glass", "blocks/white_stained_glass_pane", "blocks/white_tulip", "blocks/wither_skeleton_skull"
        );
        putSame(map, "blocks/yellow_stained_glass", "blocks/yellow_stained_glass_pane", "blocks/zombie_head", "gameplay/fishing", "gameplay/fishing/fish", "gameplay/fishing/junk", "gameplay/fishing/treasure");
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft121PlatformImpl.applyBiomesMap(map);
        removeAll(map,
                "extreme_hills", "extreme_hills_edge", "forest_hills", "hell", "ice_mountains", "ice_plains", "mushroom_island", "mushroom_island_shore",
                "sky", "swampland"
        );
        putSame(map,
                "badlands", "birch_forest", "dark_forest", "deep_ocean", "old_growth_pine_taiga", "savanna", "savanna_plateau", "snowy_beach",
                "snowy_taiga", "sparse_jungle", "stony_shore", "windswept_forest", "wooded_badlands"
        );
        map.put("badlands_plateau", "badlands");
        map.put("birch_forest_hills", "birch_forest");
        map.put("giant_tree_taiga", "old_growth_pine_taiga");
        map.put("giant_tree_taiga_hills", "old_growth_pine_taiga");
        map.put("jungle_edge", "sparse_jungle");
        map.put("mountain_edge", "windswept_hills");
        map.put("mountains", "windswept_hills");
        map.put("mushroom_field_shore", "mushroom_fields");
        map.put("snowy_mountains", "snowy_plains");
        map.put("snowy_taiga_hills", "snowy_taiga");
        map.put("snowy_tundra", "snowy_plains");
        map.put("stone_shore", "stony_shore");
        map.put("wooded_badlands_plateau", "wooded_badlands");
        map.put("wooded_hills", "forest");
        map.put("wooded_mountains", "windswept_forest");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyDecorationsMap(map);
        putSame(map,
                "birch_tall", "brown_mushroom_nether", "brown_mushroom_normal", "brown_mushroom_old_growth", "brown_mushroom_swamp", "brown_mushroom_taiga", "dark_forest_vegetation", "desert_well",
                "disk_clay", "disk_gravel", "disk_sand", "end_spike", "flower_default", "flower_flower_forest", "flower_forest_flowers", "flower_plains",
                "flower_swamp", "flower_warm", "forest_flowers", "forest_rock", "glowstone", "glowstone_extra", "ice_patch", "ice_spike",
                "lake_lava_surface", "lake_lava_underground", "monster_room", "mushroom_island_vegetation", "ore_dirt", "ore_emerald", "ore_gravel", "ore_infested",
                "ore_quartz_nether", "patch_cactus_decorated", "patch_cactus_desert", "patch_dead_bush", "patch_dead_bush_2", "patch_dead_bush_badlands", "patch_fire", "patch_grass_badlands",
                "patch_grass_forest", "patch_grass_jungle", "patch_grass_normal", "patch_grass_plain", "patch_grass_savanna", "patch_grass_taiga", "patch_grass_taiga_2", "patch_large_fern",
                "patch_melon", "patch_pumpkin", "patch_sugar_cane", "patch_sugar_cane_badlands", "patch_sugar_cane_desert", "patch_sugar_cane_swamp", "patch_sunflower", "patch_tall_grass",
                "patch_tall_grass_2", "patch_waterlily", "red_mushroom_nether", "red_mushroom_normal", "red_mushroom_old_growth", "red_mushroom_swamp", "red_mushroom_taiga", "spring_closed",
                "spring_lava", "spring_open", "spring_water", "trees_badlands", "trees_birch", "trees_flower_forest", "trees_jungle", "trees_old_growth_pine_taiga",
                "trees_old_growth_spruce_taiga", "trees_plains", "trees_savanna", "trees_snowy", "trees_sparse_jungle", "trees_swamp", "trees_taiga", "vines"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft164PlatformImpl.applyCommandsMap(map);
        putSame(map, "setblock", "setworldspawn", "summon", "tellraw");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        map.put("generic.attack_damage", "generic/attack_damage");
        map.put("generic.follow_range", "generic/follow_range");
        map.put("generic.knockback_resistance", "generic/knockback_resistance");
        map.put("generic.max_health", "generic/max_health");
        map.put("generic.movement_speed", "generic/movement_speed");
        map.put("horse.jump_strength", "generic/jump_strength");
        map.put("zombie.spawn_reinforcements", "zombie/spawn_reinforcements");
    }

    static class BlocksImpl extends Minecraft161PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaLeaves() {
            return get("acacia_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaLog() {
            return get("acacia_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaPlanks() {
            return get("acacia_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaSapling() {
            return get("acacia_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaSlab() {
            return get("acacia_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaStairs() {
            return get("acacia_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaWood() {
            return get("acacia_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> allium() {
            return get("allium");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> azureBluet() {
            return get("azure_bluet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchWood() {
            return get("birch_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackStainedGlass() {
            return get("black_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackStainedGlassPane() {
            return get("black_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueOrchid() {
            return get("blue_orchid");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueStainedGlass() {
            return get("blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueStainedGlassPane() {
            return get("blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brewingStand() {
            return get("brewing_stand");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownStainedGlass() {
            return get("brown_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownStainedGlassPane() {
            return get("brown_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chippedAnvil() {
            return get("chipped_anvil");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledQuartzBlock() {
            return get("chiseled_quartz_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> comparator() {
            return get("comparator");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> creeperHead() {
            return get("creeper_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanStainedGlass() {
            return get("cyan_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanStainedGlassPane() {
            return get("cyan_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> damagedAnvil() {
            return get("damaged_anvil");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakLeaves() {
            return get("dark_oak_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakLog() {
            return get("dark_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakPlanks() {
            return get("dark_oak_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakSapling() {
            return get("dark_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakSlab() {
            return get("dark_oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakStairs() {
            return get("dark_oak_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakWood() {
            return get("dark_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endPortalFrame() {
            return get("end_portal_frame");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayStainedGlass() {
            return get("gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayStainedGlassPane() {
            return get("gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenStainedGlass() {
            return get("green_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenStainedGlassPane() {
            return get("green_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> infestedChiseledStoneBricks() {
            return get("infested_chiseled_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> infestedCrackedStoneBricks() {
            return get("infested_cracked_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> infestedMossyStoneBricks() {
            return get("infested_mossy_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleWood() {
            return get("jungle_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> largeFern() {
            return get("large_fern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueStainedGlass() {
            return get("light_blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueStainedGlassPane() {
            return get("light_blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayStainedGlass() {
            return get("light_gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayStainedGlassPane() {
            return get("light_gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lilac() {
            return get("lilac");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeStainedGlass() {
            return get("lime_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeStainedGlassPane() {
            return get("lime_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaStainedGlass() {
            return get("magenta_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaStainedGlassPane() {
            return get("magenta_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> melonStem() {
            return get("melon_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mushroomStem() {
            return get("mushroom_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakWallSign() {
            return get("oak_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakWood() {
            return get("oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeStainedGlass() {
            return get("orange_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeStainedGlassPane() {
            return get("orange_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeTulip() {
            return get("orange_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxeyeDaisy() {
            return get("oxeye_daisy");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedIce() {
            return get("packed_ice");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> peony() {
            return get("peony");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkStainedGlass() {
            return get("pink_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkStainedGlassPane() {
            return get("pink_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkTulip() {
            return get("pink_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> playerHead() {
            return get("player_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> podzol() {
            return get("podzol");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedAcaciaSapling() {
            return get("potted_acacia_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedBirchSapling() {
            return get("potted_birch_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedBrownMushroom() {
            return get("potted_brown_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedCactus() {
            return get("potted_cactus");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedDandelion() {
            return get("potted_dandelion");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedDarkOakSapling() {
            return get("potted_dark_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedDeadBush() {
            return get("potted_dead_bush");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedFern() {
            return get("potted_fern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedJungleSapling() {
            return get("potted_jungle_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedOakSapling() {
            return get("potted_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedPoppy() {
            return get("potted_poppy");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedRedMushroom() {
            return get("potted_red_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedSpruceSapling() {
            return get("potted_spruce_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pumpkinStem() {
            return get("pumpkin_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleStainedGlass() {
            return get("purple_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleStainedGlassPane() {
            return get("purple_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> quartzPillar() {
            return get("quartz_pillar");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redSand() {
            return get("red_sand");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redStainedGlass() {
            return get("red_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redStainedGlassPane() {
            return get("red_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redTulip() {
            return get("red_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redstoneWallTorch() {
            return get("redstone_wall_torch");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> repeater() {
            return get("repeater");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> roseBush() {
            return get("rose_bush");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> skeletonSkull() {
            return get("skeleton_skull");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> slimeBlock() {
            return get("slime_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothQuartz() {
            return get("smooth_quartz");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothSandstone() {
            return get("smooth_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothStone() {
            return get("smooth_stone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceWood() {
            return get("spruce_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sunflower() {
            return get("sunflower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tallGrass() {
            return get("tall_grass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> wallTorch() {
            return get("wall_torch");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waterCauldron() {
            return get("water_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteStainedGlass() {
            return get("white_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteStainedGlassPane() {
            return get("white_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteTulip() {
            return get("white_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> witherSkeletonSkull() {
            return get("wither_skeleton_skull");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowStainedGlass() {
            return get("yellow_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowStainedGlassPane() {
            return get("yellow_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> zombieHead() {
            return get("zombie_head");
        }

    }

    static class ItemsImpl extends Minecraft161PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaLeaves() {
            return get("acacia_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaLog() {
            return get("acacia_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaPlanks() {
            return get("acacia_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaSapling() {
            return get("acacia_sapling");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaSlab() {
            return get("acacia_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaStairs() {
            return get("acacia_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> allium() {
            return get("allium");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> azureBluet() {
            return get("azure_bluet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackStainedGlass() {
            return get("black_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackStainedGlassPane() {
            return get("black_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueOrchid() {
            return get("blue_orchid");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueStainedGlass() {
            return get("blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueStainedGlassPane() {
            return get("blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownStainedGlass() {
            return get("brown_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownStainedGlassPane() {
            return get("brown_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chippedAnvil() {
            return get("chipped_anvil");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledQuartzBlock() {
            return get("chiseled_quartz_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> commandBlockMinecart() {
            return get("command_block_minecart");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookedSalmon() {
            return get("cooked_salmon");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanStainedGlass() {
            return get("cyan_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanStainedGlassPane() {
            return get("cyan_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> damagedAnvil() {
            return get("damaged_anvil");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakLeaves() {
            return get("dark_oak_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakLog() {
            return get("dark_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakPlanks() {
            return get("dark_oak_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakSapling() {
            return get("dark_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakSlab() {
            return get("dark_oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakStairs() {
            return get("dark_oak_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> enchantedGoldenApple() {
            return get("enchanted_golden_apple");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endPortalFrame() {
            return get("end_portal_frame");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> enderDragonSpawnEgg() {
            return get("ender_dragon_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayStainedGlass() {
            return get("gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayStainedGlassPane() {
            return get("gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenStainedGlass() {
            return get("green_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenStainedGlassPane() {
            return get("green_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> infestedChiseledStoneBricks() {
            return get("infested_chiseled_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> infestedCrackedStoneBricks() {
            return get("infested_cracked_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> infestedMossyStoneBricks() {
            return get("infested_mossy_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironGolemSpawnEgg() {
            return get("iron_golem_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> largeFern() {
            return get("large_fern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueStainedGlass() {
            return get("light_blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueStainedGlassPane() {
            return get("light_blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayStainedGlass() {
            return get("light_gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayStainedGlassPane() {
            return get("light_gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lilac() {
            return get("lilac");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeStainedGlass() {
            return get("lime_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeStainedGlassPane() {
            return get("lime_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaStainedGlass() {
            return get("magenta_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaStainedGlassPane() {
            return get("magenta_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeStainedGlass() {
            return get("orange_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeStainedGlassPane() {
            return get("orange_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeTulip() {
            return get("orange_tulip");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxeyeDaisy() {
            return get("oxeye_daisy");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedIce() {
            return get("packed_ice");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> peony() {
            return get("peony");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkStainedGlass() {
            return get("pink_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkStainedGlassPane() {
            return get("pink_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkTulip() {
            return get("pink_tulip");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> podzol() {
            return get("podzol");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pufferfish() {
            return get("pufferfish");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleStainedGlass() {
            return get("purple_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleStainedGlassPane() {
            return get("purple_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> quartzPillar() {
            return get("quartz_pillar");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redSand() {
            return get("red_sand");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redStainedGlass() {
            return get("red_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redStainedGlassPane() {
            return get("red_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redTulip() {
            return get("red_tulip");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> roseBush() {
            return get("rose_bush");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> salmon() {
            return get("salmon");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowGolemSpawnEgg() {
            return get("snow_golem_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sunflower() {
            return get("sunflower");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tallGrass() {
            return get("tall_grass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tropicalFish() {
            return get("tropical_fish");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteStainedGlass() {
            return get("white_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteStainedGlassPane() {
            return get("white_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteTulip() {
            return get("white_tulip");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> witherSpawnEgg() {
            return get("wither_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowStainedGlass() {
            return get("yellow_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowStainedGlassPane() {
            return get("yellow_stained_glass_pane");
        }

    }

    static class EntitiesImpl extends Minecraft161PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> fishingBobber() {
            return get("fishing_bobber");
        }

    }

    static class SoundsImpl extends Minecraft161PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGlassBreak() {
            return get("block.glass.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLadderStep() {
            return get("block.ladder.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockBasedrum() {
            return get("block.note_block.basedrum");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockBass() {
            return get("block.note_block.bass");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockHarp() {
            return get("block.note_block.harp");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockHat() {
            return get("block.note_block.hat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockPling() {
            return get("block.note_block.pling");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockSnare() {
            return get("block.note_block.snare");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBatLoop() {
            return get("entity.bat.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatHiss() {
            return get("entity.cat.hiss");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFireworkRocketBlast() {
            return get("entity.firework_rocket.blast");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFireworkRocketBlastFar() {
            return get("entity.firework_rocket.blast_far");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFireworkRocketLargeBlast() {
            return get("entity.firework_rocket.large_blast");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFireworkRocketLargeBlastFar() {
            return get("entity.firework_rocket.large_blast_far");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFireworkRocketTwinkle() {
            return get("entity.firework_rocket.twinkle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFireworkRocketTwinkleFar() {
            return get("entity.firework_rocket.twinkle_far");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGenericDeath() {
            return get("entity.generic.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGhastScream() {
            return get("entity.ghast.scream");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHostileBigFall() {
            return get("entity.hostile.big_fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHostileDeath() {
            return get("entity.hostile.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHostileHurt() {
            return get("entity.hostile.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHostileSmallFall() {
            return get("entity.hostile.small_fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHostileSplash() {
            return get("entity.hostile.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHostileSwim() {
            return get("entity.hostile.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMagmaCubeJump() {
            return get("entity.magma_cube.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerBigFall() {
            return get("entity.player.big_fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerDeath() {
            return get("entity.player.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerHurt() {
            return get("entity.player.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerSmallFall() {
            return get("entity.player.small_fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerSplash() {
            return get("entity.player.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerSwim() {
            return get("entity.player.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTntPrimed() {
            return get("entity.tnt.primed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWolfHowl() {
            return get("entity.wolf.howl");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicCreative() {
            return get("music.creative");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicCredits() {
            return get("music.credits");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDragon() {
            return get("music.dragon");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicEnd() {
            return get("music.end");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicGame() {
            return get("music.game");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicMenu() {
            return get("music.menu");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDisc11() {
            return get("music_disc.11");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDisc13() {
            return get("music_disc.13");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscBlocks() {
            return get("music_disc.blocks");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscCat() {
            return get("music_disc.cat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscChirp() {
            return get("music_disc.chirp");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscFar() {
            return get("music_disc.far");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscMall() {
            return get("music_disc.mall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscMellohi() {
            return get("music_disc.mellohi");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscStal() {
            return get("music_disc.stal");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscStrad() {
            return get("music_disc.strad");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscWait() {
            return get("music_disc.wait");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscWard() {
            return get("music_disc.ward");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> uiButtonClick() {
            return get("ui.button.click");
        }

    }

    static class ParticlesImpl extends Minecraft146PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> block() {
            return get("block");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fishing() {
            return get("fishing");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> item() {
            return get("item");
        }

    }

    static class LootsImpl extends Minecraft161PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaLeaves() {
            return get("blocks/acacia_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaLog() {
            return get("blocks/acacia_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaPlanks() {
            return get("blocks/acacia_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaSapling() {
            return get("blocks/acacia_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaSlab() {
            return get("blocks/acacia_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaStairs() {
            return get("blocks/acacia_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaWood() {
            return get("blocks/acacia_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAllium() {
            return get("blocks/allium");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAzureBluet() {
            return get("blocks/azure_bluet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchWood() {
            return get("blocks/birch_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackStainedGlass() {
            return get("blocks/black_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackStainedGlassPane() {
            return get("blocks/black_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueOrchid() {
            return get("blocks/blue_orchid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueStainedGlass() {
            return get("blocks/blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueStainedGlassPane() {
            return get("blocks/blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrewingStand() {
            return get("blocks/brewing_stand");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownStainedGlass() {
            return get("blocks/brown_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownStainedGlassPane() {
            return get("blocks/brown_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChippedAnvil() {
            return get("blocks/chipped_anvil");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledQuartzBlock() {
            return get("blocks/chiseled_quartz_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksComparator() {
            return get("blocks/comparator");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCreeperHead() {
            return get("blocks/creeper_head");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanStainedGlass() {
            return get("blocks/cyan_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanStainedGlassPane() {
            return get("blocks/cyan_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDamagedAnvil() {
            return get("blocks/damaged_anvil");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakLeaves() {
            return get("blocks/dark_oak_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakLog() {
            return get("blocks/dark_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakPlanks() {
            return get("blocks/dark_oak_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakSapling() {
            return get("blocks/dark_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakSlab() {
            return get("blocks/dark_oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakStairs() {
            return get("blocks/dark_oak_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakWood() {
            return get("blocks/dark_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayStainedGlass() {
            return get("blocks/gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayStainedGlassPane() {
            return get("blocks/gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenStainedGlass() {
            return get("blocks/green_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenStainedGlassPane() {
            return get("blocks/green_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksInfestedChiseledStoneBricks() {
            return get("blocks/infested_chiseled_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksInfestedCrackedStoneBricks() {
            return get("blocks/infested_cracked_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksInfestedMossyStoneBricks() {
            return get("blocks/infested_mossy_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleWood() {
            return get("blocks/jungle_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLargeFern() {
            return get("blocks/large_fern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlass() {
            return get("blocks/light_blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlassPane() {
            return get("blocks/light_blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlass() {
            return get("blocks/light_gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlassPane() {
            return get("blocks/light_gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLilac() {
            return get("blocks/lilac");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeStainedGlass() {
            return get("blocks/lime_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeStainedGlassPane() {
            return get("blocks/lime_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlass() {
            return get("blocks/magenta_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlassPane() {
            return get("blocks/magenta_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMelonStem() {
            return get("blocks/melon_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMushroomStem() {
            return get("blocks/mushroom_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOakWood() {
            return get("blocks/oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlass() {
            return get("blocks/orange_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlassPane() {
            return get("blocks/orange_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeTulip() {
            return get("blocks/orange_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxeyeDaisy() {
            return get("blocks/oxeye_daisy");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPackedIce() {
            return get("blocks/packed_ice");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPeony() {
            return get("blocks/peony");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkStainedGlass() {
            return get("blocks/pink_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkStainedGlassPane() {
            return get("blocks/pink_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkTulip() {
            return get("blocks/pink_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPlayerHead() {
            return get("blocks/player_head");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPodzol() {
            return get("blocks/podzol");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedAcaciaSapling() {
            return get("blocks/potted_acacia_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedBirchSapling() {
            return get("blocks/potted_birch_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedBrownMushroom() {
            return get("blocks/potted_brown_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedCactus() {
            return get("blocks/potted_cactus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedDandelion() {
            return get("blocks/potted_dandelion");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedDarkOakSapling() {
            return get("blocks/potted_dark_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedDeadBush() {
            return get("blocks/potted_dead_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedFern() {
            return get("blocks/potted_fern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedJungleSapling() {
            return get("blocks/potted_jungle_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedOakSapling() {
            return get("blocks/potted_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedPoppy() {
            return get("blocks/potted_poppy");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedRedMushroom() {
            return get("blocks/potted_red_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedSpruceSapling() {
            return get("blocks/potted_spruce_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPumpkinStem() {
            return get("blocks/pumpkin_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlass() {
            return get("blocks/purple_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlassPane() {
            return get("blocks/purple_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksQuartzPillar() {
            return get("blocks/quartz_pillar");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedSand() {
            return get("blocks/red_sand");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedStainedGlass() {
            return get("blocks/red_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedStainedGlassPane() {
            return get("blocks/red_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedTulip() {
            return get("blocks/red_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRepeater() {
            return get("blocks/repeater");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRoseBush() {
            return get("blocks/rose_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSkeletonSkull() {
            return get("blocks/skeleton_skull");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSlimeBlock() {
            return get("blocks/slime_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothQuartz() {
            return get("blocks/smooth_quartz");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothSandstone() {
            return get("blocks/smooth_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothStone() {
            return get("blocks/smooth_stone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceWood() {
            return get("blocks/spruce_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSunflower() {
            return get("blocks/sunflower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTallGrass() {
            return get("blocks/tall_grass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaterCauldron() {
            return get("blocks/water_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlass() {
            return get("blocks/white_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlassPane() {
            return get("blocks/white_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteTulip() {
            return get("blocks/white_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWitherSkeletonSkull() {
            return get("blocks/wither_skeleton_skull");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowStainedGlass() {
            return get("blocks/yellow_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowStainedGlassPane() {
            return get("blocks/yellow_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksZombieHead() {
            return get("blocks/zombie_head");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayFishing() {
            return get("gameplay/fishing");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayFishingFish() {
            return get("gameplay/fishing/fish");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayFishingJunk() {
            return get("gameplay/fishing/junk");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayFishingTreasure() {
            return get("gameplay/fishing/treasure");
        }

    }

    static class BiomesImpl extends Minecraft121PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> badlands() {
            return get("badlands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> birchForest() {
            return get("birch_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> darkForest() {
            return get("dark_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> deepOcean() {
            return get("deep_ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> oldGrowthPineTaiga() {
            return get("old_growth_pine_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> savanna() {
            return get("savanna");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> savannaPlateau() {
            return get("savanna_plateau");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowyBeach() {
            return get("snowy_beach");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowyTaiga() {
            return get("snowy_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> sparseJungle() {
            return get("sparse_jungle");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> stonyShore() {
            return get("stony_shore");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> windsweptForest() {
            return get("windswept_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> woodedBadlands() {
            return get("wooded_badlands");
        }

    }

    static class DecorationsImpl extends Minecraft100PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchTall() {
            return get("birch_tall");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomNether() {
            return get("brown_mushroom_nether");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomNormal() {
            return get("brown_mushroom_normal");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomOldGrowth() {
            return get("brown_mushroom_old_growth");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomSwamp() {
            return get("brown_mushroom_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomTaiga() {
            return get("brown_mushroom_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> darkForestVegetation() {
            return get("dark_forest_vegetation");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> desertWell() {
            return get("desert_well");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> diskClay() {
            return get("disk_clay");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> diskGravel() {
            return get("disk_gravel");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> diskSand() {
            return get("disk_sand");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> endSpike() {
            return get("end_spike");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerDefault() {
            return get("flower_default");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerFlowerForest() {
            return get("flower_flower_forest");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerForestFlowers() {
            return get("flower_forest_flowers");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerPlains() {
            return get("flower_plains");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerSwamp() {
            return get("flower_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerWarm() {
            return get("flower_warm");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> forestFlowers() {
            return get("forest_flowers");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> forestRock() {
            return get("forest_rock");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> glowstone() {
            return get("glowstone");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> glowstoneExtra() {
            return get("glowstone_extra");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> icePatch() {
            return get("ice_patch");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceSpike() {
            return get("ice_spike");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> lakeLavaSurface() {
            return get("lake_lava_surface");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> lakeLavaUnderground() {
            return get("lake_lava_underground");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> monsterRoom() {
            return get("monster_room");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> mushroomIslandVegetation() {
            return get("mushroom_island_vegetation");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDirt() {
            return get("ore_dirt");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreEmerald() {
            return get("ore_emerald");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreGravel() {
            return get("ore_gravel");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreInfested() {
            return get("ore_infested");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreQuartzNether() {
            return get("ore_quartz_nether");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchCactusDecorated() {
            return get("patch_cactus_decorated");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchCactusDesert() {
            return get("patch_cactus_desert");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchDeadBush() {
            return get("patch_dead_bush");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchDeadBush2() {
            return get("patch_dead_bush_2");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchDeadBushBadlands() {
            return get("patch_dead_bush_badlands");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchFire() {
            return get("patch_fire");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassBadlands() {
            return get("patch_grass_badlands");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassForest() {
            return get("patch_grass_forest");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassJungle() {
            return get("patch_grass_jungle");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassNormal() {
            return get("patch_grass_normal");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassPlain() {
            return get("patch_grass_plain");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassSavanna() {
            return get("patch_grass_savanna");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassTaiga() {
            return get("patch_grass_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassTaiga2() {
            return get("patch_grass_taiga_2");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchLargeFern() {
            return get("patch_large_fern");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchMelon() {
            return get("patch_melon");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchPumpkin() {
            return get("patch_pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSugarCane() {
            return get("patch_sugar_cane");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSugarCaneBadlands() {
            return get("patch_sugar_cane_badlands");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSugarCaneDesert() {
            return get("patch_sugar_cane_desert");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSugarCaneSwamp() {
            return get("patch_sugar_cane_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSunflower() {
            return get("patch_sunflower");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchTallGrass() {
            return get("patch_tall_grass");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchTallGrass2() {
            return get("patch_tall_grass_2");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchWaterlily() {
            return get("patch_waterlily");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redMushroomNether() {
            return get("red_mushroom_nether");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redMushroomNormal() {
            return get("red_mushroom_normal");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redMushroomOldGrowth() {
            return get("red_mushroom_old_growth");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redMushroomSwamp() {
            return get("red_mushroom_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redMushroomTaiga() {
            return get("red_mushroom_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springClosed() {
            return get("spring_closed");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springLava() {
            return get("spring_lava");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springOpen() {
            return get("spring_open");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springWater() {
            return get("spring_water");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesBadlands() {
            return get("trees_badlands");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesBirch() {
            return get("trees_birch");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesFlowerForest() {
            return get("trees_flower_forest");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesJungle() {
            return get("trees_jungle");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesOldGrowthPineTaiga() {
            return get("trees_old_growth_pine_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesOldGrowthSpruceTaiga() {
            return get("trees_old_growth_spruce_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesPlains() {
            return get("trees_plains");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesSavanna() {
            return get("trees_savanna");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesSnowy() {
            return get("trees_snowy");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesSparseJungle() {
            return get("trees_sparse_jungle");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesSwamp() {
            return get("trees_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesTaiga() {
            return get("trees_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> vines() {
            return get("vines");
        }

    }

    static class CommandsImpl extends Minecraft164PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> setblock() {
            return get("setblock");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> setworldspawn() {
            return get("setworldspawn");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> summon() {
            return get("summon");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> tellraw() {
            return get("tellraw");
        }

    }

    static class AttributesImpl extends Minecraft100PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericAttackDamage() {
            return getDouble("generic/attack_damage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericFollowRange() {
            return getDouble("generic/follow_range");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericKnockbackResistance() {
            return getDouble("generic/knockback_resistance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericMaxHealth() {
            return getDouble("generic/max_health");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericMovementSpeed() {
            return getDouble("generic/movement_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> horseJumpStrength() {
            return getDouble("generic/jump_strength");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> zombieSpawnReinforcements() {
            return getDouble("zombie/spawn_reinforcements");
        }

    }

    static class ShadersImpl extends Minecraft100PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> antialias() {
            return get("shaders/program/antialias");
        }

        @Override
        public @Nullable Resource<Shader> bits() {
            return get("shaders/program/bits");
        }

        @Override
        public @Nullable Resource<Shader> blit() {
            return get("shaders/program/blit");
        }

        @Override
        public @Nullable Resource<Shader> blobs() {
            return get("shaders/program/blobs");
        }

        @Override
        public @Nullable Resource<Shader> blobs2() {
            return get("shaders/program/blobs2");
        }

        @Override
        public @Nullable Resource<Shader> bloom() {
            return get("shaders/program/bloom");
        }

        @Override
        public @Nullable Resource<Shader> blur() {
            return get("shaders/program/blur");
        }

        @Override
        public @Nullable Resource<Shader> bumpy() {
            return get("shaders/program/bumpy");
        }

        @Override
        public @Nullable Resource<Shader> colorConvolve() {
            return get("shaders/program/color_convolve");
        }

        @Override
        public @Nullable Resource<Shader> deconverge() {
            return get("shaders/program/deconverge");
        }

        @Override
        public @Nullable Resource<Shader> downscale() {
            return get("shaders/program/downscale");
        }

        @Override
        public @Nullable Resource<Shader> flip() {
            return get("shaders/program/flip");
        }

        @Override
        public @Nullable Resource<Shader> fxaa() {
            return get("shaders/program/fxaa");
        }

        @Override
        public @Nullable Resource<Shader> invert() {
            return get("shaders/program/invert");
        }

        @Override
        public @Nullable Resource<Shader> ntscDecode() {
            return get("shaders/program/ntsc_decode");
        }

        @Override
        public @Nullable Resource<Shader> ntscEncode() {
            return get("shaders/program/ntsc_encode");
        }

        @Override
        public @Nullable Resource<Shader> outline() {
            return get("shaders/program/outline");
        }

        @Override
        public @Nullable Resource<Shader> outlineCombine() {
            return get("shaders/program/outline_combine");
        }

        @Override
        public @Nullable Resource<Shader> outlineSoft() {
            return get("shaders/program/outline_soft");
        }

        @Override
        public @Nullable Resource<Shader> outlineWatercolor() {
            return get("shaders/program/outline_watercolor");
        }

        @Override
        public @Nullable Resource<Shader> overlay() {
            return get("shaders/program/overlay");
        }

        @Override
        public @Nullable Resource<Shader> phosphor() {
            return get("shaders/program/phosphor");
        }

        @Override
        public @Nullable Resource<Shader> scanPincushion() {
            return get("shaders/program/scan_pincushion");
        }

        @Override
        public @Nullable Resource<Shader> sobel() {
            return get("shaders/program/sobel");
        }

        @Override
        public @Nullable Resource<Shader> wobble() {
            return get("shaders/program/wobble");
        }

    }

    static class ImagesImpl extends Minecraft161PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockDirtPodzolSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDirtPodzolTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantFernBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantFernTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantGrassBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantGrassTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantPaeoniaBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantPaeoniaTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantRoseBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantRoseTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantSunflowerBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantSunflowerBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantSunflowerFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantSunflowerTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantSyringaBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDoublePlantSyringaTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerAllium() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerBlueOrchid() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerHoustonia() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerOxeyeDaisy() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerPaeonia() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerTulipOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerTulipPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerTulipRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockFlowerTulipWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPaneTopYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGlassYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockIcePacked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesAcaciaOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesBigOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLeavesBigOakOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogAcaciaTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogBigOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockLogBigOakTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPlanksAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPlanksBigOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedSand() {
            return get("textures/block/red_sand.png");
        }

        @Override
        public @Nullable Resource<Image> blockSaplingAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockSaplingRoofedOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiResourcePacks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFishClownfishRaw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFishCodCooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFishCodRaw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFishPufferfishRaw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFishSalmonCooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemFishSalmonRaw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMinecartCommandBlock() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft161PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaLeaves() {
            return get("models/block/acacia_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaLog() {
            return get("models/block/acacia_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaPlanks() {
            return get("models/block/acacia_planks.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaSapling() {
            return get("models/block/acacia_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaSlab() {
            return get("models/block/acacia_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaStairs() {
            return get("models/block/acacia_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaWood() {
            return get("models/block/acacia_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockAllium() {
            return get("models/block/allium.json");
        }

        @Override
        public @Nullable Resource<Model> blockAzureBluet() {
            return get("models/block/azure_bluet.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchWood() {
            return get("models/block/birch_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackStainedGlass() {
            return get("models/block/black_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueOrchid() {
            return get("models/block/blue_orchid.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueStainedGlass() {
            return get("models/block/blue_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrewingStand() {
            return get("models/block/brewing_stand.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownStainedGlass() {
            return get("models/block/brown_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockChippedAnvil() {
            return get("models/block/chipped_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledQuartzBlock() {
            return get("models/block/chiseled_quartz_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockComparator() {
            return get("models/block/comparator.json");
        }

        @Override
        public @Nullable Resource<Model> blockCreeperHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanStainedGlass() {
            return get("models/block/cyan_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDamagedAnvil() {
            return get("models/block/damaged_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakLeaves() {
            return get("models/block/dark_oak_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakLog() {
            return get("models/block/dark_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakPlanks() {
            return get("models/block/dark_oak_planks.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakSapling() {
            return get("models/block/dark_oak_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakSlab() {
            return get("models/block/dark_oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakStairs() {
            return get("models/block/dark_oak_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakWood() {
            return get("models/block/dark_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndPortalFrame() {
            return get("models/block/end_portal_frame.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayStainedGlass() {
            return get("models/block/gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenStainedGlass() {
            return get("models/block/green_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockInfestedChiseledStoneBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockInfestedCrackedStoneBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockInfestedMossyStoneBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleWood() {
            return get("models/block/jungle_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockLargeFern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueStainedGlass() {
            return get("models/block/light_blue_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayStainedGlass() {
            return get("models/block/light_gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLilac() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeStainedGlass() {
            return get("models/block/lime_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaStainedGlass() {
            return get("models/block/magenta_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMelonStem() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMushroomStem() {
            return get("models/block/mushroom_stem.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakWood() {
            return get("models/block/oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeStainedGlass() {
            return get("models/block/orange_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeTulip() {
            return get("models/block/orange_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxeyeDaisy() {
            return get("models/block/oxeye_daisy.json");
        }

        @Override
        public @Nullable Resource<Model> blockPackedIce() {
            return get("models/block/packed_ice.json");
        }

        @Override
        public @Nullable Resource<Model> blockPeony() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkStainedGlass() {
            return get("models/block/pink_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkTulip() {
            return get("models/block/pink_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> blockPlayerHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPodzol() {
            return get("models/block/podzol.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedAcaciaSapling() {
            return get("models/block/potted_acacia_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedBirchSapling() {
            return get("models/block/potted_birch_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedBrownMushroom() {
            return get("models/block/potted_brown_mushroom.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedCactus() {
            return get("models/block/potted_cactus.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedDandelion() {
            return get("models/block/potted_dandelion.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedDarkOakSapling() {
            return get("models/block/potted_dark_oak_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedDeadBush() {
            return get("models/block/potted_dead_bush.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedFern() {
            return get("models/block/potted_fern.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedJungleSapling() {
            return get("models/block/potted_jungle_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedOakSapling() {
            return get("models/block/potted_oak_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedPoppy() {
            return get("models/block/potted_poppy.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedRedMushroom() {
            return get("models/block/potted_red_mushroom.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedSpruceSapling() {
            return get("models/block/potted_spruce_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStem() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleStainedGlass() {
            return get("models/block/purple_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockQuartzPillar() {
            return get("models/block/quartz_pillar.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedSand() {
            return get("models/block/red_sand.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedStainedGlass() {
            return get("models/block/red_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedTulip() {
            return get("models/block/red_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneWallTorch() {
            return get("models/block/redstone_wall_torch.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRoseBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSkeletonSkull() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSlimeBlock() {
            return get("models/block/slime_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothQuartz() {
            return get("models/block/smooth_quartz.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothSandstone() {
            return get("models/block/smooth_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothStone() {
            return get("models/block/smooth_stone.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceWood() {
            return get("models/block/spruce_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockSunflower() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTallGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWallTorch() {
            return get("models/block/wall_torch.json");
        }

        @Override
        public @Nullable Resource<Model> blockWaterCauldron() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteStainedGlass() {
            return get("models/block/white_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteTulip() {
            return get("models/block/white_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> blockWitherSkeletonSkull() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowStainedGlass() {
            return get("models/block/yellow_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowStainedGlassPane() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockZombieHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaLeaves() {
            return get("models/item/acacia_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaLog() {
            return get("models/item/acacia_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaPlanks() {
            return get("models/item/acacia_planks.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaSapling() {
            return get("models/item/acacia_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaSlab() {
            return get("models/item/acacia_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaStairs() {
            return get("models/item/acacia_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemAllium() {
            return get("models/item/allium.json");
        }

        @Override
        public @Nullable Resource<Model> itemAzureBluet() {
            return get("models/item/azure_bluet.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackStainedGlass() {
            return get("models/item/black_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackStainedGlassPane() {
            return get("models/item/black_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueOrchid() {
            return get("models/item/blue_orchid.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueStainedGlass() {
            return get("models/item/blue_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueStainedGlassPane() {
            return get("models/item/blue_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownStainedGlass() {
            return get("models/item/brown_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownStainedGlassPane() {
            return get("models/item/brown_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemChippedAnvil() {
            return get("models/item/chipped_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> itemChiseledQuartzBlock() {
            return get("models/item/chiseled_quartz_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemCommandBlockMinecart() {
            return get("models/item/command_block_minecart.json");
        }

        @Override
        public @Nullable Resource<Model> itemCookedSalmon() {
            return get("models/item/cooked_salmon.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanStainedGlass() {
            return get("models/item/cyan_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanStainedGlassPane() {
            return get("models/item/cyan_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemDamagedAnvil() {
            return get("models/item/damaged_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakLeaves() {
            return get("models/item/dark_oak_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakLog() {
            return get("models/item/dark_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakPlanks() {
            return get("models/item/dark_oak_planks.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakSapling() {
            return get("models/item/dark_oak_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakSlab() {
            return get("models/item/dark_oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakStairs() {
            return get("models/item/dark_oak_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemEnchantedGoldenApple() {
            return get("models/item/enchanted_golden_apple.json");
        }

        @Override
        public @Nullable Resource<Model> itemEndPortalFrame() {
            return get("models/item/end_portal_frame.json");
        }

        @Override
        public @Nullable Resource<Model> itemEnderDragonSpawnEgg() {
            return get("models/item/ender_dragon_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayStainedGlass() {
            return get("models/item/gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayStainedGlassPane() {
            return get("models/item/gray_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenStainedGlass() {
            return get("models/item/green_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenStainedGlassPane() {
            return get("models/item/green_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemInfestedChiseledStoneBricks() {
            return get("models/item/infested_chiseled_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemInfestedCrackedStoneBricks() {
            return get("models/item/infested_cracked_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemInfestedMossyStoneBricks() {
            return get("models/item/infested_mossy_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemIronGolemSpawnEgg() {
            return get("models/item/iron_golem_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemLargeFern() {
            return get("models/item/large_fern.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueStainedGlass() {
            return get("models/item/light_blue_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueStainedGlassPane() {
            return get("models/item/light_blue_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayStainedGlass() {
            return get("models/item/light_gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayStainedGlassPane() {
            return get("models/item/light_gray_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemLilac() {
            return get("models/item/lilac.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeStainedGlass() {
            return get("models/item/lime_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeStainedGlassPane() {
            return get("models/item/lime_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaStainedGlass() {
            return get("models/item/magenta_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaStainedGlassPane() {
            return get("models/item/magenta_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeStainedGlass() {
            return get("models/item/orange_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeStainedGlassPane() {
            return get("models/item/orange_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeTulip() {
            return get("models/item/orange_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxeyeDaisy() {
            return get("models/item/oxeye_daisy.json");
        }

        @Override
        public @Nullable Resource<Model> itemPackedIce() {
            return get("models/item/packed_ice.json");
        }

        @Override
        public @Nullable Resource<Model> itemPeony() {
            return get("models/item/peony.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkStainedGlass() {
            return get("models/item/pink_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkStainedGlassPane() {
            return get("models/item/pink_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkTulip() {
            return get("models/item/pink_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> itemPodzol() {
            return get("models/item/podzol.json");
        }

        @Override
        public @Nullable Resource<Model> itemPufferfish() {
            return get("models/item/pufferfish.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleStainedGlass() {
            return get("models/item/purple_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleStainedGlassPane() {
            return get("models/item/purple_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemQuartzPillar() {
            return get("models/item/quartz_pillar.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedSand() {
            return get("models/item/red_sand.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedStainedGlass() {
            return get("models/item/red_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedStainedGlassPane() {
            return get("models/item/red_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedTulip() {
            return get("models/item/red_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> itemRoseBush() {
            return get("models/item/rose_bush.json");
        }

        @Override
        public @Nullable Resource<Model> itemSalmon() {
            return get("models/item/salmon.json");
        }

        @Override
        public @Nullable Resource<Model> itemSnowGolemSpawnEgg() {
            return get("models/item/snow_golem_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSunflower() {
            return get("models/item/sunflower.json");
        }

        @Override
        public @Nullable Resource<Model> itemTallGrass() {
            return get("models/item/tall_grass.json");
        }

        @Override
        public @Nullable Resource<Model> itemTropicalFish() {
            return get("models/item/tropical_fish.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteStainedGlass() {
            return get("models/item/white_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteStainedGlassPane() {
            return get("models/item/white_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteTulip() {
            return get("models/item/white_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> itemWitherSpawnEgg() {
            return get("models/item/wither_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowStainedGlass() {
            return get("models/item/yellow_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowStainedGlassPane() {
            return get("models/item/yellow_stained_glass_pane.json");
        }

    }

    static class SoundChannelsImpl implements SoundChannels {

        protected final @NotNull NexoMinecraft nexo;

        public SoundChannelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> ambient() {
            return this.nexo.createKey("minecraft", "ambient");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> blocks() {
            return this.nexo.createKey("minecraft", "blocks");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> hostile() {
            return this.nexo.createKey("minecraft", "hostile");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> master() {
            return this.nexo.createKey("minecraft", "master");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> music() {
            return this.nexo.createKey("minecraft", "music");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> neutral() {
            return this.nexo.createKey("minecraft", "neutral");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> players() {
            return this.nexo.createKey("minecraft", "players");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> records() {
            return this.nexo.createKey("minecraft", "records");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> weather() {
            return this.nexo.createKey("minecraft", "weather");
        }

    }

    static class BiomeSoundsImpl implements BiomeSounds {

        protected final @NotNull NexoMinecraft nexo;

        public BiomeSoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.BiomeSound> music() {
            return this.nexo.createKey("minecraft", "music");
        }

    }

    static class ColorsImpl extends Minecraft146PlatformImpl.ColorsImpl implements Colors {

        @Override
        public @Nullable Color adobeColorMap() {
            return MinecraftColors.resolve("color_orange_map");
        }

        @Override
        public @Nullable Color blackColorMap() {
            return MinecraftColors.resolve("color_black_map");
        }

        @Override
        public @Nullable Color blueColorMap() {
            return MinecraftColors.resolve("color_blue_map");
        }

        @Override
        public @Nullable Color brownColorMap() {
            return MinecraftColors.resolve("color_brown_map");
        }

        @Override
        public @Nullable Color cyanColorMap() {
            return MinecraftColors.resolve("color_cyan_map");
        }

        @Override
        public @Nullable Color diamondColorMap() {
            return MinecraftColors.resolve("diamond_map");
        }

        @Override
        public @Nullable Color emeraldColorMap() {
            return MinecraftColors.resolve("emerald_map");
        }

        @Override
        public @Nullable Color goldColorMap() {
            return MinecraftColors.resolve("gold_map");
        }

        @Override
        public @Nullable Color grayColorMap() {
            return MinecraftColors.resolve("color_gray_map");
        }

        @Override
        public @Nullable Color greenColorMap() {
            return MinecraftColors.resolve("color_green_map");
        }

        @Override
        public @Nullable Color lapisColorMap() {
            return MinecraftColors.resolve("lapis_map");
        }

        @Override
        public @Nullable Color lightBlueColorMap() {
            return MinecraftColors.resolve("color_light_blue_map");
        }

        @Override
        public @Nullable Color limeColorMap() {
            return MinecraftColors.resolve("color_light_green_map");
        }

        @Override
        public @Nullable Color magentaColorMap() {
            return MinecraftColors.resolve("color_magenta_map");
        }

        @Override
        public @Nullable Color netherrackColorMap() {
            return MinecraftColors.resolve("nether_map");
        }

        @Override
        public @Nullable Color obsidianColorMap() {
            return MinecraftColors.resolve("podzol_map");
        }

        @Override
        public @Nullable Color pinkColorMap() {
            return MinecraftColors.resolve("color_pink_map");
        }

        @Override
        public @Nullable Color purpleColorMap() {
            return MinecraftColors.resolve("color_purple_map");
        }

        @Override
        public @Nullable Color quartzColorMap() {
            return MinecraftColors.resolve("quartz_map");
        }

        @Override
        public @Nullable Color redColorMap() {
            return MinecraftColors.resolve("color_red_map");
        }

        @Override
        public @Nullable Color silverColorMap() {
            return MinecraftColors.resolve("color_light_gray_map");
        }

        @Override
        public @Nullable Color yellowColorMap() {
            return MinecraftColors.resolve("color_yellow_map");
        }

    }

}
