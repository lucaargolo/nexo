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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.platform.MinecraftColors;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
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
    private @Nullable Tags tags;
    private @Nullable Keys keys;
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
    public @NotNull Tags tags() {
        if (this.tags == null) {
            this.tags = new TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Keys keys() {
        if (this.keys == null) {
            this.keys = new KeysImpl(this.nexo);
        }
        return this.keys;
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

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable SoundsItem item;
        private @Nullable SoundsMusic music;
        private @Nullable Minecraft172Platform.SoundsMusicDisc musicDisc;
        private @Nullable Minecraft1120Platform.SoundsUi ui;
        private @Nullable Minecraft190Platform.SoundsWeather weather;

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull SoundsAmbient ambient() {
            if (this.ambient == null) {
                this.ambient = new SoundsAmbientImpl(this.nexo);
            }
            return this.ambient;
        }

        @Override
        public @NotNull SoundsBlock block() {
            if (this.block == null) {
                this.block = new SoundsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft190Platform.SoundsEnchant enchant() {
            if (this.enchant == null) {
                this.enchant = new Minecraft190PlatformImpl.SoundsEnchantImpl(this.nexo);
            }
            return this.enchant;
        }

        @Override
        public @NotNull SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull SoundsItem item() {
            if (this.item == null) {
                this.item = new SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull SoundsMusic music() {
            if (this.music == null) {
                this.music = new SoundsMusicImpl(this.nexo);
            }
            return this.music;
        }

        @Override
        public @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft172PlatformImpl.SoundsMusicDiscImpl(this.nexo);
            }
            return this.musicDisc;
        }

        @Override
        public @NotNull Minecraft1120Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft1120PlatformImpl.SoundsUiImpl(this.nexo);
            }
            return this.ui;
        }

        @Override
        public @NotNull Minecraft190Platform.SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new Minecraft190PlatformImpl.SoundsWeatherImpl(this.nexo);
            }
            return this.weather;
        }

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable LootsChest chest;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft172Platform.LootsGameplay gameplay;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull LootsBlock block() {
            if (this.block == null) {
                this.block = new LootsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull LootsChest chest() {
            if (this.chest == null) {
                this.chest = new LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft172Platform.LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new Minecraft172PlatformImpl.LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> empty() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "empty"));
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class PropertiesImpl implements Properties {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable PropertiesBlock block;
        private @Nullable PropertiesFluid fluid;

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull PropertiesBlock block() {
            if (this.block == null) {
                this.block = new PropertiesBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull PropertiesFluid fluid() {
            if (this.fluid == null) {
                this.fluid = new PropertiesFluidImpl(this.nexo);
            }
            return this.fluid;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft161Platform.ImagesMap map;
        private @Nullable Minecraft180Platform.ImagesMisc misc;
        private @Nullable ImagesModels models;
        private @Nullable Minecraft161Platform.ImagesPainting painting;
        private @Nullable Minecraft161Platform.ImagesParticle particle;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ImagesBlock block() {
            if (this.block == null) {
                this.block = new ImagesBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesColormap colormap() {
            if (this.colormap == null) {
                this.colormap = new Minecraft161PlatformImpl.ImagesColormapImpl(this.nexo);
            }
            return this.colormap;
        }

        @Override
        public @NotNull Minecraft174Platform.ImagesEffect effect() {
            if (this.effect == null) {
                this.effect = new Minecraft174PlatformImpl.ImagesEffectImpl(this.nexo);
            }
            return this.effect;
        }

        @Override
        public @NotNull ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new ImagesEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new Minecraft161PlatformImpl.ImagesEnvironmentImpl(this.nexo);
            }
            return this.environment;
        }

        @Override
        public @NotNull ImagesFont font() {
            if (this.font == null) {
                this.font = new ImagesFontImpl(this.nexo);
            }
            return this.font;
        }

        @Override
        public @NotNull ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new ImagesGuiImpl(this.nexo);
            }
            return this.gui;
        }

        @Override
        public @NotNull ImagesItem item() {
            if (this.item == null) {
                this.item = new ImagesItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft161PlatformImpl.ImagesMapImpl(this.nexo);
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft180Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft180PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull ImagesModels models() {
            if (this.models == null) {
                this.models = new ImagesModelsImpl(this.nexo);
            }
            return this.models;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft161PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft161PlatformImpl.ImagesParticleImpl(this.nexo);
            }
            return this.particle;
        }

    }

    static class ModelsImpl implements Models {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ModelsBlock block;
        private @Nullable ModelsItem item;

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ModelsBlock block() {
            if (this.block == null) {
                this.block = new ModelsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull ModelsItem item() {
            if (this.item == null) {
                this.item = new ModelsItemImpl(this.nexo);
            }
            return this.item;
        }

    }

    static class TagsImpl implements Tags {

        private @Nullable BlockTags block;
        private @Nullable ItemTags item;
        private @Nullable FluidTags fluid;
        private @Nullable Minecraft100Platform.EntityTags entity;
        private @Nullable Minecraft100Platform.RecipeTags recipe;
        private @Nullable Minecraft100Platform.BiomeTags biome;
        private @Nullable Minecraft100Platform.StructureTags structure;

        @Override
        public @NotNull BlockTags block() {
            if (this.block == null) {
                this.block = new BlockTagsImpl();
            }
            return this.block;
        }

        @Override
        public @NotNull ItemTags item() {
            if (this.item == null) {
                this.item = new ItemTagsImpl();
            }
            return this.item;
        }

        @Override
        public @NotNull FluidTags fluid() {
            if (this.fluid == null) {
                this.fluid = new FluidTagsImpl();
            }
            return this.fluid;
        }

        @Override
        public @NotNull Minecraft100Platform.EntityTags entity() {
            if (this.entity == null) {
                this.entity = new Minecraft100PlatformImpl.EntityTagsImpl();
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft100Platform.RecipeTags recipe() {
            if (this.recipe == null) {
                this.recipe = new Minecraft100PlatformImpl.RecipeTagsImpl();
            }
            return this.recipe;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft100PlatformImpl.BiomeTagsImpl();
            }
            return this.biome;
        }

        @Override
        public @NotNull Minecraft100Platform.StructureTags structure() {
            if (this.structure == null) {
                this.structure = new Minecraft100PlatformImpl.StructureTagsImpl();
            }
            return this.structure;
        }

    }

    static class KeysImpl implements Keys {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable BlockShapes blockShape;
        private @Nullable Minecraft190Platform.BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable Minecraft1120Platform.BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable Minecraft190Platform.FluidSounds fluidSound;
        private @Nullable Minecraft190Platform.SoundChannels soundChannel;
        private @Nullable BiomeColors biomeColor;
        private @Nullable Minecraft172Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable Minecraft142Platform.SpawnCategories spawnCategory;
        private @Nullable Minecraft180Platform.RenderLayers renderLayer;
        private @Nullable Minecraft190Platform.ModelTransforms modelTransform;
        private @Nullable Minecraft100Platform.ModelLights modelLight;
        private @Nullable Minecraft100Platform.LightLayers lightLayer;
        private @Nullable Minecraft150Platform.Signals signal;

        public KeysImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull BlockShapes blockShape() {
            if (this.blockShape == null) {
                this.blockShape = new BlockShapesImpl(this.nexo);
            }
            return this.blockShape;
        }

        @Override
        public @NotNull Minecraft190Platform.BlockSounds blockSound() {
            if (this.blockSound == null) {
                this.blockSound = new Minecraft190PlatformImpl.BlockSoundsImpl(this.nexo);
            }
            return this.blockSound;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockColors blockColor() {
            if (this.blockColor == null) {
                this.blockColor = new Minecraft100PlatformImpl.BlockColorsImpl(this.nexo);
            }
            return this.blockColor;
        }

        @Override
        public @NotNull Minecraft1120Platform.BlockMobilities blockMobility() {
            if (this.blockMobility == null) {
                this.blockMobility = new Minecraft1120PlatformImpl.BlockMobilitiesImpl(this.nexo);
            }
            return this.blockMobility;
        }

        @Override
        public @NotNull Minecraft100Platform.ItemRarities itemRarity() {
            if (this.itemRarity == null) {
                this.itemRarity = new Minecraft100PlatformImpl.ItemRaritiesImpl(this.nexo);
            }
            return this.itemRarity;
        }

        @Override
        public @NotNull Minecraft190Platform.FluidSounds fluidSound() {
            if (this.fluidSound == null) {
                this.fluidSound = new Minecraft190PlatformImpl.FluidSoundsImpl(this.nexo);
            }
            return this.fluidSound;
        }

        @Override
        public @NotNull Minecraft190Platform.SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new Minecraft190PlatformImpl.SoundChannelsImpl(this.nexo);
            }
            return this.soundChannel;
        }

        @Override
        public @NotNull BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new BiomeColorsImpl(this.nexo);
            }
            return this.biomeColor;
        }

        @Override
        public @NotNull Minecraft172Platform.BiomeSounds biomeSound() {
            if (this.biomeSound == null) {
                this.biomeSound = new Minecraft172PlatformImpl.BiomeSoundsImpl(this.nexo);
            }
            return this.biomeSound;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation() {
            if (this.biomePrecipitation == null) {
                this.biomePrecipitation = new Minecraft100PlatformImpl.BiomePrecipitationsImpl(this.nexo);
            }
            return this.biomePrecipitation;
        }

        @Override
        public @NotNull Minecraft142Platform.SpawnCategories spawnCategory() {
            if (this.spawnCategory == null) {
                this.spawnCategory = new Minecraft142PlatformImpl.SpawnCategoriesImpl(this.nexo);
            }
            return this.spawnCategory;
        }

        @Override
        public @NotNull Minecraft180Platform.RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new Minecraft180PlatformImpl.RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull Minecraft190Platform.ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new Minecraft190PlatformImpl.ModelTransformsImpl(this.nexo);
            }
            return this.modelTransform;
        }

        @Override
        public @NotNull Minecraft100Platform.ModelLights modelLight() {
            if (this.modelLight == null) {
                this.modelLight = new Minecraft100PlatformImpl.ModelLightsImpl(this.nexo);
            }
            return this.modelLight;
        }

        @Override
        public @NotNull Minecraft100Platform.LightLayers lightLayer() {
            if (this.lightLayer == null) {
                this.lightLayer = new Minecraft100PlatformImpl.LightLayersImpl(this.nexo);
            }
            return this.lightLayer;
        }

        @Override
        public @NotNull Minecraft150Platform.Signals signal() {
            if (this.signal == null) {
                this.signal = new Minecraft150PlatformImpl.SignalsImpl(this.nexo);
            }
            return this.signal;
        }

    }

    static class ColorsImpl implements Colors {

        private @Nullable ColorsDye dye;
        private @Nullable ColorsFirework firework;
        private @Nullable ColorsMap map;
        private @Nullable Minecraft100Platform.ColorsText text;

        @Override
        public @NotNull ColorsDye dye() {
            if (this.dye == null) {
                this.dye = new ColorsDyeImpl();
            }
            return this.dye;
        }

        @Override
        public @NotNull ColorsFirework firework() {
            if (this.firework == null) {
                this.firework = new ColorsFireworkImpl();
            }
            return this.firework;
        }

        @Override
        public @NotNull ColorsMap map() {
            if (this.map == null) {
                this.map = new ColorsMapImpl();
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft100Platform.ColorsText text() {
            if (this.text == null) {
                this.text = new Minecraft100PlatformImpl.ColorsTextImpl();
            }
            return this.text;
        }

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

    static class SoundsAmbientImpl extends Minecraft100PlatformImpl.SoundsAmbientImpl implements SoundsAmbient {

        public SoundsAmbientImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> underwaterEnter() {
            return get("ambient.underwater.enter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> underwaterExit() {
            return get("ambient.underwater.exit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> underwaterLoop() {
            return get("ambient.underwater.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> underwaterLoopAdditions() {
            return get("ambient.underwater.loop.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> underwaterLoopAdditionsRare() {
            return get("ambient.underwater.loop.additions.rare");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> underwaterLoopAdditionsUltraRare() {
            return get("ambient.underwater.loop.additions.ultra_rare");
        }

    }

    static class SoundsBlockImpl extends Minecraft1120PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beaconActivate() {
            return get("block.beacon.activate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beaconAmbient() {
            return get("block.beacon.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beaconDeactivate() {
            return get("block.beacon.deactivate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beaconPowerSelect() {
            return get("block.beacon.power_select");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bubbleColumnBubblePop() {
            return get("block.bubble_column.bubble_pop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bubbleColumnUpwardsAmbient() {
            return get("block.bubble_column.upwards_ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bubbleColumnUpwardsInside() {
            return get("block.bubble_column.upwards_inside");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bubbleColumnWhirlpoolAmbient() {
            return get("block.bubble_column.whirlpool_ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bubbleColumnWhirlpoolInside() {
            return get("block.bubble_column.whirlpool_inside");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> conduitActivate() {
            return get("block.conduit.activate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> conduitAmbient() {
            return get("block.conduit.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> conduitAmbientShort() {
            return get("block.conduit.ambient.short");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> conduitAttackTarget() {
            return get("block.conduit.attack.target");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> conduitDeactivate() {
            return get("block.conduit.deactivate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> coralBlockBreak() {
            return get("block.coral_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> coralBlockFall() {
            return get("block.coral_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> coralBlockHit() {
            return get("block.coral_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> coralBlockPlace() {
            return get("block.coral_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> coralBlockStep() {
            return get("block.coral_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pumpkinCarve() {
            return get("block.pumpkin.carve");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetGrassBreak() {
            return get("block.wet_grass.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetGrassFall() {
            return get("block.wet_grass.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetGrassHit() {
            return get("block.wet_grass.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetGrassPlace() {
            return get("block.wet_grass.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetGrassStep() {
            return get("block.wet_grass.step");
        }

    }

    static class SoundsEntityImpl extends Minecraft1120PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> codAmbient() {
            return get("entity.cod.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> codDeath() {
            return get("entity.cod.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> codFlop() {
            return get("entity.cod.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> codHurt() {
            return get("entity.cod.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dolphinAmbient() {
            return get("entity.dolphin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dolphinAmbientWater() {
            return get("entity.dolphin.ambient_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dolphinAttack() {
            return get("entity.dolphin.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dolphinDeath() {
            return get("entity.dolphin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dolphinEat() {
            return get("entity.dolphin.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dolphinHurt() {
            return get("entity.dolphin.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dolphinJump() {
            return get("entity.dolphin.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dolphinPlay() {
            return get("entity.dolphin.play");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dolphinSplash() {
            return get("entity.dolphin.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dolphinSwim() {
            return get("entity.dolphin.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> drownedAmbient() {
            return get("entity.drowned.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> drownedAmbientWater() {
            return get("entity.drowned.ambient_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> drownedDeath() {
            return get("entity.drowned.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> drownedDeathWater() {
            return get("entity.drowned.death_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> drownedHurt() {
            return get("entity.drowned.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> drownedHurtWater() {
            return get("entity.drowned.hurt_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> drownedShoot() {
            return get("entity.drowned.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> drownedStep() {
            return get("entity.drowned.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> drownedSwim() {
            return get("entity.drowned.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fishSwim() {
            return get("entity.fish.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> huskConvertedToZombie() {
            return get("entity.husk.converted_to_zombie");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateDrowned() {
            return get("entity.parrot.imitate.drowned");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateEnderman() {
            return get("entity.enderman.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitatePhantom() {
            return get("entity.parrot.imitate.phantom");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitatePolarBear() {
            return get("entity.polar_bear.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateWolf() {
            return get("entity.wolf.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateZombiePigman() {
            return get("entity.zombified_piglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> phantomAmbient() {
            return get("entity.phantom.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> phantomBite() {
            return get("entity.phantom.bite");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> phantomDeath() {
            return get("entity.phantom.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> phantomFlap() {
            return get("entity.phantom.flap");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> phantomHurt() {
            return get("entity.phantom.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> phantomSwoop() {
            return get("entity.phantom.swoop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerSplashHighSpeed() {
            return get("entity.player.splash.high_speed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pufferFishAmbient() {
            return get("entity.puffer_fish.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pufferFishBlowOut() {
            return get("entity.puffer_fish.blow_out");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pufferFishBlowUp() {
            return get("entity.puffer_fish.blow_up");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pufferFishDeath() {
            return get("entity.puffer_fish.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pufferFishFlop() {
            return get("entity.puffer_fish.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pufferFishHurt() {
            return get("entity.puffer_fish.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pufferFishSting() {
            return get("entity.puffer_fish.sting");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> salmonAmbient() {
            return get("entity.salmon.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> salmonDeath() {
            return get("entity.salmon.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> salmonFlop() {
            return get("entity.salmon.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> salmonHurt() {
            return get("entity.salmon.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonHorseAmbientWater() {
            return get("entity.skeleton_horse.ambient_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonHorseGallopWater() {
            return get("entity.skeleton_horse.gallop_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonHorseJumpWater() {
            return get("entity.skeleton_horse.jump_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonHorseStepWater() {
            return get("entity.skeleton_horse.step_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonHorseSwim() {
            return get("entity.skeleton_horse.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> squidSquirt() {
            return get("entity.squid.squirt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tropicalFishAmbient() {
            return get("entity.tropical_fish.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tropicalFishDeath() {
            return get("entity.tropical_fish.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tropicalFishFlop() {
            return get("entity.tropical_fish.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tropicalFishHurt() {
            return get("entity.tropical_fish.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleAmbientLand() {
            return get("entity.turtle.ambient_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleDeath() {
            return get("entity.turtle.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleDeathBaby() {
            return get("entity.turtle.death_baby");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleEggBreak() {
            return get("entity.turtle.egg_break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleEggCrack() {
            return get("entity.turtle.egg_crack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleEggHatch() {
            return get("entity.turtle.egg_hatch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleHurt() {
            return get("entity.turtle.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleHurtBaby() {
            return get("entity.turtle.hurt_baby");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleLayEgg() {
            return get("entity.turtle.lay_egg");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleShamble() {
            return get("entity.turtle.shamble");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleShambleBaby() {
            return get("entity.turtle.shamble_baby");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> turtleSwim() {
            return get("entity.turtle.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieConvertedToDrowned() {
            return get("entity.zombie.converted_to_drowned");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieDestroyEgg() {
            return get("entity.zombie.destroy_egg");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombiePigmanAmbient() {
            return get("entity.zombified_piglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombiePigmanAngry() {
            return get("entity.zombified_piglin.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombiePigmanDeath() {
            return get("entity.zombified_piglin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombiePigmanHurt() {
            return get("entity.zombified_piglin.hurt");
        }

    }

    static class SoundsItemImpl extends Minecraft1110PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipTurtle() {
            return get("item.armor.equip_turtle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> axeStrip() {
            return get("item.axe.strip");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketEmptyFish() {
            return get("item.bucket.empty_fish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketFillFish() {
            return get("item.bucket.fill_fish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tridentHit() {
            return get("item.trident.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tridentHitGround() {
            return get("item.trident.hit_ground");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tridentReturn() {
            return get("item.trident.return");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tridentRiptide1() {
            return get("item.trident.riptide_1");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tridentRiptide2() {
            return get("item.trident.riptide_2");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tridentRiptide3() {
            return get("item.trident.riptide_3");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tridentThrow() {
            return get("item.trident.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tridentThunder() {
            return get("item.trident.thunder");
        }

    }

    static class SoundsMusicImpl extends Minecraft172PlatformImpl.SoundsMusicImpl implements SoundsMusic {

        public SoundsMusicImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nether() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music.nether"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> underWater() {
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

    static class LootsBlockImpl extends Minecraft1122PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaButton() {
            return get("blocks/acacia_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaPressurePlate() {
            return get("blocks/acacia_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaTrapdoor() {
            return get("blocks/acacia_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> air() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/air"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> attachedMelonStem() {
            return get("blocks/attached_melon_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> attachedPumpkinStem() {
            return get("blocks/attached_pumpkin_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> barrier() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/barrier"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bedrock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/bedrock"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchButton() {
            return get("blocks/birch_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchPressurePlate() {
            return get("blocks/birch_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchTrapdoor() {
            return get("blocks/birch_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackBanner() {
            return get("blocks/black_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackBed() {
            return get("blocks/black_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/black_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueBanner() {
            return get("blocks/blue_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueBed() {
            return get("blocks/blue_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueIce() {
            return get("blocks/blue_ice");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/blue_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brainCoral() {
            return get("blocks/brain_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brainCoralBlock() {
            return get("blocks/brain_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brainCoralFan() {
            return get("blocks/brain_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brainCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brain_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownBanner() {
            return get("blocks/brown_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownBed() {
            return get("blocks/brown_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brown_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bubbleColumn() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/bubble_column"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bubbleCoral() {
            return get("blocks/bubble_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bubbleCoralBlock() {
            return get("blocks/bubble_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bubbleCoralFan() {
            return get("blocks/bubble_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bubbleCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/bubble_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> caveAir() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cave_air"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chainCommandBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chain_command_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> commandBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/command_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> conduit() {
            return get("blocks/conduit");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> creeperWallHead() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/creeper_wall_head"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanBanner() {
            return get("blocks/cyan_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanBed() {
            return get("blocks/cyan_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cyan_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakButton() {
            return get("blocks/dark_oak_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakPressurePlate() {
            return get("blocks/dark_oak_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakTrapdoor() {
            return get("blocks/dark_oak_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkPrismarineSlab() {
            return get("blocks/dark_prismarine_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkPrismarineStairs() {
            return get("blocks/dark_prismarine_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadBrainCoralBlock() {
            return get("blocks/dead_brain_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadBrainCoralFan() {
            return get("blocks/dead_brain_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadBrainCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dead_brain_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadBubbleCoralBlock() {
            return get("blocks/dead_bubble_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadBubbleCoralFan() {
            return get("blocks/dead_bubble_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadBubbleCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dead_bubble_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadFireCoralBlock() {
            return get("blocks/dead_fire_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadFireCoralFan() {
            return get("blocks/dead_fire_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadFireCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dead_fire_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadHornCoralBlock() {
            return get("blocks/dead_horn_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadHornCoralFan() {
            return get("blocks/dead_horn_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadHornCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dead_horn_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadTubeCoralBlock() {
            return get("blocks/dead_tube_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadTubeCoralFan() {
            return get("blocks/dead_tube_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadTubeCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dead_tube_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dragonHead() {
            return get("blocks/dragon_head");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dragonWallHead() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dragon_wall_head"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> driedKelpBlock() {
            return get("blocks/dried_kelp_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endGateway() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/end_gateway"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endPortal() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/end_portal"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endPortalFrame() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/end_portal_frame"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fireCoral() {
            return get("blocks/fire_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fireCoralBlock() {
            return get("blocks/fire_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fireCoralFan() {
            return get("blocks/fire_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fireCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/fire_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grass() {
            return get("blocks/short_grass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grassPath() {
            return get("blocks/dirt_path");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayBanner() {
            return get("blocks/gray_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayBed() {
            return get("blocks/gray_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/gray_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenBanner() {
            return get("blocks/green_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenBed() {
            return get("blocks/green_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/green_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> hornCoral() {
            return get("blocks/horn_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> hornCoralBlock() {
            return get("blocks/horn_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> hornCoralFan() {
            return get("blocks/horn_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> hornCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/horn_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleButton() {
            return get("blocks/jungle_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> junglePressurePlate() {
            return get("blocks/jungle_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleTrapdoor() {
            return get("blocks/jungle_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> kelp() {
            return get("blocks/kelp");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> kelpPlant() {
            return get("blocks/kelp_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lava() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lava"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueBanner() {
            return get("blocks/light_blue_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueBed() {
            return get("blocks/light_blue_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_blue_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayBanner() {
            return get("blocks/light_gray_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayBed() {
            return get("blocks/light_gray_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_gray_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeBanner() {
            return get("blocks/lime_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeBed() {
            return get("blocks/lime_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lime_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaBanner() {
            return get("blocks/magenta_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaBed() {
            return get("blocks/magenta_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/magenta_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> movingPiston() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/moving_piston"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeBanner() {
            return get("blocks/orange_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeBed() {
            return get("blocks/orange_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkBanner() {
            return get("blocks/pink_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkBed() {
            return get("blocks/pink_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pink_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pistonHead() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/piston_head"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> playerWallHead() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/player_wall_head"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedAllium() {
            return get("blocks/potted_allium");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedAzureBluet() {
            return get("blocks/potted_azure_bluet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedBlueOrchid() {
            return get("blocks/potted_blue_orchid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedOrangeTulip() {
            return get("blocks/potted_orange_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedOxeyeDaisy() {
            return get("blocks/potted_oxeye_daisy");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedPinkTulip() {
            return get("blocks/potted_pink_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedRedTulip() {
            return get("blocks/potted_red_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedWhiteTulip() {
            return get("blocks/potted_white_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> prismarineBrickSlab() {
            return get("blocks/prismarine_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> prismarineBrickStairs() {
            return get("blocks/prismarine_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> prismarineSlab() {
            return get("blocks/prismarine_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> prismarineStairs() {
            return get("blocks/prismarine_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pumpkin() {
            return get("blocks/pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleBanner() {
            return get("blocks/purple_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleBed() {
            return get("blocks/purple_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleShulkerBox() {
            return get("blocks/purple_shulker_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/purple_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redBanner() {
            return get("blocks/red_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redstoneWallTorch() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/redstone_wall_torch"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> repeatingCommandBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/repeating_command_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> seaPickle() {
            return get("blocks/sea_pickle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> seagrass() {
            return get("blocks/seagrass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sign() {
            return get("blocks/oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> skeletonWallSkull() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/skeleton_wall_skull"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceButton() {
            return get("blocks/spruce_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sprucePressurePlate() {
            return get("blocks/spruce_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceTrapdoor() {
            return get("blocks/spruce_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stoneSlab() {
            return get("blocks/stone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedAcaciaLog() {
            return get("blocks/stripped_acacia_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedAcaciaWood() {
            return get("blocks/stripped_acacia_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedBirchLog() {
            return get("blocks/stripped_birch_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedBirchWood() {
            return get("blocks/stripped_birch_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedDarkOakLog() {
            return get("blocks/stripped_dark_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedDarkOakWood() {
            return get("blocks/stripped_dark_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedJungleLog() {
            return get("blocks/stripped_jungle_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedJungleWood() {
            return get("blocks/stripped_jungle_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedOakLog() {
            return get("blocks/stripped_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedOakWood() {
            return get("blocks/stripped_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedSpruceLog() {
            return get("blocks/stripped_spruce_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedSpruceWood() {
            return get("blocks/stripped_spruce_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> structureBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/structure_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> structureVoid() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/structure_void"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tallSeagrass() {
            return get("blocks/tall_seagrass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tubeCoral() {
            return get("blocks/tube_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tubeCoralBlock() {
            return get("blocks/tube_coral_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tubeCoralFan() {
            return get("blocks/tube_coral_fan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tubeCoralWallFan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/tube_coral_wall_fan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> turtleEgg() {
            return get("blocks/turtle_egg");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> voidAir() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/void_air"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> wallSign() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/wall_sign"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> wallTorch() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/wall_torch"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> water() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/water"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteBed() {
            return get("blocks/white_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/white_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> witherSkeletonWallSkull() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/wither_skeleton_wall_skull"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowBanner() {
            return get("blocks/yellow_banner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowBed() {
            return get("blocks/yellow_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowWallBanner() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_wall_banner"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> zombieWallHead() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/zombie_wall_head"));
        }

    }

    static class LootsChestImpl extends Minecraft1110PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> buriedTreasure() {
            return get("chests/buried_treasure");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shipwreckMap() {
            return get("chests/shipwreck_map");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shipwreckSupply() {
            return get("chests/shipwreck_supply");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shipwreckTreasure() {
            return get("chests/shipwreck_treasure");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> underwaterRuinBig() {
            return get("chests/underwater_ruin_big");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> underwaterRuinSmall() {
            return get("chests/underwater_ruin_small");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageBlacksmith() {
            return get("chests/village/village_weaponsmith");
        }

    }

    static class LootsEntityImpl extends Minecraft1120PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cod() {
            return get("entities/cod");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dolphin() {
            return get("entities/dolphin");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> drowned() {
            return get("entities/drowned");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mushroomCow() {
            return get("entities/mooshroom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> phantom() {
            return get("entities/phantom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pufferfish() {
            return get("entities/pufferfish");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> salmon() {
            return get("entities/salmon");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tropicalFish() {
            return get("entities/tropical_fish");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> turtle() {
            return get("entities/turtle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> zombiePigman() {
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

    static class PropertiesBlockImpl implements PropertiesBlock {

        protected final @NotNull NexoMinecraft nexo;

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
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

        protected @NotNull Feature.Identity<DataBase.Constrained<?>> getConstrained(@NotNull String id) {
            return MinecraftFeature.filter(
                    this.nexo,
                    this.nexo.features().get(Feature.Type.data(), Location.of("minecraft", id)),
                    data -> data instanceof DataBase.Constrained<?> constrained ? constrained : null
            );
        }

    }

    static class PropertiesFluidImpl implements PropertiesFluid {

        protected final @NotNull NexoMinecraft nexo;

        public PropertiesFluidImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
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
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lavaFalling() {
            return getConstrained("fluid/lava/falling");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waterFalling() {
            return getConstrained("fluid/water/falling");
        }

        protected @NotNull Feature.Identity<DataBase.Constrained<?>> getConstrained(@NotNull String id) {
            return MinecraftFeature.filter(
                    this.nexo,
                    this.nexo.features().get(Feature.Type.data(), Location.of("minecraft", id)),
                    data -> data instanceof DataBase.Constrained<?> constrained ? constrained : null
            );
        }

    }

    static class ImagesBlockImpl extends Minecraft1120PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> acaciaDoorBottom() {
            return get("textures/block/acacia_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> acaciaDoorTop() {
            return get("textures/block/acacia_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> acaciaLeaves() {
            return get("textures/block/acacia_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> acaciaLog() {
            return get("textures/block/acacia_log.png");
        }

        @Override
        public @Nullable Resource<Image> acaciaLogTop() {
            return get("textures/block/acacia_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> acaciaPlanks() {
            return get("textures/block/acacia_planks.png");
        }

        @Override
        public @Nullable Resource<Image> acaciaSapling() {
            return get("textures/block/acacia_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> acaciaTrapdoor() {
            return get("textures/block/acacia_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> activatorRail() {
            return get("textures/block/activator_rail.png");
        }

        @Override
        public @Nullable Resource<Image> activatorRailOn() {
            return get("textures/block/activator_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> allium() {
            return get("textures/block/allium.png");
        }

        @Override
        public @Nullable Resource<Image> andesite() {
            return get("textures/block/andesite.png");
        }

        @Override
        public @Nullable Resource<Image> anvil() {
            return get("textures/block/anvil.png");
        }

        @Override
        public @Nullable Resource<Image> anvilTop() {
            return get("textures/block/anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> attachedMelonStem() {
            return get("textures/block/attached_melon_stem.png");
        }

        @Override
        public @Nullable Resource<Image> attachedPumpkinStem() {
            return get("textures/block/attached_pumpkin_stem.png");
        }

        @Override
        public @Nullable Resource<Image> azureBluet() {
            return get("textures/block/azure_bluet.png");
        }

        @Override
        public @Nullable Resource<Image> beetrootsStage0() {
            return get("textures/block/beetroots_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> beetrootsStage1() {
            return get("textures/block/beetroots_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> beetrootsStage2() {
            return get("textures/block/beetroots_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> beetrootsStage3() {
            return get("textures/block/beetroots_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> birchDoorBottom() {
            return get("textures/block/birch_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> birchDoorTop() {
            return get("textures/block/birch_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> birchLeaves() {
            return get("textures/block/birch_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> birchLog() {
            return get("textures/block/birch_log.png");
        }

        @Override
        public @Nullable Resource<Image> birchLogTop() {
            return get("textures/block/birch_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> birchPlanks() {
            return get("textures/block/birch_planks.png");
        }

        @Override
        public @Nullable Resource<Image> birchSapling() {
            return get("textures/block/birch_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> birchTrapdoor() {
            return get("textures/block/birch_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blackConcrete() {
            return get("textures/block/black_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blackConcretePowder() {
            return get("textures/block/black_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blackGlazedTerracotta() {
            return get("textures/block/black_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blackShulkerBox() {
            return get("textures/block/black_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blackStainedGlass() {
            return get("textures/block/black_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blackStainedGlassPaneTop() {
            return get("textures/block/black_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blackTerracotta() {
            return get("textures/block/black_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blackWool() {
            return get("textures/block/black_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blueConcrete() {
            return get("textures/block/blue_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> blueConcretePowder() {
            return get("textures/block/blue_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blueGlazedTerracotta() {
            return get("textures/block/blue_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blueIce() {
            return get("textures/block/blue_ice.png");
        }

        @Override
        public @Nullable Resource<Image> blueOrchid() {
            return get("textures/block/blue_orchid.png");
        }

        @Override
        public @Nullable Resource<Image> blueShulkerBox() {
            return get("textures/block/blue_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> blueStainedGlass() {
            return get("textures/block/blue_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blueStainedGlassPaneTop() {
            return get("textures/block/blue_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blueTerracotta() {
            return get("textures/block/blue_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> blueWool() {
            return get("textures/block/blue_wool.png");
        }

        @Override
        public @Nullable Resource<Image> brainCoral() {
            return get("textures/block/brain_coral.png");
        }

        @Override
        public @Nullable Resource<Image> brainCoralBlock() {
            return get("textures/block/brain_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> brainCoralFan() {
            return get("textures/block/brain_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> bricks() {
            return get("textures/block/bricks.png");
        }

        @Override
        public @Nullable Resource<Image> brownConcrete() {
            return get("textures/block/brown_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> brownConcretePowder() {
            return get("textures/block/brown_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> brownGlazedTerracotta() {
            return get("textures/block/brown_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> brownMushroom() {
            return get("textures/block/brown_mushroom.png");
        }

        @Override
        public @Nullable Resource<Image> brownMushroomBlock() {
            return get("textures/block/brown_mushroom_block.png");
        }

        @Override
        public @Nullable Resource<Image> brownShulkerBox() {
            return get("textures/block/brown_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> brownStainedGlass() {
            return get("textures/block/brown_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> brownStainedGlassPaneTop() {
            return get("textures/block/brown_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> brownTerracotta() {
            return get("textures/block/brown_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> brownWool() {
            return get("textures/block/brown_wool.png");
        }

        @Override
        public @Nullable Resource<Image> bubbleCoral() {
            return get("textures/block/bubble_coral.png");
        }

        @Override
        public @Nullable Resource<Image> bubbleCoralBlock() {
            return get("textures/block/bubble_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> bubbleCoralFan() {
            return get("textures/block/bubble_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> carrotsStage0() {
            return get("textures/block/carrots_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> carrotsStage1() {
            return get("textures/block/carrots_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> carrotsStage2() {
            return get("textures/block/carrots_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> carrotsStage3() {
            return get("textures/block/carrots_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> carvedPumpkin() {
            return get("textures/block/carved_pumpkin.png");
        }

        @Override
        public @Nullable Resource<Image> chippedAnvilTop() {
            return get("textures/block/chipped_anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledQuartzBlock() {
            return get("textures/block/chiseled_quartz_block.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledQuartzBlockTop() {
            return get("textures/block/chiseled_quartz_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledRedSandstone() {
            return get("textures/block/chiseled_red_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledSandstone() {
            return get("textures/block/chiseled_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledStoneBricks() {
            return get("textures/block/chiseled_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> cobweb() {
            return get("textures/block/cobweb.png");
        }

        @Override
        public @Nullable Resource<Image> cocoaStage0() {
            return get("textures/block/cocoa_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> cocoaStage1() {
            return get("textures/block/cocoa_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> cocoaStage2() {
            return get("textures/block/cocoa_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> comparator() {
            return get("textures/block/comparator.png");
        }

        @Override
        public @Nullable Resource<Image> conduit() {
            return get("textures/block/conduit.png");
        }

        @Override
        public @Nullable Resource<Image> crackedStoneBricks() {
            return get("textures/block/cracked_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> cutRedSandstone() {
            return get("textures/block/cut_red_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> cutSandstone() {
            return get("textures/block/cut_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> cyanConcrete() {
            return get("textures/block/cyan_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> cyanConcretePowder() {
            return get("textures/block/cyan_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> cyanGlazedTerracotta() {
            return get("textures/block/cyan_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> cyanShulkerBox() {
            return get("textures/block/cyan_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> cyanStainedGlass() {
            return get("textures/block/cyan_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> cyanStainedGlassPaneTop() {
            return get("textures/block/cyan_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> cyanTerracotta() {
            return get("textures/block/cyan_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> cyanWool() {
            return get("textures/block/cyan_wool.png");
        }

        @Override
        public @Nullable Resource<Image> damagedAnvilTop() {
            return get("textures/block/damaged_anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> dandelion() {
            return get("textures/block/dandelion.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakDoorBottom() {
            return get("textures/block/dark_oak_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakDoorTop() {
            return get("textures/block/dark_oak_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakLeaves() {
            return get("textures/block/dark_oak_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakLog() {
            return get("textures/block/dark_oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakLogTop() {
            return get("textures/block/dark_oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakPlanks() {
            return get("textures/block/dark_oak_planks.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakSapling() {
            return get("textures/block/dark_oak_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakTrapdoor() {
            return get("textures/block/dark_oak_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> darkPrismarine() {
            return get("textures/block/dark_prismarine.png");
        }

        @Override
        public @Nullable Resource<Image> deadBrainCoralBlock() {
            return get("textures/block/dead_brain_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> deadBrainCoralFan() {
            return get("textures/block/dead_brain_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> deadBubbleCoralBlock() {
            return get("textures/block/dead_bubble_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> deadBubbleCoralFan() {
            return get("textures/block/dead_bubble_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> deadBush() {
            return get("textures/block/dead_bush.png");
        }

        @Override
        public @Nullable Resource<Image> deadFireCoralBlock() {
            return get("textures/block/dead_fire_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> deadFireCoralFan() {
            return get("textures/block/dead_fire_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> deadHornCoralBlock() {
            return get("textures/block/dead_horn_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> deadHornCoralFan() {
            return get("textures/block/dead_horn_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> deadTubeCoralBlock() {
            return get("textures/block/dead_tube_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> deadTubeCoralFan() {
            return get("textures/block/dead_tube_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> detectorRail() {
            return get("textures/block/detector_rail.png");
        }

        @Override
        public @Nullable Resource<Image> detectorRailOn() {
            return get("textures/block/detector_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> diorite() {
            return get("textures/block/diorite.png");
        }

        @Override
        public @Nullable Resource<Image> dispenserFront() {
            return get("textures/block/dispenser_front.png");
        }

        @Override
        public @Nullable Resource<Image> driedKelpBottom() {
            return get("textures/block/dried_kelp_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> driedKelpSide() {
            return get("textures/block/dried_kelp_side.png");
        }

        @Override
        public @Nullable Resource<Image> driedKelpTop() {
            return get("textures/block/dried_kelp_top.png");
        }

        @Override
        public @Nullable Resource<Image> dropperFront() {
            return get("textures/block/dropper_front.png");
        }

        @Override
        public @Nullable Resource<Image> endPortalFrameEye() {
            return get("textures/block/end_portal_frame_eye.png");
        }

        @Override
        public @Nullable Resource<Image> endPortalFrameSide() {
            return get("textures/block/end_portal_frame_side.png");
        }

        @Override
        public @Nullable Resource<Image> endPortalFrameTop() {
            return get("textures/block/end_portal_frame_top.png");
        }

        @Override
        public @Nullable Resource<Image> endStoneBricks() {
            return get("textures/block/end_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> farmland() {
            return get("textures/block/farmland.png");
        }

        @Override
        public @Nullable Resource<Image> farmlandMoist() {
            return get("textures/block/farmland_moist.png");
        }

        @Override
        public @Nullable Resource<Image> fire0() {
            return get("textures/block/fire_0.png");
        }

        @Override
        public @Nullable Resource<Image> fire1() {
            return get("textures/block/fire_1.png");
        }

        @Override
        public @Nullable Resource<Image> fireCoral() {
            return get("textures/block/fire_coral.png");
        }

        @Override
        public @Nullable Resource<Image> fireCoralBlock() {
            return get("textures/block/fire_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> fireCoralFan() {
            return get("textures/block/fire_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> furnaceFront() {
            return get("textures/block/furnace_front.png");
        }

        @Override
        public @Nullable Resource<Image> granite() {
            return get("textures/block/granite.png");
        }

        @Override
        public @Nullable Resource<Image> grass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grassBlockSide() {
            return get("textures/block/grass_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> grassBlockSideOverlay() {
            return get("textures/block/grass_block_side_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> grassBlockSnow() {
            return get("textures/block/grass_block_snow.png");
        }

        @Override
        public @Nullable Resource<Image> grassBlockTop() {
            return get("textures/block/grass_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> grayConcrete() {
            return get("textures/block/gray_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> grayConcretePowder() {
            return get("textures/block/gray_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> grayGlazedTerracotta() {
            return get("textures/block/gray_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> grayShulkerBox() {
            return get("textures/block/gray_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> grayStainedGlass() {
            return get("textures/block/gray_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> grayStainedGlassPaneTop() {
            return get("textures/block/gray_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> grayTerracotta() {
            return get("textures/block/gray_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> grayWool() {
            return get("textures/block/gray_wool.png");
        }

        @Override
        public @Nullable Resource<Image> greenConcrete() {
            return get("textures/block/green_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> greenConcretePowder() {
            return get("textures/block/green_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> greenGlazedTerracotta() {
            return get("textures/block/green_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> greenShulkerBox() {
            return get("textures/block/green_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> greenStainedGlass() {
            return get("textures/block/green_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> greenStainedGlassPaneTop() {
            return get("textures/block/green_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> greenTerracotta() {
            return get("textures/block/green_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> greenWool() {
            return get("textures/block/green_wool.png");
        }

        @Override
        public @Nullable Resource<Image> hornCoral() {
            return get("textures/block/horn_coral.png");
        }

        @Override
        public @Nullable Resource<Image> hornCoralBlock() {
            return get("textures/block/horn_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> hornCoralFan() {
            return get("textures/block/horn_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> ironDoorBottom() {
            return get("textures/block/iron_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> ironDoorTop() {
            return get("textures/block/iron_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> itemFrame() {
            return get("textures/block/item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> jackOLantern() {
            return get("textures/block/jack_o_lantern.png");
        }

        @Override
        public @Nullable Resource<Image> jungleDoorBottom() {
            return get("textures/block/jungle_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> jungleDoorTop() {
            return get("textures/block/jungle_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> jungleLeaves() {
            return get("textures/block/jungle_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> jungleLog() {
            return get("textures/block/jungle_log.png");
        }

        @Override
        public @Nullable Resource<Image> jungleLogTop() {
            return get("textures/block/jungle_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> junglePlanks() {
            return get("textures/block/jungle_planks.png");
        }

        @Override
        public @Nullable Resource<Image> jungleSapling() {
            return get("textures/block/jungle_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> jungleTrapdoor() {
            return get("textures/block/jungle_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> kelp() {
            return get("textures/block/kelp.png");
        }

        @Override
        public @Nullable Resource<Image> kelpPlant() {
            return get("textures/block/kelp_plant.png");
        }

        @Override
        public @Nullable Resource<Image> largeFernBottom() {
            return get("textures/block/large_fern_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> largeFernTop() {
            return get("textures/block/large_fern_top.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueConcrete() {
            return get("textures/block/light_blue_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueConcretePowder() {
            return get("textures/block/light_blue_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueGlazedTerracotta() {
            return get("textures/block/light_blue_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueShulkerBox() {
            return get("textures/block/light_blue_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueStainedGlass() {
            return get("textures/block/light_blue_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueStainedGlassPaneTop() {
            return get("textures/block/light_blue_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueTerracotta() {
            return get("textures/block/light_blue_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueWool() {
            return get("textures/block/light_blue_wool.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayConcrete() {
            return get("textures/block/light_gray_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayConcretePowder() {
            return get("textures/block/light_gray_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayGlazedTerracotta() {
            return get("textures/block/light_gray_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayShulkerBox() {
            return get("textures/block/light_gray_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayStainedGlass() {
            return get("textures/block/light_gray_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayStainedGlassPaneTop() {
            return get("textures/block/light_gray_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayTerracotta() {
            return get("textures/block/light_gray_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayWool() {
            return get("textures/block/light_gray_wool.png");
        }

        @Override
        public @Nullable Resource<Image> lilacBottom() {
            return get("textures/block/lilac_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> lilacTop() {
            return get("textures/block/lilac_top.png");
        }

        @Override
        public @Nullable Resource<Image> lilyPad() {
            return get("textures/block/lily_pad.png");
        }

        @Override
        public @Nullable Resource<Image> limeConcrete() {
            return get("textures/block/lime_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> limeConcretePowder() {
            return get("textures/block/lime_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> limeGlazedTerracotta() {
            return get("textures/block/lime_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> limeShulkerBox() {
            return get("textures/block/lime_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> limeStainedGlass() {
            return get("textures/block/lime_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> limeStainedGlassPaneTop() {
            return get("textures/block/lime_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> limeTerracotta() {
            return get("textures/block/lime_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> limeWool() {
            return get("textures/block/lime_wool.png");
        }

        @Override
        public @Nullable Resource<Image> magentaConcrete() {
            return get("textures/block/magenta_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> magentaConcretePowder() {
            return get("textures/block/magenta_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> magentaGlazedTerracotta() {
            return get("textures/block/magenta_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> magentaShulkerBox() {
            return get("textures/block/magenta_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> magentaStainedGlass() {
            return get("textures/block/magenta_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> magentaStainedGlassPaneTop() {
            return get("textures/block/magenta_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> magentaTerracotta() {
            return get("textures/block/magenta_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> magentaWool() {
            return get("textures/block/magenta_wool.png");
        }

        @Override
        public @Nullable Resource<Image> melonStem() {
            return get("textures/block/melon_stem.png");
        }

        @Override
        public @Nullable Resource<Image> mossyCobblestone() {
            return get("textures/block/mossy_cobblestone.png");
        }

        @Override
        public @Nullable Resource<Image> mossyStoneBricks() {
            return get("textures/block/mossy_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> mushroomStem() {
            return get("textures/block/mushroom_stem.png");
        }

        @Override
        public @Nullable Resource<Image> netherBricks() {
            return get("textures/block/nether_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> netherPortal() {
            return get("textures/block/nether_portal.png");
        }

        @Override
        public @Nullable Resource<Image> netherQuartzOre() {
            return get("textures/block/nether_quartz_ore.png");
        }

        @Override
        public @Nullable Resource<Image> netherWartStage0() {
            return get("textures/block/nether_wart_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> netherWartStage1() {
            return get("textures/block/nether_wart_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> netherWartStage2() {
            return get("textures/block/nether_wart_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> noteBlock() {
            return get("textures/block/note_block.png");
        }

        @Override
        public @Nullable Resource<Image> oakDoorBottom() {
            return get("textures/block/oak_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> oakDoorTop() {
            return get("textures/block/oak_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> oakLeaves() {
            return get("textures/block/oak_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> oakLog() {
            return get("textures/block/oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> oakLogTop() {
            return get("textures/block/oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> oakPlanks() {
            return get("textures/block/oak_planks.png");
        }

        @Override
        public @Nullable Resource<Image> oakSapling() {
            return get("textures/block/oak_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> oakTrapdoor() {
            return get("textures/block/oak_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> observerBackOn() {
            return get("textures/block/observer_back_on.png");
        }

        @Override
        public @Nullable Resource<Image> orangeConcrete() {
            return get("textures/block/orange_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> orangeConcretePowder() {
            return get("textures/block/orange_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> orangeGlazedTerracotta() {
            return get("textures/block/orange_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> orangeShulkerBox() {
            return get("textures/block/orange_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> orangeStainedGlass() {
            return get("textures/block/orange_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> orangeStainedGlassPaneTop() {
            return get("textures/block/orange_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> orangeTerracotta() {
            return get("textures/block/orange_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> orangeTulip() {
            return get("textures/block/orange_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> orangeWool() {
            return get("textures/block/orange_wool.png");
        }

        @Override
        public @Nullable Resource<Image> oxeyeDaisy() {
            return get("textures/block/oxeye_daisy.png");
        }

        @Override
        public @Nullable Resource<Image> packedIce() {
            return get("textures/block/packed_ice.png");
        }

        @Override
        public @Nullable Resource<Image> peonyBottom() {
            return get("textures/block/peony_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> peonyTop() {
            return get("textures/block/peony_top.png");
        }

        @Override
        public @Nullable Resource<Image> pinkConcrete() {
            return get("textures/block/pink_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> pinkConcretePowder() {
            return get("textures/block/pink_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> pinkGlazedTerracotta() {
            return get("textures/block/pink_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> pinkShulkerBox() {
            return get("textures/block/pink_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> pinkStainedGlass() {
            return get("textures/block/pink_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> pinkStainedGlassPaneTop() {
            return get("textures/block/pink_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> pinkTerracotta() {
            return get("textures/block/pink_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> pinkTulip() {
            return get("textures/block/pink_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> pinkWool() {
            return get("textures/block/pink_wool.png");
        }

        @Override
        public @Nullable Resource<Image> pistonTop() {
            return get("textures/block/piston_top.png");
        }

        @Override
        public @Nullable Resource<Image> podzolSide() {
            return get("textures/block/podzol_side.png");
        }

        @Override
        public @Nullable Resource<Image> podzolTop() {
            return get("textures/block/podzol_top.png");
        }

        @Override
        public @Nullable Resource<Image> polishedAndesite() {
            return get("textures/block/polished_andesite.png");
        }

        @Override
        public @Nullable Resource<Image> polishedDiorite() {
            return get("textures/block/polished_diorite.png");
        }

        @Override
        public @Nullable Resource<Image> polishedGranite() {
            return get("textures/block/polished_granite.png");
        }

        @Override
        public @Nullable Resource<Image> poppy() {
            return get("textures/block/poppy.png");
        }

        @Override
        public @Nullable Resource<Image> potatoesStage0() {
            return get("textures/block/potatoes_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> potatoesStage1() {
            return get("textures/block/potatoes_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> potatoesStage2() {
            return get("textures/block/potatoes_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> potatoesStage3() {
            return get("textures/block/potatoes_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> poweredRail() {
            return get("textures/block/powered_rail.png");
        }

        @Override
        public @Nullable Resource<Image> poweredRailOn() {
            return get("textures/block/powered_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> prismarine() {
            return get("textures/block/prismarine.png");
        }

        @Override
        public @Nullable Resource<Image> pumpkinStem() {
            return get("textures/block/pumpkin_stem.png");
        }

        @Override
        public @Nullable Resource<Image> purpleConcrete() {
            return get("textures/block/purple_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> purpleConcretePowder() {
            return get("textures/block/purple_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> purpleGlazedTerracotta() {
            return get("textures/block/purple_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> purpleShulkerBox() {
            return get("textures/block/purple_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> purpleStainedGlass() {
            return get("textures/block/purple_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> purpleStainedGlassPaneTop() {
            return get("textures/block/purple_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> purpleTerracotta() {
            return get("textures/block/purple_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> purpleWool() {
            return get("textures/block/purple_wool.png");
        }

        @Override
        public @Nullable Resource<Image> quartzPillar() {
            return get("textures/block/quartz_pillar.png");
        }

        @Override
        public @Nullable Resource<Image> quartzPillarTop() {
            return get("textures/block/quartz_pillar_top.png");
        }

        @Override
        public @Nullable Resource<Image> rail() {
            return get("textures/block/rail.png");
        }

        @Override
        public @Nullable Resource<Image> railCorner() {
            return get("textures/block/rail_corner.png");
        }

        @Override
        public @Nullable Resource<Image> redConcrete() {
            return get("textures/block/red_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> redConcretePowder() {
            return get("textures/block/red_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> redGlazedTerracotta() {
            return get("textures/block/red_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> redMushroom() {
            return get("textures/block/red_mushroom.png");
        }

        @Override
        public @Nullable Resource<Image> redMushroomBlock() {
            return get("textures/block/red_mushroom_block.png");
        }

        @Override
        public @Nullable Resource<Image> redNetherBricks() {
            return get("textures/block/red_nether_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> redSandstone() {
            return get("textures/block/red_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> redShulkerBox() {
            return get("textures/block/red_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> redStainedGlass() {
            return get("textures/block/red_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> redStainedGlassPaneTop() {
            return get("textures/block/red_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> redTerracotta() {
            return get("textures/block/red_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> redTulip() {
            return get("textures/block/red_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> redWool() {
            return get("textures/block/red_wool.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneLamp() {
            return get("textures/block/redstone_lamp.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneTorch() {
            return get("textures/block/redstone_torch.png");
        }

        @Override
        public @Nullable Resource<Image> repeater() {
            return get("textures/block/repeater.png");
        }

        @Override
        public @Nullable Resource<Image> roseBushBottom() {
            return get("textures/block/rose_bush_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> roseBushTop() {
            return get("textures/block/rose_bush_top.png");
        }

        @Override
        public @Nullable Resource<Image> sandstone() {
            return get("textures/block/sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> seaPickle() {
            return get("textures/block/sea_pickle.png");
        }

        @Override
        public @Nullable Resource<Image> seagrass() {
            return get("textures/block/seagrass.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerBox() {
            return get("textures/block/shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> slimeBlock() {
            return get("textures/block/slime_block.png");
        }

        @Override
        public @Nullable Resource<Image> spawner() {
            return get("textures/block/spawner.png");
        }

        @Override
        public @Nullable Resource<Image> spruceDoorBottom() {
            return get("textures/block/spruce_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> spruceDoorTop() {
            return get("textures/block/spruce_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> spruceLeaves() {
            return get("textures/block/spruce_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> spruceLog() {
            return get("textures/block/spruce_log.png");
        }

        @Override
        public @Nullable Resource<Image> spruceLogTop() {
            return get("textures/block/spruce_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> sprucePlanks() {
            return get("textures/block/spruce_planks.png");
        }

        @Override
        public @Nullable Resource<Image> spruceSapling() {
            return get("textures/block/spruce_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> spruceTrapdoor() {
            return get("textures/block/spruce_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> stoneBricks() {
            return get("textures/block/stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> strippedAcaciaLog() {
            return get("textures/block/stripped_acacia_log.png");
        }

        @Override
        public @Nullable Resource<Image> strippedAcaciaLogTop() {
            return get("textures/block/stripped_acacia_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> strippedBirchLog() {
            return get("textures/block/stripped_birch_log.png");
        }

        @Override
        public @Nullable Resource<Image> strippedBirchLogTop() {
            return get("textures/block/stripped_birch_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> strippedDarkOakLog() {
            return get("textures/block/stripped_dark_oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> strippedDarkOakLogTop() {
            return get("textures/block/stripped_dark_oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> strippedJungleLog() {
            return get("textures/block/stripped_jungle_log.png");
        }

        @Override
        public @Nullable Resource<Image> strippedJungleLogTop() {
            return get("textures/block/stripped_jungle_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> strippedOakLog() {
            return get("textures/block/stripped_oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> strippedOakLogTop() {
            return get("textures/block/stripped_oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> strippedSpruceLog() {
            return get("textures/block/stripped_spruce_log.png");
        }

        @Override
        public @Nullable Resource<Image> strippedSpruceLogTop() {
            return get("textures/block/stripped_spruce_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> sugarCane() {
            return get("textures/block/sugar_cane.png");
        }

        @Override
        public @Nullable Resource<Image> sunflowerBack() {
            return get("textures/block/sunflower_back.png");
        }

        @Override
        public @Nullable Resource<Image> sunflowerBottom() {
            return get("textures/block/sunflower_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> sunflowerFront() {
            return get("textures/block/sunflower_front.png");
        }

        @Override
        public @Nullable Resource<Image> sunflowerTop() {
            return get("textures/block/sunflower_top.png");
        }

        @Override
        public @Nullable Resource<Image> tallGrassBottom() {
            return get("textures/block/tall_grass_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> tallGrassTop() {
            return get("textures/block/tall_grass_top.png");
        }

        @Override
        public @Nullable Resource<Image> tallSeagrassBottom() {
            return get("textures/block/tall_seagrass_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> tallSeagrassTop() {
            return get("textures/block/tall_seagrass_top.png");
        }

        @Override
        public @Nullable Resource<Image> terracotta() {
            return get("textures/block/terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> torch() {
            return get("textures/block/torch.png");
        }

        @Override
        public @Nullable Resource<Image> tripwire() {
            return get("textures/block/tripwire.png");
        }

        @Override
        public @Nullable Resource<Image> tripwireHook() {
            return get("textures/block/tripwire_hook.png");
        }

        @Override
        public @Nullable Resource<Image> tubeCoral() {
            return get("textures/block/tube_coral.png");
        }

        @Override
        public @Nullable Resource<Image> tubeCoralBlock() {
            return get("textures/block/tube_coral_block.png");
        }

        @Override
        public @Nullable Resource<Image> tubeCoralFan() {
            return get("textures/block/tube_coral_fan.png");
        }

        @Override
        public @Nullable Resource<Image> turtleEgg() {
            return get("textures/block/turtle_egg.png");
        }

        @Override
        public @Nullable Resource<Image> turtleEggSlightlyCracked() {
            return get("textures/block/turtle_egg_slightly_cracked.png");
        }

        @Override
        public @Nullable Resource<Image> turtleEggVeryCracked() {
            return get("textures/block/turtle_egg_very_cracked.png");
        }

        @Override
        public @Nullable Resource<Image> wetSponge() {
            return get("textures/block/wet_sponge.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage0() {
            return get("textures/block/wheat_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage1() {
            return get("textures/block/wheat_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage2() {
            return get("textures/block/wheat_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage3() {
            return get("textures/block/wheat_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage4() {
            return get("textures/block/wheat_stage4.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage5() {
            return get("textures/block/wheat_stage5.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage6() {
            return get("textures/block/wheat_stage6.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage7() {
            return get("textures/block/wheat_stage7.png");
        }

        @Override
        public @Nullable Resource<Image> whiteConcrete() {
            return get("textures/block/white_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> whiteConcretePowder() {
            return get("textures/block/white_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> whiteGlazedTerracotta() {
            return get("textures/block/white_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> whiteShulkerBox() {
            return get("textures/block/white_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> whiteStainedGlass() {
            return get("textures/block/white_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> whiteStainedGlassPaneTop() {
            return get("textures/block/white_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> whiteTerracotta() {
            return get("textures/block/white_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> whiteTulip() {
            return get("textures/block/white_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> whiteWool() {
            return get("textures/block/white_wool.png");
        }

        @Override
        public @Nullable Resource<Image> yellowConcrete() {
            return get("textures/block/yellow_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> yellowConcretePowder() {
            return get("textures/block/yellow_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> yellowGlazedTerracotta() {
            return get("textures/block/yellow_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> yellowShulkerBox() {
            return get("textures/block/yellow_shulker_box.png");
        }

        @Override
        public @Nullable Resource<Image> yellowStainedGlass() {
            return get("textures/block/yellow_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> yellowStainedGlassPaneTop() {
            return get("textures/block/yellow_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> yellowTerracotta() {
            return get("textures/block/yellow_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> yellowWool() {
            return get("textures/block/yellow_wool.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1120PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bedLightGray() {
            return get("textures/entity/bed/light_gray.png");
        }

        @Override
        public @Nullable Resource<Image> boatAcacia() {
            return get("textures/entity/boat/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> boatBirch() {
            return get("textures/entity/boat/birch.png");
        }

        @Override
        public @Nullable Resource<Image> boatDarkOak() {
            return get("textures/entity/boat/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> boatJungle() {
            return get("textures/entity/boat/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> boatOak() {
            return get("textures/entity/boat/oak.png");
        }

        @Override
        public @Nullable Resource<Image> boatSpruce() {
            return get("textures/entity/boat/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> conduitBase() {
            return get("textures/entity/conduit/base.png");
        }

        @Override
        public @Nullable Resource<Image> conduitBreakParticle() {
            return get("textures/entity/conduit/break_particle.png");
        }

        @Override
        public @Nullable Resource<Image> conduitCage() {
            return get("textures/entity/conduit/cage.png");
        }

        @Override
        public @Nullable Resource<Image> conduitClosedEye() {
            return get("textures/entity/conduit/closed_eye.png");
        }

        @Override
        public @Nullable Resource<Image> conduitOpenEye() {
            return get("textures/entity/conduit/open_eye.png");
        }

        @Override
        public @Nullable Resource<Image> conduitWind() {
            return get("textures/entity/conduit/wind.png");
        }

        @Override
        public @Nullable Resource<Image> conduitWindVertical() {
            return get("textures/entity/conduit/wind_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> dolphin() {
            return get("textures/entity/dolphin.png");
        }

        @Override
        public @Nullable Resource<Image> endCrystalEndCrystal() {
            return get("textures/entity/end_crystal/end_crystal.png");
        }

        @Override
        public @Nullable Resource<Image> endCrystalEndCrystalBeam() {
            return get("textures/entity/end_crystal/end_crystal_beam.png");
        }

        @Override
        public @Nullable Resource<Image> fishCod() {
            return get("textures/entity/fish/cod.png");
        }

        @Override
        public @Nullable Resource<Image> fishPufferfish() {
            return get("textures/entity/fish/pufferfish.png");
        }

        @Override
        public @Nullable Resource<Image> fishSalmon() {
            return get("textures/entity/fish/salmon.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalA() {
            return get("textures/entity/fish/tropical_a.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalAPattern1() {
            return get("textures/entity/fish/tropical_a_pattern_1.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalAPattern2() {
            return get("textures/entity/fish/tropical_a_pattern_2.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalAPattern3() {
            return get("textures/entity/fish/tropical_a_pattern_3.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalAPattern4() {
            return get("textures/entity/fish/tropical_a_pattern_4.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalAPattern5() {
            return get("textures/entity/fish/tropical_a_pattern_5.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalAPattern6() {
            return get("textures/entity/fish/tropical_a_pattern_6.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalB() {
            return get("textures/entity/fish/tropical_b.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalBPattern1() {
            return get("textures/entity/fish/tropical_b_pattern_1.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalBPattern2() {
            return get("textures/entity/fish/tropical_b_pattern_2.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalBPattern3() {
            return get("textures/entity/fish/tropical_b_pattern_3.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalBPattern4() {
            return get("textures/entity/fish/tropical_b_pattern_4.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalBPattern5() {
            return get("textures/entity/fish/tropical_b_pattern_5.png");
        }

        @Override
        public @Nullable Resource<Image> fishTropicalBPattern6() {
            return get("textures/entity/fish/tropical_b_pattern_6.png");
        }

        @Override
        public @Nullable Resource<Image> illagerEvokerFangs() {
            return get("textures/entity/illager/evoker_fangs.png");
        }

        @Override
        public @Nullable Resource<Image> illagerIllusioner() {
            return get("textures/entity/illager/illusioner.png");
        }

        @Override
        public @Nullable Resource<Image> llamaBrown() {
            return get("textures/entity/llama/brown.png");
        }

        @Override
        public @Nullable Resource<Image> llamaCreamy() {
            return get("textures/entity/llama/creamy.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorBlack() {
            return get("textures/entity/llama/decor/black.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorBlue() {
            return get("textures/entity/llama/decor/blue.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorBrown() {
            return get("textures/entity/llama/decor/brown.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorCyan() {
            return get("textures/entity/llama/decor/cyan.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorGray() {
            return get("textures/entity/llama/decor/gray.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorGreen() {
            return get("textures/entity/llama/decor/green.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorLightBlue() {
            return get("textures/entity/llama/decor/light_blue.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorLightGray() {
            return get("textures/entity/llama/decor/light_gray.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorLime() {
            return get("textures/entity/llama/decor/lime.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorMagenta() {
            return get("textures/entity/llama/decor/magenta.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorOrange() {
            return get("textures/entity/llama/decor/orange.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorPink() {
            return get("textures/entity/llama/decor/pink.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorPurple() {
            return get("textures/entity/llama/decor/purple.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorRed() {
            return get("textures/entity/llama/decor/red.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorWhite() {
            return get("textures/entity/llama/decor/white.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorYellow() {
            return get("textures/entity/llama/decor/yellow.png");
        }

        @Override
        public @Nullable Resource<Image> llamaGray() {
            return get("textures/entity/llama/gray.png");
        }

        @Override
        public @Nullable Resource<Image> llamaWhite() {
            return get("textures/entity/llama/white.png");
        }

        @Override
        public @Nullable Resource<Image> phantom() {
            return get("textures/entity/phantom.png");
        }

        @Override
        public @Nullable Resource<Image> phantomEyes() {
            return get("textures/entity/phantom_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulker() {
            return get("textures/entity/shulker/shulker.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerShulkerLightGray() {
            return get("textures/entity/shulker/shulker_light_gray.png");
        }

        @Override
        public @Nullable Resource<Image> snowGolem() {
            return get("textures/entity/snow_golem.png");
        }

        @Override
        public @Nullable Resource<Image> trident() {
            return get("textures/entity/trident.png");
        }

        @Override
        public @Nullable Resource<Image> tridentRiptide() {
            return get("textures/entity/trident_riptide.png");
        }

        @Override
        public @Nullable Resource<Image> turtleBigSeaTurtle() {
            return get("textures/entity/turtle/big_sea_turtle.png");
        }

        @Override
        public @Nullable Resource<Image> zombieDrowned() {
            return get("textures/entity/zombie/drowned.png");
        }

        @Override
        public @Nullable Resource<Image> zombieDrownedOuterLayer() {
            return get("textures/entity/zombie/drowned_outer_layer.png");
        }

    }

    static class ImagesFontImpl extends Minecraft161PlatformImpl.ImagesFontImpl implements ImagesFont {

        public ImagesFontImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> accented() {
            return get("textures/font/accented.png");
        }

        @Override
        public @Nullable Resource<Image> nonlatinEuropean() {
            return get("textures/font/nonlatin_european.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1122PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> recipeButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> titleBackgroundPanoramaOverlay() {
            return get("textures/gui/title/background/panorama_overlay.png");
        }

    }

    static class ImagesItemImpl extends Minecraft1120PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> acaciaDoor() {
            return get("textures/item/acacia_door.png");
        }

        @Override
        public @Nullable Resource<Image> armorStand() {
            return get("textures/item/armor_stand.png");
        }

        @Override
        public @Nullable Resource<Image> bakedPotato() {
            return get("textures/item/baked_potato.png");
        }

        @Override
        public @Nullable Resource<Image> beef() {
            return get("textures/item/beef.png");
        }

        @Override
        public @Nullable Resource<Image> birchDoor() {
            return get("textures/item/birch_door.png");
        }

        @Override
        public @Nullable Resource<Image> boneMeal() {
            return get("textures/item/bone_meal.png");
        }

        @Override
        public @Nullable Resource<Image> bow() {
            return get("textures/item/bow.png");
        }

        @Override
        public @Nullable Resource<Image> bucket() {
            return get("textures/item/bucket.png");
        }

        @Override
        public @Nullable Resource<Image> cactusGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestMinecart() {
            return get("textures/item/chest_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> chicken() {
            return get("textures/item/chicken.png");
        }

        @Override
        public @Nullable Resource<Image> cocoaBeans() {
            return get("textures/item/cocoa_beans.png");
        }

        @Override
        public @Nullable Resource<Image> cod() {
            return get("textures/item/cod.png");
        }

        @Override
        public @Nullable Resource<Image> codBucket() {
            return get("textures/item/cod_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> commandBlockMinecart() {
            return get("textures/item/command_block_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> cookedBeef() {
            return get("textures/item/cooked_beef.png");
        }

        @Override
        public @Nullable Resource<Image> cookedChicken() {
            return get("textures/item/cooked_chicken.png");
        }

        @Override
        public @Nullable Resource<Image> cookedCod() {
            return get("textures/item/cooked_cod.png");
        }

        @Override
        public @Nullable Resource<Image> cookedMutton() {
            return get("textures/item/cooked_mutton.png");
        }

        @Override
        public @Nullable Resource<Image> cookedPorkchop() {
            return get("textures/item/cooked_porkchop.png");
        }

        @Override
        public @Nullable Resource<Image> cookedRabbit() {
            return get("textures/item/cooked_rabbit.png");
        }

        @Override
        public @Nullable Resource<Image> cookedSalmon() {
            return get("textures/item/cooked_salmon.png");
        }

        @Override
        public @Nullable Resource<Image> cyanDye() {
            return get("textures/item/cyan_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dandelionYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> darkOakDoor() {
            return get("textures/item/dark_oak_door.png");
        }

        @Override
        public @Nullable Resource<Image> driedKelp() {
            return get("textures/item/dried_kelp.png");
        }

        @Override
        public @Nullable Resource<Image> enchantedBook() {
            return get("textures/item/enchanted_book.png");
        }

        @Override
        public @Nullable Resource<Image> fermentedSpiderEye() {
            return get("textures/item/fermented_spider_eye.png");
        }

        @Override
        public @Nullable Resource<Image> filledMap() {
            return get("textures/item/filled_map.png");
        }

        @Override
        public @Nullable Resource<Image> filledMapMarkings() {
            return get("textures/item/filled_map_markings.png");
        }

        @Override
        public @Nullable Resource<Image> fireCharge() {
            return get("textures/item/fire_charge.png");
        }

        @Override
        public @Nullable Resource<Image> fireworkRocket() {
            return get("textures/item/firework_rocket.png");
        }

        @Override
        public @Nullable Resource<Image> fireworkStar() {
            return get("textures/item/firework_star.png");
        }

        @Override
        public @Nullable Resource<Image> fireworkStarOverlay() {
            return get("textures/item/firework_star_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> fishingRod() {
            return get("textures/item/fishing_rod.png");
        }

        @Override
        public @Nullable Resource<Image> furnaceMinecart() {
            return get("textures/item/furnace_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> glassBottle() {
            return get("textures/item/glass_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> glisteringMelonSlice() {
            return get("textures/item/glistering_melon_slice.png");
        }

        @Override
        public @Nullable Resource<Image> goldenApple() {
            return get("textures/item/golden_apple.png");
        }

        @Override
        public @Nullable Resource<Image> goldenAxe() {
            return get("textures/item/golden_axe.png");
        }

        @Override
        public @Nullable Resource<Image> goldenBoots() {
            return get("textures/item/golden_boots.png");
        }

        @Override
        public @Nullable Resource<Image> goldenCarrot() {
            return get("textures/item/golden_carrot.png");
        }

        @Override
        public @Nullable Resource<Image> goldenChestplate() {
            return get("textures/item/golden_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> goldenHelmet() {
            return get("textures/item/golden_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> goldenHoe() {
            return get("textures/item/golden_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> goldenHorseArmor() {
            return get("textures/item/golden_horse_armor.png");
        }

        @Override
        public @Nullable Resource<Image> goldenLeggings() {
            return get("textures/item/golden_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> goldenPickaxe() {
            return get("textures/item/golden_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> goldenShovel() {
            return get("textures/item/golden_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> goldenSword() {
            return get("textures/item/golden_sword.png");
        }

        @Override
        public @Nullable Resource<Image> grayDye() {
            return get("textures/item/gray_dye.png");
        }

        @Override
        public @Nullable Resource<Image> heartOfTheSea() {
            return get("textures/item/heart_of_the_sea.png");
        }

        @Override
        public @Nullable Resource<Image> hopperMinecart() {
            return get("textures/item/hopper_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> inkSac() {
            return get("textures/item/ink_sac.png");
        }

        @Override
        public @Nullable Resource<Image> ironDoor() {
            return get("textures/item/iron_door.png");
        }

        @Override
        public @Nullable Resource<Image> jungleDoor() {
            return get("textures/item/jungle_door.png");
        }

        @Override
        public @Nullable Resource<Image> kelp() {
            return get("textures/item/kelp.png");
        }

        @Override
        public @Nullable Resource<Image> lapisLazuli() {
            return get("textures/item/lapis_lazuli.png");
        }

        @Override
        public @Nullable Resource<Image> lavaBucket() {
            return get("textures/item/lava_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueDye() {
            return get("textures/item/light_blue_dye.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayDye() {
            return get("textures/item/light_gray_dye.png");
        }

        @Override
        public @Nullable Resource<Image> limeDye() {
            return get("textures/item/lime_dye.png");
        }

        @Override
        public @Nullable Resource<Image> lingeringPotion() {
            return get("textures/item/lingering_potion.png");
        }

        @Override
        public @Nullable Resource<Image> magentaDye() {
            return get("textures/item/magenta_dye.png");
        }

        @Override
        public @Nullable Resource<Image> map() {
            return get("textures/item/map.png");
        }

        @Override
        public @Nullable Resource<Image> melonSeeds() {
            return get("textures/item/melon_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> melonSlice() {
            return get("textures/item/melon_slice.png");
        }

        @Override
        public @Nullable Resource<Image> milkBucket() {
            return get("textures/item/milk_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> minecart() {
            return get("textures/item/minecart.png");
        }

        @Override
        public @Nullable Resource<Image> musicDisc11() {
            return get("textures/item/music_disc_11.png");
        }

        @Override
        public @Nullable Resource<Image> musicDisc13() {
            return get("textures/item/music_disc_13.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscBlocks() {
            return get("textures/item/music_disc_blocks.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscCat() {
            return get("textures/item/music_disc_cat.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscChirp() {
            return get("textures/item/music_disc_chirp.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscFar() {
            return get("textures/item/music_disc_far.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscMall() {
            return get("textures/item/music_disc_mall.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscMellohi() {
            return get("textures/item/music_disc_mellohi.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscStal() {
            return get("textures/item/music_disc_stal.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscStrad() {
            return get("textures/item/music_disc_strad.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscWait() {
            return get("textures/item/music_disc_wait.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscWard() {
            return get("textures/item/music_disc_ward.png");
        }

        @Override
        public @Nullable Resource<Image> mutton() {
            return get("textures/item/mutton.png");
        }

        @Override
        public @Nullable Resource<Image> nautilusShell() {
            return get("textures/item/nautilus_shell.png");
        }

        @Override
        public @Nullable Resource<Image> netherBrick() {
            return get("textures/item/nether_brick.png");
        }

        @Override
        public @Nullable Resource<Image> oakDoor() {
            return get("textures/item/oak_door.png");
        }

        @Override
        public @Nullable Resource<Image> orangeDye() {
            return get("textures/item/orange_dye.png");
        }

        @Override
        public @Nullable Resource<Image> phantomMembrane() {
            return get("textures/item/phantom_membrane.png");
        }

        @Override
        public @Nullable Resource<Image> pinkDye() {
            return get("textures/item/pink_dye.png");
        }

        @Override
        public @Nullable Resource<Image> poisonousPotato() {
            return get("textures/item/poisonous_potato.png");
        }

        @Override
        public @Nullable Resource<Image> poppedChorusFruit() {
            return get("textures/item/popped_chorus_fruit.png");
        }

        @Override
        public @Nullable Resource<Image> porkchop() {
            return get("textures/item/porkchop.png");
        }

        @Override
        public @Nullable Resource<Image> potion() {
            return get("textures/item/potion.png");
        }

        @Override
        public @Nullable Resource<Image> pufferfish() {
            return get("textures/item/pufferfish.png");
        }

        @Override
        public @Nullable Resource<Image> pufferfishBucket() {
            return get("textures/item/pufferfish_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> pumpkinSeeds() {
            return get("textures/item/pumpkin_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> purpleDye() {
            return get("textures/item/purple_dye.png");
        }

        @Override
        public @Nullable Resource<Image> rabbit() {
            return get("textures/item/rabbit.png");
        }

        @Override
        public @Nullable Resource<Image> redstone() {
            return get("textures/item/redstone.png");
        }

        @Override
        public @Nullable Resource<Image> roseRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> salmon() {
            return get("textures/item/salmon.png");
        }

        @Override
        public @Nullable Resource<Image> salmonBucket() {
            return get("textures/item/salmon_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> scute() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> seaPickle() {
            return get("textures/item/sea_pickle.png");
        }

        @Override
        public @Nullable Resource<Image> seagrass() {
            return get("textures/item/seagrass.png");
        }

        @Override
        public @Nullable Resource<Image> slimeBall() {
            return get("textures/item/slime_ball.png");
        }

        @Override
        public @Nullable Resource<Image> splashPotion() {
            return get("textures/item/splash_potion.png");
        }

        @Override
        public @Nullable Resource<Image> spruceDoor() {
            return get("textures/item/spruce_door.png");
        }

        @Override
        public @Nullable Resource<Image> sugarCane() {
            return get("textures/item/sugar_cane.png");
        }

        @Override
        public @Nullable Resource<Image> tntMinecart() {
            return get("textures/item/tnt_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> totemOfUndying() {
            return get("textures/item/totem_of_undying.png");
        }

        @Override
        public @Nullable Resource<Image> trident() {
            return get("textures/item/trident.png");
        }

        @Override
        public @Nullable Resource<Image> tropicalFish() {
            return get("textures/item/tropical_fish.png");
        }

        @Override
        public @Nullable Resource<Image> tropicalFishBucket() {
            return get("textures/item/tropical_fish_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> turtleEgg() {
            return get("textures/item/turtle_egg.png");
        }

        @Override
        public @Nullable Resource<Image> turtleHelmet() {
            return get("textures/item/turtle_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> waterBucket() {
            return get("textures/item/water_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> wheatSeeds() {
            return get("textures/item/wheat_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> woodenAxe() {
            return get("textures/item/wooden_axe.png");
        }

        @Override
        public @Nullable Resource<Image> woodenHoe() {
            return get("textures/item/wooden_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> woodenPickaxe() {
            return get("textures/item/wooden_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> woodenShovel() {
            return get("textures/item/wooden_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> woodenSword() {
            return get("textures/item/wooden_sword.png");
        }

        @Override
        public @Nullable Resource<Image> writableBook() {
            return get("textures/item/writable_book.png");
        }

        @Override
        public @Nullable Resource<Image> writtenBook() {
            return get("textures/item/written_book.png");
        }

    }

    static class ImagesModelsImpl extends Minecraft161PlatformImpl.ImagesModelsImpl implements ImagesModels {

        public ImagesModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> armorTurtleLayer1() {
            return get("textures/models/armor/turtle_layer_1.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1120PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaButton() {
            return get("models/block/acacia_button.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaButtonInventory() {
            return get("models/block/acacia_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaButtonPressed() {
            return get("models/block/acacia_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceGate() {
            return get("models/block/acacia_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceGateWall() {
            return get("models/block/acacia_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceGateWallOpen() {
            return get("models/block/acacia_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaPressurePlate() {
            return get("models/block/acacia_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaPressurePlateDown() {
            return get("models/block/acacia_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaSlabTop() {
            return get("models/block/acacia_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaStairsInner() {
            return get("models/block/acacia_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaStairsOuter() {
            return get("models/block/acacia_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaTrapdoorBottom() {
            return get("models/block/acacia_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaTrapdoorOpen() {
            return get("models/block/acacia_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaTrapdoorTop() {
            return get("models/block/acacia_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> activatorRailOn() {
            return get("models/block/activator_rail_on.json");
        }

        @Override
        public @Nullable Resource<Model> activatorRailOnRaisedNe() {
            return get("models/block/activator_rail_on_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> activatorRailOnRaisedSw() {
            return get("models/block/activator_rail_on_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> attachedMelonStem() {
            return get("models/block/attached_melon_stem.json");
        }

        @Override
        public @Nullable Resource<Model> attachedPumpkinStem() {
            return get("models/block/attached_pumpkin_stem.json");
        }

        @Override
        public @Nullable Resource<Model> banner() {
            return get("models/block/banner.json");
        }

        @Override
        public @Nullable Resource<Model> barrier() {
            return get("models/block/barrier.json");
        }

        @Override
        public @Nullable Resource<Model> bed() {
            return get("models/block/bed.json");
        }

        @Override
        public @Nullable Resource<Model> birchButton() {
            return get("models/block/birch_button.json");
        }

        @Override
        public @Nullable Resource<Model> birchButtonInventory() {
            return get("models/block/birch_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> birchButtonPressed() {
            return get("models/block/birch_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchFenceGate() {
            return get("models/block/birch_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> birchFenceGateWall() {
            return get("models/block/birch_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> birchFenceGateWallOpen() {
            return get("models/block/birch_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> birchPressurePlate() {
            return get("models/block/birch_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> birchPressurePlateDown() {
            return get("models/block/birch_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> birchSlabTop() {
            return get("models/block/birch_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> birchStairsInner() {
            return get("models/block/birch_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> birchStairsOuter() {
            return get("models/block/birch_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> birchTrapdoorBottom() {
            return get("models/block/birch_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> birchTrapdoorOpen() {
            return get("models/block/birch_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> birchTrapdoorTop() {
            return get("models/block/birch_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blackShulkerBox() {
            return get("models/block/black_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> blueIce() {
            return get("models/block/blue_ice.json");
        }

        @Override
        public @Nullable Resource<Model> blueShulkerBox() {
            return get("models/block/blue_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> brainCoral() {
            return get("models/block/brain_coral.json");
        }

        @Override
        public @Nullable Resource<Model> brainCoralBlock() {
            return get("models/block/brain_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> brainCoralFan() {
            return get("models/block/brain_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> brainCoralWallFan() {
            return get("models/block/brain_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> brickSlabTop() {
            return get("models/block/brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> brickStairsInner() {
            return get("models/block/brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> brickStairsOuter() {
            return get("models/block/brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockInventory() {
            return get("models/block/brown_mushroom_block_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> brownShulkerBox() {
            return get("models/block/brown_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> bubbleCoral() {
            return get("models/block/bubble_coral.json");
        }

        @Override
        public @Nullable Resource<Model> bubbleCoralBlock() {
            return get("models/block/bubble_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> bubbleCoralFan() {
            return get("models/block/bubble_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> bubbleCoralWallFan() {
            return get("models/block/bubble_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledRedSandstone() {
            return get("models/block/chiseled_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneSlabTop() {
            return get("models/block/cobblestone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneStairsInner() {
            return get("models/block/cobblestone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneStairsOuter() {
            return get("models/block/cobblestone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> cocoaStage0() {
            return get("models/block/cocoa_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> cocoaStage1() {
            return get("models/block/cocoa_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> cocoaStage2() {
            return get("models/block/cocoa_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> comparatorOn() {
            return get("models/block/comparator_on.json");
        }

        @Override
        public @Nullable Resource<Model> comparatorOnSubtract() {
            return get("models/block/comparator_on_subtract.json");
        }

        @Override
        public @Nullable Resource<Model> comparatorSubtract() {
            return get("models/block/comparator_subtract.json");
        }

        @Override
        public @Nullable Resource<Model> conduit() {
            return get("models/block/conduit.json");
        }

        @Override
        public @Nullable Resource<Model> coralFan() {
            return get("models/block/coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> coralWallFan() {
            return get("models/block/coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> cutRedSandstone() {
            return get("models/block/cut_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> cyanShulkerBox() {
            return get("models/block/cyan_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakButton() {
            return get("models/block/dark_oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakButtonInventory() {
            return get("models/block/dark_oak_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakButtonPressed() {
            return get("models/block/dark_oak_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceGate() {
            return get("models/block/dark_oak_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceGateWall() {
            return get("models/block/dark_oak_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceGateWallOpen() {
            return get("models/block/dark_oak_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakPressurePlate() {
            return get("models/block/dark_oak_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakPressurePlateDown() {
            return get("models/block/dark_oak_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakSlabTop() {
            return get("models/block/dark_oak_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakStairsInner() {
            return get("models/block/dark_oak_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakStairsOuter() {
            return get("models/block/dark_oak_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakTrapdoorBottom() {
            return get("models/block/dark_oak_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakTrapdoorOpen() {
            return get("models/block/dark_oak_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakTrapdoorTop() {
            return get("models/block/dark_oak_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> darkPrismarine() {
            return get("models/block/dark_prismarine.json");
        }

        @Override
        public @Nullable Resource<Model> darkPrismarineSlab() {
            return get("models/block/dark_prismarine_slab.json");
        }

        @Override
        public @Nullable Resource<Model> darkPrismarineSlabTop() {
            return get("models/block/dark_prismarine_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> darkPrismarineStairs() {
            return get("models/block/dark_prismarine_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> darkPrismarineStairsInner() {
            return get("models/block/dark_prismarine_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> darkPrismarineStairsOuter() {
            return get("models/block/dark_prismarine_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> deadBrainCoralBlock() {
            return get("models/block/dead_brain_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> deadBrainCoralFan() {
            return get("models/block/dead_brain_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadBrainCoralWallFan() {
            return get("models/block/dead_brain_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadBubbleCoralBlock() {
            return get("models/block/dead_bubble_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> deadBubbleCoralFan() {
            return get("models/block/dead_bubble_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadBubbleCoralWallFan() {
            return get("models/block/dead_bubble_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadFireCoralBlock() {
            return get("models/block/dead_fire_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> deadFireCoralFan() {
            return get("models/block/dead_fire_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadFireCoralWallFan() {
            return get("models/block/dead_fire_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadHornCoralBlock() {
            return get("models/block/dead_horn_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> deadHornCoralFan() {
            return get("models/block/dead_horn_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadHornCoralWallFan() {
            return get("models/block/dead_horn_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadSeaPickle() {
            return get("models/block/dead_sea_pickle.json");
        }

        @Override
        public @Nullable Resource<Model> deadTubeCoralBlock() {
            return get("models/block/dead_tube_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> deadTubeCoralFan() {
            return get("models/block/dead_tube_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadTubeCoralWallFan() {
            return get("models/block/dead_tube_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> detectorRailOn() {
            return get("models/block/detector_rail_on.json");
        }

        @Override
        public @Nullable Resource<Model> detectorRailOnRaisedNe() {
            return get("models/block/detector_rail_on_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> detectorRailOnRaisedSw() {
            return get("models/block/detector_rail_on_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> driedKelpBlock() {
            return get("models/block/dried_kelp_block.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBricks() {
            return get("models/block/end_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> fireCoral() {
            return get("models/block/fire_coral.json");
        }

        @Override
        public @Nullable Resource<Model> fireCoralBlock() {
            return get("models/block/fire_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> fireCoralFan() {
            return get("models/block/fire_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> fireCoralWallFan() {
            return get("models/block/fire_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> fourDeadSeaPickles() {
            return get("models/block/four_dead_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> fourSeaPickles() {
            return get("models/block/four_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> fourSlightlyCrackedTurtleEggs() {
            return get("models/block/four_slightly_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> fourTurtleEggs() {
            return get("models/block/four_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> fourVeryCrackedTurtleEggs() {
            return get("models/block/four_very_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> furnaceOn() {
            return get("models/block/furnace_on.json");
        }

        @Override
        public @Nullable Resource<Model> grass() {
            return get("models/block/short_grass.json");
        }

        @Override
        public @Nullable Resource<Model> grassBlockSnow() {
            return get("models/block/grass_block_snow.json");
        }

        @Override
        public @Nullable Resource<Model> grayShulkerBox() {
            return get("models/block/gray_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> greenShulkerBox() {
            return get("models/block/green_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> heavyWeightedPressurePlateDown() {
            return get("models/block/heavy_weighted_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> hornCoral() {
            return get("models/block/horn_coral.json");
        }

        @Override
        public @Nullable Resource<Model> hornCoralBlock() {
            return get("models/block/horn_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> hornCoralFan() {
            return get("models/block/horn_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> hornCoralWallFan() {
            return get("models/block/horn_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleButton() {
            return get("models/block/jungle_button.json");
        }

        @Override
        public @Nullable Resource<Model> jungleButtonInventory() {
            return get("models/block/jungle_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> jungleButtonPressed() {
            return get("models/block/jungle_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleFenceGate() {
            return get("models/block/jungle_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> jungleFenceGateWall() {
            return get("models/block/jungle_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> jungleFenceGateWallOpen() {
            return get("models/block/jungle_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> junglePressurePlate() {
            return get("models/block/jungle_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> junglePressurePlateDown() {
            return get("models/block/jungle_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> jungleSlabTop() {
            return get("models/block/jungle_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> jungleStairsInner() {
            return get("models/block/jungle_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> jungleStairsOuter() {
            return get("models/block/jungle_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> jungleTrapdoorBottom() {
            return get("models/block/jungle_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> jungleTrapdoorOpen() {
            return get("models/block/jungle_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> jungleTrapdoorTop() {
            return get("models/block/jungle_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> kelp() {
            return get("models/block/kelp.json");
        }

        @Override
        public @Nullable Resource<Model> kelpPlant() {
            return get("models/block/kelp_plant.json");
        }

        @Override
        public @Nullable Resource<Model> largeFernBottom() {
            return get("models/block/large_fern_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> largeFernTop() {
            return get("models/block/large_fern_top.json");
        }

        @Override
        public @Nullable Resource<Model> leverOn() {
            return get("models/block/lever_on.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueShulkerBox() {
            return get("models/block/light_blue_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayConcrete() {
            return get("models/block/light_gray_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayConcretePowder() {
            return get("models/block/light_gray_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayGlazedTerracotta() {
            return get("models/block/light_gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayShulkerBox() {
            return get("models/block/light_gray_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayStainedGlassPaneNoside() {
            return get("models/block/light_gray_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayStainedGlassPaneNosideAlt() {
            return get("models/block/light_gray_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayStainedGlassPanePost() {
            return get("models/block/light_gray_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayStainedGlassPaneSide() {
            return get("models/block/light_gray_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayStainedGlassPaneSideAlt() {
            return get("models/block/light_gray_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> lightWeightedPressurePlateDown() {
            return get("models/block/light_weighted_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> lilacBottom() {
            return get("models/block/lilac_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> lilacTop() {
            return get("models/block/lilac_top.json");
        }

        @Override
        public @Nullable Resource<Model> limeShulkerBox() {
            return get("models/block/lime_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> magentaShulkerBox() {
            return get("models/block/magenta_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> magmaBlock() {
            return get("models/block/magma_block.json");
        }

        @Override
        public @Nullable Resource<Model> melonStemStage0() {
            return get("models/block/melon_stem_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> melonStemStage1() {
            return get("models/block/melon_stem_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> melonStemStage2() {
            return get("models/block/melon_stem_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> melonStemStage3() {
            return get("models/block/melon_stem_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> melonStemStage4() {
            return get("models/block/melon_stem_stage4.json");
        }

        @Override
        public @Nullable Resource<Model> melonStemStage5() {
            return get("models/block/melon_stem_stage5.json");
        }

        @Override
        public @Nullable Resource<Model> melonStemStage6() {
            return get("models/block/melon_stem_stage6.json");
        }

        @Override
        public @Nullable Resource<Model> melonStemStage7() {
            return get("models/block/melon_stem_stage7.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneWallInventory() {
            return get("models/block/mossy_cobblestone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> mushroomBlockInside() {
            return get("models/block/mushroom_block_inside.json");
        }

        @Override
        public @Nullable Resource<Model> mushroomStemInventory() {
            return get("models/block/mushroom_stem_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickSlabTop() {
            return get("models/block/nether_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickStairsInner() {
            return get("models/block/nether_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickStairsOuter() {
            return get("models/block/nether_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> netherPortalEw() {
            return get("models/block/nether_portal_ew.json");
        }

        @Override
        public @Nullable Resource<Model> netherPortalNs() {
            return get("models/block/nether_portal_ns.json");
        }

        @Override
        public @Nullable Resource<Model> oakButtonInventory() {
            return get("models/block/oak_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> oakButtonPressed() {
            return get("models/block/oak_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakFenceGateWall() {
            return get("models/block/oak_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> oakFenceGateWallOpen() {
            return get("models/block/oak_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> oakPressurePlateDown() {
            return get("models/block/oak_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> oakSlabTop() {
            return get("models/block/oak_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> oakStairsInner() {
            return get("models/block/oak_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> oakStairsOuter() {
            return get("models/block/oak_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> oakTrapdoorBottom() {
            return get("models/block/oak_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> oakTrapdoorOpen() {
            return get("models/block/oak_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> oakTrapdoorTop() {
            return get("models/block/oak_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> observerOn() {
            return get("models/block/observer_on.json");
        }

        @Override
        public @Nullable Resource<Model> orangeShulkerBox() {
            return get("models/block/orange_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> peonyBottom() {
            return get("models/block/peony_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> peonyTop() {
            return get("models/block/peony_top.json");
        }

        @Override
        public @Nullable Resource<Model> petrifiedOakSlabTop() {
            return get("models/block/petrified_oak_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> pinkShulkerBox() {
            return get("models/block/pink_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> pistonBase() {
            return get("models/block/piston_base.json");
        }

        @Override
        public @Nullable Resource<Model> pistonInventory() {
            return get("models/block/piston_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> polishedAndesite() {
            return get("models/block/polished_andesite.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDiorite() {
            return get("models/block/polished_diorite.json");
        }

        @Override
        public @Nullable Resource<Model> polishedGranite() {
            return get("models/block/polished_granite.json");
        }

        @Override
        public @Nullable Resource<Model> pottedAllium() {
            return get("models/block/potted_allium.json");
        }

        @Override
        public @Nullable Resource<Model> pottedAzureBluet() {
            return get("models/block/potted_azure_bluet.json");
        }

        @Override
        public @Nullable Resource<Model> pottedBlueOrchid() {
            return get("models/block/potted_blue_orchid.json");
        }

        @Override
        public @Nullable Resource<Model> pottedOrangeTulip() {
            return get("models/block/potted_orange_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> pottedOxeyeDaisy() {
            return get("models/block/potted_oxeye_daisy.json");
        }

        @Override
        public @Nullable Resource<Model> pottedPinkTulip() {
            return get("models/block/potted_pink_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> pottedRedTulip() {
            return get("models/block/potted_red_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> pottedWhiteTulip() {
            return get("models/block/potted_white_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> poweredRailOn() {
            return get("models/block/powered_rail_on.json");
        }

        @Override
        public @Nullable Resource<Model> poweredRailOnRaisedNe() {
            return get("models/block/powered_rail_on_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> poweredRailOnRaisedSw() {
            return get("models/block/powered_rail_on_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> poweredRailRaisedNe() {
            return get("models/block/powered_rail_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> poweredRailRaisedSw() {
            return get("models/block/powered_rail_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> prismarine() {
            return get("models/block/prismarine.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineBrickSlab() {
            return get("models/block/prismarine_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineBrickSlabTop() {
            return get("models/block/prismarine_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineBrickStairs() {
            return get("models/block/prismarine_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineBrickStairsInner() {
            return get("models/block/prismarine_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineBrickStairsOuter() {
            return get("models/block/prismarine_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineSlab() {
            return get("models/block/prismarine_slab.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineSlabTop() {
            return get("models/block/prismarine_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineStairs() {
            return get("models/block/prismarine_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineStairsInner() {
            return get("models/block/prismarine_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineStairsOuter() {
            return get("models/block/prismarine_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemStage0() {
            return get("models/block/pumpkin_stem_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemStage1() {
            return get("models/block/pumpkin_stem_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemStage2() {
            return get("models/block/pumpkin_stem_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemStage3() {
            return get("models/block/pumpkin_stem_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemStage4() {
            return get("models/block/pumpkin_stem_stage4.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemStage5() {
            return get("models/block/pumpkin_stem_stage5.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemStage6() {
            return get("models/block/pumpkin_stem_stage6.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemStage7() {
            return get("models/block/pumpkin_stem_stage7.json");
        }

        @Override
        public @Nullable Resource<Model> purpleShulkerBox() {
            return get("models/block/purple_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> purpurPillar() {
            return get("models/block/purpur_pillar.json");
        }

        @Override
        public @Nullable Resource<Model> purpurSlab() {
            return get("models/block/purpur_slab.json");
        }

        @Override
        public @Nullable Resource<Model> purpurSlabTop() {
            return get("models/block/purpur_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> purpurStairsInner() {
            return get("models/block/purpur_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> purpurStairsOuter() {
            return get("models/block/purpur_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> quartzSlabTop() {
            return get("models/block/quartz_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> quartzStairsInner() {
            return get("models/block/quartz_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> quartzStairsOuter() {
            return get("models/block/quartz_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> railCorner() {
            return get("models/block/rail_corner.json");
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockInventory() {
            return get("models/block/red_mushroom_block_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBricks() {
            return get("models/block/red_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstone() {
            return get("models/block/red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneSlab() {
            return get("models/block/red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneSlabTop() {
            return get("models/block/red_sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneStairsInner() {
            return get("models/block/red_sandstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneStairsOuter() {
            return get("models/block/red_sandstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> redShulkerBox() {
            return get("models/block/red_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneDustDot() {
            return get("models/block/redstone_dust_dot.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneDustSide() {
            return get("models/block/redstone_dust_side.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneDustSide0() {
            return get("models/block/redstone_dust_side0.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneDustSide1() {
            return get("models/block/redstone_dust_side1.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneDustSideAlt() {
            return get("models/block/redstone_dust_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneDustSideAlt0() {
            return get("models/block/redstone_dust_side_alt0.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneDustSideAlt1() {
            return get("models/block/redstone_dust_side_alt1.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneDustUp() {
            return get("models/block/redstone_dust_up.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneLampOn() {
            return get("models/block/redstone_lamp_on.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneOreOn() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneTorchOff() {
            return get("models/block/redstone_torch_off.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneWallTorchOff() {
            return get("models/block/redstone_wall_torch_off.json");
        }

        @Override
        public @Nullable Resource<Model> repeater1tickLocked() {
            return get("models/block/repeater_1tick_locked.json");
        }

        @Override
        public @Nullable Resource<Model> repeater1tickOn() {
            return get("models/block/repeater_1tick_on.json");
        }

        @Override
        public @Nullable Resource<Model> repeater1tickOnLocked() {
            return get("models/block/repeater_1tick_on_locked.json");
        }

        @Override
        public @Nullable Resource<Model> repeater2tickLocked() {
            return get("models/block/repeater_2tick_locked.json");
        }

        @Override
        public @Nullable Resource<Model> repeater2tickOn() {
            return get("models/block/repeater_2tick_on.json");
        }

        @Override
        public @Nullable Resource<Model> repeater2tickOnLocked() {
            return get("models/block/repeater_2tick_on_locked.json");
        }

        @Override
        public @Nullable Resource<Model> repeater3tickLocked() {
            return get("models/block/repeater_3tick_locked.json");
        }

        @Override
        public @Nullable Resource<Model> repeater3tickOn() {
            return get("models/block/repeater_3tick_on.json");
        }

        @Override
        public @Nullable Resource<Model> repeater3tickOnLocked() {
            return get("models/block/repeater_3tick_on_locked.json");
        }

        @Override
        public @Nullable Resource<Model> repeater4tickLocked() {
            return get("models/block/repeater_4tick_locked.json");
        }

        @Override
        public @Nullable Resource<Model> repeater4tickOn() {
            return get("models/block/repeater_4tick_on.json");
        }

        @Override
        public @Nullable Resource<Model> repeater4tickOnLocked() {
            return get("models/block/repeater_4tick_on_locked.json");
        }

        @Override
        public @Nullable Resource<Model> roseBushBottom() {
            return get("models/block/rose_bush_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> roseBushTop() {
            return get("models/block/rose_bush_top.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneSlabTop() {
            return get("models/block/sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneStairsInner() {
            return get("models/block/sandstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneStairsOuter() {
            return get("models/block/sandstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> seaPickle() {
            return get("models/block/sea_pickle.json");
        }

        @Override
        public @Nullable Resource<Model> seagrass() {
            return get("models/block/seagrass.json");
        }

        @Override
        public @Nullable Resource<Model> shulkerBox() {
            return get("models/block/shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> sign() {
            return get("models/block/oak_sign.json");
        }

        @Override
        public @Nullable Resource<Model> skull() {
            return get("models/block/skull.json");
        }

        @Override
        public @Nullable Resource<Model> slab() {
            return get("models/block/slab.json");
        }

        @Override
        public @Nullable Resource<Model> slabTop() {
            return get("models/block/slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> slightlyCrackedTurtleEgg() {
            return get("models/block/slightly_cracked_turtle_egg.json");
        }

        @Override
        public @Nullable Resource<Model> smoothRedSandstone() {
            return get("models/block/smooth_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> spruceButton() {
            return get("models/block/spruce_button.json");
        }

        @Override
        public @Nullable Resource<Model> spruceButtonInventory() {
            return get("models/block/spruce_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> spruceButtonPressed() {
            return get("models/block/spruce_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceFenceGate() {
            return get("models/block/spruce_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> spruceFenceGateWall() {
            return get("models/block/spruce_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> spruceFenceGateWallOpen() {
            return get("models/block/spruce_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> sprucePressurePlate() {
            return get("models/block/spruce_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> sprucePressurePlateDown() {
            return get("models/block/spruce_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> spruceSlabTop() {
            return get("models/block/spruce_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> spruceStairsInner() {
            return get("models/block/spruce_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> spruceStairsOuter() {
            return get("models/block/spruce_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> spruceTrapdoorBottom() {
            return get("models/block/spruce_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> spruceTrapdoorOpen() {
            return get("models/block/spruce_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> spruceTrapdoorTop() {
            return get("models/block/spruce_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> stickyPistonInventory() {
            return get("models/block/sticky_piston_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickSlabTop() {
            return get("models/block/stone_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickStairsInner() {
            return get("models/block/stone_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickStairsOuter() {
            return get("models/block/stone_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> stoneSlab() {
            return get("models/block/stone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> stoneSlabDouble() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> stoneSlabTop() {
            return get("models/block/stone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> strippedAcaciaLog() {
            return get("models/block/stripped_acacia_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedAcaciaWood() {
            return get("models/block/stripped_acacia_wood.json");
        }

        @Override
        public @Nullable Resource<Model> strippedBirchLog() {
            return get("models/block/stripped_birch_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedBirchWood() {
            return get("models/block/stripped_birch_wood.json");
        }

        @Override
        public @Nullable Resource<Model> strippedDarkOakLog() {
            return get("models/block/stripped_dark_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedDarkOakWood() {
            return get("models/block/stripped_dark_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> strippedJungleLog() {
            return get("models/block/stripped_jungle_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedJungleWood() {
            return get("models/block/stripped_jungle_wood.json");
        }

        @Override
        public @Nullable Resource<Model> strippedOakLog() {
            return get("models/block/stripped_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedOakWood() {
            return get("models/block/stripped_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> strippedSpruceLog() {
            return get("models/block/stripped_spruce_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedSpruceWood() {
            return get("models/block/stripped_spruce_wood.json");
        }

        @Override
        public @Nullable Resource<Model> sunflowerBottom() {
            return get("models/block/sunflower_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> sunflowerTop() {
            return get("models/block/sunflower_top.json");
        }

        @Override
        public @Nullable Resource<Model> tallGrassBottom() {
            return get("models/block/tall_grass_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> tallGrassTop() {
            return get("models/block/tall_grass_top.json");
        }

        @Override
        public @Nullable Resource<Model> tallSeagrassBottom() {
            return get("models/block/tall_seagrass_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> tallSeagrassTop() {
            return get("models/block/tall_seagrass_top.json");
        }

        @Override
        public @Nullable Resource<Model> templateFarmland() {
            return get("models/block/template_farmland.json");
        }

        @Override
        public @Nullable Resource<Model> templateFenceGate() {
            return get("models/block/template_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> templateFenceGateOpen() {
            return get("models/block/template_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> templateFenceGateWall() {
            return get("models/block/template_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> templateFenceGateWallOpen() {
            return get("models/block/template_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> templateGlassPaneNoside() {
            return get("models/block/template_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> templateGlassPaneNosideAlt() {
            return get("models/block/template_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> templateGlassPanePost() {
            return get("models/block/template_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> templateGlassPaneSide() {
            return get("models/block/template_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> templateGlassPaneSideAlt() {
            return get("models/block/template_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> templateGlazedTerracotta() {
            return get("models/block/template_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> templateOrientableTrapdoorBottom() {
            return get("models/block/template_orientable_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> templateOrientableTrapdoorOpen() {
            return get("models/block/template_orientable_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> templateOrientableTrapdoorTop() {
            return get("models/block/template_orientable_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> templatePiston() {
            return get("models/block/template_piston.json");
        }

        @Override
        public @Nullable Resource<Model> templatePistonHead() {
            return get("models/block/template_piston_head.json");
        }

        @Override
        public @Nullable Resource<Model> templatePistonHeadShort() {
            return get("models/block/template_piston_head_short.json");
        }

        @Override
        public @Nullable Resource<Model> templateRailRaisedNe() {
            return get("models/block/template_rail_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> templateRailRaisedSw() {
            return get("models/block/template_rail_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> templateTorch() {
            return get("models/block/template_torch.json");
        }

        @Override
        public @Nullable Resource<Model> templateTrapdoorBottom() {
            return get("models/block/template_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> templateTrapdoorOpen() {
            return get("models/block/template_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> templateTrapdoorTop() {
            return get("models/block/template_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> templateWallPost() {
            return get("models/block/template_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> templateWallSide() {
            return get("models/block/template_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> threeDeadSeaPickles() {
            return get("models/block/three_dead_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> threeSeaPickles() {
            return get("models/block/three_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> threeSlightlyCrackedTurtleEggs() {
            return get("models/block/three_slightly_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> threeTurtleEggs() {
            return get("models/block/three_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> threeVeryCrackedTurtleEggs() {
            return get("models/block/three_very_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireHookAttachedOn() {
            return get("models/block/tripwire_hook_attached_on.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireHookOn() {
            return get("models/block/tripwire_hook_on.json");
        }

        @Override
        public @Nullable Resource<Model> tubeCoral() {
            return get("models/block/tube_coral.json");
        }

        @Override
        public @Nullable Resource<Model> tubeCoralBlock() {
            return get("models/block/tube_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> tubeCoralFan() {
            return get("models/block/tube_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> tubeCoralWallFan() {
            return get("models/block/tube_coral_wall_fan.json");
        }

        @Override
        public @Nullable Resource<Model> turtleEgg() {
            return get("models/block/turtle_egg.json");
        }

        @Override
        public @Nullable Resource<Model> twoDeadSeaPickles() {
            return get("models/block/two_dead_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> twoSeaPickles() {
            return get("models/block/two_sea_pickles.json");
        }

        @Override
        public @Nullable Resource<Model> twoSlightlyCrackedTurtleEggs() {
            return get("models/block/two_slightly_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> twoTurtleEggs() {
            return get("models/block/two_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> twoVeryCrackedTurtleEggs() {
            return get("models/block/two_very_cracked_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> veryCrackedTurtleEgg() {
            return get("models/block/very_cracked_turtle_egg.json");
        }

        @Override
        public @Nullable Resource<Model> wetSponge() {
            return get("models/block/wet_sponge.json");
        }

        @Override
        public @Nullable Resource<Model> whiteShulkerBox() {
            return get("models/block/white_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> yellowShulkerBox() {
            return get("models/block/yellow_shulker_box.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1120PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaButton() {
            return get("models/item/acacia_button.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaPressurePlate() {
            return get("models/item/acacia_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaTrapdoor() {
            return get("models/item/acacia_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaWood() {
            return get("models/item/acacia_wood.json");
        }

        @Override
        public @Nullable Resource<Model> air() {
            return get("models/item/air.json");
        }

        @Override
        public @Nullable Resource<Model> birchButton() {
            return get("models/item/birch_button.json");
        }

        @Override
        public @Nullable Resource<Model> birchPressurePlate() {
            return get("models/item/birch_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> birchTrapdoor() {
            return get("models/item/birch_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> birchWood() {
            return get("models/item/birch_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blackBanner() {
            return get("models/item/black_banner.json");
        }

        @Override
        public @Nullable Resource<Model> blackBed() {
            return get("models/item/black_bed.json");
        }

        @Override
        public @Nullable Resource<Model> blueBanner() {
            return get("models/item/blue_banner.json");
        }

        @Override
        public @Nullable Resource<Model> blueBed() {
            return get("models/item/blue_bed.json");
        }

        @Override
        public @Nullable Resource<Model> blueIce() {
            return get("models/item/blue_ice.json");
        }

        @Override
        public @Nullable Resource<Model> brainCoral() {
            return get("models/item/brain_coral.json");
        }

        @Override
        public @Nullable Resource<Model> brainCoralBlock() {
            return get("models/item/brain_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> brainCoralFan() {
            return get("models/item/brain_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> brainCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownBanner() {
            return get("models/item/brown_banner.json");
        }

        @Override
        public @Nullable Resource<Model> brownBed() {
            return get("models/item/brown_bed.json");
        }

        @Override
        public @Nullable Resource<Model> bubbleCoral() {
            return get("models/item/bubble_coral.json");
        }

        @Override
        public @Nullable Resource<Model> bubbleCoralBlock() {
            return get("models/item/bubble_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> bubbleCoralFan() {
            return get("models/item/bubble_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> bubbleCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cactusGreen() {
            return get("models/item/green_dye.json");
        }

        @Override
        public @Nullable Resource<Model> codBucket() {
            return get("models/item/cod_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> codSpawnEgg() {
            return get("models/item/cod_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> conduit() {
            return get("models/item/conduit.json");
        }

        @Override
        public @Nullable Resource<Model> cutRedSandstone() {
            return get("models/item/cut_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> cyanBanner() {
            return get("models/item/cyan_banner.json");
        }

        @Override
        public @Nullable Resource<Model> cyanBed() {
            return get("models/item/cyan_bed.json");
        }

        @Override
        public @Nullable Resource<Model> dandelionYellow() {
            return get("models/item/yellow_dye.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakButton() {
            return get("models/item/dark_oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakPressurePlate() {
            return get("models/item/dark_oak_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakTrapdoor() {
            return get("models/item/dark_oak_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakWood() {
            return get("models/item/dark_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> darkPrismarineSlab() {
            return get("models/item/dark_prismarine_slab.json");
        }

        @Override
        public @Nullable Resource<Model> darkPrismarineStairs() {
            return get("models/item/dark_prismarine_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> deadBrainCoralBlock() {
            return get("models/item/dead_brain_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> deadBrainCoralFan() {
            return get("models/item/dead_brain_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadBrainCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> deadBubbleCoralBlock() {
            return get("models/item/dead_bubble_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> deadBubbleCoralFan() {
            return get("models/item/dead_bubble_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadBubbleCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> deadFireCoralBlock() {
            return get("models/item/dead_fire_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> deadFireCoralFan() {
            return get("models/item/dead_fire_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadFireCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> deadHornCoralBlock() {
            return get("models/item/dead_horn_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> deadHornCoralFan() {
            return get("models/item/dead_horn_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadHornCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> deadTubeCoralBlock() {
            return get("models/item/dead_tube_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> deadTubeCoralFan() {
            return get("models/item/dead_tube_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> deadTubeCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> debugStick() {
            return get("models/item/debug_stick.json");
        }

        @Override
        public @Nullable Resource<Model> dolphinSpawnEgg() {
            return get("models/item/dolphin_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> donkeySpawnEgg() {
            return get("models/item/donkey_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> dragonHead() {
            return get("models/item/dragon_head.json");
        }

        @Override
        public @Nullable Resource<Model> driedKelp() {
            return get("models/item/dried_kelp.json");
        }

        @Override
        public @Nullable Resource<Model> driedKelpBlock() {
            return get("models/item/dried_kelp_block.json");
        }

        @Override
        public @Nullable Resource<Model> drownedSpawnEgg() {
            return get("models/item/drowned_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> elderGuardianSpawnEgg() {
            return get("models/item/elder_guardian_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBricks() {
            return get("models/item/end_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> endermiteSpawnEgg() {
            return get("models/item/endermite_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> evokerSpawnEgg() {
            return get("models/item/evoker_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> fireCoral() {
            return get("models/item/fire_coral.json");
        }

        @Override
        public @Nullable Resource<Model> fireCoralBlock() {
            return get("models/item/fire_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> fireCoralFan() {
            return get("models/item/fire_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> fireCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grass() {
            return get("models/item/short_grass.json");
        }

        @Override
        public @Nullable Resource<Model> grayBanner() {
            return get("models/item/gray_banner.json");
        }

        @Override
        public @Nullable Resource<Model> grayBed() {
            return get("models/item/gray_bed.json");
        }

        @Override
        public @Nullable Resource<Model> greenBanner() {
            return get("models/item/green_banner.json");
        }

        @Override
        public @Nullable Resource<Model> greenBed() {
            return get("models/item/green_bed.json");
        }

        @Override
        public @Nullable Resource<Model> guardianSpawnEgg() {
            return get("models/item/guardian_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> heartOfTheSea() {
            return get("models/item/heart_of_the_sea.json");
        }

        @Override
        public @Nullable Resource<Model> hornCoral() {
            return get("models/item/horn_coral.json");
        }

        @Override
        public @Nullable Resource<Model> hornCoralBlock() {
            return get("models/item/horn_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> hornCoralFan() {
            return get("models/item/horn_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> hornCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> huskSpawnEgg() {
            return get("models/item/husk_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> jungleButton() {
            return get("models/item/jungle_button.json");
        }

        @Override
        public @Nullable Resource<Model> junglePressurePlate() {
            return get("models/item/jungle_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> jungleTrapdoor() {
            return get("models/item/jungle_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> jungleWood() {
            return get("models/item/jungle_wood.json");
        }

        @Override
        public @Nullable Resource<Model> kelp() {
            return get("models/item/kelp.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueBanner() {
            return get("models/item/light_blue_banner.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueBed() {
            return get("models/item/light_blue_bed.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayBanner() {
            return get("models/item/light_gray_banner.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayBed() {
            return get("models/item/light_gray_bed.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayConcrete() {
            return get("models/item/light_gray_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayConcretePowder() {
            return get("models/item/light_gray_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayGlazedTerracotta() {
            return get("models/item/light_gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayShulkerBox() {
            return get("models/item/light_gray_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> limeBanner() {
            return get("models/item/lime_banner.json");
        }

        @Override
        public @Nullable Resource<Model> limeBed() {
            return get("models/item/lime_bed.json");
        }

        @Override
        public @Nullable Resource<Model> lingeringPotion() {
            return get("models/item/lingering_potion.json");
        }

        @Override
        public @Nullable Resource<Model> llamaSpawnEgg() {
            return get("models/item/llama_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> magentaBanner() {
            return get("models/item/magenta_banner.json");
        }

        @Override
        public @Nullable Resource<Model> magentaBed() {
            return get("models/item/magenta_bed.json");
        }

        @Override
        public @Nullable Resource<Model> magmaBlock() {
            return get("models/item/magma_block.json");
        }

        @Override
        public @Nullable Resource<Model> muleSpawnEgg() {
            return get("models/item/mule_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> mushroomStem() {
            return get("models/item/mushroom_stem.json");
        }

        @Override
        public @Nullable Resource<Model> nautilusShell() {
            return get("models/item/nautilus_shell.json");
        }

        @Override
        public @Nullable Resource<Model> oakWood() {
            return get("models/item/oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> orangeBanner() {
            return get("models/item/orange_banner.json");
        }

        @Override
        public @Nullable Resource<Model> orangeBed() {
            return get("models/item/orange_bed.json");
        }

        @Override
        public @Nullable Resource<Model> parrotSpawnEgg() {
            return get("models/item/parrot_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> phantomMembrane() {
            return get("models/item/phantom_membrane.json");
        }

        @Override
        public @Nullable Resource<Model> phantomSpawnEgg() {
            return get("models/item/phantom_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> pinkBanner() {
            return get("models/item/pink_banner.json");
        }

        @Override
        public @Nullable Resource<Model> pinkBed() {
            return get("models/item/pink_bed.json");
        }

        @Override
        public @Nullable Resource<Model> polarBearSpawnEgg() {
            return get("models/item/polar_bear_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> polishedAndesite() {
            return get("models/item/polished_andesite.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDiorite() {
            return get("models/item/polished_diorite.json");
        }

        @Override
        public @Nullable Resource<Model> polishedGranite() {
            return get("models/item/polished_granite.json");
        }

        @Override
        public @Nullable Resource<Model> poppedChorusFruit() {
            return get("models/item/popped_chorus_fruit.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineBrickSlab() {
            return get("models/item/prismarine_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineBrickStairs() {
            return get("models/item/prismarine_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineSlab() {
            return get("models/item/prismarine_slab.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineStairs() {
            return get("models/item/prismarine_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> pufferfishBucket() {
            return get("models/item/pufferfish_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> pufferfishSpawnEgg() {
            return get("models/item/pufferfish_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> purpleBanner() {
            return get("models/item/purple_banner.json");
        }

        @Override
        public @Nullable Resource<Model> purpleBed() {
            return get("models/item/purple_bed.json");
        }

        @Override
        public @Nullable Resource<Model> rabbitSpawnEgg() {
            return get("models/item/rabbit_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> redBanner() {
            return get("models/item/red_banner.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBricks() {
            return get("models/item/red_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> roseRed() {
            return get("models/item/red_dye.json");
        }

        @Override
        public @Nullable Resource<Model> salmonBucket() {
            return get("models/item/salmon_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> salmonSpawnEgg() {
            return get("models/item/salmon_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> scute() {
            return get("models/item/turtle_scute.json");
        }

        @Override
        public @Nullable Resource<Model> seaPickle() {
            return get("models/item/sea_pickle.json");
        }

        @Override
        public @Nullable Resource<Model> seagrass() {
            return get("models/item/seagrass.json");
        }

        @Override
        public @Nullable Resource<Model> shulkerSpawnEgg() {
            return get("models/item/shulker_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> skeletonHorseSpawnEgg() {
            return get("models/item/skeleton_horse_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> slimeBlock() {
            return get("models/item/slime_block.json");
        }

        @Override
        public @Nullable Resource<Model> smoothQuartz() {
            return get("models/item/smooth_quartz.json");
        }

        @Override
        public @Nullable Resource<Model> smoothStone() {
            return get("models/item/smooth_stone.json");
        }

        @Override
        public @Nullable Resource<Model> splashPotion() {
            return get("models/item/splash_potion.json");
        }

        @Override
        public @Nullable Resource<Model> spruceButton() {
            return get("models/item/spruce_button.json");
        }

        @Override
        public @Nullable Resource<Model> sprucePressurePlate() {
            return get("models/item/spruce_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> spruceTrapdoor() {
            return get("models/item/spruce_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> spruceWood() {
            return get("models/item/spruce_wood.json");
        }

        @Override
        public @Nullable Resource<Model> straySpawnEgg() {
            return get("models/item/stray_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> strippedAcaciaLog() {
            return get("models/item/stripped_acacia_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedAcaciaWood() {
            return get("models/item/stripped_acacia_wood.json");
        }

        @Override
        public @Nullable Resource<Model> strippedBirchLog() {
            return get("models/item/stripped_birch_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedBirchWood() {
            return get("models/item/stripped_birch_wood.json");
        }

        @Override
        public @Nullable Resource<Model> strippedDarkOakLog() {
            return get("models/item/stripped_dark_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedDarkOakWood() {
            return get("models/item/stripped_dark_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> strippedJungleLog() {
            return get("models/item/stripped_jungle_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedJungleWood() {
            return get("models/item/stripped_jungle_wood.json");
        }

        @Override
        public @Nullable Resource<Model> strippedOakLog() {
            return get("models/item/stripped_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedOakWood() {
            return get("models/item/stripped_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> strippedSpruceLog() {
            return get("models/item/stripped_spruce_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedSpruceWood() {
            return get("models/item/stripped_spruce_wood.json");
        }

        @Override
        public @Nullable Resource<Model> templateBanner() {
            return get("models/item/template_banner.json");
        }

        @Override
        public @Nullable Resource<Model> templateBed() {
            return get("models/item/template_bed.json");
        }

        @Override
        public @Nullable Resource<Model> templateShulkerBox() {
            return get("models/item/template_shulker_box.json");
        }

        @Override
        public @Nullable Resource<Model> templateSkull() {
            return get("models/item/template_skull.json");
        }

        @Override
        public @Nullable Resource<Model> templateSpawnEgg() {
            return get("models/item/template_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> totemOfUndying() {
            return get("models/item/totem_of_undying.json");
        }

        @Override
        public @Nullable Resource<Model> trident() {
            return get("models/item/trident.json");
        }

        @Override
        public @Nullable Resource<Model> tridentInHand() {
            return get("models/item/trident_in_hand.json");
        }

        @Override
        public @Nullable Resource<Model> tridentThrowing() {
            return get("models/item/trident_throwing.json");
        }

        @Override
        public @Nullable Resource<Model> tropicalFishBucket() {
            return get("models/item/tropical_fish_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> tropicalFishSpawnEgg() {
            return get("models/item/tropical_fish_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> tubeCoral() {
            return get("models/item/tube_coral.json");
        }

        @Override
        public @Nullable Resource<Model> tubeCoralBlock() {
            return get("models/item/tube_coral_block.json");
        }

        @Override
        public @Nullable Resource<Model> tubeCoralFan() {
            return get("models/item/tube_coral_fan.json");
        }

        @Override
        public @Nullable Resource<Model> tubeCoralWallFan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> turtleEgg() {
            return get("models/item/turtle_egg.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmet() {
            return get("models/item/turtle_helmet.json");
        }

        @Override
        public @Nullable Resource<Model> turtleSpawnEgg() {
            return get("models/item/turtle_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> vexSpawnEgg() {
            return get("models/item/vex_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> vindicatorSpawnEgg() {
            return get("models/item/vindicator_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> wetSponge() {
            return get("models/item/wet_sponge.json");
        }

        @Override
        public @Nullable Resource<Model> whiteBanner() {
            return get("models/item/white_banner.json");
        }

        @Override
        public @Nullable Resource<Model> whiteBed() {
            return get("models/item/white_bed.json");
        }

        @Override
        public @Nullable Resource<Model> witherSkeletonSpawnEgg() {
            return get("models/item/wither_skeleton_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> yellowBanner() {
            return get("models/item/yellow_banner.json");
        }

        @Override
        public @Nullable Resource<Model> yellowBed() {
            return get("models/item/yellow_bed.json");
        }

        @Override
        public @Nullable Resource<Model> zombieHorseSpawnEgg() {
            return get("models/item/zombie_horse_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> zombiePigmanSpawnEgg() {
            return get("models/item/zombified_piglin_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> zombieVillagerSpawnEgg() {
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

    static class ColorsDyeImpl implements ColorsDye {

        @Override
        public @Nullable Color black() {
            return MinecraftColors.resolve("dye/black");
        }

        @Override
        public @Nullable Color blue() {
            return MinecraftColors.resolve("dye/blue");
        }

        @Override
        public @Nullable Color brown() {
            return MinecraftColors.resolve("dye/brown");
        }

        @Override
        public @Nullable Color cyan() {
            return MinecraftColors.resolve("dye/cyan");
        }

        @Override
        public @Nullable Color gray() {
            return MinecraftColors.resolve("dye/gray");
        }

        @Override
        public @Nullable Color green() {
            return MinecraftColors.resolve("dye/green");
        }

        @Override
        public @Nullable Color lightBlue() {
            return MinecraftColors.resolve("dye/light_blue");
        }

        @Override
        public @Nullable Color lightGray() {
            return MinecraftColors.resolve("dye/light_gray");
        }

        @Override
        public @Nullable Color lime() {
            return MinecraftColors.resolve("dye/lime");
        }

        @Override
        public @Nullable Color magenta() {
            return MinecraftColors.resolve("dye/magenta");
        }

        @Override
        public @Nullable Color orange() {
            return MinecraftColors.resolve("dye/orange");
        }

        @Override
        public @Nullable Color pink() {
            return MinecraftColors.resolve("dye/pink");
        }

        @Override
        public @Nullable Color purple() {
            return MinecraftColors.resolve("dye/purple");
        }

        @Override
        public @Nullable Color red() {
            return MinecraftColors.resolve("dye/red");
        }

        @Override
        public @Nullable Color white() {
            return MinecraftColors.resolve("dye/white");
        }

        @Override
        public @Nullable Color yellow() {
            return MinecraftColors.resolve("dye/yellow");
        }

    }

    static class ColorsFireworkImpl implements ColorsFirework {

        @Override
        public @Nullable Color black() {
            return MinecraftColors.resolve("firework/black");
        }

        @Override
        public @Nullable Color blue() {
            return MinecraftColors.resolve("firework/blue");
        }

        @Override
        public @Nullable Color brown() {
            return MinecraftColors.resolve("firework/brown");
        }

        @Override
        public @Nullable Color cyan() {
            return MinecraftColors.resolve("firework/cyan");
        }

        @Override
        public @Nullable Color gray() {
            return MinecraftColors.resolve("firework/gray");
        }

        @Override
        public @Nullable Color green() {
            return MinecraftColors.resolve("firework/green");
        }

        @Override
        public @Nullable Color lightBlue() {
            return MinecraftColors.resolve("firework/light_blue");
        }

        @Override
        public @Nullable Color lightGray() {
            return MinecraftColors.resolve("firework/light_gray");
        }

        @Override
        public @Nullable Color lime() {
            return MinecraftColors.resolve("firework/lime");
        }

        @Override
        public @Nullable Color magenta() {
            return MinecraftColors.resolve("firework/magenta");
        }

        @Override
        public @Nullable Color orange() {
            return MinecraftColors.resolve("firework/orange");
        }

        @Override
        public @Nullable Color pink() {
            return MinecraftColors.resolve("firework/pink");
        }

        @Override
        public @Nullable Color purple() {
            return MinecraftColors.resolve("firework/purple");
        }

        @Override
        public @Nullable Color red() {
            return MinecraftColors.resolve("firework/red");
        }

        @Override
        public @Nullable Color white() {
            return MinecraftColors.resolve("firework/white");
        }

        @Override
        public @Nullable Color yellow() {
            return MinecraftColors.resolve("firework/yellow");
        }

    }

    static class ColorsMapImpl implements ColorsMap {

        @Override
        public @Nullable Color adobe() {
            return MinecraftColors.resolve("map/color_orange");
        }

        @Override
        public @Nullable Color black() {
            return MinecraftColors.resolve("map/color_black");
        }

        @Override
        public @Nullable Color blackTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color blue() {
            return MinecraftColors.resolve("map/color_blue");
        }

        @Override
        public @Nullable Color blueTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color brown() {
            return MinecraftColors.resolve("map/color_brown");
        }

        @Override
        public @Nullable Color brownTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color clay() {
            return MinecraftColors.resolve("map/clay");
        }

        @Override
        public @Nullable Color cyan() {
            return MinecraftColors.resolve("map/color_cyan");
        }

        @Override
        public @Nullable Color cyanTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color diamond() {
            return MinecraftColors.resolve("map/diamond");
        }

        @Override
        public @Nullable Color dirt() {
            return MinecraftColors.resolve("map/dirt");
        }

        @Override
        public @Nullable Color emerald() {
            return MinecraftColors.resolve("map/emerald");
        }

        @Override
        public @Nullable Color foliage() {
            return MinecraftColors.resolve("map/plant");
        }

        @Override
        public @Nullable Color gold() {
            return MinecraftColors.resolve("map/gold");
        }

        @Override
        public @Nullable Color grass() {
            return MinecraftColors.resolve("map/grass");
        }

        @Override
        public @Nullable Color gray() {
            return MinecraftColors.resolve("map/color_gray");
        }

        @Override
        public @Nullable Color grayTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color green() {
            return MinecraftColors.resolve("map/color_green");
        }

        @Override
        public @Nullable Color greenTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color ice() {
            return MinecraftColors.resolve("map/ice");
        }

        @Override
        public @Nullable Color iron() {
            return MinecraftColors.resolve("map/metal");
        }

        @Override
        public @Nullable Color lapis() {
            return MinecraftColors.resolve("map/lapis");
        }

        @Override
        public @Nullable Color lightBlue() {
            return MinecraftColors.resolve("map/color_light_blue");
        }

        @Override
        public @Nullable Color lightBlueTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color lightGray() {
            return null;
        }

        @Override
        public @Nullable Color lightGrayTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color lime() {
            return MinecraftColors.resolve("map/color_light_green");
        }

        @Override
        public @Nullable Color limeTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color magenta() {
            return MinecraftColors.resolve("map/color_magenta");
        }

        @Override
        public @Nullable Color magentaTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color netherrack() {
            return MinecraftColors.resolve("map/nether");
        }

        @Override
        public @Nullable Color obsidian() {
            return MinecraftColors.resolve("map/podzol");
        }

        @Override
        public @Nullable Color orangeTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color pink() {
            return MinecraftColors.resolve("map/color_pink");
        }

        @Override
        public @Nullable Color pinkTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color purple() {
            return MinecraftColors.resolve("map/color_purple");
        }

        @Override
        public @Nullable Color purpleTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color quartz() {
            return MinecraftColors.resolve("map/quartz");
        }

        @Override
        public @Nullable Color red() {
            return MinecraftColors.resolve("map/color_red");
        }

        @Override
        public @Nullable Color redTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color sand() {
            return MinecraftColors.resolve("map/sand");
        }

        @Override
        public @Nullable Color snow() {
            return MinecraftColors.resolve("map/snow");
        }

        @Override
        public @Nullable Color stone() {
            return MinecraftColors.resolve("map/stone");
        }

        @Override
        public @Nullable Color tnt() {
            return MinecraftColors.resolve("map/fire");
        }

        @Override
        public @Nullable Color water() {
            return MinecraftColors.resolve("map/water");
        }

        @Override
        public @Nullable Color whiteTerracotta() {
            return null;
        }

        @Override
        public @Nullable Color wood() {
            return MinecraftColors.resolve("map/wood");
        }

        @Override
        public @Nullable Color wool() {
            return MinecraftColors.resolve("map/wool");
        }

        @Override
        public @Nullable Color yellow() {
            return MinecraftColors.resolve("map/color_yellow");
        }

        @Override
        public @Nullable Color yellowTerracotta() {
            return null;
        }

    }

}
