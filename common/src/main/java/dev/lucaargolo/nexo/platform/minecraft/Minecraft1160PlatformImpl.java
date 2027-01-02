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
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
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

public final class Minecraft1160PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1160Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Tags tags;
    private @Nullable Keys keys;
    private @Nullable Colors colors;

    public Minecraft1160PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.16";
    }

    @Override
    public int dataVersion() {
        return 2566;
    }

    @Override
    public int assetVersion() {
        return 5;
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
        result.put(Feature.Type.BLOCK, buildMap(763, Minecraft1160PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(975, Minecraft1160PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(107, Minecraft1160PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(985, Minecraft1160PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(70, Minecraft1160PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(848, Minecraft1160PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(79, Minecraft1160PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(148, Minecraft1160PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(18, Minecraft1160PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(72, Minecraft1160PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1113, Minecraft1160PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1150PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "ancient_debris", "basalt", "blackstone", "blackstone_slab", "blackstone_stairs", "blackstone_wall", "chain", "chiseled_nether_bricks",
                "chiseled_polished_blackstone", "cracked_nether_bricks", "cracked_polished_blackstone_bricks", "crimson_button", "crimson_door", "crimson_fence", "crimson_fence_gate", "crimson_fungus",
                "crimson_hyphae", "crimson_nylium", "crimson_planks", "crimson_pressure_plate", "crimson_roots", "crimson_sign", "crimson_slab", "crimson_stairs",
                "crimson_stem", "crimson_trapdoor", "crimson_wall_sign", "crying_obsidian", "gilded_blackstone", "lodestone", "nether_gold_ore", "nether_sprouts",
                "netherite_block", "polished_basalt", "polished_blackstone", "polished_blackstone_brick_slab", "polished_blackstone_brick_stairs", "polished_blackstone_brick_wall", "polished_blackstone_bricks", "polished_blackstone_button",
                "polished_blackstone_pressure_plate", "polished_blackstone_slab", "polished_blackstone_stairs", "polished_blackstone_wall", "potted_crimson_fungus", "potted_crimson_roots", "potted_warped_fungus", "potted_warped_roots",
                "quartz_bricks", "respawn_anchor", "shroomlight", "soul_campfire", "soul_fire", "soul_lantern", "soul_soil", "soul_torch",
                "soul_wall_torch", "stripped_crimson_hyphae", "stripped_crimson_stem", "stripped_warped_hyphae", "stripped_warped_stem", "target", "twisting_vines", "twisting_vines_plant",
                "warped_button", "warped_door", "warped_fence", "warped_fence_gate", "warped_fungus", "warped_hyphae", "warped_nylium", "warped_planks",
                "warped_pressure_plate", "warped_roots", "warped_sign", "warped_slab", "warped_stairs", "warped_stem", "warped_trapdoor", "warped_wall_sign",
                "warped_wart_block", "weeping_vines", "weeping_vines_plant"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1150PlatformImpl.applyItemsMap(map);
        removeAll(map, "zombie_pigman_spawn_egg");
        putSame(map,
                "ancient_debris", "basalt", "blackstone", "blackstone_slab", "blackstone_stairs", "blackstone_wall", "chain", "chiseled_nether_bricks",
                "chiseled_polished_blackstone", "cracked_nether_bricks", "cracked_polished_blackstone_bricks", "crimson_button", "crimson_door", "crimson_fence", "crimson_fence_gate", "crimson_fungus",
                "crimson_hyphae", "crimson_nylium", "crimson_planks", "crimson_pressure_plate", "crimson_roots", "crimson_sign", "crimson_slab", "crimson_stairs",
                "crimson_stem", "crimson_trapdoor", "crying_obsidian", "gilded_blackstone", "hoglin_spawn_egg", "lodestone", "music_disc_pigstep", "nether_gold_ore",
                "nether_sprouts", "netherite_axe", "netherite_block", "netherite_boots", "netherite_chestplate", "netherite_helmet", "netherite_hoe", "netherite_ingot",
                "netherite_leggings", "netherite_pickaxe", "netherite_scrap", "netherite_shovel", "netherite_sword", "piglin_banner_pattern", "piglin_spawn_egg", "polished_basalt",
                "polished_blackstone", "polished_blackstone_brick_slab", "polished_blackstone_brick_stairs", "polished_blackstone_brick_wall", "polished_blackstone_bricks", "polished_blackstone_button", "polished_blackstone_pressure_plate", "polished_blackstone_slab",
                "polished_blackstone_stairs", "polished_blackstone_wall", "quartz_bricks", "respawn_anchor", "shroomlight", "soul_campfire", "soul_lantern", "soul_soil",
                "soul_torch", "strider_spawn_egg", "stripped_crimson_hyphae", "stripped_crimson_stem", "stripped_warped_hyphae", "stripped_warped_stem", "target", "twisting_vines",
                "warped_button", "warped_door", "warped_fence", "warped_fence_gate", "warped_fungus", "warped_fungus_on_a_stick", "warped_hyphae", "warped_nylium",
                "warped_planks", "warped_pressure_plate", "warped_roots", "warped_sign", "warped_slab", "warped_stairs", "warped_stem", "warped_trapdoor",
                "warped_wart_block", "weeping_vines", "zoglin_spawn_egg", "zombified_piglin_spawn_egg"
        );
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1150PlatformImpl.applyEntitiesMap(map);
        removeAll(map, "zombie_pigman");
        putSame(map, "hoglin", "piglin", "strider", "zoglin", "zombified_piglin");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1150PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.zombie_pigman.ambient", "entity.zombie_pigman.angry", "entity.zombie_pigman.death", "entity.zombie_pigman.hurt");
        putSame(map,
                "ambient.basalt_deltas.additions", "ambient.basalt_deltas.loop", "ambient.basalt_deltas.mood", "ambient.crimson_forest.additions", "ambient.crimson_forest.loop", "ambient.crimson_forest.mood", "ambient.nether_wastes.additions", "ambient.nether_wastes.loop",
                "ambient.nether_wastes.mood", "ambient.soul_sand_valley.additions", "ambient.soul_sand_valley.loop", "ambient.soul_sand_valley.mood", "ambient.warped_forest.additions", "ambient.warped_forest.loop", "ambient.warped_forest.mood", "block.ancient_debris.break",
                "block.ancient_debris.fall", "block.ancient_debris.hit", "block.ancient_debris.place", "block.ancient_debris.step", "block.basalt.break", "block.basalt.fall", "block.basalt.hit", "block.basalt.place",
                "block.basalt.step", "block.bone_block.break", "block.bone_block.fall", "block.bone_block.hit", "block.bone_block.place", "block.bone_block.step", "block.chain.break", "block.chain.fall",
                "block.chain.hit", "block.chain.place", "block.chain.step", "block.fungus.break", "block.fungus.fall", "block.fungus.hit", "block.fungus.place", "block.fungus.step",
                "block.gilded_blackstone.break", "block.gilded_blackstone.fall", "block.gilded_blackstone.hit", "block.gilded_blackstone.place", "block.gilded_blackstone.step", "block.lodestone.break", "block.lodestone.fall", "block.lodestone.hit",
                "block.lodestone.place", "block.lodestone.step", "block.nether_bricks.break", "block.nether_bricks.fall", "block.nether_bricks.hit", "block.nether_bricks.place", "block.nether_bricks.step", "block.nether_gold_ore.break",
                "block.nether_gold_ore.fall", "block.nether_gold_ore.hit", "block.nether_gold_ore.place", "block.nether_gold_ore.step", "block.nether_ore.break", "block.nether_ore.fall", "block.nether_ore.hit", "block.nether_ore.place",
                "block.nether_ore.step", "block.nether_sprouts.break", "block.nether_sprouts.fall", "block.nether_sprouts.hit", "block.nether_sprouts.place", "block.nether_sprouts.step", "block.netherite_block.break", "block.netherite_block.fall",
                "block.netherite_block.hit", "block.netherite_block.place", "block.netherite_block.step", "block.netherrack.break", "block.netherrack.fall", "block.netherrack.hit", "block.netherrack.place", "block.netherrack.step",
                "block.nylium.break", "block.nylium.fall", "block.nylium.hit", "block.nylium.place", "block.nylium.step", "block.respawn_anchor.ambient", "block.respawn_anchor.charge", "block.respawn_anchor.deplete",
                "block.respawn_anchor.set_spawn", "block.roots.break", "block.roots.fall", "block.roots.hit", "block.roots.place", "block.roots.step", "block.shroomlight.break", "block.shroomlight.fall",
                "block.shroomlight.hit", "block.shroomlight.place", "block.shroomlight.step", "block.smithing_table.use"
        );
        putSame(map,
                "block.soul_sand.break", "block.soul_sand.fall", "block.soul_sand.hit", "block.soul_sand.place", "block.soul_sand.step", "block.soul_soil.break", "block.soul_soil.fall", "block.soul_soil.hit",
                "block.soul_soil.place", "block.soul_soil.step", "block.stem.break", "block.stem.fall", "block.stem.hit", "block.stem.place", "block.stem.step", "block.vine.step",
                "block.wart_block.break", "block.wart_block.fall", "block.wart_block.hit", "block.wart_block.place", "block.wart_block.step", "block.weeping_vines.break", "block.weeping_vines.fall", "block.weeping_vines.hit",
                "block.weeping_vines.place", "block.weeping_vines.step", "entity.donkey.eat", "entity.fox.teleport", "entity.hoglin.ambient", "entity.hoglin.angry", "entity.hoglin.attack", "entity.hoglin.converted_to_zombified",
                "entity.hoglin.death", "entity.hoglin.hurt", "entity.hoglin.retreat", "entity.hoglin.step", "entity.mule.angry", "entity.mule.eat", "entity.parrot.imitate.hoglin", "entity.parrot.imitate.piglin",
                "entity.parrot.imitate.zoglin", "entity.piglin.admiring_item", "entity.piglin.ambient", "entity.piglin.angry", "entity.piglin.celebrate", "entity.piglin.converted_to_zombified", "entity.piglin.death", "entity.piglin.hurt",
                "entity.piglin.jealous", "entity.piglin.retreat", "entity.piglin.step", "entity.snow_golem.shear", "entity.strider.ambient", "entity.strider.death", "entity.strider.eat", "entity.strider.happy",
                "entity.strider.hurt", "entity.strider.retreat", "entity.strider.saddle", "entity.strider.step", "entity.strider.step_lava", "entity.zoglin.ambient", "entity.zoglin.angry", "entity.zoglin.attack",
                "entity.zoglin.death", "entity.zoglin.hurt", "entity.zoglin.step", "entity.zombified_piglin.ambient", "entity.zombified_piglin.angry", "entity.zombified_piglin.death", "entity.zombified_piglin.hurt", "item.armor.equip_netherite",
                "item.lodestone_compass.lock", "music.nether.basalt_deltas", "music.nether.crimson_forest", "music.nether.nether_wastes", "music.nether.soul_sand_valley", "music.nether.warped_forest", "music_disc.pigstep", "particle.soul_escape"
        );
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1150PlatformImpl.applyParticlesMap(map);
        putSame(map,
                "ash", "crimson_spore", "dripping_obsidian_tear", "falling_obsidian_tear", "landing_obsidian_tear", "reverse_portal", "soul", "soul_fire_flame",
                "warped_spore", "white_ash"
        );
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1150PlatformImpl.applyLootsMap(map);
        removeAll(map, "entities/zombie_pigman");
        putSame(map,
                "blocks/ancient_debris", "blocks/basalt", "blocks/blackstone", "blocks/blackstone_slab", "blocks/blackstone_stairs", "blocks/blackstone_wall", "blocks/chain", "blocks/chiseled_nether_bricks",
                "blocks/chiseled_polished_blackstone", "blocks/cracked_nether_bricks", "blocks/cracked_polished_blackstone_bricks", "blocks/crimson_button", "blocks/crimson_door", "blocks/crimson_fence", "blocks/crimson_fence_gate", "blocks/crimson_fungus",
                "blocks/crimson_hyphae", "blocks/crimson_nylium", "blocks/crimson_planks", "blocks/crimson_pressure_plate", "blocks/crimson_roots", "blocks/crimson_sign", "blocks/crimson_slab", "blocks/crimson_stairs",
                "blocks/crimson_stem", "blocks/crimson_trapdoor", "blocks/crying_obsidian", "blocks/fire", "blocks/gilded_blackstone", "blocks/lodestone", "blocks/nether_gold_ore", "blocks/nether_portal",
                "blocks/nether_sprouts", "blocks/netherite_block", "blocks/polished_basalt", "blocks/polished_blackstone", "blocks/polished_blackstone_brick_slab", "blocks/polished_blackstone_brick_stairs", "blocks/polished_blackstone_brick_wall", "blocks/polished_blackstone_bricks",
                "blocks/polished_blackstone_button", "blocks/polished_blackstone_pressure_plate", "blocks/polished_blackstone_slab", "blocks/polished_blackstone_stairs", "blocks/polished_blackstone_wall", "blocks/potted_crimson_fungus", "blocks/potted_crimson_roots", "blocks/potted_warped_fungus",
                "blocks/potted_warped_roots", "blocks/quartz_bricks", "blocks/respawn_anchor", "blocks/shroomlight", "blocks/soul_campfire", "blocks/soul_fire", "blocks/soul_lantern", "blocks/soul_soil",
                "blocks/soul_torch", "blocks/stripped_crimson_hyphae", "blocks/stripped_crimson_stem", "blocks/stripped_warped_hyphae", "blocks/stripped_warped_stem", "blocks/target", "blocks/twisting_vines", "blocks/twisting_vines_plant",
                "blocks/warped_button", "blocks/warped_door", "blocks/warped_fence", "blocks/warped_fence_gate", "blocks/warped_fungus", "blocks/warped_hyphae", "blocks/warped_nylium", "blocks/warped_planks",
                "blocks/warped_pressure_plate", "blocks/warped_roots", "blocks/warped_sign", "blocks/warped_slab", "blocks/warped_stairs", "blocks/warped_stem", "blocks/warped_trapdoor", "blocks/warped_wart_block",
                "blocks/weeping_vines", "blocks/weeping_vines_plant", "chests/bastion_bridge", "chests/bastion_hoglin_stable", "chests/bastion_other", "chests/bastion_treasure", "chests/ruined_portal", "entities/hoglin",
                "entities/piglin", "entities/strider", "entities/zoglin", "entities/zombified_piglin", "gameplay/piglin_bartering"
        );
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyBiomesMap(map);
        removeAll(map, "nether");
        putSame(map, "basalt_deltas", "crimson_forest", "nether_wastes", "soul_sand_valley", "warped_forest");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyDecorationsMap(map);
        putSame(map,
                "basalt_blobs", "basalt_pillar", "blackstone_blobs", "crimson_forest_vegetation", "crimson_fungi", "delta", "large_basalt_columns", "nether_sprouts",
                "ore_ancient_debris_large", "ore_blackstone", "ore_debris_small", "ore_gold_deltas", "ore_gold_nether", "ore_gravel_nether", "ore_quartz_deltas", "ore_soul_sand",
                "patch_crimson_roots", "patch_soul_fire", "small_basalt_columns", "spring_closed_double", "spring_delta", "twisting_vines", "warped_forest_vegetation", "warped_fungi",
                "weeping_vines"
        );
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyStructuresMap(map);
        putSame(map, "bastion_remnant", "nether_fossil", "ruined_portal");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1150PlatformImpl.applyCommandsMap(map);
        putSame(map, "attribute");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1150PlatformImpl.applyDataMap(map);
        putSame(map,
                "andesite_wall/east", "andesite_wall/north", "andesite_wall/south", "andesite_wall/west", "basalt/axis", "blackstone_slab/type", "blackstone_slab/waterlogged", "blackstone_stairs/facing",
                "blackstone_stairs/half", "blackstone_stairs/shape", "blackstone_stairs/waterlogged", "blackstone_wall/east", "blackstone_wall/north", "blackstone_wall/south", "blackstone_wall/up", "blackstone_wall/waterlogged",
                "blackstone_wall/west", "brick_wall/east", "brick_wall/north", "brick_wall/south", "brick_wall/west", "chain/waterlogged", "cobblestone_wall/east", "cobblestone_wall/north",
                "cobblestone_wall/south", "cobblestone_wall/west", "crimson_button/face", "crimson_button/facing", "crimson_button/powered", "crimson_door/facing", "crimson_door/half", "crimson_door/hinge",
                "crimson_door/open", "crimson_door/powered", "crimson_fence/east", "crimson_fence/north", "crimson_fence/south", "crimson_fence/waterlogged", "crimson_fence/west", "crimson_fence_gate/facing",
                "crimson_fence_gate/in_wall", "crimson_fence_gate/open", "crimson_fence_gate/powered", "crimson_hyphae/axis", "crimson_pressure_plate/powered", "crimson_sign/rotation", "crimson_sign/waterlogged", "crimson_slab/type",
                "crimson_slab/waterlogged", "crimson_stairs/facing", "crimson_stairs/half", "crimson_stairs/shape", "crimson_stairs/waterlogged", "crimson_stem/axis", "crimson_trapdoor/facing", "crimson_trapdoor/half",
                "crimson_trapdoor/open", "crimson_trapdoor/powered", "crimson_trapdoor/waterlogged", "crimson_wall_sign/facing", "crimson_wall_sign/waterlogged", "diorite_wall/east", "diorite_wall/north", "diorite_wall/south",
                "diorite_wall/west", "end_stone_brick_wall/east", "end_stone_brick_wall/north", "end_stone_brick_wall/south", "end_stone_brick_wall/west", "granite_wall/east", "granite_wall/north", "granite_wall/south",
                "granite_wall/west", "jigsaw/orientation", "mossy_cobblestone_wall/east", "mossy_cobblestone_wall/north", "mossy_cobblestone_wall/south", "mossy_cobblestone_wall/west", "mossy_stone_brick_wall/east", "mossy_stone_brick_wall/north",
                "mossy_stone_brick_wall/south", "mossy_stone_brick_wall/west", "nether_brick_wall/east", "nether_brick_wall/north", "nether_brick_wall/south", "nether_brick_wall/west", "polished_basalt/axis", "polished_blackstone_brick_slab/type",
                "polished_blackstone_brick_slab/waterlogged", "polished_blackstone_brick_stairs/facing", "polished_blackstone_brick_stairs/half", "polished_blackstone_brick_stairs/shape", "polished_blackstone_brick_stairs/waterlogged", "polished_blackstone_brick_wall/east", "polished_blackstone_brick_wall/north", "polished_blackstone_brick_wall/south",
                "polished_blackstone_brick_wall/up", "polished_blackstone_brick_wall/waterlogged", "polished_blackstone_brick_wall/west", "polished_blackstone_button/face"
        );
        putSame(map,
                "polished_blackstone_button/facing", "polished_blackstone_button/powered", "polished_blackstone_pressure_plate/powered", "polished_blackstone_slab/type", "polished_blackstone_slab/waterlogged", "polished_blackstone_stairs/facing", "polished_blackstone_stairs/half", "polished_blackstone_stairs/shape",
                "polished_blackstone_stairs/waterlogged", "polished_blackstone_wall/east", "polished_blackstone_wall/north", "polished_blackstone_wall/south", "polished_blackstone_wall/up", "polished_blackstone_wall/waterlogged", "polished_blackstone_wall/west", "prismarine_wall/east",
                "prismarine_wall/north", "prismarine_wall/south", "prismarine_wall/west", "red_nether_brick_wall/east", "red_nether_brick_wall/north", "red_nether_brick_wall/south", "red_nether_brick_wall/west", "red_sandstone_wall/east",
                "red_sandstone_wall/north", "red_sandstone_wall/south", "red_sandstone_wall/west", "respawn_anchor/charges", "sandstone_wall/east", "sandstone_wall/north", "sandstone_wall/south", "sandstone_wall/west",
                "soul_campfire/facing", "soul_campfire/lit", "soul_campfire/signal_fire", "soul_campfire/waterlogged", "soul_lantern/hanging", "soul_wall_torch/facing", "stone_brick_wall/east", "stone_brick_wall/north",
                "stone_brick_wall/south", "stone_brick_wall/west", "stripped_crimson_hyphae/axis", "stripped_crimson_stem/axis", "stripped_warped_hyphae/axis", "stripped_warped_stem/axis", "target/power", "twisting_vines/age",
                "warped_button/face", "warped_button/facing", "warped_button/powered", "warped_door/facing", "warped_door/half", "warped_door/hinge", "warped_door/open", "warped_door/powered",
                "warped_fence/east", "warped_fence/north", "warped_fence/south", "warped_fence/waterlogged", "warped_fence/west", "warped_fence_gate/facing", "warped_fence_gate/in_wall", "warped_fence_gate/open",
                "warped_fence_gate/powered", "warped_hyphae/axis", "warped_pressure_plate/powered", "warped_sign/rotation", "warped_sign/waterlogged", "warped_slab/type", "warped_slab/waterlogged", "warped_stairs/facing",
                "warped_stairs/half", "warped_stairs/shape", "warped_stairs/waterlogged", "warped_stem/axis", "warped_trapdoor/facing", "warped_trapdoor/half", "warped_trapdoor/open", "warped_trapdoor/powered",
                "warped_trapdoor/waterlogged", "warped_wall_sign/facing", "warped_wall_sign/waterlogged", "weeping_vines/age"
        );
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> blockTags = new HashMap<>();
        blockTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.BLOCK, Map.copyOf(blockTags));
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("carpets", "wool_carpets");
        itemTags.put("furnace_materials", "stone_crafting_materials");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1140Platform.SoundsEvent event;
        private @Nullable SoundsItem item;
        private @Nullable SoundsMusic music;
        private @Nullable SoundsMusicDisc musicDisc;
        private @Nullable SoundsParticle particle;
        private @Nullable Minecraft1140Platform.SoundsUi ui;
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
        public @NotNull Minecraft1140Platform.SoundsEvent event() {
            if (this.event == null) {
                this.event = new Minecraft1140PlatformImpl.SoundsEventImpl(this.nexo);
            }
            return this.event;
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
        public @NotNull SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new SoundsMusicDiscImpl(this.nexo);
            }
            return this.musicDisc;
        }

        @Override
        public @NotNull SoundsParticle particle() {
            if (this.particle == null) {
                this.particle = new SoundsParticleImpl(this.nexo);
            }
            return this.particle;
        }

        @Override
        public @NotNull Minecraft1140Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft1140PlatformImpl.SoundsUiImpl(this.nexo);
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
        private @Nullable LootsGameplay gameplay;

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
        public @NotNull LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

    }

    static class PropertiesImpl implements Properties {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable PropertiesBlock block;
        private @Nullable Minecraft1130Platform.PropertiesFluid fluid;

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
        public @NotNull Minecraft1130Platform.PropertiesFluid fluid() {
            if (this.fluid == null) {
                this.fluid = new Minecraft1130PlatformImpl.PropertiesFluidImpl(this.nexo);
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
        private @Nullable Minecraft1130Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1150Platform.ImagesMap map;
        private @Nullable Minecraft180Platform.ImagesMisc misc;
        private @Nullable Minecraft1140Platform.ImagesMobEffect mobEffect;
        private @Nullable ImagesModels models;
        private @Nullable Minecraft1140Platform.ImagesPainting painting;
        private @Nullable ImagesParticle particle;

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
        public @NotNull Minecraft1130Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft1130PlatformImpl.ImagesFontImpl(this.nexo);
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
        public @NotNull Minecraft1150Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft1150PlatformImpl.ImagesMapImpl(this.nexo);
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
        public @NotNull Minecraft1140Platform.ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new Minecraft1140PlatformImpl.ImagesMobEffectImpl(this.nexo);
            }
            return this.mobEffect;
        }

        @Override
        public @NotNull ImagesModels models() {
            if (this.models == null) {
                this.models = new ImagesModelsImpl(this.nexo);
            }
            return this.models;
        }

        @Override
        public @NotNull Minecraft1140Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft1140PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new ImagesParticleImpl(this.nexo);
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
        private @Nullable Minecraft1130Platform.FluidTags fluid;
        private @Nullable EntityTags entity;
        private @Nullable RecipeTags recipe;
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
        public @NotNull Minecraft1130Platform.FluidTags fluid() {
            if (this.fluid == null) {
                this.fluid = new Minecraft1130PlatformImpl.FluidTagsImpl();
            }
            return this.fluid;
        }

        @Override
        public @NotNull EntityTags entity() {
            if (this.entity == null) {
                this.entity = new EntityTagsImpl();
            }
            return this.entity;
        }

        @Override
        public @NotNull RecipeTags recipe() {
            if (this.recipe == null) {
                this.recipe = new RecipeTagsImpl();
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
        private @Nullable Minecraft1130Platform.BiomeColors biomeColor;
        private @Nullable BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable SpawnCategories spawnCategory;
        private @Nullable RenderLayers renderLayer;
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
        public @NotNull Minecraft1130Platform.BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new Minecraft1130PlatformImpl.BiomeColorsImpl(this.nexo);
            }
            return this.biomeColor;
        }

        @Override
        public @NotNull BiomeSounds biomeSound() {
            if (this.biomeSound == null) {
                this.biomeSound = new BiomeSoundsImpl(this.nexo);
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
        public @NotNull SpawnCategories spawnCategory() {
            if (this.spawnCategory == null) {
                this.spawnCategory = new SpawnCategoriesImpl(this.nexo);
            }
            return this.spawnCategory;
        }

        @Override
        public @NotNull RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new RenderLayersImpl(this.nexo);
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

        private @Nullable Minecraft1130Platform.ColorsDye dye;
        private @Nullable Minecraft1130Platform.ColorsFirework firework;
        private @Nullable ColorsMap map;
        private @Nullable Minecraft1140Platform.ColorsSign sign;
        private @Nullable Minecraft100Platform.ColorsText text;

        @Override
        public @NotNull Minecraft1130Platform.ColorsDye dye() {
            if (this.dye == null) {
                this.dye = new Minecraft1130PlatformImpl.ColorsDyeImpl();
            }
            return this.dye;
        }

        @Override
        public @NotNull Minecraft1130Platform.ColorsFirework firework() {
            if (this.firework == null) {
                this.firework = new Minecraft1130PlatformImpl.ColorsFireworkImpl();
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
        public @NotNull Minecraft1140Platform.ColorsSign sign() {
            if (this.sign == null) {
                this.sign = new Minecraft1140PlatformImpl.ColorsSignImpl();
            }
            return this.sign;
        }

        @Override
        public @NotNull Minecraft100Platform.ColorsText text() {
            if (this.text == null) {
                this.text = new Minecraft100PlatformImpl.ColorsTextImpl();
            }
            return this.text;
        }

    }

    static class BlocksImpl extends Minecraft1150PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ancientDebris() {
            return get("ancient_debris");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> basalt() {
            return get("basalt");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackstone() {
            return get("blackstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackstoneSlab() {
            return get("blackstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackstoneStairs() {
            return get("blackstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackstoneWall() {
            return get("blackstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chain() {
            return get("chain");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledNetherBricks() {
            return get("chiseled_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledPolishedBlackstone() {
            return get("chiseled_polished_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crackedNetherBricks() {
            return get("cracked_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crackedPolishedBlackstoneBricks() {
            return get("cracked_polished_blackstone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonButton() {
            return get("crimson_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonDoor() {
            return get("crimson_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonFence() {
            return get("crimson_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonFenceGate() {
            return get("crimson_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonFungus() {
            return get("crimson_fungus");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonHyphae() {
            return get("crimson_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonNylium() {
            return get("crimson_nylium");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonPlanks() {
            return get("crimson_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonPressurePlate() {
            return get("crimson_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonRoots() {
            return get("crimson_roots");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonSign() {
            return get("crimson_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonSlab() {
            return get("crimson_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonStairs() {
            return get("crimson_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonStem() {
            return get("crimson_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonTrapdoor() {
            return get("crimson_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonWallSign() {
            return get("crimson_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cryingObsidian() {
            return get("crying_obsidian");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> gildedBlackstone() {
            return get("gilded_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lodestone() {
            return get("lodestone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherGoldOre() {
            return get("nether_gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherSprouts() {
            return get("nether_sprouts");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netheriteBlock() {
            return get("netherite_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBasalt() {
            return get("polished_basalt");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBlackstone() {
            return get("polished_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickSlab() {
            return get("polished_blackstone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickStairs() {
            return get("polished_blackstone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickWall() {
            return get("polished_blackstone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBlackstoneBricks() {
            return get("polished_blackstone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBlackstoneButton() {
            return get("polished_blackstone_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBlackstonePressurePlate() {
            return get("polished_blackstone_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBlackstoneSlab() {
            return get("polished_blackstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBlackstoneStairs() {
            return get("polished_blackstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedBlackstoneWall() {
            return get("polished_blackstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedCrimsonFungus() {
            return get("potted_crimson_fungus");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedCrimsonRoots() {
            return get("potted_crimson_roots");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedWarpedFungus() {
            return get("potted_warped_fungus");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedWarpedRoots() {
            return get("potted_warped_roots");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> quartzBricks() {
            return get("quartz_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> respawnAnchor() {
            return get("respawn_anchor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> shroomlight() {
            return get("shroomlight");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> soulCampfire() {
            return get("soul_campfire");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> soulFire() {
            return get("soul_fire");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> soulLantern() {
            return get("soul_lantern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> soulSoil() {
            return get("soul_soil");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> soulTorch() {
            return get("soul_torch");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> soulWallTorch() {
            return get("soul_wall_torch");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedCrimsonHyphae() {
            return get("stripped_crimson_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedCrimsonStem() {
            return get("stripped_crimson_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedWarpedHyphae() {
            return get("stripped_warped_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedWarpedStem() {
            return get("stripped_warped_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> target() {
            return get("target");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> twistingVines() {
            return get("twisting_vines");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> twistingVinesPlant() {
            return get("twisting_vines_plant");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedButton() {
            return get("warped_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedDoor() {
            return get("warped_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedFence() {
            return get("warped_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedFenceGate() {
            return get("warped_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedFungus() {
            return get("warped_fungus");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedHyphae() {
            return get("warped_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedNylium() {
            return get("warped_nylium");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedPlanks() {
            return get("warped_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedPressurePlate() {
            return get("warped_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedRoots() {
            return get("warped_roots");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedSign() {
            return get("warped_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedSlab() {
            return get("warped_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedStairs() {
            return get("warped_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedStem() {
            return get("warped_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedTrapdoor() {
            return get("warped_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedWallSign() {
            return get("warped_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedWartBlock() {
            return get("warped_wart_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weepingVines() {
            return get("weeping_vines");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weepingVinesPlant() {
            return get("weeping_vines_plant");
        }

    }

    static class ItemsImpl extends Minecraft1150PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ancientDebris() {
            return get("ancient_debris");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> basalt() {
            return get("basalt");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackstone() {
            return get("blackstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackstoneSlab() {
            return get("blackstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackstoneStairs() {
            return get("blackstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackstoneWall() {
            return get("blackstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chain() {
            return get("chain");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledNetherBricks() {
            return get("chiseled_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledPolishedBlackstone() {
            return get("chiseled_polished_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crackedNetherBricks() {
            return get("cracked_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crackedPolishedBlackstoneBricks() {
            return get("cracked_polished_blackstone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonButton() {
            return get("crimson_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonDoor() {
            return get("crimson_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonFence() {
            return get("crimson_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonFenceGate() {
            return get("crimson_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonFungus() {
            return get("crimson_fungus");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonHyphae() {
            return get("crimson_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonNylium() {
            return get("crimson_nylium");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonPlanks() {
            return get("crimson_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonPressurePlate() {
            return get("crimson_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonRoots() {
            return get("crimson_roots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonSign() {
            return get("crimson_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonSlab() {
            return get("crimson_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonStairs() {
            return get("crimson_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonStem() {
            return get("crimson_stem");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonTrapdoor() {
            return get("crimson_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cryingObsidian() {
            return get("crying_obsidian");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> gildedBlackstone() {
            return get("gilded_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hoglinSpawnEgg() {
            return get("hoglin_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lodestone() {
            return get("lodestone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscPigstep() {
            return get("music_disc_pigstep");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherGoldOre() {
            return get("nether_gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherSprouts() {
            return get("nether_sprouts");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteAxe() {
            return get("netherite_axe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteBlock() {
            return get("netherite_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteBoots() {
            return get("netherite_boots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteChestplate() {
            return get("netherite_chestplate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteHelmet() {
            return get("netherite_helmet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteHoe() {
            return get("netherite_hoe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteIngot() {
            return get("netherite_ingot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteLeggings() {
            return get("netherite_leggings");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheritePickaxe() {
            return get("netherite_pickaxe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteScrap() {
            return get("netherite_scrap");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteShovel() {
            return get("netherite_shovel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteSword() {
            return get("netherite_sword");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> piglinBannerPattern() {
            return get("piglin_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> piglinSpawnEgg() {
            return get("piglin_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBasalt() {
            return get("polished_basalt");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBlackstone() {
            return get("polished_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickSlab() {
            return get("polished_blackstone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickStairs() {
            return get("polished_blackstone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickWall() {
            return get("polished_blackstone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBlackstoneBricks() {
            return get("polished_blackstone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBlackstoneButton() {
            return get("polished_blackstone_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBlackstonePressurePlate() {
            return get("polished_blackstone_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBlackstoneSlab() {
            return get("polished_blackstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBlackstoneStairs() {
            return get("polished_blackstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedBlackstoneWall() {
            return get("polished_blackstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> quartzBricks() {
            return get("quartz_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> respawnAnchor() {
            return get("respawn_anchor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shroomlight() {
            return get("shroomlight");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> soulCampfire() {
            return get("soul_campfire");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> soulLantern() {
            return get("soul_lantern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> soulSoil() {
            return get("soul_soil");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> soulTorch() {
            return get("soul_torch");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> striderSpawnEgg() {
            return get("strider_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedCrimsonHyphae() {
            return get("stripped_crimson_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedCrimsonStem() {
            return get("stripped_crimson_stem");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedWarpedHyphae() {
            return get("stripped_warped_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedWarpedStem() {
            return get("stripped_warped_stem");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> target() {
            return get("target");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> twistingVines() {
            return get("twisting_vines");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedButton() {
            return get("warped_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedDoor() {
            return get("warped_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedFence() {
            return get("warped_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedFenceGate() {
            return get("warped_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedFungus() {
            return get("warped_fungus");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedFungusOnAStick() {
            return get("warped_fungus_on_a_stick");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedHyphae() {
            return get("warped_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedNylium() {
            return get("warped_nylium");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedPlanks() {
            return get("warped_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedPressurePlate() {
            return get("warped_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedRoots() {
            return get("warped_roots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedSign() {
            return get("warped_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedSlab() {
            return get("warped_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedStairs() {
            return get("warped_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedStem() {
            return get("warped_stem");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedTrapdoor() {
            return get("warped_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedWartBlock() {
            return get("warped_wart_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weepingVines() {
            return get("weeping_vines");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> zoglinSpawnEgg() {
            return get("zoglin_spawn_egg");
        }

    }

    static class EntitiesImpl extends Minecraft1150PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> hoglin() {
            return get("hoglin");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> piglin() {
            return get("piglin");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> strider() {
            return get("strider");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> zoglin() {
            return get("zoglin");
        }

    }

    static class SoundsAmbientImpl extends Minecraft1130PlatformImpl.SoundsAmbientImpl implements SoundsAmbient {

        public SoundsAmbientImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> basaltDeltasAdditions() {
            return get("ambient.basalt_deltas.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> basaltDeltasLoop() {
            return get("ambient.basalt_deltas.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> basaltDeltasMood() {
            return get("ambient.basalt_deltas.mood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crimsonForestAdditions() {
            return get("ambient.crimson_forest.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crimsonForestLoop() {
            return get("ambient.crimson_forest.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crimsonForestMood() {
            return get("ambient.crimson_forest.mood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWastesAdditions() {
            return get("ambient.nether_wastes.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWastesLoop() {
            return get("ambient.nether_wastes.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWastesMood() {
            return get("ambient.nether_wastes.mood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSandValleyAdditions() {
            return get("ambient.soul_sand_valley.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSandValleyLoop() {
            return get("ambient.soul_sand_valley.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSandValleyMood() {
            return get("ambient.soul_sand_valley.mood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> warpedForestAdditions() {
            return get("ambient.warped_forest.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> warpedForestLoop() {
            return get("ambient.warped_forest.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> warpedForestMood() {
            return get("ambient.warped_forest.mood");
        }

    }

    static class SoundsBlockImpl extends Minecraft1150PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ancientDebrisBreak() {
            return get("block.ancient_debris.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ancientDebrisFall() {
            return get("block.ancient_debris.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ancientDebrisHit() {
            return get("block.ancient_debris.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ancientDebrisPlace() {
            return get("block.ancient_debris.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ancientDebrisStep() {
            return get("block.ancient_debris.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> basaltBreak() {
            return get("block.basalt.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> basaltFall() {
            return get("block.basalt.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> basaltHit() {
            return get("block.basalt.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> basaltPlace() {
            return get("block.basalt.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> basaltStep() {
            return get("block.basalt.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boneBlockBreak() {
            return get("block.bone_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boneBlockFall() {
            return get("block.bone_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boneBlockHit() {
            return get("block.bone_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boneBlockPlace() {
            return get("block.bone_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boneBlockStep() {
            return get("block.bone_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chainBreak() {
            return get("block.chain.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chainFall() {
            return get("block.chain.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chainHit() {
            return get("block.chain.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chainPlace() {
            return get("block.chain.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chainStep() {
            return get("block.chain.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fungusBreak() {
            return get("block.fungus.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fungusFall() {
            return get("block.fungus.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fungusHit() {
            return get("block.fungus.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fungusPlace() {
            return get("block.fungus.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fungusStep() {
            return get("block.fungus.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> gildedBlackstoneBreak() {
            return get("block.gilded_blackstone.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> gildedBlackstoneFall() {
            return get("block.gilded_blackstone.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> gildedBlackstoneHit() {
            return get("block.gilded_blackstone.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> gildedBlackstonePlace() {
            return get("block.gilded_blackstone.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> gildedBlackstoneStep() {
            return get("block.gilded_blackstone.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lodestoneBreak() {
            return get("block.lodestone.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lodestoneFall() {
            return get("block.lodestone.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lodestoneHit() {
            return get("block.lodestone.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lodestonePlace() {
            return get("block.lodestone.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lodestoneStep() {
            return get("block.lodestone.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherBricksBreak() {
            return get("block.nether_bricks.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherBricksFall() {
            return get("block.nether_bricks.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherBricksHit() {
            return get("block.nether_bricks.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherBricksPlace() {
            return get("block.nether_bricks.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherBricksStep() {
            return get("block.nether_bricks.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherGoldOreBreak() {
            return get("block.nether_gold_ore.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherGoldOreFall() {
            return get("block.nether_gold_ore.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherGoldOreHit() {
            return get("block.nether_gold_ore.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherGoldOrePlace() {
            return get("block.nether_gold_ore.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherGoldOreStep() {
            return get("block.nether_gold_ore.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherOreBreak() {
            return get("block.nether_ore.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherOreFall() {
            return get("block.nether_ore.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherOreHit() {
            return get("block.nether_ore.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherOrePlace() {
            return get("block.nether_ore.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherOreStep() {
            return get("block.nether_ore.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherSproutsBreak() {
            return get("block.nether_sprouts.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherSproutsFall() {
            return get("block.nether_sprouts.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherSproutsHit() {
            return get("block.nether_sprouts.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherSproutsPlace() {
            return get("block.nether_sprouts.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherSproutsStep() {
            return get("block.nether_sprouts.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netheriteBlockBreak() {
            return get("block.netherite_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netheriteBlockFall() {
            return get("block.netherite_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netheriteBlockHit() {
            return get("block.netherite_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netheriteBlockPlace() {
            return get("block.netherite_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netheriteBlockStep() {
            return get("block.netherite_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherrackBreak() {
            return get("block.netherrack.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherrackFall() {
            return get("block.netherrack.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherrackHit() {
            return get("block.netherrack.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherrackPlace() {
            return get("block.netherrack.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherrackStep() {
            return get("block.netherrack.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nyliumBreak() {
            return get("block.nylium.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nyliumFall() {
            return get("block.nylium.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nyliumHit() {
            return get("block.nylium.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nyliumPlace() {
            return get("block.nylium.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nyliumStep() {
            return get("block.nylium.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> respawnAnchorAmbient() {
            return get("block.respawn_anchor.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> respawnAnchorCharge() {
            return get("block.respawn_anchor.charge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> respawnAnchorDeplete() {
            return get("block.respawn_anchor.deplete");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> respawnAnchorSetSpawn() {
            return get("block.respawn_anchor.set_spawn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rootsBreak() {
            return get("block.roots.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rootsFall() {
            return get("block.roots.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rootsHit() {
            return get("block.roots.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rootsPlace() {
            return get("block.roots.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rootsStep() {
            return get("block.roots.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shroomlightBreak() {
            return get("block.shroomlight.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shroomlightFall() {
            return get("block.shroomlight.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shroomlightHit() {
            return get("block.shroomlight.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shroomlightPlace() {
            return get("block.shroomlight.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shroomlightStep() {
            return get("block.shroomlight.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smithingTableUse() {
            return get("block.smithing_table.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSandBreak() {
            return get("block.soul_sand.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSandFall() {
            return get("block.soul_sand.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSandHit() {
            return get("block.soul_sand.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSandPlace() {
            return get("block.soul_sand.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSandStep() {
            return get("block.soul_sand.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSoilBreak() {
            return get("block.soul_soil.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSoilFall() {
            return get("block.soul_soil.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSoilHit() {
            return get("block.soul_soil.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSoilPlace() {
            return get("block.soul_soil.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulSoilStep() {
            return get("block.soul_soil.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stemBreak() {
            return get("block.stem.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stemFall() {
            return get("block.stem.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stemHit() {
            return get("block.stem.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stemPlace() {
            return get("block.stem.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stemStep() {
            return get("block.stem.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vineStep() {
            return get("block.vine.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wartBlockBreak() {
            return get("block.wart_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wartBlockFall() {
            return get("block.wart_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wartBlockHit() {
            return get("block.wart_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wartBlockPlace() {
            return get("block.wart_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wartBlockStep() {
            return get("block.wart_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> weepingVinesBreak() {
            return get("block.weeping_vines.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> weepingVinesFall() {
            return get("block.weeping_vines.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> weepingVinesHit() {
            return get("block.weeping_vines.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> weepingVinesPlace() {
            return get("block.weeping_vines.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> weepingVinesStep() {
            return get("block.weeping_vines.step");
        }

    }

    static class SoundsEntityImpl extends Minecraft1150PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> donkeyEat() {
            return get("entity.donkey.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxTeleport() {
            return get("entity.fox.teleport");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hoglinAmbient() {
            return get("entity.hoglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hoglinAngry() {
            return get("entity.hoglin.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hoglinAttack() {
            return get("entity.hoglin.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hoglinConvertedToZombified() {
            return get("entity.hoglin.converted_to_zombified");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hoglinDeath() {
            return get("entity.hoglin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hoglinHurt() {
            return get("entity.hoglin.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hoglinRetreat() {
            return get("entity.hoglin.retreat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hoglinStep() {
            return get("entity.hoglin.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muleAngry() {
            return get("entity.mule.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muleEat() {
            return get("entity.mule.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateHoglin() {
            return get("entity.parrot.imitate.hoglin");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitatePiglin() {
            return get("entity.parrot.imitate.piglin");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateZoglin() {
            return get("entity.parrot.imitate.zoglin");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinAdmiringItem() {
            return get("entity.piglin.admiring_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinAmbient() {
            return get("entity.piglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinAngry() {
            return get("entity.piglin.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinCelebrate() {
            return get("entity.piglin.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinConvertedToZombified() {
            return get("entity.piglin.converted_to_zombified");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinDeath() {
            return get("entity.piglin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinHurt() {
            return get("entity.piglin.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinJealous() {
            return get("entity.piglin.jealous");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinRetreat() {
            return get("entity.piglin.retreat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinStep() {
            return get("entity.piglin.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowGolemShear() {
            return get("entity.snow_golem.shear");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> striderAmbient() {
            return get("entity.strider.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> striderDeath() {
            return get("entity.strider.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> striderEat() {
            return get("entity.strider.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> striderHappy() {
            return get("entity.strider.happy");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> striderHurt() {
            return get("entity.strider.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> striderRetreat() {
            return get("entity.strider.retreat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> striderSaddle() {
            return get("entity.strider.saddle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> striderStep() {
            return get("entity.strider.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> striderStepLava() {
            return get("entity.strider.step_lava");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zoglinAmbient() {
            return get("entity.zoglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zoglinAngry() {
            return get("entity.zoglin.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zoglinAttack() {
            return get("entity.zoglin.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zoglinDeath() {
            return get("entity.zoglin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zoglinHurt() {
            return get("entity.zoglin.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zoglinStep() {
            return get("entity.zoglin.step");
        }

    }

    static class SoundsItemImpl extends Minecraft1150PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipNetherite() {
            return get("item.armor.equip_netherite");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lodestoneCompassLock() {
            return get("item.lodestone_compass.lock");
        }

    }

    static class SoundsMusicImpl extends Minecraft1130PlatformImpl.SoundsMusicImpl implements SoundsMusic {

        public SoundsMusicImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherBasaltDeltas() {
            return get("music.nether.basalt_deltas");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherCrimsonForest() {
            return get("music.nether.crimson_forest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherNetherWastes() {
            return get("music.nether.nether_wastes");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherSoulSandValley() {
            return get("music.nether.soul_sand_valley");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWarpedForest() {
            return get("music.nether.warped_forest");
        }

    }

    static class SoundsMusicDiscImpl extends Minecraft172PlatformImpl.SoundsMusicDiscImpl implements SoundsMusicDisc {

        public SoundsMusicDiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigstep() {
            return get("music_disc.pigstep");
        }

    }

    static class SoundsParticleImpl implements SoundsParticle {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsParticleImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> soulEscape() {
            return get("particle.soul_escape");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class ParticlesImpl extends Minecraft1150PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> ash() {
            return get("ash");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> crimsonSpore() {
            return get("crimson_spore");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> drippingObsidianTear() {
            return get("dripping_obsidian_tear");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingObsidianTear() {
            return get("falling_obsidian_tear");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> landingObsidianTear() {
            return get("landing_obsidian_tear");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> reversePortal() {
            return get("reverse_portal");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> soul() {
            return get("soul");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> soulFireFlame() {
            return get("soul_fire_flame");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> warpedSpore() {
            return get("warped_spore");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> whiteAsh() {
            return get("white_ash");
        }

    }

    static class LootsBlockImpl extends Minecraft1150PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ancientDebris() {
            return get("blocks/ancient_debris");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> basalt() {
            return get("blocks/basalt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackstone() {
            return get("blocks/blackstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackstoneSlab() {
            return get("blocks/blackstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackstoneStairs() {
            return get("blocks/blackstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackstoneWall() {
            return get("blocks/blackstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chain() {
            return get("blocks/chain");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledNetherBricks() {
            return get("blocks/chiseled_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledPolishedBlackstone() {
            return get("blocks/chiseled_polished_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crackedNetherBricks() {
            return get("blocks/cracked_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crackedPolishedBlackstoneBricks() {
            return get("blocks/cracked_polished_blackstone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonButton() {
            return get("blocks/crimson_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonDoor() {
            return get("blocks/crimson_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonFence() {
            return get("blocks/crimson_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonFenceGate() {
            return get("blocks/crimson_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonFungus() {
            return get("blocks/crimson_fungus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonHyphae() {
            return get("blocks/crimson_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonNylium() {
            return get("blocks/crimson_nylium");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonPlanks() {
            return get("blocks/crimson_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonPressurePlate() {
            return get("blocks/crimson_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonRoots() {
            return get("blocks/crimson_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonSign() {
            return get("blocks/crimson_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonSlab() {
            return get("blocks/crimson_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonStairs() {
            return get("blocks/crimson_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonStem() {
            return get("blocks/crimson_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonTrapdoor() {
            return get("blocks/crimson_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cryingObsidian() {
            return get("blocks/crying_obsidian");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gildedBlackstone() {
            return get("blocks/gilded_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lodestone() {
            return get("blocks/lodestone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherGoldOre() {
            return get("blocks/nether_gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherSprouts() {
            return get("blocks/nether_sprouts");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netheriteBlock() {
            return get("blocks/netherite_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBasalt() {
            return get("blocks/polished_basalt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBlackstone() {
            return get("blocks/polished_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBlackstoneBrickSlab() {
            return get("blocks/polished_blackstone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBlackstoneBrickStairs() {
            return get("blocks/polished_blackstone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBlackstoneBrickWall() {
            return get("blocks/polished_blackstone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBlackstoneBricks() {
            return get("blocks/polished_blackstone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBlackstoneButton() {
            return get("blocks/polished_blackstone_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBlackstonePressurePlate() {
            return get("blocks/polished_blackstone_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBlackstoneSlab() {
            return get("blocks/polished_blackstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBlackstoneStairs() {
            return get("blocks/polished_blackstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedBlackstoneWall() {
            return get("blocks/polished_blackstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedCrimsonFungus() {
            return get("blocks/potted_crimson_fungus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedCrimsonRoots() {
            return get("blocks/potted_crimson_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedWarpedFungus() {
            return get("blocks/potted_warped_fungus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedWarpedRoots() {
            return get("blocks/potted_warped_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> quartzBricks() {
            return get("blocks/quartz_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> respawnAnchor() {
            return get("blocks/respawn_anchor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shroomlight() {
            return get("blocks/shroomlight");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> soulCampfire() {
            return get("blocks/soul_campfire");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> soulFire() {
            return get("blocks/soul_fire");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> soulLantern() {
            return get("blocks/soul_lantern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> soulSoil() {
            return get("blocks/soul_soil");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> soulTorch() {
            return get("blocks/soul_torch");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedCrimsonHyphae() {
            return get("blocks/stripped_crimson_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedCrimsonStem() {
            return get("blocks/stripped_crimson_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedWarpedHyphae() {
            return get("blocks/stripped_warped_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedWarpedStem() {
            return get("blocks/stripped_warped_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> target() {
            return get("blocks/target");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> twistingVines() {
            return get("blocks/twisting_vines");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> twistingVinesPlant() {
            return get("blocks/twisting_vines_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedButton() {
            return get("blocks/warped_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedDoor() {
            return get("blocks/warped_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedFence() {
            return get("blocks/warped_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedFenceGate() {
            return get("blocks/warped_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedFungus() {
            return get("blocks/warped_fungus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedHyphae() {
            return get("blocks/warped_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedNylium() {
            return get("blocks/warped_nylium");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedPlanks() {
            return get("blocks/warped_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedPressurePlate() {
            return get("blocks/warped_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedRoots() {
            return get("blocks/warped_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedSign() {
            return get("blocks/warped_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedSlab() {
            return get("blocks/warped_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedStairs() {
            return get("blocks/warped_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedStem() {
            return get("blocks/warped_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedTrapdoor() {
            return get("blocks/warped_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedWartBlock() {
            return get("blocks/warped_wart_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weepingVines() {
            return get("blocks/weeping_vines");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weepingVinesPlant() {
            return get("blocks/weeping_vines_plant");
        }

    }

    static class LootsChestImpl extends Minecraft1140PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bastionBridge() {
            return get("chests/bastion_bridge");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bastionHoglinStable() {
            return get("chests/bastion_hoglin_stable");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bastionOther() {
            return get("chests/bastion_other");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bastionTreasure() {
            return get("chests/bastion_treasure");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ruinedPortal() {
            return get("chests/ruined_portal");
        }

    }

    static class LootsEntityImpl extends Minecraft1150PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> hoglin() {
            return get("entities/hoglin");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> piglin() {
            return get("entities/piglin");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strider() {
            return get("entities/strider");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> zoglin() {
            return get("entities/zoglin");
        }

    }

    static class LootsGameplayImpl extends Minecraft1140PlatformImpl.LootsGameplayImpl implements LootsGameplay {

        public LootsGameplayImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> piglinBartering() {
            return get("gameplay/piglin_bartering");
        }

    }

    static class BiomesImpl extends Minecraft1140PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> basaltDeltas() {
            return get("basalt_deltas");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> crimsonForest() {
            return get("crimson_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> soulSandValley() {
            return get("soul_sand_valley");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> warpedForest() {
            return get("warped_forest");
        }

    }

    static class DecorationsImpl extends Minecraft1140PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> basaltBlobs() {
            return get("basalt_blobs");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> basaltPillar() {
            return get("basalt_pillar");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> blackstoneBlobs() {
            return get("blackstone_blobs");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> crimsonForestVegetation() {
            return get("crimson_forest_vegetation");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> crimsonFungi() {
            return get("crimson_fungi");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> delta() {
            return get("delta");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> largeBasaltColumns() {
            return get("large_basalt_columns");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> netherSprouts() {
            return get("nether_sprouts");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreAncientDebrisLarge() {
            return get("ore_ancient_debris_large");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreBlackstone() {
            return get("ore_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDebrisSmall() {
            return get("ore_debris_small");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreGoldDeltas() {
            return get("ore_gold_deltas");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreGoldNether() {
            return get("ore_gold_nether");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreGravelNether() {
            return get("ore_gravel_nether");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreQuartzDeltas() {
            return get("ore_quartz_deltas");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreSoulSand() {
            return get("ore_soul_sand");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchCrimsonRoots() {
            return get("patch_crimson_roots");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSoulFire() {
            return get("patch_soul_fire");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> smallBasaltColumns() {
            return get("small_basalt_columns");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springClosedDouble() {
            return get("spring_closed_double");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springDelta() {
            return get("spring_delta");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> twistingVines() {
            return get("twisting_vines");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> warpedForestVegetation() {
            return get("warped_forest_vegetation");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> warpedFungi() {
            return get("warped_fungi");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> weepingVines() {
            return get("weeping_vines");
        }

    }

    static class StructuresImpl extends Minecraft1140PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> bastionRemnant() {
            return get("bastion_remnant");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> netherFossil() {
            return get("nether_fossil");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortal() {
            return get("ruined_portal");
        }

    }

    static class CommandsImpl extends Minecraft1150PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> attribute() {
            return get("attribute");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> locatebiome() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "locatebiome"));
        }

    }

    static class PropertiesBlockImpl extends Minecraft1150PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallEast() {
            return getConstrained("andesite_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallNorth() {
            return getConstrained("andesite_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallSouth() {
            return getConstrained("andesite_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallWest() {
            return getConstrained("andesite_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> basaltAxis() {
            return getConstrained("basalt/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneSlabType() {
            return getConstrained("blackstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneSlabWaterlogged() {
            return getConstrained("blackstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsFacing() {
            return getConstrained("blackstone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsHalf() {
            return getConstrained("blackstone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsShape() {
            return getConstrained("blackstone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsWaterlogged() {
            return getConstrained("blackstone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallEast() {
            return getConstrained("blackstone_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallNorth() {
            return getConstrained("blackstone_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallSouth() {
            return getConstrained("blackstone_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallUp() {
            return getConstrained("blackstone_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallWaterlogged() {
            return getConstrained("blackstone_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallWest() {
            return getConstrained("blackstone_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallEast() {
            return getConstrained("brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallNorth() {
            return getConstrained("brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallSouth() {
            return getConstrained("brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallWest() {
            return getConstrained("brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chainWaterlogged() {
            return getConstrained("chain/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallEast() {
            return getConstrained("cobblestone_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallNorth() {
            return getConstrained("cobblestone_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallSouth() {
            return getConstrained("cobblestone_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallWest() {
            return getConstrained("cobblestone_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonFace() {
            return getConstrained("crimson_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonFacing() {
            return getConstrained("crimson_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonPowered() {
            return getConstrained("crimson_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorFacing() {
            return getConstrained("crimson_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorHalf() {
            return getConstrained("crimson_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorHinge() {
            return getConstrained("crimson_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorOpen() {
            return getConstrained("crimson_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorPowered() {
            return getConstrained("crimson_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceEast() {
            return getConstrained("crimson_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceNorth() {
            return getConstrained("crimson_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceSouth() {
            return getConstrained("crimson_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceWaterlogged() {
            return getConstrained("crimson_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceWest() {
            return getConstrained("crimson_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateFacing() {
            return getConstrained("crimson_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateInWall() {
            return getConstrained("crimson_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateOpen() {
            return getConstrained("crimson_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGatePowered() {
            return getConstrained("crimson_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHyphaeAxis() {
            return getConstrained("crimson_hyphae/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonPressurePlatePowered() {
            return getConstrained("crimson_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSignRotation() {
            return getConstrained("crimson_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSignWaterlogged() {
            return getConstrained("crimson_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSlabType() {
            return getConstrained("crimson_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSlabWaterlogged() {
            return getConstrained("crimson_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsFacing() {
            return getConstrained("crimson_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsHalf() {
            return getConstrained("crimson_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsShape() {
            return getConstrained("crimson_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsWaterlogged() {
            return getConstrained("crimson_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStemAxis() {
            return getConstrained("crimson_stem/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorFacing() {
            return getConstrained("crimson_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorHalf() {
            return getConstrained("crimson_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorOpen() {
            return getConstrained("crimson_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorPowered() {
            return getConstrained("crimson_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorWaterlogged() {
            return getConstrained("crimson_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallSignFacing() {
            return getConstrained("crimson_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallSignWaterlogged() {
            return getConstrained("crimson_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallEast() {
            return getConstrained("diorite_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallNorth() {
            return getConstrained("diorite_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallSouth() {
            return getConstrained("diorite_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallWest() {
            return getConstrained("diorite_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallEast() {
            return getConstrained("end_stone_brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallNorth() {
            return getConstrained("end_stone_brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallSouth() {
            return getConstrained("end_stone_brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallWest() {
            return getConstrained("end_stone_brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallEast() {
            return getConstrained("granite_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallNorth() {
            return getConstrained("granite_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallSouth() {
            return getConstrained("granite_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallWest() {
            return getConstrained("granite_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jigsawOrientation() {
            return getConstrained("jigsaw/orientation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallEast() {
            return getConstrained("mossy_cobblestone_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallNorth() {
            return getConstrained("mossy_cobblestone_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallSouth() {
            return getConstrained("mossy_cobblestone_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWest() {
            return getConstrained("mossy_cobblestone_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallEast() {
            return getConstrained("mossy_stone_brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallNorth() {
            return getConstrained("mossy_stone_brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallSouth() {
            return getConstrained("mossy_stone_brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallWest() {
            return getConstrained("mossy_stone_brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallEast() {
            return getConstrained("nether_brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallNorth() {
            return getConstrained("nether_brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallSouth() {
            return getConstrained("nether_brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallWest() {
            return getConstrained("nether_brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBasaltAxis() {
            return getConstrained("polished_basalt/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickSlabType() {
            return getConstrained("polished_blackstone_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickSlabWaterlogged() {
            return getConstrained("polished_blackstone_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsFacing() {
            return getConstrained("polished_blackstone_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsHalf() {
            return getConstrained("polished_blackstone_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsShape() {
            return getConstrained("polished_blackstone_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsWaterlogged() {
            return getConstrained("polished_blackstone_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallEast() {
            return getConstrained("polished_blackstone_brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallNorth() {
            return getConstrained("polished_blackstone_brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallSouth() {
            return getConstrained("polished_blackstone_brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallUp() {
            return getConstrained("polished_blackstone_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallWaterlogged() {
            return getConstrained("polished_blackstone_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallWest() {
            return getConstrained("polished_blackstone_brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonFace() {
            return getConstrained("polished_blackstone_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonFacing() {
            return getConstrained("polished_blackstone_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonPowered() {
            return getConstrained("polished_blackstone_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstonePressurePlatePowered() {
            return getConstrained("polished_blackstone_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneSlabType() {
            return getConstrained("polished_blackstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneSlabWaterlogged() {
            return getConstrained("polished_blackstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsFacing() {
            return getConstrained("polished_blackstone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsHalf() {
            return getConstrained("polished_blackstone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsShape() {
            return getConstrained("polished_blackstone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsWaterlogged() {
            return getConstrained("polished_blackstone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallEast() {
            return getConstrained("polished_blackstone_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallNorth() {
            return getConstrained("polished_blackstone_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallSouth() {
            return getConstrained("polished_blackstone_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallUp() {
            return getConstrained("polished_blackstone_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallWaterlogged() {
            return getConstrained("polished_blackstone_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallWest() {
            return getConstrained("polished_blackstone_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallEast() {
            return getConstrained("prismarine_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallNorth() {
            return getConstrained("prismarine_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallSouth() {
            return getConstrained("prismarine_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallWest() {
            return getConstrained("prismarine_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallEast() {
            return getConstrained("red_nether_brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallNorth() {
            return getConstrained("red_nether_brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallSouth() {
            return getConstrained("red_nether_brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallWest() {
            return getConstrained("red_nether_brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallEast() {
            return getConstrained("red_sandstone_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallNorth() {
            return getConstrained("red_sandstone_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallSouth() {
            return getConstrained("red_sandstone_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallWest() {
            return getConstrained("red_sandstone_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> respawnAnchorCharges() {
            return getConstrained("respawn_anchor/charges");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallEast() {
            return getConstrained("sandstone_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallNorth() {
            return getConstrained("sandstone_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallSouth() {
            return getConstrained("sandstone_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallWest() {
            return getConstrained("sandstone_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireFacing() {
            return getConstrained("soul_campfire/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireLit() {
            return getConstrained("soul_campfire/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireSignalFire() {
            return getConstrained("soul_campfire/signal_fire");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireWaterlogged() {
            return getConstrained("soul_campfire/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternHanging() {
            return getConstrained("soul_lantern/hanging");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> soulWallTorchFacing() {
            return getConstrained("soul_wall_torch/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallEast() {
            return getConstrained("stone_brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallNorth() {
            return getConstrained("stone_brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallSouth() {
            return getConstrained("stone_brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallWest() {
            return getConstrained("stone_brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCrimsonHyphaeAxis() {
            return getConstrained("stripped_crimson_hyphae/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCrimsonStemAxis() {
            return getConstrained("stripped_crimson_stem/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedHyphaeAxis() {
            return getConstrained("stripped_warped_hyphae/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedStemAxis() {
            return getConstrained("stripped_warped_stem/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> targetPower() {
            return getConstrained("target/power");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> twistingVinesAge() {
            return getConstrained("twisting_vines/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonFace() {
            return getConstrained("warped_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonFacing() {
            return getConstrained("warped_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonPowered() {
            return getConstrained("warped_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorFacing() {
            return getConstrained("warped_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorHalf() {
            return getConstrained("warped_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorHinge() {
            return getConstrained("warped_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorOpen() {
            return getConstrained("warped_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorPowered() {
            return getConstrained("warped_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceEast() {
            return getConstrained("warped_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceNorth() {
            return getConstrained("warped_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceSouth() {
            return getConstrained("warped_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceWaterlogged() {
            return getConstrained("warped_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceWest() {
            return getConstrained("warped_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateFacing() {
            return getConstrained("warped_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateInWall() {
            return getConstrained("warped_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateOpen() {
            return getConstrained("warped_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGatePowered() {
            return getConstrained("warped_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHyphaeAxis() {
            return getConstrained("warped_hyphae/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedPressurePlatePowered() {
            return getConstrained("warped_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSignRotation() {
            return getConstrained("warped_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSignWaterlogged() {
            return getConstrained("warped_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSlabType() {
            return getConstrained("warped_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSlabWaterlogged() {
            return getConstrained("warped_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsFacing() {
            return getConstrained("warped_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsHalf() {
            return getConstrained("warped_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsShape() {
            return getConstrained("warped_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsWaterlogged() {
            return getConstrained("warped_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStemAxis() {
            return getConstrained("warped_stem/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorFacing() {
            return getConstrained("warped_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorHalf() {
            return getConstrained("warped_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorOpen() {
            return getConstrained("warped_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorPowered() {
            return getConstrained("warped_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorWaterlogged() {
            return getConstrained("warped_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallSignFacing() {
            return getConstrained("warped_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallSignWaterlogged() {
            return getConstrained("warped_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weepingVinesAge() {
            return getConstrained("weeping_vines/age");
        }

    }

    static class ShadersImpl extends Minecraft180PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> transparency() {
            return get("shaders/program/transparency");
        }

    }

    static class ImagesBlockImpl extends Minecraft1150PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> ancientDebrisSide() {
            return get("textures/block/ancient_debris_side.png");
        }

        @Override
        public @Nullable Resource<Image> ancientDebrisTop() {
            return get("textures/block/ancient_debris_top.png");
        }

        @Override
        public @Nullable Resource<Image> basaltSide() {
            return get("textures/block/basalt_side.png");
        }

        @Override
        public @Nullable Resource<Image> basaltTop() {
            return get("textures/block/basalt_top.png");
        }

        @Override
        public @Nullable Resource<Image> blackstone() {
            return get("textures/block/blackstone.png");
        }

        @Override
        public @Nullable Resource<Image> blackstoneTop() {
            return get("textures/block/blackstone_top.png");
        }

        @Override
        public @Nullable Resource<Image> chain() {
            return get("textures/block/chain.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledNetherBricks() {
            return get("textures/block/chiseled_nether_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledPolishedBlackstone() {
            return get("textures/block/chiseled_polished_blackstone.png");
        }

        @Override
        public @Nullable Resource<Image> crackedNetherBricks() {
            return get("textures/block/cracked_nether_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> crackedPolishedBlackstoneBricks() {
            return get("textures/block/cracked_polished_blackstone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonDoorBottom() {
            return get("textures/block/crimson_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonDoorTop() {
            return get("textures/block/crimson_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonFungus() {
            return get("textures/block/crimson_fungus.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonNylium() {
            return get("textures/block/crimson_nylium.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonNyliumSide() {
            return get("textures/block/crimson_nylium_side.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonPlanks() {
            return get("textures/block/crimson_planks.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonRoots() {
            return get("textures/block/crimson_roots.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonRootsPot() {
            return get("textures/block/crimson_roots_pot.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonStem() {
            return get("textures/block/crimson_stem.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonStemTop() {
            return get("textures/block/crimson_stem_top.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonTrapdoor() {
            return get("textures/block/crimson_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> cryingObsidian() {
            return get("textures/block/crying_obsidian.png");
        }

        @Override
        public @Nullable Resource<Image> gildedBlackstone() {
            return get("textures/block/gilded_blackstone.png");
        }

        @Override
        public @Nullable Resource<Image> jigsawLock() {
            return get("textures/block/jigsaw_lock.png");
        }

        @Override
        public @Nullable Resource<Image> lodestoneSide() {
            return get("textures/block/lodestone_side.png");
        }

        @Override
        public @Nullable Resource<Image> lodestoneTop() {
            return get("textures/block/lodestone_top.png");
        }

        @Override
        public @Nullable Resource<Image> netherGoldOre() {
            return get("textures/block/nether_gold_ore.png");
        }

        @Override
        public @Nullable Resource<Image> netherSprouts() {
            return get("textures/block/nether_sprouts.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteBlock() {
            return get("textures/block/netherite_block.png");
        }

        @Override
        public @Nullable Resource<Image> polishedBasaltSide() {
            return get("textures/block/polished_basalt_side.png");
        }

        @Override
        public @Nullable Resource<Image> polishedBasaltTop() {
            return get("textures/block/polished_basalt_top.png");
        }

        @Override
        public @Nullable Resource<Image> polishedBlackstone() {
            return get("textures/block/polished_blackstone.png");
        }

        @Override
        public @Nullable Resource<Image> polishedBlackstoneBricks() {
            return get("textures/block/polished_blackstone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> quartzBricks() {
            return get("textures/block/quartz_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> respawnAnchorBottom() {
            return get("textures/block/respawn_anchor_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> respawnAnchorSide0() {
            return get("textures/block/respawn_anchor_side0.png");
        }

        @Override
        public @Nullable Resource<Image> respawnAnchorSide1() {
            return get("textures/block/respawn_anchor_side1.png");
        }

        @Override
        public @Nullable Resource<Image> respawnAnchorSide2() {
            return get("textures/block/respawn_anchor_side2.png");
        }

        @Override
        public @Nullable Resource<Image> respawnAnchorSide3() {
            return get("textures/block/respawn_anchor_side3.png");
        }

        @Override
        public @Nullable Resource<Image> respawnAnchorSide4() {
            return get("textures/block/respawn_anchor_side4.png");
        }

        @Override
        public @Nullable Resource<Image> respawnAnchorTop() {
            return get("textures/block/respawn_anchor_top.png");
        }

        @Override
        public @Nullable Resource<Image> respawnAnchorTopOff() {
            return get("textures/block/respawn_anchor_top_off.png");
        }

        @Override
        public @Nullable Resource<Image> shroomlight() {
            return get("textures/block/shroomlight.png");
        }

        @Override
        public @Nullable Resource<Image> soulCampfireFire() {
            return get("textures/block/soul_campfire_fire.png");
        }

        @Override
        public @Nullable Resource<Image> soulCampfireLogLit() {
            return get("textures/block/soul_campfire_log_lit.png");
        }

        @Override
        public @Nullable Resource<Image> soulFire0() {
            return get("textures/block/soul_fire_0.png");
        }

        @Override
        public @Nullable Resource<Image> soulFire1() {
            return get("textures/block/soul_fire_1.png");
        }

        @Override
        public @Nullable Resource<Image> soulLantern() {
            return get("textures/block/soul_lantern.png");
        }

        @Override
        public @Nullable Resource<Image> soulSoil() {
            return get("textures/block/soul_soil.png");
        }

        @Override
        public @Nullable Resource<Image> soulTorch() {
            return get("textures/block/soul_torch.png");
        }

        @Override
        public @Nullable Resource<Image> strippedCrimsonStem() {
            return get("textures/block/stripped_crimson_stem.png");
        }

        @Override
        public @Nullable Resource<Image> strippedCrimsonStemTop() {
            return get("textures/block/stripped_crimson_stem_top.png");
        }

        @Override
        public @Nullable Resource<Image> strippedWarpedStem() {
            return get("textures/block/stripped_warped_stem.png");
        }

        @Override
        public @Nullable Resource<Image> strippedWarpedStemTop() {
            return get("textures/block/stripped_warped_stem_top.png");
        }

        @Override
        public @Nullable Resource<Image> targetSide() {
            return get("textures/block/target_side.png");
        }

        @Override
        public @Nullable Resource<Image> targetTop() {
            return get("textures/block/target_top.png");
        }

        @Override
        public @Nullable Resource<Image> twistingVines() {
            return get("textures/block/twisting_vines.png");
        }

        @Override
        public @Nullable Resource<Image> twistingVinesPlant() {
            return get("textures/block/twisting_vines_plant.png");
        }

        @Override
        public @Nullable Resource<Image> warpedDoorBottom() {
            return get("textures/block/warped_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> warpedDoorTop() {
            return get("textures/block/warped_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> warpedFungus() {
            return get("textures/block/warped_fungus.png");
        }

        @Override
        public @Nullable Resource<Image> warpedNylium() {
            return get("textures/block/warped_nylium.png");
        }

        @Override
        public @Nullable Resource<Image> warpedNyliumSide() {
            return get("textures/block/warped_nylium_side.png");
        }

        @Override
        public @Nullable Resource<Image> warpedPlanks() {
            return get("textures/block/warped_planks.png");
        }

        @Override
        public @Nullable Resource<Image> warpedRoots() {
            return get("textures/block/warped_roots.png");
        }

        @Override
        public @Nullable Resource<Image> warpedRootsPot() {
            return get("textures/block/warped_roots_pot.png");
        }

        @Override
        public @Nullable Resource<Image> warpedStem() {
            return get("textures/block/warped_stem.png");
        }

        @Override
        public @Nullable Resource<Image> warpedStemTop() {
            return get("textures/block/warped_stem_top.png");
        }

        @Override
        public @Nullable Resource<Image> warpedTrapdoor() {
            return get("textures/block/warped_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> warpedWartBlock() {
            return get("textures/block/warped_wart_block.png");
        }

        @Override
        public @Nullable Resource<Image> weepingVines() {
            return get("textures/block/weeping_vines.png");
        }

        @Override
        public @Nullable Resource<Image> weepingVinesPlant() {
            return get("textures/block/weeping_vines_plant.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1150PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bannerPiglin() {
            return get("textures/entity/banner/piglin.png");
        }

        @Override
        public @Nullable Resource<Image> hoglinHoglin() {
            return get("textures/entity/hoglin/hoglin.png");
        }

        @Override
        public @Nullable Resource<Image> hoglinZoglin() {
            return get("textures/entity/hoglin/zoglin.png");
        }

        @Override
        public @Nullable Resource<Image> piglinPiglin() {
            return get("textures/entity/piglin/piglin.png");
        }

        @Override
        public @Nullable Resource<Image> piglinZombifiedPiglin() {
            return get("textures/entity/piglin/zombified_piglin.png");
        }

        @Override
        public @Nullable Resource<Image> shieldPiglin() {
            return get("textures/entity/shield/piglin.png");
        }

        @Override
        public @Nullable Resource<Image> signsCrimson() {
            return get("textures/entity/signs/crimson.png");
        }

        @Override
        public @Nullable Resource<Image> signsWarped() {
            return get("textures/entity/signs/warped.png");
        }

        @Override
        public @Nullable Resource<Image> striderStrider() {
            return get("textures/entity/strider/strider.png");
        }

        @Override
        public @Nullable Resource<Image> striderStriderCold() {
            return get("textures/entity/strider/strider_cold.png");
        }

        @Override
        public @Nullable Resource<Image> striderStriderSaddle() {
            return get("textures/entity/strider/strider_saddle.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1150PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> containerGamemodeSwitcher() {
            return get("textures/gui/container/gamemode_switcher.png");
        }

        @Override
        public @Nullable Resource<Image> containerSmithing() {
            return get("textures/gui/container/smithing.png");
        }

        @Override
        public @Nullable Resource<Image> titleMojangstudios() {
            return get("textures/gui/title/mojangstudios.png");
        }

    }

    static class ImagesItemImpl extends Minecraft1150PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> chain() {
            return get("textures/item/chain.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonDoor() {
            return get("textures/item/crimson_door.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonSign() {
            return get("textures/item/crimson_sign.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscPigstep() {
            return get("textures/item/music_disc_pigstep.png");
        }

        @Override
        public @Nullable Resource<Image> netherSprouts() {
            return get("textures/item/nether_sprouts.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteAxe() {
            return get("textures/item/netherite_axe.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteBoots() {
            return get("textures/item/netherite_boots.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteChestplate() {
            return get("textures/item/netherite_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteHelmet() {
            return get("textures/item/netherite_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteHoe() {
            return get("textures/item/netherite_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteIngot() {
            return get("textures/item/netherite_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteLeggings() {
            return get("textures/item/netherite_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> netheritePickaxe() {
            return get("textures/item/netherite_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteScrap() {
            return get("textures/item/netherite_scrap.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteShovel() {
            return get("textures/item/netherite_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteSword() {
            return get("textures/item/netherite_sword.png");
        }

        @Override
        public @Nullable Resource<Image> piglinBannerPattern() {
            return get("textures/item/piglin_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> soulCampfire() {
            return get("textures/item/soul_campfire.png");
        }

        @Override
        public @Nullable Resource<Image> soulLantern() {
            return get("textures/item/soul_lantern.png");
        }

        @Override
        public @Nullable Resource<Image> warpedDoor() {
            return get("textures/item/warped_door.png");
        }

        @Override
        public @Nullable Resource<Image> warpedFungusOnAStick() {
            return get("textures/item/warped_fungus_on_a_stick.png");
        }

        @Override
        public @Nullable Resource<Image> warpedSign() {
            return get("textures/item/warped_sign.png");
        }

    }

    static class ImagesModelsImpl extends Minecraft1130PlatformImpl.ImagesModelsImpl implements ImagesModels {

        public ImagesModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> armorNetheriteLayer1() {
            return get("textures/models/armor/netherite_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> armorNetheriteLayer2() {
            return get("textures/models/armor/netherite_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> armorPiglinLeatherLayer1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> armorPiglinLeatherLayer1Overlay() {
            return null;
        }

    }

    static class ImagesParticleImpl extends Minecraft1140PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> soul0() {
            return get("textures/particle/soul_0.png");
        }

        @Override
        public @Nullable Resource<Image> soul1() {
            return get("textures/particle/soul_1.png");
        }

        @Override
        public @Nullable Resource<Image> soul10() {
            return get("textures/particle/soul_10.png");
        }

        @Override
        public @Nullable Resource<Image> soul2() {
            return get("textures/particle/soul_2.png");
        }

        @Override
        public @Nullable Resource<Image> soul3() {
            return get("textures/particle/soul_3.png");
        }

        @Override
        public @Nullable Resource<Image> soul4() {
            return get("textures/particle/soul_4.png");
        }

        @Override
        public @Nullable Resource<Image> soul5() {
            return get("textures/particle/soul_5.png");
        }

        @Override
        public @Nullable Resource<Image> soul6() {
            return get("textures/particle/soul_6.png");
        }

        @Override
        public @Nullable Resource<Image> soul7() {
            return get("textures/particle/soul_7.png");
        }

        @Override
        public @Nullable Resource<Image> soul8() {
            return get("textures/particle/soul_8.png");
        }

        @Override
        public @Nullable Resource<Image> soul9() {
            return get("textures/particle/soul_9.png");
        }

        @Override
        public @Nullable Resource<Image> soulFireFlame() {
            return get("textures/particle/soul_fire_flame.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1150PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaLogHorizontal() {
            return get("models/block/acacia_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> ancientDebris() {
            return get("models/block/ancient_debris.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteWallSideTall() {
            return get("models/block/andesite_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> basalt() {
            return get("models/block/basalt.json");
        }

        @Override
        public @Nullable Resource<Model> birchLogHorizontal() {
            return get("models/block/birch_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blackstone() {
            return get("models/block/blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneSlab() {
            return get("models/block/blackstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneSlabTop() {
            return get("models/block/blackstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneStairs() {
            return get("models/block/blackstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneStairsInner() {
            return get("models/block/blackstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneStairsOuter() {
            return get("models/block/blackstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneWallInventory() {
            return get("models/block/blackstone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneWallPost() {
            return get("models/block/blackstone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneWallSide() {
            return get("models/block/blackstone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneWallSideTall() {
            return get("models/block/blackstone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> brickWallSideTall() {
            return get("models/block/brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> chain() {
            return get("models/block/chain.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledNetherBricks() {
            return get("models/block/chiseled_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledPolishedBlackstone() {
            return get("models/block/chiseled_polished_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallSideTall() {
            return get("models/block/cobblestone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> crackedNetherBricks() {
            return get("models/block/cracked_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> crackedPolishedBlackstoneBricks() {
            return get("models/block/cracked_polished_blackstone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonButton() {
            return get("models/block/crimson_button.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonButtonInventory() {
            return get("models/block/crimson_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonButtonPressed() {
            return get("models/block/crimson_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonFenceGate() {
            return get("models/block/crimson_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonFenceGateOpen() {
            return get("models/block/crimson_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonFenceGateWall() {
            return get("models/block/crimson_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonFenceGateWallOpen() {
            return get("models/block/crimson_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonFenceInventory() {
            return get("models/block/crimson_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonFencePost() {
            return get("models/block/crimson_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonFenceSide() {
            return get("models/block/crimson_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonFungus() {
            return get("models/block/crimson_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonHyphae() {
            return get("models/block/crimson_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonNylium() {
            return get("models/block/crimson_nylium.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonPlanks() {
            return get("models/block/crimson_planks.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonPressurePlate() {
            return get("models/block/crimson_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonPressurePlateDown() {
            return get("models/block/crimson_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonRoots() {
            return get("models/block/crimson_roots.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonSign() {
            return get("models/block/crimson_sign.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonSlab() {
            return get("models/block/crimson_slab.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonSlabTop() {
            return get("models/block/crimson_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonStairs() {
            return get("models/block/crimson_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonStairsInner() {
            return get("models/block/crimson_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonStairsOuter() {
            return get("models/block/crimson_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonStem() {
            return get("models/block/crimson_stem.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonTrapdoorBottom() {
            return get("models/block/crimson_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonTrapdoorOpen() {
            return get("models/block/crimson_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonTrapdoorTop() {
            return get("models/block/crimson_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> cryingObsidian() {
            return get("models/block/crying_obsidian.json");
        }

        @Override
        public @Nullable Resource<Model> cubeColumnHorizontal() {
            return get("models/block/cube_column_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakLogHorizontal() {
            return get("models/block/dark_oak_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteWallSideTall() {
            return get("models/block/diorite_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickWallSideTall() {
            return get("models/block/end_stone_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> gildedBlackstone() {
            return get("models/block/gilded_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> graniteWallSideTall() {
            return get("models/block/granite_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> hayBlockHorizontal() {
            return get("models/block/hay_block_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> jungleLogHorizontal() {
            return get("models/block/jungle_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> lanternHanging() {
            return get("models/block/lantern_hanging.json");
        }

        @Override
        public @Nullable Resource<Model> lodestone() {
            return get("models/block/lodestone.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneWallSideTall() {
            return get("models/block/mossy_cobblestone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickWallSideTall() {
            return get("models/block/mossy_stone_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickWallSideTall() {
            return get("models/block/nether_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> netherGoldOre() {
            return get("models/block/nether_gold_ore.json");
        }

        @Override
        public @Nullable Resource<Model> netherSprouts() {
            return get("models/block/nether_sprouts.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBlock() {
            return get("models/block/netherite_block.json");
        }

        @Override
        public @Nullable Resource<Model> oakLogHorizontal() {
            return get("models/block/oak_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBasalt() {
            return get("models/block/polished_basalt.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstone() {
            return get("models/block/polished_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickSlab() {
            return get("models/block/polished_blackstone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickSlabTop() {
            return get("models/block/polished_blackstone_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickStairs() {
            return get("models/block/polished_blackstone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickStairsInner() {
            return get("models/block/polished_blackstone_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickStairsOuter() {
            return get("models/block/polished_blackstone_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickWallInventory() {
            return get("models/block/polished_blackstone_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickWallPost() {
            return get("models/block/polished_blackstone_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickWallSide() {
            return get("models/block/polished_blackstone_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickWallSideTall() {
            return get("models/block/polished_blackstone_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBricks() {
            return get("models/block/polished_blackstone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneButton() {
            return get("models/block/polished_blackstone_button.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneButtonInventory() {
            return get("models/block/polished_blackstone_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneButtonPressed() {
            return get("models/block/polished_blackstone_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstonePressurePlate() {
            return get("models/block/polished_blackstone_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstonePressurePlateDown() {
            return get("models/block/polished_blackstone_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneSlab() {
            return get("models/block/polished_blackstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneSlabTop() {
            return get("models/block/polished_blackstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneStairs() {
            return get("models/block/polished_blackstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneStairsInner() {
            return get("models/block/polished_blackstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneStairsOuter() {
            return get("models/block/polished_blackstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneWallInventory() {
            return get("models/block/polished_blackstone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneWallPost() {
            return get("models/block/polished_blackstone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneWallSide() {
            return get("models/block/polished_blackstone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneWallSideTall() {
            return get("models/block/polished_blackstone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> pottedCrimsonFungus() {
            return get("models/block/potted_crimson_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> pottedCrimsonRoots() {
            return get("models/block/potted_crimson_roots.json");
        }

        @Override
        public @Nullable Resource<Model> pottedWarpedFungus() {
            return get("models/block/potted_warped_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> pottedWarpedRoots() {
            return get("models/block/potted_warped_roots.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineWallSideTall() {
            return get("models/block/prismarine_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> purpurPillarHorizontal() {
            return get("models/block/purpur_pillar_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> quartzBricks() {
            return get("models/block/quartz_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> quartzPillarHorizontal() {
            return get("models/block/quartz_pillar_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickWallSideTall() {
            return get("models/block/red_nether_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneWallSideTall() {
            return get("models/block/red_sandstone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> respawnAnchor0() {
            return get("models/block/respawn_anchor_0.json");
        }

        @Override
        public @Nullable Resource<Model> respawnAnchor1() {
            return get("models/block/respawn_anchor_1.json");
        }

        @Override
        public @Nullable Resource<Model> respawnAnchor2() {
            return get("models/block/respawn_anchor_2.json");
        }

        @Override
        public @Nullable Resource<Model> respawnAnchor3() {
            return get("models/block/respawn_anchor_3.json");
        }

        @Override
        public @Nullable Resource<Model> respawnAnchor4() {
            return get("models/block/respawn_anchor_4.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneWallSideTall() {
            return get("models/block/sandstone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> shroomlight() {
            return get("models/block/shroomlight.json");
        }

        @Override
        public @Nullable Resource<Model> soulCampfire() {
            return get("models/block/soul_campfire.json");
        }

        @Override
        public @Nullable Resource<Model> soulFireFloor0() {
            return get("models/block/soul_fire_floor0.json");
        }

        @Override
        public @Nullable Resource<Model> soulFireFloor1() {
            return get("models/block/soul_fire_floor1.json");
        }

        @Override
        public @Nullable Resource<Model> soulFireSide0() {
            return get("models/block/soul_fire_side0.json");
        }

        @Override
        public @Nullable Resource<Model> soulFireSide1() {
            return get("models/block/soul_fire_side1.json");
        }

        @Override
        public @Nullable Resource<Model> soulFireSideAlt0() {
            return get("models/block/soul_fire_side_alt0.json");
        }

        @Override
        public @Nullable Resource<Model> soulFireSideAlt1() {
            return get("models/block/soul_fire_side_alt1.json");
        }

        @Override
        public @Nullable Resource<Model> soulLantern() {
            return get("models/block/soul_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> soulLanternHanging() {
            return get("models/block/soul_lantern_hanging.json");
        }

        @Override
        public @Nullable Resource<Model> soulSoil() {
            return get("models/block/soul_soil.json");
        }

        @Override
        public @Nullable Resource<Model> soulTorch() {
            return get("models/block/soul_torch.json");
        }

        @Override
        public @Nullable Resource<Model> soulWallTorch() {
            return get("models/block/soul_wall_torch.json");
        }

        @Override
        public @Nullable Resource<Model> spruceLogHorizontal() {
            return get("models/block/spruce_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickWallSideTall() {
            return get("models/block/stone_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> strippedAcaciaLogHorizontal() {
            return get("models/block/stripped_acacia_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> strippedBirchLogHorizontal() {
            return get("models/block/stripped_birch_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCrimsonHyphae() {
            return get("models/block/stripped_crimson_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCrimsonStem() {
            return get("models/block/stripped_crimson_stem.json");
        }

        @Override
        public @Nullable Resource<Model> strippedDarkOakLogHorizontal() {
            return get("models/block/stripped_dark_oak_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> strippedJungleLogHorizontal() {
            return get("models/block/stripped_jungle_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> strippedOakLogHorizontal() {
            return get("models/block/stripped_oak_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> strippedSpruceLogHorizontal() {
            return get("models/block/stripped_spruce_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> strippedWarpedHyphae() {
            return get("models/block/stripped_warped_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> strippedWarpedStem() {
            return get("models/block/stripped_warped_stem.json");
        }

        @Override
        public @Nullable Resource<Model> target() {
            return get("models/block/target.json");
        }

        @Override
        public @Nullable Resource<Model> templateAnvil() {
            return get("models/block/template_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> templateCampfire() {
            return get("models/block/template_campfire.json");
        }

        @Override
        public @Nullable Resource<Model> templateChorusFlower() {
            return get("models/block/template_chorus_flower.json");
        }

        @Override
        public @Nullable Resource<Model> templateCommandBlock() {
            return get("models/block/template_command_block.json");
        }

        @Override
        public @Nullable Resource<Model> templateDaylightDetector() {
            return get("models/block/template_daylight_detector.json");
        }

        @Override
        public @Nullable Resource<Model> templateFireFloor() {
            return get("models/block/template_fire_floor.json");
        }

        @Override
        public @Nullable Resource<Model> templateFireSide() {
            return get("models/block/template_fire_side.json");
        }

        @Override
        public @Nullable Resource<Model> templateFireSideAlt() {
            return get("models/block/template_fire_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> templateFireUp() {
            return get("models/block/template_fire_up.json");
        }

        @Override
        public @Nullable Resource<Model> templateFireUpAlt() {
            return get("models/block/template_fire_up_alt.json");
        }

        @Override
        public @Nullable Resource<Model> templateFourTurtleEggs() {
            return get("models/block/template_four_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> templateHangingLantern() {
            return get("models/block/template_hanging_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> templateLantern() {
            return get("models/block/template_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> templateSeagrass() {
            return get("models/block/template_seagrass.json");
        }

        @Override
        public @Nullable Resource<Model> templateSingleFace() {
            return get("models/block/template_single_face.json");
        }

        @Override
        public @Nullable Resource<Model> templateThreeTurtleEggs() {
            return get("models/block/template_three_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> templateTorchWall() {
            return get("models/block/template_torch_wall.json");
        }

        @Override
        public @Nullable Resource<Model> templateTurtleEgg() {
            return get("models/block/template_turtle_egg.json");
        }

        @Override
        public @Nullable Resource<Model> templateTwoTurtleEggs() {
            return get("models/block/template_two_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> templateWallSideTall() {
            return get("models/block/template_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> tintedFlowerPotCross() {
            return get("models/block/tinted_flower_pot_cross.json");
        }

        @Override
        public @Nullable Resource<Model> twistingVines() {
            return get("models/block/twisting_vines.json");
        }

        @Override
        public @Nullable Resource<Model> twistingVinesPlant() {
            return get("models/block/twisting_vines_plant.json");
        }

        @Override
        public @Nullable Resource<Model> warpedButton() {
            return get("models/block/warped_button.json");
        }

        @Override
        public @Nullable Resource<Model> warpedButtonInventory() {
            return get("models/block/warped_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> warpedButtonPressed() {
            return get("models/block/warped_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> warpedDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedFenceGate() {
            return get("models/block/warped_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFenceGateOpen() {
            return get("models/block/warped_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFenceGateWall() {
            return get("models/block/warped_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFenceGateWallOpen() {
            return get("models/block/warped_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFenceInventory() {
            return get("models/block/warped_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFencePost() {
            return get("models/block/warped_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFenceSide() {
            return get("models/block/warped_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFungus() {
            return get("models/block/warped_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> warpedHyphae() {
            return get("models/block/warped_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> warpedNylium() {
            return get("models/block/warped_nylium.json");
        }

        @Override
        public @Nullable Resource<Model> warpedPlanks() {
            return get("models/block/warped_planks.json");
        }

        @Override
        public @Nullable Resource<Model> warpedPressurePlate() {
            return get("models/block/warped_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> warpedPressurePlateDown() {
            return get("models/block/warped_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> warpedRoots() {
            return get("models/block/warped_roots.json");
        }

        @Override
        public @Nullable Resource<Model> warpedSign() {
            return get("models/block/warped_sign.json");
        }

        @Override
        public @Nullable Resource<Model> warpedSlab() {
            return get("models/block/warped_slab.json");
        }

        @Override
        public @Nullable Resource<Model> warpedSlabTop() {
            return get("models/block/warped_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> warpedStairs() {
            return get("models/block/warped_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> warpedStairsInner() {
            return get("models/block/warped_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> warpedStairsOuter() {
            return get("models/block/warped_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> warpedStem() {
            return get("models/block/warped_stem.json");
        }

        @Override
        public @Nullable Resource<Model> warpedTrapdoorBottom() {
            return get("models/block/warped_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> warpedTrapdoorOpen() {
            return get("models/block/warped_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> warpedTrapdoorTop() {
            return get("models/block/warped_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> warpedWartBlock() {
            return get("models/block/warped_wart_block.json");
        }

        @Override
        public @Nullable Resource<Model> weepingVines() {
            return get("models/block/weeping_vines.json");
        }

        @Override
        public @Nullable Resource<Model> weepingVinesPlant() {
            return get("models/block/weeping_vines_plant.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1150PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> ancientDebris() {
            return get("models/item/ancient_debris.json");
        }

        @Override
        public @Nullable Resource<Model> basalt() {
            return get("models/item/basalt.json");
        }

        @Override
        public @Nullable Resource<Model> blackstone() {
            return get("models/item/blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneSlab() {
            return get("models/item/blackstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneStairs() {
            return get("models/item/blackstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blackstoneWall() {
            return get("models/item/blackstone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> chain() {
            return get("models/item/chain.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledNetherBricks() {
            return get("models/item/chiseled_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledPolishedBlackstone() {
            return get("models/item/chiseled_polished_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> crackedNetherBricks() {
            return get("models/item/cracked_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> crackedPolishedBlackstoneBricks() {
            return get("models/item/cracked_polished_blackstone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonButton() {
            return get("models/item/crimson_button.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonDoor() {
            return get("models/item/crimson_door.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonFence() {
            return get("models/item/crimson_fence.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonFenceGate() {
            return get("models/item/crimson_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonFungus() {
            return get("models/item/crimson_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonHyphae() {
            return get("models/item/crimson_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonNylium() {
            return get("models/item/crimson_nylium.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonPlanks() {
            return get("models/item/crimson_planks.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonPressurePlate() {
            return get("models/item/crimson_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonRoots() {
            return get("models/item/crimson_roots.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonSign() {
            return get("models/item/crimson_sign.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonSlab() {
            return get("models/item/crimson_slab.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonStairs() {
            return get("models/item/crimson_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonStem() {
            return get("models/item/crimson_stem.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonTrapdoor() {
            return get("models/item/crimson_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> cryingObsidian() {
            return get("models/item/crying_obsidian.json");
        }

        @Override
        public @Nullable Resource<Model> gildedBlackstone() {
            return get("models/item/gilded_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> hoglinSpawnEgg() {
            return get("models/item/hoglin_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> lodestone() {
            return get("models/item/lodestone.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscPigstep() {
            return get("models/item/music_disc_pigstep.json");
        }

        @Override
        public @Nullable Resource<Model> netherGoldOre() {
            return get("models/item/nether_gold_ore.json");
        }

        @Override
        public @Nullable Resource<Model> netherSprouts() {
            return get("models/item/nether_sprouts.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteAxe() {
            return get("models/item/netherite_axe.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBlock() {
            return get("models/item/netherite_block.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBoots() {
            return get("models/item/netherite_boots.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplate() {
            return get("models/item/netherite_chestplate.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmet() {
            return get("models/item/netherite_helmet.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHoe() {
            return get("models/item/netherite_hoe.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteIngot() {
            return get("models/item/netherite_ingot.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggings() {
            return get("models/item/netherite_leggings.json");
        }

        @Override
        public @Nullable Resource<Model> netheritePickaxe() {
            return get("models/item/netherite_pickaxe.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteScrap() {
            return get("models/item/netherite_scrap.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteShovel() {
            return get("models/item/netherite_shovel.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteSword() {
            return get("models/item/netherite_sword.json");
        }

        @Override
        public @Nullable Resource<Model> piglinBannerPattern() {
            return get("models/item/piglin_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> piglinSpawnEgg() {
            return get("models/item/piglin_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBasalt() {
            return get("models/item/polished_basalt.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstone() {
            return get("models/item/polished_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickSlab() {
            return get("models/item/polished_blackstone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickStairs() {
            return get("models/item/polished_blackstone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBrickWall() {
            return get("models/item/polished_blackstone_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneBricks() {
            return get("models/item/polished_blackstone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneButton() {
            return get("models/item/polished_blackstone_button.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstonePressurePlate() {
            return get("models/item/polished_blackstone_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneSlab() {
            return get("models/item/polished_blackstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneStairs() {
            return get("models/item/polished_blackstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedBlackstoneWall() {
            return get("models/item/polished_blackstone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> quartzBricks() {
            return get("models/item/quartz_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> respawnAnchor() {
            return get("models/item/respawn_anchor.json");
        }

        @Override
        public @Nullable Resource<Model> shroomlight() {
            return get("models/item/shroomlight.json");
        }

        @Override
        public @Nullable Resource<Model> soulCampfire() {
            return get("models/item/soul_campfire.json");
        }

        @Override
        public @Nullable Resource<Model> soulLantern() {
            return get("models/item/soul_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> soulSoil() {
            return get("models/item/soul_soil.json");
        }

        @Override
        public @Nullable Resource<Model> soulTorch() {
            return get("models/item/soul_torch.json");
        }

        @Override
        public @Nullable Resource<Model> striderSpawnEgg() {
            return get("models/item/strider_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCrimsonHyphae() {
            return get("models/item/stripped_crimson_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCrimsonStem() {
            return get("models/item/stripped_crimson_stem.json");
        }

        @Override
        public @Nullable Resource<Model> strippedWarpedHyphae() {
            return get("models/item/stripped_warped_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> strippedWarpedStem() {
            return get("models/item/stripped_warped_stem.json");
        }

        @Override
        public @Nullable Resource<Model> target() {
            return get("models/item/target.json");
        }

        @Override
        public @Nullable Resource<Model> twistingVines() {
            return get("models/item/twisting_vines.json");
        }

        @Override
        public @Nullable Resource<Model> warpedButton() {
            return get("models/item/warped_button.json");
        }

        @Override
        public @Nullable Resource<Model> warpedDoor() {
            return get("models/item/warped_door.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFence() {
            return get("models/item/warped_fence.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFenceGate() {
            return get("models/item/warped_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFungus() {
            return get("models/item/warped_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> warpedFungusOnAStick() {
            return get("models/item/warped_fungus_on_a_stick.json");
        }

        @Override
        public @Nullable Resource<Model> warpedHyphae() {
            return get("models/item/warped_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> warpedNylium() {
            return get("models/item/warped_nylium.json");
        }

        @Override
        public @Nullable Resource<Model> warpedPlanks() {
            return get("models/item/warped_planks.json");
        }

        @Override
        public @Nullable Resource<Model> warpedPressurePlate() {
            return get("models/item/warped_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> warpedRoots() {
            return get("models/item/warped_roots.json");
        }

        @Override
        public @Nullable Resource<Model> warpedSign() {
            return get("models/item/warped_sign.json");
        }

        @Override
        public @Nullable Resource<Model> warpedSlab() {
            return get("models/item/warped_slab.json");
        }

        @Override
        public @Nullable Resource<Model> warpedStairs() {
            return get("models/item/warped_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> warpedStem() {
            return get("models/item/warped_stem.json");
        }

        @Override
        public @Nullable Resource<Model> warpedTrapdoor() {
            return get("models/item/warped_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> warpedWartBlock() {
            return get("models/item/warped_wart_block.json");
        }

        @Override
        public @Nullable Resource<Model> weepingVines() {
            return get("models/item/weeping_vines.json");
        }

        @Override
        public @Nullable Resource<Model> zoglinSpawnEgg() {
            return get("models/item/zoglin_spawn_egg.json");
        }

    }

    static class LanguagesImpl extends Minecraft1150PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> furIt() {
            return get("lang/fur_it.json");
        }

        @Override
        public @Nullable Resource<Language> tok() {
            return get("lang/tok.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1150PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag beaconBaseBlocks() {
            return Feature.Tag.of("minecraft", "beacon_base_blocks");
        }

        @Override
        public @NotNull Feature.Tag campfires() {
            return Feature.Tag.of("minecraft", "campfires");
        }

        @Override
        public @NotNull Feature.Tag climbable() {
            return Feature.Tag.of("minecraft", "climbable");
        }

        @Override
        public @NotNull Feature.Tag crimsonStems() {
            return Feature.Tag.of("minecraft", "crimson_stems");
        }

        @Override
        public @NotNull Feature.Tag fenceGates() {
            return Feature.Tag.of("minecraft", "fence_gates");
        }

        @Override
        public @NotNull Feature.Tag fire() {
            return Feature.Tag.of("minecraft", "fire");
        }

        @Override
        public @NotNull Feature.Tag goldOres() {
            return Feature.Tag.of("minecraft", "gold_ores");
        }

        @Override
        public @NotNull Feature.Tag guardedByPiglins() {
            return Feature.Tag.of("minecraft", "guarded_by_piglins");
        }

        @Override
        public @NotNull Feature.Tag hoglinRepellents() {
            return Feature.Tag.of("minecraft", "hoglin_repellents");
        }

        @Override
        public @NotNull Feature.Tag infiniburnEnd() {
            return Feature.Tag.of("minecraft", "infiniburn_end");
        }

        @Override
        public @NotNull Feature.Tag infiniburnNether() {
            return Feature.Tag.of("minecraft", "infiniburn_nether");
        }

        @Override
        public @NotNull Feature.Tag infiniburnOverworld() {
            return Feature.Tag.of("minecraft", "infiniburn_overworld");
        }

        @Override
        public @NotNull Feature.Tag logsThatBurn() {
            return Feature.Tag.of("minecraft", "logs_that_burn");
        }

        @Override
        public @NotNull Feature.Tag nonFlammableWood() {
            return Feature.Tag.of("minecraft", "non_flammable_wood");
        }

        @Override
        public @NotNull Feature.Tag nylium() {
            return Feature.Tag.of("minecraft", "nylium");
        }

        @Override
        public @NotNull Feature.Tag piglinRepellents() {
            return Feature.Tag.of("minecraft", "piglin_repellents");
        }

        @Override
        public @NotNull Feature.Tag pressurePlates() {
            return Feature.Tag.of("minecraft", "pressure_plates");
        }

        @Override
        public @NotNull Feature.Tag preventMobSpawningInside() {
            return Feature.Tag.of("minecraft", "prevent_mob_spawning_inside");
        }

        @Override
        public @NotNull Feature.Tag soulFireBaseBlocks() {
            return Feature.Tag.of("minecraft", "soul_fire_base_blocks");
        }

        @Override
        public @NotNull Feature.Tag soulSpeedBlocks() {
            return Feature.Tag.of("minecraft", "soul_speed_blocks");
        }

        @Override
        public @NotNull Feature.Tag stonePressurePlates() {
            return Feature.Tag.of("minecraft", "stone_pressure_plates");
        }

        @Override
        public @NotNull Feature.Tag striderWarmBlocks() {
            return Feature.Tag.of("minecraft", "strider_warm_blocks");
        }

        @Override
        public @NotNull Feature.Tag unstableBottomCenter() {
            return Feature.Tag.of("minecraft", "unstable_bottom_center");
        }

        @Override
        public @NotNull Feature.Tag wallPostOverride() {
            return Feature.Tag.of("minecraft", "wall_post_override");
        }

        @Override
        public @NotNull Feature.Tag warpedStems() {
            return Feature.Tag.of("minecraft", "warped_stems");
        }

        @Override
        public @NotNull Feature.Tag wartBlocks() {
            return Feature.Tag.of("minecraft", "wart_blocks");
        }

        @Override
        public @NotNull Feature.Tag witherSummonBaseBlocks() {
            return Feature.Tag.of("minecraft", "wither_summon_base_blocks");
        }

    }

    static class ItemTagsImpl extends Minecraft1150PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag beaconPaymentItems() {
            return Feature.Tag.of("minecraft", "beacon_payment_items");
        }

        @Override
        public @NotNull Feature.Tag creeperDropMusicDiscs() {
            return Feature.Tag.of("minecraft", "creeper_drop_music_discs");
        }

        @Override
        public @NotNull Feature.Tag crimsonStems() {
            return Feature.Tag.of("minecraft", "crimson_stems");
        }

        @Override
        public @NotNull Feature.Tag furnaceMaterials() {
            return Feature.Tag.of("minecraft", "stone_crafting_materials");
        }

        @Override
        public @NotNull Feature.Tag goldOres() {
            return Feature.Tag.of("minecraft", "gold_ores");
        }

        @Override
        public @NotNull Feature.Tag logsThatBurn() {
            return Feature.Tag.of("minecraft", "logs_that_burn");
        }

        @Override
        public @NotNull Feature.Tag nonFlammableWood() {
            return Feature.Tag.of("minecraft", "non_flammable_wood");
        }

        @Override
        public @NotNull Feature.Tag piglinLoved() {
            return Feature.Tag.of("minecraft", "piglin_loved");
        }

        @Override
        public @NotNull Feature.Tag piglinRepellents() {
            return Feature.Tag.of("minecraft", "piglin_repellents");
        }

        @Override
        public @NotNull Feature.Tag soulFireBaseBlocks() {
            return Feature.Tag.of("minecraft", "soul_fire_base_blocks");
        }

        @Override
        public @NotNull Feature.Tag stoneToolMaterials() {
            return Feature.Tag.of("minecraft", "stone_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag warpedStems() {
            return Feature.Tag.of("minecraft", "warped_stems");
        }

    }

    static class EntityTagsImpl extends Minecraft1150PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag impactProjectiles() {
            return Feature.Tag.of("minecraft", "impact_projectiles");
        }

    }

    static class RecipeTagsImpl extends Minecraft1140PlatformImpl.RecipeTagsImpl implements RecipeTags {

        @Override
        public @NotNull Feature.Tag smithing() {
            return Feature.Tag.of("minecraft", "smithing");
        }

    }

    static class BlockShapesImpl extends Minecraft1130PlatformImpl.BlockShapesImpl implements BlockShapes {

        public BlockShapesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BlockShape> support() {
            return this.nexo.createKey("minecraft", "support");
        }

        @Override
        public @NotNull Key<Key.BlockShape> visual() {
            return this.nexo.createKey("minecraft", "visual");
        }

    }

    static class BiomeSoundsImpl extends Minecraft172PlatformImpl.BiomeSoundsImpl implements BiomeSounds {

        public BiomeSoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BiomeSound> additions() {
            return this.nexo.createKey("minecraft", "additions");
        }

        @Override
        public @NotNull Key<Key.BiomeSound> ambient() {
            return this.nexo.createKey("minecraft", "ambient");
        }

        @Override
        public @NotNull Key<Key.BiomeSound> mood() {
            return this.nexo.createKey("minecraft", "mood");
        }

    }

    static class SpawnCategoriesImpl extends Minecraft1140PlatformImpl.SpawnCategoriesImpl implements SpawnCategories {

        public SpawnCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> waterAmbient() {
            return this.nexo.createKey("minecraft", "water_ambient");
        }

    }

    static class RenderLayersImpl extends Minecraft180PlatformImpl.RenderLayersImpl implements RenderLayers {

        public RenderLayersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.RenderLayer> tripwire() {
            return this.nexo.createKey("minecraft", "tripwire");
        }

    }

    static class ColorsMapImpl extends Minecraft1144PlatformImpl.ColorsMapImpl implements ColorsMap {

        @Override
        public @Nullable Color crimsonHyphae() {
            return MinecraftColors.resolve("map/crimson_hyphae");
        }

        @Override
        public @Nullable Color crimsonNylium() {
            return MinecraftColors.resolve("map/crimson_nylium");
        }

        @Override
        public @Nullable Color crimsonStem() {
            return MinecraftColors.resolve("map/crimson_stem");
        }

        @Override
        public @Nullable Color warpedHyphae() {
            return MinecraftColors.resolve("map/warped_hyphae");
        }

        @Override
        public @Nullable Color warpedNylium() {
            return MinecraftColors.resolve("map/warped_nylium");
        }

        @Override
        public @Nullable Color warpedStem() {
            return MinecraftColors.resolve("map/warped_stem");
        }

        @Override
        public @Nullable Color warpedWartBlock() {
            return MinecraftColors.resolve("map/warped_wart_block");
        }

    }

}
