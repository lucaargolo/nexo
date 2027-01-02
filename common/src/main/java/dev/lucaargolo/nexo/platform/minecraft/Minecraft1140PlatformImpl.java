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

public final class Minecraft1140PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1140Platform {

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
    private @Nullable Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable RecipeTags recipeTags;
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
    private @Nullable SpawnCategories spawnCategories;
    private @Nullable Minecraft180Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Colors colors;

    public Minecraft1140PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.14";
    }

    @Override
    public int dataVersion() {
        return 1952;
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
    public @NotNull Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new AttributesImpl(this.nexo);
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
    public @NotNull RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new RecipeTagsImpl();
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
    public @NotNull SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new SpawnCategoriesImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(676, Minecraft1140PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(877, Minecraft1140PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(102, Minecraft1140PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(794, Minecraft1140PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(56, Minecraft1140PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(751, Minecraft1140PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(75, Minecraft1140PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(123, Minecraft1140PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(15, Minecraft1140PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(70, Minecraft1140PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(924, Minecraft1140PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1131PlatformImpl.applyBlocksMap(map);
        removeAll(map, "sign", "wall_sign");
        putSame(map,
                "acacia_sign", "acacia_wall_sign", "andesite_slab", "andesite_stairs", "andesite_wall", "bamboo", "bamboo_sapling", "barrel",
                "bell", "birch_sign", "birch_wall_sign", "blast_furnace", "brick_wall", "campfire", "cartography_table", "composter",
                "cornflower", "cut_red_sandstone_slab", "cut_sandstone_slab", "dark_oak_sign", "dark_oak_wall_sign", "diorite_slab", "diorite_stairs", "diorite_wall",
                "end_stone_brick_slab", "end_stone_brick_stairs", "end_stone_brick_wall", "fletching_table", "granite_slab", "granite_stairs", "granite_wall", "grindstone",
                "jigsaw", "jungle_sign", "jungle_wall_sign", "lantern", "lectern", "lily_of_the_valley", "loom", "mossy_cobblestone_slab",
                "mossy_cobblestone_stairs", "mossy_stone_brick_slab", "mossy_stone_brick_stairs", "mossy_stone_brick_wall", "nether_brick_wall", "oak_sign", "oak_wall_sign", "polished_andesite_slab",
                "polished_andesite_stairs", "polished_diorite_slab", "polished_diorite_stairs", "polished_granite_slab", "polished_granite_stairs", "potted_bamboo", "potted_cornflower", "potted_lily_of_the_valley",
                "potted_wither_rose", "prismarine_wall", "red_nether_brick_slab", "red_nether_brick_stairs", "red_nether_brick_wall", "red_sandstone_wall", "sandstone_wall", "scaffolding",
                "smithing_table", "smoker", "smooth_quartz_slab", "smooth_quartz_stairs", "smooth_red_sandstone_slab", "smooth_red_sandstone_stairs", "smooth_sandstone_slab", "smooth_sandstone_stairs",
                "smooth_stone_slab", "spruce_sign", "spruce_wall_sign", "stone_brick_wall", "stone_stairs", "stonecutter", "sweet_berry_bush", "wither_rose"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1131PlatformImpl.applyItemsMap(map);
        removeAll(map, "cactus_green", "dandelion_yellow", "rose_red", "sign");
        putSame(map,
                "acacia_sign", "air", "andesite_slab", "andesite_stairs", "andesite_wall", "bamboo", "barrel", "bell",
                "birch_sign", "black_dye", "blast_furnace", "blue_dye", "brick_wall", "brown_dye", "campfire", "cartography_table",
                "cat_spawn_egg", "composter", "cornflower", "creeper_banner_pattern", "crossbow", "cut_red_sandstone_slab", "cut_sandstone_slab", "dark_oak_sign",
                "diorite_slab", "diorite_stairs", "diorite_wall", "end_stone_brick_slab", "end_stone_brick_stairs", "end_stone_brick_wall", "fletching_table", "flower_banner_pattern",
                "fox_spawn_egg", "globe_banner_pattern", "granite_slab", "granite_stairs", "granite_wall", "green_dye", "grindstone", "jigsaw",
                "jungle_sign", "lantern", "leather_horse_armor", "lectern", "lily_of_the_valley", "loom", "mojang_banner_pattern", "mossy_cobblestone_slab",
                "mossy_cobblestone_stairs", "mossy_stone_brick_slab", "mossy_stone_brick_stairs", "mossy_stone_brick_wall", "nether_brick_wall", "oak_sign", "panda_spawn_egg", "pillager_spawn_egg",
                "polished_andesite_slab", "polished_andesite_stairs", "polished_diorite_slab", "polished_diorite_stairs", "polished_granite_slab", "polished_granite_stairs", "prismarine_wall", "ravager_spawn_egg",
                "red_dye", "red_nether_brick_slab", "red_nether_brick_stairs", "red_nether_brick_wall", "red_sandstone_wall", "sandstone_wall", "scaffolding", "skull_banner_pattern",
                "smithing_table", "smoker", "smooth_quartz_slab", "smooth_quartz_stairs", "smooth_red_sandstone_slab", "smooth_red_sandstone_stairs", "smooth_sandstone_slab", "smooth_sandstone_stairs",
                "smooth_stone_slab", "spruce_sign", "stone_brick_wall", "stone_stairs", "stonecutter", "suspicious_stew", "sweet_berries", "trader_llama_spawn_egg",
                "wandering_trader_spawn_egg", "white_dye", "wither_rose", "yellow_dye"
        );
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyEntitiesMap(map);
        putSame(map,
                "cat", "command_block_minecart", "fox", "iron_golem", "panda", "pillager", "ravager", "trader_llama",
                "wandering_trader"
        );
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.bamboo.break", "block.bamboo.fall", "block.bamboo.hit", "block.bamboo.place", "block.bamboo.step", "block.bamboo_sapling.break", "block.bamboo_sapling.hit", "block.bamboo_sapling.place",
                "block.barrel.close", "block.barrel.open", "block.bell.resonate", "block.bell.use", "block.blastfurnace.fire_crackle", "block.campfire.crackle", "block.composter.empty", "block.composter.fill",
                "block.composter.fill_success", "block.composter.ready", "block.crop.break", "block.grindstone.use", "block.lantern.break", "block.lantern.fall", "block.lantern.hit", "block.lantern.place",
                "block.lantern.step", "block.nether_wart.break", "block.note_block.banjo", "block.note_block.bit", "block.note_block.cow_bell", "block.note_block.didgeridoo", "block.note_block.iron_xylophone", "block.scaffolding.break",
                "block.scaffolding.fall", "block.scaffolding.hit", "block.scaffolding.place", "block.scaffolding.step", "block.smoker.smoke", "block.sweet_berry_bush.break", "block.sweet_berry_bush.place", "entity.cat.beg_for_food",
                "entity.cat.eat", "entity.cat.stray_ambient", "entity.evoker.celebrate", "entity.fox.aggro", "entity.fox.ambient", "entity.fox.bite", "entity.fox.death", "entity.fox.eat",
                "entity.fox.hurt", "entity.fox.screech", "entity.fox.sleep", "entity.fox.sniff", "entity.fox.spit", "entity.mooshroom.convert", "entity.mooshroom.eat", "entity.mooshroom.milk",
                "entity.mooshroom.suspicious_milk", "entity.ocelot.ambient", "entity.ocelot.death", "entity.ocelot.hurt", "entity.panda.aggressive_ambient", "entity.panda.ambient", "entity.panda.bite", "entity.panda.cant_breed",
                "entity.panda.death", "entity.panda.eat", "entity.panda.hurt", "entity.panda.pre_sneeze", "entity.panda.sneeze", "entity.panda.step", "entity.panda.worried_ambient", "entity.parrot.imitate.guardian",
                "entity.parrot.imitate.pillager", "entity.parrot.imitate.ravager", "entity.pillager.ambient", "entity.pillager.celebrate", "entity.pillager.death", "entity.pillager.hurt", "entity.player.hurt_sweet_berry_bush", "entity.ravager.ambient",
                "entity.ravager.attack", "entity.ravager.celebrate", "entity.ravager.death", "entity.ravager.hurt", "entity.ravager.roar", "entity.ravager.step", "entity.ravager.stunned", "entity.villager.celebrate",
                "entity.villager.work_armorer", "entity.villager.work_butcher", "entity.villager.work_cartographer", "entity.villager.work_cleric", "entity.villager.work_farmer", "entity.villager.work_fisherman", "entity.villager.work_fletcher", "entity.villager.work_leatherworker",
                "entity.villager.work_librarian", "entity.villager.work_mason", "entity.villager.work_shepherd", "entity.villager.work_toolsmith"
        );
        putSame(map,
                "entity.villager.work_weaponsmith", "entity.vindicator.celebrate", "entity.wandering_trader.ambient", "entity.wandering_trader.death", "entity.wandering_trader.disappeared", "entity.wandering_trader.drink_milk", "entity.wandering_trader.drink_potion", "entity.wandering_trader.hurt",
                "entity.wandering_trader.no", "entity.wandering_trader.reappeared", "entity.wandering_trader.trade", "entity.wandering_trader.yes", "entity.witch.celebrate", "event.raid.horn", "item.book.page_turn", "item.book.put",
                "item.crop.plant", "item.crossbow.hit", "item.crossbow.loading_end", "item.crossbow.loading_middle", "item.crossbow.loading_start", "item.crossbow.quick_charge_1", "item.crossbow.quick_charge_2", "item.crossbow.quick_charge_3",
                "item.crossbow.shoot", "item.nether_wart.plant", "ui.cartography_table.take_result", "ui.loom.select_pattern", "ui.loom.take_result", "ui.stonecutter.select_recipe", "ui.stonecutter.take_result"
        );
        map.put("entity.parrot.imitate.panda", "entity.panda.ambient");
        map.put("item.sweet_berries.pick_from_bush", "block.sweet_berry_bush.pick_berries");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyParticlesMap(map);
        putSame(map, "campfire_cosy_smoke", "campfire_signal_smoke", "composter", "falling_lava", "falling_water", "flash", "landing_lava", "sneeze");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1131PlatformImpl.applyLootsMap(map);
        removeAll(map, "blocks/fire", "blocks/nether_portal", "blocks/sign", "chests/village_blacksmith", "entities/mushroom_cow");
        putSame(map,
                "blocks/acacia_sign", "blocks/andesite_slab", "blocks/andesite_stairs", "blocks/andesite_wall", "blocks/bamboo", "blocks/bamboo_sapling", "blocks/barrel", "blocks/bell",
                "blocks/birch_sign", "blocks/blast_furnace", "blocks/brick_wall", "blocks/campfire", "blocks/cartography_table", "blocks/composter", "blocks/cornflower", "blocks/cut_red_sandstone_slab",
                "blocks/cut_sandstone_slab", "blocks/dark_oak_sign", "blocks/diorite_slab", "blocks/diorite_stairs", "blocks/diorite_wall", "blocks/end_stone_brick_slab", "blocks/end_stone_brick_stairs", "blocks/end_stone_brick_wall",
                "blocks/fletching_table", "blocks/granite_slab", "blocks/granite_stairs", "blocks/granite_wall", "blocks/grindstone", "blocks/jungle_sign", "blocks/lantern", "blocks/lectern",
                "blocks/lily_of_the_valley", "blocks/loom", "blocks/mossy_cobblestone_slab", "blocks/mossy_cobblestone_stairs", "blocks/mossy_stone_brick_slab", "blocks/mossy_stone_brick_stairs", "blocks/mossy_stone_brick_wall", "blocks/nether_brick_wall",
                "blocks/oak_sign", "blocks/polished_andesite_slab", "blocks/polished_andesite_stairs", "blocks/polished_diorite_slab", "blocks/polished_diorite_stairs", "blocks/polished_granite_slab", "blocks/polished_granite_stairs", "blocks/potted_bamboo",
                "blocks/potted_cornflower", "blocks/potted_lily_of_the_valley", "blocks/potted_wither_rose", "blocks/prismarine_wall", "blocks/red_nether_brick_slab", "blocks/red_nether_brick_stairs", "blocks/red_nether_brick_wall", "blocks/red_sandstone_wall",
                "blocks/sandstone_wall", "blocks/scaffolding", "blocks/smithing_table", "blocks/smoker", "blocks/smooth_quartz_slab", "blocks/smooth_quartz_stairs", "blocks/smooth_red_sandstone_slab", "blocks/smooth_red_sandstone_stairs",
                "blocks/smooth_sandstone_slab", "blocks/smooth_sandstone_stairs", "blocks/smooth_stone_slab", "blocks/spruce_sign", "blocks/stone_brick_wall", "blocks/stone_stairs", "blocks/stonecutter", "blocks/sweet_berry_bush",
                "blocks/wither_rose", "chests/pillager_outpost", "chests/village/village_armorer", "chests/village/village_butcher", "chests/village/village_cartographer", "chests/village/village_desert_house", "chests/village/village_fisher", "chests/village/village_fletcher",
                "chests/village/village_mason", "chests/village/village_plains_house", "chests/village/village_savanna_house", "chests/village/village_shepherd", "chests/village/village_snowy_house", "chests/village/village_taiga_house", "chests/village/village_tannery", "chests/village/village_temple",
                "chests/village/village_toolsmith", "chests/village/village_weaponsmith", "entities/armor_stand", "entities/cat", "entities/fox", "entities/illusioner", "entities/mooshroom", "entities/panda",
                "entities/pillager", "entities/player", "entities/ravager", "entities/trader_llama"
        );
        putSame(map,
                "entities/wandering_trader", "entities/wither", "gameplay/cat_morning_gift", "gameplay/hero_of_the_village/armorer_gift", "gameplay/hero_of_the_village/butcher_gift", "gameplay/hero_of_the_village/cartographer_gift", "gameplay/hero_of_the_village/cleric_gift", "gameplay/hero_of_the_village/farmer_gift",
                "gameplay/hero_of_the_village/fisherman_gift", "gameplay/hero_of_the_village/fletcher_gift", "gameplay/hero_of_the_village/leatherworker_gift", "gameplay/hero_of_the_village/librarian_gift", "gameplay/hero_of_the_village/mason_gift", "gameplay/hero_of_the_village/shepherd_gift", "gameplay/hero_of_the_village/toolsmith_gift", "gameplay/hero_of_the_village/weaponsmith_gift"
        );
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyBiomesMap(map);
        putSame(map, "bamboo_jungle");
        map.put("bamboo_jungle_hills", "bamboo_jungle");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applyDecorationsMap(map);
        removeAll(map, "end_platform", "patch_melon_sparse");
        putSame(map,
                "bamboo", "bamboo_light", "bamboo_vegetation", "blue_ice", "freeze_top_layer", "iceberg_blue", "iceberg_packed", "kelp_cold",
                "kelp_warm", "patch_berry_common", "patch_berry_rare", "sea_pickle", "seagrass_cold", "seagrass_deep", "seagrass_deep_cold", "seagrass_deep_warm",
                "seagrass_normal", "seagrass_river", "seagrass_simple", "seagrass_swamp", "seagrass_warm", "trees_water", "trees_windswept_forest", "trees_windswept_hills",
                "trees_windswept_savanna", "void_start_platform", "warm_ocean_vegetation"
        );
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyStructuresMap(map);
        removeAll(map,
                "end_city", "mineshaft_mesa", "ocean_ruin_cold", "ocean_ruin_warm", "shipwreck_beached", "village_desert", "village_plains", "village_savanna",
                "village_taiga"
        );
        putSame(map, "pillager_outpost");
        map.put("endcity", "end_city");
        map.put("ocean_ruin", "ocean_ruin_cold");
        map.put("village", "village_plains");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1131PlatformImpl.applyCommandsMap(map);
        putSame(map, "loot", "schedule", "teammsg", "tm");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyDataMap(map);
        removeAll(map, "sign/rotation", "sign/waterlogged", "wall_sign/facing", "wall_sign/waterlogged");
        putSame(map,
                "acacia_sign/rotation", "acacia_sign/waterlogged", "acacia_wall_sign/facing", "acacia_wall_sign/waterlogged", "andesite_slab/type", "andesite_slab/waterlogged", "andesite_stairs/facing", "andesite_stairs/half",
                "andesite_stairs/shape", "andesite_stairs/waterlogged", "andesite_wall/up", "andesite_wall/waterlogged", "bamboo/age", "bamboo/leaves", "bamboo/stage", "barrel/facing",
                "barrel/open", "bell/attachment", "bell/facing", "birch_sign/rotation", "birch_sign/waterlogged", "birch_wall_sign/facing", "birch_wall_sign/waterlogged", "blast_furnace/facing",
                "blast_furnace/lit", "brain_coral/waterlogged", "brick_wall/up", "brick_wall/waterlogged", "bubble_coral/waterlogged", "campfire/facing", "campfire/lit", "campfire/signal_fire",
                "campfire/waterlogged", "composter/level", "conduit/waterlogged", "cut_red_sandstone_slab/type", "cut_red_sandstone_slab/waterlogged", "cut_sandstone_slab/type", "cut_sandstone_slab/waterlogged", "dark_oak_sign/rotation",
                "dark_oak_sign/waterlogged", "dark_oak_wall_sign/facing", "dark_oak_wall_sign/waterlogged", "dead_brain_coral/waterlogged", "dead_bubble_coral/waterlogged", "dead_fire_coral/waterlogged", "dead_horn_coral/waterlogged", "dead_tube_coral/waterlogged",
                "diorite_slab/type", "diorite_slab/waterlogged", "diorite_stairs/facing", "diorite_stairs/half", "diorite_stairs/shape", "diorite_stairs/waterlogged", "diorite_wall/up", "diorite_wall/waterlogged",
                "end_stone_brick_slab/type", "end_stone_brick_slab/waterlogged", "end_stone_brick_stairs/facing", "end_stone_brick_stairs/half", "end_stone_brick_stairs/shape", "end_stone_brick_stairs/waterlogged", "end_stone_brick_wall/up", "end_stone_brick_wall/waterlogged",
                "fire_coral/waterlogged", "granite_slab/type", "granite_slab/waterlogged", "granite_stairs/facing", "granite_stairs/half", "granite_stairs/shape", "granite_stairs/waterlogged", "granite_wall/up",
                "granite_wall/waterlogged", "grindstone/face", "grindstone/facing", "horn_coral/waterlogged", "jungle_sign/rotation", "jungle_sign/waterlogged", "jungle_wall_sign/facing", "jungle_wall_sign/waterlogged",
                "lantern/hanging", "lectern/facing", "lectern/has_book", "lectern/powered", "loom/facing", "mossy_cobblestone_slab/type", "mossy_cobblestone_slab/waterlogged", "mossy_cobblestone_stairs/facing",
                "mossy_cobblestone_stairs/half", "mossy_cobblestone_stairs/shape", "mossy_cobblestone_stairs/waterlogged", "mossy_stone_brick_slab/type", "mossy_stone_brick_slab/waterlogged", "mossy_stone_brick_stairs/facing", "mossy_stone_brick_stairs/half", "mossy_stone_brick_stairs/shape",
                "mossy_stone_brick_stairs/waterlogged", "mossy_stone_brick_wall/up", "mossy_stone_brick_wall/waterlogged", "nether_brick_wall/up"
        );
        putSame(map,
                "nether_brick_wall/waterlogged", "oak_sign/rotation", "oak_sign/waterlogged", "oak_wall_sign/facing", "oak_wall_sign/waterlogged", "polished_andesite_slab/type", "polished_andesite_slab/waterlogged", "polished_andesite_stairs/facing",
                "polished_andesite_stairs/half", "polished_andesite_stairs/shape", "polished_andesite_stairs/waterlogged", "polished_diorite_slab/type", "polished_diorite_slab/waterlogged", "polished_diorite_stairs/facing", "polished_diorite_stairs/half", "polished_diorite_stairs/shape",
                "polished_diorite_stairs/waterlogged", "polished_granite_slab/type", "polished_granite_slab/waterlogged", "polished_granite_stairs/facing", "polished_granite_stairs/half", "polished_granite_stairs/shape", "polished_granite_stairs/waterlogged", "prismarine_wall/up",
                "prismarine_wall/waterlogged", "red_nether_brick_slab/type", "red_nether_brick_slab/waterlogged", "red_nether_brick_stairs/facing", "red_nether_brick_stairs/half", "red_nether_brick_stairs/shape", "red_nether_brick_stairs/waterlogged", "red_nether_brick_wall/up",
                "red_nether_brick_wall/waterlogged", "red_sandstone_wall/up", "red_sandstone_wall/waterlogged", "sandstone_wall/up", "sandstone_wall/waterlogged", "scaffolding/bottom", "scaffolding/distance", "scaffolding/waterlogged",
                "smoker/facing", "smoker/lit", "smooth_quartz_slab/type", "smooth_quartz_slab/waterlogged", "smooth_quartz_stairs/facing", "smooth_quartz_stairs/half", "smooth_quartz_stairs/shape", "smooth_quartz_stairs/waterlogged",
                "smooth_red_sandstone_slab/type", "smooth_red_sandstone_slab/waterlogged", "smooth_red_sandstone_stairs/facing", "smooth_red_sandstone_stairs/half", "smooth_red_sandstone_stairs/shape", "smooth_red_sandstone_stairs/waterlogged", "smooth_sandstone_slab/type", "smooth_sandstone_slab/waterlogged",
                "smooth_sandstone_stairs/facing", "smooth_sandstone_stairs/half", "smooth_sandstone_stairs/shape", "smooth_sandstone_stairs/waterlogged", "smooth_stone_slab/type", "smooth_stone_slab/waterlogged", "spruce_sign/rotation", "spruce_sign/waterlogged",
                "spruce_wall_sign/facing", "spruce_wall_sign/waterlogged", "stone_brick_wall/up", "stone_brick_wall/waterlogged", "stone_stairs/facing", "stone_stairs/half", "stone_stairs/shape", "stone_stairs/waterlogged",
                "stonecutter/facing", "sweet_berry_bush/age", "tnt/unstable", "tube_coral/waterlogged"
        );
        map.put("generic.attack_knockback", "generic/attack_knockback");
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

    static class BlocksImpl extends Minecraft1131PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaSign() {
            return get("acacia_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaWallSign() {
            return get("acacia_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> andesiteSlab() {
            return get("andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> andesiteStairs() {
            return get("andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> andesiteWall() {
            return get("andesite_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bamboo() {
            return get("bamboo");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooSapling() {
            return get("bamboo_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> barrel() {
            return get("barrel");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bell() {
            return get("bell");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchSign() {
            return get("birch_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchWallSign() {
            return get("birch_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blastFurnace() {
            return get("blast_furnace");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brickWall() {
            return get("brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> campfire() {
            return get("campfire");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cartographyTable() {
            return get("cartography_table");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> composter() {
            return get("composter");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cornflower() {
            return get("cornflower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cutRedSandstoneSlab() {
            return get("cut_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cutSandstoneSlab() {
            return get("cut_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakSign() {
            return get("dark_oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakWallSign() {
            return get("dark_oak_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dioriteSlab() {
            return get("diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dioriteStairs() {
            return get("diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dioriteWall() {
            return get("diorite_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endStoneBrickSlab() {
            return get("end_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endStoneBrickStairs() {
            return get("end_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endStoneBrickWall() {
            return get("end_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> fletchingTable() {
            return get("fletching_table");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> graniteSlab() {
            return get("granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> graniteStairs() {
            return get("granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> graniteWall() {
            return get("granite_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grindstone() {
            return get("grindstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jigsaw() {
            return get("jigsaw");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleSign() {
            return get("jungle_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleWallSign() {
            return get("jungle_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lantern() {
            return get("lantern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lectern() {
            return get("lectern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lilyOfTheValley() {
            return get("lily_of_the_valley");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> loom() {
            return get("loom");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyCobblestoneSlab() {
            return get("mossy_cobblestone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyCobblestoneStairs() {
            return get("mossy_cobblestone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyStoneBrickSlab() {
            return get("mossy_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyStoneBrickStairs() {
            return get("mossy_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyStoneBrickWall() {
            return get("mossy_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherBrickWall() {
            return get("nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedAndesiteSlab() {
            return get("polished_andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedAndesiteStairs() {
            return get("polished_andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedDioriteSlab() {
            return get("polished_diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedDioriteStairs() {
            return get("polished_diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedGraniteSlab() {
            return get("polished_granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedGraniteStairs() {
            return get("polished_granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedBamboo() {
            return get("potted_bamboo");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedCornflower() {
            return get("potted_cornflower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedLilyOfTheValley() {
            return get("potted_lily_of_the_valley");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedWitherRose() {
            return get("potted_wither_rose");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> prismarineWall() {
            return get("prismarine_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redNetherBrickSlab() {
            return get("red_nether_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redNetherBrickStairs() {
            return get("red_nether_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redNetherBrickWall() {
            return get("red_nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redSandstoneWall() {
            return get("red_sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sandstoneWall() {
            return get("sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> scaffolding() {
            return get("scaffolding");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smithingTable() {
            return get("smithing_table");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoker() {
            return get("smoker");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothQuartzSlab() {
            return get("smooth_quartz_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothQuartzStairs() {
            return get("smooth_quartz_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothRedSandstoneSlab() {
            return get("smooth_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothRedSandstoneStairs() {
            return get("smooth_red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothSandstoneSlab() {
            return get("smooth_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothSandstoneStairs() {
            return get("smooth_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceSign() {
            return get("spruce_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceWallSign() {
            return get("spruce_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stoneBrickWall() {
            return get("stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stoneStairs() {
            return get("stone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stonecutter() {
            return get("stonecutter");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sweetBerryBush() {
            return get("sweet_berry_bush");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> witherRose() {
            return get("wither_rose");
        }

    }

    static class ItemsImpl extends Minecraft1131PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaSign() {
            return get("acacia_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> air() {
            return get("air");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> andesiteSlab() {
            return get("andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> andesiteStairs() {
            return get("andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> andesiteWall() {
            return get("andesite_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bamboo() {
            return get("bamboo");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> barrel() {
            return get("barrel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bell() {
            return get("bell");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchSign() {
            return get("birch_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackDye() {
            return get("black_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blastFurnace() {
            return get("blast_furnace");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueDye() {
            return get("blue_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brickWall() {
            return get("brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownDye() {
            return get("brown_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> campfire() {
            return get("campfire");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cartographyTable() {
            return get("cartography_table");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> catSpawnEgg() {
            return get("cat_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> composter() {
            return get("composter");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cornflower() {
            return get("cornflower");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> creeperBannerPattern() {
            return get("creeper_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crossbow() {
            return get("crossbow");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cutRedSandstoneSlab() {
            return get("cut_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cutSandstoneSlab() {
            return get("cut_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakSign() {
            return get("dark_oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dioriteSlab() {
            return get("diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dioriteStairs() {
            return get("diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dioriteWall() {
            return get("diorite_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endStoneBrickSlab() {
            return get("end_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endStoneBrickStairs() {
            return get("end_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endStoneBrickWall() {
            return get("end_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fletchingTable() {
            return get("fletching_table");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> flowerBannerPattern() {
            return get("flower_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> foxSpawnEgg() {
            return get("fox_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> globeBannerPattern() {
            return get("globe_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> graniteSlab() {
            return get("granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> graniteStairs() {
            return get("granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> graniteWall() {
            return get("granite_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grindstone() {
            return get("grindstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jigsaw() {
            return get("jigsaw");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleSign() {
            return get("jungle_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lantern() {
            return get("lantern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> leatherHorseArmor() {
            return get("leather_horse_armor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lectern() {
            return get("lectern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lilyOfTheValley() {
            return get("lily_of_the_valley");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> loom() {
            return get("loom");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mojangBannerPattern() {
            return get("mojang_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyCobblestoneSlab() {
            return get("mossy_cobblestone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyCobblestoneStairs() {
            return get("mossy_cobblestone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyStoneBrickSlab() {
            return get("mossy_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyStoneBrickStairs() {
            return get("mossy_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyStoneBrickWall() {
            return get("mossy_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherBrickWall() {
            return get("nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pandaSpawnEgg() {
            return get("panda_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pillagerSpawnEgg() {
            return get("pillager_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedAndesiteSlab() {
            return get("polished_andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedAndesiteStairs() {
            return get("polished_andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedDioriteSlab() {
            return get("polished_diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedDioriteStairs() {
            return get("polished_diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedGraniteSlab() {
            return get("polished_granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedGraniteStairs() {
            return get("polished_granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineWall() {
            return get("prismarine_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ravagerSpawnEgg() {
            return get("ravager_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redNetherBrickSlab() {
            return get("red_nether_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redNetherBrickStairs() {
            return get("red_nether_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redNetherBrickWall() {
            return get("red_nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redSandstoneWall() {
            return get("red_sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sandstoneWall() {
            return get("sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> scaffolding() {
            return get("scaffolding");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> skullBannerPattern() {
            return get("skull_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smithingTable() {
            return get("smithing_table");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoker() {
            return get("smoker");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothQuartzSlab() {
            return get("smooth_quartz_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothQuartzStairs() {
            return get("smooth_quartz_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothRedSandstoneSlab() {
            return get("smooth_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothRedSandstoneStairs() {
            return get("smooth_red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothSandstoneSlab() {
            return get("smooth_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothSandstoneStairs() {
            return get("smooth_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceSign() {
            return get("spruce_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneBrickWall() {
            return get("stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneStairs() {
            return get("stone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stonecutter() {
            return get("stonecutter");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> suspiciousStew() {
            return get("suspicious_stew");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sweetBerries() {
            return get("sweet_berries");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> traderLlamaSpawnEgg() {
            return get("trader_llama_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wanderingTraderSpawnEgg() {
            return get("wandering_trader_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteDye() {
            return get("white_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> witherRose() {
            return get("wither_rose");
        }

    }

    static class EntitiesImpl extends Minecraft1130PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> areaEffectCloud() {
            return get("area_effect_cloud");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> cat() {
            return get("cat");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> fox() {
            return get("fox");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> panda() {
            return get("panda");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> pillager() {
            return get("pillager");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> ravager() {
            return get("ravager");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> traderLlama() {
            return get("trader_llama");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> wanderingTrader() {
            return get("wandering_trader");
        }

    }

    static class SoundsImpl extends Minecraft1130PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooBreak() {
            return get("block.bamboo.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooFall() {
            return get("block.bamboo.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooHit() {
            return get("block.bamboo.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooPlace() {
            return get("block.bamboo.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooStep() {
            return get("block.bamboo.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooSaplingBreak() {
            return get("block.bamboo_sapling.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooSaplingHit() {
            return get("block.bamboo_sapling.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBambooSaplingPlace() {
            return get("block.bamboo_sapling.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBarrelClose() {
            return get("block.barrel.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBarrelOpen() {
            return get("block.barrel.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBellResonate() {
            return get("block.bell.resonate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBellUse() {
            return get("block.bell.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBlastfurnaceFireCrackle() {
            return get("block.blastfurnace.fire_crackle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCampfireCrackle() {
            return get("block.campfire.crackle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockComposterEmpty() {
            return get("block.composter.empty");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockComposterFill() {
            return get("block.composter.fill");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockComposterFillSuccess() {
            return get("block.composter.fill_success");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockComposterReady() {
            return get("block.composter.ready");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCropBreak() {
            return get("block.crop.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGrindstoneUse() {
            return get("block.grindstone.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLanternBreak() {
            return get("block.lantern.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLanternFall() {
            return get("block.lantern.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLanternHit() {
            return get("block.lantern.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLanternPlace() {
            return get("block.lantern.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLanternStep() {
            return get("block.lantern.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherWartBreak() {
            return get("block.nether_wart.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockBanjo() {
            return get("block.note_block.banjo");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockBit() {
            return get("block.note_block.bit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockCowBell() {
            return get("block.note_block.cow_bell");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockDidgeridoo() {
            return get("block.note_block.didgeridoo");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockIronXylophone() {
            return get("block.note_block.iron_xylophone");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockScaffoldingBreak() {
            return get("block.scaffolding.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockScaffoldingFall() {
            return get("block.scaffolding.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockScaffoldingHit() {
            return get("block.scaffolding.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockScaffoldingPlace() {
            return get("block.scaffolding.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockScaffoldingStep() {
            return get("block.scaffolding.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSmokerSmoke() {
            return get("block.smoker.smoke");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSweetBerryBushBreak() {
            return get("block.sweet_berry_bush.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPlace() {
            return get("block.sweet_berry_bush.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatBegForFood() {
            return get("entity.cat.beg_for_food");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatEat() {
            return get("entity.cat.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatStrayAmbient() {
            return get("entity.cat.stray_ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityEvokerCelebrate() {
            return get("entity.evoker.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxAggro() {
            return get("entity.fox.aggro");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxAmbient() {
            return get("entity.fox.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxBite() {
            return get("entity.fox.bite");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxDeath() {
            return get("entity.fox.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxEat() {
            return get("entity.fox.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxHurt() {
            return get("entity.fox.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxScreech() {
            return get("entity.fox.screech");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxSleep() {
            return get("entity.fox.sleep");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxSniff() {
            return get("entity.fox.sniff");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxSpit() {
            return get("entity.fox.spit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMooshroomConvert() {
            return get("entity.mooshroom.convert");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMooshroomEat() {
            return get("entity.mooshroom.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMooshroomMilk() {
            return get("entity.mooshroom.milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMooshroomSuspiciousMilk() {
            return get("entity.mooshroom.suspicious_milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityOcelotAmbient() {
            return get("entity.ocelot.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityOcelotDeath() {
            return get("entity.ocelot.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityOcelotHurt() {
            return get("entity.ocelot.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaAggressiveAmbient() {
            return get("entity.panda.aggressive_ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaAmbient() {
            return get("entity.panda.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaBite() {
            return get("entity.panda.bite");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaCantBreed() {
            return get("entity.panda.cant_breed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaDeath() {
            return get("entity.panda.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaEat() {
            return get("entity.panda.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaHurt() {
            return get("entity.panda.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaPreSneeze() {
            return get("entity.panda.pre_sneeze");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaSneeze() {
            return get("entity.panda.sneeze");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaStep() {
            return get("entity.panda.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPandaWorriedAmbient() {
            return get("entity.panda.worried_ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateGuardian() {
            return get("entity.parrot.imitate.guardian");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitatePanda() {
            return get("entity.panda.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitatePillager() {
            return get("entity.parrot.imitate.pillager");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateRavager() {
            return get("entity.parrot.imitate.ravager");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPillagerAmbient() {
            return get("entity.pillager.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPillagerCelebrate() {
            return get("entity.pillager.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPillagerDeath() {
            return get("entity.pillager.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPillagerHurt() {
            return get("entity.pillager.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerHurtSweetBerryBush() {
            return get("entity.player.hurt_sweet_berry_bush");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRavagerAmbient() {
            return get("entity.ravager.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRavagerAttack() {
            return get("entity.ravager.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRavagerCelebrate() {
            return get("entity.ravager.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRavagerDeath() {
            return get("entity.ravager.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRavagerHurt() {
            return get("entity.ravager.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRavagerRoar() {
            return get("entity.ravager.roar");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRavagerStep() {
            return get("entity.ravager.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityRavagerStunned() {
            return get("entity.ravager.stunned");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerCelebrate() {
            return get("entity.villager.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkArmorer() {
            return get("entity.villager.work_armorer");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkButcher() {
            return get("entity.villager.work_butcher");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkCartographer() {
            return get("entity.villager.work_cartographer");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkCleric() {
            return get("entity.villager.work_cleric");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkFarmer() {
            return get("entity.villager.work_farmer");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkFisherman() {
            return get("entity.villager.work_fisherman");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkFletcher() {
            return get("entity.villager.work_fletcher");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkLeatherworker() {
            return get("entity.villager.work_leatherworker");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkLibrarian() {
            return get("entity.villager.work_librarian");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkMason() {
            return get("entity.villager.work_mason");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkShepherd() {
            return get("entity.villager.work_shepherd");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkToolsmith() {
            return get("entity.villager.work_toolsmith");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVillagerWorkWeaponsmith() {
            return get("entity.villager.work_weaponsmith");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityVindicatorCelebrate() {
            return get("entity.vindicator.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWanderingTraderAmbient() {
            return get("entity.wandering_trader.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWanderingTraderDeath() {
            return get("entity.wandering_trader.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWanderingTraderDisappeared() {
            return get("entity.wandering_trader.disappeared");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWanderingTraderDrinkMilk() {
            return get("entity.wandering_trader.drink_milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWanderingTraderDrinkPotion() {
            return get("entity.wandering_trader.drink_potion");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWanderingTraderHurt() {
            return get("entity.wandering_trader.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWanderingTraderNo() {
            return get("entity.wandering_trader.no");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWanderingTraderReappeared() {
            return get("entity.wandering_trader.reappeared");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWanderingTraderTrade() {
            return get("entity.wandering_trader.trade");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWanderingTraderYes() {
            return get("entity.wandering_trader.yes");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitchCelebrate() {
            return get("entity.witch.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eventRaidHorn() {
            return get("event.raid.horn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBookPageTurn() {
            return get("item.book.page_turn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBookPut() {
            return get("item.book.put");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemCropPlant() {
            return get("item.crop.plant");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemCrossbowHit() {
            return get("item.crossbow.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingEnd() {
            return get("item.crossbow.loading_end");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingMiddle() {
            return get("item.crossbow.loading_middle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingStart() {
            return get("item.crossbow.loading_start");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge1() {
            return get("item.crossbow.quick_charge_1");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge2() {
            return get("item.crossbow.quick_charge_2");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge3() {
            return get("item.crossbow.quick_charge_3");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemCrossbowShoot() {
            return get("item.crossbow.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemNetherWartPlant() {
            return get("item.nether_wart.plant");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSweetBerriesPickFromBush() {
            return get("block.sweet_berry_bush.pick_berries");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> uiCartographyTableTakeResult() {
            return get("ui.cartography_table.take_result");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> uiLoomSelectPattern() {
            return get("ui.loom.select_pattern");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> uiLoomTakeResult() {
            return get("ui.loom.take_result");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> uiStonecutterSelectRecipe() {
            return get("ui.stonecutter.select_recipe");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> uiStonecutterTakeResult() {
            return get("ui.stonecutter.take_result");
        }

    }

    static class ParticlesImpl extends Minecraft1130PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> campfireCosySmoke() {
            return get("campfire_cosy_smoke");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> campfireSignalSmoke() {
            return get("campfire_signal_smoke");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> composter() {
            return get("composter");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingLava() {
            return get("falling_lava");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingWater() {
            return get("falling_water");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> flash() {
            return get("flash");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> landingLava() {
            return get("landing_lava");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sneeze() {
            return get("sneeze");
        }

    }

    static class LootsImpl extends Minecraft1131PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAcaciaSign() {
            return get("blocks/acacia_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAndesiteSlab() {
            return get("blocks/andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAndesiteStairs() {
            return get("blocks/andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAndesiteWall() {
            return get("blocks/andesite_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBamboo() {
            return get("blocks/bamboo");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBambooSapling() {
            return get("blocks/bamboo_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBarrel() {
            return get("blocks/barrel");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBell() {
            return get("blocks/bell");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchSign() {
            return get("blocks/birch_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlastFurnace() {
            return get("blocks/blast_furnace");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrickWall() {
            return get("blocks/brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCampfire() {
            return get("blocks/campfire");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCartographyTable() {
            return get("blocks/cartography_table");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksComposter() {
            return get("blocks/composter");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCornflower() {
            return get("blocks/cornflower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCutRedSandstoneSlab() {
            return get("blocks/cut_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCutSandstoneSlab() {
            return get("blocks/cut_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDarkOakSign() {
            return get("blocks/dark_oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDioriteSlab() {
            return get("blocks/diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDioriteStairs() {
            return get("blocks/diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDioriteWall() {
            return get("blocks/diorite_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEndStoneBrickSlab() {
            return get("blocks/end_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEndStoneBrickStairs() {
            return get("blocks/end_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEndStoneBrickWall() {
            return get("blocks/end_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFletchingTable() {
            return get("blocks/fletching_table");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGraniteSlab() {
            return get("blocks/granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGraniteStairs() {
            return get("blocks/granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGraniteWall() {
            return get("blocks/granite_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrindstone() {
            return get("blocks/grindstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleSign() {
            return get("blocks/jungle_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLantern() {
            return get("blocks/lantern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLectern() {
            return get("blocks/lectern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLilyOfTheValley() {
            return get("blocks/lily_of_the_valley");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLoom() {
            return get("blocks/loom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneSlab() {
            return get("blocks/mossy_cobblestone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneStairs() {
            return get("blocks/mossy_cobblestone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickSlab() {
            return get("blocks/mossy_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickStairs() {
            return get("blocks/mossy_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickWall() {
            return get("blocks/mossy_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksNetherBrickWall() {
            return get("blocks/nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedAndesiteSlab() {
            return get("blocks/polished_andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedAndesiteStairs() {
            return get("blocks/polished_andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedDioriteSlab() {
            return get("blocks/polished_diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedDioriteStairs() {
            return get("blocks/polished_diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedGraniteSlab() {
            return get("blocks/polished_granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedGraniteStairs() {
            return get("blocks/polished_granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedBamboo() {
            return get("blocks/potted_bamboo");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedCornflower() {
            return get("blocks/potted_cornflower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedLilyOfTheValley() {
            return get("blocks/potted_lily_of_the_valley");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedWitherRose() {
            return get("blocks/potted_wither_rose");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPrismarineWall() {
            return get("blocks/prismarine_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedNetherBrickSlab() {
            return get("blocks/red_nether_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedNetherBrickStairs() {
            return get("blocks/red_nether_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedNetherBrickWall() {
            return get("blocks/red_nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedSandstoneWall() {
            return get("blocks/red_sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSandstoneWall() {
            return get("blocks/sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksScaffolding() {
            return get("blocks/scaffolding");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmithingTable() {
            return get("blocks/smithing_table");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoker() {
            return get("blocks/smoker");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothQuartzSlab() {
            return get("blocks/smooth_quartz_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothQuartzStairs() {
            return get("blocks/smooth_quartz_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstoneSlab() {
            return get("blocks/smooth_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstoneStairs() {
            return get("blocks/smooth_red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothSandstoneSlab() {
            return get("blocks/smooth_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothSandstoneStairs() {
            return get("blocks/smooth_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceSign() {
            return get("blocks/spruce_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStoneBrickWall() {
            return get("blocks/stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStoneStairs() {
            return get("blocks/stone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStonecutter() {
            return get("blocks/stonecutter");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSweetBerryBush() {
            return get("blocks/sweet_berry_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWitherRose() {
            return get("blocks/wither_rose");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsPillagerOutpost() {
            return get("chests/pillager_outpost");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageArmorer() {
            return get("chests/village/village_armorer");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageButcher() {
            return get("chests/village/village_butcher");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageCartographer() {
            return get("chests/village/village_cartographer");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageDesertHouse() {
            return get("chests/village/village_desert_house");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageFisher() {
            return get("chests/village/village_fisher");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageFletcher() {
            return get("chests/village/village_fletcher");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageMason() {
            return get("chests/village/village_mason");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillagePlainsHouse() {
            return get("chests/village/village_plains_house");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageSavannaHouse() {
            return get("chests/village/village_savanna_house");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageShepherd() {
            return get("chests/village/village_shepherd");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageSnowyHouse() {
            return get("chests/village/village_snowy_house");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageTaigaHouse() {
            return get("chests/village/village_taiga_house");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageTannery() {
            return get("chests/village/village_tannery");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageTemple() {
            return get("chests/village/village_temple");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageToolsmith() {
            return get("chests/village/village_toolsmith");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesCat() {
            return get("entities/cat");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesFox() {
            return get("entities/fox");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesIllusioner() {
            return get("entities/illusioner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesPanda() {
            return get("entities/panda");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesPillager() {
            return get("entities/pillager");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesPlayer() {
            return get("entities/player");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesRavager() {
            return get("entities/ravager");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesTraderLlama() {
            return get("entities/trader_llama");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesWanderingTrader() {
            return get("entities/wandering_trader");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayCatMorningGift() {
            return get("gameplay/cat_morning_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageArmorerGift() {
            return get("gameplay/hero_of_the_village/armorer_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageButcherGift() {
            return get("gameplay/hero_of_the_village/butcher_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageCartographerGift() {
            return get("gameplay/hero_of_the_village/cartographer_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageClericGift() {
            return get("gameplay/hero_of_the_village/cleric_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFarmerGift() {
            return get("gameplay/hero_of_the_village/farmer_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFishermanGift() {
            return get("gameplay/hero_of_the_village/fisherman_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFletcherGift() {
            return get("gameplay/hero_of_the_village/fletcher_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageLeatherworkerGift() {
            return get("gameplay/hero_of_the_village/leatherworker_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageLibrarianGift() {
            return get("gameplay/hero_of_the_village/librarian_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageMasonGift() {
            return get("gameplay/hero_of_the_village/mason_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageShepherdGift() {
            return get("gameplay/hero_of_the_village/shepherd_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageToolsmithGift() {
            return get("gameplay/hero_of_the_village/toolsmith_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageWeaponsmithGift() {
            return get("gameplay/hero_of_the_village/weaponsmith_gift");
        }

    }

    static class BiomesImpl extends Minecraft1130PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> bambooJungle() {
            return get("bamboo_jungle");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> bambooJungleHills() {
            return get("bamboo_jungle");
        }

    }

    static class DecorationsImpl extends Minecraft1120PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> bamboo() {
            return get("bamboo");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> bambooLight() {
            return get("bamboo_light");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> bambooVegetation() {
            return get("bamboo_vegetation");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> blueIce() {
            return get("blue_ice");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> freezeTopLayer() {
            return get("freeze_top_layer");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> icebergBlue() {
            return get("iceberg_blue");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> icebergPacked() {
            return get("iceberg_packed");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> kelpCold() {
            return get("kelp_cold");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> kelpWarm() {
            return get("kelp_warm");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchBerryCommon() {
            return get("patch_berry_common");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchBerryRare() {
            return get("patch_berry_rare");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seaPickle() {
            return get("sea_pickle");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassCold() {
            return get("seagrass_cold");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassDeep() {
            return get("seagrass_deep");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassDeepCold() {
            return get("seagrass_deep_cold");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassDeepWarm() {
            return get("seagrass_deep_warm");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassNormal() {
            return get("seagrass_normal");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassRiver() {
            return get("seagrass_river");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassSimple() {
            return get("seagrass_simple");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassSwamp() {
            return get("seagrass_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassWarm() {
            return get("seagrass_warm");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesWater() {
            return get("trees_water");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesWindsweptForest() {
            return get("trees_windswept_forest");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesWindsweptHills() {
            return get("trees_windswept_hills");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesWindsweptSavanna() {
            return get("trees_windswept_savanna");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> voidStartPlatform() {
            return get("void_start_platform");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> warmOceanVegetation() {
            return get("warm_ocean_vegetation");
        }

    }

    static class StructuresImpl extends Minecraft1130PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> endcity() {
            return get("end_city");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> oceanRuin() {
            return get("ocean_ruin_cold");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> pillagerOutpost() {
            return get("pillager_outpost");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> village() {
            return get("village_plains");
        }

    }

    static class CommandsImpl extends Minecraft1131PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> loot() {
            return get("loot");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> schedule() {
            return get("schedule");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> teammsg() {
            return get("teammsg");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> tm() {
            return get("tm");
        }

    }

    static class AttributesImpl extends Minecraft1120PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericAttackKnockback() {
            return getDouble("generic/attack_knockback");
        }

    }

    static class PropertiesImpl extends Minecraft1130PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSignRotation() {
            return getConstrained("acacia_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSignWaterlogged() {
            return getConstrained("acacia_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallSignFacing() {
            return getConstrained("acacia_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallSignWaterlogged() {
            return getConstrained("acacia_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteSlabType() {
            return getConstrained("andesite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteSlabWaterlogged() {
            return getConstrained("andesite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsFacing() {
            return getConstrained("andesite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsHalf() {
            return getConstrained("andesite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsShape() {
            return getConstrained("andesite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsWaterlogged() {
            return getConstrained("andesite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallUp() {
            return getConstrained("andesite_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallWaterlogged() {
            return getConstrained("andesite_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooAge() {
            return getConstrained("bamboo/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooLeaves() {
            return getConstrained("bamboo/leaves");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStage() {
            return getConstrained("bamboo/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> barrelFacing() {
            return getConstrained("barrel/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> barrelOpen() {
            return getConstrained("barrel/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bellAttachment() {
            return getConstrained("bell/attachment");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bellFacing() {
            return getConstrained("bell/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchSignRotation() {
            return getConstrained("birch_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchSignWaterlogged() {
            return getConstrained("birch_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallSignFacing() {
            return getConstrained("birch_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallSignWaterlogged() {
            return getConstrained("birch_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blastFurnaceFacing() {
            return getConstrained("blast_furnace/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blastFurnaceLit() {
            return getConstrained("blast_furnace/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWaterlogged() {
            return getConstrained("brain_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallUp() {
            return getConstrained("brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallWaterlogged() {
            return getConstrained("brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWaterlogged() {
            return getConstrained("bubble_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> campfireFacing() {
            return getConstrained("campfire/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> campfireLit() {
            return getConstrained("campfire/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> campfireSignalFire() {
            return getConstrained("campfire/signal_fire");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> campfireWaterlogged() {
            return getConstrained("campfire/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> composterLevel() {
            return getConstrained("composter/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> conduitWaterlogged() {
            return getConstrained("conduit/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutRedSandstoneSlabType() {
            return getConstrained("cut_red_sandstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutRedSandstoneSlabWaterlogged() {
            return getConstrained("cut_red_sandstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutSandstoneSlabType() {
            return getConstrained("cut_sandstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutSandstoneSlabWaterlogged() {
            return getConstrained("cut_sandstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSignRotation() {
            return getConstrained("dark_oak_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSignWaterlogged() {
            return getConstrained("dark_oak_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallSignFacing() {
            return getConstrained("dark_oak_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallSignWaterlogged() {
            return getConstrained("dark_oak_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWaterlogged() {
            return getConstrained("dead_brain_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWaterlogged() {
            return getConstrained("dead_bubble_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWaterlogged() {
            return getConstrained("dead_fire_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWaterlogged() {
            return getConstrained("dead_horn_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWaterlogged() {
            return getConstrained("dead_tube_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteSlabType() {
            return getConstrained("diorite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteSlabWaterlogged() {
            return getConstrained("diorite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsFacing() {
            return getConstrained("diorite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsHalf() {
            return getConstrained("diorite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsShape() {
            return getConstrained("diorite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsWaterlogged() {
            return getConstrained("diorite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallUp() {
            return getConstrained("diorite_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallWaterlogged() {
            return getConstrained("diorite_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickSlabType() {
            return getConstrained("end_stone_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickSlabWaterlogged() {
            return getConstrained("end_stone_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsFacing() {
            return getConstrained("end_stone_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsHalf() {
            return getConstrained("end_stone_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsShape() {
            return getConstrained("end_stone_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsWaterlogged() {
            return getConstrained("end_stone_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallUp() {
            return getConstrained("end_stone_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallWaterlogged() {
            return getConstrained("end_stone_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWaterlogged() {
            return getConstrained("fire_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteSlabType() {
            return getConstrained("granite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteSlabWaterlogged() {
            return getConstrained("granite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsFacing() {
            return getConstrained("granite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsHalf() {
            return getConstrained("granite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsShape() {
            return getConstrained("granite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsWaterlogged() {
            return getConstrained("granite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallUp() {
            return getConstrained("granite_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallWaterlogged() {
            return getConstrained("granite_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grindstoneFace() {
            return getConstrained("grindstone/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grindstoneFacing() {
            return getConstrained("grindstone/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWaterlogged() {
            return getConstrained("horn_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jigsawFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jigsaw/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSignRotation() {
            return getConstrained("jungle_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSignWaterlogged() {
            return getConstrained("jungle_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallSignFacing() {
            return getConstrained("jungle_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallSignWaterlogged() {
            return getConstrained("jungle_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lanternHanging() {
            return getConstrained("lantern/hanging");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lecternFacing() {
            return getConstrained("lectern/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lecternHasBook() {
            return getConstrained("lectern/has_book");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lecternPowered() {
            return getConstrained("lectern/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> loomFacing() {
            return getConstrained("loom/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneSlabType() {
            return getConstrained("mossy_cobblestone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneSlabWaterlogged() {
            return getConstrained("mossy_cobblestone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsFacing() {
            return getConstrained("mossy_cobblestone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsHalf() {
            return getConstrained("mossy_cobblestone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsShape() {
            return getConstrained("mossy_cobblestone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsWaterlogged() {
            return getConstrained("mossy_cobblestone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickSlabType() {
            return getConstrained("mossy_stone_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickSlabWaterlogged() {
            return getConstrained("mossy_stone_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsFacing() {
            return getConstrained("mossy_stone_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsHalf() {
            return getConstrained("mossy_stone_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsShape() {
            return getConstrained("mossy_stone_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsWaterlogged() {
            return getConstrained("mossy_stone_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallUp() {
            return getConstrained("mossy_stone_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallWaterlogged() {
            return getConstrained("mossy_stone_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallUp() {
            return getConstrained("nether_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallWaterlogged() {
            return getConstrained("nether_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakSignRotation() {
            return getConstrained("oak_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakSignWaterlogged() {
            return getConstrained("oak_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallSignFacing() {
            return getConstrained("oak_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallSignWaterlogged() {
            return getConstrained("oak_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteSlabType() {
            return getConstrained("polished_andesite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteSlabWaterlogged() {
            return getConstrained("polished_andesite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsFacing() {
            return getConstrained("polished_andesite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsHalf() {
            return getConstrained("polished_andesite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsShape() {
            return getConstrained("polished_andesite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsWaterlogged() {
            return getConstrained("polished_andesite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteSlabType() {
            return getConstrained("polished_diorite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteSlabWaterlogged() {
            return getConstrained("polished_diorite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsFacing() {
            return getConstrained("polished_diorite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsHalf() {
            return getConstrained("polished_diorite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsShape() {
            return getConstrained("polished_diorite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsWaterlogged() {
            return getConstrained("polished_diorite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteSlabType() {
            return getConstrained("polished_granite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteSlabWaterlogged() {
            return getConstrained("polished_granite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsFacing() {
            return getConstrained("polished_granite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsHalf() {
            return getConstrained("polished_granite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsShape() {
            return getConstrained("polished_granite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsWaterlogged() {
            return getConstrained("polished_granite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallUp() {
            return getConstrained("prismarine_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallWaterlogged() {
            return getConstrained("prismarine_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickSlabType() {
            return getConstrained("red_nether_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickSlabWaterlogged() {
            return getConstrained("red_nether_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsFacing() {
            return getConstrained("red_nether_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsHalf() {
            return getConstrained("red_nether_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsShape() {
            return getConstrained("red_nether_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsWaterlogged() {
            return getConstrained("red_nether_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallUp() {
            return getConstrained("red_nether_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallWaterlogged() {
            return getConstrained("red_nether_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallUp() {
            return getConstrained("red_sandstone_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallWaterlogged() {
            return getConstrained("red_sandstone_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallUp() {
            return getConstrained("sandstone_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallWaterlogged() {
            return getConstrained("sandstone_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingBottom() {
            return getConstrained("scaffolding/bottom");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingDistance() {
            return getConstrained("scaffolding/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingWaterlogged() {
            return getConstrained("scaffolding/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smokerFacing() {
            return getConstrained("smoker/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smokerLit() {
            return getConstrained("smoker/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzSlabType() {
            return getConstrained("smooth_quartz_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzSlabWaterlogged() {
            return getConstrained("smooth_quartz_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsFacing() {
            return getConstrained("smooth_quartz_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsHalf() {
            return getConstrained("smooth_quartz_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsShape() {
            return getConstrained("smooth_quartz_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsWaterlogged() {
            return getConstrained("smooth_quartz_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneSlabType() {
            return getConstrained("smooth_red_sandstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneSlabWaterlogged() {
            return getConstrained("smooth_red_sandstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsFacing() {
            return getConstrained("smooth_red_sandstone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsHalf() {
            return getConstrained("smooth_red_sandstone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsShape() {
            return getConstrained("smooth_red_sandstone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsWaterlogged() {
            return getConstrained("smooth_red_sandstone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneSlabType() {
            return getConstrained("smooth_sandstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneSlabWaterlogged() {
            return getConstrained("smooth_sandstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsFacing() {
            return getConstrained("smooth_sandstone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsHalf() {
            return getConstrained("smooth_sandstone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsShape() {
            return getConstrained("smooth_sandstone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsWaterlogged() {
            return getConstrained("smooth_sandstone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothStoneSlabType() {
            return getConstrained("smooth_stone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothStoneSlabWaterlogged() {
            return getConstrained("smooth_stone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSignRotation() {
            return getConstrained("spruce_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSignWaterlogged() {
            return getConstrained("spruce_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallSignFacing() {
            return getConstrained("spruce_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallSignWaterlogged() {
            return getConstrained("spruce_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallUp() {
            return getConstrained("stone_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallWaterlogged() {
            return getConstrained("stone_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsFacing() {
            return getConstrained("stone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsHalf() {
            return getConstrained("stone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsShape() {
            return getConstrained("stone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsWaterlogged() {
            return getConstrained("stone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stonecutterFacing() {
            return getConstrained("stonecutter/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sweetBerryBushAge() {
            return getConstrained("sweet_berry_bush/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tntUnstable() {
            return getConstrained("tnt/unstable");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWaterlogged() {
            return getConstrained("tube_coral/waterlogged");
        }

    }

    static class ImagesImpl extends Minecraft1131PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockBambooLargeLeaves() {
            return get("textures/block/bamboo_large_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooSingleleaf() {
            return get("textures/block/bamboo_singleleaf.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooSmallLeaves() {
            return get("textures/block/bamboo_small_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooStage0() {
            return get("textures/block/bamboo_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blockBambooStalk() {
            return get("textures/block/bamboo_stalk.png");
        }

        @Override
        public @Nullable Resource<Image> blockBarrelBottom() {
            return get("textures/block/barrel_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockBarrelSide() {
            return get("textures/block/barrel_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockBarrelTop() {
            return get("textures/block/barrel_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBarrelTopOpen() {
            return get("textures/block/barrel_top_open.png");
        }

        @Override
        public @Nullable Resource<Image> blockBellBottom() {
            return get("textures/block/bell_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockBellSide() {
            return get("textures/block/bell_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockBellTop() {
            return get("textures/block/bell_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlastFurnaceFront() {
            return get("textures/block/blast_furnace_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlastFurnaceFrontOn() {
            return get("textures/block/blast_furnace_front_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlastFurnaceSide() {
            return get("textures/block/blast_furnace_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlastFurnaceTop() {
            return get("textures/block/blast_furnace_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCampfireFire() {
            return get("textures/block/campfire_fire.png");
        }

        @Override
        public @Nullable Resource<Image> blockCampfireLog() {
            return get("textures/block/campfire_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockCampfireLogLit() {
            return get("textures/block/campfire_log_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockCartographyTableSide1() {
            return get("textures/block/cartography_table_side1.png");
        }

        @Override
        public @Nullable Resource<Image> blockCartographyTableSide2() {
            return get("textures/block/cartography_table_side2.png");
        }

        @Override
        public @Nullable Resource<Image> blockCartographyTableSide3() {
            return get("textures/block/cartography_table_side3.png");
        }

        @Override
        public @Nullable Resource<Image> blockCartographyTableTop() {
            return get("textures/block/cartography_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockComposterBottom() {
            return get("textures/block/composter_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockComposterCompost() {
            return get("textures/block/composter_compost.png");
        }

        @Override
        public @Nullable Resource<Image> blockComposterReady() {
            return get("textures/block/composter_ready.png");
        }

        @Override
        public @Nullable Resource<Image> blockComposterSide() {
            return get("textures/block/composter_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockComposterTop() {
            return get("textures/block/composter_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCornflower() {
            return get("textures/block/cornflower.png");
        }

        @Override
        public @Nullable Resource<Image> blockFletchingTableFront() {
            return get("textures/block/fletching_table_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockFletchingTableSide() {
            return get("textures/block/fletching_table_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockFletchingTableTop() {
            return get("textures/block/fletching_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrindstonePivot() {
            return get("textures/block/grindstone_pivot.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrindstoneRound() {
            return get("textures/block/grindstone_round.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrindstoneSide() {
            return get("textures/block/grindstone_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockJigsawBottom() {
            return get("textures/block/jigsaw_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockJigsawSide() {
            return get("textures/block/jigsaw_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockJigsawTop() {
            return get("textures/block/jigsaw_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockLantern() {
            return get("textures/block/lantern.png");
        }

        @Override
        public @Nullable Resource<Image> blockLecternBase() {
            return get("textures/block/lectern_base.png");
        }

        @Override
        public @Nullable Resource<Image> blockLecternFront() {
            return get("textures/block/lectern_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockLecternSides() {
            return get("textures/block/lectern_sides.png");
        }

        @Override
        public @Nullable Resource<Image> blockLecternTop() {
            return get("textures/block/lectern_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockLilyOfTheValley() {
            return get("textures/block/lily_of_the_valley.png");
        }

        @Override
        public @Nullable Resource<Image> blockLoomBottom() {
            return get("textures/block/loom_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockLoomFront() {
            return get("textures/block/loom_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockLoomSide() {
            return get("textures/block/loom_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockLoomTop() {
            return get("textures/block/loom_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockScaffoldingBottom() {
            return get("textures/block/scaffolding_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockScaffoldingSide() {
            return get("textures/block/scaffolding_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockScaffoldingTop() {
            return get("textures/block/scaffolding_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmithingTableBottom() {
            return get("textures/block/smithing_table_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmithingTableFront() {
            return get("textures/block/smithing_table_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmithingTableSide() {
            return get("textures/block/smithing_table_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmithingTableTop() {
            return get("textures/block/smithing_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmokerBottom() {
            return get("textures/block/smoker_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmokerFront() {
            return get("textures/block/smoker_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmokerFrontOn() {
            return get("textures/block/smoker_front_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmokerSide() {
            return get("textures/block/smoker_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmokerTop() {
            return get("textures/block/smoker_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmoothStone() {
            return get("textures/block/smooth_stone.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmoothStoneSlabSide() {
            return get("textures/block/smooth_stone_slab_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockStonecutterBottom() {
            return get("textures/block/stonecutter_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockStonecutterSaw() {
            return get("textures/block/stonecutter_saw.png");
        }

        @Override
        public @Nullable Resource<Image> blockStonecutterSide() {
            return get("textures/block/stonecutter_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockStonecutterTop() {
            return get("textures/block/stonecutter_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSweetBerryBushStage0() {
            return get("textures/block/sweet_berry_bush_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blockSweetBerryBushStage1() {
            return get("textures/block/sweet_berry_bush_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blockSweetBerryBushStage2() {
            return get("textures/block/sweet_berry_bush_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blockSweetBerryBushStage3() {
            return get("textures/block/sweet_berry_bush_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> blockWitherRose() {
            return get("textures/block/wither_rose.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerGlobe() {
            return get("textures/entity/banner/globe.png");
        }

        @Override
        public @Nullable Resource<Image> entityBellBellBody() {
            return get("textures/entity/bell/bell_body.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatAllBlack() {
            return get("textures/entity/cat/all_black.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatBritishShorthair() {
            return get("textures/entity/cat/british_shorthair.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatCalico() {
            return get("textures/entity/cat/calico.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatCatCollar() {
            return get("textures/entity/cat/cat_collar.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatJellie() {
            return get("textures/entity/cat/jellie.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatPersian() {
            return get("textures/entity/cat/persian.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatRagdoll() {
            return get("textures/entity/cat/ragdoll.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatTabby() {
            return get("textures/entity/cat/tabby.png");
        }

        @Override
        public @Nullable Resource<Image> entityCatWhite() {
            return get("textures/entity/cat/white.png");
        }

        @Override
        public @Nullable Resource<Image> entityCowBrownMooshroom() {
            return get("textures/entity/cow/brown_mooshroom.png");
        }

        @Override
        public @Nullable Resource<Image> entityCowRedMooshroom() {
            return get("textures/entity/cow/red_mooshroom.png");
        }

        @Override
        public @Nullable Resource<Image> entityFishingHook() {
            return get("textures/entity/fishing_hook.png");
        }

        @Override
        public @Nullable Resource<Image> entityFoxFox() {
            return get("textures/entity/fox/fox.png");
        }

        @Override
        public @Nullable Resource<Image> entityFoxFoxSleep() {
            return get("textures/entity/fox/fox_sleep.png");
        }

        @Override
        public @Nullable Resource<Image> entityFoxSnowFox() {
            return get("textures/entity/fox/snow_fox.png");
        }

        @Override
        public @Nullable Resource<Image> entityFoxSnowFoxSleep() {
            return get("textures/entity/fox/snow_fox_sleep.png");
        }

        @Override
        public @Nullable Resource<Image> entityHorseArmorHorseArmorLeather() {
            return get("textures/entity/horse/armor/horse_armor_leather.png");
        }

        @Override
        public @Nullable Resource<Image> entityIllagerPillager() {
            return get("textures/entity/illager/pillager.png");
        }

        @Override
        public @Nullable Resource<Image> entityIllagerRavager() {
            return get("textures/entity/illager/ravager.png");
        }

        @Override
        public @Nullable Resource<Image> entityLlamaDecorTraderLlama() {
            return get("textures/entity/llama/decor/trader_llama.png");
        }

        @Override
        public @Nullable Resource<Image> entityPandaAggressivePanda() {
            return get("textures/entity/panda/aggressive_panda.png");
        }

        @Override
        public @Nullable Resource<Image> entityPandaBrownPanda() {
            return get("textures/entity/panda/brown_panda.png");
        }

        @Override
        public @Nullable Resource<Image> entityPandaLazyPanda() {
            return get("textures/entity/panda/lazy_panda.png");
        }

        @Override
        public @Nullable Resource<Image> entityPandaPanda() {
            return get("textures/entity/panda/panda.png");
        }

        @Override
        public @Nullable Resource<Image> entityPandaPlayfulPanda() {
            return get("textures/entity/panda/playful_panda.png");
        }

        @Override
        public @Nullable Resource<Image> entityPandaWeakPanda() {
            return get("textures/entity/panda/weak_panda.png");
        }

        @Override
        public @Nullable Resource<Image> entityPandaWorriedPanda() {
            return get("textures/entity/panda/worried_panda.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldGlobe() {
            return get("textures/entity/shield/globe.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsAcacia() {
            return get("textures/entity/signs/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsBirch() {
            return get("textures/entity/signs/birch.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsDarkOak() {
            return get("textures/entity/signs/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsJungle() {
            return get("textures/entity/signs/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsOak() {
            return get("textures/entity/signs/oak.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsSpruce() {
            return get("textures/entity/signs/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionArmorer() {
            return get("textures/entity/villager/profession/armorer.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionButcher() {
            return get("textures/entity/villager/profession/butcher.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionCartographer() {
            return get("textures/entity/villager/profession/cartographer.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionCleric() {
            return get("textures/entity/villager/profession/cleric.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionFarmer() {
            return get("textures/entity/villager/profession/farmer.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionFisherman() {
            return get("textures/entity/villager/profession/fisherman.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionFletcher() {
            return get("textures/entity/villager/profession/fletcher.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionLeatherworker() {
            return get("textures/entity/villager/profession/leatherworker.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionLibrarian() {
            return get("textures/entity/villager/profession/librarian.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionMason() {
            return get("textures/entity/villager/profession/mason.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionNitwit() {
            return get("textures/entity/villager/profession/nitwit.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionShepherd() {
            return get("textures/entity/villager/profession/shepherd.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionToolsmith() {
            return get("textures/entity/villager/profession/toolsmith.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionWeaponsmith() {
            return get("textures/entity/villager/profession/weaponsmith.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionLevelDiamond() {
            return get("textures/entity/villager/profession_level/diamond.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionLevelEmerald() {
            return get("textures/entity/villager/profession_level/emerald.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionLevelGold() {
            return get("textures/entity/villager/profession_level/gold.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionLevelIron() {
            return get("textures/entity/villager/profession_level/iron.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerProfessionLevelStone() {
            return get("textures/entity/villager/profession_level/stone.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerTypeDesert() {
            return get("textures/entity/villager/type/desert.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerTypeJungle() {
            return get("textures/entity/villager/type/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerTypePlains() {
            return get("textures/entity/villager/type/plains.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerTypeSavanna() {
            return get("textures/entity/villager/type/savanna.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerTypeSnow() {
            return get("textures/entity/villager/type/snow.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerTypeSwamp() {
            return get("textures/entity/villager/type/swamp.png");
        }

        @Override
        public @Nullable Resource<Image> entityVillagerTypeTaiga() {
            return get("textures/entity/villager/type/taiga.png");
        }

        @Override
        public @Nullable Resource<Image> entityWanderingTrader() {
            return get("textures/entity/wandering_trader.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionArmorer() {
            return get("textures/entity/zombie_villager/profession/armorer.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionButcher() {
            return get("textures/entity/zombie_villager/profession/butcher.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionCartographer() {
            return get("textures/entity/zombie_villager/profession/cartographer.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionCleric() {
            return get("textures/entity/zombie_villager/profession/cleric.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionFarmer() {
            return get("textures/entity/zombie_villager/profession/farmer.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionFisherman() {
            return get("textures/entity/zombie_villager/profession/fisherman.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionFletcher() {
            return get("textures/entity/zombie_villager/profession/fletcher.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionLeatherworker() {
            return get("textures/entity/zombie_villager/profession/leatherworker.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionLibrarian() {
            return get("textures/entity/zombie_villager/profession/librarian.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionMason() {
            return get("textures/entity/zombie_villager/profession/mason.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionNitwit() {
            return get("textures/entity/zombie_villager/profession/nitwit.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionShepherd() {
            return get("textures/entity/zombie_villager/profession/shepherd.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionToolsmith() {
            return get("textures/entity/zombie_villager/profession/toolsmith.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionWeaponsmith() {
            return get("textures/entity/zombie_villager/profession/weaponsmith.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionLevelDiamond() {
            return get("textures/entity/zombie_villager/profession_level/diamond.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionLevelEmerald() {
            return get("textures/entity/zombie_villager/profession_level/emerald.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionLevelGold() {
            return get("textures/entity/zombie_villager/profession_level/gold.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionLevelIron() {
            return get("textures/entity/zombie_villager/profession_level/iron.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerProfessionLevelStone() {
            return get("textures/entity/zombie_villager/profession_level/stone.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerTypeDesert() {
            return get("textures/entity/zombie_villager/type/desert.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerTypeJungle() {
            return get("textures/entity/zombie_villager/type/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerTypePlains() {
            return get("textures/entity/zombie_villager/type/plains.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerTypeSavanna() {
            return get("textures/entity/zombie_villager/type/savanna.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerTypeSnow() {
            return get("textures/entity/zombie_villager/type/snow.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerTypeSwamp() {
            return get("textures/entity/zombie_villager/type/swamp.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerTypeTaiga() {
            return get("textures/entity/zombie_villager/type/taiga.png");
        }

        @Override
        public @Nullable Resource<Image> guiAccessibility() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiCheckbox() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiContainerBlastFurnace() {
            return get("textures/gui/container/blast_furnace.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerCartographyTable() {
            return get("textures/gui/container/cartography_table.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerGrindstone() {
            return get("textures/gui/container/grindstone.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerLoom() {
            return get("textures/gui/container/loom.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerSmoker() {
            return get("textures/gui/container/smoker.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerStonecutter() {
            return get("textures/gui/container/stonecutter.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerVillager2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemAcaciaSign() {
            return get("textures/item/acacia_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemBamboo() {
            return get("textures/item/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> itemBell() {
            return get("textures/item/bell.png");
        }

        @Override
        public @Nullable Resource<Image> itemBirchSign() {
            return get("textures/item/birch_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemBlackDye() {
            return get("textures/item/black_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemBlueDye() {
            return get("textures/item/blue_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemBrownDye() {
            return get("textures/item/brown_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemCampfire() {
            return get("textures/item/campfire.png");
        }

        @Override
        public @Nullable Resource<Image> itemCreeperBannerPattern() {
            return get("textures/item/creeper_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> itemCrossbowArrow() {
            return get("textures/item/crossbow_arrow.png");
        }

        @Override
        public @Nullable Resource<Image> itemCrossbowFirework() {
            return get("textures/item/crossbow_firework.png");
        }

        @Override
        public @Nullable Resource<Image> itemCrossbowPulling0() {
            return get("textures/item/crossbow_pulling_0.png");
        }

        @Override
        public @Nullable Resource<Image> itemCrossbowPulling1() {
            return get("textures/item/crossbow_pulling_1.png");
        }

        @Override
        public @Nullable Resource<Image> itemCrossbowPulling2() {
            return get("textures/item/crossbow_pulling_2.png");
        }

        @Override
        public @Nullable Resource<Image> itemCrossbowStandby() {
            return get("textures/item/crossbow_standby.png");
        }

        @Override
        public @Nullable Resource<Image> itemDarkOakSign() {
            return get("textures/item/dark_oak_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemFlowerBannerPattern() {
            return get("textures/item/flower_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> itemGlobeBannerPattern() {
            return get("textures/item/globe_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> itemGreenDye() {
            return get("textures/item/green_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemJungleSign() {
            return get("textures/item/jungle_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemLantern() {
            return get("textures/item/lantern.png");
        }

        @Override
        public @Nullable Resource<Image> itemLeatherHorseArmor() {
            return get("textures/item/leather_horse_armor.png");
        }

        @Override
        public @Nullable Resource<Image> itemMojangBannerPattern() {
            return get("textures/item/mojang_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> itemOakSign() {
            return get("textures/item/oak_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemRedDye() {
            return get("textures/item/red_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemSkullBannerPattern() {
            return get("textures/item/skull_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpruceSign() {
            return get("textures/item/spruce_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemSuspiciousStew() {
            return get("textures/item/suspicious_stew.png");
        }

        @Override
        public @Nullable Resource<Image> itemSweetBerries() {
            return get("textures/item/sweet_berries.png");
        }

        @Override
        public @Nullable Resource<Image> itemWhiteDye() {
            return get("textures/item/white_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemYellowDye() {
            return get("textures/item/yellow_dye.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectAbsorption() {
            return get("textures/mob_effect/absorption.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectBadOmen() {
            return get("textures/mob_effect/bad_omen.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectBlindness() {
            return get("textures/mob_effect/blindness.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectConduitPower() {
            return get("textures/mob_effect/conduit_power.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectDolphinsGrace() {
            return get("textures/mob_effect/dolphins_grace.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectFireResistance() {
            return get("textures/mob_effect/fire_resistance.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectGlowing() {
            return get("textures/mob_effect/glowing.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectHaste() {
            return get("textures/mob_effect/haste.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectHealthBoost() {
            return get("textures/mob_effect/health_boost.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectHeroOfTheVillage() {
            return get("textures/mob_effect/hero_of_the_village.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectHunger() {
            return get("textures/mob_effect/hunger.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectInstantDamage() {
            return get("textures/mob_effect/instant_damage.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectInstantHealth() {
            return get("textures/mob_effect/instant_health.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectInvisibility() {
            return get("textures/mob_effect/invisibility.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectJumpBoost() {
            return get("textures/mob_effect/jump_boost.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectLevitation() {
            return get("textures/mob_effect/levitation.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectLuck() {
            return get("textures/mob_effect/luck.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectMiningFatigue() {
            return get("textures/mob_effect/mining_fatigue.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectNausea() {
            return get("textures/mob_effect/nausea.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectNightVision() {
            return get("textures/mob_effect/night_vision.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectPoison() {
            return get("textures/mob_effect/poison.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectRegeneration() {
            return get("textures/mob_effect/regeneration.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectResistance() {
            return get("textures/mob_effect/resistance.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectSaturation() {
            return get("textures/mob_effect/saturation.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectSlowFalling() {
            return get("textures/mob_effect/slow_falling.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectSlowness() {
            return get("textures/mob_effect/slowness.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectSpeed() {
            return get("textures/mob_effect/speed.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectStrength() {
            return get("textures/mob_effect/strength.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectUnluck() {
            return get("textures/mob_effect/unluck.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectWaterBreathing() {
            return get("textures/mob_effect/water_breathing.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectWeakness() {
            return get("textures/mob_effect/weakness.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectWither() {
            return get("textures/mob_effect/wither.png");
        }

        @Override
        public @Nullable Resource<Image> paintingAlban() {
            return get("textures/painting/alban.png");
        }

        @Override
        public @Nullable Resource<Image> paintingAztec() {
            return get("textures/painting/aztec.png");
        }

        @Override
        public @Nullable Resource<Image> paintingAztec2() {
            return get("textures/painting/aztec2.png");
        }

        @Override
        public @Nullable Resource<Image> paintingBack() {
            return get("textures/painting/back.png");
        }

        @Override
        public @Nullable Resource<Image> paintingBomb() {
            return get("textures/painting/bomb.png");
        }

        @Override
        public @Nullable Resource<Image> paintingBurningSkull() {
            return get("textures/painting/burning_skull.png");
        }

        @Override
        public @Nullable Resource<Image> paintingBust() {
            return get("textures/painting/bust.png");
        }

        @Override
        public @Nullable Resource<Image> paintingCourbet() {
            return get("textures/painting/courbet.png");
        }

        @Override
        public @Nullable Resource<Image> paintingCreebet() {
            return get("textures/painting/creebet.png");
        }

        @Override
        public @Nullable Resource<Image> paintingDonkeyKong() {
            return get("textures/painting/donkey_kong.png");
        }

        @Override
        public @Nullable Resource<Image> paintingFighters() {
            return get("textures/painting/fighters.png");
        }

        @Override
        public @Nullable Resource<Image> paintingGraham() {
            return get("textures/painting/graham.png");
        }

        @Override
        public @Nullable Resource<Image> paintingKebab() {
            return get("textures/painting/kebab.png");
        }

        @Override
        public @Nullable Resource<Image> paintingMatch() {
            return get("textures/painting/match.png");
        }

        @Override
        public @Nullable Resource<Image> paintingPigscene() {
            return get("textures/painting/pigscene.png");
        }

        @Override
        public @Nullable Resource<Image> paintingPlant() {
            return get("textures/painting/plant.png");
        }

        @Override
        public @Nullable Resource<Image> paintingPointer() {
            return get("textures/painting/pointer.png");
        }

        @Override
        public @Nullable Resource<Image> paintingPool() {
            return get("textures/painting/pool.png");
        }

        @Override
        public @Nullable Resource<Image> paintingSea() {
            return get("textures/painting/sea.png");
        }

        @Override
        public @Nullable Resource<Image> paintingSkeleton() {
            return get("textures/painting/skeleton.png");
        }

        @Override
        public @Nullable Resource<Image> paintingSkullAndRoses() {
            return get("textures/painting/skull_and_roses.png");
        }

        @Override
        public @Nullable Resource<Image> paintingStage() {
            return get("textures/painting/stage.png");
        }

        @Override
        public @Nullable Resource<Image> paintingSunset() {
            return get("textures/painting/sunset.png");
        }

        @Override
        public @Nullable Resource<Image> paintingVoid() {
            return get("textures/painting/void.png");
        }

        @Override
        public @Nullable Resource<Image> paintingWanderer() {
            return get("textures/painting/wanderer.png");
        }

        @Override
        public @Nullable Resource<Image> paintingWasteland() {
            return get("textures/painting/wasteland.png");
        }

        @Override
        public @Nullable Resource<Image> paintingWither() {
            return get("textures/painting/wither.png");
        }

        @Override
        public @Nullable Resource<Image> particleAngry() {
            return get("textures/particle/angry.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke0() {
            return get("textures/particle/big_smoke_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke1() {
            return get("textures/particle/big_smoke_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke10() {
            return get("textures/particle/big_smoke_10.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke11() {
            return get("textures/particle/big_smoke_11.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke2() {
            return get("textures/particle/big_smoke_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke3() {
            return get("textures/particle/big_smoke_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke4() {
            return get("textures/particle/big_smoke_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke5() {
            return get("textures/particle/big_smoke_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke6() {
            return get("textures/particle/big_smoke_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke7() {
            return get("textures/particle/big_smoke_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke8() {
            return get("textures/particle/big_smoke_8.png");
        }

        @Override
        public @Nullable Resource<Image> particleBigSmoke9() {
            return get("textures/particle/big_smoke_9.png");
        }

        @Override
        public @Nullable Resource<Image> particleBubble() {
            return get("textures/particle/bubble.png");
        }

        @Override
        public @Nullable Resource<Image> particleBubblePop0() {
            return get("textures/particle/bubble_pop_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleBubblePop1() {
            return get("textures/particle/bubble_pop_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleBubblePop2() {
            return get("textures/particle/bubble_pop_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleBubblePop3() {
            return get("textures/particle/bubble_pop_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleBubblePop4() {
            return get("textures/particle/bubble_pop_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleCriticalHit() {
            return get("textures/particle/critical_hit.png");
        }

        @Override
        public @Nullable Resource<Image> particleDamage() {
            return get("textures/particle/damage.png");
        }

        @Override
        public @Nullable Resource<Image> particleDripFall() {
            return get("textures/particle/drip_fall.png");
        }

        @Override
        public @Nullable Resource<Image> particleDripHang() {
            return get("textures/particle/drip_hang.png");
        }

        @Override
        public @Nullable Resource<Image> particleDripLand() {
            return get("textures/particle/drip_land.png");
        }

        @Override
        public @Nullable Resource<Image> particleEffect0() {
            return get("textures/particle/effect_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleEffect1() {
            return get("textures/particle/effect_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleEffect2() {
            return get("textures/particle/effect_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleEffect3() {
            return get("textures/particle/effect_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleEffect4() {
            return get("textures/particle/effect_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleEffect5() {
            return get("textures/particle/effect_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleEffect6() {
            return get("textures/particle/effect_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleEffect7() {
            return get("textures/particle/effect_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleEnchantedHit() {
            return get("textures/particle/enchanted_hit.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion0() {
            return get("textures/particle/explosion_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion1() {
            return get("textures/particle/explosion_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion10() {
            return get("textures/particle/explosion_10.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion11() {
            return get("textures/particle/explosion_11.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion12() {
            return get("textures/particle/explosion_12.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion13() {
            return get("textures/particle/explosion_13.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion14() {
            return get("textures/particle/explosion_14.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion15() {
            return get("textures/particle/explosion_15.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion2() {
            return get("textures/particle/explosion_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion3() {
            return get("textures/particle/explosion_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion4() {
            return get("textures/particle/explosion_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion5() {
            return get("textures/particle/explosion_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion6() {
            return get("textures/particle/explosion_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion7() {
            return get("textures/particle/explosion_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion8() {
            return get("textures/particle/explosion_8.png");
        }

        @Override
        public @Nullable Resource<Image> particleExplosion9() {
            return get("textures/particle/explosion_9.png");
        }

        @Override
        public @Nullable Resource<Image> particleFlame() {
            return get("textures/particle/flame.png");
        }

        @Override
        public @Nullable Resource<Image> particleFlash() {
            return get("textures/particle/flash.png");
        }

        @Override
        public @Nullable Resource<Image> particleGeneric0() {
            return get("textures/particle/generic_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleGeneric1() {
            return get("textures/particle/generic_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleGeneric2() {
            return get("textures/particle/generic_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleGeneric3() {
            return get("textures/particle/generic_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleGeneric4() {
            return get("textures/particle/generic_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleGeneric5() {
            return get("textures/particle/generic_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleGeneric6() {
            return get("textures/particle/generic_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleGeneric7() {
            return get("textures/particle/generic_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleGlint() {
            return get("textures/particle/glint.png");
        }

        @Override
        public @Nullable Resource<Image> particleGlitter0() {
            return get("textures/particle/glitter_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleGlitter1() {
            return get("textures/particle/glitter_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleGlitter2() {
            return get("textures/particle/glitter_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleGlitter3() {
            return get("textures/particle/glitter_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleGlitter4() {
            return get("textures/particle/glitter_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleGlitter5() {
            return get("textures/particle/glitter_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleGlitter6() {
            return get("textures/particle/glitter_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleGlitter7() {
            return get("textures/particle/glitter_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleHeart() {
            return get("textures/particle/heart.png");
        }

        @Override
        public @Nullable Resource<Image> particleLava() {
            return get("textures/particle/lava.png");
        }

        @Override
        public @Nullable Resource<Image> particleNautilus() {
            return get("textures/particle/nautilus.png");
        }

        @Override
        public @Nullable Resource<Image> particleNote() {
            return get("textures/particle/note.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaA() {
            return get("textures/particle/sga_a.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaB() {
            return get("textures/particle/sga_b.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaC() {
            return get("textures/particle/sga_c.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaD() {
            return get("textures/particle/sga_d.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaE() {
            return get("textures/particle/sga_e.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaF() {
            return get("textures/particle/sga_f.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaG() {
            return get("textures/particle/sga_g.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaH() {
            return get("textures/particle/sga_h.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaI() {
            return get("textures/particle/sga_i.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaJ() {
            return get("textures/particle/sga_j.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaK() {
            return get("textures/particle/sga_k.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaL() {
            return get("textures/particle/sga_l.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaM() {
            return get("textures/particle/sga_m.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaN() {
            return get("textures/particle/sga_n.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaO() {
            return get("textures/particle/sga_o.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaP() {
            return get("textures/particle/sga_p.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaQ() {
            return get("textures/particle/sga_q.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaR() {
            return get("textures/particle/sga_r.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaS() {
            return get("textures/particle/sga_s.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaT() {
            return get("textures/particle/sga_t.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaU() {
            return get("textures/particle/sga_u.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaV() {
            return get("textures/particle/sga_v.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaW() {
            return get("textures/particle/sga_w.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaX() {
            return get("textures/particle/sga_x.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaY() {
            return get("textures/particle/sga_y.png");
        }

        @Override
        public @Nullable Resource<Image> particleSgaZ() {
            return get("textures/particle/sga_z.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpark0() {
            return get("textures/particle/spark_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpark1() {
            return get("textures/particle/spark_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpark2() {
            return get("textures/particle/spark_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpark3() {
            return get("textures/particle/spark_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpark4() {
            return get("textures/particle/spark_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpark5() {
            return get("textures/particle/spark_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpark6() {
            return get("textures/particle/spark_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpark7() {
            return get("textures/particle/spark_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpell0() {
            return get("textures/particle/spell_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpell1() {
            return get("textures/particle/spell_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpell2() {
            return get("textures/particle/spell_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpell3() {
            return get("textures/particle/spell_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpell4() {
            return get("textures/particle/spell_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpell5() {
            return get("textures/particle/spell_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpell6() {
            return get("textures/particle/spell_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleSpell7() {
            return get("textures/particle/spell_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleSplash0() {
            return get("textures/particle/splash_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleSplash1() {
            return get("textures/particle/splash_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleSplash2() {
            return get("textures/particle/splash_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleSplash3() {
            return get("textures/particle/splash_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleSweep0() {
            return get("textures/particle/sweep_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleSweep1() {
            return get("textures/particle/sweep_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleSweep2() {
            return get("textures/particle/sweep_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleSweep3() {
            return get("textures/particle/sweep_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleSweep4() {
            return get("textures/particle/sweep_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleSweep5() {
            return get("textures/particle/sweep_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleSweep6() {
            return get("textures/particle/sweep_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleSweep7() {
            return get("textures/particle/sweep_7.png");
        }

    }

    static class ModelsImpl extends Minecraft1131PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaSign() {
            return get("models/block/acacia_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesiteSlab() {
            return get("models/block/andesite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesiteSlabTop() {
            return get("models/block/andesite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesiteStairs() {
            return get("models/block/andesite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesiteStairsInner() {
            return get("models/block/andesite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesiteStairsOuter() {
            return get("models/block/andesite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesiteWallInventory() {
            return get("models/block/andesite_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesiteWallPost() {
            return get("models/block/andesite_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesiteWallSide() {
            return get("models/block/andesite_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockBamboo1Age0() {
            return get("models/block/bamboo1_age0.json");
        }

        @Override
        public @Nullable Resource<Model> blockBamboo1Age1() {
            return get("models/block/bamboo1_age1.json");
        }

        @Override
        public @Nullable Resource<Model> blockBamboo2Age0() {
            return get("models/block/bamboo2_age0.json");
        }

        @Override
        public @Nullable Resource<Model> blockBamboo2Age1() {
            return get("models/block/bamboo2_age1.json");
        }

        @Override
        public @Nullable Resource<Model> blockBamboo3Age0() {
            return get("models/block/bamboo3_age0.json");
        }

        @Override
        public @Nullable Resource<Model> blockBamboo3Age1() {
            return get("models/block/bamboo3_age1.json");
        }

        @Override
        public @Nullable Resource<Model> blockBamboo4Age0() {
            return get("models/block/bamboo4_age0.json");
        }

        @Override
        public @Nullable Resource<Model> blockBamboo4Age1() {
            return get("models/block/bamboo4_age1.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooLargeLeaves() {
            return get("models/block/bamboo_large_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooSapling() {
            return get("models/block/bamboo_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockBambooSmallLeaves() {
            return get("models/block/bamboo_small_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockBarrel() {
            return get("models/block/barrel.json");
        }

        @Override
        public @Nullable Resource<Model> blockBarrelOpen() {
            return get("models/block/barrel_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBellBetweenWalls() {
            return get("models/block/bell_between_walls.json");
        }

        @Override
        public @Nullable Resource<Model> blockBellCeiling() {
            return get("models/block/bell_ceiling.json");
        }

        @Override
        public @Nullable Resource<Model> blockBellFloor() {
            return get("models/block/bell_floor.json");
        }

        @Override
        public @Nullable Resource<Model> blockBellWall() {
            return get("models/block/bell_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchSign() {
            return get("models/block/birch_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlastFurnace() {
            return get("models/block/blast_furnace.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlastFurnaceOn() {
            return get("models/block/blast_furnace_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrickWallInventory() {
            return get("models/block/brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrickWallPost() {
            return get("models/block/brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrickWallSide() {
            return get("models/block/brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockCampfire() {
            return get("models/block/campfire.json");
        }

        @Override
        public @Nullable Resource<Model> blockCampfireOff() {
            return get("models/block/campfire_off.json");
        }

        @Override
        public @Nullable Resource<Model> blockCartographyTable() {
            return get("models/block/cartography_table.json");
        }

        @Override
        public @Nullable Resource<Model> blockComposter() {
            return get("models/block/composter.json");
        }

        @Override
        public @Nullable Resource<Model> blockComposterContents1() {
            return get("models/block/composter_contents1.json");
        }

        @Override
        public @Nullable Resource<Model> blockComposterContents2() {
            return get("models/block/composter_contents2.json");
        }

        @Override
        public @Nullable Resource<Model> blockComposterContents3() {
            return get("models/block/composter_contents3.json");
        }

        @Override
        public @Nullable Resource<Model> blockComposterContents4() {
            return get("models/block/composter_contents4.json");
        }

        @Override
        public @Nullable Resource<Model> blockComposterContents5() {
            return get("models/block/composter_contents5.json");
        }

        @Override
        public @Nullable Resource<Model> blockComposterContents6() {
            return get("models/block/composter_contents6.json");
        }

        @Override
        public @Nullable Resource<Model> blockComposterContents7() {
            return get("models/block/composter_contents7.json");
        }

        @Override
        public @Nullable Resource<Model> blockComposterContentsReady() {
            return get("models/block/composter_contents_ready.json");
        }

        @Override
        public @Nullable Resource<Model> blockCornflower() {
            return get("models/block/cornflower.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutRedSandstoneSlab() {
            return get("models/block/cut_red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutRedSandstoneSlabTop() {
            return get("models/block/cut_red_sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutSandstoneSlab() {
            return get("models/block/cut_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutSandstoneSlabTop() {
            return get("models/block/cut_sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakSign() {
            return get("models/block/dark_oak_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockDioriteSlab() {
            return get("models/block/diorite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockDioriteSlabTop() {
            return get("models/block/diorite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockDioriteStairs() {
            return get("models/block/diorite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockDioriteStairsInner() {
            return get("models/block/diorite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockDioriteStairsOuter() {
            return get("models/block/diorite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockDioriteWallInventory() {
            return get("models/block/diorite_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockDioriteWallPost() {
            return get("models/block/diorite_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockDioriteWallSide() {
            return get("models/block/diorite_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndStoneBrickSlab() {
            return get("models/block/end_stone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndStoneBrickSlabTop() {
            return get("models/block/end_stone_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndStoneBrickStairs() {
            return get("models/block/end_stone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndStoneBrickStairsInner() {
            return get("models/block/end_stone_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndStoneBrickStairsOuter() {
            return get("models/block/end_stone_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndStoneBrickWallInventory() {
            return get("models/block/end_stone_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndStoneBrickWallPost() {
            return get("models/block/end_stone_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndStoneBrickWallSide() {
            return get("models/block/end_stone_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockFletchingTable() {
            return get("models/block/fletching_table.json");
        }

        @Override
        public @Nullable Resource<Model> blockGraniteSlab() {
            return get("models/block/granite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockGraniteSlabTop() {
            return get("models/block/granite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockGraniteStairs() {
            return get("models/block/granite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockGraniteStairsInner() {
            return get("models/block/granite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockGraniteStairsOuter() {
            return get("models/block/granite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockGraniteWallInventory() {
            return get("models/block/granite_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockGraniteWallPost() {
            return get("models/block/granite_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockGraniteWallSide() {
            return get("models/block/granite_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrindstone() {
            return get("models/block/grindstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockHangingLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJigsaw() {
            return get("models/block/jigsaw.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleSign() {
            return get("models/block/jungle_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockLantern() {
            return get("models/block/lantern.json");
        }

        @Override
        public @Nullable Resource<Model> blockLectern() {
            return get("models/block/lectern.json");
        }

        @Override
        public @Nullable Resource<Model> blockLilyOfTheValley() {
            return get("models/block/lily_of_the_valley.json");
        }

        @Override
        public @Nullable Resource<Model> blockLoom() {
            return get("models/block/loom.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyCobblestoneSlab() {
            return get("models/block/mossy_cobblestone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyCobblestoneSlabTop() {
            return get("models/block/mossy_cobblestone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyCobblestoneStairs() {
            return get("models/block/mossy_cobblestone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyCobblestoneStairsInner() {
            return get("models/block/mossy_cobblestone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyCobblestoneStairsOuter() {
            return get("models/block/mossy_cobblestone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyStoneBrickSlab() {
            return get("models/block/mossy_stone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyStoneBrickSlabTop() {
            return get("models/block/mossy_stone_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyStoneBrickStairs() {
            return get("models/block/mossy_stone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyStoneBrickStairsInner() {
            return get("models/block/mossy_stone_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyStoneBrickStairsOuter() {
            return get("models/block/mossy_stone_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyStoneBrickWallInventory() {
            return get("models/block/mossy_stone_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyStoneBrickWallPost() {
            return get("models/block/mossy_stone_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyStoneBrickWallSide() {
            return get("models/block/mossy_stone_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickWallInventory() {
            return get("models/block/nether_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickWallPost() {
            return get("models/block/nether_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickWallSide() {
            return get("models/block/nether_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrientableWithBottom() {
            return get("models/block/orientable_with_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedAndesiteSlab() {
            return get("models/block/polished_andesite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedAndesiteSlabTop() {
            return get("models/block/polished_andesite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedAndesiteStairs() {
            return get("models/block/polished_andesite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedAndesiteStairsInner() {
            return get("models/block/polished_andesite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedAndesiteStairsOuter() {
            return get("models/block/polished_andesite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDioriteSlab() {
            return get("models/block/polished_diorite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDioriteSlabTop() {
            return get("models/block/polished_diorite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDioriteStairs() {
            return get("models/block/polished_diorite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDioriteStairsInner() {
            return get("models/block/polished_diorite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDioriteStairsOuter() {
            return get("models/block/polished_diorite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedGraniteSlab() {
            return get("models/block/polished_granite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedGraniteSlabTop() {
            return get("models/block/polished_granite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedGraniteStairs() {
            return get("models/block/polished_granite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedGraniteStairsInner() {
            return get("models/block/polished_granite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedGraniteStairsOuter() {
            return get("models/block/polished_granite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedBamboo() {
            return get("models/block/potted_bamboo.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedCornflower() {
            return get("models/block/potted_cornflower.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedLilyOfTheValley() {
            return get("models/block/potted_lily_of_the_valley.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedWitherRose() {
            return get("models/block/potted_wither_rose.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineWallInventory() {
            return get("models/block/prismarine_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineWallPost() {
            return get("models/block/prismarine_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineWallSide() {
            return get("models/block/prismarine_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrickSlab() {
            return get("models/block/red_nether_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrickSlabTop() {
            return get("models/block/red_nether_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrickStairs() {
            return get("models/block/red_nether_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrickStairsInner() {
            return get("models/block/red_nether_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrickStairsOuter() {
            return get("models/block/red_nether_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrickWallInventory() {
            return get("models/block/red_nether_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrickWallPost() {
            return get("models/block/red_nether_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrickWallSide() {
            return get("models/block/red_nether_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneWallInventory() {
            return get("models/block/red_sandstone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneWallPost() {
            return get("models/block/red_sandstone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneWallSide() {
            return get("models/block/red_sandstone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneWallInventory() {
            return get("models/block/sandstone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneWallPost() {
            return get("models/block/sandstone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneWallSide() {
            return get("models/block/sandstone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockScaffoldingStable() {
            return get("models/block/scaffolding_stable.json");
        }

        @Override
        public @Nullable Resource<Model> blockScaffoldingUnstable() {
            return get("models/block/scaffolding_unstable.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmithingTable() {
            return get("models/block/smithing_table.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoker() {
            return get("models/block/smoker.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmokerOn() {
            return get("models/block/smoker_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothQuartzSlab() {
            return get("models/block/smooth_quartz_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothQuartzSlabTop() {
            return get("models/block/smooth_quartz_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothQuartzStairs() {
            return get("models/block/smooth_quartz_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothQuartzStairsInner() {
            return get("models/block/smooth_quartz_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothQuartzStairsOuter() {
            return get("models/block/smooth_quartz_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothRedSandstoneSlab() {
            return get("models/block/smooth_red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothRedSandstoneSlabTop() {
            return get("models/block/smooth_red_sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothRedSandstoneStairs() {
            return get("models/block/smooth_red_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothRedSandstoneStairsInner() {
            return get("models/block/smooth_red_sandstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothRedSandstoneStairsOuter() {
            return get("models/block/smooth_red_sandstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothSandstoneSlab() {
            return get("models/block/smooth_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothSandstoneSlabTop() {
            return get("models/block/smooth_sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothSandstoneStairs() {
            return get("models/block/smooth_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothSandstoneStairsInner() {
            return get("models/block/smooth_sandstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothSandstoneStairsOuter() {
            return get("models/block/smooth_sandstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothStoneSlabDouble() {
            return get("models/block/smooth_stone_slab_double.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothStoneSlabTop() {
            return get("models/block/smooth_stone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceSign() {
            return get("models/block/spruce_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneBrickWallInventory() {
            return get("models/block/stone_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneBrickWallPost() {
            return get("models/block/stone_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneBrickWallSide() {
            return get("models/block/stone_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneStairsInner() {
            return get("models/block/stone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneStairsOuter() {
            return get("models/block/stone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockStonecutter() {
            return get("models/block/stonecutter.json");
        }

        @Override
        public @Nullable Resource<Model> blockSweetBerryBushStage0() {
            return get("models/block/sweet_berry_bush_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> blockSweetBerryBushStage1() {
            return get("models/block/sweet_berry_bush_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> blockSweetBerryBushStage2() {
            return get("models/block/sweet_berry_bush_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> blockSweetBerryBushStage3() {
            return get("models/block/sweet_berry_bush_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> blockWitherRose() {
            return get("models/block/wither_rose.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaSign() {
            return get("models/item/acacia_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemAndesiteSlab() {
            return get("models/item/andesite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemAndesiteStairs() {
            return get("models/item/andesite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemAndesiteWall() {
            return get("models/item/andesite_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemBamboo() {
            return get("models/item/bamboo.json");
        }

        @Override
        public @Nullable Resource<Model> itemBarrel() {
            return get("models/item/barrel.json");
        }

        @Override
        public @Nullable Resource<Model> itemBell() {
            return get("models/item/bell.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchSign() {
            return get("models/item/birch_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackDye() {
            return get("models/item/black_dye.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlastFurnace() {
            return get("models/item/blast_furnace.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueDye() {
            return get("models/item/blue_dye.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrickWall() {
            return get("models/item/brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownDye() {
            return get("models/item/brown_dye.json");
        }

        @Override
        public @Nullable Resource<Model> itemCampfire() {
            return get("models/item/campfire.json");
        }

        @Override
        public @Nullable Resource<Model> itemCartographyTable() {
            return get("models/item/cartography_table.json");
        }

        @Override
        public @Nullable Resource<Model> itemCatSpawnEgg() {
            return get("models/item/cat_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemComposter() {
            return get("models/item/composter.json");
        }

        @Override
        public @Nullable Resource<Model> itemCornflower() {
            return get("models/item/cornflower.json");
        }

        @Override
        public @Nullable Resource<Model> itemCreeperBannerPattern() {
            return get("models/item/creeper_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrossbow() {
            return get("models/item/crossbow.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrossbowArrow() {
            return get("models/item/crossbow_arrow.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrossbowFirework() {
            return get("models/item/crossbow_firework.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrossbowPulling0() {
            return get("models/item/crossbow_pulling_0.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrossbowPulling1() {
            return get("models/item/crossbow_pulling_1.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrossbowPulling2() {
            return get("models/item/crossbow_pulling_2.json");
        }

        @Override
        public @Nullable Resource<Model> itemCutRedSandstoneSlab() {
            return get("models/item/cut_red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemCutSandstoneSlab() {
            return get("models/item/cut_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakSign() {
            return get("models/item/dark_oak_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemDioriteSlab() {
            return get("models/item/diorite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemDioriteStairs() {
            return get("models/item/diorite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemDioriteWall() {
            return get("models/item/diorite_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemEndStoneBrickSlab() {
            return get("models/item/end_stone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemEndStoneBrickStairs() {
            return get("models/item/end_stone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemEndStoneBrickWall() {
            return get("models/item/end_stone_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemFletchingTable() {
            return get("models/item/fletching_table.json");
        }

        @Override
        public @Nullable Resource<Model> itemFlowerBannerPattern() {
            return get("models/item/flower_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> itemFoxSpawnEgg() {
            return get("models/item/fox_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemGlobeBannerPattern() {
            return get("models/item/globe_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> itemGraniteSlab() {
            return get("models/item/granite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemGraniteStairs() {
            return get("models/item/granite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemGraniteWall() {
            return get("models/item/granite_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrindstone() {
            return get("models/item/grindstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemJigsaw() {
            return get("models/item/jigsaw.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleSign() {
            return get("models/item/jungle_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemLantern() {
            return get("models/item/lantern.json");
        }

        @Override
        public @Nullable Resource<Model> itemLeatherHorseArmor() {
            return get("models/item/leather_horse_armor.json");
        }

        @Override
        public @Nullable Resource<Model> itemLectern() {
            return get("models/item/lectern.json");
        }

        @Override
        public @Nullable Resource<Model> itemLilyOfTheValley() {
            return get("models/item/lily_of_the_valley.json");
        }

        @Override
        public @Nullable Resource<Model> itemLoom() {
            return get("models/item/loom.json");
        }

        @Override
        public @Nullable Resource<Model> itemMojangBannerPattern() {
            return get("models/item/mojang_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> itemMossyCobblestoneSlab() {
            return get("models/item/mossy_cobblestone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemMossyCobblestoneStairs() {
            return get("models/item/mossy_cobblestone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemMossyStoneBrickSlab() {
            return get("models/item/mossy_stone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemMossyStoneBrickStairs() {
            return get("models/item/mossy_stone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemMossyStoneBrickWall() {
            return get("models/item/mossy_stone_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetherBrickWall() {
            return get("models/item/nether_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemPandaSpawnEgg() {
            return get("models/item/panda_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemPillagerSpawnEgg() {
            return get("models/item/pillager_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedAndesiteSlab() {
            return get("models/item/polished_andesite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedAndesiteStairs() {
            return get("models/item/polished_andesite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedDioriteSlab() {
            return get("models/item/polished_diorite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedDioriteStairs() {
            return get("models/item/polished_diorite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedGraniteSlab() {
            return get("models/item/polished_granite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedGraniteStairs() {
            return get("models/item/polished_granite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemPrismarineWall() {
            return get("models/item/prismarine_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemRavagerSpawnEgg() {
            return get("models/item/ravager_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedNetherBrickSlab() {
            return get("models/item/red_nether_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedNetherBrickStairs() {
            return get("models/item/red_nether_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedNetherBrickWall() {
            return get("models/item/red_nether_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedSandstoneWall() {
            return get("models/item/red_sandstone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemSandstoneWall() {
            return get("models/item/sandstone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemScaffolding() {
            return get("models/item/scaffolding.json");
        }

        @Override
        public @Nullable Resource<Model> itemSkullBannerPattern() {
            return get("models/item/skull_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmithingTable() {
            return get("models/item/smithing_table.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoker() {
            return get("models/item/smoker.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothQuartzSlab() {
            return get("models/item/smooth_quartz_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothQuartzStairs() {
            return get("models/item/smooth_quartz_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothRedSandstoneSlab() {
            return get("models/item/smooth_red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothRedSandstoneStairs() {
            return get("models/item/smooth_red_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothSandstoneSlab() {
            return get("models/item/smooth_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothSandstoneStairs() {
            return get("models/item/smooth_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceSign() {
            return get("models/item/spruce_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemStoneBrickWall() {
            return get("models/item/stone_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemStonecutter() {
            return get("models/item/stonecutter.json");
        }

        @Override
        public @Nullable Resource<Model> itemSuspiciousStew() {
            return get("models/item/suspicious_stew.json");
        }

        @Override
        public @Nullable Resource<Model> itemSweetBerries() {
            return get("models/item/sweet_berries.json");
        }

        @Override
        public @Nullable Resource<Model> itemTraderLlamaSpawnEgg() {
            return get("models/item/trader_llama_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemWanderingTraderSpawnEgg() {
            return get("models/item/wandering_trader_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteDye() {
            return get("models/item/white_dye.json");
        }

        @Override
        public @Nullable Resource<Model> itemWitherRose() {
            return get("models/item/wither_rose.json");
        }

    }

    static class LanguagesImpl extends Minecraft1131PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> baRu() {
            return get("lang/ba_ru.json");
        }

        @Override
        public @Nullable Resource<Language> esEc() {
            return get("lang/es_ec.json");
        }

        @Override
        public @Nullable Resource<Language> esan() {
            return get("lang/esan.json");
        }

        @Override
        public @Nullable Resource<Language> gotDe() {
            return get("lang/got_de.json");
        }

        @Override
        public @Nullable Resource<Language> isv() {
            return get("lang/isv.json");
        }

        @Override
        public @Nullable Resource<Language> scn() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> tlPh() {
            return get("lang/tl_ph.json");
        }

        @Override
        public @Nullable Resource<Language> yiDe() {
            return get("lang/yi_de.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1131PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag bambooPlantableOn() {
            return Feature.Tag.of("minecraft", "bamboo_plantable_on");
        }

        @Override
        public @NotNull Feature.Tag beds() {
            return Feature.Tag.of("minecraft", "beds");
        }

        @Override
        public @NotNull Feature.Tag dirtLike() {
            return Feature.Tag.of("minecraft", "dirt_like");
        }

        @Override
        public @NotNull Feature.Tag dragonImmune() {
            return Feature.Tag.of("minecraft", "dragon_immune");
        }

        @Override
        public @NotNull Feature.Tag fences() {
            return Feature.Tag.of("minecraft", "fences");
        }

        @Override
        public @NotNull Feature.Tag signs() {
            return Feature.Tag.of("minecraft", "signs");
        }

        @Override
        public @NotNull Feature.Tag smallFlowers() {
            return Feature.Tag.of("minecraft", "small_flowers");
        }

        @Override
        public @NotNull Feature.Tag standingSigns() {
            return Feature.Tag.of("minecraft", "standing_signs");
        }

        @Override
        public @NotNull Feature.Tag wallSigns() {
            return Feature.Tag.of("minecraft", "wall_signs");
        }

        @Override
        public @NotNull Feature.Tag walls() {
            return Feature.Tag.of("minecraft", "walls");
        }

        @Override
        public @NotNull Feature.Tag witherImmune() {
            return Feature.Tag.of("minecraft", "wither_immune");
        }

        @Override
        public @NotNull Feature.Tag woodenFences() {
            return Feature.Tag.of("minecraft", "wooden_fences");
        }

    }

    static class ItemTagsImpl extends Minecraft1130PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag arrows() {
            return Feature.Tag.of("minecraft", "arrows");
        }

        @Override
        public @NotNull Feature.Tag beds() {
            return Feature.Tag.of("minecraft", "beds");
        }

        @Override
        public @NotNull Feature.Tag coals() {
            return Feature.Tag.of("minecraft", "coals");
        }

        @Override
        public @NotNull Feature.Tag fences() {
            return Feature.Tag.of("minecraft", "fences");
        }

        @Override
        public @NotNull Feature.Tag musicDiscs() {
            return Feature.Tag.of("minecraft", "music_discs");
        }

        @Override
        public @NotNull Feature.Tag signs() {
            return Feature.Tag.of("minecraft", "signs");
        }

        @Override
        public @NotNull Feature.Tag smallFlowers() {
            return Feature.Tag.of("minecraft", "small_flowers");
        }

        @Override
        public @NotNull Feature.Tag walls() {
            return Feature.Tag.of("minecraft", "walls");
        }

        @Override
        public @NotNull Feature.Tag woodenFences() {
            return Feature.Tag.of("minecraft", "wooden_fences");
        }

    }

    static class EntityTagsImpl extends Minecraft100PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag raiders() {
            return Feature.Tag.of("minecraft", "raiders");
        }

        @Override
        public @NotNull Feature.Tag skeletons() {
            return Feature.Tag.of("minecraft", "skeletons");
        }

    }

    static class RecipeTagsImpl extends Minecraft100PlatformImpl.RecipeTagsImpl implements RecipeTags {

        @Override
        public @NotNull Feature.Tag blasting() {
            return Feature.Tag.of("minecraft", "blasting");
        }

        @Override
        public @NotNull Feature.Tag campfireCooking() {
            return Feature.Tag.of("minecraft", "campfire_cooking");
        }

        @Override
        public @NotNull Feature.Tag crafting() {
            return Feature.Tag.of("minecraft", "crafting");
        }

        @Override
        public @NotNull Feature.Tag smelting() {
            return Feature.Tag.of("minecraft", "smelting");
        }

        @Override
        public @NotNull Feature.Tag smoking() {
            return Feature.Tag.of("minecraft", "smoking");
        }

        @Override
        public @NotNull Feature.Tag stonecutting() {
            return Feature.Tag.of("minecraft", "stonecutting");
        }

    }

    static class SpawnCategoriesImpl extends Minecraft142PlatformImpl.SpawnCategoriesImpl implements SpawnCategories {

        public SpawnCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> misc() {
            return this.nexo.createKey("minecraft", "misc");
        }

    }

    static class ColorsImpl extends Minecraft1130PlatformImpl.ColorsImpl implements Colors {

        @Override
        public @Nullable Color blackSign() {
            return MinecraftColors.resolve("black_sign");
        }

        @Override
        public @Nullable Color blueSign() {
            return MinecraftColors.resolve("blue_sign");
        }

        @Override
        public @Nullable Color brownSign() {
            return MinecraftColors.resolve("brown_sign");
        }

        @Override
        public @Nullable Color cyanSign() {
            return MinecraftColors.resolve("cyan_sign");
        }

        @Override
        public @Nullable Color graySign() {
            return MinecraftColors.resolve("gray_sign");
        }

        @Override
        public @Nullable Color greenSign() {
            return MinecraftColors.resolve("green_sign");
        }

        @Override
        public @Nullable Color lightBlueSign() {
            return MinecraftColors.resolve("light_blue_sign");
        }

        @Override
        public @Nullable Color lightGraySign() {
            return MinecraftColors.resolve("light_gray_sign");
        }

        @Override
        public @Nullable Color limeSign() {
            return MinecraftColors.resolve("lime_sign");
        }

        @Override
        public @Nullable Color magentaSign() {
            return MinecraftColors.resolve("magenta_sign");
        }

        @Override
        public @Nullable Color orangeSign() {
            return MinecraftColors.resolve("orange_sign");
        }

        @Override
        public @Nullable Color pinkSign() {
            return MinecraftColors.resolve("pink_sign");
        }

        @Override
        public @Nullable Color purpleSign() {
            return MinecraftColors.resolve("purple_sign");
        }

        @Override
        public @Nullable Color redSign() {
            return MinecraftColors.resolve("red_sign");
        }

        @Override
        public @Nullable Color whiteSign() {
            return MinecraftColors.resolve("white_sign");
        }

        @Override
        public @Nullable Color yellowSign() {
            return MinecraftColors.resolve("yellow_sign");
        }

    }

}
