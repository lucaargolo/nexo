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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1202Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1203Platform;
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

public final class Minecraft1203PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1203Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1200Platform.Biomes biomes;
    private @Nullable Minecraft1202Platform.Decorations decorations;
    private @Nullable Minecraft1200Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1202Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Minecraft1202Platform.BlockTags blockTags;
    private @Nullable Minecraft1200Platform.ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft1200Platform.BiomeTags biomeTags;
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

    public Minecraft1203PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.20.3";
    }

    @Override
    public int dataVersion() {
        return 3698;
    }

    @Override
    public int assetVersion() {
        return 22;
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
    public @NotNull Minecraft1200Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1200PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1202Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1202PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1200Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1200PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1202Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1202PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft1202Platform.BlockTags blockTags() {
        if (this.blockTags == null) {
            this.blockTags = new Minecraft1202PlatformImpl.BlockTagsImpl();
        }
        return this.blockTags;
    }

    @Override
    public @NotNull Minecraft1200Platform.ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new Minecraft1200PlatformImpl.ItemTagsImpl();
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
    public @NotNull Minecraft1200Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft1200PlatformImpl.BiomeTagsImpl();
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
        result.put(Feature.Type.BLOCK, buildMap(1058, Minecraft1203PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1312, Minecraft1203PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(126, Minecraft1203PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1539, Minecraft1203PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(98, Minecraft1203PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1159, Minecraft1203PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(232, Minecraft1202PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(33, Minecraft1200PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(82, Minecraft1203PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1733, Minecraft1203PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyBlocksMap(map);
        removeAll(map, "grass");
        putSame(map,
                "chiseled_copper", "chiseled_tuff", "chiseled_tuff_bricks", "copper_bulb", "copper_door", "copper_grate", "copper_trapdoor", "crafter",
                "exposed_chiseled_copper", "exposed_copper_bulb", "exposed_copper_door", "exposed_copper_grate", "exposed_copper_trapdoor", "oxidized_chiseled_copper", "oxidized_copper_bulb", "oxidized_copper_door",
                "oxidized_copper_grate", "oxidized_copper_trapdoor", "polished_tuff", "polished_tuff_slab", "polished_tuff_stairs", "polished_tuff_wall", "short_grass", "trial_spawner",
                "tuff_brick_slab", "tuff_brick_stairs", "tuff_brick_wall", "tuff_bricks", "tuff_slab", "tuff_stairs", "tuff_wall", "waxed_chiseled_copper",
                "waxed_copper_bulb", "waxed_copper_door", "waxed_copper_grate", "waxed_copper_trapdoor", "waxed_exposed_chiseled_copper", "waxed_exposed_copper_bulb", "waxed_exposed_copper_door", "waxed_exposed_copper_grate",
                "waxed_exposed_copper_trapdoor", "waxed_oxidized_chiseled_copper", "waxed_oxidized_copper_bulb", "waxed_oxidized_copper_door", "waxed_oxidized_copper_grate", "waxed_oxidized_copper_trapdoor", "waxed_weathered_chiseled_copper", "waxed_weathered_copper_bulb",
                "waxed_weathered_copper_door", "waxed_weathered_copper_grate", "waxed_weathered_copper_trapdoor", "weathered_chiseled_copper", "weathered_copper_bulb", "weathered_copper_door", "weathered_copper_grate", "weathered_copper_trapdoor"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyItemsMap(map);
        removeAll(map, "grass");
        putSame(map,
                "breeze_spawn_egg", "chiseled_copper", "chiseled_tuff", "chiseled_tuff_bricks", "copper_bulb", "copper_door", "copper_grate", "copper_trapdoor",
                "crafter", "exposed_chiseled_copper", "exposed_copper_bulb", "exposed_copper_door", "exposed_copper_grate", "exposed_copper_trapdoor", "oxidized_chiseled_copper", "oxidized_copper_bulb",
                "oxidized_copper_door", "oxidized_copper_grate", "oxidized_copper_trapdoor", "polished_tuff", "polished_tuff_slab", "polished_tuff_stairs", "polished_tuff_wall", "short_grass",
                "trial_key", "trial_spawner", "tuff_brick_slab", "tuff_brick_stairs", "tuff_brick_wall", "tuff_bricks", "tuff_slab", "tuff_stairs",
                "tuff_wall", "waxed_chiseled_copper", "waxed_copper_bulb", "waxed_copper_door", "waxed_copper_grate", "waxed_copper_trapdoor", "waxed_exposed_chiseled_copper", "waxed_exposed_copper_bulb",
                "waxed_exposed_copper_door", "waxed_exposed_copper_grate", "waxed_exposed_copper_trapdoor", "waxed_oxidized_chiseled_copper", "waxed_oxidized_copper_bulb", "waxed_oxidized_copper_door", "waxed_oxidized_copper_grate", "waxed_oxidized_copper_trapdoor",
                "waxed_weathered_chiseled_copper", "waxed_weathered_copper_bulb", "waxed_weathered_copper_door", "waxed_weathered_copper_grate", "waxed_weathered_copper_trapdoor", "weathered_chiseled_copper", "weathered_copper_bulb", "weathered_copper_door",
                "weathered_copper_grate", "weathered_copper_trapdoor"
        );
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyEntitiesMap(map);
        putSame(map, "breeze", "wind_charge");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1202PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.copper_bulb.break", "block.copper_bulb.fall", "block.copper_bulb.hit", "block.copper_bulb.place", "block.copper_bulb.step", "block.copper_bulb.turn_off", "block.copper_bulb.turn_on", "block.copper_door.close",
                "block.copper_door.open", "block.copper_grate.break", "block.copper_grate.fall", "block.copper_grate.hit", "block.copper_grate.place", "block.copper_grate.step", "block.copper_trapdoor.close", "block.copper_trapdoor.open",
                "block.crafter.craft", "block.crafter.fail", "block.decorated_pot.insert", "block.decorated_pot.insert_fail", "block.hanging_sign.waxed_interact_fail", "block.polished_tuff.break", "block.polished_tuff.fall", "block.polished_tuff.hit",
                "block.polished_tuff.place", "block.polished_tuff.step", "block.trial_spawner.ambient", "block.trial_spawner.break", "block.trial_spawner.close_shutter", "block.trial_spawner.detect_player", "block.trial_spawner.eject_item", "block.trial_spawner.fall",
                "block.trial_spawner.hit", "block.trial_spawner.open_shutter", "block.trial_spawner.place", "block.trial_spawner.spawn_mob", "block.trial_spawner.step", "block.tuff_bricks.break", "block.tuff_bricks.fall", "block.tuff_bricks.hit",
                "block.tuff_bricks.place", "block.tuff_bricks.step", "entity.breeze.death", "entity.breeze.hurt", "entity.breeze.idle_air", "entity.breeze.idle_ground", "entity.breeze.inhale", "entity.breeze.jump",
                "entity.breeze.land", "entity.breeze.shoot", "entity.breeze.slide", "entity.parrot.imitate.breeze", "entity.player.teleport"
        );
        map.put("entity.generic.wind_burst", "entity.breeze.wind_burst");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyParticlesMap(map);
        putSame(map, "dust_plume", "gust", "trial_spawner_detection", "white_smoke");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyLootsMap(map);
        removeAll(map, "blocks/grass");
        putSame(map,
                "blocks/chiseled_copper", "blocks/chiseled_tuff", "blocks/chiseled_tuff_bricks", "blocks/copper_bulb", "blocks/copper_door", "blocks/copper_grate", "blocks/copper_trapdoor", "blocks/crafter",
                "blocks/exposed_chiseled_copper", "blocks/exposed_copper_bulb", "blocks/exposed_copper_door", "blocks/exposed_copper_grate", "blocks/exposed_copper_trapdoor", "blocks/oxidized_chiseled_copper", "blocks/oxidized_copper_bulb", "blocks/oxidized_copper_door",
                "blocks/oxidized_copper_grate", "blocks/oxidized_copper_trapdoor", "blocks/polished_tuff", "blocks/polished_tuff_slab", "blocks/polished_tuff_stairs", "blocks/polished_tuff_wall", "blocks/short_grass", "blocks/trial_spawner",
                "blocks/tuff_brick_slab", "blocks/tuff_brick_stairs", "blocks/tuff_brick_wall", "blocks/tuff_bricks", "blocks/tuff_slab", "blocks/tuff_stairs", "blocks/tuff_wall", "blocks/waxed_chiseled_copper",
                "blocks/waxed_copper_bulb", "blocks/waxed_copper_door", "blocks/waxed_copper_grate", "blocks/waxed_copper_trapdoor", "blocks/waxed_exposed_chiseled_copper", "blocks/waxed_exposed_copper_bulb", "blocks/waxed_exposed_copper_door", "blocks/waxed_exposed_copper_grate",
                "blocks/waxed_exposed_copper_trapdoor", "blocks/waxed_oxidized_chiseled_copper", "blocks/waxed_oxidized_copper_bulb", "blocks/waxed_oxidized_copper_door", "blocks/waxed_oxidized_copper_grate", "blocks/waxed_oxidized_copper_trapdoor", "blocks/waxed_weathered_chiseled_copper", "blocks/waxed_weathered_copper_bulb",
                "blocks/waxed_weathered_copper_door", "blocks/waxed_weathered_copper_grate", "blocks/waxed_weathered_copper_trapdoor", "blocks/weathered_chiseled_copper", "blocks/weathered_copper_bulb", "blocks/weathered_copper_door", "blocks/weathered_copper_grate", "blocks/weathered_copper_trapdoor",
                "chests/trial_chambers/corridor", "chests/trial_chambers/entrance", "chests/trial_chambers/intersection", "chests/trial_chambers/intersection_barrel", "chests/trial_chambers/reward", "chests/trial_chambers/supply", "dispensers/trial_chambers/chamber", "dispensers/trial_chambers/corridor",
                "dispensers/trial_chambers/water", "entities/breeze", "pots/trial_chambers/corridor", "spawners/trial_chamber/consumables", "spawners/trial_chamber/key"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1202PlatformImpl.applyCommandsMap(map);
        putSame(map, "tick");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1202PlatformImpl.applyDataMap(map);
        putSame(map,
                "copper_bulb/lit", "copper_bulb/powered", "copper_door/facing", "copper_door/half", "copper_door/hinge", "copper_door/open", "copper_door/powered", "copper_grate/waterlogged",
                "copper_trapdoor/facing", "copper_trapdoor/half", "copper_trapdoor/open", "copper_trapdoor/powered", "copper_trapdoor/waterlogged", "crafter/crafting", "crafter/orientation", "crafter/triggered",
                "exposed_copper_bulb/lit", "exposed_copper_bulb/powered", "exposed_copper_door/facing", "exposed_copper_door/half", "exposed_copper_door/hinge", "exposed_copper_door/open", "exposed_copper_door/powered", "exposed_copper_grate/waterlogged",
                "exposed_copper_trapdoor/facing", "exposed_copper_trapdoor/half", "exposed_copper_trapdoor/open", "exposed_copper_trapdoor/powered", "exposed_copper_trapdoor/waterlogged", "oxidized_copper_bulb/lit", "oxidized_copper_bulb/powered", "oxidized_copper_door/facing",
                "oxidized_copper_door/half", "oxidized_copper_door/hinge", "oxidized_copper_door/open", "oxidized_copper_door/powered", "oxidized_copper_grate/waterlogged", "oxidized_copper_trapdoor/facing", "oxidized_copper_trapdoor/half", "oxidized_copper_trapdoor/open",
                "oxidized_copper_trapdoor/powered", "oxidized_copper_trapdoor/waterlogged", "polished_tuff_slab/type", "polished_tuff_slab/waterlogged", "polished_tuff_stairs/facing", "polished_tuff_stairs/half", "polished_tuff_stairs/shape", "polished_tuff_stairs/waterlogged",
                "polished_tuff_wall/east", "polished_tuff_wall/north", "polished_tuff_wall/south", "polished_tuff_wall/up", "polished_tuff_wall/waterlogged", "polished_tuff_wall/west", "trial_spawner/trial_spawner_state", "tuff_brick_slab/type",
                "tuff_brick_slab/waterlogged", "tuff_brick_stairs/facing", "tuff_brick_stairs/half", "tuff_brick_stairs/shape", "tuff_brick_stairs/waterlogged", "tuff_brick_wall/east", "tuff_brick_wall/north", "tuff_brick_wall/south",
                "tuff_brick_wall/up", "tuff_brick_wall/waterlogged", "tuff_brick_wall/west", "tuff_slab/type", "tuff_slab/waterlogged", "tuff_stairs/facing", "tuff_stairs/half", "tuff_stairs/shape",
                "tuff_stairs/waterlogged", "tuff_wall/east", "tuff_wall/north", "tuff_wall/south", "tuff_wall/up", "tuff_wall/waterlogged", "tuff_wall/west", "waxed_copper_bulb/lit",
                "waxed_copper_bulb/powered", "waxed_copper_door/facing", "waxed_copper_door/half", "waxed_copper_door/hinge", "waxed_copper_door/open", "waxed_copper_door/powered", "waxed_copper_grate/waterlogged", "waxed_copper_trapdoor/facing",
                "waxed_copper_trapdoor/half", "waxed_copper_trapdoor/open", "waxed_copper_trapdoor/powered", "waxed_copper_trapdoor/waterlogged", "waxed_exposed_copper_bulb/lit", "waxed_exposed_copper_bulb/powered", "waxed_exposed_copper_door/facing", "waxed_exposed_copper_door/half",
                "waxed_exposed_copper_door/hinge", "waxed_exposed_copper_door/open", "waxed_exposed_copper_door/powered", "waxed_exposed_copper_grate/waterlogged"
        );
        putSame(map,
                "waxed_exposed_copper_trapdoor/facing", "waxed_exposed_copper_trapdoor/half", "waxed_exposed_copper_trapdoor/open", "waxed_exposed_copper_trapdoor/powered", "waxed_exposed_copper_trapdoor/waterlogged", "waxed_oxidized_copper_bulb/lit", "waxed_oxidized_copper_bulb/powered", "waxed_oxidized_copper_door/facing",
                "waxed_oxidized_copper_door/half", "waxed_oxidized_copper_door/hinge", "waxed_oxidized_copper_door/open", "waxed_oxidized_copper_door/powered", "waxed_oxidized_copper_grate/waterlogged", "waxed_oxidized_copper_trapdoor/facing", "waxed_oxidized_copper_trapdoor/half", "waxed_oxidized_copper_trapdoor/open",
                "waxed_oxidized_copper_trapdoor/powered", "waxed_oxidized_copper_trapdoor/waterlogged", "waxed_weathered_copper_bulb/lit", "waxed_weathered_copper_bulb/powered", "waxed_weathered_copper_door/facing", "waxed_weathered_copper_door/half", "waxed_weathered_copper_door/hinge", "waxed_weathered_copper_door/open",
                "waxed_weathered_copper_door/powered", "waxed_weathered_copper_grate/waterlogged", "waxed_weathered_copper_trapdoor/facing", "waxed_weathered_copper_trapdoor/half", "waxed_weathered_copper_trapdoor/open", "waxed_weathered_copper_trapdoor/powered", "waxed_weathered_copper_trapdoor/waterlogged", "weathered_copper_bulb/lit",
                "weathered_copper_bulb/powered", "weathered_copper_door/facing", "weathered_copper_door/half", "weathered_copper_door/hinge", "weathered_copper_door/open", "weathered_copper_door/powered", "weathered_copper_grate/waterlogged", "weathered_copper_trapdoor/facing",
                "weathered_copper_trapdoor/half", "weathered_copper_trapdoor/open", "weathered_copper_trapdoor/powered", "weathered_copper_trapdoor/waterlogged"
        );
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class BlocksImpl extends Minecraft1200PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledCopper() {
            return get("chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledTuff() {
            return get("chiseled_tuff");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledTuffBricks() {
            return get("chiseled_tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperBulb() {
            return get("copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperDoor() {
            return get("copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperGrate() {
            return get("copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperTrapdoor() {
            return get("copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crafter() {
            return get("crafter");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedChiseledCopper() {
            return get("exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperBulb() {
            return get("exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperDoor() {
            return get("exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperGrate() {
            return get("exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperTrapdoor() {
            return get("exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedChiseledCopper() {
            return get("oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperBulb() {
            return get("oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperDoor() {
            return get("oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperGrate() {
            return get("oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperTrapdoor() {
            return get("oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedTuff() {
            return get("polished_tuff");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedTuffSlab() {
            return get("polished_tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedTuffStairs() {
            return get("polished_tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedTuffWall() {
            return get("polished_tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> trialSpawner() {
            return get("trial_spawner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffBrickSlab() {
            return get("tuff_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffBrickStairs() {
            return get("tuff_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffBrickWall() {
            return get("tuff_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffBricks() {
            return get("tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffSlab() {
            return get("tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffStairs() {
            return get("tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffWall() {
            return get("tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedChiseledCopper() {
            return get("waxed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperBulb() {
            return get("waxed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperDoor() {
            return get("waxed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperGrate() {
            return get("waxed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperTrapdoor() {
            return get("waxed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedChiseledCopper() {
            return get("waxed_exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperBulb() {
            return get("waxed_exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperDoor() {
            return get("waxed_exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperGrate() {
            return get("waxed_exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperTrapdoor() {
            return get("waxed_exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedChiseledCopper() {
            return get("waxed_oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperBulb() {
            return get("waxed_oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperDoor() {
            return get("waxed_oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperGrate() {
            return get("waxed_oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperTrapdoor() {
            return get("waxed_oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredChiseledCopper() {
            return get("waxed_weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperBulb() {
            return get("waxed_weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperDoor() {
            return get("waxed_weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperGrate() {
            return get("waxed_weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperTrapdoor() {
            return get("waxed_weathered_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredChiseledCopper() {
            return get("weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperBulb() {
            return get("weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperDoor() {
            return get("weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperGrate() {
            return get("weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperTrapdoor() {
            return get("weathered_copper_trapdoor");
        }

    }

    static class ItemsImpl extends Minecraft1200PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> breezeSpawnEgg() {
            return get("breeze_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledCopper() {
            return get("chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledTuff() {
            return get("chiseled_tuff");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledTuffBricks() {
            return get("chiseled_tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperBulb() {
            return get("copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperDoor() {
            return get("copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperGrate() {
            return get("copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperTrapdoor() {
            return get("copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crafter() {
            return get("crafter");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedChiseledCopper() {
            return get("exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperBulb() {
            return get("exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperDoor() {
            return get("exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperGrate() {
            return get("exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperTrapdoor() {
            return get("exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedChiseledCopper() {
            return get("oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperBulb() {
            return get("oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperDoor() {
            return get("oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperGrate() {
            return get("oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperTrapdoor() {
            return get("oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedTuff() {
            return get("polished_tuff");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedTuffSlab() {
            return get("polished_tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedTuffStairs() {
            return get("polished_tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedTuffWall() {
            return get("polished_tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> trialKey() {
            return get("trial_key");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> trialSpawner() {
            return get("trial_spawner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffBrickSlab() {
            return get("tuff_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffBrickStairs() {
            return get("tuff_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffBrickWall() {
            return get("tuff_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffBricks() {
            return get("tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffSlab() {
            return get("tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffStairs() {
            return get("tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffWall() {
            return get("tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedChiseledCopper() {
            return get("waxed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperBulb() {
            return get("waxed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperDoor() {
            return get("waxed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperGrate() {
            return get("waxed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperTrapdoor() {
            return get("waxed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedChiseledCopper() {
            return get("waxed_exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperBulb() {
            return get("waxed_exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperDoor() {
            return get("waxed_exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperGrate() {
            return get("waxed_exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperTrapdoor() {
            return get("waxed_exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedChiseledCopper() {
            return get("waxed_oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperBulb() {
            return get("waxed_oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperDoor() {
            return get("waxed_oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperGrate() {
            return get("waxed_oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperTrapdoor() {
            return get("waxed_oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredChiseledCopper() {
            return get("waxed_weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperBulb() {
            return get("waxed_weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperDoor() {
            return get("waxed_weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperGrate() {
            return get("waxed_weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperTrapdoor() {
            return get("waxed_weathered_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredChiseledCopper() {
            return get("weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperBulb() {
            return get("weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperDoor() {
            return get("weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperGrate() {
            return get("weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperTrapdoor() {
            return get("weathered_copper_trapdoor");
        }

    }

    static class EntitiesImpl extends Minecraft1194PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> breeze() {
            return get("breeze");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> windCharge() {
            return get("wind_charge");
        }

    }

    static class SoundsImpl extends Minecraft1202PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperBulbBreak() {
            return get("block.copper_bulb.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperBulbFall() {
            return get("block.copper_bulb.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperBulbHit() {
            return get("block.copper_bulb.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperBulbPlace() {
            return get("block.copper_bulb.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperBulbStep() {
            return get("block.copper_bulb.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperBulbTurnOff() {
            return get("block.copper_bulb.turn_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperBulbTurnOn() {
            return get("block.copper_bulb.turn_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperDoorClose() {
            return get("block.copper_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperDoorOpen() {
            return get("block.copper_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperGrateBreak() {
            return get("block.copper_grate.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperGrateFall() {
            return get("block.copper_grate.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperGrateHit() {
            return get("block.copper_grate.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperGratePlace() {
            return get("block.copper_grate.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperGrateStep() {
            return get("block.copper_grate.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperTrapdoorClose() {
            return get("block.copper_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperTrapdoorOpen() {
            return get("block.copper_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCrafterCraft() {
            return get("block.crafter.craft");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCrafterFail() {
            return get("block.crafter.fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDecoratedPotInsert() {
            return get("block.decorated_pot.insert");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDecoratedPotInsertFail() {
            return get("block.decorated_pot.insert_fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingSignWaxedInteractFail() {
            return get("block.hanging_sign.waxed_interact_fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPolishedTuffBreak() {
            return get("block.polished_tuff.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPolishedTuffFall() {
            return get("block.polished_tuff.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPolishedTuffHit() {
            return get("block.polished_tuff.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPolishedTuffPlace() {
            return get("block.polished_tuff.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPolishedTuffStep() {
            return get("block.polished_tuff.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAmbient() {
            return get("block.trial_spawner.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerBreak() {
            return get("block.trial_spawner.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerCloseShutter() {
            return get("block.trial_spawner.close_shutter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerDetectPlayer() {
            return get("block.trial_spawner.detect_player");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerEjectItem() {
            return get("block.trial_spawner.eject_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerFall() {
            return get("block.trial_spawner.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerHit() {
            return get("block.trial_spawner.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerOpenShutter() {
            return get("block.trial_spawner.open_shutter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerPlace() {
            return get("block.trial_spawner.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnMob() {
            return get("block.trial_spawner.spawn_mob");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerStep() {
            return get("block.trial_spawner.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTuffBricksBreak() {
            return get("block.tuff_bricks.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTuffBricksFall() {
            return get("block.tuff_bricks.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTuffBricksHit() {
            return get("block.tuff_bricks.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTuffBricksPlace() {
            return get("block.tuff_bricks.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTuffBricksStep() {
            return get("block.tuff_bricks.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeDeath() {
            return get("entity.breeze.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeHurt() {
            return get("entity.breeze.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeIdleAir() {
            return get("entity.breeze.idle_air");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeIdleGround() {
            return get("entity.breeze.idle_ground");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeInhale() {
            return get("entity.breeze.inhale");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeJump() {
            return get("entity.breeze.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeLand() {
            return get("entity.breeze.land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeShoot() {
            return get("entity.breeze.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeSlide() {
            return get("entity.breeze.slide");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGenericWindBurst() {
            return get("entity.breeze.wind_burst");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateBreeze() {
            return get("entity.parrot.imitate.breeze");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerTeleport() {
            return get("entity.player.teleport");
        }

    }

    static class ParticlesImpl extends Minecraft1200PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> dustPlume() {
            return get("dust_plume");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> gust() {
            return get("gust");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> gustDust() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "gust_dust"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> gustEmitter() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "gust_emitter"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> trialSpawnerDetection() {
            return get("trial_spawner_detection");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> whiteSmoke() {
            return get("white_smoke");
        }

    }

    static class LootsImpl extends Minecraft1200PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledCopper() {
            return get("blocks/chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledTuff() {
            return get("blocks/chiseled_tuff");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledTuffBricks() {
            return get("blocks/chiseled_tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperBulb() {
            return get("blocks/copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperDoor() {
            return get("blocks/copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperGrate() {
            return get("blocks/copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperTrapdoor() {
            return get("blocks/copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrafter() {
            return get("blocks/crafter");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedChiseledCopper() {
            return get("blocks/exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCopperBulb() {
            return get("blocks/exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCopperDoor() {
            return get("blocks/exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCopperGrate() {
            return get("blocks/exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCopperTrapdoor() {
            return get("blocks/exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedChiseledCopper() {
            return get("blocks/oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperBulb() {
            return get("blocks/oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperDoor() {
            return get("blocks/oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperGrate() {
            return get("blocks/oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperTrapdoor() {
            return get("blocks/oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedTuff() {
            return get("blocks/polished_tuff");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedTuffSlab() {
            return get("blocks/polished_tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedTuffStairs() {
            return get("blocks/polished_tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedTuffWall() {
            return get("blocks/polished_tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTrialSpawner() {
            return get("blocks/trial_spawner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTuffBrickSlab() {
            return get("blocks/tuff_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTuffBrickStairs() {
            return get("blocks/tuff_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTuffBrickWall() {
            return get("blocks/tuff_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTuffBricks() {
            return get("blocks/tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTuffSlab() {
            return get("blocks/tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTuffStairs() {
            return get("blocks/tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTuffWall() {
            return get("blocks/tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedChiseledCopper() {
            return get("blocks/waxed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCopperBulb() {
            return get("blocks/waxed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCopperDoor() {
            return get("blocks/waxed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCopperGrate() {
            return get("blocks/waxed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCopperTrapdoor() {
            return get("blocks/waxed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedChiseledCopper() {
            return get("blocks/waxed_exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperBulb() {
            return get("blocks/waxed_exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperDoor() {
            return get("blocks/waxed_exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperGrate() {
            return get("blocks/waxed_exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperTrapdoor() {
            return get("blocks/waxed_exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedChiseledCopper() {
            return get("blocks/waxed_oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperBulb() {
            return get("blocks/waxed_oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperDoor() {
            return get("blocks/waxed_oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperGrate() {
            return get("blocks/waxed_oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperTrapdoor() {
            return get("blocks/waxed_oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredChiseledCopper() {
            return get("blocks/waxed_weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperBulb() {
            return get("blocks/waxed_weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperDoor() {
            return get("blocks/waxed_weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperGrate() {
            return get("blocks/waxed_weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperTrapdoor() {
            return get("blocks/waxed_weathered_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredChiseledCopper() {
            return get("blocks/weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperBulb() {
            return get("blocks/weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperDoor() {
            return get("blocks/weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperGrate() {
            return get("blocks/weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperTrapdoor() {
            return get("blocks/weathered_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersCorridor() {
            return get("chests/trial_chambers/corridor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersEntrance() {
            return get("chests/trial_chambers/entrance");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersIntersection() {
            return get("chests/trial_chambers/intersection");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersIntersectionBarrel() {
            return get("chests/trial_chambers/intersection_barrel");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersReward() {
            return get("chests/trial_chambers/reward");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersSupply() {
            return get("chests/trial_chambers/supply");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dispensersTrialChambersChamber() {
            return get("dispensers/trial_chambers/chamber");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dispensersTrialChambersCorridor() {
            return get("dispensers/trial_chambers/corridor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dispensersTrialChambersWater() {
            return get("dispensers/trial_chambers/water");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesBreeze() {
            return get("entities/breeze");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> potsTrialChambersCorridor() {
            return get("pots/trial_chambers/corridor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spawnersTrialChamberConsumables() {
            return get("spawners/trial_chamber/consumables");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spawnersTrialChamberKey() {
            return get("spawners/trial_chamber/key");
        }

    }

    static class CommandsImpl extends Minecraft1202PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> tick() {
            return get("tick");
        }

    }

    static class PropertiesImpl extends Minecraft1202PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbLit() {
            return getConstrained("copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbPowered() {
            return getConstrained("copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorFacing() {
            return getConstrained("copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHalf() {
            return getConstrained("copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHinge() {
            return getConstrained("copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorOpen() {
            return getConstrained("copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorPowered() {
            return getConstrained("copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperGrateWaterlogged() {
            return getConstrained("copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorFacing() {
            return getConstrained("copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorHalf() {
            return getConstrained("copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorOpen() {
            return getConstrained("copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorPowered() {
            return getConstrained("copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorWaterlogged() {
            return getConstrained("copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crafterCrafting() {
            return getConstrained("crafter/crafting");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crafterOrientation() {
            return getConstrained("crafter/orientation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crafterTriggered() {
            return getConstrained("crafter/triggered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbLit() {
            return getConstrained("exposed_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbPowered() {
            return getConstrained("exposed_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorFacing() {
            return getConstrained("exposed_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHalf() {
            return getConstrained("exposed_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHinge() {
            return getConstrained("exposed_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorOpen() {
            return getConstrained("exposed_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorPowered() {
            return getConstrained("exposed_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGrateWaterlogged() {
            return getConstrained("exposed_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorFacing() {
            return getConstrained("exposed_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorHalf() {
            return getConstrained("exposed_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorOpen() {
            return getConstrained("exposed_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorPowered() {
            return getConstrained("exposed_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorWaterlogged() {
            return getConstrained("exposed_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbLit() {
            return getConstrained("oxidized_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbPowered() {
            return getConstrained("oxidized_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorFacing() {
            return getConstrained("oxidized_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHalf() {
            return getConstrained("oxidized_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHinge() {
            return getConstrained("oxidized_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorOpen() {
            return getConstrained("oxidized_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorPowered() {
            return getConstrained("oxidized_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGrateWaterlogged() {
            return getConstrained("oxidized_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorFacing() {
            return getConstrained("oxidized_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorHalf() {
            return getConstrained("oxidized_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorOpen() {
            return getConstrained("oxidized_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorPowered() {
            return getConstrained("oxidized_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorWaterlogged() {
            return getConstrained("oxidized_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffSlabType() {
            return getConstrained("polished_tuff_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffSlabWaterlogged() {
            return getConstrained("polished_tuff_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsFacing() {
            return getConstrained("polished_tuff_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsHalf() {
            return getConstrained("polished_tuff_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsShape() {
            return getConstrained("polished_tuff_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsWaterlogged() {
            return getConstrained("polished_tuff_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallEast() {
            return getConstrained("polished_tuff_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallNorth() {
            return getConstrained("polished_tuff_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallSouth() {
            return getConstrained("polished_tuff_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallUp() {
            return getConstrained("polished_tuff_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallWaterlogged() {
            return getConstrained("polished_tuff_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallWest() {
            return getConstrained("polished_tuff_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> trialSpawnerTrialSpawnerState() {
            return getConstrained("trial_spawner/trial_spawner_state");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickSlabType() {
            return getConstrained("tuff_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickSlabWaterlogged() {
            return getConstrained("tuff_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsFacing() {
            return getConstrained("tuff_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsHalf() {
            return getConstrained("tuff_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsShape() {
            return getConstrained("tuff_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsWaterlogged() {
            return getConstrained("tuff_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallEast() {
            return getConstrained("tuff_brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallNorth() {
            return getConstrained("tuff_brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallSouth() {
            return getConstrained("tuff_brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallUp() {
            return getConstrained("tuff_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallWaterlogged() {
            return getConstrained("tuff_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallWest() {
            return getConstrained("tuff_brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffSlabType() {
            return getConstrained("tuff_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffSlabWaterlogged() {
            return getConstrained("tuff_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsFacing() {
            return getConstrained("tuff_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsHalf() {
            return getConstrained("tuff_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsShape() {
            return getConstrained("tuff_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsWaterlogged() {
            return getConstrained("tuff_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallEast() {
            return getConstrained("tuff_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallNorth() {
            return getConstrained("tuff_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallSouth() {
            return getConstrained("tuff_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallUp() {
            return getConstrained("tuff_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallWaterlogged() {
            return getConstrained("tuff_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallWest() {
            return getConstrained("tuff_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbLit() {
            return getConstrained("waxed_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbPowered() {
            return getConstrained("waxed_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorFacing() {
            return getConstrained("waxed_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHalf() {
            return getConstrained("waxed_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHinge() {
            return getConstrained("waxed_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorOpen() {
            return getConstrained("waxed_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorPowered() {
            return getConstrained("waxed_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGrateWaterlogged() {
            return getConstrained("waxed_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorFacing() {
            return getConstrained("waxed_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorHalf() {
            return getConstrained("waxed_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorOpen() {
            return getConstrained("waxed_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorPowered() {
            return getConstrained("waxed_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorWaterlogged() {
            return getConstrained("waxed_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbLit() {
            return getConstrained("waxed_exposed_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbPowered() {
            return getConstrained("waxed_exposed_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorFacing() {
            return getConstrained("waxed_exposed_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHalf() {
            return getConstrained("waxed_exposed_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHinge() {
            return getConstrained("waxed_exposed_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorOpen() {
            return getConstrained("waxed_exposed_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorPowered() {
            return getConstrained("waxed_exposed_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGrateWaterlogged() {
            return getConstrained("waxed_exposed_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorFacing() {
            return getConstrained("waxed_exposed_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorHalf() {
            return getConstrained("waxed_exposed_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorOpen() {
            return getConstrained("waxed_exposed_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorPowered() {
            return getConstrained("waxed_exposed_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorWaterlogged() {
            return getConstrained("waxed_exposed_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbLit() {
            return getConstrained("waxed_oxidized_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbPowered() {
            return getConstrained("waxed_oxidized_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorFacing() {
            return getConstrained("waxed_oxidized_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHalf() {
            return getConstrained("waxed_oxidized_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHinge() {
            return getConstrained("waxed_oxidized_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorOpen() {
            return getConstrained("waxed_oxidized_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorPowered() {
            return getConstrained("waxed_oxidized_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGrateWaterlogged() {
            return getConstrained("waxed_oxidized_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorFacing() {
            return getConstrained("waxed_oxidized_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorHalf() {
            return getConstrained("waxed_oxidized_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorOpen() {
            return getConstrained("waxed_oxidized_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorPowered() {
            return getConstrained("waxed_oxidized_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorWaterlogged() {
            return getConstrained("waxed_oxidized_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbLit() {
            return getConstrained("waxed_weathered_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbPowered() {
            return getConstrained("waxed_weathered_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorFacing() {
            return getConstrained("waxed_weathered_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHalf() {
            return getConstrained("waxed_weathered_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHinge() {
            return getConstrained("waxed_weathered_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorOpen() {
            return getConstrained("waxed_weathered_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorPowered() {
            return getConstrained("waxed_weathered_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGrateWaterlogged() {
            return getConstrained("waxed_weathered_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorFacing() {
            return getConstrained("waxed_weathered_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorHalf() {
            return getConstrained("waxed_weathered_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorOpen() {
            return getConstrained("waxed_weathered_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorPowered() {
            return getConstrained("waxed_weathered_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorWaterlogged() {
            return getConstrained("waxed_weathered_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbLit() {
            return getConstrained("weathered_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbPowered() {
            return getConstrained("weathered_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorFacing() {
            return getConstrained("weathered_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHalf() {
            return getConstrained("weathered_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHinge() {
            return getConstrained("weathered_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorOpen() {
            return getConstrained("weathered_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorPowered() {
            return getConstrained("weathered_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGrateWaterlogged() {
            return getConstrained("weathered_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorFacing() {
            return getConstrained("weathered_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorHalf() {
            return getConstrained("weathered_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorOpen() {
            return getConstrained("weathered_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorPowered() {
            return getConstrained("weathered_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorWaterlogged() {
            return getConstrained("weathered_copper_trapdoor/waterlogged");
        }

    }

    static class ShadersImpl extends Minecraft1200PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> rendertypeBreezeWind() {
            return get("shaders/core/rendertype_breeze_wind");
        }

    }

    static class ImagesImpl extends Minecraft1202PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockChiseledCopper() {
            return get("textures/block/chiseled_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledTuff() {
            return get("textures/block/chiseled_tuff.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledTuffBricks() {
            return get("textures/block/chiseled_tuff_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledTuffBricksTop() {
            return get("textures/block/chiseled_tuff_bricks_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledTuffTop() {
            return get("textures/block/chiseled_tuff_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCopperBulb() {
            return get("textures/block/copper_bulb.png");
        }

        @Override
        public @Nullable Resource<Image> blockCopperBulbLit() {
            return get("textures/block/copper_bulb_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockCopperBulbLitPowered() {
            return get("textures/block/copper_bulb_lit_powered.png");
        }

        @Override
        public @Nullable Resource<Image> blockCopperBulbPowered() {
            return get("textures/block/copper_bulb_powered.png");
        }

        @Override
        public @Nullable Resource<Image> blockCopperDoorBottom() {
            return get("textures/block/copper_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockCopperDoorTop() {
            return get("textures/block/copper_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCopperGrate() {
            return get("textures/block/copper_grate.png");
        }

        @Override
        public @Nullable Resource<Image> blockCopperTrapdoor() {
            return get("textures/block/copper_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterBottom() {
            return get("textures/block/crafter_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterEast() {
            return get("textures/block/crafter_east.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterEastCrafting() {
            return get("textures/block/crafter_east_crafting.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterEastTriggered() {
            return get("textures/block/crafter_east_triggered.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterNorth() {
            return get("textures/block/crafter_north.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterNorthCrafting() {
            return get("textures/block/crafter_north_crafting.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterSouth() {
            return get("textures/block/crafter_south.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterSouthTriggered() {
            return get("textures/block/crafter_south_triggered.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterTop() {
            return get("textures/block/crafter_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterTopCrafting() {
            return get("textures/block/crafter_top_crafting.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterTopTriggered() {
            return get("textures/block/crafter_top_triggered.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterWest() {
            return get("textures/block/crafter_west.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterWestCrafting() {
            return get("textures/block/crafter_west_crafting.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrafterWestTriggered() {
            return get("textures/block/crafter_west_triggered.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedChiseledCopper() {
            return get("textures/block/exposed_chiseled_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperBulb() {
            return get("textures/block/exposed_copper_bulb.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperBulbLit() {
            return get("textures/block/exposed_copper_bulb_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperBulbLitPowered() {
            return get("textures/block/exposed_copper_bulb_lit_powered.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperBulbPowered() {
            return get("textures/block/exposed_copper_bulb_powered.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperDoorBottom() {
            return get("textures/block/exposed_copper_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperDoorTop() {
            return get("textures/block/exposed_copper_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperGrate() {
            return get("textures/block/exposed_copper_grate.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopperTrapdoor() {
            return get("textures/block/exposed_copper_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedChiseledCopper() {
            return get("textures/block/oxidized_chiseled_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperBulb() {
            return get("textures/block/oxidized_copper_bulb.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperBulbLit() {
            return get("textures/block/oxidized_copper_bulb_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperBulbLitPowered() {
            return get("textures/block/oxidized_copper_bulb_lit_powered.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperBulbPowered() {
            return get("textures/block/oxidized_copper_bulb_powered.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperDoorBottom() {
            return get("textures/block/oxidized_copper_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperDoorTop() {
            return get("textures/block/oxidized_copper_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperGrate() {
            return get("textures/block/oxidized_copper_grate.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopperTrapdoor() {
            return get("textures/block/oxidized_copper_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockPolishedTuff() {
            return get("textures/block/polished_tuff.png");
        }

        @Override
        public @Nullable Resource<Image> blockShortGrass() {
            return get("textures/block/short_grass.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerBottom() {
            return get("textures/block/trial_spawner_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerSideActive() {
            return get("textures/block/trial_spawner_side_active.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerSideInactive() {
            return get("textures/block/trial_spawner_side_inactive.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerTopActive() {
            return get("textures/block/trial_spawner_top_active.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerTopEjectingReward() {
            return get("textures/block/trial_spawner_top_ejecting_reward.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerTopInactive() {
            return get("textures/block/trial_spawner_top_inactive.png");
        }

        @Override
        public @Nullable Resource<Image> blockTuffBricks() {
            return get("textures/block/tuff_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredChiseledCopper() {
            return get("textures/block/weathered_chiseled_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperBulb() {
            return get("textures/block/weathered_copper_bulb.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperBulbLit() {
            return get("textures/block/weathered_copper_bulb_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperBulbLitPowered() {
            return get("textures/block/weathered_copper_bulb_lit_powered.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperBulbPowered() {
            return get("textures/block/weathered_copper_bulb_powered.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperDoorBottom() {
            return get("textures/block/weathered_copper_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperDoorTop() {
            return get("textures/block/weathered_copper_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperGrate() {
            return get("textures/block/weathered_copper_grate.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopperTrapdoor() {
            return get("textures/block/weathered_copper_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> entityBreezeBreeze() {
            return get("textures/entity/breeze/breeze.png");
        }

        @Override
        public @Nullable Resource<Image> entityBreezeBreezeWind() {
            return get("textures/entity/breeze/breeze_wind.png");
        }

        @Override
        public @Nullable Resource<Image> entityProjectilesWindCharge() {
            return get("textures/entity/projectiles/wind_charge.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerCrafter() {
            return get("textures/gui/container/crafter.png");
        }

        @Override
        public @Nullable Resource<Image> guiRealmsSnapshotRealms() {
            return get("textures/gui/realms/snapshot_realms.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCrafterDisabledSlot() {
            return get("textures/gui/sprites/container/crafter/disabled_slot.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCrafterPoweredRedstone() {
            return get("textures/gui/sprites/container/crafter/powered_redstone.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesContainerCrafterUnpoweredRedstone() {
            return get("textures/gui/sprites/container/crafter/unpowered_redstone.png");
        }

        @Override
        public @Nullable Resource<Image> itemCopperDoor() {
            return get("textures/item/copper_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemExposedCopperDoor() {
            return get("textures/item/exposed_copper_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemOxidizedCopperDoor() {
            return get("textures/item/oxidized_copper_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemTrialKey() {
            return get("textures/item/trial_key.png");
        }

        @Override
        public @Nullable Resource<Image> itemWeatheredCopperDoor() {
            return get("textures/item/weathered_copper_door.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust0() {
            return get("textures/particle/gust_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust1() {
            return get("textures/particle/gust_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust10() {
            return get("textures/particle/gust_10.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust11() {
            return get("textures/particle/gust_11.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust2() {
            return get("textures/particle/gust_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust3() {
            return get("textures/particle/gust_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust4() {
            return get("textures/particle/gust_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust5() {
            return get("textures/particle/gust_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust6() {
            return get("textures/particle/gust_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust7() {
            return get("textures/particle/gust_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust8() {
            return get("textures/particle/gust_8.png");
        }

        @Override
        public @Nullable Resource<Image> particleGust9() {
            return get("textures/particle/gust_9.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialSpawnerDetection0() {
            return get("textures/particle/trial_spawner_detection_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialSpawnerDetection1() {
            return get("textures/particle/trial_spawner_detection_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialSpawnerDetection2() {
            return get("textures/particle/trial_spawner_detection_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialSpawnerDetection3() {
            return get("textures/particle/trial_spawner_detection_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialSpawnerDetection4() {
            return get("textures/particle/trial_spawner_detection_4.png");
        }

    }

    static class ModelsImpl extends Minecraft1200PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockChiseledCopper() {
            return get("models/block/chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledTuff() {
            return get("models/block/chiseled_tuff.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledTuffBricks() {
            return get("models/block/chiseled_tuff_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperBulb() {
            return get("models/block/copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperBulbLit() {
            return get("models/block/copper_bulb_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperBulbLitPowered() {
            return get("models/block/copper_bulb_lit_powered.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperBulbPowered() {
            return get("models/block/copper_bulb_powered.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperDoorBottomLeft() {
            return get("models/block/copper_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperDoorBottomLeftOpen() {
            return get("models/block/copper_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperDoorBottomRight() {
            return get("models/block/copper_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperDoorBottomRightOpen() {
            return get("models/block/copper_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperDoorTopLeft() {
            return get("models/block/copper_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperDoorTopLeftOpen() {
            return get("models/block/copper_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperDoorTopRight() {
            return get("models/block/copper_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperDoorTopRightOpen() {
            return get("models/block/copper_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperGrate() {
            return get("models/block/copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperTrapdoorBottom() {
            return get("models/block/copper_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperTrapdoorOpen() {
            return get("models/block/copper_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperTrapdoorTop() {
            return get("models/block/copper_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrafter() {
            return get("models/block/crafter.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrafterCrafting() {
            return get("models/block/crafter_crafting.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrafterCraftingTriggered() {
            return get("models/block/crafter_crafting_triggered.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrafterTriggered() {
            return get("models/block/crafter_triggered.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeAllInnerFaces() {
            return get("models/block/cube_all_inner_faces.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeBottomTopInnerFaces() {
            return get("models/block/cube_bottom_top_inner_faces.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedChiseledCopper() {
            return get("models/block/exposed_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperBulb() {
            return get("models/block/exposed_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperBulbLit() {
            return get("models/block/exposed_copper_bulb_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperBulbLitPowered() {
            return get("models/block/exposed_copper_bulb_lit_powered.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperBulbPowered() {
            return get("models/block/exposed_copper_bulb_powered.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperDoorBottomLeft() {
            return get("models/block/exposed_copper_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperDoorBottomLeftOpen() {
            return get("models/block/exposed_copper_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperDoorBottomRight() {
            return get("models/block/exposed_copper_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperDoorBottomRightOpen() {
            return get("models/block/exposed_copper_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperDoorTopLeft() {
            return get("models/block/exposed_copper_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperDoorTopLeftOpen() {
            return get("models/block/exposed_copper_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperDoorTopRight() {
            return get("models/block/exposed_copper_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperDoorTopRightOpen() {
            return get("models/block/exposed_copper_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperGrate() {
            return get("models/block/exposed_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperTrapdoorBottom() {
            return get("models/block/exposed_copper_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperTrapdoorOpen() {
            return get("models/block/exposed_copper_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopperTrapdoorTop() {
            return get("models/block/exposed_copper_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedChiseledCopper() {
            return get("models/block/oxidized_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperBulb() {
            return get("models/block/oxidized_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperBulbLit() {
            return get("models/block/oxidized_copper_bulb_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperBulbLitPowered() {
            return get("models/block/oxidized_copper_bulb_lit_powered.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperBulbPowered() {
            return get("models/block/oxidized_copper_bulb_powered.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperDoorBottomLeft() {
            return get("models/block/oxidized_copper_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperDoorBottomLeftOpen() {
            return get("models/block/oxidized_copper_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperDoorBottomRight() {
            return get("models/block/oxidized_copper_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperDoorBottomRightOpen() {
            return get("models/block/oxidized_copper_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperDoorTopLeft() {
            return get("models/block/oxidized_copper_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperDoorTopLeftOpen() {
            return get("models/block/oxidized_copper_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperDoorTopRight() {
            return get("models/block/oxidized_copper_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperDoorTopRightOpen() {
            return get("models/block/oxidized_copper_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperGrate() {
            return get("models/block/oxidized_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperTrapdoorBottom() {
            return get("models/block/oxidized_copper_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperTrapdoorOpen() {
            return get("models/block/oxidized_copper_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopperTrapdoorTop() {
            return get("models/block/oxidized_copper_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedTuff() {
            return get("models/block/polished_tuff.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedTuffSlab() {
            return get("models/block/polished_tuff_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedTuffSlabTop() {
            return get("models/block/polished_tuff_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedTuffStairs() {
            return get("models/block/polished_tuff_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedTuffStairsInner() {
            return get("models/block/polished_tuff_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedTuffStairsOuter() {
            return get("models/block/polished_tuff_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedTuffWallInventory() {
            return get("models/block/polished_tuff_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedTuffWallPost() {
            return get("models/block/polished_tuff_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedTuffWallSide() {
            return get("models/block/polished_tuff_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedTuffWallSideTall() {
            return get("models/block/polished_tuff_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockTrialSpawner() {
            return get("models/block/trial_spawner.json");
        }

        @Override
        public @Nullable Resource<Model> blockTrialSpawnerActive() {
            return get("models/block/trial_spawner_active.json");
        }

        @Override
        public @Nullable Resource<Model> blockTrialSpawnerEjectingReward() {
            return get("models/block/trial_spawner_ejecting_reward.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffBrickSlab() {
            return get("models/block/tuff_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffBrickSlabTop() {
            return get("models/block/tuff_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffBrickStairs() {
            return get("models/block/tuff_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffBrickStairsInner() {
            return get("models/block/tuff_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffBrickStairsOuter() {
            return get("models/block/tuff_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffBrickWallInventory() {
            return get("models/block/tuff_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffBrickWallPost() {
            return get("models/block/tuff_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffBrickWallSide() {
            return get("models/block/tuff_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffBrickWallSideTall() {
            return get("models/block/tuff_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffBricks() {
            return get("models/block/tuff_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffSlab() {
            return get("models/block/tuff_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffSlabTop() {
            return get("models/block/tuff_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffStairs() {
            return get("models/block/tuff_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffStairsInner() {
            return get("models/block/tuff_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffStairsOuter() {
            return get("models/block/tuff_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffWallInventory() {
            return get("models/block/tuff_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffWallPost() {
            return get("models/block/tuff_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffWallSide() {
            return get("models/block/tuff_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuffWallSideTall() {
            return get("models/block/tuff_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredChiseledCopper() {
            return get("models/block/weathered_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperBulb() {
            return get("models/block/weathered_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperBulbLit() {
            return get("models/block/weathered_copper_bulb_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperBulbLitPowered() {
            return get("models/block/weathered_copper_bulb_lit_powered.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperBulbPowered() {
            return get("models/block/weathered_copper_bulb_powered.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperDoorBottomLeft() {
            return get("models/block/weathered_copper_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperDoorBottomLeftOpen() {
            return get("models/block/weathered_copper_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperDoorBottomRight() {
            return get("models/block/weathered_copper_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperDoorBottomRightOpen() {
            return get("models/block/weathered_copper_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperDoorTopLeft() {
            return get("models/block/weathered_copper_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperDoorTopLeftOpen() {
            return get("models/block/weathered_copper_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperDoorTopRight() {
            return get("models/block/weathered_copper_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperDoorTopRightOpen() {
            return get("models/block/weathered_copper_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperGrate() {
            return get("models/block/weathered_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperTrapdoorBottom() {
            return get("models/block/weathered_copper_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperTrapdoorOpen() {
            return get("models/block/weathered_copper_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopperTrapdoorTop() {
            return get("models/block/weathered_copper_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> itemBreezeSpawnEgg() {
            return get("models/item/breeze_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemChiseledCopper() {
            return get("models/item/chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemChiseledTuff() {
            return get("models/item/chiseled_tuff.json");
        }

        @Override
        public @Nullable Resource<Model> itemChiseledTuffBricks() {
            return get("models/item/chiseled_tuff_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemCopperBulb() {
            return get("models/item/copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> itemCopperDoor() {
            return get("models/item/copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemCopperGrate() {
            return get("models/item/copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> itemCopperTrapdoor() {
            return get("models/item/copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrafter() {
            return get("models/item/crafter.json");
        }

        @Override
        public @Nullable Resource<Model> itemExposedChiseledCopper() {
            return get("models/item/exposed_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemExposedCopperBulb() {
            return get("models/item/exposed_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> itemExposedCopperDoor() {
            return get("models/item/exposed_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemExposedCopperGrate() {
            return get("models/item/exposed_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> itemExposedCopperTrapdoor() {
            return get("models/item/exposed_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedChiseledCopper() {
            return get("models/item/oxidized_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCopperBulb() {
            return get("models/item/oxidized_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCopperDoor() {
            return get("models/item/oxidized_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCopperGrate() {
            return get("models/item/oxidized_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCopperTrapdoor() {
            return get("models/item/oxidized_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedTuff() {
            return get("models/item/polished_tuff.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedTuffSlab() {
            return get("models/item/polished_tuff_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedTuffStairs() {
            return get("models/item/polished_tuff_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedTuffWall() {
            return get("models/item/polished_tuff_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemTrialKey() {
            return get("models/item/trial_key.json");
        }

        @Override
        public @Nullable Resource<Model> itemTrialSpawner() {
            return get("models/item/trial_spawner.json");
        }

        @Override
        public @Nullable Resource<Model> itemTuffBrickSlab() {
            return get("models/item/tuff_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemTuffBrickStairs() {
            return get("models/item/tuff_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemTuffBrickWall() {
            return get("models/item/tuff_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemTuffBricks() {
            return get("models/item/tuff_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemTuffSlab() {
            return get("models/item/tuff_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemTuffStairs() {
            return get("models/item/tuff_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemTuffWall() {
            return get("models/item/tuff_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedChiseledCopper() {
            return get("models/item/waxed_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedCopperBulb() {
            return get("models/item/waxed_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedCopperDoor() {
            return get("models/item/waxed_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedCopperGrate() {
            return get("models/item/waxed_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedCopperTrapdoor() {
            return get("models/item/waxed_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedExposedChiseledCopper() {
            return get("models/item/waxed_exposed_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedExposedCopperBulb() {
            return get("models/item/waxed_exposed_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedExposedCopperDoor() {
            return get("models/item/waxed_exposed_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedExposedCopperGrate() {
            return get("models/item/waxed_exposed_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedExposedCopperTrapdoor() {
            return get("models/item/waxed_exposed_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedOxidizedChiseledCopper() {
            return get("models/item/waxed_oxidized_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedOxidizedCopperBulb() {
            return get("models/item/waxed_oxidized_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedOxidizedCopperDoor() {
            return get("models/item/waxed_oxidized_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedOxidizedCopperGrate() {
            return get("models/item/waxed_oxidized_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedOxidizedCopperTrapdoor() {
            return get("models/item/waxed_oxidized_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedWeatheredChiseledCopper() {
            return get("models/item/waxed_weathered_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedWeatheredCopperBulb() {
            return get("models/item/waxed_weathered_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedWeatheredCopperDoor() {
            return get("models/item/waxed_weathered_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedWeatheredCopperGrate() {
            return get("models/item/waxed_weathered_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedWeatheredCopperTrapdoor() {
            return get("models/item/waxed_weathered_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredChiseledCopper() {
            return get("models/item/weathered_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCopperBulb() {
            return get("models/item/weathered_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCopperDoor() {
            return get("models/item/weathered_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCopperGrate() {
            return get("models/item/weathered_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCopperTrapdoor() {
            return get("models/item/weathered_copper_trapdoor.json");
        }

    }

    static class EntityTagsImpl extends Minecraft1202PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag canBreatheUnderWater() {
            return Feature.Tag.of("minecraft", "can_breathe_under_water");
        }

        @Override
        public @NotNull Feature.Tag undead() {
            return Feature.Tag.of("minecraft", "undead");
        }

        @Override
        public @NotNull Feature.Tag zombies() {
            return Feature.Tag.of("minecraft", "zombies");
        }

    }

}
