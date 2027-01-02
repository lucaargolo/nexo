package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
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

public final class Minecraft1130PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1130Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Minecraft1120Platform.Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1120Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable FluidTags fluidTags;
    private @Nullable Minecraft100Platform.EntityTags entityTags;
    private @Nullable Minecraft100Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable BiomeColors biomeColors;
    private @Nullable Minecraft172Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft142Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft180Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Colors colors;

    public Minecraft1130PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.13";
    }

    @Override
    public int dataVersion() {
        return 1519;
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
    public @NotNull Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new FluidsImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1120PlatformImpl.DecorationsImpl(this.nexo);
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
    public @NotNull Properties properties() {
        if (this.properties == null) {
            this.properties = new PropertiesImpl(this.nexo);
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
    public @NotNull ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new ItemTagsImpl();
        }
        return this.itemTags;
    }

    @Override
    public @NotNull FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new FluidTagsImpl();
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
    public @NotNull BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new BlockShapesImpl(this.nexo);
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
    public @NotNull Colors colors() {
        if (this.colors == null) {
            this.colors = new ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(593, Minecraft1130PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(784, Minecraft1130PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(93, Minecraft1130PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(661, Minecraft1130PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(48, Minecraft1130PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(635, Minecraft1130PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(73, Minecraft1130PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(98, Minecraft1120PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(20, Minecraft1130PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(65, Minecraft1130PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(751, Minecraft1130PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1122PlatformImpl.applyBlocksMap(map);
        removeAll(map,
                "bed", "brick_block", "carpet", "concrete", "concrete_powder", "daylight_detector_inverted", "deadbush", "dirt_path",
                "double_plant", "double_stone_slab", "double_stone_slab2", "double_wooden_slab", "end_bricks", "fence", "fence_gate", "flowing_lava",
                "flowing_water", "golden_rail", "hardened_clay", "leaves", "leaves2", "lit_furnace", "lit_pumpkin", "lit_redstone_lamp",
                "lit_redstone_ore", "log", "log2", "magma", "melon_block", "mob_spawner", "monster_egg", "nether_brick",
                "noteblock", "oak_sign", "oak_wall_sign", "piston_extension", "planks", "portal", "powered_comparator", "powered_repeater",
                "purpur_double_slab", "quartz_ore", "red_flower", "red_nether_brick", "reeds", "sapling", "short_grass", "skull",
                "slime", "smooth_stone_slab", "snow_layer", "stained_glass", "stained_glass_pane", "stained_hardened_clay", "standing_banner", "standing_sign",
                "stone_slab2", "stone_stairs", "stonebrick", "tallgrass", "trapdoor", "unlit_redstone_torch", "unpowered_comparator", "unpowered_repeater",
                "wall_banner", "water_cauldron", "waterlily", "web", "wooden_button", "wooden_door", "wooden_pressure_plate", "wooden_slab",
                "wool", "yellow_flower"
        );
        putSame(map,
                "acacia_button", "acacia_pressure_plate", "acacia_trapdoor", "attached_melon_stem", "attached_pumpkin_stem", "birch_button", "birch_pressure_plate", "birch_trapdoor",
                "black_banner", "black_bed", "black_wall_banner", "blue_banner", "blue_bed", "blue_ice", "blue_wall_banner", "brain_coral",
                "brain_coral_block", "brain_coral_fan", "brain_coral_wall_fan", "brown_banner", "brown_bed", "brown_wall_banner", "bubble_column", "bubble_coral",
                "bubble_coral_block", "bubble_coral_fan", "bubble_coral_wall_fan", "cave_air", "conduit", "creeper_wall_head", "cyan_banner", "cyan_bed",
                "cyan_wall_banner", "dark_oak_button", "dark_oak_pressure_plate", "dark_oak_trapdoor", "dark_prismarine_slab", "dark_prismarine_stairs", "dead_brain_coral_block", "dead_brain_coral_fan",
                "dead_brain_coral_wall_fan", "dead_bubble_coral_block", "dead_bubble_coral_fan", "dead_bubble_coral_wall_fan", "dead_fire_coral_block", "dead_fire_coral_fan", "dead_fire_coral_wall_fan", "dead_horn_coral_block",
                "dead_horn_coral_fan", "dead_horn_coral_wall_fan", "dead_tube_coral_block", "dead_tube_coral_fan", "dead_tube_coral_wall_fan", "dragon_head", "dragon_wall_head", "dried_kelp_block",
                "fire_coral", "fire_coral_block", "fire_coral_fan", "fire_coral_wall_fan", "gray_banner", "gray_bed", "gray_wall_banner", "green_banner",
                "green_bed", "green_wall_banner", "horn_coral", "horn_coral_block", "horn_coral_fan", "horn_coral_wall_fan", "jungle_button", "jungle_pressure_plate",
                "jungle_trapdoor", "kelp", "kelp_plant", "light_blue_banner", "light_blue_bed", "light_blue_wall_banner", "light_gray_banner", "light_gray_bed",
                "light_gray_wall_banner", "lime_banner", "lime_bed", "lime_wall_banner", "magenta_banner", "magenta_bed", "magenta_wall_banner", "orange_banner",
                "orange_bed", "orange_wall_banner", "pink_banner", "pink_bed", "pink_wall_banner", "player_wall_head", "potted_allium", "potted_azure_bluet",
                "potted_blue_orchid", "potted_orange_tulip", "potted_oxeye_daisy", "potted_pink_tulip"
        );
        putSame(map,
                "potted_red_tulip", "potted_white_tulip", "prismarine_brick_slab", "prismarine_brick_stairs", "prismarine_slab", "prismarine_stairs", "pumpkin", "purple_banner",
                "purple_bed", "purple_shulker_box", "purple_wall_banner", "red_banner", "red_wall_banner", "sea_pickle", "seagrass", "skeleton_wall_skull",
                "spruce_button", "spruce_pressure_plate", "spruce_trapdoor", "stone_slab", "stripped_acacia_log", "stripped_acacia_wood", "stripped_birch_log", "stripped_birch_wood",
                "stripped_dark_oak_log", "stripped_dark_oak_wood", "stripped_jungle_log", "stripped_jungle_wood", "stripped_oak_log", "stripped_oak_wood", "stripped_spruce_log", "stripped_spruce_wood",
                "tall_seagrass", "tube_coral", "tube_coral_block", "tube_coral_fan", "tube_coral_wall_fan", "turtle_egg", "void_air", "white_bed",
                "wither_skeleton_wall_skull", "yellow_banner", "yellow_bed", "yellow_wall_banner", "zombie_wall_head"
        );
        map.put("grass", "short_grass");
        map.put("sign", "oak_sign");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applyItemsMap(map);
        removeAll(map,
                "banner", "bed", "boat", "brick_block", "carpet", "chorus_fruit_popped", "concrete", "concrete_powder",
                "cooked_fish", "deadbush", "dirt_path", "double_plant", "dye", "end_bricks", "fence", "fence_gate",
                "firework_charge", "fireworks", "fish", "golden_rail", "green_dye", "hardened_clay", "leaves", "leaves2",
                "lit_pumpkin", "log", "log2", "magma", "melon_block", "mob_spawner", "monster_egg", "netherbrick",
                "noteblock", "oak_sign", "planks", "quartz_ore", "record_11", "record_13", "record_blocks", "record_cat",
                "record_chirp", "record_far", "record_mall", "record_mellohi", "record_stal", "record_strad", "record_wait", "record_ward",
                "red_dye", "red_flower", "red_nether_brick", "reeds", "sapling", "short_grass", "silver_glazed_terracotta", "silver_shulker_box",
                "skull", "slime", "smooth_stone_slab", "snow_layer", "spawn_egg", "speckled_melon", "stained_glass", "stained_glass_pane",
                "stained_hardened_clay", "stone_slab2", "stone_stairs", "stonebrick", "tallgrass", "trapdoor", "waterlily", "web",
                "wither_spawn_egg", "wooden_button", "wooden_door", "wooden_pressure_plate", "wooden_slab", "wool", "yellow_dye", "yellow_flower"
        );
        putSame(map,
                "acacia_button", "acacia_pressure_plate", "acacia_trapdoor", "acacia_wood", "bat_spawn_egg", "birch_button", "birch_pressure_plate", "birch_trapdoor",
                "birch_wood", "blaze_spawn_egg", "blue_ice", "brain_coral", "brain_coral_block", "brain_coral_fan", "bubble_coral", "bubble_coral_block",
                "bubble_coral_fan", "cave_spider_spawn_egg", "chicken_spawn_egg", "cod_bucket", "cod_spawn_egg", "conduit", "cow_spawn_egg", "creeper_spawn_egg",
                "dark_oak_button", "dark_oak_pressure_plate", "dark_oak_trapdoor", "dark_oak_wood", "dark_prismarine_slab", "dark_prismarine_stairs", "dead_brain_coral_block", "dead_brain_coral_fan",
                "dead_bubble_coral_block", "dead_bubble_coral_fan", "dead_fire_coral_block", "dead_fire_coral_fan", "dead_horn_coral_block", "dead_horn_coral_fan", "dead_tube_coral_block", "dead_tube_coral_fan",
                "debug_stick", "dolphin_spawn_egg", "donkey_spawn_egg", "dragon_head", "dried_kelp", "dried_kelp_block", "drowned_spawn_egg", "elder_guardian_spawn_egg",
                "enderman_spawn_egg", "endermite_spawn_egg", "evoker_spawn_egg", "fire_coral", "fire_coral_block", "fire_coral_fan", "ghast_spawn_egg", "guardian_spawn_egg",
                "heart_of_the_sea", "horn_coral", "horn_coral_block", "horn_coral_fan", "horse_spawn_egg", "husk_spawn_egg", "jungle_button", "jungle_pressure_plate",
                "jungle_trapdoor", "jungle_wood", "kelp", "llama_spawn_egg", "magma_cube_spawn_egg", "mooshroom_spawn_egg", "mule_spawn_egg", "mushroom_stem",
                "nautilus_shell", "oak_wood", "ocelot_spawn_egg", "parrot_spawn_egg", "phantom_membrane", "phantom_spawn_egg", "pig_spawn_egg", "polar_bear_spawn_egg",
                "prismarine_brick_slab", "prismarine_brick_stairs", "prismarine_slab", "prismarine_stairs", "pufferfish_bucket", "pufferfish_spawn_egg", "pumpkin", "purple_shulker_box",
                "rabbit_spawn_egg", "salmon_bucket", "salmon_spawn_egg", "sea_pickle", "seagrass", "sheep_spawn_egg", "shulker_spawn_egg", "silverfish_spawn_egg",
                "skeleton_horse_spawn_egg", "skeleton_spawn_egg", "slime_spawn_egg", "smooth_quartz"
        );
        putSame(map,
                "smooth_red_sandstone", "smooth_sandstone", "smooth_stone", "spider_spawn_egg", "spruce_button", "spruce_pressure_plate", "spruce_trapdoor", "spruce_wood",
                "squid_spawn_egg", "stone_slab", "stray_spawn_egg", "stripped_acacia_log", "stripped_acacia_wood", "stripped_birch_log", "stripped_birch_wood", "stripped_dark_oak_log",
                "stripped_dark_oak_wood", "stripped_jungle_log", "stripped_jungle_wood", "stripped_oak_log", "stripped_oak_wood", "stripped_spruce_log", "stripped_spruce_wood", "trident",
                "tropical_fish_bucket", "tropical_fish_spawn_egg", "tube_coral", "tube_coral_block", "tube_coral_fan", "turtle_egg", "turtle_helmet", "turtle_spawn_egg",
                "vex_spawn_egg", "villager_spawn_egg", "vindicator_spawn_egg", "witch_spawn_egg", "wither_skeleton_spawn_egg", "wolf_spawn_egg", "zombie_horse_spawn_egg", "zombie_spawn_egg",
                "zombie_villager_spawn_egg"
        );
        map.put("cactus_green", "green_dye");
        map.put("dandelion_yellow", "yellow_dye");
        map.put("grass", "short_grass");
        map.put("rose_red", "red_dye");
        map.put("scute", "turtle_scute");
        map.put("zombie_pigman_spawn_egg", "zombified_piglin_spawn_egg");
    }

    static void applyFluidsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyFluidsMap(map);
        putSame(map, "empty");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1122PlatformImpl.applyEntitiesMap(map);
        removeAll(map,
                "Fishing Hook", "command_block_minecart", "commandblock_minecart", "ender_crystal", "evocation_fangs", "evocation_illager", "eye_of_ender_signal", "fireworks_rocket",
                "illusion_illager", "iron_golem", "snowman", "villager_golem", "vindication_illager", "xp_bottle", "xp_orb", "zombified_piglin"
        );
        putSame(map,
                "cod", "dolphin", "drowned", "lightning_bolt", "phantom", "player", "pufferfish", "salmon",
                "trident", "tropical_fish", "turtle"
        );
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applySoundsMap(map);
        removeAll(map,
                "block.cloth.break", "block.cloth.fall", "block.cloth.hit", "block.cloth.place", "block.cloth.step", "block.enderchest.close", "block.enderchest.open", "block.metal_pressureplate.click_off",
                "block.metal_pressureplate.click_on", "block.note.basedrum", "block.note.bass", "block.note.bell", "block.note.chime", "block.note.flute", "block.note.guitar", "block.note.harp",
                "block.note.hat", "block.note.pling", "block.note.snare", "block.note.xylophone", "block.slime.break", "block.slime.fall", "block.slime.hit", "block.slime.place",
                "block.slime.step", "block.stone_pressureplate.click_off", "block.stone_pressureplate.click_on", "block.waterlily.place", "block.wood_button.click_off", "block.wood_button.click_on", "block.wood_pressureplate.click_off", "block.wood_pressureplate.click_on",
                "entity.armorstand.break", "entity.armorstand.fall", "entity.armorstand.hit", "entity.armorstand.place", "entity.bobber.retrieve", "entity.bobber.splash", "entity.bobber.throw", "entity.enderdragon.ambient",
                "entity.enderdragon.death", "entity.enderdragon.flap", "entity.enderdragon.growl", "entity.enderdragon.hurt", "entity.enderdragon.shoot", "entity.enderdragon_fireball.explode", "entity.endereye.death", "entity.endereye.launch",
                "entity.endermen.ambient", "entity.endermen.death", "entity.endermen.hurt", "entity.endermen.scream", "entity.endermen.stare", "entity.endermen.teleport", "entity.enderpearl.throw", "entity.evocation_fangs.attack",
                "entity.evocation_illager.ambient", "entity.evocation_illager.cast_spell", "entity.evocation_illager.death", "entity.evocation_illager.hurt", "entity.evocation_illager.prepare_attack", "entity.evocation_illager.prepare_summon", "entity.evocation_illager.prepare_wololo", "entity.firework.blast",
                "entity.firework.blast_far", "entity.firework.large_blast", "entity.firework.large_blast_far", "entity.firework.launch", "entity.firework.shoot", "entity.firework.twinkle", "entity.firework.twinkle_far", "entity.illusion_illager.ambient",
                "entity.illusion_illager.cast_spell", "entity.illusion_illager.death", "entity.illusion_illager.hurt", "entity.illusion_illager.mirror_move", "entity.illusion_illager.prepare_blindness", "entity.illusion_illager.prepare_mirror", "entity.irongolem.attack", "entity.irongolem.death",
                "entity.irongolem.hurt", "entity.irongolem.step", "entity.itemframe.add_item", "entity.itemframe.break", "entity.itemframe.place", "entity.itemframe.remove_item", "entity.itemframe.rotate_item", "entity.leashknot.break",
                "entity.leashknot.place", "entity.lightning.impact", "entity.lightning.thunder", "entity.lingeringpotion.throw", "entity.magmacube.death", "entity.magmacube.hurt", "entity.magmacube.jump", "entity.magmacube.squish",
                "entity.parrot.imitate.enderdragon", "entity.parrot.imitate.evocation_illager", "entity.parrot.imitate.illusion_illager", "entity.parrot.imitate.magmacube"
        );
        removeAll(map,
                "entity.parrot.imitate.vindication_illager", "entity.polar_bear.baby_ambient", "entity.small_magmacube.death", "entity.small_magmacube.hurt", "entity.small_magmacube.squish", "entity.small_slime.death", "entity.small_slime.hurt", "entity.small_slime.jump",
                "entity.small_slime.squish", "entity.snowman.ambient", "entity.snowman.death", "entity.snowman.hurt", "entity.snowman.shoot", "entity.villager.trading", "entity.vindication_illager.ambient", "entity.vindication_illager.death",
                "entity.vindication_illager.hurt", "entity.zombie.attack_door_wood", "entity.zombie.break_door_wood", "entity.zombie_pig.ambient", "entity.zombie_pig.angry", "entity.zombie_pig.death", "entity.zombie_pig.hurt", "entity.zombified_piglin.ambient",
                "entity.zombified_piglin.angry", "entity.zombified_piglin.death", "entity.zombified_piglin.hurt", "record.11", "record.13", "record.blocks", "record.cat", "record.chirp",
                "record.far", "record.mall", "record.mellohi", "record.stal", "record.strad", "record.wait", "record.ward"
        );
        putSame(map,
                "ambient.underwater.enter", "ambient.underwater.exit", "ambient.underwater.loop", "ambient.underwater.loop.additions", "ambient.underwater.loop.additions.rare", "ambient.underwater.loop.additions.ultra_rare", "block.beacon.activate", "block.beacon.ambient",
                "block.beacon.deactivate", "block.beacon.power_select", "block.bubble_column.bubble_pop", "block.bubble_column.upwards_ambient", "block.bubble_column.upwards_inside", "block.bubble_column.whirlpool_ambient", "block.bubble_column.whirlpool_inside", "block.conduit.activate",
                "block.conduit.ambient", "block.conduit.ambient.short", "block.conduit.attack.target", "block.conduit.deactivate", "block.coral_block.break", "block.coral_block.fall", "block.coral_block.hit", "block.coral_block.place",
                "block.coral_block.step", "block.pumpkin.carve", "block.wet_grass.break", "block.wet_grass.fall", "block.wet_grass.hit", "block.wet_grass.place", "block.wet_grass.step", "entity.cod.ambient",
                "entity.cod.death", "entity.cod.flop", "entity.cod.hurt", "entity.dolphin.ambient", "entity.dolphin.ambient_water", "entity.dolphin.attack", "entity.dolphin.death", "entity.dolphin.eat",
                "entity.dolphin.hurt", "entity.dolphin.jump", "entity.dolphin.play", "entity.dolphin.splash", "entity.dolphin.swim", "entity.drowned.ambient", "entity.drowned.ambient_water", "entity.drowned.death",
                "entity.drowned.death_water", "entity.drowned.hurt", "entity.drowned.hurt_water", "entity.drowned.shoot", "entity.drowned.step", "entity.drowned.swim", "entity.fish.swim", "entity.husk.converted_to_zombie",
                "entity.parrot.imitate.drowned", "entity.parrot.imitate.phantom", "entity.phantom.ambient", "entity.phantom.bite", "entity.phantom.death", "entity.phantom.flap", "entity.phantom.hurt", "entity.phantom.swoop",
                "entity.player.splash.high_speed", "entity.puffer_fish.ambient", "entity.puffer_fish.blow_out", "entity.puffer_fish.blow_up", "entity.puffer_fish.death", "entity.puffer_fish.flop", "entity.puffer_fish.hurt", "entity.puffer_fish.sting",
                "entity.salmon.ambient", "entity.salmon.death", "entity.salmon.flop", "entity.salmon.hurt", "entity.skeleton_horse.ambient_water", "entity.skeleton_horse.gallop_water", "entity.skeleton_horse.jump_water", "entity.skeleton_horse.step_water",
                "entity.skeleton_horse.swim", "entity.squid.squirt", "entity.tropical_fish.ambient", "entity.tropical_fish.death", "entity.tropical_fish.flop", "entity.tropical_fish.hurt", "entity.turtle.ambient_land", "entity.turtle.death",
                "entity.turtle.death_baby", "entity.turtle.egg_break", "entity.turtle.egg_crack", "entity.turtle.egg_hatch", "entity.turtle.hurt", "entity.turtle.hurt_baby", "entity.turtle.lay_egg", "entity.turtle.shamble",
                "entity.turtle.shamble_baby", "entity.turtle.swim", "entity.zombie.converted_to_drowned", "entity.zombie.destroy_egg"
        );
        putSame(map,
                "item.armor.equip_turtle", "item.axe.strip", "item.bucket.empty_fish", "item.bucket.fill_fish", "item.trident.hit", "item.trident.hit_ground", "item.trident.return", "item.trident.riptide_1",
                "item.trident.riptide_2", "item.trident.riptide_3", "item.trident.throw", "item.trident.thunder", "music.under_water"
        );
        map.put("entity.zombie_pigman.ambient", "entity.zombified_piglin.ambient");
        map.put("entity.zombie_pigman.angry", "entity.zombified_piglin.angry");
        map.put("entity.zombie_pigman.death", "entity.zombified_piglin.death");
        map.put("entity.zombie_pigman.hurt", "entity.zombified_piglin.hurt");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyParticlesMap(map);
        removeAll(map,
                "angryVillager", "blockcrack", "blockdust", "damageIndicator", "depthsuspend", "dragonbreath", "dripLava", "dripWater",
                "droplet", "enchantmenttable", "endRod", "explode", "fallingdust", "fireworksSpark", "happyVillager", "hugeexplosion",
                "iconcrack", "instantSpell", "largeexplode", "largesmoke", "magicCrit", "mobSpell", "mobappearance", "reddust",
                "slime", "snowballpoof", "spell", "suspended", "sweepAttack", "totem", "townaura", "wake",
                "witchMagic"
        );
        putSame(map, "bubble_column_up", "bubble_pop", "current_down", "dolphin", "nautilus", "squid_ink");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1122PlatformImpl.applyLootsMap(map);
        removeAll(map,
                "blocks/dirt_path", "blocks/oak_sign", "blocks/short_grass", "blocks/smooth_stone_slab", "blocks/water_cauldron", "chests/village/village_weaponsmith", "entities/evocation_illager", "entities/mooshroom",
                "entities/sheep/silver", "entities/snowman", "entities/vindication_illager", "entities/zombified_piglin"
        );
        putSame(map,
                "blocks/acacia_button", "blocks/acacia_pressure_plate", "blocks/acacia_trapdoor", "blocks/attached_melon_stem", "blocks/attached_pumpkin_stem", "blocks/birch_button", "blocks/birch_pressure_plate", "blocks/birch_trapdoor",
                "blocks/black_banner", "blocks/black_bed", "blocks/blue_banner", "blocks/blue_bed", "blocks/blue_ice", "blocks/brain_coral", "blocks/brain_coral_block", "blocks/brain_coral_fan",
                "blocks/brown_banner", "blocks/brown_bed", "blocks/bubble_coral", "blocks/bubble_coral_block", "blocks/bubble_coral_fan", "blocks/conduit", "blocks/cyan_banner", "blocks/cyan_bed",
                "blocks/dark_oak_button", "blocks/dark_oak_pressure_plate", "blocks/dark_oak_trapdoor", "blocks/dark_prismarine_slab", "blocks/dark_prismarine_stairs", "blocks/dead_brain_coral_block", "blocks/dead_brain_coral_fan", "blocks/dead_bubble_coral_block",
                "blocks/dead_bubble_coral_fan", "blocks/dead_fire_coral_block", "blocks/dead_fire_coral_fan", "blocks/dead_horn_coral_block", "blocks/dead_horn_coral_fan", "blocks/dead_tube_coral_block", "blocks/dead_tube_coral_fan", "blocks/dragon_head",
                "blocks/dried_kelp_block", "blocks/fire_coral", "blocks/fire_coral_block", "blocks/fire_coral_fan", "blocks/gray_banner", "blocks/gray_bed", "blocks/green_banner", "blocks/green_bed",
                "blocks/horn_coral", "blocks/horn_coral_block", "blocks/horn_coral_fan", "blocks/jungle_button", "blocks/jungle_pressure_plate", "blocks/jungle_trapdoor", "blocks/kelp", "blocks/kelp_plant",
                "blocks/light_blue_banner", "blocks/light_blue_bed", "blocks/light_gray_banner", "blocks/light_gray_bed", "blocks/lime_banner", "blocks/lime_bed", "blocks/magenta_banner", "blocks/magenta_bed",
                "blocks/orange_banner", "blocks/orange_bed", "blocks/pink_banner", "blocks/pink_bed", "blocks/potted_allium", "blocks/potted_azure_bluet", "blocks/potted_blue_orchid", "blocks/potted_orange_tulip",
                "blocks/potted_oxeye_daisy", "blocks/potted_pink_tulip", "blocks/potted_red_tulip", "blocks/potted_white_tulip", "blocks/prismarine_brick_slab", "blocks/prismarine_brick_stairs", "blocks/prismarine_slab", "blocks/prismarine_stairs",
                "blocks/pumpkin", "blocks/purple_banner", "blocks/purple_bed", "blocks/purple_shulker_box", "blocks/red_banner", "blocks/sea_pickle", "blocks/seagrass", "blocks/spruce_button",
                "blocks/spruce_pressure_plate", "blocks/spruce_trapdoor", "blocks/stone_slab", "blocks/stripped_acacia_log", "blocks/stripped_acacia_wood", "blocks/stripped_birch_log", "blocks/stripped_birch_wood", "blocks/stripped_dark_oak_log",
                "blocks/stripped_dark_oak_wood", "blocks/stripped_jungle_log", "blocks/stripped_jungle_wood", "blocks/stripped_oak_log"
        );
        putSame(map,
                "blocks/stripped_oak_wood", "blocks/stripped_spruce_log", "blocks/stripped_spruce_wood", "blocks/tall_seagrass", "blocks/tube_coral", "blocks/tube_coral_block", "blocks/tube_coral_fan", "blocks/turtle_egg",
                "blocks/white_bed", "blocks/yellow_banner", "blocks/yellow_bed", "chests/buried_treasure", "chests/shipwreck_map", "chests/shipwreck_supply", "chests/shipwreck_treasure", "chests/underwater_ruin_big",
                "chests/underwater_ruin_small", "entities/cod", "entities/dolphin", "entities/drowned", "entities/phantom", "entities/pufferfish", "entities/salmon", "entities/tropical_fish",
                "entities/turtle"
        );
        map.put("blocks/grass", "blocks/short_grass");
        map.put("blocks/grass_path", "blocks/dirt_path");
        map.put("blocks/sign", "blocks/oak_sign");
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1102PlatformImpl.applyBiomesMap(map);
        removeAll(map,
                "nether_wastes", "old_growth_birch_forest", "old_growth_pine_taiga", "old_growth_spruce_taiga", "snowy_plains", "sparse_jungle", "stony_shore", "windswept_forest",
                "windswept_gravelly_hills", "windswept_hills", "windswept_savanna", "wooded_badlands"
        );
        putSame(map,
                "cold_ocean", "deep_cold_ocean", "deep_frozen_ocean", "deep_lukewarm_ocean", "end_barrens", "end_highlands", "end_midlands", "lukewarm_ocean",
                "small_end_islands", "warm_ocean"
        );
        map.put("deep_warm_ocean", "warm_ocean");
        map.put("nether", "nether_wastes");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyStructuresMap(map);
        putSame(map, "buried_treasure", "ocean_ruin_cold", "ocean_ruin_warm", "shipwreck", "shipwreck_beached", "village_desert", "village_savanna", "village_taiga");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applyCommandsMap(map);
        putSame(map, "bossbar", "data", "datapack", "experience", "tag", "team");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applyDataMap(map);
        putSame(map,
                "acacia_button/face", "acacia_button/facing", "acacia_button/powered", "acacia_door/facing", "acacia_door/half", "acacia_door/hinge", "acacia_door/open", "acacia_door/powered",
                "acacia_fence/east", "acacia_fence/north", "acacia_fence/south", "acacia_fence/waterlogged", "acacia_fence/west", "acacia_fence_gate/facing", "acacia_fence_gate/in_wall", "acacia_fence_gate/open",
                "acacia_fence_gate/powered", "acacia_leaves/distance", "acacia_leaves/persistent", "acacia_log/axis", "acacia_pressure_plate/powered", "acacia_sapling/stage", "acacia_slab/type", "acacia_slab/waterlogged",
                "acacia_stairs/facing", "acacia_stairs/half", "acacia_stairs/shape", "acacia_stairs/waterlogged", "acacia_trapdoor/facing", "acacia_trapdoor/half", "acacia_trapdoor/open", "acacia_trapdoor/powered",
                "acacia_trapdoor/waterlogged", "acacia_wood/axis", "activator_rail/powered", "activator_rail/shape", "anvil/facing", "attached_melon_stem/facing", "attached_pumpkin_stem/facing", "beetroots/age",
                "birch_button/face", "birch_button/facing", "birch_button/powered", "birch_door/facing", "birch_door/half", "birch_door/hinge", "birch_door/open", "birch_door/powered",
                "birch_fence/east", "birch_fence/north", "birch_fence/south", "birch_fence/waterlogged", "birch_fence/west", "birch_fence_gate/facing", "birch_fence_gate/in_wall", "birch_fence_gate/open",
                "birch_fence_gate/powered", "birch_leaves/distance", "birch_leaves/persistent", "birch_log/axis", "birch_pressure_plate/powered", "birch_sapling/stage", "birch_slab/type", "birch_slab/waterlogged",
                "birch_stairs/facing", "birch_stairs/half", "birch_stairs/shape", "birch_stairs/waterlogged", "birch_trapdoor/facing", "birch_trapdoor/half", "birch_trapdoor/open", "birch_trapdoor/powered",
                "birch_trapdoor/waterlogged", "birch_wood/axis", "black_banner/rotation", "black_bed/facing", "black_bed/occupied", "black_bed/part", "black_glazed_terracotta/facing", "black_shulker_box/facing",
                "black_stained_glass_pane/east", "black_stained_glass_pane/north", "black_stained_glass_pane/south", "black_stained_glass_pane/waterlogged", "black_stained_glass_pane/west", "black_wall_banner/facing", "blue_banner/rotation", "blue_bed/facing",
                "blue_bed/occupied", "blue_bed/part", "blue_glazed_terracotta/facing", "blue_shulker_box/facing", "blue_stained_glass_pane/east", "blue_stained_glass_pane/north", "blue_stained_glass_pane/south", "blue_stained_glass_pane/waterlogged",
                "blue_stained_glass_pane/west", "blue_wall_banner/facing", "bone_block/axis", "brain_coral_fan/waterlogged"
        );
        putSame(map,
                "brain_coral_wall_fan/facing", "brain_coral_wall_fan/waterlogged", "brewing_stand/has_bottle_0", "brewing_stand/has_bottle_1", "brewing_stand/has_bottle_2", "brick_slab/type", "brick_slab/waterlogged", "brick_stairs/facing",
                "brick_stairs/half", "brick_stairs/shape", "brick_stairs/waterlogged", "brown_banner/rotation", "brown_bed/facing", "brown_bed/occupied", "brown_bed/part", "brown_glazed_terracotta/facing",
                "brown_mushroom_block/down", "brown_mushroom_block/east", "brown_mushroom_block/north", "brown_mushroom_block/south", "brown_mushroom_block/up", "brown_mushroom_block/west", "brown_shulker_box/facing", "brown_stained_glass_pane/east",
                "brown_stained_glass_pane/north", "brown_stained_glass_pane/south", "brown_stained_glass_pane/waterlogged", "brown_stained_glass_pane/west", "brown_wall_banner/facing", "bubble_column/drag", "bubble_coral_fan/waterlogged", "bubble_coral_wall_fan/facing",
                "bubble_coral_wall_fan/waterlogged", "cactus/age", "cake/bites", "carrots/age", "carved_pumpkin/facing", "chain_command_block/conditional", "chain_command_block/facing", "chest/facing",
                "chest/type", "chest/waterlogged", "chipped_anvil/facing", "chorus_flower/age", "chorus_plant/down", "chorus_plant/east", "chorus_plant/north", "chorus_plant/south",
                "chorus_plant/up", "chorus_plant/west", "cobblestone_slab/type", "cobblestone_slab/waterlogged", "cobblestone_stairs/facing", "cobblestone_stairs/half", "cobblestone_stairs/shape", "cobblestone_stairs/waterlogged",
                "cobblestone_wall/up", "cobblestone_wall/waterlogged", "cocoa/age", "cocoa/facing", "command_block/conditional", "command_block/facing", "comparator/facing", "comparator/mode",
                "comparator/powered", "creeper_head/rotation", "creeper_wall_head/facing", "cyan_banner/rotation", "cyan_bed/facing", "cyan_bed/occupied", "cyan_bed/part", "cyan_glazed_terracotta/facing",
                "cyan_shulker_box/facing", "cyan_stained_glass_pane/east", "cyan_stained_glass_pane/north", "cyan_stained_glass_pane/south", "cyan_stained_glass_pane/waterlogged", "cyan_stained_glass_pane/west", "cyan_wall_banner/facing", "damaged_anvil/facing",
                "dark_oak_button/face", "dark_oak_button/facing", "dark_oak_button/powered", "dark_oak_door/facing", "dark_oak_door/half", "dark_oak_door/hinge", "dark_oak_door/open", "dark_oak_door/powered",
                "dark_oak_fence/east", "dark_oak_fence/north", "dark_oak_fence/south", "dark_oak_fence/waterlogged", "dark_oak_fence/west", "dark_oak_fence_gate/facing", "dark_oak_fence_gate/in_wall", "dark_oak_fence_gate/open",
                "dark_oak_fence_gate/powered", "dark_oak_leaves/distance", "dark_oak_leaves/persistent", "dark_oak_log/axis"
        );
        putSame(map,
                "dark_oak_pressure_plate/powered", "dark_oak_sapling/stage", "dark_oak_slab/type", "dark_oak_slab/waterlogged", "dark_oak_stairs/facing", "dark_oak_stairs/half", "dark_oak_stairs/shape", "dark_oak_stairs/waterlogged",
                "dark_oak_trapdoor/facing", "dark_oak_trapdoor/half", "dark_oak_trapdoor/open", "dark_oak_trapdoor/powered", "dark_oak_trapdoor/waterlogged", "dark_oak_wood/axis", "dark_prismarine_slab/type", "dark_prismarine_slab/waterlogged",
                "dark_prismarine_stairs/facing", "dark_prismarine_stairs/half", "dark_prismarine_stairs/shape", "dark_prismarine_stairs/waterlogged", "daylight_detector/inverted", "daylight_detector/power", "dead_brain_coral_fan/waterlogged", "dead_brain_coral_wall_fan/facing",
                "dead_brain_coral_wall_fan/waterlogged", "dead_bubble_coral_fan/waterlogged", "dead_bubble_coral_wall_fan/facing", "dead_bubble_coral_wall_fan/waterlogged", "dead_fire_coral_fan/waterlogged", "dead_fire_coral_wall_fan/facing", "dead_fire_coral_wall_fan/waterlogged", "dead_horn_coral_fan/waterlogged",
                "dead_horn_coral_wall_fan/facing", "dead_horn_coral_wall_fan/waterlogged", "dead_tube_coral_fan/waterlogged", "dead_tube_coral_wall_fan/facing", "dead_tube_coral_wall_fan/waterlogged", "detector_rail/powered", "detector_rail/shape", "dispenser/facing",
                "dispenser/triggered", "dragon_head/rotation", "dragon_wall_head/facing", "dropper/facing", "dropper/triggered", "end_portal_frame/eye", "end_portal_frame/facing", "end_rod/facing",
                "ender_chest/facing", "ender_chest/waterlogged", "farmland/moisture", "fire/age", "fire/east", "fire/north", "fire/south", "fire/up",
                "fire/west", "fire_coral_fan/waterlogged", "fire_coral_wall_fan/facing", "fire_coral_wall_fan/waterlogged", "fluid/flowing_lava/falling", "fluid/flowing_lava/level", "fluid/flowing_water/falling", "fluid/flowing_water/level",
                "fluid/lava/falling", "fluid/water/falling", "frosted_ice/age", "furnace/facing", "furnace/lit", "glass_pane/east", "glass_pane/north", "glass_pane/south",
                "glass_pane/waterlogged", "glass_pane/west", "grass_block/snowy", "gray_banner/rotation", "gray_bed/facing", "gray_bed/occupied", "gray_bed/part", "gray_glazed_terracotta/facing",
                "gray_shulker_box/facing", "gray_stained_glass_pane/east", "gray_stained_glass_pane/north", "gray_stained_glass_pane/south", "gray_stained_glass_pane/waterlogged", "gray_stained_glass_pane/west", "gray_wall_banner/facing", "green_banner/rotation",
                "green_bed/facing", "green_bed/occupied", "green_bed/part", "green_glazed_terracotta/facing", "green_shulker_box/facing", "green_stained_glass_pane/east", "green_stained_glass_pane/north", "green_stained_glass_pane/south",
                "green_stained_glass_pane/waterlogged", "green_stained_glass_pane/west", "green_wall_banner/facing", "hay_block/axis"
        );
        putSame(map,
                "heavy_weighted_pressure_plate/power", "hopper/enabled", "hopper/facing", "horn_coral_fan/waterlogged", "horn_coral_wall_fan/facing", "horn_coral_wall_fan/waterlogged", "iron_bars/east", "iron_bars/north",
                "iron_bars/south", "iron_bars/waterlogged", "iron_bars/west", "iron_door/facing", "iron_door/half", "iron_door/hinge", "iron_door/open", "iron_door/powered",
                "iron_trapdoor/facing", "iron_trapdoor/half", "iron_trapdoor/open", "iron_trapdoor/powered", "iron_trapdoor/waterlogged", "jack_o_lantern/facing", "jukebox/has_record", "jungle_button/face",
                "jungle_button/facing", "jungle_button/powered", "jungle_door/facing", "jungle_door/half", "jungle_door/hinge", "jungle_door/open", "jungle_door/powered", "jungle_fence/east",
                "jungle_fence/north", "jungle_fence/south", "jungle_fence/waterlogged", "jungle_fence/west", "jungle_fence_gate/facing", "jungle_fence_gate/in_wall", "jungle_fence_gate/open", "jungle_fence_gate/powered",
                "jungle_leaves/distance", "jungle_leaves/persistent", "jungle_log/axis", "jungle_pressure_plate/powered", "jungle_sapling/stage", "jungle_slab/type", "jungle_slab/waterlogged", "jungle_stairs/facing",
                "jungle_stairs/half", "jungle_stairs/shape", "jungle_stairs/waterlogged", "jungle_trapdoor/facing", "jungle_trapdoor/half", "jungle_trapdoor/open", "jungle_trapdoor/powered", "jungle_trapdoor/waterlogged",
                "jungle_wood/axis", "kelp/age", "ladder/facing", "ladder/waterlogged", "large_fern/half", "lava/level", "lever/face", "lever/facing",
                "lever/powered", "light_blue_banner/rotation", "light_blue_bed/facing", "light_blue_bed/occupied", "light_blue_bed/part", "light_blue_glazed_terracotta/facing", "light_blue_shulker_box/facing", "light_blue_stained_glass_pane/east",
                "light_blue_stained_glass_pane/north", "light_blue_stained_glass_pane/south", "light_blue_stained_glass_pane/waterlogged", "light_blue_stained_glass_pane/west", "light_blue_wall_banner/facing", "light_gray_banner/rotation", "light_gray_bed/facing", "light_gray_bed/occupied",
                "light_gray_bed/part", "light_gray_glazed_terracotta/facing", "light_gray_shulker_box/facing", "light_gray_stained_glass_pane/east", "light_gray_stained_glass_pane/north", "light_gray_stained_glass_pane/south", "light_gray_stained_glass_pane/waterlogged", "light_gray_stained_glass_pane/west",
                "light_gray_wall_banner/facing", "light_weighted_pressure_plate/power", "lilac/half", "lime_banner/rotation", "lime_bed/facing", "lime_bed/occupied", "lime_bed/part", "lime_glazed_terracotta/facing",
                "lime_shulker_box/facing", "lime_stained_glass_pane/east", "lime_stained_glass_pane/north", "lime_stained_glass_pane/south"
        );
        putSame(map,
                "lime_stained_glass_pane/waterlogged", "lime_stained_glass_pane/west", "lime_wall_banner/facing", "magenta_banner/rotation", "magenta_bed/facing", "magenta_bed/occupied", "magenta_bed/part", "magenta_glazed_terracotta/facing",
                "magenta_shulker_box/facing", "magenta_stained_glass_pane/east", "magenta_stained_glass_pane/north", "magenta_stained_glass_pane/south", "magenta_stained_glass_pane/waterlogged", "magenta_stained_glass_pane/west", "magenta_wall_banner/facing", "melon_stem/age",
                "mossy_cobblestone_wall/up", "mossy_cobblestone_wall/waterlogged", "moving_piston/facing", "moving_piston/type", "mushroom_stem/down", "mushroom_stem/east", "mushroom_stem/north", "mushroom_stem/south",
                "mushroom_stem/up", "mushroom_stem/west", "mycelium/snowy", "nether_brick_fence/east", "nether_brick_fence/north", "nether_brick_fence/south", "nether_brick_fence/waterlogged", "nether_brick_fence/west",
                "nether_brick_slab/type", "nether_brick_slab/waterlogged", "nether_brick_stairs/facing", "nether_brick_stairs/half", "nether_brick_stairs/shape", "nether_brick_stairs/waterlogged", "nether_portal/axis", "nether_wart/age",
                "note_block/instrument", "note_block/note", "note_block/powered", "oak_button/face", "oak_button/facing", "oak_button/powered", "oak_door/facing", "oak_door/half",
                "oak_door/hinge", "oak_door/open", "oak_door/powered", "oak_fence/east", "oak_fence/north", "oak_fence/south", "oak_fence/waterlogged", "oak_fence/west",
                "oak_fence_gate/facing", "oak_fence_gate/in_wall", "oak_fence_gate/open", "oak_fence_gate/powered", "oak_leaves/distance", "oak_leaves/persistent", "oak_log/axis", "oak_pressure_plate/powered",
                "oak_sapling/stage", "oak_slab/type", "oak_slab/waterlogged", "oak_stairs/facing", "oak_stairs/half", "oak_stairs/shape", "oak_stairs/waterlogged", "oak_trapdoor/facing",
                "oak_trapdoor/half", "oak_trapdoor/open", "oak_trapdoor/powered", "oak_trapdoor/waterlogged", "oak_wood/axis", "observer/facing", "observer/powered", "orange_banner/rotation",
                "orange_bed/facing", "orange_bed/occupied", "orange_bed/part", "orange_glazed_terracotta/facing", "orange_shulker_box/facing", "orange_stained_glass_pane/east", "orange_stained_glass_pane/north", "orange_stained_glass_pane/south",
                "orange_stained_glass_pane/waterlogged", "orange_stained_glass_pane/west", "orange_wall_banner/facing", "peony/half", "petrified_oak_slab/type", "petrified_oak_slab/waterlogged", "pink_banner/rotation", "pink_bed/facing",
                "pink_bed/occupied", "pink_bed/part", "pink_glazed_terracotta/facing", "pink_shulker_box/facing"
        );
        putSame(map,
                "pink_stained_glass_pane/east", "pink_stained_glass_pane/north", "pink_stained_glass_pane/south", "pink_stained_glass_pane/waterlogged", "pink_stained_glass_pane/west", "pink_wall_banner/facing", "piston/extended", "piston/facing",
                "piston_head/facing", "piston_head/short", "piston_head/type", "player_head/rotation", "player_wall_head/facing", "podzol/snowy", "potatoes/age", "powered_rail/powered",
                "powered_rail/shape", "prismarine_brick_slab/type", "prismarine_brick_slab/waterlogged", "prismarine_brick_stairs/facing", "prismarine_brick_stairs/half", "prismarine_brick_stairs/shape", "prismarine_brick_stairs/waterlogged", "prismarine_slab/type",
                "prismarine_slab/waterlogged", "prismarine_stairs/facing", "prismarine_stairs/half", "prismarine_stairs/shape", "prismarine_stairs/waterlogged", "pumpkin_stem/age", "purple_banner/rotation", "purple_bed/facing",
                "purple_bed/occupied", "purple_bed/part", "purple_glazed_terracotta/facing", "purple_shulker_box/facing", "purple_stained_glass_pane/east", "purple_stained_glass_pane/north", "purple_stained_glass_pane/south", "purple_stained_glass_pane/waterlogged",
                "purple_stained_glass_pane/west", "purple_wall_banner/facing", "purpur_pillar/axis", "purpur_slab/type", "purpur_slab/waterlogged", "purpur_stairs/facing", "purpur_stairs/half", "purpur_stairs/shape",
                "purpur_stairs/waterlogged", "quartz_pillar/axis", "quartz_slab/type", "quartz_slab/waterlogged", "quartz_stairs/facing", "quartz_stairs/half", "quartz_stairs/shape", "quartz_stairs/waterlogged",
                "rail/shape", "red_banner/rotation", "red_bed/facing", "red_bed/occupied", "red_bed/part", "red_glazed_terracotta/facing", "red_mushroom_block/down", "red_mushroom_block/east",
                "red_mushroom_block/north", "red_mushroom_block/south", "red_mushroom_block/up", "red_mushroom_block/west", "red_sandstone_slab/type", "red_sandstone_slab/waterlogged", "red_sandstone_stairs/facing", "red_sandstone_stairs/half",
                "red_sandstone_stairs/shape", "red_sandstone_stairs/waterlogged", "red_shulker_box/facing", "red_stained_glass_pane/east", "red_stained_glass_pane/north", "red_stained_glass_pane/south", "red_stained_glass_pane/waterlogged", "red_stained_glass_pane/west",
                "red_wall_banner/facing", "redstone_lamp/lit", "redstone_ore/lit", "redstone_torch/lit", "redstone_wall_torch/facing", "redstone_wall_torch/lit", "redstone_wire/east", "redstone_wire/north",
                "redstone_wire/power", "redstone_wire/south", "redstone_wire/west", "repeater/delay", "repeater/facing", "repeater/locked", "repeater/powered", "repeating_command_block/conditional",
                "repeating_command_block/facing", "rose_bush/half", "sandstone_slab/type", "sandstone_slab/waterlogged"
        );
        putSame(map,
                "sandstone_stairs/facing", "sandstone_stairs/half", "sandstone_stairs/shape", "sandstone_stairs/waterlogged", "sea_pickle/pickles", "sea_pickle/waterlogged", "shulker_box/facing", "skeleton_skull/rotation",
                "skeleton_wall_skull/facing", "snow/layers", "spruce_button/face", "spruce_button/facing", "spruce_button/powered", "spruce_door/facing", "spruce_door/half", "spruce_door/hinge",
                "spruce_door/open", "spruce_door/powered", "spruce_fence/east", "spruce_fence/north", "spruce_fence/south", "spruce_fence/waterlogged", "spruce_fence/west", "spruce_fence_gate/facing",
                "spruce_fence_gate/in_wall", "spruce_fence_gate/open", "spruce_fence_gate/powered", "spruce_leaves/distance", "spruce_leaves/persistent", "spruce_log/axis", "spruce_pressure_plate/powered", "spruce_sapling/stage",
                "spruce_slab/type", "spruce_slab/waterlogged", "spruce_stairs/facing", "spruce_stairs/half", "spruce_stairs/shape", "spruce_stairs/waterlogged", "spruce_trapdoor/facing", "spruce_trapdoor/half",
                "spruce_trapdoor/open", "spruce_trapdoor/powered", "spruce_trapdoor/waterlogged", "spruce_wood/axis", "sticky_piston/extended", "sticky_piston/facing", "stone_brick_slab/type", "stone_brick_slab/waterlogged",
                "stone_brick_stairs/facing", "stone_brick_stairs/half", "stone_brick_stairs/shape", "stone_brick_stairs/waterlogged", "stone_button/face", "stone_button/facing", "stone_button/powered", "stone_pressure_plate/powered",
                "stone_slab/type", "stone_slab/waterlogged", "stripped_acacia_log/axis", "stripped_acacia_wood/axis", "stripped_birch_log/axis", "stripped_birch_wood/axis", "stripped_dark_oak_log/axis", "stripped_dark_oak_wood/axis",
                "stripped_jungle_log/axis", "stripped_jungle_wood/axis", "stripped_oak_log/axis", "stripped_oak_wood/axis", "stripped_spruce_log/axis", "stripped_spruce_wood/axis", "structure_block/mode", "sugar_cane/age",
                "sunflower/half", "tall_grass/half", "tall_seagrass/half", "trapped_chest/facing", "trapped_chest/type", "trapped_chest/waterlogged", "tripwire/attached", "tripwire/disarmed",
                "tripwire/east", "tripwire/north", "tripwire/powered", "tripwire/south", "tripwire/west", "tripwire_hook/attached", "tripwire_hook/facing", "tripwire_hook/powered",
                "tube_coral_fan/waterlogged", "tube_coral_wall_fan/facing", "tube_coral_wall_fan/waterlogged", "turtle_egg/eggs", "turtle_egg/hatch", "vine/east", "vine/north", "vine/south",
                "vine/up", "vine/west", "wall_torch/facing", "water/level"
        );
        putSame(map,
                "wheat/age", "white_banner/rotation", "white_bed/facing", "white_bed/occupied", "white_bed/part", "white_glazed_terracotta/facing", "white_shulker_box/facing", "white_stained_glass_pane/east",
                "white_stained_glass_pane/north", "white_stained_glass_pane/south", "white_stained_glass_pane/waterlogged", "white_stained_glass_pane/west", "white_wall_banner/facing", "wither_skeleton_skull/rotation", "wither_skeleton_wall_skull/facing", "yellow_banner/rotation",
                "yellow_bed/facing", "yellow_bed/occupied", "yellow_bed/part", "yellow_glazed_terracotta/facing", "yellow_shulker_box/facing", "yellow_stained_glass_pane/east", "yellow_stained_glass_pane/north", "yellow_stained_glass_pane/south",
                "yellow_stained_glass_pane/waterlogged", "yellow_stained_glass_pane/west", "yellow_wall_banner/facing", "zombie_head/rotation", "zombie_wall_head/facing"
        );
        map.put("flowing_lava/falling", "fluid/flowing_lava/falling");
        map.put("flowing_lava/level", "fluid/flowing_lava/level");
        map.put("flowing_water/falling", "fluid/flowing_water/falling");
        map.put("flowing_water/level", "fluid/flowing_water/level");
        map.put("lava/falling", "fluid/lava/falling");
        map.put("sign/rotation", "oak_sign/rotation");
        map.put("sign/waterlogged", "oak_sign/waterlogged");
        map.put("wall_sign/facing", "oak_wall_sign/facing");
        map.put("wall_sign/waterlogged", "oak_wall_sign/waterlogged");
        map.put("water/falling", "fluid/water/falling");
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

    static class BlocksImpl extends Minecraft1122PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaButton() {
            return get("acacia_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaPressurePlate() {
            return get("acacia_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaTrapdoor() {
            return get("acacia_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> attachedMelonStem() {
            return get("attached_melon_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> attachedPumpkinStem() {
            return get("attached_pumpkin_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchButton() {
            return get("birch_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchPressurePlate() {
            return get("birch_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchTrapdoor() {
            return get("birch_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackBanner() {
            return get("black_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackBed() {
            return get("black_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackWallBanner() {
            return get("black_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueBanner() {
            return get("blue_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueBed() {
            return get("blue_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueIce() {
            return get("blue_ice");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueWallBanner() {
            return get("blue_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brainCoral() {
            return get("brain_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brainCoralBlock() {
            return get("brain_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brainCoralFan() {
            return get("brain_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brainCoralWallFan() {
            return get("brain_coral_wall_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownBanner() {
            return get("brown_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownBed() {
            return get("brown_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownWallBanner() {
            return get("brown_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bubbleColumn() {
            return get("bubble_column");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bubbleCoral() {
            return get("bubble_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bubbleCoralBlock() {
            return get("bubble_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bubbleCoralFan() {
            return get("bubble_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bubbleCoralWallFan() {
            return get("bubble_coral_wall_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> caveAir() {
            return get("cave_air");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> conduit() {
            return get("conduit");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> creeperWallHead() {
            return get("creeper_wall_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanBanner() {
            return get("cyan_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanBed() {
            return get("cyan_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanWallBanner() {
            return get("cyan_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakButton() {
            return get("dark_oak_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakPressurePlate() {
            return get("dark_oak_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakTrapdoor() {
            return get("dark_oak_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkPrismarineSlab() {
            return get("dark_prismarine_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkPrismarineStairs() {
            return get("dark_prismarine_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBrainCoralBlock() {
            return get("dead_brain_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBrainCoralFan() {
            return get("dead_brain_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBrainCoralWallFan() {
            return get("dead_brain_coral_wall_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBubbleCoralBlock() {
            return get("dead_bubble_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBubbleCoralFan() {
            return get("dead_bubble_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBubbleCoralWallFan() {
            return get("dead_bubble_coral_wall_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadFireCoralBlock() {
            return get("dead_fire_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadFireCoralFan() {
            return get("dead_fire_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadFireCoralWallFan() {
            return get("dead_fire_coral_wall_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadHornCoralBlock() {
            return get("dead_horn_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadHornCoralFan() {
            return get("dead_horn_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadHornCoralWallFan() {
            return get("dead_horn_coral_wall_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadTubeCoralBlock() {
            return get("dead_tube_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadTubeCoralFan() {
            return get("dead_tube_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadTubeCoralWallFan() {
            return get("dead_tube_coral_wall_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dragonHead() {
            return get("dragon_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dragonWallHead() {
            return get("dragon_wall_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> driedKelpBlock() {
            return get("dried_kelp_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> fireCoral() {
            return get("fire_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> fireCoralBlock() {
            return get("fire_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> fireCoralFan() {
            return get("fire_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> fireCoralWallFan() {
            return get("fire_coral_wall_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grass() {
            return get("short_grass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grassPath() {
            return get("dirt_path");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayBanner() {
            return get("gray_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayBed() {
            return get("gray_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayWallBanner() {
            return get("gray_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenBanner() {
            return get("green_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenBed() {
            return get("green_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenWallBanner() {
            return get("green_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> hornCoral() {
            return get("horn_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> hornCoralBlock() {
            return get("horn_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> hornCoralFan() {
            return get("horn_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> hornCoralWallFan() {
            return get("horn_coral_wall_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleButton() {
            return get("jungle_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> junglePressurePlate() {
            return get("jungle_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleTrapdoor() {
            return get("jungle_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> kelp() {
            return get("kelp");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> kelpPlant() {
            return get("kelp_plant");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueBanner() {
            return get("light_blue_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueBed() {
            return get("light_blue_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueWallBanner() {
            return get("light_blue_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayBanner() {
            return get("light_gray_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayBed() {
            return get("light_gray_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayWallBanner() {
            return get("light_gray_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeBanner() {
            return get("lime_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeBed() {
            return get("lime_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeWallBanner() {
            return get("lime_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaBanner() {
            return get("magenta_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaBed() {
            return get("magenta_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaWallBanner() {
            return get("magenta_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeBanner() {
            return get("orange_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeBed() {
            return get("orange_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeWallBanner() {
            return get("orange_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkBanner() {
            return get("pink_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkBed() {
            return get("pink_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkWallBanner() {
            return get("pink_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> playerWallHead() {
            return get("player_wall_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedAllium() {
            return get("potted_allium");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedAzureBluet() {
            return get("potted_azure_bluet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedBlueOrchid() {
            return get("potted_blue_orchid");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedOrangeTulip() {
            return get("potted_orange_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedOxeyeDaisy() {
            return get("potted_oxeye_daisy");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedPinkTulip() {
            return get("potted_pink_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedRedTulip() {
            return get("potted_red_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedWhiteTulip() {
            return get("potted_white_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> prismarineBrickSlab() {
            return get("prismarine_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> prismarineBrickStairs() {
            return get("prismarine_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> prismarineSlab() {
            return get("prismarine_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> prismarineStairs() {
            return get("prismarine_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pumpkin() {
            return get("pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleBanner() {
            return get("purple_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleBed() {
            return get("purple_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleShulkerBox() {
            return get("purple_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleWallBanner() {
            return get("purple_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redBanner() {
            return get("red_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redWallBanner() {
            return get("red_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> seaPickle() {
            return get("sea_pickle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> seagrass() {
            return get("seagrass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sign() {
            return get("oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> skeletonWallSkull() {
            return get("skeleton_wall_skull");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceButton() {
            return get("spruce_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sprucePressurePlate() {
            return get("spruce_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceTrapdoor() {
            return get("spruce_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stoneSlab() {
            return get("stone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedAcaciaLog() {
            return get("stripped_acacia_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedAcaciaWood() {
            return get("stripped_acacia_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedBirchLog() {
            return get("stripped_birch_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedBirchWood() {
            return get("stripped_birch_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedDarkOakLog() {
            return get("stripped_dark_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedDarkOakWood() {
            return get("stripped_dark_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedJungleLog() {
            return get("stripped_jungle_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedJungleWood() {
            return get("stripped_jungle_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedOakLog() {
            return get("stripped_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedOakWood() {
            return get("stripped_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedSpruceLog() {
            return get("stripped_spruce_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedSpruceWood() {
            return get("stripped_spruce_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tallSeagrass() {
            return get("tall_seagrass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tubeCoral() {
            return get("tube_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tubeCoralBlock() {
            return get("tube_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tubeCoralFan() {
            return get("tube_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tubeCoralWallFan() {
            return get("tube_coral_wall_fan");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> turtleEgg() {
            return get("turtle_egg");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> voidAir() {
            return get("void_air");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> wallSign() {
            return get("oak_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteBed() {
            return get("white_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> witherSkeletonWallSkull() {
            return get("wither_skeleton_wall_skull");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowBanner() {
            return get("yellow_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowBed() {
            return get("yellow_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowWallBanner() {
            return get("yellow_wall_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> zombieWallHead() {
            return get("zombie_wall_head");
        }

    }

    static class ItemsImpl extends Minecraft1120PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaButton() {
            return get("acacia_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaPressurePlate() {
            return get("acacia_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaTrapdoor() {
            return get("acacia_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaWood() {
            return get("acacia_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchButton() {
            return get("birch_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchPressurePlate() {
            return get("birch_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchTrapdoor() {
            return get("birch_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchWood() {
            return get("birch_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueIce() {
            return get("blue_ice");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brainCoral() {
            return get("brain_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brainCoralBlock() {
            return get("brain_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brainCoralFan() {
            return get("brain_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brainCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brain_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bubbleCoral() {
            return get("bubble_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bubbleCoralBlock() {
            return get("bubble_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bubbleCoralFan() {
            return get("bubble_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bubbleCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bubble_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cactusGreen() {
            return get("green_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> codBucket() {
            return get("cod_bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> codSpawnEgg() {
            return get("cod_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> conduit() {
            return get("conduit");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dandelionYellow() {
            return get("yellow_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakButton() {
            return get("dark_oak_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakPressurePlate() {
            return get("dark_oak_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakTrapdoor() {
            return get("dark_oak_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakWood() {
            return get("dark_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkPrismarineSlab() {
            return get("dark_prismarine_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkPrismarineStairs() {
            return get("dark_prismarine_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBrainCoralBlock() {
            return get("dead_brain_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBrainCoralFan() {
            return get("dead_brain_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBrainCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_brain_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBubbleCoralBlock() {
            return get("dead_bubble_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBubbleCoralFan() {
            return get("dead_bubble_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBubbleCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_bubble_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadFireCoralBlock() {
            return get("dead_fire_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadFireCoralFan() {
            return get("dead_fire_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadFireCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_fire_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadHornCoralBlock() {
            return get("dead_horn_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadHornCoralFan() {
            return get("dead_horn_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadHornCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_horn_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadTubeCoralBlock() {
            return get("dead_tube_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadTubeCoralFan() {
            return get("dead_tube_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadTubeCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_tube_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> debugStick() {
            return get("debug_stick");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dolphinSpawnEgg() {
            return get("dolphin_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> donkeySpawnEgg() {
            return get("donkey_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dragonHead() {
            return get("dragon_head");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> driedKelp() {
            return get("dried_kelp");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> driedKelpBlock() {
            return get("dried_kelp_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> drownedSpawnEgg() {
            return get("drowned_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> elderGuardianSpawnEgg() {
            return get("elder_guardian_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> evokerSpawnEgg() {
            return get("evoker_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fireCoral() {
            return get("fire_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fireCoralBlock() {
            return get("fire_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fireCoralFan() {
            return get("fire_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fireCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "fire_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grass() {
            return get("short_grass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grassPath() {
            return get("dirt_path");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> heartOfTheSea() {
            return get("heart_of_the_sea");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hornCoral() {
            return get("horn_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hornCoralBlock() {
            return get("horn_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hornCoralFan() {
            return get("horn_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hornCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "horn_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> huskSpawnEgg() {
            return get("husk_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleButton() {
            return get("jungle_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> junglePressurePlate() {
            return get("jungle_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleTrapdoor() {
            return get("jungle_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleWood() {
            return get("jungle_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> kelp() {
            return get("kelp");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> llamaSpawnEgg() {
            return get("llama_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> muleSpawnEgg() {
            return get("mule_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mushroomStem() {
            return get("mushroom_stem");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> nautilusShell() {
            return get("nautilus_shell");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakWood() {
            return get("oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> parrotSpawnEgg() {
            return get("parrot_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> phantomMembrane() {
            return get("phantom_membrane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> phantomSpawnEgg() {
            return get("phantom_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polarBearSpawnEgg() {
            return get("polar_bear_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineBrickSlab() {
            return get("prismarine_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineBrickStairs() {
            return get("prismarine_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineSlab() {
            return get("prismarine_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineStairs() {
            return get("prismarine_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pufferfishBucket() {
            return get("pufferfish_bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pufferfishSpawnEgg() {
            return get("pufferfish_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pumpkin() {
            return get("pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleShulkerBox() {
            return get("purple_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> roseRed() {
            return get("red_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> salmonBucket() {
            return get("salmon_bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> salmonSpawnEgg() {
            return get("salmon_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> scute() {
            return get("turtle_scute");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> seaPickle() {
            return get("sea_pickle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> seagrass() {
            return get("seagrass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shulkerSpawnEgg() {
            return get("shulker_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sign() {
            return get("oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> skeletonHorseSpawnEgg() {
            return get("skeleton_horse_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothQuartz() {
            return get("smooth_quartz");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothRedSandstone() {
            return get("smooth_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothSandstone() {
            return get("smooth_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothStone() {
            return get("smooth_stone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceButton() {
            return get("spruce_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sprucePressurePlate() {
            return get("spruce_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceTrapdoor() {
            return get("spruce_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceWood() {
            return get("spruce_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneSlab() {
            return get("stone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> straySpawnEgg() {
            return get("stray_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedAcaciaLog() {
            return get("stripped_acacia_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedAcaciaWood() {
            return get("stripped_acacia_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedBirchLog() {
            return get("stripped_birch_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedBirchWood() {
            return get("stripped_birch_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedDarkOakLog() {
            return get("stripped_dark_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedDarkOakWood() {
            return get("stripped_dark_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedJungleLog() {
            return get("stripped_jungle_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedJungleWood() {
            return get("stripped_jungle_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedOakLog() {
            return get("stripped_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedOakWood() {
            return get("stripped_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedSpruceLog() {
            return get("stripped_spruce_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedSpruceWood() {
            return get("stripped_spruce_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> trident() {
            return get("trident");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tropicalFishBucket() {
            return get("tropical_fish_bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tropicalFishSpawnEgg() {
            return get("tropical_fish_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tubeCoral() {
            return get("tube_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tubeCoralBlock() {
            return get("tube_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tubeCoralFan() {
            return get("tube_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tubeCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tube_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> turtleEgg() {
            return get("turtle_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> turtleHelmet() {
            return get("turtle_helmet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> turtleSpawnEgg() {
            return get("turtle_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> vexSpawnEgg() {
            return get("vex_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> vindicatorSpawnEgg() {
            return get("vindicator_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> witherSkeletonSpawnEgg() {
            return get("wither_skeleton_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> zombieHorseSpawnEgg() {
            return get("zombie_horse_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> zombiePigmanSpawnEgg() {
            return get("zombified_piglin_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> zombieVillagerSpawnEgg() {
            return get("zombie_villager_spawn_egg");
        }

    }

    static class FluidsImpl extends Minecraft100PlatformImpl.FluidsImpl implements Fluids {

        public FluidsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<FluidBase> empty() {
            return get("empty");
        }

    }

    static class EntitiesImpl extends Minecraft1122PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> areaEffectCloud() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "area_effect cloud"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> areaEffectCloud_2() {
            return get("area_effect_cloud");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> armorstand() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "armorstand"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> cod() {
            return get("cod");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> commandblockMinecart() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "commandblock_minecart"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> dolphin() {
            return get("dolphin");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> drowned() {
            return get("drowned");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> endercrystal() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "endercrystal"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> evocationFangs() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "evocation_fangs"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> fireworksRocket() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "fireworks_rocket"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> itemStack() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "item_stack"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> lightningBolt() {
            return get("lightning_bolt");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> phantom() {
            return get("phantom");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> player() {
            return get("player");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> pufferfish() {
            return get("pufferfish");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> salmon() {
            return get("salmon");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> thrownEnderpearl() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "thrown_enderpearl"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> thrownExpBottle() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "thrown_exp bottle"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> thrownPotion() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "thrown_potion"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> tippedArrow() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "tipped_arrow"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> trident() {
            return get("trident");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> tropicalFish() {
            return get("tropical_fish");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> turtle() {
            return get("turtle");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> zombiePigman() {
            return get("zombified_piglin");
        }

    }

    static class SoundsImpl extends Minecraft1120PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientUnderwaterEnter() {
            return get("ambient.underwater.enter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientUnderwaterExit() {
            return get("ambient.underwater.exit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoop() {
            return get("ambient.underwater.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditions() {
            return get("ambient.underwater.loop.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditionsRare() {
            return get("ambient.underwater.loop.additions.rare");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditionsUltraRare() {
            return get("ambient.underwater.loop.additions.ultra_rare");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBeaconActivate() {
            return get("block.beacon.activate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBeaconAmbient() {
            return get("block.beacon.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBeaconDeactivate() {
            return get("block.beacon.deactivate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBeaconPowerSelect() {
            return get("block.beacon.power_select");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBubbleColumnBubblePop() {
            return get("block.bubble_column.bubble_pop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsAmbient() {
            return get("block.bubble_column.upwards_ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsInside() {
            return get("block.bubble_column.upwards_inside");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolAmbient() {
            return get("block.bubble_column.whirlpool_ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolInside() {
            return get("block.bubble_column.whirlpool_inside");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockConduitActivate() {
            return get("block.conduit.activate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockConduitAmbient() {
            return get("block.conduit.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockConduitAmbientShort() {
            return get("block.conduit.ambient.short");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockConduitAttackTarget() {
            return get("block.conduit.attack.target");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockConduitDeactivate() {
            return get("block.conduit.deactivate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCoralBlockBreak() {
            return get("block.coral_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCoralBlockFall() {
            return get("block.coral_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCoralBlockHit() {
            return get("block.coral_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCoralBlockPlace() {
            return get("block.coral_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCoralBlockStep() {
            return get("block.coral_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPumpkinCarve() {
            return get("block.pumpkin.carve");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetGrassBreak() {
            return get("block.wet_grass.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetGrassFall() {
            return get("block.wet_grass.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetGrassHit() {
            return get("block.wet_grass.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetGrassPlace() {
            return get("block.wet_grass.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetGrassStep() {
            return get("block.wet_grass.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCodAmbient() {
            return get("entity.cod.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCodDeath() {
            return get("entity.cod.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCodFlop() {
            return get("entity.cod.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCodHurt() {
            return get("entity.cod.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDolphinAmbient() {
            return get("entity.dolphin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDolphinAmbientWater() {
            return get("entity.dolphin.ambient_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDolphinAttack() {
            return get("entity.dolphin.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDolphinDeath() {
            return get("entity.dolphin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDolphinEat() {
            return get("entity.dolphin.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDolphinHurt() {
            return get("entity.dolphin.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDolphinJump() {
            return get("entity.dolphin.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDolphinPlay() {
            return get("entity.dolphin.play");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDolphinSplash() {
            return get("entity.dolphin.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDolphinSwim() {
            return get("entity.dolphin.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDrownedAmbient() {
            return get("entity.drowned.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDrownedAmbientWater() {
            return get("entity.drowned.ambient_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDrownedDeath() {
            return get("entity.drowned.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDrownedDeathWater() {
            return get("entity.drowned.death_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDrownedHurt() {
            return get("entity.drowned.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDrownedHurtWater() {
            return get("entity.drowned.hurt_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDrownedShoot() {
            return get("entity.drowned.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDrownedStep() {
            return get("entity.drowned.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDrownedSwim() {
            return get("entity.drowned.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFishSwim() {
            return get("entity.fish.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHuskConvertedToZombie() {
            return get("entity.husk.converted_to_zombie");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateDrowned() {
            return get("entity.parrot.imitate.drowned");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateEnderman() {
            return get("entity.enderman.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitatePhantom() {
            return get("entity.parrot.imitate.phantom");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitatePolarBear() {
            return get("entity.polar_bear.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateWolf() {
            return get("entity.wolf.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateZombiePigman() {
            return get("entity.zombified_piglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPhantomAmbient() {
            return get("entity.phantom.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPhantomBite() {
            return get("entity.phantom.bite");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPhantomDeath() {
            return get("entity.phantom.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPhantomFlap() {
            return get("entity.phantom.flap");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPhantomHurt() {
            return get("entity.phantom.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPhantomSwoop() {
            return get("entity.phantom.swoop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerSplashHighSpeed() {
            return get("entity.player.splash.high_speed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPufferFishAmbient() {
            return get("entity.puffer_fish.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPufferFishBlowOut() {
            return get("entity.puffer_fish.blow_out");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPufferFishBlowUp() {
            return get("entity.puffer_fish.blow_up");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPufferFishDeath() {
            return get("entity.puffer_fish.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPufferFishFlop() {
            return get("entity.puffer_fish.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPufferFishHurt() {
            return get("entity.puffer_fish.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPufferFishSting() {
            return get("entity.puffer_fish.sting");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySalmonAmbient() {
            return get("entity.salmon.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySalmonDeath() {
            return get("entity.salmon.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySalmonFlop() {
            return get("entity.salmon.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySalmonHurt() {
            return get("entity.salmon.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseAmbientWater() {
            return get("entity.skeleton_horse.ambient_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseGallopWater() {
            return get("entity.skeleton_horse.gallop_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseJumpWater() {
            return get("entity.skeleton_horse.jump_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseStepWater() {
            return get("entity.skeleton_horse.step_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseSwim() {
            return get("entity.skeleton_horse.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySquidSquirt() {
            return get("entity.squid.squirt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTropicalFishAmbient() {
            return get("entity.tropical_fish.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTropicalFishDeath() {
            return get("entity.tropical_fish.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTropicalFishFlop() {
            return get("entity.tropical_fish.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTropicalFishHurt() {
            return get("entity.tropical_fish.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleAmbientLand() {
            return get("entity.turtle.ambient_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleDeath() {
            return get("entity.turtle.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleDeathBaby() {
            return get("entity.turtle.death_baby");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleEggBreak() {
            return get("entity.turtle.egg_break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleEggCrack() {
            return get("entity.turtle.egg_crack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleEggHatch() {
            return get("entity.turtle.egg_hatch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleHurt() {
            return get("entity.turtle.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleHurtBaby() {
            return get("entity.turtle.hurt_baby");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleLayEgg() {
            return get("entity.turtle.lay_egg");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleShamble() {
            return get("entity.turtle.shamble");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleShambleBaby() {
            return get("entity.turtle.shamble_baby");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTurtleSwim() {
            return get("entity.turtle.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieConvertedToDrowned() {
            return get("entity.zombie.converted_to_drowned");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombieDestroyEgg() {
            return get("entity.zombie.destroy_egg");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombiePigmanAmbient() {
            return get("entity.zombified_piglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombiePigmanAngry() {
            return get("entity.zombified_piglin.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombiePigmanDeath() {
            return get("entity.zombified_piglin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZombiePigmanHurt() {
            return get("entity.zombified_piglin.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipTurtle() {
            return get("item.armor.equip_turtle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemAxeStrip() {
            return get("item.axe.strip");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketEmptyFish() {
            return get("item.bucket.empty_fish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketFillFish() {
            return get("item.bucket.fill_fish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemTridentHit() {
            return get("item.trident.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemTridentHitGround() {
            return get("item.trident.hit_ground");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemTridentReturn() {
            return get("item.trident.return");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemTridentRiptide1() {
            return get("item.trident.riptide_1");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemTridentRiptide2() {
            return get("item.trident.riptide_2");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemTridentRiptide3() {
            return get("item.trident.riptide_3");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemTridentThrow() {
            return get("item.trident.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemTridentThunder() {
            return get("item.trident.thunder");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicNether() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music.nether"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicUnderWater() {
            return get("music.under_water");
        }

    }

    static class ParticlesImpl extends Minecraft1110PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> ambientEntityEffect() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "ambient_entity_effect"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> barrier() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "barrier"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> bubbleColumnUp() {
            return get("bubble_column_up");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> bubblePop() {
            return get("bubble_pop");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> currentDown() {
            return get("current_down");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> dolphin() {
            return get("dolphin");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> nautilus() {
            return get("nautilus");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> squidInk() {
            return get("squid_ink");
        }

    }

    static class LootsImpl extends Minecraft1122PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaButton() {
            return get("blocks/acacia_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaPressurePlate() {
            return get("blocks/acacia_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaTrapdoor() {
            return get("blocks/acacia_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAir() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/air"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAttachedMelonStem() {
            return get("blocks/attached_melon_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAttachedPumpkinStem() {
            return get("blocks/attached_pumpkin_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBarrier() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/barrier"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBedrock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/bedrock"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchButton() {
            return get("blocks/birch_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchPressurePlate() {
            return get("blocks/birch_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchTrapdoor() {
            return get("blocks/birch_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackBanner() {
            return get("blocks/black_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackBed() {
            return get("blocks/black_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/black_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueBanner() {
            return get("blocks/blue_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueBed() {
            return get("blocks/blue_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueIce() {
            return get("blocks/blue_ice");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/blue_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrainCoral() {
            return get("blocks/brain_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrainCoralBlock() {
            return get("blocks/brain_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrainCoralFan() {
            return get("blocks/brain_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrainCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brain_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownBanner() {
            return get("blocks/brown_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownBed() {
            return get("blocks/brown_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brown_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBubbleColumn() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/bubble_column"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBubbleCoral() {
            return get("blocks/bubble_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBubbleCoralBlock() {
            return get("blocks/bubble_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBubbleCoralFan() {
            return get("blocks/bubble_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBubbleCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/bubble_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCaveAir() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cave_air"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChainCommandBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chain_command_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCommandBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/command_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksConduit() {
            return get("blocks/conduit");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCreeperWallHead() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/creeper_wall_head"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanBanner() {
            return get("blocks/cyan_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanBed() {
            return get("blocks/cyan_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cyan_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakButton() {
            return get("blocks/dark_oak_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakPressurePlate() {
            return get("blocks/dark_oak_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakTrapdoor() {
            return get("blocks/dark_oak_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkPrismarineSlab() {
            return get("blocks/dark_prismarine_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkPrismarineStairs() {
            return get("blocks/dark_prismarine_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralBlock() {
            return get("blocks/dead_brain_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralFan() {
            return get("blocks/dead_brain_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dead_brain_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralBlock() {
            return get("blocks/dead_bubble_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralFan() {
            return get("blocks/dead_bubble_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dead_bubble_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadFireCoralBlock() {
            return get("blocks/dead_fire_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadFireCoralFan() {
            return get("blocks/dead_fire_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadFireCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dead_fire_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadHornCoralBlock() {
            return get("blocks/dead_horn_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadHornCoralFan() {
            return get("blocks/dead_horn_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadHornCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dead_horn_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralBlock() {
            return get("blocks/dead_tube_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralFan() {
            return get("blocks/dead_tube_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dead_tube_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDragonHead() {
            return get("blocks/dragon_head");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDragonWallHead() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dragon_wall_head"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDriedKelpBlock() {
            return get("blocks/dried_kelp_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEndGateway() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/end_gateway"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEndPortal() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/end_portal"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEndPortalFrame() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/end_portal_frame"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFireCoral() {
            return get("blocks/fire_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFireCoralBlock() {
            return get("blocks/fire_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFireCoralFan() {
            return get("blocks/fire_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFireCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/fire_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrass() {
            return get("blocks/short_grass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrassPath() {
            return get("blocks/dirt_path");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayBanner() {
            return get("blocks/gray_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayBed() {
            return get("blocks/gray_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/gray_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenBanner() {
            return get("blocks/green_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenBed() {
            return get("blocks/green_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/green_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHornCoral() {
            return get("blocks/horn_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHornCoralBlock() {
            return get("blocks/horn_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHornCoralFan() {
            return get("blocks/horn_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHornCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/horn_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleButton() {
            return get("blocks/jungle_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJunglePressurePlate() {
            return get("blocks/jungle_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleTrapdoor() {
            return get("blocks/jungle_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksKelp() {
            return get("blocks/kelp");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksKelpPlant() {
            return get("blocks/kelp_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLava() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lava"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueBanner() {
            return get("blocks/light_blue_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueBed() {
            return get("blocks/light_blue_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_blue_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayBanner() {
            return get("blocks/light_gray_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayBed() {
            return get("blocks/light_gray_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_gray_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeBanner() {
            return get("blocks/lime_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeBed() {
            return get("blocks/lime_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lime_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaBanner() {
            return get("blocks/magenta_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaBed() {
            return get("blocks/magenta_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/magenta_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMovingPiston() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/moving_piston"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeBanner() {
            return get("blocks/orange_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeBed() {
            return get("blocks/orange_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkBanner() {
            return get("blocks/pink_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkBed() {
            return get("blocks/pink_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pink_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPistonHead() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/piston_head"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPlayerWallHead() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/player_wall_head"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedAllium() {
            return get("blocks/potted_allium");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedAzureBluet() {
            return get("blocks/potted_azure_bluet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedBlueOrchid() {
            return get("blocks/potted_blue_orchid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedOrangeTulip() {
            return get("blocks/potted_orange_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedOxeyeDaisy() {
            return get("blocks/potted_oxeye_daisy");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedPinkTulip() {
            return get("blocks/potted_pink_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedRedTulip() {
            return get("blocks/potted_red_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedWhiteTulip() {
            return get("blocks/potted_white_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPrismarineBrickSlab() {
            return get("blocks/prismarine_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPrismarineBrickStairs() {
            return get("blocks/prismarine_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPrismarineSlab() {
            return get("blocks/prismarine_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPrismarineStairs() {
            return get("blocks/prismarine_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPumpkin() {
            return get("blocks/pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleBanner() {
            return get("blocks/purple_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleBed() {
            return get("blocks/purple_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleShulkerBox() {
            return get("blocks/purple_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/purple_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedBanner() {
            return get("blocks/red_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedstoneWallTorch() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/redstone_wall_torch"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRepeatingCommandBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/repeating_command_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSeaPickle() {
            return get("blocks/sea_pickle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSeagrass() {
            return get("blocks/seagrass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSign() {
            return get("blocks/oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSkeletonWallSkull() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/skeleton_wall_skull"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceButton() {
            return get("blocks/spruce_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSprucePressurePlate() {
            return get("blocks/spruce_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceTrapdoor() {
            return get("blocks/spruce_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStoneSlab() {
            return get("blocks/stone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedAcaciaLog() {
            return get("blocks/stripped_acacia_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedAcaciaWood() {
            return get("blocks/stripped_acacia_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedBirchLog() {
            return get("blocks/stripped_birch_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedBirchWood() {
            return get("blocks/stripped_birch_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakLog() {
            return get("blocks/stripped_dark_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakWood() {
            return get("blocks/stripped_dark_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedJungleLog() {
            return get("blocks/stripped_jungle_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedJungleWood() {
            return get("blocks/stripped_jungle_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedOakLog() {
            return get("blocks/stripped_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedOakWood() {
            return get("blocks/stripped_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedSpruceLog() {
            return get("blocks/stripped_spruce_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedSpruceWood() {
            return get("blocks/stripped_spruce_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStructureBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/structure_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStructureVoid() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/structure_void"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTallSeagrass() {
            return get("blocks/tall_seagrass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTubeCoral() {
            return get("blocks/tube_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTubeCoralBlock() {
            return get("blocks/tube_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTubeCoralFan() {
            return get("blocks/tube_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTubeCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/tube_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTurtleEgg() {
            return get("blocks/turtle_egg");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksVoidAir() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/void_air"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWallSign() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/wall_sign"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWallTorch() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/wall_torch"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWater() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/water"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteBed() {
            return get("blocks/white_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/white_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWitherSkeletonWallSkull() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/wither_skeleton_wall_skull"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowBanner() {
            return get("blocks/yellow_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowBed() {
            return get("blocks/yellow_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksZombieWallHead() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/zombie_wall_head"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsBuriedTreasure() {
            return get("chests/buried_treasure");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsShipwreckMap() {
            return get("chests/shipwreck_map");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsShipwreckSupply() {
            return get("chests/shipwreck_supply");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsShipwreckTreasure() {
            return get("chests/shipwreck_treasure");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsUnderwaterRuinBig() {
            return get("chests/underwater_ruin_big");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsUnderwaterRuinSmall() {
            return get("chests/underwater_ruin_small");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageBlacksmith() {
            return get("chests/village/village_weaponsmith");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> empty() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "empty"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesCod() {
            return get("entities/cod");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesDolphin() {
            return get("entities/dolphin");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesDrowned() {
            return get("entities/drowned");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesMushroomCow() {
            return get("entities/mooshroom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesPhantom() {
            return get("entities/phantom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesPufferfish() {
            return get("entities/pufferfish");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesSalmon() {
            return get("entities/salmon");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesTropicalFish() {
            return get("entities/tropical_fish");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesTurtle() {
            return get("entities/turtle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesZombiePigman() {
            return get("entities/zombified_piglin");
        }

    }

    static class BiomesImpl extends Minecraft190PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> badlandsPlateau() {
            return get("badlands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> birchForestHills() {
            return get("birch_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> coldOcean() {
            return get("cold_ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> darkForestHills() {
            return get("dark_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> deepColdOcean() {
            return get("deep_cold_ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> deepFrozenOcean() {
            return get("deep_frozen_ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> deepLukewarmOcean() {
            return get("deep_lukewarm_ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> deepWarmOcean() {
            return get("warm_ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> desertHills() {
            return get("desert");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> desertLakes() {
            return get("desert");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> endBarrens() {
            return get("end_barrens");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> endHighlands() {
            return get("end_highlands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> endMidlands() {
            return get("end_midlands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> giantSpruceTaiga() {
            return get("old_growth_spruce_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> giantSpruceTaigaHills() {
            return get("old_growth_spruce_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> giantTreeTaiga() {
            return get("old_growth_pine_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> giantTreeTaigaHills() {
            return get("old_growth_pine_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> gravellyMountains() {
            return get("windswept_gravelly_hills");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> jungleEdge() {
            return get("sparse_jungle");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> jungleHills() {
            return get("jungle");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> lukewarmOcean() {
            return get("lukewarm_ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> modifiedBadlandsPlateau() {
            return get("badlands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> modifiedGravellyMountains() {
            return get("windswept_gravelly_hills");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> modifiedJungle() {
            return get("jungle");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> modifiedJungleEdge() {
            return get("sparse_jungle");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> modifiedWoodedBadlandsPlateau() {
            return get("wooded_badlands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> mountainEdge() {
            return get("windswept_hills");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> mountains() {
            return get("windswept_hills");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> mushroomFieldShore() {
            return get("mushroom_fields");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> nether() {
            return get("nether_wastes");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> shatteredSavanna() {
            return get("windswept_savanna");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> shatteredSavannaPlateau() {
            return get("windswept_savanna");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> smallEndIslands() {
            return get("small_end_islands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowyMountains() {
            return get("snowy_plains");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowyTaigaHills() {
            return get("snowy_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowyTaigaMountains() {
            return get("snowy_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowyTundra() {
            return get("snowy_plains");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> stoneShore() {
            return get("stony_shore");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> swampHills() {
            return get("swamp");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> taigaHills() {
            return get("taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> taigaMountains() {
            return get("taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> tallBirchForest() {
            return get("old_growth_birch_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> tallBirchHills() {
            return get("old_growth_birch_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> warmOcean() {
            return get("warm_ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> woodedBadlandsPlateau() {
            return get("wooded_badlands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> woodedHills() {
            return get("forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> woodedMountains() {
            return get("windswept_forest");
        }

    }

    static class StructuresImpl extends Minecraft1110PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> buriedTreasure() {
            return get("buried_treasure");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> oceanRuinCold() {
            return get("ocean_ruin_cold");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> oceanRuinWarm() {
            return get("ocean_ruin_warm");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> shipwreck() {
            return get("shipwreck");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> shipwreckBeached() {
            return get("shipwreck_beached");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> villageDesert() {
            return get("village_desert");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> villageSavanna() {
            return get("village_savanna");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> villageTaiga() {
            return get("village_taiga");
        }

    }

    static class CommandsImpl extends Minecraft1120PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> bossbar() {
            return get("bossbar");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> data() {
            return get("data");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> datapack() {
            return get("datapack");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> experience() {
            return get("experience");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> replaceitem() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "replaceitem"));
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> tag() {
            return get("tag");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> team() {
            return get("team");
        }

    }

    static class PropertiesImpl extends Minecraft100PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonFace() {
            return getConstrained("acacia_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonFacing() {
            return getConstrained("acacia_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonPowered() {
            return getConstrained("acacia_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorFacing() {
            return getConstrained("acacia_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorHalf() {
            return getConstrained("acacia_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorHinge() {
            return getConstrained("acacia_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorOpen() {
            return getConstrained("acacia_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorPowered() {
            return getConstrained("acacia_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceEast() {
            return getConstrained("acacia_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceNorth() {
            return getConstrained("acacia_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceSouth() {
            return getConstrained("acacia_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceWaterlogged() {
            return getConstrained("acacia_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceWest() {
            return getConstrained("acacia_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateFacing() {
            return getConstrained("acacia_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateInWall() {
            return getConstrained("acacia_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateOpen() {
            return getConstrained("acacia_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGatePowered() {
            return getConstrained("acacia_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesDistance() {
            return getConstrained("acacia_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesPersistent() {
            return getConstrained("acacia_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLogAxis() {
            return getConstrained("acacia_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaPressurePlatePowered() {
            return getConstrained("acacia_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSaplingStage() {
            return getConstrained("acacia_sapling/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSlabType() {
            return getConstrained("acacia_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSlabWaterlogged() {
            return getConstrained("acacia_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsFacing() {
            return getConstrained("acacia_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsHalf() {
            return getConstrained("acacia_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsShape() {
            return getConstrained("acacia_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsWaterlogged() {
            return getConstrained("acacia_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorFacing() {
            return getConstrained("acacia_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorHalf() {
            return getConstrained("acacia_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorOpen() {
            return getConstrained("acacia_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorPowered() {
            return getConstrained("acacia_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorWaterlogged() {
            return getConstrained("acacia_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWoodAxis() {
            return getConstrained("acacia_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailPowered() {
            return getConstrained("activator_rail/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailShape() {
            return getConstrained("activator_rail/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> anvilFacing() {
            return getConstrained("anvil/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> attachedMelonStemFacing() {
            return getConstrained("attached_melon_stem/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> attachedPumpkinStemFacing() {
            return getConstrained("attached_pumpkin_stem/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> beetrootsAge() {
            return getConstrained("beetroots/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonFace() {
            return getConstrained("birch_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonFacing() {
            return getConstrained("birch_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonPowered() {
            return getConstrained("birch_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorFacing() {
            return getConstrained("birch_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorHalf() {
            return getConstrained("birch_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorHinge() {
            return getConstrained("birch_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorOpen() {
            return getConstrained("birch_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorPowered() {
            return getConstrained("birch_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceEast() {
            return getConstrained("birch_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceNorth() {
            return getConstrained("birch_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceSouth() {
            return getConstrained("birch_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceWaterlogged() {
            return getConstrained("birch_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceWest() {
            return getConstrained("birch_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateFacing() {
            return getConstrained("birch_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateInWall() {
            return getConstrained("birch_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateOpen() {
            return getConstrained("birch_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGatePowered() {
            return getConstrained("birch_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesDistance() {
            return getConstrained("birch_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesPersistent() {
            return getConstrained("birch_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchLogAxis() {
            return getConstrained("birch_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchPressurePlatePowered() {
            return getConstrained("birch_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchSaplingStage() {
            return getConstrained("birch_sapling/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchSlabType() {
            return getConstrained("birch_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchSlabWaterlogged() {
            return getConstrained("birch_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsFacing() {
            return getConstrained("birch_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsHalf() {
            return getConstrained("birch_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsShape() {
            return getConstrained("birch_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsWaterlogged() {
            return getConstrained("birch_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorFacing() {
            return getConstrained("birch_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorHalf() {
            return getConstrained("birch_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorOpen() {
            return getConstrained("birch_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorPowered() {
            return getConstrained("birch_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorWaterlogged() {
            return getConstrained("birch_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWoodAxis() {
            return getConstrained("birch_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackBannerRotation() {
            return getConstrained("black_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedFacing() {
            return getConstrained("black_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedOccupied() {
            return getConstrained("black_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedPart() {
            return getConstrained("black_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackGlazedTerracottaFacing() {
            return getConstrained("black_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackShulkerBoxFacing() {
            return getConstrained("black_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneEast() {
            return getConstrained("black_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneNorth() {
            return getConstrained("black_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneSouth() {
            return getConstrained("black_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWaterlogged() {
            return getConstrained("black_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWest() {
            return getConstrained("black_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWallBannerFacing() {
            return getConstrained("black_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueBannerRotation() {
            return getConstrained("blue_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedFacing() {
            return getConstrained("blue_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedOccupied() {
            return getConstrained("blue_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedPart() {
            return getConstrained("blue_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueGlazedTerracottaFacing() {
            return getConstrained("blue_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueShulkerBoxFacing() {
            return getConstrained("blue_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneEast() {
            return getConstrained("blue_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneNorth() {
            return getConstrained("blue_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneSouth() {
            return getConstrained("blue_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWaterlogged() {
            return getConstrained("blue_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWest() {
            return getConstrained("blue_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWallBannerFacing() {
            return getConstrained("blue_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> boneBlockAxis() {
            return getConstrained("bone_block/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralFanWaterlogged() {
            return getConstrained("brain_coral_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWallFanFacing() {
            return getConstrained("brain_coral_wall_fan/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWallFanWaterlogged() {
            return getConstrained("brain_coral_wall_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle0() {
            return getConstrained("brewing_stand/has_bottle_0");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle1() {
            return getConstrained("brewing_stand/has_bottle_1");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle2() {
            return getConstrained("brewing_stand/has_bottle_2");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickSlabType() {
            return getConstrained("brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickSlabWaterlogged() {
            return getConstrained("brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsFacing() {
            return getConstrained("brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsHalf() {
            return getConstrained("brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsShape() {
            return getConstrained("brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsWaterlogged() {
            return getConstrained("brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownBannerRotation() {
            return getConstrained("brown_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedFacing() {
            return getConstrained("brown_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedOccupied() {
            return getConstrained("brown_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedPart() {
            return getConstrained("brown_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownGlazedTerracottaFacing() {
            return getConstrained("brown_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockDown() {
            return getConstrained("brown_mushroom_block/down");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockEast() {
            return getConstrained("brown_mushroom_block/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockNorth() {
            return getConstrained("brown_mushroom_block/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockSouth() {
            return getConstrained("brown_mushroom_block/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockUp() {
            return getConstrained("brown_mushroom_block/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockWest() {
            return getConstrained("brown_mushroom_block/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownShulkerBoxFacing() {
            return getConstrained("brown_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneEast() {
            return getConstrained("brown_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneNorth() {
            return getConstrained("brown_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneSouth() {
            return getConstrained("brown_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneWaterlogged() {
            return getConstrained("brown_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneWest() {
            return getConstrained("brown_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWallBannerFacing() {
            return getConstrained("brown_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleColumnDrag() {
            return getConstrained("bubble_column/drag");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralFanWaterlogged() {
            return getConstrained("bubble_coral_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanFacing() {
            return getConstrained("bubble_coral_wall_fan/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanWaterlogged() {
            return getConstrained("bubble_coral_wall_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cactusAge() {
            return getConstrained("cactus/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cakeBites() {
            return getConstrained("cake/bites");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> carrotsAge() {
            return getConstrained("carrots/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> carvedPumpkinFacing() {
            return getConstrained("carved_pumpkin/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cauldronLevel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cauldron/level"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chainCommandBlockConditional() {
            return getConstrained("chain_command_block/conditional");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chainCommandBlockFacing() {
            return getConstrained("chain_command_block/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chestFacing() {
            return getConstrained("chest/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chestType() {
            return getConstrained("chest/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chestWaterlogged() {
            return getConstrained("chest/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chippedAnvilFacing() {
            return getConstrained("chipped_anvil/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusFlowerAge() {
            return getConstrained("chorus_flower/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantDown() {
            return getConstrained("chorus_plant/down");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantEast() {
            return getConstrained("chorus_plant/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantNorth() {
            return getConstrained("chorus_plant/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantSouth() {
            return getConstrained("chorus_plant/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantUp() {
            return getConstrained("chorus_plant/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantWest() {
            return getConstrained("chorus_plant/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneSlabType() {
            return getConstrained("cobblestone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneSlabWaterlogged() {
            return getConstrained("cobblestone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsFacing() {
            return getConstrained("cobblestone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsHalf() {
            return getConstrained("cobblestone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsShape() {
            return getConstrained("cobblestone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsWaterlogged() {
            return getConstrained("cobblestone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallUp() {
            return getConstrained("cobblestone_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallWaterlogged() {
            return getConstrained("cobblestone_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cocoaAge() {
            return getConstrained("cocoa/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cocoaFacing() {
            return getConstrained("cocoa/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> commandBlockConditional() {
            return getConstrained("command_block/conditional");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> commandBlockFacing() {
            return getConstrained("command_block/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorFacing() {
            return getConstrained("comparator/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorMode() {
            return getConstrained("comparator/mode");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorPowered() {
            return getConstrained("comparator/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadRotation() {
            return getConstrained("creeper_head/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadFacing() {
            return getConstrained("creeper_wall_head/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBannerRotation() {
            return getConstrained("cyan_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedFacing() {
            return getConstrained("cyan_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedOccupied() {
            return getConstrained("cyan_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedPart() {
            return getConstrained("cyan_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanGlazedTerracottaFacing() {
            return getConstrained("cyan_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanShulkerBoxFacing() {
            return getConstrained("cyan_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneEast() {
            return getConstrained("cyan_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneNorth() {
            return getConstrained("cyan_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneSouth() {
            return getConstrained("cyan_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWaterlogged() {
            return getConstrained("cyan_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWest() {
            return getConstrained("cyan_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWallBannerFacing() {
            return getConstrained("cyan_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> damagedAnvilFacing() {
            return getConstrained("damaged_anvil/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonFace() {
            return getConstrained("dark_oak_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonFacing() {
            return getConstrained("dark_oak_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonPowered() {
            return getConstrained("dark_oak_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorFacing() {
            return getConstrained("dark_oak_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorHalf() {
            return getConstrained("dark_oak_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorHinge() {
            return getConstrained("dark_oak_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorOpen() {
            return getConstrained("dark_oak_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorPowered() {
            return getConstrained("dark_oak_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceEast() {
            return getConstrained("dark_oak_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceNorth() {
            return getConstrained("dark_oak_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceSouth() {
            return getConstrained("dark_oak_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceWaterlogged() {
            return getConstrained("dark_oak_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceWest() {
            return getConstrained("dark_oak_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateFacing() {
            return getConstrained("dark_oak_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateInWall() {
            return getConstrained("dark_oak_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateOpen() {
            return getConstrained("dark_oak_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGatePowered() {
            return getConstrained("dark_oak_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesDistance() {
            return getConstrained("dark_oak_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesPersistent() {
            return getConstrained("dark_oak_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLogAxis() {
            return getConstrained("dark_oak_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakPressurePlatePowered() {
            return getConstrained("dark_oak_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSaplingStage() {
            return getConstrained("dark_oak_sapling/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSlabType() {
            return getConstrained("dark_oak_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSlabWaterlogged() {
            return getConstrained("dark_oak_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsFacing() {
            return getConstrained("dark_oak_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsHalf() {
            return getConstrained("dark_oak_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsShape() {
            return getConstrained("dark_oak_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsWaterlogged() {
            return getConstrained("dark_oak_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorFacing() {
            return getConstrained("dark_oak_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorHalf() {
            return getConstrained("dark_oak_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorOpen() {
            return getConstrained("dark_oak_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorPowered() {
            return getConstrained("dark_oak_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorWaterlogged() {
            return getConstrained("dark_oak_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWoodAxis() {
            return getConstrained("dark_oak_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineSlabType() {
            return getConstrained("dark_prismarine_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineSlabWaterlogged() {
            return getConstrained("dark_prismarine_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsFacing() {
            return getConstrained("dark_prismarine_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsHalf() {
            return getConstrained("dark_prismarine_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsShape() {
            return getConstrained("dark_prismarine_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsWaterlogged() {
            return getConstrained("dark_prismarine_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> daylightDetectorInverted() {
            return getConstrained("daylight_detector/inverted");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> daylightDetectorPower() {
            return getConstrained("daylight_detector/power");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralFanWaterlogged() {
            return getConstrained("dead_brain_coral_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWallFanFacing() {
            return getConstrained("dead_brain_coral_wall_fan/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWallFanWaterlogged() {
            return getConstrained("dead_brain_coral_wall_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralFanWaterlogged() {
            return getConstrained("dead_bubble_coral_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWallFanFacing() {
            return getConstrained("dead_bubble_coral_wall_fan/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWallFanWaterlogged() {
            return getConstrained("dead_bubble_coral_wall_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralFanWaterlogged() {
            return getConstrained("dead_fire_coral_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWallFanFacing() {
            return getConstrained("dead_fire_coral_wall_fan/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWallFanWaterlogged() {
            return getConstrained("dead_fire_coral_wall_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralFanWaterlogged() {
            return getConstrained("dead_horn_coral_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWallFanFacing() {
            return getConstrained("dead_horn_coral_wall_fan/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWallFanWaterlogged() {
            return getConstrained("dead_horn_coral_wall_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralFanWaterlogged() {
            return getConstrained("dead_tube_coral_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWallFanFacing() {
            return getConstrained("dead_tube_coral_wall_fan/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWallFanWaterlogged() {
            return getConstrained("dead_tube_coral_wall_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailPowered() {
            return getConstrained("detector_rail/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailShape() {
            return getConstrained("detector_rail/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dispenserFacing() {
            return getConstrained("dispenser/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dispenserTriggered() {
            return getConstrained("dispenser/triggered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadRotation() {
            return getConstrained("dragon_head/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadFacing() {
            return getConstrained("dragon_wall_head/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dropperFacing() {
            return getConstrained("dropper/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dropperTriggered() {
            return getConstrained("dropper/triggered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endPortalFrameEye() {
            return getConstrained("end_portal_frame/eye");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endPortalFrameFacing() {
            return getConstrained("end_portal_frame/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endRodFacing() {
            return getConstrained("end_rod/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> enderChestFacing() {
            return getConstrained("ender_chest/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> enderChestWaterlogged() {
            return getConstrained("ender_chest/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> farmlandMoisture() {
            return getConstrained("farmland/moisture");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireAge() {
            return getConstrained("fire/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireEast() {
            return getConstrained("fire/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireNorth() {
            return getConstrained("fire/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireSouth() {
            return getConstrained("fire/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireUp() {
            return getConstrained("fire/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireWest() {
            return getConstrained("fire/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralFanWaterlogged() {
            return getConstrained("fire_coral_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWallFanFacing() {
            return getConstrained("fire_coral_wall_fan/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWallFanWaterlogged() {
            return getConstrained("fire_coral_wall_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> flowingLavaFalling() {
            return getConstrained("fluid/flowing_lava/falling");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> flowingLavaLevel() {
            return getConstrained("fluid/flowing_lava/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> flowingWaterFalling() {
            return getConstrained("fluid/flowing_water/falling");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> flowingWaterLevel() {
            return getConstrained("fluid/flowing_water/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fluidFlowingLavaFalling() {
            return getConstrained("fluid/flowing_lava/falling");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fluidFlowingLavaLevel() {
            return getConstrained("fluid/flowing_lava/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fluidFlowingWaterFalling() {
            return getConstrained("fluid/flowing_water/falling");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fluidFlowingWaterLevel() {
            return getConstrained("fluid/flowing_water/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fluidLavaFalling() {
            return getConstrained("fluid/lava/falling");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fluidWaterFalling() {
            return getConstrained("fluid/water/falling");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> frostedIceAge() {
            return getConstrained("frosted_ice/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> furnaceFacing() {
            return getConstrained("furnace/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> furnaceLit() {
            return getConstrained("furnace/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneEast() {
            return getConstrained("glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneNorth() {
            return getConstrained("glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneSouth() {
            return getConstrained("glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneWaterlogged() {
            return getConstrained("glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneWest() {
            return getConstrained("glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grassBlockSnowy() {
            return getConstrained("grass_block/snowy");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayBannerRotation() {
            return getConstrained("gray_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedFacing() {
            return getConstrained("gray_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedOccupied() {
            return getConstrained("gray_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedPart() {
            return getConstrained("gray_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayGlazedTerracottaFacing() {
            return getConstrained("gray_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayShulkerBoxFacing() {
            return getConstrained("gray_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneEast() {
            return getConstrained("gray_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneNorth() {
            return getConstrained("gray_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneSouth() {
            return getConstrained("gray_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWaterlogged() {
            return getConstrained("gray_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWest() {
            return getConstrained("gray_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWallBannerFacing() {
            return getConstrained("gray_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenBannerRotation() {
            return getConstrained("green_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedFacing() {
            return getConstrained("green_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedOccupied() {
            return getConstrained("green_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedPart() {
            return getConstrained("green_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenGlazedTerracottaFacing() {
            return getConstrained("green_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenShulkerBoxFacing() {
            return getConstrained("green_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneEast() {
            return getConstrained("green_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneNorth() {
            return getConstrained("green_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneSouth() {
            return getConstrained("green_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWaterlogged() {
            return getConstrained("green_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWest() {
            return getConstrained("green_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWallBannerFacing() {
            return getConstrained("green_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> hayBlockAxis() {
            return getConstrained("hay_block/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> heavyWeightedPressurePlatePower() {
            return getConstrained("heavy_weighted_pressure_plate/power");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> hopperEnabled() {
            return getConstrained("hopper/enabled");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> hopperFacing() {
            return getConstrained("hopper/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralFanWaterlogged() {
            return getConstrained("horn_coral_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWallFanFacing() {
            return getConstrained("horn_coral_wall_fan/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWallFanWaterlogged() {
            return getConstrained("horn_coral_wall_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsEast() {
            return getConstrained("iron_bars/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsNorth() {
            return getConstrained("iron_bars/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsSouth() {
            return getConstrained("iron_bars/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsWaterlogged() {
            return getConstrained("iron_bars/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsWest() {
            return getConstrained("iron_bars/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorFacing() {
            return getConstrained("iron_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorHalf() {
            return getConstrained("iron_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorHinge() {
            return getConstrained("iron_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorOpen() {
            return getConstrained("iron_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorPowered() {
            return getConstrained("iron_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorFacing() {
            return getConstrained("iron_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorHalf() {
            return getConstrained("iron_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorOpen() {
            return getConstrained("iron_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorPowered() {
            return getConstrained("iron_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorWaterlogged() {
            return getConstrained("iron_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jackOLanternFacing() {
            return getConstrained("jack_o_lantern/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jukeboxHasRecord() {
            return getConstrained("jukebox/has_record");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonFace() {
            return getConstrained("jungle_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonFacing() {
            return getConstrained("jungle_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonPowered() {
            return getConstrained("jungle_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorFacing() {
            return getConstrained("jungle_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorHalf() {
            return getConstrained("jungle_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorHinge() {
            return getConstrained("jungle_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorOpen() {
            return getConstrained("jungle_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorPowered() {
            return getConstrained("jungle_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceEast() {
            return getConstrained("jungle_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceNorth() {
            return getConstrained("jungle_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceSouth() {
            return getConstrained("jungle_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceWaterlogged() {
            return getConstrained("jungle_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceWest() {
            return getConstrained("jungle_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateFacing() {
            return getConstrained("jungle_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateInWall() {
            return getConstrained("jungle_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateOpen() {
            return getConstrained("jungle_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGatePowered() {
            return getConstrained("jungle_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesDistance() {
            return getConstrained("jungle_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesPersistent() {
            return getConstrained("jungle_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLogAxis() {
            return getConstrained("jungle_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> junglePressurePlatePowered() {
            return getConstrained("jungle_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSaplingStage() {
            return getConstrained("jungle_sapling/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSlabType() {
            return getConstrained("jungle_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSlabWaterlogged() {
            return getConstrained("jungle_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsFacing() {
            return getConstrained("jungle_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsHalf() {
            return getConstrained("jungle_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsShape() {
            return getConstrained("jungle_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsWaterlogged() {
            return getConstrained("jungle_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorFacing() {
            return getConstrained("jungle_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorHalf() {
            return getConstrained("jungle_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorOpen() {
            return getConstrained("jungle_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorPowered() {
            return getConstrained("jungle_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorWaterlogged() {
            return getConstrained("jungle_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWoodAxis() {
            return getConstrained("jungle_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> kelpAge() {
            return getConstrained("kelp/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ladderFacing() {
            return getConstrained("ladder/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ladderWaterlogged() {
            return getConstrained("ladder/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> largeFernHalf() {
            return getConstrained("large_fern/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lavaFalling() {
            return getConstrained("fluid/lava/falling");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lavaLevel() {
            return getConstrained("lava/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> leverFace() {
            return getConstrained("lever/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> leverFacing() {
            return getConstrained("lever/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> leverPowered() {
            return getConstrained("lever/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBannerRotation() {
            return getConstrained("light_blue_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedFacing() {
            return getConstrained("light_blue_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedOccupied() {
            return getConstrained("light_blue_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedPart() {
            return getConstrained("light_blue_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueGlazedTerracottaFacing() {
            return getConstrained("light_blue_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueShulkerBoxFacing() {
            return getConstrained("light_blue_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneEast() {
            return getConstrained("light_blue_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneNorth() {
            return getConstrained("light_blue_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneSouth() {
            return getConstrained("light_blue_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWaterlogged() {
            return getConstrained("light_blue_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWest() {
            return getConstrained("light_blue_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWallBannerFacing() {
            return getConstrained("light_blue_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBannerRotation() {
            return getConstrained("light_gray_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedFacing() {
            return getConstrained("light_gray_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedOccupied() {
            return getConstrained("light_gray_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedPart() {
            return getConstrained("light_gray_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayGlazedTerracottaFacing() {
            return getConstrained("light_gray_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayShulkerBoxFacing() {
            return getConstrained("light_gray_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneEast() {
            return getConstrained("light_gray_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneNorth() {
            return getConstrained("light_gray_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneSouth() {
            return getConstrained("light_gray_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWaterlogged() {
            return getConstrained("light_gray_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWest() {
            return getConstrained("light_gray_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWallBannerFacing() {
            return getConstrained("light_gray_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightWeightedPressurePlatePower() {
            return getConstrained("light_weighted_pressure_plate/power");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lilacHalf() {
            return getConstrained("lilac/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeBannerRotation() {
            return getConstrained("lime_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedFacing() {
            return getConstrained("lime_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedOccupied() {
            return getConstrained("lime_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedPart() {
            return getConstrained("lime_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeGlazedTerracottaFacing() {
            return getConstrained("lime_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeShulkerBoxFacing() {
            return getConstrained("lime_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneEast() {
            return getConstrained("lime_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneNorth() {
            return getConstrained("lime_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneSouth() {
            return getConstrained("lime_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWaterlogged() {
            return getConstrained("lime_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWest() {
            return getConstrained("lime_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWallBannerFacing() {
            return getConstrained("lime_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBannerRotation() {
            return getConstrained("magenta_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedFacing() {
            return getConstrained("magenta_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedOccupied() {
            return getConstrained("magenta_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedPart() {
            return getConstrained("magenta_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaGlazedTerracottaFacing() {
            return getConstrained("magenta_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaShulkerBoxFacing() {
            return getConstrained("magenta_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneEast() {
            return getConstrained("magenta_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneNorth() {
            return getConstrained("magenta_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneSouth() {
            return getConstrained("magenta_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWaterlogged() {
            return getConstrained("magenta_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWest() {
            return getConstrained("magenta_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWallBannerFacing() {
            return getConstrained("magenta_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> melonStemAge() {
            return getConstrained("melon_stem/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallUp() {
            return getConstrained("mossy_cobblestone_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWaterlogged() {
            return getConstrained("mossy_cobblestone_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> movingPistonFacing() {
            return getConstrained("moving_piston/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> movingPistonType() {
            return getConstrained("moving_piston/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemDown() {
            return getConstrained("mushroom_stem/down");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemEast() {
            return getConstrained("mushroom_stem/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemNorth() {
            return getConstrained("mushroom_stem/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemSouth() {
            return getConstrained("mushroom_stem/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemUp() {
            return getConstrained("mushroom_stem/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemWest() {
            return getConstrained("mushroom_stem/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> myceliumSnowy() {
            return getConstrained("mycelium/snowy");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceEast() {
            return getConstrained("nether_brick_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceNorth() {
            return getConstrained("nether_brick_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceSouth() {
            return getConstrained("nether_brick_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceWaterlogged() {
            return getConstrained("nether_brick_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceWest() {
            return getConstrained("nether_brick_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickSlabType() {
            return getConstrained("nether_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickSlabWaterlogged() {
            return getConstrained("nether_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsFacing() {
            return getConstrained("nether_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsHalf() {
            return getConstrained("nether_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsShape() {
            return getConstrained("nether_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsWaterlogged() {
            return getConstrained("nether_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherPortalAxis() {
            return getConstrained("nether_portal/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherWartAge() {
            return getConstrained("nether_wart/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockInstrument() {
            return getConstrained("note_block/instrument");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockNote() {
            return getConstrained("note_block/note");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockPowered() {
            return getConstrained("note_block/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonFace() {
            return getConstrained("oak_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonFacing() {
            return getConstrained("oak_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonPowered() {
            return getConstrained("oak_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorFacing() {
            return getConstrained("oak_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorHalf() {
            return getConstrained("oak_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorHinge() {
            return getConstrained("oak_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorOpen() {
            return getConstrained("oak_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorPowered() {
            return getConstrained("oak_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceEast() {
            return getConstrained("oak_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceNorth() {
            return getConstrained("oak_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceSouth() {
            return getConstrained("oak_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceWaterlogged() {
            return getConstrained("oak_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceWest() {
            return getConstrained("oak_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateFacing() {
            return getConstrained("oak_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateInWall() {
            return getConstrained("oak_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateOpen() {
            return getConstrained("oak_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGatePowered() {
            return getConstrained("oak_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesDistance() {
            return getConstrained("oak_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesPersistent() {
            return getConstrained("oak_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakLogAxis() {
            return getConstrained("oak_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakPressurePlatePowered() {
            return getConstrained("oak_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakSaplingStage() {
            return getConstrained("oak_sapling/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakSlabType() {
            return getConstrained("oak_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakSlabWaterlogged() {
            return getConstrained("oak_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsFacing() {
            return getConstrained("oak_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsHalf() {
            return getConstrained("oak_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsShape() {
            return getConstrained("oak_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsWaterlogged() {
            return getConstrained("oak_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorFacing() {
            return getConstrained("oak_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorHalf() {
            return getConstrained("oak_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorOpen() {
            return getConstrained("oak_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorPowered() {
            return getConstrained("oak_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorWaterlogged() {
            return getConstrained("oak_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWoodAxis() {
            return getConstrained("oak_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> observerFacing() {
            return getConstrained("observer/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> observerPowered() {
            return getConstrained("observer/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBannerRotation() {
            return getConstrained("orange_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedFacing() {
            return getConstrained("orange_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedOccupied() {
            return getConstrained("orange_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedPart() {
            return getConstrained("orange_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeGlazedTerracottaFacing() {
            return getConstrained("orange_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeShulkerBoxFacing() {
            return getConstrained("orange_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneEast() {
            return getConstrained("orange_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneNorth() {
            return getConstrained("orange_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneSouth() {
            return getConstrained("orange_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWaterlogged() {
            return getConstrained("orange_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWest() {
            return getConstrained("orange_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWallBannerFacing() {
            return getConstrained("orange_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> peonyHalf() {
            return getConstrained("peony/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabType() {
            return getConstrained("petrified_oak_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabWaterlogged() {
            return getConstrained("petrified_oak_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBannerRotation() {
            return getConstrained("pink_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedFacing() {
            return getConstrained("pink_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedOccupied() {
            return getConstrained("pink_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedPart() {
            return getConstrained("pink_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkGlazedTerracottaFacing() {
            return getConstrained("pink_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkShulkerBoxFacing() {
            return getConstrained("pink_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneEast() {
            return getConstrained("pink_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneNorth() {
            return getConstrained("pink_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneSouth() {
            return getConstrained("pink_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneWaterlogged() {
            return getConstrained("pink_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneWest() {
            return getConstrained("pink_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWallBannerFacing() {
            return getConstrained("pink_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pistonExtended() {
            return getConstrained("piston/extended");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pistonFacing() {
            return getConstrained("piston/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadFacing() {
            return getConstrained("piston_head/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadShort() {
            return getConstrained("piston_head/short");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadType() {
            return getConstrained("piston_head/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> playerHeadRotation() {
            return getConstrained("player_head/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> playerWallHeadFacing() {
            return getConstrained("player_wall_head/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> podzolSnowy() {
            return getConstrained("podzol/snowy");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> potatoesAge() {
            return getConstrained("potatoes/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailPowered() {
            return getConstrained("powered_rail/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailShape() {
            return getConstrained("powered_rail/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickSlabType() {
            return getConstrained("prismarine_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickSlabWaterlogged() {
            return getConstrained("prismarine_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsFacing() {
            return getConstrained("prismarine_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsHalf() {
            return getConstrained("prismarine_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsShape() {
            return getConstrained("prismarine_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsWaterlogged() {
            return getConstrained("prismarine_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineSlabType() {
            return getConstrained("prismarine_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineSlabWaterlogged() {
            return getConstrained("prismarine_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsFacing() {
            return getConstrained("prismarine_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsHalf() {
            return getConstrained("prismarine_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsShape() {
            return getConstrained("prismarine_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsWaterlogged() {
            return getConstrained("prismarine_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pumpkinStemAge() {
            return getConstrained("pumpkin_stem/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBannerRotation() {
            return getConstrained("purple_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedFacing() {
            return getConstrained("purple_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedOccupied() {
            return getConstrained("purple_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedPart() {
            return getConstrained("purple_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleGlazedTerracottaFacing() {
            return getConstrained("purple_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleShulkerBoxFacing() {
            return getConstrained("purple_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneEast() {
            return getConstrained("purple_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneNorth() {
            return getConstrained("purple_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneSouth() {
            return getConstrained("purple_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWaterlogged() {
            return getConstrained("purple_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWest() {
            return getConstrained("purple_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWallBannerFacing() {
            return getConstrained("purple_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurPillarAxis() {
            return getConstrained("purpur_pillar/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurSlabType() {
            return getConstrained("purpur_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurSlabWaterlogged() {
            return getConstrained("purpur_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsFacing() {
            return getConstrained("purpur_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsHalf() {
            return getConstrained("purpur_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsShape() {
            return getConstrained("purpur_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsWaterlogged() {
            return getConstrained("purpur_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzPillarAxis() {
            return getConstrained("quartz_pillar/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzSlabType() {
            return getConstrained("quartz_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzSlabWaterlogged() {
            return getConstrained("quartz_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsFacing() {
            return getConstrained("quartz_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsHalf() {
            return getConstrained("quartz_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsShape() {
            return getConstrained("quartz_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsWaterlogged() {
            return getConstrained("quartz_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> railShape() {
            return getConstrained("rail/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redBannerRotation() {
            return getConstrained("red_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redBedFacing() {
            return getConstrained("red_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redBedOccupied() {
            return getConstrained("red_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redBedPart() {
            return getConstrained("red_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redGlazedTerracottaFacing() {
            return getConstrained("red_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockDown() {
            return getConstrained("red_mushroom_block/down");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockEast() {
            return getConstrained("red_mushroom_block/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockNorth() {
            return getConstrained("red_mushroom_block/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockSouth() {
            return getConstrained("red_mushroom_block/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockUp() {
            return getConstrained("red_mushroom_block/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockWest() {
            return getConstrained("red_mushroom_block/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneSlabType() {
            return getConstrained("red_sandstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneSlabWaterlogged() {
            return getConstrained("red_sandstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsFacing() {
            return getConstrained("red_sandstone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsHalf() {
            return getConstrained("red_sandstone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsShape() {
            return getConstrained("red_sandstone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsWaterlogged() {
            return getConstrained("red_sandstone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redShulkerBoxFacing() {
            return getConstrained("red_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneEast() {
            return getConstrained("red_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneNorth() {
            return getConstrained("red_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneSouth() {
            return getConstrained("red_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneWaterlogged() {
            return getConstrained("red_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneWest() {
            return getConstrained("red_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWallBannerFacing() {
            return getConstrained("red_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneLampLit() {
            return getConstrained("redstone_lamp/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneOreLit() {
            return getConstrained("redstone_ore/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneTorchLit() {
            return getConstrained("redstone_torch/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWallTorchFacing() {
            return getConstrained("redstone_wall_torch/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWallTorchLit() {
            return getConstrained("redstone_wall_torch/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireEast() {
            return getConstrained("redstone_wire/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireNorth() {
            return getConstrained("redstone_wire/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWirePower() {
            return getConstrained("redstone_wire/power");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireSouth() {
            return getConstrained("redstone_wire/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireWest() {
            return getConstrained("redstone_wire/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterDelay() {
            return getConstrained("repeater/delay");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterFacing() {
            return getConstrained("repeater/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterLocked() {
            return getConstrained("repeater/locked");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterPowered() {
            return getConstrained("repeater/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> repeatingCommandBlockConditional() {
            return getConstrained("repeating_command_block/conditional");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> repeatingCommandBlockFacing() {
            return getConstrained("repeating_command_block/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> roseBushHalf() {
            return getConstrained("rose_bush/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneSlabType() {
            return getConstrained("sandstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneSlabWaterlogged() {
            return getConstrained("sandstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsFacing() {
            return getConstrained("sandstone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsHalf() {
            return getConstrained("sandstone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsShape() {
            return getConstrained("sandstone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsWaterlogged() {
            return getConstrained("sandstone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> seaPicklePickles() {
            return getConstrained("sea_pickle/pickles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> seaPickleWaterlogged() {
            return getConstrained("sea_pickle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> shulkerBoxFacing() {
            return getConstrained("shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> signRotation() {
            return getConstrained("oak_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> signWaterlogged() {
            return getConstrained("oak_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullRotation() {
            return getConstrained("skeleton_skull/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullFacing() {
            return getConstrained("skeleton_wall_skull/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowLayers() {
            return getConstrained("snow/layers");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonFace() {
            return getConstrained("spruce_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonFacing() {
            return getConstrained("spruce_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonPowered() {
            return getConstrained("spruce_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorFacing() {
            return getConstrained("spruce_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorHalf() {
            return getConstrained("spruce_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorHinge() {
            return getConstrained("spruce_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorOpen() {
            return getConstrained("spruce_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorPowered() {
            return getConstrained("spruce_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceEast() {
            return getConstrained("spruce_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceNorth() {
            return getConstrained("spruce_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceSouth() {
            return getConstrained("spruce_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceWaterlogged() {
            return getConstrained("spruce_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceWest() {
            return getConstrained("spruce_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateFacing() {
            return getConstrained("spruce_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateInWall() {
            return getConstrained("spruce_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateOpen() {
            return getConstrained("spruce_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGatePowered() {
            return getConstrained("spruce_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesDistance() {
            return getConstrained("spruce_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesPersistent() {
            return getConstrained("spruce_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLogAxis() {
            return getConstrained("spruce_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sprucePressurePlatePowered() {
            return getConstrained("spruce_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSaplingStage() {
            return getConstrained("spruce_sapling/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSlabType() {
            return getConstrained("spruce_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSlabWaterlogged() {
            return getConstrained("spruce_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsFacing() {
            return getConstrained("spruce_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsHalf() {
            return getConstrained("spruce_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsShape() {
            return getConstrained("spruce_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsWaterlogged() {
            return getConstrained("spruce_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorFacing() {
            return getConstrained("spruce_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorHalf() {
            return getConstrained("spruce_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorOpen() {
            return getConstrained("spruce_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorPowered() {
            return getConstrained("spruce_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorWaterlogged() {
            return getConstrained("spruce_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWoodAxis() {
            return getConstrained("spruce_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stickyPistonExtended() {
            return getConstrained("sticky_piston/extended");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stickyPistonFacing() {
            return getConstrained("sticky_piston/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickSlabType() {
            return getConstrained("stone_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickSlabWaterlogged() {
            return getConstrained("stone_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsFacing() {
            return getConstrained("stone_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsHalf() {
            return getConstrained("stone_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsShape() {
            return getConstrained("stone_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsWaterlogged() {
            return getConstrained("stone_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonFace() {
            return getConstrained("stone_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonFacing() {
            return getConstrained("stone_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonPowered() {
            return getConstrained("stone_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stonePressurePlatePowered() {
            return getConstrained("stone_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneSlabType() {
            return getConstrained("stone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneSlabWaterlogged() {
            return getConstrained("stone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedAcaciaLogAxis() {
            return getConstrained("stripped_acacia_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedAcaciaWoodAxis() {
            return getConstrained("stripped_acacia_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchLogAxis() {
            return getConstrained("stripped_birch_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchWoodAxis() {
            return getConstrained("stripped_birch_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakLogAxis() {
            return getConstrained("stripped_dark_oak_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakWoodAxis() {
            return getConstrained("stripped_dark_oak_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleLogAxis() {
            return getConstrained("stripped_jungle_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleWoodAxis() {
            return getConstrained("stripped_jungle_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakLogAxis() {
            return getConstrained("stripped_oak_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakWoodAxis() {
            return getConstrained("stripped_oak_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceLogAxis() {
            return getConstrained("stripped_spruce_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceWoodAxis() {
            return getConstrained("stripped_spruce_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> structureBlockMode() {
            return getConstrained("structure_block/mode");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sugarCaneAge() {
            return getConstrained("sugar_cane/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sunflowerHalf() {
            return getConstrained("sunflower/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tallGrassHalf() {
            return getConstrained("tall_grass/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tallSeagrassHalf() {
            return getConstrained("tall_seagrass/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestFacing() {
            return getConstrained("trapped_chest/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestType() {
            return getConstrained("trapped_chest/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestWaterlogged() {
            return getConstrained("trapped_chest/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireAttached() {
            return getConstrained("tripwire/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireDisarmed() {
            return getConstrained("tripwire/disarmed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireEast() {
            return getConstrained("tripwire/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireNorth() {
            return getConstrained("tripwire/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwirePowered() {
            return getConstrained("tripwire/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireSouth() {
            return getConstrained("tripwire/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireWest() {
            return getConstrained("tripwire/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookAttached() {
            return getConstrained("tripwire_hook/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookFacing() {
            return getConstrained("tripwire_hook/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookPowered() {
            return getConstrained("tripwire_hook/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralFanWaterlogged() {
            return getConstrained("tube_coral_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWallFanFacing() {
            return getConstrained("tube_coral_wall_fan/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWallFanWaterlogged() {
            return getConstrained("tube_coral_wall_fan/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggEggs() {
            return getConstrained("turtle_egg/eggs");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggHatch() {
            return getConstrained("turtle_egg/hatch");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> vineEast() {
            return getConstrained("vine/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> vineNorth() {
            return getConstrained("vine/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> vineSouth() {
            return getConstrained("vine/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> vineUp() {
            return getConstrained("vine/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> vineWest() {
            return getConstrained("vine/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> wallSignFacing() {
            return getConstrained("oak_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> wallSignWaterlogged() {
            return getConstrained("oak_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> wallTorchFacing() {
            return getConstrained("wall_torch/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waterFalling() {
            return getConstrained("fluid/water/falling");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waterLevel() {
            return getConstrained("water/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> wheatAge() {
            return getConstrained("wheat/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBannerRotation() {
            return getConstrained("white_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedFacing() {
            return getConstrained("white_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedOccupied() {
            return getConstrained("white_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedPart() {
            return getConstrained("white_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteGlazedTerracottaFacing() {
            return getConstrained("white_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteShulkerBoxFacing() {
            return getConstrained("white_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneEast() {
            return getConstrained("white_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneNorth() {
            return getConstrained("white_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneSouth() {
            return getConstrained("white_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWaterlogged() {
            return getConstrained("white_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWest() {
            return getConstrained("white_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWallBannerFacing() {
            return getConstrained("white_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonSkullRotation() {
            return getConstrained("wither_skeleton_skull/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonWallSkullFacing() {
            return getConstrained("wither_skeleton_wall_skull/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBannerRotation() {
            return getConstrained("yellow_banner/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedFacing() {
            return getConstrained("yellow_bed/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedOccupied() {
            return getConstrained("yellow_bed/occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedPart() {
            return getConstrained("yellow_bed/part");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowGlazedTerracottaFacing() {
            return getConstrained("yellow_glazed_terracotta/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowShulkerBoxFacing() {
            return getConstrained("yellow_shulker_box/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneEast() {
            return getConstrained("yellow_stained_glass_pane/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneNorth() {
            return getConstrained("yellow_stained_glass_pane/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneSouth() {
            return getConstrained("yellow_stained_glass_pane/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWaterlogged() {
            return getConstrained("yellow_stained_glass_pane/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWest() {
            return getConstrained("yellow_stained_glass_pane/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWallBannerFacing() {
            return getConstrained("yellow_wall_banner/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadRotation() {
            return getConstrained("zombie_head/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadFacing() {
            return getConstrained("zombie_wall_head/facing");
        }

    }

    static class ImagesImpl extends Minecraft1122PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaDoorBottom() {
            return get("textures/block/acacia_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaDoorTop() {
            return get("textures/block/acacia_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaLeaves() {
            return get("textures/block/acacia_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaLog() {
            return get("textures/block/acacia_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaLogTop() {
            return get("textures/block/acacia_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaPlanks() {
            return get("textures/block/acacia_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaSapling() {
            return get("textures/block/acacia_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blockAcaciaTrapdoor() {
            return get("textures/block/acacia_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockActivatorRail() {
            return get("textures/block/activator_rail.png");
        }

        @Override
        public @Nullable Resource<Image> blockActivatorRailOn() {
            return get("textures/block/activator_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockAllium() {
            return get("textures/block/allium.png");
        }

        @Override
        public @Nullable Resource<Image> blockAndesite() {
            return get("textures/block/andesite.png");
        }

        @Override
        public @Nullable Resource<Image> blockAnvil() {
            return get("textures/block/anvil.png");
        }

        @Override
        public @Nullable Resource<Image> blockAnvilTop() {
            return get("textures/block/anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockAttachedMelonStem() {
            return get("textures/block/attached_melon_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockAttachedPumpkinStem() {
            return get("textures/block/attached_pumpkin_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockAzureBluet() {
            return get("textures/block/azure_bluet.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeetrootsStage0() {
            return get("textures/block/beetroots_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeetrootsStage1() {
            return get("textures/block/beetroots_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeetrootsStage2() {
            return get("textures/block/beetroots_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeetrootsStage3() {
            return get("textures/block/beetroots_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> blockBirchDoorBottom() {
            return get("textures/block/birch_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockBirchDoorTop() {
            return get("textures/block/birch_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBirchLeaves() {
            return get("textures/block/birch_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockBirchLog() {
            return get("textures/block/birch_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockBirchLogTop() {
            return get("textures/block/birch_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBirchPlanks() {
            return get("textures/block/birch_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockBirchSapling() {
            return get("textures/block/birch_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blockBirchTrapdoor() {
            return get("textures/block/birch_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackConcrete() {
            return get("textures/block/black_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackConcretePowder() {
            return get("textures/block/black_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackGlazedTerracotta() {
            return get("textures/block/black_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackShulkerBox() {
            return get("textures/block/black_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackStainedGlass() {
            return get("textures/block/black_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackStainedGlassPaneTop() {
            return get("textures/block/black_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackTerracotta() {
            return get("textures/block/black_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackWool() {
            return get("textures/block/black_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueConcrete() {
            return get("textures/block/blue_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueConcretePowder() {
            return get("textures/block/blue_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueGlazedTerracotta() {
            return get("textures/block/blue_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueIce() {
            return get("textures/block/blue_ice.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueOrchid() {
            return get("textures/block/blue_orchid.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueShulkerBox() {
            return get("textures/block/blue_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueStainedGlass() {
            return get("textures/block/blue_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueStainedGlassPaneTop() {
            return get("textures/block/blue_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueTerracotta() {
            return get("textures/block/blue_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueWool() {
            return get("textures/block/blue_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrainCoral() {
            return get("textures/block/brain_coral.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrainCoralBlock() {
            return get("textures/block/brain_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrainCoralFan() {
            return get("textures/block/brain_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> blockBricks() {
            return get("textures/block/bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownConcrete() {
            return get("textures/block/brown_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownConcretePowder() {
            return get("textures/block/brown_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownGlazedTerracotta() {
            return get("textures/block/brown_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownMushroom() {
            return get("textures/block/brown_mushroom.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownMushroomBlock() {
            return get("textures/block/brown_mushroom_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownShulkerBox() {
            return get("textures/block/brown_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownStainedGlass() {
            return get("textures/block/brown_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownStainedGlassPaneTop() {
            return get("textures/block/brown_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownTerracotta() {
            return get("textures/block/brown_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownWool() {
            return get("textures/block/brown_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockBubbleCoral() {
            return get("textures/block/bubble_coral.png");
        }

        @Override
        public @Nullable Resource<Image> blockBubbleCoralBlock() {
            return get("textures/block/bubble_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockBubbleCoralFan() {
            return get("textures/block/bubble_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> blockCarrotsStage0() {
            return get("textures/block/carrots_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blockCarrotsStage1() {
            return get("textures/block/carrots_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blockCarrotsStage2() {
            return get("textures/block/carrots_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blockCarrotsStage3() {
            return get("textures/block/carrots_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> blockCarvedPumpkin() {
            return get("textures/block/carved_pumpkin.png");
        }

        @Override
        public @Nullable Resource<Image> blockChippedAnvilTop() {
            return get("textures/block/chipped_anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledQuartzBlock() {
            return get("textures/block/chiseled_quartz_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledQuartzBlockTop() {
            return get("textures/block/chiseled_quartz_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledRedSandstone() {
            return get("textures/block/chiseled_red_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledSandstone() {
            return get("textures/block/chiseled_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledStoneBricks() {
            return get("textures/block/chiseled_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockCobweb() {
            return get("textures/block/cobweb.png");
        }

        @Override
        public @Nullable Resource<Image> blockCocoaStage0() {
            return get("textures/block/cocoa_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blockCocoaStage1() {
            return get("textures/block/cocoa_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blockCocoaStage2() {
            return get("textures/block/cocoa_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blockComparator() {
            return get("textures/block/comparator.png");
        }

        @Override
        public @Nullable Resource<Image> blockConduit() {
            return get("textures/block/conduit.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrackedStoneBricks() {
            return get("textures/block/cracked_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockCutRedSandstone() {
            return get("textures/block/cut_red_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockCutSandstone() {
            return get("textures/block/cut_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockCyanConcrete() {
            return get("textures/block/cyan_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockCyanConcretePowder() {
            return get("textures/block/cyan_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockCyanGlazedTerracotta() {
            return get("textures/block/cyan_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockCyanShulkerBox() {
            return get("textures/block/cyan_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockCyanStainedGlass() {
            return get("textures/block/cyan_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockCyanStainedGlassPaneTop() {
            return get("textures/block/cyan_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCyanTerracotta() {
            return get("textures/block/cyan_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockCyanWool() {
            return get("textures/block/cyan_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockDamagedAnvilTop() {
            return get("textures/block/damaged_anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockDandelion() {
            return get("textures/block/dandelion.png");
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakDoorBottom() {
            return get("textures/block/dark_oak_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakDoorTop() {
            return get("textures/block/dark_oak_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakLeaves() {
            return get("textures/block/dark_oak_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakLog() {
            return get("textures/block/dark_oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakLogTop() {
            return get("textures/block/dark_oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakPlanks() {
            return get("textures/block/dark_oak_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakSapling() {
            return get("textures/block/dark_oak_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blockDarkOakTrapdoor() {
            return get("textures/block/dark_oak_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockDarkPrismarine() {
            return get("textures/block/dark_prismarine.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadBrainCoralBlock() {
            return get("textures/block/dead_brain_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadBrainCoralFan() {
            return get("textures/block/dead_brain_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadBubbleCoralBlock() {
            return get("textures/block/dead_bubble_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadBubbleCoralFan() {
            return get("textures/block/dead_bubble_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadBush() {
            return get("textures/block/dead_bush.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadFireCoralBlock() {
            return get("textures/block/dead_fire_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadFireCoralFan() {
            return get("textures/block/dead_fire_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadHornCoralBlock() {
            return get("textures/block/dead_horn_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadHornCoralFan() {
            return get("textures/block/dead_horn_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadTubeCoralBlock() {
            return get("textures/block/dead_tube_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeadTubeCoralFan() {
            return get("textures/block/dead_tube_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> blockDetectorRail() {
            return get("textures/block/detector_rail.png");
        }

        @Override
        public @Nullable Resource<Image> blockDetectorRailOn() {
            return get("textures/block/detector_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockDiorite() {
            return get("textures/block/diorite.png");
        }

        @Override
        public @Nullable Resource<Image> blockDispenserFront() {
            return get("textures/block/dispenser_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockDriedKelpBottom() {
            return get("textures/block/dried_kelp_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockDriedKelpSide() {
            return get("textures/block/dried_kelp_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockDriedKelpTop() {
            return get("textures/block/dried_kelp_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockDropperFront() {
            return get("textures/block/dropper_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockEndPortalFrameEye() {
            return get("textures/block/end_portal_frame_eye.png");
        }

        @Override
        public @Nullable Resource<Image> blockEndPortalFrameSide() {
            return get("textures/block/end_portal_frame_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockEndPortalFrameTop() {
            return get("textures/block/end_portal_frame_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockEndStoneBricks() {
            return get("textures/block/end_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockFarmland() {
            return get("textures/block/farmland.png");
        }

        @Override
        public @Nullable Resource<Image> blockFarmlandMoist() {
            return get("textures/block/farmland_moist.png");
        }

        @Override
        public @Nullable Resource<Image> blockFire0() {
            return get("textures/block/fire_0.png");
        }

        @Override
        public @Nullable Resource<Image> blockFire1() {
            return get("textures/block/fire_1.png");
        }

        @Override
        public @Nullable Resource<Image> blockFireCoral() {
            return get("textures/block/fire_coral.png");
        }

        @Override
        public @Nullable Resource<Image> blockFireCoralBlock() {
            return get("textures/block/fire_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockFireCoralFan() {
            return get("textures/block/fire_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> blockFurnaceFront() {
            return get("textures/block/furnace_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockGranite() {
            return get("textures/block/granite.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockGrassBlockSide() {
            return get("textures/block/grass_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrassBlockSideOverlay() {
            return get("textures/block/grass_block_side_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrassBlockSnow() {
            return get("textures/block/grass_block_snow.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrassBlockTop() {
            return get("textures/block/grass_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrayConcrete() {
            return get("textures/block/gray_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrayConcretePowder() {
            return get("textures/block/gray_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrayGlazedTerracotta() {
            return get("textures/block/gray_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrayShulkerBox() {
            return get("textures/block/gray_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrayStainedGlass() {
            return get("textures/block/gray_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrayStainedGlassPaneTop() {
            return get("textures/block/gray_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrayTerracotta() {
            return get("textures/block/gray_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrayWool() {
            return get("textures/block/gray_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockGreenConcrete() {
            return get("textures/block/green_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockGreenConcretePowder() {
            return get("textures/block/green_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockGreenGlazedTerracotta() {
            return get("textures/block/green_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockGreenShulkerBox() {
            return get("textures/block/green_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockGreenStainedGlass() {
            return get("textures/block/green_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockGreenStainedGlassPaneTop() {
            return get("textures/block/green_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockGreenTerracotta() {
            return get("textures/block/green_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockGreenWool() {
            return get("textures/block/green_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockHornCoral() {
            return get("textures/block/horn_coral.png");
        }

        @Override
        public @Nullable Resource<Image> blockHornCoralBlock() {
            return get("textures/block/horn_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockHornCoralFan() {
            return get("textures/block/horn_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> blockIronDoorBottom() {
            return get("textures/block/iron_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockIronDoorTop() {
            return get("textures/block/iron_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockItemFrame() {
            return get("textures/block/item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> blockJackOLantern() {
            return get("textures/block/jack_o_lantern.png");
        }

        @Override
        public @Nullable Resource<Image> blockJungleDoorBottom() {
            return get("textures/block/jungle_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockJungleDoorTop() {
            return get("textures/block/jungle_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockJungleLeaves() {
            return get("textures/block/jungle_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockJungleLog() {
            return get("textures/block/jungle_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockJungleLogTop() {
            return get("textures/block/jungle_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockJunglePlanks() {
            return get("textures/block/jungle_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockJungleSapling() {
            return get("textures/block/jungle_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blockJungleTrapdoor() {
            return get("textures/block/jungle_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockKelp() {
            return get("textures/block/kelp.png");
        }

        @Override
        public @Nullable Resource<Image> blockKelpPlant() {
            return get("textures/block/kelp_plant.png");
        }

        @Override
        public @Nullable Resource<Image> blockLargeFernBottom() {
            return get("textures/block/large_fern_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockLargeFernTop() {
            return get("textures/block/large_fern_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueConcrete() {
            return get("textures/block/light_blue_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueConcretePowder() {
            return get("textures/block/light_blue_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueGlazedTerracotta() {
            return get("textures/block/light_blue_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueShulkerBox() {
            return get("textures/block/light_blue_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueStainedGlass() {
            return get("textures/block/light_blue_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueStainedGlassPaneTop() {
            return get("textures/block/light_blue_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueTerracotta() {
            return get("textures/block/light_blue_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueWool() {
            return get("textures/block/light_blue_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayConcrete() {
            return get("textures/block/light_gray_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayConcretePowder() {
            return get("textures/block/light_gray_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayGlazedTerracotta() {
            return get("textures/block/light_gray_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayShulkerBox() {
            return get("textures/block/light_gray_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayStainedGlass() {
            return get("textures/block/light_gray_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayStainedGlassPaneTop() {
            return get("textures/block/light_gray_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayTerracotta() {
            return get("textures/block/light_gray_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayWool() {
            return get("textures/block/light_gray_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockLilacBottom() {
            return get("textures/block/lilac_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockLilacTop() {
            return get("textures/block/lilac_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockLilyPad() {
            return get("textures/block/lily_pad.png");
        }

        @Override
        public @Nullable Resource<Image> blockLimeConcrete() {
            return get("textures/block/lime_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockLimeConcretePowder() {
            return get("textures/block/lime_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockLimeGlazedTerracotta() {
            return get("textures/block/lime_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockLimeShulkerBox() {
            return get("textures/block/lime_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockLimeStainedGlass() {
            return get("textures/block/lime_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockLimeStainedGlassPaneTop() {
            return get("textures/block/lime_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockLimeTerracotta() {
            return get("textures/block/lime_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockLimeWool() {
            return get("textures/block/lime_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagentaConcrete() {
            return get("textures/block/magenta_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagentaConcretePowder() {
            return get("textures/block/magenta_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagentaGlazedTerracotta() {
            return get("textures/block/magenta_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagentaShulkerBox() {
            return get("textures/block/magenta_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagentaStainedGlass() {
            return get("textures/block/magenta_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagentaStainedGlassPaneTop() {
            return get("textures/block/magenta_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagentaTerracotta() {
            return get("textures/block/magenta_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagentaWool() {
            return get("textures/block/magenta_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockMelonStem() {
            return get("textures/block/melon_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockMossyCobblestone() {
            return get("textures/block/mossy_cobblestone.png");
        }

        @Override
        public @Nullable Resource<Image> blockMossyStoneBricks() {
            return get("textures/block/mossy_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockMushroomStem() {
            return get("textures/block/mushroom_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetherBricks() {
            return get("textures/block/nether_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetherPortal() {
            return get("textures/block/nether_portal.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetherQuartzOre() {
            return get("textures/block/nether_quartz_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetherWartStage0() {
            return get("textures/block/nether_wart_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetherWartStage1() {
            return get("textures/block/nether_wart_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetherWartStage2() {
            return get("textures/block/nether_wart_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blockNoteBlock() {
            return get("textures/block/note_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockOakDoorBottom() {
            return get("textures/block/oak_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockOakDoorTop() {
            return get("textures/block/oak_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockOakLeaves() {
            return get("textures/block/oak_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockOakLog() {
            return get("textures/block/oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockOakLogTop() {
            return get("textures/block/oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockOakPlanks() {
            return get("textures/block/oak_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockOakSapling() {
            return get("textures/block/oak_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blockOakTrapdoor() {
            return get("textures/block/oak_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockObserverBackOn() {
            return get("textures/block/observer_back_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeConcrete() {
            return get("textures/block/orange_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeConcretePowder() {
            return get("textures/block/orange_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeGlazedTerracotta() {
            return get("textures/block/orange_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeShulkerBox() {
            return get("textures/block/orange_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeStainedGlass() {
            return get("textures/block/orange_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeStainedGlassPaneTop() {
            return get("textures/block/orange_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeTerracotta() {
            return get("textures/block/orange_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeTulip() {
            return get("textures/block/orange_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeWool() {
            return get("textures/block/orange_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxeyeDaisy() {
            return get("textures/block/oxeye_daisy.png");
        }

        @Override
        public @Nullable Resource<Image> blockPackedIce() {
            return get("textures/block/packed_ice.png");
        }

        @Override
        public @Nullable Resource<Image> blockPeonyBottom() {
            return get("textures/block/peony_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockPeonyTop() {
            return get("textures/block/peony_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkConcrete() {
            return get("textures/block/pink_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkConcretePowder() {
            return get("textures/block/pink_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkGlazedTerracotta() {
            return get("textures/block/pink_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkShulkerBox() {
            return get("textures/block/pink_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkStainedGlass() {
            return get("textures/block/pink_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkStainedGlassPaneTop() {
            return get("textures/block/pink_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkTerracotta() {
            return get("textures/block/pink_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkTulip() {
            return get("textures/block/pink_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkWool() {
            return get("textures/block/pink_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockPistonTop() {
            return get("textures/block/piston_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPodzolSide() {
            return get("textures/block/podzol_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockPodzolTop() {
            return get("textures/block/podzol_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPolishedAndesite() {
            return get("textures/block/polished_andesite.png");
        }

        @Override
        public @Nullable Resource<Image> blockPolishedDiorite() {
            return get("textures/block/polished_diorite.png");
        }

        @Override
        public @Nullable Resource<Image> blockPolishedGranite() {
            return get("textures/block/polished_granite.png");
        }

        @Override
        public @Nullable Resource<Image> blockPoppy() {
            return get("textures/block/poppy.png");
        }

        @Override
        public @Nullable Resource<Image> blockPotatoesStage0() {
            return get("textures/block/potatoes_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blockPotatoesStage1() {
            return get("textures/block/potatoes_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blockPotatoesStage2() {
            return get("textures/block/potatoes_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blockPotatoesStage3() {
            return get("textures/block/potatoes_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> blockPoweredRail() {
            return get("textures/block/powered_rail.png");
        }

        @Override
        public @Nullable Resource<Image> blockPoweredRailOn() {
            return get("textures/block/powered_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockPrismarine() {
            return get("textures/block/prismarine.png");
        }

        @Override
        public @Nullable Resource<Image> blockPumpkinStem() {
            return get("textures/block/pumpkin_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpleConcrete() {
            return get("textures/block/purple_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpleConcretePowder() {
            return get("textures/block/purple_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpleGlazedTerracotta() {
            return get("textures/block/purple_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpleShulkerBox() {
            return get("textures/block/purple_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpleStainedGlass() {
            return get("textures/block/purple_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpleStainedGlassPaneTop() {
            return get("textures/block/purple_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpleTerracotta() {
            return get("textures/block/purple_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpleWool() {
            return get("textures/block/purple_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockQuartzPillar() {
            return get("textures/block/quartz_pillar.png");
        }

        @Override
        public @Nullable Resource<Image> blockQuartzPillarTop() {
            return get("textures/block/quartz_pillar_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockRail() {
            return get("textures/block/rail.png");
        }

        @Override
        public @Nullable Resource<Image> blockRailCorner() {
            return get("textures/block/rail_corner.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedConcrete() {
            return get("textures/block/red_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedConcretePowder() {
            return get("textures/block/red_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedGlazedTerracotta() {
            return get("textures/block/red_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedMushroom() {
            return get("textures/block/red_mushroom.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedMushroomBlock() {
            return get("textures/block/red_mushroom_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedNetherBricks() {
            return get("textures/block/red_nether_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedSandstone() {
            return get("textures/block/red_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedShulkerBox() {
            return get("textures/block/red_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedStainedGlass() {
            return get("textures/block/red_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedStainedGlassPaneTop() {
            return get("textures/block/red_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedTerracotta() {
            return get("textures/block/red_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedTulip() {
            return get("textures/block/red_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedWool() {
            return get("textures/block/red_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneLamp() {
            return get("textures/block/redstone_lamp.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedstoneTorch() {
            return get("textures/block/redstone_torch.png");
        }

        @Override
        public @Nullable Resource<Image> blockRepeater() {
            return get("textures/block/repeater.png");
        }

        @Override
        public @Nullable Resource<Image> blockRoseBushBottom() {
            return get("textures/block/rose_bush_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockRoseBushTop() {
            return get("textures/block/rose_bush_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSandstone() {
            return get("textures/block/sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockSeaPickle() {
            return get("textures/block/sea_pickle.png");
        }

        @Override
        public @Nullable Resource<Image> blockSeagrass() {
            return get("textures/block/seagrass.png");
        }

        @Override
        public @Nullable Resource<Image> blockShulkerBox() {
            return get("textures/block/shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockSlimeBlock() {
            return get("textures/block/slime_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockSpawner() {
            return get("textures/block/spawner.png");
        }

        @Override
        public @Nullable Resource<Image> blockSpruceDoorBottom() {
            return get("textures/block/spruce_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSpruceDoorTop() {
            return get("textures/block/spruce_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSpruceLeaves() {
            return get("textures/block/spruce_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockSpruceLog() {
            return get("textures/block/spruce_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockSpruceLogTop() {
            return get("textures/block/spruce_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSprucePlanks() {
            return get("textures/block/spruce_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockSpruceSapling() {
            return get("textures/block/spruce_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blockSpruceTrapdoor() {
            return get("textures/block/spruce_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockStoneBricks() {
            return get("textures/block/stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedAcaciaLog() {
            return get("textures/block/stripped_acacia_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedAcaciaLogTop() {
            return get("textures/block/stripped_acacia_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedBirchLog() {
            return get("textures/block/stripped_birch_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedBirchLogTop() {
            return get("textures/block/stripped_birch_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedDarkOakLog() {
            return get("textures/block/stripped_dark_oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedDarkOakLogTop() {
            return get("textures/block/stripped_dark_oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedJungleLog() {
            return get("textures/block/stripped_jungle_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedJungleLogTop() {
            return get("textures/block/stripped_jungle_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedOakLog() {
            return get("textures/block/stripped_oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedOakLogTop() {
            return get("textures/block/stripped_oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedSpruceLog() {
            return get("textures/block/stripped_spruce_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedSpruceLogTop() {
            return get("textures/block/stripped_spruce_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSugarCane() {
            return get("textures/block/sugar_cane.png");
        }

        @Override
        public @Nullable Resource<Image> blockSunflowerBack() {
            return get("textures/block/sunflower_back.png");
        }

        @Override
        public @Nullable Resource<Image> blockSunflowerBottom() {
            return get("textures/block/sunflower_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSunflowerFront() {
            return get("textures/block/sunflower_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockSunflowerTop() {
            return get("textures/block/sunflower_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockTallGrassBottom() {
            return get("textures/block/tall_grass_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockTallGrassTop() {
            return get("textures/block/tall_grass_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockTallSeagrassBottom() {
            return get("textures/block/tall_seagrass_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockTallSeagrassTop() {
            return get("textures/block/tall_seagrass_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockTerracotta() {
            return get("textures/block/terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockTorch() {
            return get("textures/block/torch.png");
        }

        @Override
        public @Nullable Resource<Image> blockTripwire() {
            return get("textures/block/tripwire.png");
        }

        @Override
        public @Nullable Resource<Image> blockTripwireHook() {
            return get("textures/block/tripwire_hook.png");
        }

        @Override
        public @Nullable Resource<Image> blockTubeCoral() {
            return get("textures/block/tube_coral.png");
        }

        @Override
        public @Nullable Resource<Image> blockTubeCoralBlock() {
            return get("textures/block/tube_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockTubeCoralFan() {
            return get("textures/block/tube_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> blockTurtleEgg() {
            return get("textures/block/turtle_egg.png");
        }

        @Override
        public @Nullable Resource<Image> blockTurtleEggSlightlyCracked() {
            return get("textures/block/turtle_egg_slightly_cracked.png");
        }

        @Override
        public @Nullable Resource<Image> blockTurtleEggVeryCracked() {
            return get("textures/block/turtle_egg_very_cracked.png");
        }

        @Override
        public @Nullable Resource<Image> blockWetSponge() {
            return get("textures/block/wet_sponge.png");
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage0() {
            return get("textures/block/wheat_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage1() {
            return get("textures/block/wheat_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage2() {
            return get("textures/block/wheat_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage3() {
            return get("textures/block/wheat_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage4() {
            return get("textures/block/wheat_stage4.png");
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage5() {
            return get("textures/block/wheat_stage5.png");
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage6() {
            return get("textures/block/wheat_stage6.png");
        }

        @Override
        public @Nullable Resource<Image> blockWheatStage7() {
            return get("textures/block/wheat_stage7.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteConcrete() {
            return get("textures/block/white_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteConcretePowder() {
            return get("textures/block/white_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteGlazedTerracotta() {
            return get("textures/block/white_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteShulkerBox() {
            return get("textures/block/white_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteStainedGlass() {
            return get("textures/block/white_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteStainedGlassPaneTop() {
            return get("textures/block/white_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteTerracotta() {
            return get("textures/block/white_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteTulip() {
            return get("textures/block/white_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteWool() {
            return get("textures/block/white_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blockYellowConcrete() {
            return get("textures/block/yellow_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blockYellowConcretePowder() {
            return get("textures/block/yellow_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blockYellowGlazedTerracotta() {
            return get("textures/block/yellow_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockYellowShulkerBox() {
            return get("textures/block/yellow_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blockYellowStainedGlass() {
            return get("textures/block/yellow_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockYellowStainedGlassPaneTop() {
            return get("textures/block/yellow_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockYellowTerracotta() {
            return get("textures/block/yellow_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blockYellowWool() {
            return get("textures/block/yellow_wool.png");
        }

        @Override
        public @Nullable Resource<Image> entityBedLightGray() {
            return get("textures/entity/bed/light_gray.png");
        }

        @Override
        public @Nullable Resource<Image> entityBoatAcacia() {
            return get("textures/entity/boat/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> entityBoatBirch() {
            return get("textures/entity/boat/birch.png");
        }

        @Override
        public @Nullable Resource<Image> entityBoatDarkOak() {
            return get("textures/entity/boat/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> entityBoatJungle() {
            return get("textures/entity/boat/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> entityBoatOak() {
            return get("textures/entity/boat/oak.png");
        }

        @Override
        public @Nullable Resource<Image> entityBoatSpruce() {
            return get("textures/entity/boat/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> entityConduitBase() {
            return get("textures/entity/conduit/base.png");
        }

        @Override
        public @Nullable Resource<Image> entityConduitBreakParticle() {
            return get("textures/entity/conduit/break_particle.png");
        }

        @Override
        public @Nullable Resource<Image> entityConduitCage() {
            return get("textures/entity/conduit/cage.png");
        }

        @Override
        public @Nullable Resource<Image> entityConduitClosedEye() {
            return get("textures/entity/conduit/closed_eye.png");
        }

        @Override
        public @Nullable Resource<Image> entityConduitOpenEye() {
            return get("textures/entity/conduit/open_eye.png");
        }

        @Override
        public @Nullable Resource<Image> entityConduitWind() {
            return get("textures/entity/conduit/wind.png");
        }

        @Override
        public @Nullable Resource<Image> entityConduitWindVertical() {
            return get("textures/entity/conduit/wind_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> entityDolphin() {
            return get("textures/entity/dolphin.png");
        }

        @Override
        public @Nullable Resource<Image> entityEndCrystalEndCrystal() {
            return get("textures/entity/end_crystal/end_crystal.png");
        }

        @Override
        public @Nullable Resource<Image> entityEndCrystalEndCrystalBeam() {
            return get("textures/entity/end_crystal/end_crystal_beam.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishCod() {
            return get("textures/entity/fish/cod.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishPufferfish() {
            return get("textures/entity/fish/pufferfish.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishSalmon() {
            return get("textures/entity/fish/salmon.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalA() {
            return get("textures/entity/fish/tropical_a.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalAPattern1() {
            return get("textures/entity/fish/tropical_a_pattern_1.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalAPattern2() {
            return get("textures/entity/fish/tropical_a_pattern_2.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalAPattern3() {
            return get("textures/entity/fish/tropical_a_pattern_3.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalAPattern4() {
            return get("textures/entity/fish/tropical_a_pattern_4.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalAPattern5() {
            return get("textures/entity/fish/tropical_a_pattern_5.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalAPattern6() {
            return get("textures/entity/fish/tropical_a_pattern_6.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalB() {
            return get("textures/entity/fish/tropical_b.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalBPattern1() {
            return get("textures/entity/fish/tropical_b_pattern_1.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalBPattern2() {
            return get("textures/entity/fish/tropical_b_pattern_2.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalBPattern3() {
            return get("textures/entity/fish/tropical_b_pattern_3.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalBPattern4() {
            return get("textures/entity/fish/tropical_b_pattern_4.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalBPattern5() {
            return get("textures/entity/fish/tropical_b_pattern_5.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishTropicalBPattern6() {
            return get("textures/entity/fish/tropical_b_pattern_6.png");
        }

        @Override
        public @Nullable Resource<Image> entityIllagerEvokerFangs() {
            return get("textures/entity/illager/evoker_fangs.png");
        }

        @Override
        public @Nullable Resource<Image> entityIllagerIllusioner() {
            return get("textures/entity/illager/illusioner.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaBrown() {
            return get("textures/entity/llama/brown.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaCreamy() {
            return get("textures/entity/llama/creamy.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorBlack() {
            return get("textures/entity/llama/decor/black.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorBlue() {
            return get("textures/entity/llama/decor/blue.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorBrown() {
            return get("textures/entity/llama/decor/brown.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorCyan() {
            return get("textures/entity/llama/decor/cyan.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorGray() {
            return get("textures/entity/llama/decor/gray.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorGreen() {
            return get("textures/entity/llama/decor/green.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorLightBlue() {
            return get("textures/entity/llama/decor/light_blue.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorLightGray() {
            return get("textures/entity/llama/decor/light_gray.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorLime() {
            return get("textures/entity/llama/decor/lime.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorMagenta() {
            return get("textures/entity/llama/decor/magenta.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorOrange() {
            return get("textures/entity/llama/decor/orange.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorPink() {
            return get("textures/entity/llama/decor/pink.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorPurple() {
            return get("textures/entity/llama/decor/purple.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorRed() {
            return get("textures/entity/llama/decor/red.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorWhite() {
            return get("textures/entity/llama/decor/white.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorYellow() {
            return get("textures/entity/llama/decor/yellow.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaGray() {
            return get("textures/entity/llama/gray.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaWhite() {
            return get("textures/entity/llama/white.png");
        }

        @Override
        public @Nullable Resource<Image> entityPhantom() {
            return get("textures/entity/phantom.png");
        }

        @Override
        public @Nullable Resource<Image> entityPhantomEyes() {
            return get("textures/entity/phantom_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulker() {
            return get("textures/entity/shulker/shulker.png");
        }

        @Override
        public @Nullable Resource<Image> entityShulkerShulkerLightGray() {
            return get("textures/entity/shulker/shulker_light_gray.png");
        }

        @Override
        public @Nullable Resource<Image> entitySnowGolem() {
            return get("textures/entity/snow_golem.png");
        }

        @Override
        public @Nullable Resource<Image> entityTrident() {
            return get("textures/entity/trident.png");
        }

        @Override
        public @Nullable Resource<Image> entityTridentRiptide() {
            return get("textures/entity/trident_riptide.png");
        }

        @Override
        public @Nullable Resource<Image> entityTurtleBigSeaTurtle() {
            return get("textures/entity/turtle/big_sea_turtle.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieDrowned() {
            return get("textures/entity/zombie/drowned.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieDrownedOuterLayer() {
            return get("textures/entity/zombie/drowned_outer_layer.png");
        }

        @Override
        public @Nullable Resource<Image> fontAccented() {
            return get("textures/font/accented.png");
        }

        @Override
        public @Nullable Resource<Image> fontNonlatinEuropean() {
            return get("textures/font/nonlatin_european.png");
        }

        @Override
        public @Nullable Resource<Image> guiRecipeButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiTitleBackgroundPanoramaOverlay() {
            return get("textures/gui/title/background/panorama_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemAcaciaDoor() {
            return get("textures/item/acacia_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemArmorStand() {
            return get("textures/item/armor_stand.png");
        }

        @Override
        public @Nullable Resource<Image> itemBakedPotato() {
            return get("textures/item/baked_potato.png");
        }

        @Override
        public @Nullable Resource<Image> itemBeef() {
            return get("textures/item/beef.png");
        }

        @Override
        public @Nullable Resource<Image> itemBirchDoor() {
            return get("textures/item/birch_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemBoneMeal() {
            return get("textures/item/bone_meal.png");
        }

        @Override
        public @Nullable Resource<Image> itemBow() {
            return get("textures/item/bow.png");
        }

        @Override
        public @Nullable Resource<Image> itemBucket() {
            return get("textures/item/bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemCactusGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemChestMinecart() {
            return get("textures/item/chest_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemChicken() {
            return get("textures/item/chicken.png");
        }

        @Override
        public @Nullable Resource<Image> itemCocoaBeans() {
            return get("textures/item/cocoa_beans.png");
        }

        @Override
        public @Nullable Resource<Image> itemCod() {
            return get("textures/item/cod.png");
        }

        @Override
        public @Nullable Resource<Image> itemCodBucket() {
            return get("textures/item/cod_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemCommandBlockMinecart() {
            return get("textures/item/command_block_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemCookedBeef() {
            return get("textures/item/cooked_beef.png");
        }

        @Override
        public @Nullable Resource<Image> itemCookedChicken() {
            return get("textures/item/cooked_chicken.png");
        }

        @Override
        public @Nullable Resource<Image> itemCookedCod() {
            return get("textures/item/cooked_cod.png");
        }

        @Override
        public @Nullable Resource<Image> itemCookedMutton() {
            return get("textures/item/cooked_mutton.png");
        }

        @Override
        public @Nullable Resource<Image> itemCookedPorkchop() {
            return get("textures/item/cooked_porkchop.png");
        }

        @Override
        public @Nullable Resource<Image> itemCookedRabbit() {
            return get("textures/item/cooked_rabbit.png");
        }

        @Override
        public @Nullable Resource<Image> itemCookedSalmon() {
            return get("textures/item/cooked_salmon.png");
        }

        @Override
        public @Nullable Resource<Image> itemCyanDye() {
            return get("textures/item/cyan_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemDandelionYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDarkOakDoor() {
            return get("textures/item/dark_oak_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemDriedKelp() {
            return get("textures/item/dried_kelp.png");
        }

        @Override
        public @Nullable Resource<Image> itemEnchantedBook() {
            return get("textures/item/enchanted_book.png");
        }

        @Override
        public @Nullable Resource<Image> itemFermentedSpiderEye() {
            return get("textures/item/fermented_spider_eye.png");
        }

        @Override
        public @Nullable Resource<Image> itemFilledMap() {
            return get("textures/item/filled_map.png");
        }

        @Override
        public @Nullable Resource<Image> itemFilledMapMarkings() {
            return get("textures/item/filled_map_markings.png");
        }

        @Override
        public @Nullable Resource<Image> itemFireCharge() {
            return get("textures/item/fire_charge.png");
        }

        @Override
        public @Nullable Resource<Image> itemFireworkRocket() {
            return get("textures/item/firework_rocket.png");
        }

        @Override
        public @Nullable Resource<Image> itemFireworkStar() {
            return get("textures/item/firework_star.png");
        }

        @Override
        public @Nullable Resource<Image> itemFireworkStarOverlay() {
            return get("textures/item/firework_star_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemFishingRod() {
            return get("textures/item/fishing_rod.png");
        }

        @Override
        public @Nullable Resource<Image> itemFurnaceMinecart() {
            return get("textures/item/furnace_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemGlassBottle() {
            return get("textures/item/glass_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> itemGlisteringMelonSlice() {
            return get("textures/item/glistering_melon_slice.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenApple() {
            return get("textures/item/golden_apple.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenAxe() {
            return get("textures/item/golden_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenBoots() {
            return get("textures/item/golden_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenCarrot() {
            return get("textures/item/golden_carrot.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenChestplate() {
            return get("textures/item/golden_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenHelmet() {
            return get("textures/item/golden_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenHoe() {
            return get("textures/item/golden_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenHorseArmor() {
            return get("textures/item/golden_horse_armor.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenLeggings() {
            return get("textures/item/golden_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenPickaxe() {
            return get("textures/item/golden_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenShovel() {
            return get("textures/item/golden_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoldenSword() {
            return get("textures/item/golden_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemGrayDye() {
            return get("textures/item/gray_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemHeartOfTheSea() {
            return get("textures/item/heart_of_the_sea.png");
        }

        @Override
        public @Nullable Resource<Image> itemHopperMinecart() {
            return get("textures/item/hopper_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemInkSac() {
            return get("textures/item/ink_sac.png");
        }

        @Override
        public @Nullable Resource<Image> itemIronDoor() {
            return get("textures/item/iron_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemJungleDoor() {
            return get("textures/item/jungle_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemKelp() {
            return get("textures/item/kelp.png");
        }

        @Override
        public @Nullable Resource<Image> itemLapisLazuli() {
            return get("textures/item/lapis_lazuli.png");
        }

        @Override
        public @Nullable Resource<Image> itemLavaBucket() {
            return get("textures/item/lava_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemLightBlueDye() {
            return get("textures/item/light_blue_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemLightGrayDye() {
            return get("textures/item/light_gray_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemLimeDye() {
            return get("textures/item/lime_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemLingeringPotion() {
            return get("textures/item/lingering_potion.png");
        }

        @Override
        public @Nullable Resource<Image> itemMagentaDye() {
            return get("textures/item/magenta_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemMap() {
            return get("textures/item/map.png");
        }

        @Override
        public @Nullable Resource<Image> itemMelonSeeds() {
            return get("textures/item/melon_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> itemMelonSlice() {
            return get("textures/item/melon_slice.png");
        }

        @Override
        public @Nullable Resource<Image> itemMilkBucket() {
            return get("textures/item/milk_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemMinecart() {
            return get("textures/item/minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDisc11() {
            return get("textures/item/music_disc_11.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDisc13() {
            return get("textures/item/music_disc_13.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscBlocks() {
            return get("textures/item/music_disc_blocks.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscCat() {
            return get("textures/item/music_disc_cat.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscChirp() {
            return get("textures/item/music_disc_chirp.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscFar() {
            return get("textures/item/music_disc_far.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscMall() {
            return get("textures/item/music_disc_mall.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscMellohi() {
            return get("textures/item/music_disc_mellohi.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscStal() {
            return get("textures/item/music_disc_stal.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscStrad() {
            return get("textures/item/music_disc_strad.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscWait() {
            return get("textures/item/music_disc_wait.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscWard() {
            return get("textures/item/music_disc_ward.png");
        }

        @Override
        public @Nullable Resource<Image> itemMutton() {
            return get("textures/item/mutton.png");
        }

        @Override
        public @Nullable Resource<Image> itemNautilusShell() {
            return get("textures/item/nautilus_shell.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetherBrick() {
            return get("textures/item/nether_brick.png");
        }

        @Override
        public @Nullable Resource<Image> itemOakDoor() {
            return get("textures/item/oak_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemOrangeDye() {
            return get("textures/item/orange_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemPhantomMembrane() {
            return get("textures/item/phantom_membrane.png");
        }

        @Override
        public @Nullable Resource<Image> itemPinkDye() {
            return get("textures/item/pink_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemPoisonousPotato() {
            return get("textures/item/poisonous_potato.png");
        }

        @Override
        public @Nullable Resource<Image> itemPoppedChorusFruit() {
            return get("textures/item/popped_chorus_fruit.png");
        }

        @Override
        public @Nullable Resource<Image> itemPorkchop() {
            return get("textures/item/porkchop.png");
        }

        @Override
        public @Nullable Resource<Image> itemPotion() {
            return get("textures/item/potion.png");
        }

        @Override
        public @Nullable Resource<Image> itemPufferfish() {
            return get("textures/item/pufferfish.png");
        }

        @Override
        public @Nullable Resource<Image> itemPufferfishBucket() {
            return get("textures/item/pufferfish_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemPumpkinSeeds() {
            return get("textures/item/pumpkin_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> itemPurpleDye() {
            return get("textures/item/purple_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemRabbit() {
            return get("textures/item/rabbit.png");
        }

        @Override
        public @Nullable Resource<Image> itemRedstone() {
            return get("textures/item/redstone.png");
        }

        @Override
        public @Nullable Resource<Image> itemRoseRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSalmon() {
            return get("textures/item/salmon.png");
        }

        @Override
        public @Nullable Resource<Image> itemSalmonBucket() {
            return get("textures/item/salmon_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemScute() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSeaPickle() {
            return get("textures/item/sea_pickle.png");
        }

        @Override
        public @Nullable Resource<Image> itemSeagrass() {
            return get("textures/item/seagrass.png");
        }

        @Override
        public @Nullable Resource<Image> itemSlimeBall() {
            return get("textures/item/slime_ball.png");
        }

        @Override
        public @Nullable Resource<Image> itemSplashPotion() {
            return get("textures/item/splash_potion.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpruceDoor() {
            return get("textures/item/spruce_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemSugarCane() {
            return get("textures/item/sugar_cane.png");
        }

        @Override
        public @Nullable Resource<Image> itemTntMinecart() {
            return get("textures/item/tnt_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemTotemOfUndying() {
            return get("textures/item/totem_of_undying.png");
        }

        @Override
        public @Nullable Resource<Image> itemTrident() {
            return get("textures/item/trident.png");
        }

        @Override
        public @Nullable Resource<Image> itemTropicalFish() {
            return get("textures/item/tropical_fish.png");
        }

        @Override
        public @Nullable Resource<Image> itemTropicalFishBucket() {
            return get("textures/item/tropical_fish_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemTurtleEgg() {
            return get("textures/item/turtle_egg.png");
        }

        @Override
        public @Nullable Resource<Image> itemTurtleHelmet() {
            return get("textures/item/turtle_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemWaterBucket() {
            return get("textures/item/water_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemWheatSeeds() {
            return get("textures/item/wheat_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> itemWoodenAxe() {
            return get("textures/item/wooden_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemWoodenHoe() {
            return get("textures/item/wooden_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemWoodenPickaxe() {
            return get("textures/item/wooden_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemWoodenShovel() {
            return get("textures/item/wooden_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemWoodenSword() {
            return get("textures/item/wooden_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemWritableBook() {
            return get("textures/item/writable_book.png");
        }

        @Override
        public @Nullable Resource<Image> itemWrittenBook() {
            return get("textures/item/written_book.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorTurtleLayer1() {
            return get("textures/models/armor/turtle_layer_1.png");
        }

    }

    static class ModelsImpl extends Minecraft1120PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaButton() {
            return get("models/block/acacia_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaButtonInventory() {
            return get("models/block/acacia_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaButtonPressed() {
            return get("models/block/acacia_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceGate() {
            return get("models/block/acacia_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceGateWall() {
            return get("models/block/acacia_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaFenceGateWallOpen() {
            return get("models/block/acacia_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaPressurePlate() {
            return get("models/block/acacia_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaPressurePlateDown() {
            return get("models/block/acacia_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaSlabTop() {
            return get("models/block/acacia_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaStairsInner() {
            return get("models/block/acacia_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaStairsOuter() {
            return get("models/block/acacia_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaTrapdoorBottom() {
            return get("models/block/acacia_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaTrapdoorOpen() {
            return get("models/block/acacia_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaTrapdoorTop() {
            return get("models/block/acacia_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockActivatorRailOn() {
            return get("models/block/activator_rail_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockActivatorRailOnRaisedNe() {
            return get("models/block/activator_rail_on_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> blockActivatorRailOnRaisedSw() {
            return get("models/block/activator_rail_on_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> blockAttachedMelonStem() {
            return get("models/block/attached_melon_stem.json");
        }

        @Override
        public @Nullable Resource<Model> blockAttachedPumpkinStem() {
            return get("models/block/attached_pumpkin_stem.json");
        }

        @Override
        public @Nullable Resource<Model> blockBanner() {
            return get("models/block/banner.json");
        }

        @Override
        public @Nullable Resource<Model> blockBarrier() {
            return get("models/block/barrier.json");
        }

        @Override
        public @Nullable Resource<Model> blockBed() {
            return get("models/block/bed.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchButton() {
            return get("models/block/birch_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchButtonInventory() {
            return get("models/block/birch_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchButtonPressed() {
            return get("models/block/birch_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceGate() {
            return get("models/block/birch_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceGateWall() {
            return get("models/block/birch_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchFenceGateWallOpen() {
            return get("models/block/birch_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchPressurePlate() {
            return get("models/block/birch_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchPressurePlateDown() {
            return get("models/block/birch_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchSlabTop() {
            return get("models/block/birch_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchStairsInner() {
            return get("models/block/birch_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchStairsOuter() {
            return get("models/block/birch_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchTrapdoorBottom() {
            return get("models/block/birch_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchTrapdoorOpen() {
            return get("models/block/birch_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchTrapdoorTop() {
            return get("models/block/birch_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackShulkerBox() {
            return get("models/block/black_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueIce() {
            return get("models/block/blue_ice.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueShulkerBox() {
            return get("models/block/blue_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrainCoral() {
            return get("models/block/brain_coral.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrainCoralBlock() {
            return get("models/block/brain_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrainCoralFan() {
            return get("models/block/brain_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrainCoralWallFan() {
            return get("models/block/brain_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrickSlabTop() {
            return get("models/block/brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrickStairsInner() {
            return get("models/block/brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrickStairsOuter() {
            return get("models/block/brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownMushroomBlockInventory() {
            return get("models/block/brown_mushroom_block_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownShulkerBox() {
            return get("models/block/brown_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockBubbleCoral() {
            return get("models/block/bubble_coral.json");
        }

        @Override
        public @Nullable Resource<Model> blockBubbleCoralBlock() {
            return get("models/block/bubble_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockBubbleCoralFan() {
            return get("models/block/bubble_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockBubbleCoralWallFan() {
            return get("models/block/bubble_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledRedSandstone() {
            return get("models/block/chiseled_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneSlabTop() {
            return get("models/block/cobblestone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneStairsInner() {
            return get("models/block/cobblestone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneStairsOuter() {
            return get("models/block/cobblestone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockCocoaStage0() {
            return get("models/block/cocoa_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> blockCocoaStage1() {
            return get("models/block/cocoa_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> blockCocoaStage2() {
            return get("models/block/cocoa_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> blockComparatorOn() {
            return get("models/block/comparator_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockComparatorOnSubtract() {
            return get("models/block/comparator_on_subtract.json");
        }

        @Override
        public @Nullable Resource<Model> blockComparatorSubtract() {
            return get("models/block/comparator_subtract.json");
        }

        @Override
        public @Nullable Resource<Model> blockConduit() {
            return get("models/block/conduit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCoralFan() {
            return get("models/block/coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockCoralWallFan() {
            return get("models/block/coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutRedSandstone() {
            return get("models/block/cut_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanShulkerBox() {
            return get("models/block/cyan_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakButton() {
            return get("models/block/dark_oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakButtonInventory() {
            return get("models/block/dark_oak_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakButtonPressed() {
            return get("models/block/dark_oak_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceGate() {
            return get("models/block/dark_oak_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceGateWall() {
            return get("models/block/dark_oak_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakFenceGateWallOpen() {
            return get("models/block/dark_oak_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakPressurePlate() {
            return get("models/block/dark_oak_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakPressurePlateDown() {
            return get("models/block/dark_oak_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakSlabTop() {
            return get("models/block/dark_oak_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakStairsInner() {
            return get("models/block/dark_oak_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakStairsOuter() {
            return get("models/block/dark_oak_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakTrapdoorBottom() {
            return get("models/block/dark_oak_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakTrapdoorOpen() {
            return get("models/block/dark_oak_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakTrapdoorTop() {
            return get("models/block/dark_oak_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkPrismarine() {
            return get("models/block/dark_prismarine.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkPrismarineSlab() {
            return get("models/block/dark_prismarine_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkPrismarineSlabTop() {
            return get("models/block/dark_prismarine_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkPrismarineStairs() {
            return get("models/block/dark_prismarine_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkPrismarineStairsInner() {
            return get("models/block/dark_prismarine_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkPrismarineStairsOuter() {
            return get("models/block/dark_prismarine_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadBrainCoralBlock() {
            return get("models/block/dead_brain_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadBrainCoralFan() {
            return get("models/block/dead_brain_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadBrainCoralWallFan() {
            return get("models/block/dead_brain_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadBubbleCoralBlock() {
            return get("models/block/dead_bubble_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadBubbleCoralFan() {
            return get("models/block/dead_bubble_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadBubbleCoralWallFan() {
            return get("models/block/dead_bubble_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadFireCoralBlock() {
            return get("models/block/dead_fire_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadFireCoralFan() {
            return get("models/block/dead_fire_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadFireCoralWallFan() {
            return get("models/block/dead_fire_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadHornCoralBlock() {
            return get("models/block/dead_horn_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadHornCoralFan() {
            return get("models/block/dead_horn_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadHornCoralWallFan() {
            return get("models/block/dead_horn_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadSeaPickle() {
            return get("models/block/dead_sea_pickle.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadTubeCoralBlock() {
            return get("models/block/dead_tube_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadTubeCoralFan() {
            return get("models/block/dead_tube_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeadTubeCoralWallFan() {
            return get("models/block/dead_tube_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockDetectorRailOn() {
            return get("models/block/detector_rail_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockDetectorRailOnRaisedNe() {
            return get("models/block/detector_rail_on_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> blockDetectorRailOnRaisedSw() {
            return get("models/block/detector_rail_on_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> blockDriedKelpBlock() {
            return get("models/block/dried_kelp_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndStoneBricks() {
            return get("models/block/end_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireCoral() {
            return get("models/block/fire_coral.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireCoralBlock() {
            return get("models/block/fire_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireCoralFan() {
            return get("models/block/fire_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockFireCoralWallFan() {
            return get("models/block/fire_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockFourDeadSeaPickles() {
            return get("models/block/four_dead_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> blockFourSeaPickles() {
            return get("models/block/four_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> blockFourSlightlyCrackedTurtleEggs() {
            return get("models/block/four_slightly_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockFourTurtleEggs() {
            return get("models/block/four_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockFourVeryCrackedTurtleEggs() {
            return get("models/block/four_very_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockFurnaceOn() {
            return get("models/block/furnace_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrass() {
            return get("models/block/short_grass.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrassBlockSnow() {
            return get("models/block/grass_block_snow.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayShulkerBox() {
            return get("models/block/gray_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenShulkerBox() {
            return get("models/block/green_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockHeavyWeightedPressurePlateDown() {
            return get("models/block/heavy_weighted_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockHornCoral() {
            return get("models/block/horn_coral.json");
        }

        @Override
        public @Nullable Resource<Model> blockHornCoralBlock() {
            return get("models/block/horn_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockHornCoralFan() {
            return get("models/block/horn_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockHornCoralWallFan() {
            return get("models/block/horn_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleButton() {
            return get("models/block/jungle_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleButtonInventory() {
            return get("models/block/jungle_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleButtonPressed() {
            return get("models/block/jungle_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceGate() {
            return get("models/block/jungle_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceGateWall() {
            return get("models/block/jungle_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleFenceGateWallOpen() {
            return get("models/block/jungle_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockJunglePressurePlate() {
            return get("models/block/jungle_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockJunglePressurePlateDown() {
            return get("models/block/jungle_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleSlabTop() {
            return get("models/block/jungle_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleStairsInner() {
            return get("models/block/jungle_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleStairsOuter() {
            return get("models/block/jungle_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleTrapdoorBottom() {
            return get("models/block/jungle_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleTrapdoorOpen() {
            return get("models/block/jungle_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleTrapdoorTop() {
            return get("models/block/jungle_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockKelp() {
            return get("models/block/kelp.json");
        }

        @Override
        public @Nullable Resource<Model> blockKelpPlant() {
            return get("models/block/kelp_plant.json");
        }

        @Override
        public @Nullable Resource<Model> blockLargeFernBottom() {
            return get("models/block/large_fern_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockLargeFernTop() {
            return get("models/block/large_fern_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockLeverOn() {
            return get("models/block/lever_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueShulkerBox() {
            return get("models/block/light_blue_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayConcrete() {
            return get("models/block/light_gray_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayConcretePowder() {
            return get("models/block/light_gray_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayGlazedTerracotta() {
            return get("models/block/light_gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayShulkerBox() {
            return get("models/block/light_gray_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayStainedGlassPaneNoside() {
            return get("models/block/light_gray_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayStainedGlassPaneNosideAlt() {
            return get("models/block/light_gray_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayStainedGlassPanePost() {
            return get("models/block/light_gray_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayStainedGlassPaneSide() {
            return get("models/block/light_gray_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayStainedGlassPaneSideAlt() {
            return get("models/block/light_gray_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightWeightedPressurePlateDown() {
            return get("models/block/light_weighted_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockLilacBottom() {
            return get("models/block/lilac_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockLilacTop() {
            return get("models/block/lilac_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeShulkerBox() {
            return get("models/block/lime_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaShulkerBox() {
            return get("models/block/magenta_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagmaBlock() {
            return get("models/block/magma_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemStage0() {
            return get("models/block/melon_stem_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemStage1() {
            return get("models/block/melon_stem_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemStage2() {
            return get("models/block/melon_stem_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemStage3() {
            return get("models/block/melon_stem_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemStage4() {
            return get("models/block/melon_stem_stage4.json");
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemStage5() {
            return get("models/block/melon_stem_stage5.json");
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemStage6() {
            return get("models/block/melon_stem_stage6.json");
        }

        @Override
        public @Nullable Resource<Model> blockMelonStemStage7() {
            return get("models/block/melon_stem_stage7.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyCobblestoneWallInventory() {
            return get("models/block/mossy_cobblestone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockMushroomBlockInside() {
            return get("models/block/mushroom_block_inside.json");
        }

        @Override
        public @Nullable Resource<Model> blockMushroomStemInventory() {
            return get("models/block/mushroom_stem_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickSlabTop() {
            return get("models/block/nether_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickStairsInner() {
            return get("models/block/nether_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickStairsOuter() {
            return get("models/block/nether_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherPortalEw() {
            return get("models/block/nether_portal_ew.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherPortalNs() {
            return get("models/block/nether_portal_ns.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakButtonInventory() {
            return get("models/block/oak_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakButtonPressed() {
            return get("models/block/oak_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceGateWall() {
            return get("models/block/oak_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakFenceGateWallOpen() {
            return get("models/block/oak_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakPressurePlateDown() {
            return get("models/block/oak_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakSlabTop() {
            return get("models/block/oak_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakStairsInner() {
            return get("models/block/oak_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakStairsOuter() {
            return get("models/block/oak_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakTrapdoorBottom() {
            return get("models/block/oak_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakTrapdoorOpen() {
            return get("models/block/oak_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakTrapdoorTop() {
            return get("models/block/oak_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockObserverOn() {
            return get("models/block/observer_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeShulkerBox() {
            return get("models/block/orange_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockPeonyBottom() {
            return get("models/block/peony_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockPeonyTop() {
            return get("models/block/peony_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPetrifiedOakSlabTop() {
            return get("models/block/petrified_oak_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkShulkerBox() {
            return get("models/block/pink_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockPistonBase() {
            return get("models/block/piston_base.json");
        }

        @Override
        public @Nullable Resource<Model> blockPistonInventory() {
            return get("models/block/piston_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedAndesite() {
            return get("models/block/polished_andesite.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDiorite() {
            return get("models/block/polished_diorite.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedGranite() {
            return get("models/block/polished_granite.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedAllium() {
            return get("models/block/potted_allium.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedAzureBluet() {
            return get("models/block/potted_azure_bluet.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedBlueOrchid() {
            return get("models/block/potted_blue_orchid.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedOrangeTulip() {
            return get("models/block/potted_orange_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedOxeyeDaisy() {
            return get("models/block/potted_oxeye_daisy.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedPinkTulip() {
            return get("models/block/potted_pink_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedRedTulip() {
            return get("models/block/potted_red_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedWhiteTulip() {
            return get("models/block/potted_white_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> blockPoweredRailOn() {
            return get("models/block/powered_rail_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockPoweredRailOnRaisedNe() {
            return get("models/block/powered_rail_on_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> blockPoweredRailOnRaisedSw() {
            return get("models/block/powered_rail_on_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> blockPoweredRailRaisedNe() {
            return get("models/block/powered_rail_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> blockPoweredRailRaisedSw() {
            return get("models/block/powered_rail_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarine() {
            return get("models/block/prismarine.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineBrickSlab() {
            return get("models/block/prismarine_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineBrickSlabTop() {
            return get("models/block/prismarine_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineBrickStairs() {
            return get("models/block/prismarine_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineBrickStairsInner() {
            return get("models/block/prismarine_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineBrickStairsOuter() {
            return get("models/block/prismarine_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineSlab() {
            return get("models/block/prismarine_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineSlabTop() {
            return get("models/block/prismarine_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineStairs() {
            return get("models/block/prismarine_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineStairsInner() {
            return get("models/block/prismarine_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineStairsOuter() {
            return get("models/block/prismarine_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemStage0() {
            return get("models/block/pumpkin_stem_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemStage1() {
            return get("models/block/pumpkin_stem_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemStage2() {
            return get("models/block/pumpkin_stem_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemStage3() {
            return get("models/block/pumpkin_stem_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemStage4() {
            return get("models/block/pumpkin_stem_stage4.json");
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemStage5() {
            return get("models/block/pumpkin_stem_stage5.json");
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemStage6() {
            return get("models/block/pumpkin_stem_stage6.json");
        }

        @Override
        public @Nullable Resource<Model> blockPumpkinStemStage7() {
            return get("models/block/pumpkin_stem_stage7.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleShulkerBox() {
            return get("models/block/purple_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpurPillar() {
            return get("models/block/purpur_pillar.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpurSlab() {
            return get("models/block/purpur_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpurSlabTop() {
            return get("models/block/purpur_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpurStairsInner() {
            return get("models/block/purpur_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpurStairsOuter() {
            return get("models/block/purpur_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockQuartzSlabTop() {
            return get("models/block/quartz_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockQuartzStairsInner() {
            return get("models/block/quartz_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockQuartzStairsOuter() {
            return get("models/block/quartz_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockRailCorner() {
            return get("models/block/rail_corner.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedMushroomBlockInventory() {
            return get("models/block/red_mushroom_block_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBricks() {
            return get("models/block/red_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstone() {
            return get("models/block/red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneSlab() {
            return get("models/block/red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneSlabTop() {
            return get("models/block/red_sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneStairsInner() {
            return get("models/block/red_sandstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneStairsOuter() {
            return get("models/block/red_sandstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedShulkerBox() {
            return get("models/block/red_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneDustDot() {
            return get("models/block/redstone_dust_dot.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneDustSide() {
            return get("models/block/redstone_dust_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneDustSide0() {
            return get("models/block/redstone_dust_side0.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneDustSide1() {
            return get("models/block/redstone_dust_side1.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneDustSideAlt() {
            return get("models/block/redstone_dust_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneDustSideAlt0() {
            return get("models/block/redstone_dust_side_alt0.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneDustSideAlt1() {
            return get("models/block/redstone_dust_side_alt1.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneDustUp() {
            return get("models/block/redstone_dust_up.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneLampOn() {
            return get("models/block/redstone_lamp_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneOreOn() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneTorchOff() {
            return get("models/block/redstone_torch_off.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneWallTorchOff() {
            return get("models/block/redstone_wall_torch_off.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater1tickLocked() {
            return get("models/block/repeater_1tick_locked.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater1tickOn() {
            return get("models/block/repeater_1tick_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater1tickOnLocked() {
            return get("models/block/repeater_1tick_on_locked.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater2tickLocked() {
            return get("models/block/repeater_2tick_locked.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater2tickOn() {
            return get("models/block/repeater_2tick_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater2tickOnLocked() {
            return get("models/block/repeater_2tick_on_locked.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater3tickLocked() {
            return get("models/block/repeater_3tick_locked.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater3tickOn() {
            return get("models/block/repeater_3tick_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater3tickOnLocked() {
            return get("models/block/repeater_3tick_on_locked.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater4tickLocked() {
            return get("models/block/repeater_4tick_locked.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater4tickOn() {
            return get("models/block/repeater_4tick_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockRepeater4tickOnLocked() {
            return get("models/block/repeater_4tick_on_locked.json");
        }

        @Override
        public @Nullable Resource<Model> blockRoseBushBottom() {
            return get("models/block/rose_bush_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockRoseBushTop() {
            return get("models/block/rose_bush_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneSlabTop() {
            return get("models/block/sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneStairsInner() {
            return get("models/block/sandstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneStairsOuter() {
            return get("models/block/sandstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockSeaPickle() {
            return get("models/block/sea_pickle.json");
        }

        @Override
        public @Nullable Resource<Model> blockSeagrass() {
            return get("models/block/seagrass.json");
        }

        @Override
        public @Nullable Resource<Model> blockShulkerBox() {
            return get("models/block/shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockSign() {
            return get("models/block/oak_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockSkull() {
            return get("models/block/skull.json");
        }

        @Override
        public @Nullable Resource<Model> blockSlab() {
            return get("models/block/slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockSlabTop() {
            return get("models/block/slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockSlightlyCrackedTurtleEgg() {
            return get("models/block/slightly_cracked_turtle_egg.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothRedSandstone() {
            return get("models/block/smooth_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceButton() {
            return get("models/block/spruce_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceButtonInventory() {
            return get("models/block/spruce_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceButtonPressed() {
            return get("models/block/spruce_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceGate() {
            return get("models/block/spruce_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceGateWall() {
            return get("models/block/spruce_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceFenceGateWallOpen() {
            return get("models/block/spruce_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockSprucePressurePlate() {
            return get("models/block/spruce_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockSprucePressurePlateDown() {
            return get("models/block/spruce_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceSlabTop() {
            return get("models/block/spruce_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceStairsInner() {
            return get("models/block/spruce_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceStairsOuter() {
            return get("models/block/spruce_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceTrapdoorBottom() {
            return get("models/block/spruce_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceTrapdoorOpen() {
            return get("models/block/spruce_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceTrapdoorTop() {
            return get("models/block/spruce_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockStickyPistonInventory() {
            return get("models/block/sticky_piston_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneBrickSlabTop() {
            return get("models/block/stone_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneBrickStairsInner() {
            return get("models/block/stone_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneBrickStairsOuter() {
            return get("models/block/stone_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneSlab() {
            return get("models/block/stone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneSlabDouble() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStoneSlabTop() {
            return get("models/block/stone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedAcaciaLog() {
            return get("models/block/stripped_acacia_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedAcaciaWood() {
            return get("models/block/stripped_acacia_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedBirchLog() {
            return get("models/block/stripped_birch_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedBirchWood() {
            return get("models/block/stripped_birch_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedDarkOakLog() {
            return get("models/block/stripped_dark_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedDarkOakWood() {
            return get("models/block/stripped_dark_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedJungleLog() {
            return get("models/block/stripped_jungle_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedJungleWood() {
            return get("models/block/stripped_jungle_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedOakLog() {
            return get("models/block/stripped_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedOakWood() {
            return get("models/block/stripped_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedSpruceLog() {
            return get("models/block/stripped_spruce_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedSpruceWood() {
            return get("models/block/stripped_spruce_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockSunflowerBottom() {
            return get("models/block/sunflower_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockSunflowerTop() {
            return get("models/block/sunflower_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockTallGrassBottom() {
            return get("models/block/tall_grass_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockTallGrassTop() {
            return get("models/block/tall_grass_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockTallSeagrassBottom() {
            return get("models/block/tall_seagrass_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockTallSeagrassTop() {
            return get("models/block/tall_seagrass_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFarmland() {
            return get("models/block/template_farmland.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFenceGate() {
            return get("models/block/template_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFenceGateOpen() {
            return get("models/block/template_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFenceGateWall() {
            return get("models/block/template_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFenceGateWallOpen() {
            return get("models/block/template_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateGlassPaneNoside() {
            return get("models/block/template_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateGlassPaneNosideAlt() {
            return get("models/block/template_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateGlassPanePost() {
            return get("models/block/template_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateGlassPaneSide() {
            return get("models/block/template_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateGlassPaneSideAlt() {
            return get("models/block/template_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateGlazedTerracotta() {
            return get("models/block/template_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateOrientableTrapdoorBottom() {
            return get("models/block/template_orientable_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateOrientableTrapdoorOpen() {
            return get("models/block/template_orientable_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateOrientableTrapdoorTop() {
            return get("models/block/template_orientable_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplatePiston() {
            return get("models/block/template_piston.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplatePistonHead() {
            return get("models/block/template_piston_head.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplatePistonHeadShort() {
            return get("models/block/template_piston_head_short.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateRailRaisedNe() {
            return get("models/block/template_rail_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateRailRaisedSw() {
            return get("models/block/template_rail_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateTorch() {
            return get("models/block/template_torch.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateTrapdoorBottom() {
            return get("models/block/template_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateTrapdoorOpen() {
            return get("models/block/template_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateTrapdoorTop() {
            return get("models/block/template_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateWallPost() {
            return get("models/block/template_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateWallSide() {
            return get("models/block/template_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockThreeDeadSeaPickles() {
            return get("models/block/three_dead_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> blockThreeSeaPickles() {
            return get("models/block/three_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> blockThreeSlightlyCrackedTurtleEggs() {
            return get("models/block/three_slightly_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockThreeTurtleEggs() {
            return get("models/block/three_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockThreeVeryCrackedTurtleEggs() {
            return get("models/block/three_very_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireHookAttachedOn() {
            return get("models/block/tripwire_hook_attached_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwireHookOn() {
            return get("models/block/tripwire_hook_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockTubeCoral() {
            return get("models/block/tube_coral.json");
        }

        @Override
        public @Nullable Resource<Model> blockTubeCoralBlock() {
            return get("models/block/tube_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockTubeCoralFan() {
            return get("models/block/tube_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockTubeCoralWallFan() {
            return get("models/block/tube_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> blockTurtleEgg() {
            return get("models/block/turtle_egg.json");
        }

        @Override
        public @Nullable Resource<Model> blockTwoDeadSeaPickles() {
            return get("models/block/two_dead_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> blockTwoSeaPickles() {
            return get("models/block/two_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> blockTwoSlightlyCrackedTurtleEggs() {
            return get("models/block/two_slightly_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockTwoTurtleEggs() {
            return get("models/block/two_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockTwoVeryCrackedTurtleEggs() {
            return get("models/block/two_very_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockVeryCrackedTurtleEgg() {
            return get("models/block/very_cracked_turtle_egg.json");
        }

        @Override
        public @Nullable Resource<Model> blockWetSponge() {
            return get("models/block/wet_sponge.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteShulkerBox() {
            return get("models/block/white_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowShulkerBox() {
            return get("models/block/yellow_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaButton() {
            return get("models/item/acacia_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaPressurePlate() {
            return get("models/item/acacia_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaTrapdoor() {
            return get("models/item/acacia_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaWood() {
            return get("models/item/acacia_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemAir() {
            return get("models/item/air.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchButton() {
            return get("models/item/birch_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchPressurePlate() {
            return get("models/item/birch_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchTrapdoor() {
            return get("models/item/birch_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchWood() {
            return get("models/item/birch_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackBanner() {
            return get("models/item/black_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackBed() {
            return get("models/item/black_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueBanner() {
            return get("models/item/blue_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueBed() {
            return get("models/item/blue_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueIce() {
            return get("models/item/blue_ice.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrainCoral() {
            return get("models/item/brain_coral.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrainCoralBlock() {
            return get("models/item/brain_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrainCoralFan() {
            return get("models/item/brain_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrainCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBrownBanner() {
            return get("models/item/brown_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownBed() {
            return get("models/item/brown_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemBubbleCoral() {
            return get("models/item/bubble_coral.json");
        }

        @Override
        public @Nullable Resource<Model> itemBubbleCoralBlock() {
            return get("models/item/bubble_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemBubbleCoralFan() {
            return get("models/item/bubble_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> itemBubbleCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCactusGreen() {
            return get("models/item/green_dye.json");
        }

        @Override
        public @Nullable Resource<Model> itemCodBucket() {
            return get("models/item/cod_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> itemCodSpawnEgg() {
            return get("models/item/cod_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemConduit() {
            return get("models/item/conduit.json");
        }

        @Override
        public @Nullable Resource<Model> itemCutRedSandstone() {
            return get("models/item/cut_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanBanner() {
            return get("models/item/cyan_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanBed() {
            return get("models/item/cyan_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemDandelionYellow() {
            return get("models/item/yellow_dye.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakButton() {
            return get("models/item/dark_oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakPressurePlate() {
            return get("models/item/dark_oak_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakTrapdoor() {
            return get("models/item/dark_oak_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakWood() {
            return get("models/item/dark_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkPrismarineSlab() {
            return get("models/item/dark_prismarine_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkPrismarineStairs() {
            return get("models/item/dark_prismarine_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadBrainCoralBlock() {
            return get("models/item/dead_brain_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadBrainCoralFan() {
            return get("models/item/dead_brain_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadBrainCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDeadBubbleCoralBlock() {
            return get("models/item/dead_bubble_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadBubbleCoralFan() {
            return get("models/item/dead_bubble_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadBubbleCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDeadFireCoralBlock() {
            return get("models/item/dead_fire_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadFireCoralFan() {
            return get("models/item/dead_fire_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadFireCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDeadHornCoralBlock() {
            return get("models/item/dead_horn_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadHornCoralFan() {
            return get("models/item/dead_horn_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadHornCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDeadTubeCoralBlock() {
            return get("models/item/dead_tube_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadTubeCoralFan() {
            return get("models/item/dead_tube_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeadTubeCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDebugStick() {
            return get("models/item/debug_stick.json");
        }

        @Override
        public @Nullable Resource<Model> itemDolphinSpawnEgg() {
            return get("models/item/dolphin_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemDonkeySpawnEgg() {
            return get("models/item/donkey_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemDragonHead() {
            return get("models/item/dragon_head.json");
        }

        @Override
        public @Nullable Resource<Model> itemDriedKelp() {
            return get("models/item/dried_kelp.json");
        }

        @Override
        public @Nullable Resource<Model> itemDriedKelpBlock() {
            return get("models/item/dried_kelp_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemDrownedSpawnEgg() {
            return get("models/item/drowned_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemElderGuardianSpawnEgg() {
            return get("models/item/elder_guardian_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemEndStoneBricks() {
            return get("models/item/end_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemEndermiteSpawnEgg() {
            return get("models/item/endermite_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemEvokerSpawnEgg() {
            return get("models/item/evoker_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemFireCoral() {
            return get("models/item/fire_coral.json");
        }

        @Override
        public @Nullable Resource<Model> itemFireCoralBlock() {
            return get("models/item/fire_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemFireCoralFan() {
            return get("models/item/fire_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> itemFireCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGrass() {
            return get("models/item/short_grass.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayBanner() {
            return get("models/item/gray_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayBed() {
            return get("models/item/gray_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenBanner() {
            return get("models/item/green_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenBed() {
            return get("models/item/green_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemGuardianSpawnEgg() {
            return get("models/item/guardian_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemHeartOfTheSea() {
            return get("models/item/heart_of_the_sea.json");
        }

        @Override
        public @Nullable Resource<Model> itemHornCoral() {
            return get("models/item/horn_coral.json");
        }

        @Override
        public @Nullable Resource<Model> itemHornCoralBlock() {
            return get("models/item/horn_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemHornCoralFan() {
            return get("models/item/horn_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> itemHornCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemHuskSpawnEgg() {
            return get("models/item/husk_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleButton() {
            return get("models/item/jungle_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemJunglePressurePlate() {
            return get("models/item/jungle_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleTrapdoor() {
            return get("models/item/jungle_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleWood() {
            return get("models/item/jungle_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemKelp() {
            return get("models/item/kelp.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueBanner() {
            return get("models/item/light_blue_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueBed() {
            return get("models/item/light_blue_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayBanner() {
            return get("models/item/light_gray_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayBed() {
            return get("models/item/light_gray_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayConcrete() {
            return get("models/item/light_gray_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayConcretePowder() {
            return get("models/item/light_gray_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayGlazedTerracotta() {
            return get("models/item/light_gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayShulkerBox() {
            return get("models/item/light_gray_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeBanner() {
            return get("models/item/lime_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeBed() {
            return get("models/item/lime_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemLingeringPotion() {
            return get("models/item/lingering_potion.json");
        }

        @Override
        public @Nullable Resource<Model> itemLlamaSpawnEgg() {
            return get("models/item/llama_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaBanner() {
            return get("models/item/magenta_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaBed() {
            return get("models/item/magenta_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagmaBlock() {
            return get("models/item/magma_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemMuleSpawnEgg() {
            return get("models/item/mule_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemMushroomStem() {
            return get("models/item/mushroom_stem.json");
        }

        @Override
        public @Nullable Resource<Model> itemNautilusShell() {
            return get("models/item/nautilus_shell.json");
        }

        @Override
        public @Nullable Resource<Model> itemOakWood() {
            return get("models/item/oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeBanner() {
            return get("models/item/orange_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeBed() {
            return get("models/item/orange_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemParrotSpawnEgg() {
            return get("models/item/parrot_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemPhantomMembrane() {
            return get("models/item/phantom_membrane.json");
        }

        @Override
        public @Nullable Resource<Model> itemPhantomSpawnEgg() {
            return get("models/item/phantom_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkBanner() {
            return get("models/item/pink_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkBed() {
            return get("models/item/pink_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolarBearSpawnEgg() {
            return get("models/item/polar_bear_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedAndesite() {
            return get("models/item/polished_andesite.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedDiorite() {
            return get("models/item/polished_diorite.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedGranite() {
            return get("models/item/polished_granite.json");
        }

        @Override
        public @Nullable Resource<Model> itemPoppedChorusFruit() {
            return get("models/item/popped_chorus_fruit.json");
        }

        @Override
        public @Nullable Resource<Model> itemPrismarineBrickSlab() {
            return get("models/item/prismarine_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemPrismarineBrickStairs() {
            return get("models/item/prismarine_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemPrismarineSlab() {
            return get("models/item/prismarine_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemPrismarineStairs() {
            return get("models/item/prismarine_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemPufferfishBucket() {
            return get("models/item/pufferfish_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> itemPufferfishSpawnEgg() {
            return get("models/item/pufferfish_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleBanner() {
            return get("models/item/purple_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleBed() {
            return get("models/item/purple_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemRabbitSpawnEgg() {
            return get("models/item/rabbit_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedBanner() {
            return get("models/item/red_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedNetherBricks() {
            return get("models/item/red_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemRoseRed() {
            return get("models/item/red_dye.json");
        }

        @Override
        public @Nullable Resource<Model> itemSalmonBucket() {
            return get("models/item/salmon_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> itemSalmonSpawnEgg() {
            return get("models/item/salmon_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemScute() {
            return get("models/item/turtle_scute.json");
        }

        @Override
        public @Nullable Resource<Model> itemSeaPickle() {
            return get("models/item/sea_pickle.json");
        }

        @Override
        public @Nullable Resource<Model> itemSeagrass() {
            return get("models/item/seagrass.json");
        }

        @Override
        public @Nullable Resource<Model> itemShulkerSpawnEgg() {
            return get("models/item/shulker_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSkeletonHorseSpawnEgg() {
            return get("models/item/skeleton_horse_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSlimeBlock() {
            return get("models/item/slime_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothQuartz() {
            return get("models/item/smooth_quartz.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothStone() {
            return get("models/item/smooth_stone.json");
        }

        @Override
        public @Nullable Resource<Model> itemSplashPotion() {
            return get("models/item/splash_potion.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceButton() {
            return get("models/item/spruce_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemSprucePressurePlate() {
            return get("models/item/spruce_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceTrapdoor() {
            return get("models/item/spruce_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceWood() {
            return get("models/item/spruce_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemStraySpawnEgg() {
            return get("models/item/stray_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedAcaciaLog() {
            return get("models/item/stripped_acacia_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedAcaciaWood() {
            return get("models/item/stripped_acacia_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedBirchLog() {
            return get("models/item/stripped_birch_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedBirchWood() {
            return get("models/item/stripped_birch_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedDarkOakLog() {
            return get("models/item/stripped_dark_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedDarkOakWood() {
            return get("models/item/stripped_dark_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedJungleLog() {
            return get("models/item/stripped_jungle_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedJungleWood() {
            return get("models/item/stripped_jungle_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedOakLog() {
            return get("models/item/stripped_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedOakWood() {
            return get("models/item/stripped_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedSpruceLog() {
            return get("models/item/stripped_spruce_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedSpruceWood() {
            return get("models/item/stripped_spruce_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemTemplateBanner() {
            return get("models/item/template_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemTemplateBed() {
            return get("models/item/template_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemTemplateShulkerBox() {
            return get("models/item/template_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> itemTemplateSkull() {
            return get("models/item/template_skull.json");
        }

        @Override
        public @Nullable Resource<Model> itemTemplateSpawnEgg() {
            return get("models/item/template_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemTotemOfUndying() {
            return get("models/item/totem_of_undying.json");
        }

        @Override
        public @Nullable Resource<Model> itemTrident() {
            return get("models/item/trident.json");
        }

        @Override
        public @Nullable Resource<Model> itemTridentInHand() {
            return get("models/item/trident_in_hand.json");
        }

        @Override
        public @Nullable Resource<Model> itemTridentThrowing() {
            return get("models/item/trident_throwing.json");
        }

        @Override
        public @Nullable Resource<Model> itemTropicalFishBucket() {
            return get("models/item/tropical_fish_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> itemTropicalFishSpawnEgg() {
            return get("models/item/tropical_fish_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemTubeCoral() {
            return get("models/item/tube_coral.json");
        }

        @Override
        public @Nullable Resource<Model> itemTubeCoralBlock() {
            return get("models/item/tube_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemTubeCoralFan() {
            return get("models/item/tube_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> itemTubeCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemTurtleEgg() {
            return get("models/item/turtle_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleHelmet() {
            return get("models/item/turtle_helmet.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleSpawnEgg() {
            return get("models/item/turtle_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemVexSpawnEgg() {
            return get("models/item/vex_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemVindicatorSpawnEgg() {
            return get("models/item/vindicator_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemWetSponge() {
            return get("models/item/wet_sponge.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteBanner() {
            return get("models/item/white_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteBed() {
            return get("models/item/white_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemWitherSkeletonSpawnEgg() {
            return get("models/item/wither_skeleton_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowBanner() {
            return get("models/item/yellow_banner.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowBed() {
            return get("models/item/yellow_bed.json");
        }

        @Override
        public @Nullable Resource<Model> itemZombieHorseSpawnEgg() {
            return get("models/item/zombie_horse_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemZombiePigmanSpawnEgg() {
            return get("models/item/zombified_piglin_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemZombieVillagerSpawnEgg() {
            return get("models/item/zombie_villager_spawn_egg.json");
        }

    }

    static class LanguagesImpl extends Minecraft1120PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> brb() {
            return get("lang/brb.json");
        }

        @Override
        public @Nullable Resource<Language> enp() {
            return get("lang/enp.json");
        }

        @Override
        public @Nullable Resource<Language> enws() {
            return get("lang/enws.json");
        }

        @Override
        public @Nullable Resource<Language> ksh() {
            return get("lang/ksh.json");
        }

        @Override
        public @Nullable Resource<Language> nuk() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> ovd() {
            return get("lang/ovd.json");
        }

        @Override
        public @Nullable Resource<Language> swg() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> sxu() {
            return get("lang/sxu.json");
        }

        @Override
        public @Nullable Resource<Language> szl() {
            return get("lang/szl.json");
        }

    }

    static class BlockTagsImpl extends Minecraft100PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag acaciaLogs() {
            return Feature.Tag.of("minecraft", "acacia_logs");
        }

        @Override
        public @NotNull Feature.Tag anvil() {
            return Feature.Tag.of("minecraft", "anvil");
        }

        @Override
        public @NotNull Feature.Tag banners() {
            return Feature.Tag.of("minecraft", "banners");
        }

        @Override
        public @NotNull Feature.Tag birchLogs() {
            return Feature.Tag.of("minecraft", "birch_logs");
        }

        @Override
        public @NotNull Feature.Tag buttons() {
            return Feature.Tag.of("minecraft", "buttons");
        }

        @Override
        public @NotNull Feature.Tag carpets() {
            return Feature.Tag.of("minecraft", "wool_carpets");
        }

        @Override
        public @NotNull Feature.Tag coralBlocks() {
            return Feature.Tag.of("minecraft", "coral_blocks");
        }

        @Override
        public @NotNull Feature.Tag corals() {
            return Feature.Tag.of("minecraft", "corals");
        }

        @Override
        public @NotNull Feature.Tag darkOakLogs() {
            return Feature.Tag.of("minecraft", "dark_oak_logs");
        }

        @Override
        public @NotNull Feature.Tag doors() {
            return Feature.Tag.of("minecraft", "doors");
        }

        @Override
        public @NotNull Feature.Tag endermanHoldable() {
            return Feature.Tag.of("minecraft", "enderman_holdable");
        }

        @Override
        public @NotNull Feature.Tag flowerPots() {
            return Feature.Tag.of("minecraft", "flower_pots");
        }

        @Override
        public @NotNull Feature.Tag ice() {
            return Feature.Tag.of("minecraft", "ice");
        }

        @Override
        public @NotNull Feature.Tag impermeable() {
            return Feature.Tag.of("minecraft", "impermeable");
        }

        @Override
        public @NotNull Feature.Tag jungleLogs() {
            return Feature.Tag.of("minecraft", "jungle_logs");
        }

        @Override
        public @NotNull Feature.Tag leaves() {
            return Feature.Tag.of("minecraft", "leaves");
        }

        @Override
        public @NotNull Feature.Tag logs() {
            return Feature.Tag.of("minecraft", "logs");
        }

        @Override
        public @NotNull Feature.Tag oakLogs() {
            return Feature.Tag.of("minecraft", "oak_logs");
        }

        @Override
        public @NotNull Feature.Tag planks() {
            return Feature.Tag.of("minecraft", "planks");
        }

        @Override
        public @NotNull Feature.Tag rails() {
            return Feature.Tag.of("minecraft", "rails");
        }

        @Override
        public @NotNull Feature.Tag sand() {
            return Feature.Tag.of("minecraft", "sand");
        }

        @Override
        public @NotNull Feature.Tag saplings() {
            return Feature.Tag.of("minecraft", "saplings");
        }

        @Override
        public @NotNull Feature.Tag slabs() {
            return Feature.Tag.of("minecraft", "slabs");
        }

        @Override
        public @NotNull Feature.Tag spruceLogs() {
            return Feature.Tag.of("minecraft", "spruce_logs");
        }

        @Override
        public @NotNull Feature.Tag stairs() {
            return Feature.Tag.of("minecraft", "stairs");
        }

        @Override
        public @NotNull Feature.Tag stoneBricks() {
            return Feature.Tag.of("minecraft", "stone_bricks");
        }

        @Override
        public @NotNull Feature.Tag trapdoors() {
            return Feature.Tag.of("minecraft", "trapdoors");
        }

        @Override
        public @NotNull Feature.Tag validSpawn() {
            return Feature.Tag.of("minecraft", "valid_spawn");
        }

        @Override
        public @NotNull Feature.Tag wallCorals() {
            return Feature.Tag.of("minecraft", "wall_corals");
        }

        @Override
        public @NotNull Feature.Tag woodenButtons() {
            return Feature.Tag.of("minecraft", "wooden_buttons");
        }

        @Override
        public @NotNull Feature.Tag woodenDoors() {
            return Feature.Tag.of("minecraft", "wooden_doors");
        }

        @Override
        public @NotNull Feature.Tag woodenPressurePlates() {
            return Feature.Tag.of("minecraft", "wooden_pressure_plates");
        }

        @Override
        public @NotNull Feature.Tag woodenSlabs() {
            return Feature.Tag.of("minecraft", "wooden_slabs");
        }

        @Override
        public @NotNull Feature.Tag woodenStairs() {
            return Feature.Tag.of("minecraft", "wooden_stairs");
        }

        @Override
        public @NotNull Feature.Tag woodenTrapdoors() {
            return Feature.Tag.of("minecraft", "wooden_trapdoors");
        }

        @Override
        public @NotNull Feature.Tag wool() {
            return Feature.Tag.of("minecraft", "wool");
        }

    }

    static class ItemTagsImpl extends Minecraft100PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag acaciaLogs() {
            return Feature.Tag.of("minecraft", "acacia_logs");
        }

        @Override
        public @NotNull Feature.Tag anvil() {
            return Feature.Tag.of("minecraft", "anvil");
        }

        @Override
        public @NotNull Feature.Tag banners() {
            return Feature.Tag.of("minecraft", "banners");
        }

        @Override
        public @NotNull Feature.Tag birchLogs() {
            return Feature.Tag.of("minecraft", "birch_logs");
        }

        @Override
        public @NotNull Feature.Tag boats() {
            return Feature.Tag.of("minecraft", "boats");
        }

        @Override
        public @NotNull Feature.Tag buttons() {
            return Feature.Tag.of("minecraft", "buttons");
        }

        @Override
        public @NotNull Feature.Tag carpets() {
            return Feature.Tag.of("minecraft", "wool_carpets");
        }

        @Override
        public @NotNull Feature.Tag darkOakLogs() {
            return Feature.Tag.of("minecraft", "dark_oak_logs");
        }

        @Override
        public @NotNull Feature.Tag doors() {
            return Feature.Tag.of("minecraft", "doors");
        }

        @Override
        public @NotNull Feature.Tag fishes() {
            return Feature.Tag.of("minecraft", "fishes");
        }

        @Override
        public @NotNull Feature.Tag jungleLogs() {
            return Feature.Tag.of("minecraft", "jungle_logs");
        }

        @Override
        public @NotNull Feature.Tag leaves() {
            return Feature.Tag.of("minecraft", "leaves");
        }

        @Override
        public @NotNull Feature.Tag logs() {
            return Feature.Tag.of("minecraft", "logs");
        }

        @Override
        public @NotNull Feature.Tag oakLogs() {
            return Feature.Tag.of("minecraft", "oak_logs");
        }

        @Override
        public @NotNull Feature.Tag planks() {
            return Feature.Tag.of("minecraft", "planks");
        }

        @Override
        public @NotNull Feature.Tag rails() {
            return Feature.Tag.of("minecraft", "rails");
        }

        @Override
        public @NotNull Feature.Tag sand() {
            return Feature.Tag.of("minecraft", "sand");
        }

        @Override
        public @NotNull Feature.Tag saplings() {
            return Feature.Tag.of("minecraft", "saplings");
        }

        @Override
        public @NotNull Feature.Tag slabs() {
            return Feature.Tag.of("minecraft", "slabs");
        }

        @Override
        public @NotNull Feature.Tag spruceLogs() {
            return Feature.Tag.of("minecraft", "spruce_logs");
        }

        @Override
        public @NotNull Feature.Tag stairs() {
            return Feature.Tag.of("minecraft", "stairs");
        }

        @Override
        public @NotNull Feature.Tag stoneBricks() {
            return Feature.Tag.of("minecraft", "stone_bricks");
        }

        @Override
        public @NotNull Feature.Tag trapdoors() {
            return Feature.Tag.of("minecraft", "trapdoors");
        }

        @Override
        public @NotNull Feature.Tag woodenButtons() {
            return Feature.Tag.of("minecraft", "wooden_buttons");
        }

        @Override
        public @NotNull Feature.Tag woodenDoors() {
            return Feature.Tag.of("minecraft", "wooden_doors");
        }

        @Override
        public @NotNull Feature.Tag woodenPressurePlates() {
            return Feature.Tag.of("minecraft", "wooden_pressure_plates");
        }

        @Override
        public @NotNull Feature.Tag woodenSlabs() {
            return Feature.Tag.of("minecraft", "wooden_slabs");
        }

        @Override
        public @NotNull Feature.Tag woodenStairs() {
            return Feature.Tag.of("minecraft", "wooden_stairs");
        }

        @Override
        public @NotNull Feature.Tag woodenTrapdoors() {
            return Feature.Tag.of("minecraft", "wooden_trapdoors");
        }

        @Override
        public @NotNull Feature.Tag wool() {
            return Feature.Tag.of("minecraft", "wool");
        }

    }

    static class FluidTagsImpl extends Minecraft100PlatformImpl.FluidTagsImpl implements FluidTags {

        @Override
        public @NotNull Feature.Tag lava() {
            return Feature.Tag.of("minecraft", "lava");
        }

        @Override
        public @NotNull Feature.Tag water() {
            return Feature.Tag.of("minecraft", "water");
        }

    }

    static class BlockShapesImpl extends Minecraft100PlatformImpl.BlockShapesImpl implements BlockShapes {

        public BlockShapesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BlockShape> interaction() {
            return this.nexo.createKey("minecraft", "interaction");
        }

    }

    static class BiomeColorsImpl extends Minecraft100PlatformImpl.BiomeColorsImpl implements BiomeColors {

        public BiomeColorsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BiomeColor> waterFog() {
            return this.nexo.createKey("minecraft", "water_fog");
        }

    }

    static class ColorsImpl implements Colors {

        @Override
        public @Nullable Color aquaText() {
            return MinecraftColors.resolve("aqua_text");
        }

        @Override
        public @Nullable Color blackDye() {
            return MinecraftColors.resolve("black_dye");
        }

        @Override
        public @Nullable Color blackFirework() {
            return MinecraftColors.resolve("black_firework");
        }

        @Override
        public @Nullable Color blackText() {
            return MinecraftColors.resolve("black_text");
        }

        @Override
        public @Nullable Color blueDye() {
            return MinecraftColors.resolve("blue_dye");
        }

        @Override
        public @Nullable Color blueFirework() {
            return MinecraftColors.resolve("blue_firework");
        }

        @Override
        public @Nullable Color blueText() {
            return MinecraftColors.resolve("blue_text");
        }

        @Override
        public @Nullable Color brownDye() {
            return MinecraftColors.resolve("brown_dye");
        }

        @Override
        public @Nullable Color brownFirework() {
            return MinecraftColors.resolve("brown_firework");
        }

        @Override
        public @Nullable Color cyanDye() {
            return MinecraftColors.resolve("cyan_dye");
        }

        @Override
        public @Nullable Color cyanFirework() {
            return MinecraftColors.resolve("cyan_firework");
        }

        @Override
        public @Nullable Color darkAquaText() {
            return MinecraftColors.resolve("dark_aqua_text");
        }

        @Override
        public @Nullable Color darkBlueText() {
            return MinecraftColors.resolve("dark_blue_text");
        }

        @Override
        public @Nullable Color darkGrayText() {
            return MinecraftColors.resolve("dark_gray_text");
        }

        @Override
        public @Nullable Color darkGreenText() {
            return MinecraftColors.resolve("dark_green_text");
        }

        @Override
        public @Nullable Color darkPurpleText() {
            return MinecraftColors.resolve("dark_purple_text");
        }

        @Override
        public @Nullable Color darkRedText() {
            return MinecraftColors.resolve("dark_red_text");
        }

        @Override
        public @Nullable Color goldText() {
            return MinecraftColors.resolve("gold_text");
        }

        @Override
        public @Nullable Color grayDye() {
            return MinecraftColors.resolve("gray_dye");
        }

        @Override
        public @Nullable Color grayFirework() {
            return MinecraftColors.resolve("gray_firework");
        }

        @Override
        public @Nullable Color grayText() {
            return MinecraftColors.resolve("gray_text");
        }

        @Override
        public @Nullable Color greenDye() {
            return MinecraftColors.resolve("green_dye");
        }

        @Override
        public @Nullable Color greenFirework() {
            return MinecraftColors.resolve("green_firework");
        }

        @Override
        public @Nullable Color greenText() {
            return MinecraftColors.resolve("green_text");
        }

        @Override
        public @Nullable Color lightBlueDye() {
            return MinecraftColors.resolve("light_blue_dye");
        }

        @Override
        public @Nullable Color lightBlueFirework() {
            return MinecraftColors.resolve("light_blue_firework");
        }

        @Override
        public @Nullable Color lightGrayDye() {
            return MinecraftColors.resolve("light_gray_dye");
        }

        @Override
        public @Nullable Color lightGrayFirework() {
            return MinecraftColors.resolve("light_gray_firework");
        }

        @Override
        public @Nullable Color lightPurpleText() {
            return MinecraftColors.resolve("light_purple_text");
        }

        @Override
        public @Nullable Color limeDye() {
            return MinecraftColors.resolve("lime_dye");
        }

        @Override
        public @Nullable Color limeFirework() {
            return MinecraftColors.resolve("lime_firework");
        }

        @Override
        public @Nullable Color magentaDye() {
            return MinecraftColors.resolve("magenta_dye");
        }

        @Override
        public @Nullable Color magentaFirework() {
            return MinecraftColors.resolve("magenta_firework");
        }

        @Override
        public @Nullable Color orangeDye() {
            return MinecraftColors.resolve("orange_dye");
        }

        @Override
        public @Nullable Color orangeFirework() {
            return MinecraftColors.resolve("orange_firework");
        }

        @Override
        public @Nullable Color pinkDye() {
            return MinecraftColors.resolve("pink_dye");
        }

        @Override
        public @Nullable Color pinkFirework() {
            return MinecraftColors.resolve("pink_firework");
        }

        @Override
        public @Nullable Color purpleDye() {
            return MinecraftColors.resolve("purple_dye");
        }

        @Override
        public @Nullable Color purpleFirework() {
            return MinecraftColors.resolve("purple_firework");
        }

        @Override
        public @Nullable Color redDye() {
            return MinecraftColors.resolve("red_dye");
        }

        @Override
        public @Nullable Color redFirework() {
            return MinecraftColors.resolve("red_firework");
        }

        @Override
        public @Nullable Color redText() {
            return MinecraftColors.resolve("red_text");
        }

        @Override
        public @Nullable Color whiteDye() {
            return MinecraftColors.resolve("white_dye");
        }

        @Override
        public @Nullable Color whiteFirework() {
            return MinecraftColors.resolve("white_firework");
        }

        @Override
        public @Nullable Color whiteText() {
            return MinecraftColors.resolve("white_text");
        }

        @Override
        public @Nullable Color yellowDye() {
            return MinecraftColors.resolve("yellow_dye");
        }

        @Override
        public @Nullable Color yellowFirework() {
            return MinecraftColors.resolve("yellow_firework");
        }

        @Override
        public @Nullable Color yellowText() {
            return MinecraftColors.resolve("yellow_text");
        }

    }

}
