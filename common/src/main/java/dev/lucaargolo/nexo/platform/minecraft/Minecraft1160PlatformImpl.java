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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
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
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable Minecraft1130Platform.BiomeColors biomeColors;
    private @Nullable BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable SpawnCategories spawnCategories;
    private @Nullable RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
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
    public @NotNull Minecraft1130Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft1130PlatformImpl.BiomeColorsImpl(this.nexo);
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
    public @NotNull SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new RenderLayersImpl(this.nexo);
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

    static class SoundsImpl extends Minecraft1150PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasAdditions() {
            return get("ambient.basalt_deltas.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasLoop() {
            return get("ambient.basalt_deltas.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasMood() {
            return get("ambient.basalt_deltas.mood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientCrimsonForestAdditions() {
            return get("ambient.crimson_forest.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientCrimsonForestLoop() {
            return get("ambient.crimson_forest.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientCrimsonForestMood() {
            return get("ambient.crimson_forest.mood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientNetherWastesAdditions() {
            return get("ambient.nether_wastes.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientNetherWastesLoop() {
            return get("ambient.nether_wastes.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientNetherWastesMood() {
            return get("ambient.nether_wastes.mood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyAdditions() {
            return get("ambient.soul_sand_valley.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyLoop() {
            return get("ambient.soul_sand_valley.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyMood() {
            return get("ambient.soul_sand_valley.mood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientWarpedForestAdditions() {
            return get("ambient.warped_forest.additions");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientWarpedForestLoop() {
            return get("ambient.warped_forest.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ambientWarpedForestMood() {
            return get("ambient.warped_forest.mood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAncientDebrisBreak() {
            return get("block.ancient_debris.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAncientDebrisFall() {
            return get("block.ancient_debris.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAncientDebrisHit() {
            return get("block.ancient_debris.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAncientDebrisPlace() {
            return get("block.ancient_debris.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAncientDebrisStep() {
            return get("block.ancient_debris.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBasaltBreak() {
            return get("block.basalt.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBasaltFall() {
            return get("block.basalt.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBasaltHit() {
            return get("block.basalt.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBasaltPlace() {
            return get("block.basalt.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBasaltStep() {
            return get("block.basalt.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBoneBlockBreak() {
            return get("block.bone_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBoneBlockFall() {
            return get("block.bone_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBoneBlockHit() {
            return get("block.bone_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBoneBlockPlace() {
            return get("block.bone_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBoneBlockStep() {
            return get("block.bone_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChainBreak() {
            return get("block.chain.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChainFall() {
            return get("block.chain.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChainHit() {
            return get("block.chain.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChainPlace() {
            return get("block.chain.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockChainStep() {
            return get("block.chain.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFungusBreak() {
            return get("block.fungus.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFungusFall() {
            return get("block.fungus.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFungusHit() {
            return get("block.fungus.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFungusPlace() {
            return get("block.fungus.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFungusStep() {
            return get("block.fungus.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneBreak() {
            return get("block.gilded_blackstone.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneFall() {
            return get("block.gilded_blackstone.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneHit() {
            return get("block.gilded_blackstone.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGildedBlackstonePlace() {
            return get("block.gilded_blackstone.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneStep() {
            return get("block.gilded_blackstone.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLodestoneBreak() {
            return get("block.lodestone.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLodestoneFall() {
            return get("block.lodestone.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLodestoneHit() {
            return get("block.lodestone.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLodestonePlace() {
            return get("block.lodestone.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLodestoneStep() {
            return get("block.lodestone.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherBricksBreak() {
            return get("block.nether_bricks.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherBricksFall() {
            return get("block.nether_bricks.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherBricksHit() {
            return get("block.nether_bricks.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherBricksPlace() {
            return get("block.nether_bricks.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherBricksStep() {
            return get("block.nether_bricks.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherGoldOreBreak() {
            return get("block.nether_gold_ore.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherGoldOreFall() {
            return get("block.nether_gold_ore.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherGoldOreHit() {
            return get("block.nether_gold_ore.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherGoldOrePlace() {
            return get("block.nether_gold_ore.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherGoldOreStep() {
            return get("block.nether_gold_ore.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherOreBreak() {
            return get("block.nether_ore.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherOreFall() {
            return get("block.nether_ore.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherOreHit() {
            return get("block.nether_ore.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherOrePlace() {
            return get("block.nether_ore.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherOreStep() {
            return get("block.nether_ore.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherSproutsBreak() {
            return get("block.nether_sprouts.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherSproutsFall() {
            return get("block.nether_sprouts.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherSproutsHit() {
            return get("block.nether_sprouts.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherSproutsPlace() {
            return get("block.nether_sprouts.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherSproutsStep() {
            return get("block.nether_sprouts.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetheriteBlockBreak() {
            return get("block.netherite_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetheriteBlockFall() {
            return get("block.netherite_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetheriteBlockHit() {
            return get("block.netherite_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetheriteBlockPlace() {
            return get("block.netherite_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetheriteBlockStep() {
            return get("block.netherite_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherrackBreak() {
            return get("block.netherrack.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherrackFall() {
            return get("block.netherrack.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherrackHit() {
            return get("block.netherrack.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherrackPlace() {
            return get("block.netherrack.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNetherrackStep() {
            return get("block.netherrack.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNyliumBreak() {
            return get("block.nylium.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNyliumFall() {
            return get("block.nylium.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNyliumHit() {
            return get("block.nylium.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNyliumPlace() {
            return get("block.nylium.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNyliumStep() {
            return get("block.nylium.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRespawnAnchorAmbient() {
            return get("block.respawn_anchor.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRespawnAnchorCharge() {
            return get("block.respawn_anchor.charge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRespawnAnchorDeplete() {
            return get("block.respawn_anchor.deplete");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRespawnAnchorSetSpawn() {
            return get("block.respawn_anchor.set_spawn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRootsBreak() {
            return get("block.roots.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRootsFall() {
            return get("block.roots.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRootsHit() {
            return get("block.roots.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRootsPlace() {
            return get("block.roots.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRootsStep() {
            return get("block.roots.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShroomlightBreak() {
            return get("block.shroomlight.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShroomlightFall() {
            return get("block.shroomlight.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShroomlightHit() {
            return get("block.shroomlight.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShroomlightPlace() {
            return get("block.shroomlight.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShroomlightStep() {
            return get("block.shroomlight.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSmithingTableUse() {
            return get("block.smithing_table.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSoulSandBreak() {
            return get("block.soul_sand.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSoulSandFall() {
            return get("block.soul_sand.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSoulSandHit() {
            return get("block.soul_sand.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSoulSandPlace() {
            return get("block.soul_sand.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSoulSandStep() {
            return get("block.soul_sand.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSoulSoilBreak() {
            return get("block.soul_soil.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSoulSoilFall() {
            return get("block.soul_soil.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSoulSoilHit() {
            return get("block.soul_soil.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSoulSoilPlace() {
            return get("block.soul_soil.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSoulSoilStep() {
            return get("block.soul_soil.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStemBreak() {
            return get("block.stem.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStemFall() {
            return get("block.stem.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStemHit() {
            return get("block.stem.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStemPlace() {
            return get("block.stem.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStemStep() {
            return get("block.stem.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVineStep() {
            return get("block.vine.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWartBlockBreak() {
            return get("block.wart_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWartBlockFall() {
            return get("block.wart_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWartBlockHit() {
            return get("block.wart_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWartBlockPlace() {
            return get("block.wart_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWartBlockStep() {
            return get("block.wart_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWeepingVinesBreak() {
            return get("block.weeping_vines.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWeepingVinesFall() {
            return get("block.weeping_vines.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWeepingVinesHit() {
            return get("block.weeping_vines.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWeepingVinesPlace() {
            return get("block.weeping_vines.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWeepingVinesStep() {
            return get("block.weeping_vines.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDonkeyEat() {
            return get("entity.donkey.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFoxTeleport() {
            return get("entity.fox.teleport");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHoglinAmbient() {
            return get("entity.hoglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHoglinAngry() {
            return get("entity.hoglin.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHoglinAttack() {
            return get("entity.hoglin.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHoglinConvertedToZombified() {
            return get("entity.hoglin.converted_to_zombified");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHoglinDeath() {
            return get("entity.hoglin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHoglinHurt() {
            return get("entity.hoglin.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHoglinRetreat() {
            return get("entity.hoglin.retreat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHoglinStep() {
            return get("entity.hoglin.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMuleAngry() {
            return get("entity.mule.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMuleEat() {
            return get("entity.mule.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateHoglin() {
            return get("entity.parrot.imitate.hoglin");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitatePiglin() {
            return get("entity.parrot.imitate.piglin");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateZoglin() {
            return get("entity.parrot.imitate.zoglin");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinAdmiringItem() {
            return get("entity.piglin.admiring_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinAmbient() {
            return get("entity.piglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinAngry() {
            return get("entity.piglin.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinCelebrate() {
            return get("entity.piglin.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinConvertedToZombified() {
            return get("entity.piglin.converted_to_zombified");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinDeath() {
            return get("entity.piglin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinHurt() {
            return get("entity.piglin.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinJealous() {
            return get("entity.piglin.jealous");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinRetreat() {
            return get("entity.piglin.retreat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPiglinStep() {
            return get("entity.piglin.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySnowGolemShear() {
            return get("entity.snow_golem.shear");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStriderAmbient() {
            return get("entity.strider.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStriderDeath() {
            return get("entity.strider.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStriderEat() {
            return get("entity.strider.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStriderHappy() {
            return get("entity.strider.happy");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStriderHurt() {
            return get("entity.strider.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStriderRetreat() {
            return get("entity.strider.retreat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStriderSaddle() {
            return get("entity.strider.saddle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStriderStep() {
            return get("entity.strider.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStriderStepLava() {
            return get("entity.strider.step_lava");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZoglinAmbient() {
            return get("entity.zoglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZoglinAngry() {
            return get("entity.zoglin.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZoglinAttack() {
            return get("entity.zoglin.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZoglinDeath() {
            return get("entity.zoglin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZoglinHurt() {
            return get("entity.zoglin.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityZoglinStep() {
            return get("entity.zoglin.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipNetherite() {
            return get("item.armor.equip_netherite");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemLodestoneCompassLock() {
            return get("item.lodestone_compass.lock");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicNetherBasaltDeltas() {
            return get("music.nether.basalt_deltas");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicNetherCrimsonForest() {
            return get("music.nether.crimson_forest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicNetherNetherWastes() {
            return get("music.nether.nether_wastes");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicNetherSoulSandValley() {
            return get("music.nether.soul_sand_valley");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicNetherWarpedForest() {
            return get("music.nether.warped_forest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscPigstep() {
            return get("music_disc.pigstep");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> particleSoulEscape() {
            return get("particle.soul_escape");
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

    static class LootsImpl extends Minecraft1150PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAncientDebris() {
            return get("blocks/ancient_debris");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBasalt() {
            return get("blocks/basalt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackstone() {
            return get("blocks/blackstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackstoneSlab() {
            return get("blocks/blackstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackstoneStairs() {
            return get("blocks/blackstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackstoneWall() {
            return get("blocks/blackstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChain() {
            return get("blocks/chain");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledNetherBricks() {
            return get("blocks/chiseled_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledPolishedBlackstone() {
            return get("blocks/chiseled_polished_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrackedNetherBricks() {
            return get("blocks/cracked_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrackedPolishedBlackstoneBricks() {
            return get("blocks/cracked_polished_blackstone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonButton() {
            return get("blocks/crimson_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonDoor() {
            return get("blocks/crimson_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonFence() {
            return get("blocks/crimson_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonFenceGate() {
            return get("blocks/crimson_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonFungus() {
            return get("blocks/crimson_fungus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonHyphae() {
            return get("blocks/crimson_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonNylium() {
            return get("blocks/crimson_nylium");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonPlanks() {
            return get("blocks/crimson_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonPressurePlate() {
            return get("blocks/crimson_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonRoots() {
            return get("blocks/crimson_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonSign() {
            return get("blocks/crimson_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonSlab() {
            return get("blocks/crimson_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonStairs() {
            return get("blocks/crimson_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonStem() {
            return get("blocks/crimson_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrimsonTrapdoor() {
            return get("blocks/crimson_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCryingObsidian() {
            return get("blocks/crying_obsidian");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGildedBlackstone() {
            return get("blocks/gilded_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLodestone() {
            return get("blocks/lodestone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksNetherGoldOre() {
            return get("blocks/nether_gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksNetherSprouts() {
            return get("blocks/nether_sprouts");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksNetheriteBlock() {
            return get("blocks/netherite_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBasalt() {
            return get("blocks/polished_basalt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstone() {
            return get("blocks/polished_blackstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickSlab() {
            return get("blocks/polished_blackstone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickStairs() {
            return get("blocks/polished_blackstone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickWall() {
            return get("blocks/polished_blackstone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBricks() {
            return get("blocks/polished_blackstone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneButton() {
            return get("blocks/polished_blackstone_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstonePressurePlate() {
            return get("blocks/polished_blackstone_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneSlab() {
            return get("blocks/polished_blackstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneStairs() {
            return get("blocks/polished_blackstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneWall() {
            return get("blocks/polished_blackstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedCrimsonFungus() {
            return get("blocks/potted_crimson_fungus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedCrimsonRoots() {
            return get("blocks/potted_crimson_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedWarpedFungus() {
            return get("blocks/potted_warped_fungus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedWarpedRoots() {
            return get("blocks/potted_warped_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksQuartzBricks() {
            return get("blocks/quartz_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRespawnAnchor() {
            return get("blocks/respawn_anchor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksShroomlight() {
            return get("blocks/shroomlight");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSoulCampfire() {
            return get("blocks/soul_campfire");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSoulFire() {
            return get("blocks/soul_fire");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSoulLantern() {
            return get("blocks/soul_lantern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSoulSoil() {
            return get("blocks/soul_soil");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSoulTorch() {
            return get("blocks/soul_torch");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedCrimsonHyphae() {
            return get("blocks/stripped_crimson_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedCrimsonStem() {
            return get("blocks/stripped_crimson_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedWarpedHyphae() {
            return get("blocks/stripped_warped_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedWarpedStem() {
            return get("blocks/stripped_warped_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTarget() {
            return get("blocks/target");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTwistingVines() {
            return get("blocks/twisting_vines");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTwistingVinesPlant() {
            return get("blocks/twisting_vines_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedButton() {
            return get("blocks/warped_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedDoor() {
            return get("blocks/warped_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedFence() {
            return get("blocks/warped_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedFenceGate() {
            return get("blocks/warped_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedFungus() {
            return get("blocks/warped_fungus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedHyphae() {
            return get("blocks/warped_hyphae");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedNylium() {
            return get("blocks/warped_nylium");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedPlanks() {
            return get("blocks/warped_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedPressurePlate() {
            return get("blocks/warped_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedRoots() {
            return get("blocks/warped_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedSign() {
            return get("blocks/warped_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedSlab() {
            return get("blocks/warped_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedStairs() {
            return get("blocks/warped_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedStem() {
            return get("blocks/warped_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedTrapdoor() {
            return get("blocks/warped_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWarpedWartBlock() {
            return get("blocks/warped_wart_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeepingVines() {
            return get("blocks/weeping_vines");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeepingVinesPlant() {
            return get("blocks/weeping_vines_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsBastionBridge() {
            return get("chests/bastion_bridge");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsBastionHoglinStable() {
            return get("chests/bastion_hoglin_stable");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsBastionOther() {
            return get("chests/bastion_other");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsBastionTreasure() {
            return get("chests/bastion_treasure");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsRuinedPortal() {
            return get("chests/ruined_portal");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesHoglin() {
            return get("entities/hoglin");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesPiglin() {
            return get("entities/piglin");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesStrider() {
            return get("entities/strider");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesZoglin() {
            return get("entities/zoglin");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayPiglinBartering() {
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

    static class PropertiesImpl extends Minecraft1150PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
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

    static class ImagesImpl extends Minecraft1150PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockAncientDebrisSide() {
            return get("textures/block/ancient_debris_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockAncientDebrisTop() {
            return get("textures/block/ancient_debris_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBasaltSide() {
            return get("textures/block/basalt_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockBasaltTop() {
            return get("textures/block/basalt_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackstone() {
            return get("textures/block/blackstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackstoneTop() {
            return get("textures/block/blackstone_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockChain() {
            return get("textures/block/chain.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledNetherBricks() {
            return get("textures/block/chiseled_nether_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledPolishedBlackstone() {
            return get("textures/block/chiseled_polished_blackstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrackedNetherBricks() {
            return get("textures/block/cracked_nether_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrackedPolishedBlackstoneBricks() {
            return get("textures/block/cracked_polished_blackstone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonDoorBottom() {
            return get("textures/block/crimson_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonDoorTop() {
            return get("textures/block/crimson_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonFungus() {
            return get("textures/block/crimson_fungus.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonNylium() {
            return get("textures/block/crimson_nylium.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonNyliumSide() {
            return get("textures/block/crimson_nylium_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonPlanks() {
            return get("textures/block/crimson_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonRoots() {
            return get("textures/block/crimson_roots.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonRootsPot() {
            return get("textures/block/crimson_roots_pot.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonStem() {
            return get("textures/block/crimson_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonStemTop() {
            return get("textures/block/crimson_stem_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrimsonTrapdoor() {
            return get("textures/block/crimson_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockCryingObsidian() {
            return get("textures/block/crying_obsidian.png");
        }

        @Override
        public @Nullable Resource<Image> blockGildedBlackstone() {
            return get("textures/block/gilded_blackstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockJigsawLock() {
            return get("textures/block/jigsaw_lock.png");
        }

        @Override
        public @Nullable Resource<Image> blockLodestoneSide() {
            return get("textures/block/lodestone_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockLodestoneTop() {
            return get("textures/block/lodestone_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetherGoldOre() {
            return get("textures/block/nether_gold_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetherSprouts() {
            return get("textures/block/nether_sprouts.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetheriteBlock() {
            return get("textures/block/netherite_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockPolishedBasaltSide() {
            return get("textures/block/polished_basalt_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockPolishedBasaltTop() {
            return get("textures/block/polished_basalt_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPolishedBlackstone() {
            return get("textures/block/polished_blackstone.png");
        }

        @Override
        public @Nullable Resource<Image> blockPolishedBlackstoneBricks() {
            return get("textures/block/polished_blackstone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockQuartzBricks() {
            return get("textures/block/quartz_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockRespawnAnchorBottom() {
            return get("textures/block/respawn_anchor_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockRespawnAnchorSide0() {
            return get("textures/block/respawn_anchor_side0.png");
        }

        @Override
        public @Nullable Resource<Image> blockRespawnAnchorSide1() {
            return get("textures/block/respawn_anchor_side1.png");
        }

        @Override
        public @Nullable Resource<Image> blockRespawnAnchorSide2() {
            return get("textures/block/respawn_anchor_side2.png");
        }

        @Override
        public @Nullable Resource<Image> blockRespawnAnchorSide3() {
            return get("textures/block/respawn_anchor_side3.png");
        }

        @Override
        public @Nullable Resource<Image> blockRespawnAnchorSide4() {
            return get("textures/block/respawn_anchor_side4.png");
        }

        @Override
        public @Nullable Resource<Image> blockRespawnAnchorTop() {
            return get("textures/block/respawn_anchor_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockRespawnAnchorTopOff() {
            return get("textures/block/respawn_anchor_top_off.png");
        }

        @Override
        public @Nullable Resource<Image> blockShroomlight() {
            return get("textures/block/shroomlight.png");
        }

        @Override
        public @Nullable Resource<Image> blockSoulCampfireFire() {
            return get("textures/block/soul_campfire_fire.png");
        }

        @Override
        public @Nullable Resource<Image> blockSoulCampfireLogLit() {
            return get("textures/block/soul_campfire_log_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockSoulFire0() {
            return get("textures/block/soul_fire_0.png");
        }

        @Override
        public @Nullable Resource<Image> blockSoulFire1() {
            return get("textures/block/soul_fire_1.png");
        }

        @Override
        public @Nullable Resource<Image> blockSoulLantern() {
            return get("textures/block/soul_lantern.png");
        }

        @Override
        public @Nullable Resource<Image> blockSoulSoil() {
            return get("textures/block/soul_soil.png");
        }

        @Override
        public @Nullable Resource<Image> blockSoulTorch() {
            return get("textures/block/soul_torch.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedCrimsonStem() {
            return get("textures/block/stripped_crimson_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedCrimsonStemTop() {
            return get("textures/block/stripped_crimson_stem_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedWarpedStem() {
            return get("textures/block/stripped_warped_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedWarpedStemTop() {
            return get("textures/block/stripped_warped_stem_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockTargetSide() {
            return get("textures/block/target_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockTargetTop() {
            return get("textures/block/target_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockTwistingVines() {
            return get("textures/block/twisting_vines.png");
        }

        @Override
        public @Nullable Resource<Image> blockTwistingVinesPlant() {
            return get("textures/block/twisting_vines_plant.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedDoorBottom() {
            return get("textures/block/warped_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedDoorTop() {
            return get("textures/block/warped_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedFungus() {
            return get("textures/block/warped_fungus.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedNylium() {
            return get("textures/block/warped_nylium.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedNyliumSide() {
            return get("textures/block/warped_nylium_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedPlanks() {
            return get("textures/block/warped_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedRoots() {
            return get("textures/block/warped_roots.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedRootsPot() {
            return get("textures/block/warped_roots_pot.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedStem() {
            return get("textures/block/warped_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedStemTop() {
            return get("textures/block/warped_stem_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedTrapdoor() {
            return get("textures/block/warped_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockWarpedWartBlock() {
            return get("textures/block/warped_wart_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeepingVines() {
            return get("textures/block/weeping_vines.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeepingVinesPlant() {
            return get("textures/block/weeping_vines_plant.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerPiglin() {
            return get("textures/entity/banner/piglin.png");
        }

        @Override
        public @Nullable Resource<Image> entityHoglinHoglin() {
            return get("textures/entity/hoglin/hoglin.png");
        }

        @Override
        public @Nullable Resource<Image> entityHoglinZoglin() {
            return get("textures/entity/hoglin/zoglin.png");
        }

        @Override
        public @Nullable Resource<Image> entityPiglinPiglin() {
            return get("textures/entity/piglin/piglin.png");
        }

        @Override
        public @Nullable Resource<Image> entityPiglinZombifiedPiglin() {
            return get("textures/entity/piglin/zombified_piglin.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldPiglin() {
            return get("textures/entity/shield/piglin.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsCrimson() {
            return get("textures/entity/signs/crimson.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsWarped() {
            return get("textures/entity/signs/warped.png");
        }

        @Override
        public @Nullable Resource<Image> entityStriderStrider() {
            return get("textures/entity/strider/strider.png");
        }

        @Override
        public @Nullable Resource<Image> entityStriderStriderCold() {
            return get("textures/entity/strider/strider_cold.png");
        }

        @Override
        public @Nullable Resource<Image> entityStriderStriderSaddle() {
            return get("textures/entity/strider/strider_saddle.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerGamemodeSwitcher() {
            return get("textures/gui/container/gamemode_switcher.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerSmithing() {
            return get("textures/gui/container/smithing.png");
        }

        @Override
        public @Nullable Resource<Image> guiTitleMojangstudios() {
            return get("textures/gui/title/mojangstudios.png");
        }

        @Override
        public @Nullable Resource<Image> itemChain() {
            return get("textures/item/chain.png");
        }

        @Override
        public @Nullable Resource<Image> itemCrimsonDoor() {
            return get("textures/item/crimson_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemCrimsonSign() {
            return get("textures/item/crimson_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscPigstep() {
            return get("textures/item/music_disc_pigstep.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetherSprouts() {
            return get("textures/item/nether_sprouts.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteAxe() {
            return get("textures/item/netherite_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteBoots() {
            return get("textures/item/netherite_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteChestplate() {
            return get("textures/item/netherite_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteHelmet() {
            return get("textures/item/netherite_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteHoe() {
            return get("textures/item/netherite_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteIngot() {
            return get("textures/item/netherite_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteLeggings() {
            return get("textures/item/netherite_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheritePickaxe() {
            return get("textures/item/netherite_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteScrap() {
            return get("textures/item/netherite_scrap.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteShovel() {
            return get("textures/item/netherite_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemNetheriteSword() {
            return get("textures/item/netherite_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemPiglinBannerPattern() {
            return get("textures/item/piglin_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> itemSoulCampfire() {
            return get("textures/item/soul_campfire.png");
        }

        @Override
        public @Nullable Resource<Image> itemSoulLantern() {
            return get("textures/item/soul_lantern.png");
        }

        @Override
        public @Nullable Resource<Image> itemWarpedDoor() {
            return get("textures/item/warped_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemWarpedFungusOnAStick() {
            return get("textures/item/warped_fungus_on_a_stick.png");
        }

        @Override
        public @Nullable Resource<Image> itemWarpedSign() {
            return get("textures/item/warped_sign.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorNetheriteLayer1() {
            return get("textures/models/armor/netherite_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorNetheriteLayer2() {
            return get("textures/models/armor/netherite_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorPiglinLeatherLayer1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> modelsArmorPiglinLeatherLayer1Overlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleSoul0() {
            return get("textures/particle/soul_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoul1() {
            return get("textures/particle/soul_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoul10() {
            return get("textures/particle/soul_10.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoul2() {
            return get("textures/particle/soul_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoul3() {
            return get("textures/particle/soul_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoul4() {
            return get("textures/particle/soul_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoul5() {
            return get("textures/particle/soul_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoul6() {
            return get("textures/particle/soul_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoul7() {
            return get("textures/particle/soul_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoul8() {
            return get("textures/particle/soul_8.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoul9() {
            return get("textures/particle/soul_9.png");
        }

        @Override
        public @Nullable Resource<Image> particleSoulFireFlame() {
            return get("textures/particle/soul_fire_flame.png");
        }

    }

    static class ModelsImpl extends Minecraft1150PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaLogHorizontal() {
            return get("models/block/acacia_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockAncientDebris() {
            return get("models/block/ancient_debris.json");
        }

        @Override
        public @Nullable Resource<Model> blockAndesiteWallSideTall() {
            return get("models/block/andesite_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockBasalt() {
            return get("models/block/basalt.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchLogHorizontal() {
            return get("models/block/birch_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackstone() {
            return get("models/block/blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackstoneSlab() {
            return get("models/block/blackstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackstoneSlabTop() {
            return get("models/block/blackstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackstoneStairs() {
            return get("models/block/blackstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackstoneStairsInner() {
            return get("models/block/blackstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackstoneStairsOuter() {
            return get("models/block/blackstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackstoneWallInventory() {
            return get("models/block/blackstone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackstoneWallPost() {
            return get("models/block/blackstone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackstoneWallSide() {
            return get("models/block/blackstone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackstoneWallSideTall() {
            return get("models/block/blackstone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrickWallSideTall() {
            return get("models/block/brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockChain() {
            return get("models/block/chain.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledNetherBricks() {
            return get("models/block/chiseled_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledPolishedBlackstone() {
            return get("models/block/chiseled_polished_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobblestoneWallSideTall() {
            return get("models/block/cobblestone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrackedNetherBricks() {
            return get("models/block/cracked_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrackedPolishedBlackstoneBricks() {
            return get("models/block/cracked_polished_blackstone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonButton() {
            return get("models/block/crimson_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonButtonInventory() {
            return get("models/block/crimson_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonButtonPressed() {
            return get("models/block/crimson_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonFenceGate() {
            return get("models/block/crimson_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonFenceGateOpen() {
            return get("models/block/crimson_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonFenceGateWall() {
            return get("models/block/crimson_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonFenceGateWallOpen() {
            return get("models/block/crimson_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonFenceInventory() {
            return get("models/block/crimson_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonFencePost() {
            return get("models/block/crimson_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonFenceSide() {
            return get("models/block/crimson_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonFungus() {
            return get("models/block/crimson_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonHyphae() {
            return get("models/block/crimson_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonNylium() {
            return get("models/block/crimson_nylium.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonPlanks() {
            return get("models/block/crimson_planks.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonPressurePlate() {
            return get("models/block/crimson_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonPressurePlateDown() {
            return get("models/block/crimson_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonRoots() {
            return get("models/block/crimson_roots.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonSign() {
            return get("models/block/crimson_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonSlab() {
            return get("models/block/crimson_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonSlabTop() {
            return get("models/block/crimson_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonStairs() {
            return get("models/block/crimson_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonStairsInner() {
            return get("models/block/crimson_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonStairsOuter() {
            return get("models/block/crimson_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonStem() {
            return get("models/block/crimson_stem.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonTrapdoorBottom() {
            return get("models/block/crimson_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonTrapdoorOpen() {
            return get("models/block/crimson_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonTrapdoorTop() {
            return get("models/block/crimson_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCryingObsidian() {
            return get("models/block/crying_obsidian.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeColumnHorizontal() {
            return get("models/block/cube_column_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakLogHorizontal() {
            return get("models/block/dark_oak_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockDioriteWallSideTall() {
            return get("models/block/diorite_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndStoneBrickWallSideTall() {
            return get("models/block/end_stone_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockGildedBlackstone() {
            return get("models/block/gilded_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockGraniteWallSideTall() {
            return get("models/block/granite_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockHayBlockHorizontal() {
            return get("models/block/hay_block_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleLogHorizontal() {
            return get("models/block/jungle_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockLanternHanging() {
            return get("models/block/lantern_hanging.json");
        }

        @Override
        public @Nullable Resource<Model> blockLodestone() {
            return get("models/block/lodestone.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyCobblestoneWallSideTall() {
            return get("models/block/mossy_cobblestone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyStoneBrickWallSideTall() {
            return get("models/block/mossy_stone_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherBrickWallSideTall() {
            return get("models/block/nether_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherGoldOre() {
            return get("models/block/nether_gold_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherSprouts() {
            return get("models/block/nether_sprouts.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetheriteBlock() {
            return get("models/block/netherite_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakLogHorizontal() {
            return get("models/block/oak_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBasalt() {
            return get("models/block/polished_basalt.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstone() {
            return get("models/block/polished_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneBrickSlab() {
            return get("models/block/polished_blackstone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneBrickSlabTop() {
            return get("models/block/polished_blackstone_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneBrickStairs() {
            return get("models/block/polished_blackstone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneBrickStairsInner() {
            return get("models/block/polished_blackstone_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneBrickStairsOuter() {
            return get("models/block/polished_blackstone_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneBrickWallInventory() {
            return get("models/block/polished_blackstone_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneBrickWallPost() {
            return get("models/block/polished_blackstone_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneBrickWallSide() {
            return get("models/block/polished_blackstone_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneBrickWallSideTall() {
            return get("models/block/polished_blackstone_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneBricks() {
            return get("models/block/polished_blackstone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneButton() {
            return get("models/block/polished_blackstone_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneButtonInventory() {
            return get("models/block/polished_blackstone_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneButtonPressed() {
            return get("models/block/polished_blackstone_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstonePressurePlate() {
            return get("models/block/polished_blackstone_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstonePressurePlateDown() {
            return get("models/block/polished_blackstone_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneSlab() {
            return get("models/block/polished_blackstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneSlabTop() {
            return get("models/block/polished_blackstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneStairs() {
            return get("models/block/polished_blackstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneStairsInner() {
            return get("models/block/polished_blackstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneStairsOuter() {
            return get("models/block/polished_blackstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneWallInventory() {
            return get("models/block/polished_blackstone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneWallPost() {
            return get("models/block/polished_blackstone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneWallSide() {
            return get("models/block/polished_blackstone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedBlackstoneWallSideTall() {
            return get("models/block/polished_blackstone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedCrimsonFungus() {
            return get("models/block/potted_crimson_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedCrimsonRoots() {
            return get("models/block/potted_crimson_roots.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedWarpedFungus() {
            return get("models/block/potted_warped_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedWarpedRoots() {
            return get("models/block/potted_warped_roots.json");
        }

        @Override
        public @Nullable Resource<Model> blockPrismarineWallSideTall() {
            return get("models/block/prismarine_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpurPillarHorizontal() {
            return get("models/block/purpur_pillar_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockQuartzBricks() {
            return get("models/block/quartz_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockQuartzPillarHorizontal() {
            return get("models/block/quartz_pillar_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrickWallSideTall() {
            return get("models/block/red_nether_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedSandstoneWallSideTall() {
            return get("models/block/red_sandstone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockRespawnAnchor0() {
            return get("models/block/respawn_anchor_0.json");
        }

        @Override
        public @Nullable Resource<Model> blockRespawnAnchor1() {
            return get("models/block/respawn_anchor_1.json");
        }

        @Override
        public @Nullable Resource<Model> blockRespawnAnchor2() {
            return get("models/block/respawn_anchor_2.json");
        }

        @Override
        public @Nullable Resource<Model> blockRespawnAnchor3() {
            return get("models/block/respawn_anchor_3.json");
        }

        @Override
        public @Nullable Resource<Model> blockRespawnAnchor4() {
            return get("models/block/respawn_anchor_4.json");
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneWallSideTall() {
            return get("models/block/sandstone_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockShroomlight() {
            return get("models/block/shroomlight.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulCampfire() {
            return get("models/block/soul_campfire.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulFireFloor0() {
            return get("models/block/soul_fire_floor0.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulFireFloor1() {
            return get("models/block/soul_fire_floor1.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulFireSide0() {
            return get("models/block/soul_fire_side0.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulFireSide1() {
            return get("models/block/soul_fire_side1.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulFireSideAlt0() {
            return get("models/block/soul_fire_side_alt0.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulFireSideAlt1() {
            return get("models/block/soul_fire_side_alt1.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulLantern() {
            return get("models/block/soul_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulLanternHanging() {
            return get("models/block/soul_lantern_hanging.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulSoil() {
            return get("models/block/soul_soil.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulTorch() {
            return get("models/block/soul_torch.json");
        }

        @Override
        public @Nullable Resource<Model> blockSoulWallTorch() {
            return get("models/block/soul_wall_torch.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceLogHorizontal() {
            return get("models/block/spruce_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockStoneBrickWallSideTall() {
            return get("models/block/stone_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedAcaciaLogHorizontal() {
            return get("models/block/stripped_acacia_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedBirchLogHorizontal() {
            return get("models/block/stripped_birch_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedCrimsonHyphae() {
            return get("models/block/stripped_crimson_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedCrimsonStem() {
            return get("models/block/stripped_crimson_stem.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedDarkOakLogHorizontal() {
            return get("models/block/stripped_dark_oak_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedJungleLogHorizontal() {
            return get("models/block/stripped_jungle_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedOakLogHorizontal() {
            return get("models/block/stripped_oak_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedSpruceLogHorizontal() {
            return get("models/block/stripped_spruce_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedWarpedHyphae() {
            return get("models/block/stripped_warped_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedWarpedStem() {
            return get("models/block/stripped_warped_stem.json");
        }

        @Override
        public @Nullable Resource<Model> blockTarget() {
            return get("models/block/target.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateAnvil() {
            return get("models/block/template_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCampfire() {
            return get("models/block/template_campfire.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateChorusFlower() {
            return get("models/block/template_chorus_flower.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCommandBlock() {
            return get("models/block/template_command_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateDaylightDetector() {
            return get("models/block/template_daylight_detector.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFireFloor() {
            return get("models/block/template_fire_floor.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFireSide() {
            return get("models/block/template_fire_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFireSideAlt() {
            return get("models/block/template_fire_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFireUp() {
            return get("models/block/template_fire_up.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFireUpAlt() {
            return get("models/block/template_fire_up_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFourTurtleEggs() {
            return get("models/block/template_four_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateHangingLantern() {
            return get("models/block/template_hanging_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateLantern() {
            return get("models/block/template_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateSeagrass() {
            return get("models/block/template_seagrass.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateSingleFace() {
            return get("models/block/template_single_face.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateThreeTurtleEggs() {
            return get("models/block/template_three_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateTorchWall() {
            return get("models/block/template_torch_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateTurtleEgg() {
            return get("models/block/template_turtle_egg.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateTwoTurtleEggs() {
            return get("models/block/template_two_turtle_eggs.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateWallSideTall() {
            return get("models/block/template_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockTintedFlowerPotCross() {
            return get("models/block/tinted_flower_pot_cross.json");
        }

        @Override
        public @Nullable Resource<Model> blockTwistingVines() {
            return get("models/block/twisting_vines.json");
        }

        @Override
        public @Nullable Resource<Model> blockTwistingVinesPlant() {
            return get("models/block/twisting_vines_plant.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedButton() {
            return get("models/block/warped_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedButtonInventory() {
            return get("models/block/warped_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedButtonPressed() {
            return get("models/block/warped_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorBottomHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorTopHinge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWarpedFenceGate() {
            return get("models/block/warped_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedFenceGateOpen() {
            return get("models/block/warped_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedFenceGateWall() {
            return get("models/block/warped_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedFenceGateWallOpen() {
            return get("models/block/warped_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedFenceInventory() {
            return get("models/block/warped_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedFencePost() {
            return get("models/block/warped_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedFenceSide() {
            return get("models/block/warped_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedFungus() {
            return get("models/block/warped_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedHyphae() {
            return get("models/block/warped_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedNylium() {
            return get("models/block/warped_nylium.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedPlanks() {
            return get("models/block/warped_planks.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedPressurePlate() {
            return get("models/block/warped_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedPressurePlateDown() {
            return get("models/block/warped_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedRoots() {
            return get("models/block/warped_roots.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedSign() {
            return get("models/block/warped_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedSlab() {
            return get("models/block/warped_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedSlabTop() {
            return get("models/block/warped_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedStairs() {
            return get("models/block/warped_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedStairsInner() {
            return get("models/block/warped_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedStairsOuter() {
            return get("models/block/warped_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedStem() {
            return get("models/block/warped_stem.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedTrapdoorBottom() {
            return get("models/block/warped_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedTrapdoorOpen() {
            return get("models/block/warped_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedTrapdoorTop() {
            return get("models/block/warped_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedWartBlock() {
            return get("models/block/warped_wart_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeepingVines() {
            return get("models/block/weeping_vines.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeepingVinesPlant() {
            return get("models/block/weeping_vines_plant.json");
        }

        @Override
        public @Nullable Resource<Model> itemAncientDebris() {
            return get("models/item/ancient_debris.json");
        }

        @Override
        public @Nullable Resource<Model> itemBasalt() {
            return get("models/item/basalt.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackstone() {
            return get("models/item/blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackstoneSlab() {
            return get("models/item/blackstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackstoneStairs() {
            return get("models/item/blackstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackstoneWall() {
            return get("models/item/blackstone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemChain() {
            return get("models/item/chain.json");
        }

        @Override
        public @Nullable Resource<Model> itemChiseledNetherBricks() {
            return get("models/item/chiseled_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemChiseledPolishedBlackstone() {
            return get("models/item/chiseled_polished_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrackedNetherBricks() {
            return get("models/item/cracked_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrackedPolishedBlackstoneBricks() {
            return get("models/item/cracked_polished_blackstone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonButton() {
            return get("models/item/crimson_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonDoor() {
            return get("models/item/crimson_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonFence() {
            return get("models/item/crimson_fence.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonFenceGate() {
            return get("models/item/crimson_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonFungus() {
            return get("models/item/crimson_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonHyphae() {
            return get("models/item/crimson_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonNylium() {
            return get("models/item/crimson_nylium.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonPlanks() {
            return get("models/item/crimson_planks.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonPressurePlate() {
            return get("models/item/crimson_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonRoots() {
            return get("models/item/crimson_roots.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonSign() {
            return get("models/item/crimson_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonSlab() {
            return get("models/item/crimson_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonStairs() {
            return get("models/item/crimson_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonStem() {
            return get("models/item/crimson_stem.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrimsonTrapdoor() {
            return get("models/item/crimson_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemCryingObsidian() {
            return get("models/item/crying_obsidian.json");
        }

        @Override
        public @Nullable Resource<Model> itemGildedBlackstone() {
            return get("models/item/gilded_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemHoglinSpawnEgg() {
            return get("models/item/hoglin_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemLodestone() {
            return get("models/item/lodestone.json");
        }

        @Override
        public @Nullable Resource<Model> itemMusicDiscPigstep() {
            return get("models/item/music_disc_pigstep.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetherGoldOre() {
            return get("models/item/nether_gold_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetherSprouts() {
            return get("models/item/nether_sprouts.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteAxe() {
            return get("models/item/netherite_axe.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBlock() {
            return get("models/item/netherite_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteBoots() {
            return get("models/item/netherite_boots.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteChestplate() {
            return get("models/item/netherite_chestplate.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHelmet() {
            return get("models/item/netherite_helmet.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteHoe() {
            return get("models/item/netherite_hoe.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteIngot() {
            return get("models/item/netherite_ingot.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteLeggings() {
            return get("models/item/netherite_leggings.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheritePickaxe() {
            return get("models/item/netherite_pickaxe.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteScrap() {
            return get("models/item/netherite_scrap.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteShovel() {
            return get("models/item/netherite_shovel.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetheriteSword() {
            return get("models/item/netherite_sword.json");
        }

        @Override
        public @Nullable Resource<Model> itemPiglinBannerPattern() {
            return get("models/item/piglin_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> itemPiglinSpawnEgg() {
            return get("models/item/piglin_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBasalt() {
            return get("models/item/polished_basalt.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBlackstone() {
            return get("models/item/polished_blackstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBlackstoneBrickSlab() {
            return get("models/item/polished_blackstone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBlackstoneBrickStairs() {
            return get("models/item/polished_blackstone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBlackstoneBrickWall() {
            return get("models/item/polished_blackstone_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBlackstoneBricks() {
            return get("models/item/polished_blackstone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBlackstoneButton() {
            return get("models/item/polished_blackstone_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBlackstonePressurePlate() {
            return get("models/item/polished_blackstone_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBlackstoneSlab() {
            return get("models/item/polished_blackstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBlackstoneStairs() {
            return get("models/item/polished_blackstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedBlackstoneWall() {
            return get("models/item/polished_blackstone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemQuartzBricks() {
            return get("models/item/quartz_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemRespawnAnchor() {
            return get("models/item/respawn_anchor.json");
        }

        @Override
        public @Nullable Resource<Model> itemShroomlight() {
            return get("models/item/shroomlight.json");
        }

        @Override
        public @Nullable Resource<Model> itemSoulCampfire() {
            return get("models/item/soul_campfire.json");
        }

        @Override
        public @Nullable Resource<Model> itemSoulLantern() {
            return get("models/item/soul_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> itemSoulSoil() {
            return get("models/item/soul_soil.json");
        }

        @Override
        public @Nullable Resource<Model> itemSoulTorch() {
            return get("models/item/soul_torch.json");
        }

        @Override
        public @Nullable Resource<Model> itemStriderSpawnEgg() {
            return get("models/item/strider_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedCrimsonHyphae() {
            return get("models/item/stripped_crimson_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedCrimsonStem() {
            return get("models/item/stripped_crimson_stem.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedWarpedHyphae() {
            return get("models/item/stripped_warped_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedWarpedStem() {
            return get("models/item/stripped_warped_stem.json");
        }

        @Override
        public @Nullable Resource<Model> itemTarget() {
            return get("models/item/target.json");
        }

        @Override
        public @Nullable Resource<Model> itemTwistingVines() {
            return get("models/item/twisting_vines.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedButton() {
            return get("models/item/warped_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedDoor() {
            return get("models/item/warped_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedFence() {
            return get("models/item/warped_fence.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedFenceGate() {
            return get("models/item/warped_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedFungus() {
            return get("models/item/warped_fungus.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedFungusOnAStick() {
            return get("models/item/warped_fungus_on_a_stick.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedHyphae() {
            return get("models/item/warped_hyphae.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedNylium() {
            return get("models/item/warped_nylium.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedPlanks() {
            return get("models/item/warped_planks.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedPressurePlate() {
            return get("models/item/warped_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedRoots() {
            return get("models/item/warped_roots.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedSign() {
            return get("models/item/warped_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedSlab() {
            return get("models/item/warped_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedStairs() {
            return get("models/item/warped_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedStem() {
            return get("models/item/warped_stem.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedTrapdoor() {
            return get("models/item/warped_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemWarpedWartBlock() {
            return get("models/item/warped_wart_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeepingVines() {
            return get("models/item/weeping_vines.json");
        }

        @Override
        public @Nullable Resource<Model> itemZoglinSpawnEgg() {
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

    static class ColorsImpl extends Minecraft1144PlatformImpl.ColorsImpl implements Colors {

        @Override
        public @Nullable Color crimsonHyphaeMap() {
            return MinecraftColors.resolve("crimson_hyphae_map");
        }

        @Override
        public @Nullable Color crimsonNyliumMap() {
            return MinecraftColors.resolve("crimson_nylium_map");
        }

        @Override
        public @Nullable Color crimsonStemMap() {
            return MinecraftColors.resolve("crimson_stem_map");
        }

        @Override
        public @Nullable Color warpedHyphaeMap() {
            return MinecraftColors.resolve("warped_hyphae_map");
        }

        @Override
        public @Nullable Color warpedNyliumMap() {
            return MinecraftColors.resolve("warped_nylium_map");
        }

        @Override
        public @Nullable Color warpedStemMap() {
            return MinecraftColors.resolve("warped_stem_map");
        }

        @Override
        public @Nullable Color warpedWartBlockMap() {
            return MinecraftColors.resolve("warped_wart_block_map");
        }

    }

}
