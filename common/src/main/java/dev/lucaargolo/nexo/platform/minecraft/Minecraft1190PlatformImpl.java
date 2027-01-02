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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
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

public final class Minecraft1190PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1190Platform {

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
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1180Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable BiomeTags biomeTags;
    private @Nullable StructureTags structureTags;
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

    public Minecraft1190PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.19";
    }

    @Override
    public int dataVersion() {
        return 3105;
    }

    @Override
    public int assetVersion() {
        return 9;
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
    public @NotNull Minecraft1180Platform.Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new Minecraft1180PlatformImpl.FontsImpl(this.nexo);
        }
        return this.fonts;
    }

    @Override
    public @NotNull Minecraft1180Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1180PlatformImpl.LanguagesImpl(this.nexo);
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
    public @NotNull StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new StructureTagsImpl();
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
        result.put(Feature.Type.BLOCK, buildMap(933, Minecraft1190PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1152, Minecraft1190PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(118, Minecraft1190PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1321, Minecraft1190PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(92, Minecraft1190PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1026, Minecraft1190PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(63, Minecraft1190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(227, Minecraft1190PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(32, Minecraft1190PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(76, Minecraft1190PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1411, Minecraft1190PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "frogspawn", "mangrove_button", "mangrove_door", "mangrove_fence", "mangrove_fence_gate", "mangrove_leaves", "mangrove_log", "mangrove_planks",
                "mangrove_pressure_plate", "mangrove_propagule", "mangrove_roots", "mangrove_sign", "mangrove_slab", "mangrove_stairs", "mangrove_trapdoor", "mangrove_wall_sign",
                "mangrove_wood", "mud", "mud_brick_slab", "mud_brick_stairs", "mud_brick_wall", "mud_bricks", "muddy_mangrove_roots", "ochre_froglight",
                "packed_mud", "pearlescent_froglight", "potted_mangrove_propagule", "reinforced_deepslate", "sculk", "sculk_catalyst", "sculk_shrieker", "sculk_vein",
                "stripped_mangrove_log", "stripped_mangrove_wood", "verdant_froglight"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1180PlatformImpl.applyItemsMap(map);
        putSame(map,
                "acacia_chest_boat", "allay_spawn_egg", "birch_chest_boat", "dark_oak_chest_boat", "disc_fragment_5", "echo_shard", "frog_spawn_egg", "frogspawn",
                "goat_horn", "jungle_chest_boat", "mangrove_boat", "mangrove_button", "mangrove_chest_boat", "mangrove_door", "mangrove_fence", "mangrove_fence_gate",
                "mangrove_leaves", "mangrove_log", "mangrove_planks", "mangrove_pressure_plate", "mangrove_propagule", "mangrove_roots", "mangrove_sign", "mangrove_slab",
                "mangrove_stairs", "mangrove_trapdoor", "mangrove_wood", "mud", "mud_brick_slab", "mud_brick_stairs", "mud_brick_wall", "mud_bricks",
                "muddy_mangrove_roots", "music_disc_5", "oak_chest_boat", "ochre_froglight", "packed_mud", "pearlescent_froglight", "recovery_compass", "reinforced_deepslate",
                "sculk", "sculk_catalyst", "sculk_shrieker", "sculk_vein", "spruce_chest_boat", "stripped_mangrove_log", "stripped_mangrove_wood", "tadpole_bucket",
                "tadpole_spawn_egg", "verdant_froglight", "warden_spawn_egg"
        );
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyEntitiesMap(map);
        putSame(map, "allay", "chest_boat", "frog", "tadpole", "warden");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1180PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.froglight.break", "block.froglight.fall", "block.froglight.hit", "block.froglight.place", "block.froglight.step", "block.frogspawn.break", "block.frogspawn.fall", "block.frogspawn.hatch",
                "block.frogspawn.hit", "block.frogspawn.place", "block.frogspawn.step", "block.mangrove_roots.break", "block.mangrove_roots.fall", "block.mangrove_roots.hit", "block.mangrove_roots.place", "block.mangrove_roots.step",
                "block.mud.break", "block.mud.fall", "block.mud.hit", "block.mud.place", "block.mud.step", "block.mud_bricks.break", "block.mud_bricks.fall", "block.mud_bricks.hit",
                "block.mud_bricks.place", "block.mud_bricks.step", "block.muddy_mangrove_roots.break", "block.muddy_mangrove_roots.fall", "block.muddy_mangrove_roots.hit", "block.muddy_mangrove_roots.place", "block.muddy_mangrove_roots.step", "block.packed_mud.break",
                "block.packed_mud.fall", "block.packed_mud.hit", "block.packed_mud.place", "block.packed_mud.step", "block.sculk.break", "block.sculk.charge", "block.sculk.fall", "block.sculk.hit",
                "block.sculk.place", "block.sculk.spread", "block.sculk.step", "block.sculk_catalyst.bloom", "block.sculk_catalyst.break", "block.sculk_catalyst.fall", "block.sculk_catalyst.hit", "block.sculk_catalyst.place",
                "block.sculk_catalyst.step", "block.sculk_shrieker.break", "block.sculk_shrieker.fall", "block.sculk_shrieker.hit", "block.sculk_shrieker.place", "block.sculk_shrieker.shriek", "block.sculk_shrieker.step", "block.sculk_vein.break",
                "block.sculk_vein.fall", "block.sculk_vein.hit", "block.sculk_vein.place", "block.sculk_vein.step", "entity.allay.ambient_with_item", "entity.allay.ambient_without_item", "entity.allay.death", "entity.allay.hurt",
                "entity.allay.item_given", "entity.allay.item_taken", "entity.allay.item_thrown", "entity.frog.ambient", "entity.frog.death", "entity.frog.eat", "entity.frog.hurt", "entity.frog.lay_spawn",
                "entity.frog.long_jump", "entity.frog.step", "entity.frog.tongue", "entity.goat.horn_break", "entity.goat.screaming.horn_break", "entity.parrot.imitate.warden", "entity.tadpole.death", "entity.tadpole.flop",
                "entity.tadpole.grow_up", "entity.tadpole.hurt", "entity.warden.agitated", "entity.warden.ambient", "entity.warden.angry", "entity.warden.attack_impact", "entity.warden.death", "entity.warden.dig",
                "entity.warden.emerge", "entity.warden.heartbeat", "entity.warden.hurt", "entity.warden.listening", "entity.warden.listening_angry", "entity.warden.nearby_close", "entity.warden.nearby_closer", "entity.warden.nearby_closest",
                "entity.warden.roar", "entity.warden.sniff", "entity.warden.sonic_boom", "entity.warden.sonic_charge"
        );
        putSame(map,
                "entity.warden.step", "entity.warden.tendril_clicks", "item.bucket.empty_tadpole", "item.bucket.fill_tadpole", "item.goat_horn.play", "item.goat_horn.sound.0", "item.goat_horn.sound.1", "item.goat_horn.sound.2",
                "item.goat_horn.sound.3", "item.goat_horn.sound.4", "item.goat_horn.sound.5", "item.goat_horn.sound.6", "item.goat_horn.sound.7", "music.overworld.deep_dark", "music.overworld.old_growth_taiga", "music.overworld.swamp",
                "music_disc.5"
        );
        map.put("music.overworld.jungle_and_forest", "music.overworld.forest");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1180PlatformImpl.applyParticlesMap(map);
        putSame(map, "sculk_charge", "sculk_charge_pop", "sculk_soul", "shriek", "sonic_boom");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/frogspawn", "blocks/mangrove_button", "blocks/mangrove_door", "blocks/mangrove_fence", "blocks/mangrove_fence_gate", "blocks/mangrove_leaves", "blocks/mangrove_log", "blocks/mangrove_planks",
                "blocks/mangrove_pressure_plate", "blocks/mangrove_propagule", "blocks/mangrove_roots", "blocks/mangrove_sign", "blocks/mangrove_slab", "blocks/mangrove_stairs", "blocks/mangrove_trapdoor", "blocks/mangrove_wood",
                "blocks/mud", "blocks/mud_brick_slab", "blocks/mud_brick_stairs", "blocks/mud_brick_wall", "blocks/mud_bricks", "blocks/muddy_mangrove_roots", "blocks/ochre_froglight", "blocks/packed_mud",
                "blocks/pearlescent_froglight", "blocks/potted_mangrove_propagule", "blocks/reinforced_deepslate", "blocks/sculk", "blocks/sculk_catalyst", "blocks/sculk_shrieker", "blocks/sculk_vein", "blocks/stripped_mangrove_log",
                "blocks/stripped_mangrove_wood", "blocks/verdant_froglight", "chests/ancient_city", "chests/ancient_city_ice_box", "entities/allay", "entities/frog", "entities/tadpole", "entities/warden"
        );
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1180PlatformImpl.applyBiomesMap(map);
        putSame(map, "deep_dark", "mangrove_swamp");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1180PlatformImpl.applyDecorationsMap(map);
        putSame(map, "disk_grass", "mangrove_checked", "sculk_patch_ancient_city", "sculk_patch_deep_dark", "sculk_vein", "tall_mangrove_checked", "trees_mangrove");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1162PlatformImpl.applyStructuresMap(map);
        putSame(map, "ancient_city");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1180PlatformImpl.applyCommandsMap(map);
        putSame(map, "place");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyDataMap(map);
        putSame(map,
                "acacia_leaves/waterlogged", "azalea_leaves/waterlogged", "birch_leaves/waterlogged", "dark_oak_leaves/waterlogged", "flowering_azalea_leaves/waterlogged", "jungle_leaves/waterlogged", "mangrove_button/face", "mangrove_button/facing",
                "mangrove_button/powered", "mangrove_door/facing", "mangrove_door/half", "mangrove_door/hinge", "mangrove_door/open", "mangrove_door/powered", "mangrove_fence/east", "mangrove_fence/north",
                "mangrove_fence/south", "mangrove_fence/waterlogged", "mangrove_fence/west", "mangrove_fence_gate/facing", "mangrove_fence_gate/in_wall", "mangrove_fence_gate/open", "mangrove_fence_gate/powered", "mangrove_leaves/distance",
                "mangrove_leaves/persistent", "mangrove_leaves/waterlogged", "mangrove_log/axis", "mangrove_pressure_plate/powered", "mangrove_propagule/age", "mangrove_propagule/hanging", "mangrove_propagule/stage", "mangrove_propagule/waterlogged",
                "mangrove_roots/waterlogged", "mangrove_sign/rotation", "mangrove_sign/waterlogged", "mangrove_slab/type", "mangrove_slab/waterlogged", "mangrove_stairs/facing", "mangrove_stairs/half", "mangrove_stairs/shape",
                "mangrove_stairs/waterlogged", "mangrove_trapdoor/facing", "mangrove_trapdoor/half", "mangrove_trapdoor/open", "mangrove_trapdoor/powered", "mangrove_trapdoor/waterlogged", "mangrove_wall_sign/facing", "mangrove_wall_sign/waterlogged",
                "mangrove_wood/axis", "mud_brick_slab/type", "mud_brick_slab/waterlogged", "mud_brick_stairs/facing", "mud_brick_stairs/half", "mud_brick_stairs/shape", "mud_brick_stairs/waterlogged", "mud_brick_wall/east",
                "mud_brick_wall/north", "mud_brick_wall/south", "mud_brick_wall/up", "mud_brick_wall/waterlogged", "mud_brick_wall/west", "muddy_mangrove_roots/axis", "oak_leaves/waterlogged", "ochre_froglight/axis",
                "pearlescent_froglight/axis", "sculk_catalyst/bloom", "sculk_shrieker/can_summon", "sculk_shrieker/shrieking", "sculk_shrieker/waterlogged", "sculk_vein/down", "sculk_vein/east", "sculk_vein/north",
                "sculk_vein/south", "sculk_vein/up", "sculk_vein/waterlogged", "sculk_vein/west", "spruce_leaves/waterlogged", "stripped_mangrove_log/axis", "stripped_mangrove_wood/axis", "verdant_froglight/axis"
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

    static class BlocksImpl extends Minecraft1170PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> frogspawn() {
            return get("frogspawn");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveButton() {
            return get("mangrove_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveDoor() {
            return get("mangrove_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveFence() {
            return get("mangrove_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveFenceGate() {
            return get("mangrove_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveLeaves() {
            return get("mangrove_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveLog() {
            return get("mangrove_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangrovePlanks() {
            return get("mangrove_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangrovePressurePlate() {
            return get("mangrove_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangrovePropagule() {
            return get("mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveRoots() {
            return get("mangrove_roots");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveSign() {
            return get("mangrove_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveSlab() {
            return get("mangrove_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveStairs() {
            return get("mangrove_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveTrapdoor() {
            return get("mangrove_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveWallSign() {
            return get("mangrove_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveWood() {
            return get("mangrove_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mud() {
            return get("mud");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mudBrickSlab() {
            return get("mud_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mudBrickStairs() {
            return get("mud_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mudBrickWall() {
            return get("mud_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mudBricks() {
            return get("mud_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> muddyMangroveRoots() {
            return get("muddy_mangrove_roots");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ochreFroglight() {
            return get("ochre_froglight");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedMud() {
            return get("packed_mud");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pearlescentFroglight() {
            return get("pearlescent_froglight");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedMangrovePropagule() {
            return get("potted_mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> reinforcedDeepslate() {
            return get("reinforced_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sculk() {
            return get("sculk");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sculkCatalyst() {
            return get("sculk_catalyst");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sculkShrieker() {
            return get("sculk_shrieker");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sculkVein() {
            return get("sculk_vein");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedMangroveLog() {
            return get("stripped_mangrove_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedMangroveWood() {
            return get("stripped_mangrove_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> verdantFroglight() {
            return get("verdant_froglight");
        }

    }

    static class ItemsImpl extends Minecraft1180PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaChestBoat() {
            return get("acacia_chest_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> allaySpawnEgg() {
            return get("allay_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchChestBoat() {
            return get("birch_chest_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakChestBoat() {
            return get("dark_oak_chest_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> discFragment5() {
            return get("disc_fragment_5");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> echoShard() {
            return get("echo_shard");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> frogSpawnEgg() {
            return get("frog_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> frogspawn() {
            return get("frogspawn");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goatHorn() {
            return get("goat_horn");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleChestBoat() {
            return get("jungle_chest_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveBoat() {
            return get("mangrove_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveButton() {
            return get("mangrove_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveChestBoat() {
            return get("mangrove_chest_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveDoor() {
            return get("mangrove_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveFence() {
            return get("mangrove_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveFenceGate() {
            return get("mangrove_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveLeaves() {
            return get("mangrove_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveLog() {
            return get("mangrove_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangrovePlanks() {
            return get("mangrove_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangrovePressurePlate() {
            return get("mangrove_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangrovePropagule() {
            return get("mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveRoots() {
            return get("mangrove_roots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveSign() {
            return get("mangrove_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveSlab() {
            return get("mangrove_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveStairs() {
            return get("mangrove_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveTrapdoor() {
            return get("mangrove_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveWood() {
            return get("mangrove_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mud() {
            return get("mud");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mudBrickSlab() {
            return get("mud_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mudBrickStairs() {
            return get("mud_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mudBrickWall() {
            return get("mud_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mudBricks() {
            return get("mud_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> muddyMangroveRoots() {
            return get("muddy_mangrove_roots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDisc5() {
            return get("music_disc_5");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakChestBoat() {
            return get("oak_chest_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ochreFroglight() {
            return get("ochre_froglight");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedMud() {
            return get("packed_mud");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pearlescentFroglight() {
            return get("pearlescent_froglight");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> recoveryCompass() {
            return get("recovery_compass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> reinforcedDeepslate() {
            return get("reinforced_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sculk() {
            return get("sculk");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sculkCatalyst() {
            return get("sculk_catalyst");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sculkShrieker() {
            return get("sculk_shrieker");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sculkVein() {
            return get("sculk_vein");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceChestBoat() {
            return get("spruce_chest_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedMangroveLog() {
            return get("stripped_mangrove_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedMangroveWood() {
            return get("stripped_mangrove_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tadpoleBucket() {
            return get("tadpole_bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tadpoleSpawnEgg() {
            return get("tadpole_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> verdantFroglight() {
            return get("verdant_froglight");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wardenSpawnEgg() {
            return get("warden_spawn_egg");
        }

    }

    static class EntitiesImpl extends Minecraft1170PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> allay() {
            return get("allay");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> chestBoat() {
            return get("chest_boat");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> frog() {
            return get("frog");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> tadpole() {
            return get("tadpole");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> warden() {
            return get("warden");
        }

    }

    static class SoundsImpl extends Minecraft1180PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFroglightBreak() {
            return get("block.froglight.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFroglightFall() {
            return get("block.froglight.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFroglightHit() {
            return get("block.froglight.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFroglightPlace() {
            return get("block.froglight.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFroglightStep() {
            return get("block.froglight.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrogspawnBreak() {
            return get("block.frogspawn.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrogspawnFall() {
            return get("block.frogspawn.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrogspawnHatch() {
            return get("block.frogspawn.hatch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrogspawnHit() {
            return get("block.frogspawn.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrogspawnPlace() {
            return get("block.frogspawn.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFrogspawnStep() {
            return get("block.frogspawn.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMangroveRootsBreak() {
            return get("block.mangrove_roots.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMangroveRootsFall() {
            return get("block.mangrove_roots.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMangroveRootsHit() {
            return get("block.mangrove_roots.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMangroveRootsPlace() {
            return get("block.mangrove_roots.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMangroveRootsStep() {
            return get("block.mangrove_roots.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMudBreak() {
            return get("block.mud.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMudFall() {
            return get("block.mud.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMudHit() {
            return get("block.mud.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMudPlace() {
            return get("block.mud.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMudStep() {
            return get("block.mud.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMudBricksBreak() {
            return get("block.mud_bricks.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMudBricksFall() {
            return get("block.mud_bricks.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMudBricksHit() {
            return get("block.mud_bricks.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMudBricksPlace() {
            return get("block.mud_bricks.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMudBricksStep() {
            return get("block.mud_bricks.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsBreak() {
            return get("block.muddy_mangrove_roots.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsFall() {
            return get("block.muddy_mangrove_roots.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsHit() {
            return get("block.muddy_mangrove_roots.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsPlace() {
            return get("block.muddy_mangrove_roots.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsStep() {
            return get("block.muddy_mangrove_roots.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPackedMudBreak() {
            return get("block.packed_mud.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPackedMudFall() {
            return get("block.packed_mud.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPackedMudHit() {
            return get("block.packed_mud.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPackedMudPlace() {
            return get("block.packed_mud.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPackedMudStep() {
            return get("block.packed_mud.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkBreak() {
            return get("block.sculk.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkCharge() {
            return get("block.sculk.charge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkFall() {
            return get("block.sculk.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkHit() {
            return get("block.sculk.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkPlace() {
            return get("block.sculk.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkSpread() {
            return get("block.sculk.spread");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkStep() {
            return get("block.sculk.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkCatalystBloom() {
            return get("block.sculk_catalyst.bloom");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkCatalystBreak() {
            return get("block.sculk_catalyst.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkCatalystFall() {
            return get("block.sculk_catalyst.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkCatalystHit() {
            return get("block.sculk_catalyst.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkCatalystPlace() {
            return get("block.sculk_catalyst.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkCatalystStep() {
            return get("block.sculk_catalyst.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkShriekerBreak() {
            return get("block.sculk_shrieker.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkShriekerFall() {
            return get("block.sculk_shrieker.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkShriekerHit() {
            return get("block.sculk_shrieker.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkShriekerPlace() {
            return get("block.sculk_shrieker.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkShriekerShriek() {
            return get("block.sculk_shrieker.shriek");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkShriekerStep() {
            return get("block.sculk_shrieker.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkVeinBreak() {
            return get("block.sculk_vein.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkVeinFall() {
            return get("block.sculk_vein.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkVeinHit() {
            return get("block.sculk_vein.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkVeinPlace() {
            return get("block.sculk_vein.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkVeinStep() {
            return get("block.sculk_vein.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAllayAmbientWithItem() {
            return get("entity.allay.ambient_with_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAllayAmbientWithoutItem() {
            return get("entity.allay.ambient_without_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAllayDeath() {
            return get("entity.allay.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAllayHurt() {
            return get("entity.allay.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAllayItemGiven() {
            return get("entity.allay.item_given");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAllayItemTaken() {
            return get("entity.allay.item_taken");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAllayItemThrown() {
            return get("entity.allay.item_thrown");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrogAmbient() {
            return get("entity.frog.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrogDeath() {
            return get("entity.frog.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrogEat() {
            return get("entity.frog.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrogHurt() {
            return get("entity.frog.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrogLaySpawn() {
            return get("entity.frog.lay_spawn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrogLongJump() {
            return get("entity.frog.long_jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrogStep() {
            return get("entity.frog.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityFrogTongue() {
            return get("entity.frog.tongue");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatHornBreak() {
            return get("entity.goat.horn_break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatScreamingHornBreak() {
            return get("entity.goat.screaming.horn_break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateWarden() {
            return get("entity.parrot.imitate.warden");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTadpoleDeath() {
            return get("entity.tadpole.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTadpoleFlop() {
            return get("entity.tadpole.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTadpoleGrowUp() {
            return get("entity.tadpole.grow_up");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityTadpoleHurt() {
            return get("entity.tadpole.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenAgitated() {
            return get("entity.warden.agitated");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenAmbient() {
            return get("entity.warden.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenAngry() {
            return get("entity.warden.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenAttackImpact() {
            return get("entity.warden.attack_impact");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenDeath() {
            return get("entity.warden.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenDig() {
            return get("entity.warden.dig");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenEmerge() {
            return get("entity.warden.emerge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenHeartbeat() {
            return get("entity.warden.heartbeat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenHurt() {
            return get("entity.warden.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenListening() {
            return get("entity.warden.listening");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenListeningAngry() {
            return get("entity.warden.listening_angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenNearbyClose() {
            return get("entity.warden.nearby_close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenNearbyCloser() {
            return get("entity.warden.nearby_closer");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenNearbyClosest() {
            return get("entity.warden.nearby_closest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenRoar() {
            return get("entity.warden.roar");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenSniff() {
            return get("entity.warden.sniff");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenSonicBoom() {
            return get("entity.warden.sonic_boom");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenSonicCharge() {
            return get("entity.warden.sonic_charge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenStep() {
            return get("entity.warden.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWardenTendrilClicks() {
            return get("entity.warden.tendril_clicks");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketEmptyTadpole() {
            return get("item.bucket.empty_tadpole");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketFillTadpole() {
            return get("item.bucket.fill_tadpole");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoatHornPlay() {
            return get("item.goat_horn.play");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoatHornSound0() {
            return get("item.goat_horn.sound.0");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoatHornSound1() {
            return get("item.goat_horn.sound.1");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoatHornSound2() {
            return get("item.goat_horn.sound.2");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoatHornSound3() {
            return get("item.goat_horn.sound.3");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoatHornSound4() {
            return get("item.goat_horn.sound.4");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoatHornSound5() {
            return get("item.goat_horn.sound.5");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoatHornSound6() {
            return get("item.goat_horn.sound.6");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoatHornSound7() {
            return get("item.goat_horn.sound.7");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldDeepDark() {
            return get("music.overworld.deep_dark");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldJungleAndForest() {
            return get("music.overworld.forest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldOldGrowthTaiga() {
            return get("music.overworld.old_growth_taiga");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldSwamp() {
            return get("music.overworld.swamp");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDisc5() {
            return get("music_disc.5");
        }

    }

    static class ParticlesImpl extends Minecraft1180PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sculkCharge() {
            return get("sculk_charge");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sculkChargePop() {
            return get("sculk_charge_pop");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sculkSoul() {
            return get("sculk_soul");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> shriek() {
            return get("shriek");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sonicBoom() {
            return get("sonic_boom");
        }

    }

    static class LootsImpl extends Minecraft1170PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFrogspawn() {
            return get("blocks/frogspawn");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveButton() {
            return get("blocks/mangrove_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveDoor() {
            return get("blocks/mangrove_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveFence() {
            return get("blocks/mangrove_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveFenceGate() {
            return get("blocks/mangrove_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveLeaves() {
            return get("blocks/mangrove_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveLog() {
            return get("blocks/mangrove_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangrovePlanks() {
            return get("blocks/mangrove_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangrovePressurePlate() {
            return get("blocks/mangrove_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangrovePropagule() {
            return get("blocks/mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveRoots() {
            return get("blocks/mangrove_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveSign() {
            return get("blocks/mangrove_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveSlab() {
            return get("blocks/mangrove_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveStairs() {
            return get("blocks/mangrove_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveTrapdoor() {
            return get("blocks/mangrove_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMangroveWood() {
            return get("blocks/mangrove_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMud() {
            return get("blocks/mud");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMudBrickSlab() {
            return get("blocks/mud_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMudBrickStairs() {
            return get("blocks/mud_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMudBrickWall() {
            return get("blocks/mud_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMudBricks() {
            return get("blocks/mud_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMuddyMangroveRoots() {
            return get("blocks/muddy_mangrove_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOchreFroglight() {
            return get("blocks/ochre_froglight");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPackedMud() {
            return get("blocks/packed_mud");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPearlescentFroglight() {
            return get("blocks/pearlescent_froglight");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedMangrovePropagule() {
            return get("blocks/potted_mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksReinforcedDeepslate() {
            return get("blocks/reinforced_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSculk() {
            return get("blocks/sculk");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSculkCatalyst() {
            return get("blocks/sculk_catalyst");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSculkShrieker() {
            return get("blocks/sculk_shrieker");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSculkVein() {
            return get("blocks/sculk_vein");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedMangroveLog() {
            return get("blocks/stripped_mangrove_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedMangroveWood() {
            return get("blocks/stripped_mangrove_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksVerdantFroglight() {
            return get("blocks/verdant_froglight");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsAncientCity() {
            return get("chests/ancient_city");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsAncientCityIceBox() {
            return get("chests/ancient_city_ice_box");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesAllay() {
            return get("entities/allay");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesFrog() {
            return get("entities/frog");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesTadpole() {
            return get("entities/tadpole");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesWarden() {
            return get("entities/warden");
        }

    }

    static class BiomesImpl extends Minecraft1180PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> deepDark() {
            return get("deep_dark");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> mangroveSwamp() {
            return get("mangrove_swamp");
        }

    }

    static class DecorationsImpl extends Minecraft1180PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> diskGrass() {
            return get("disk_grass");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> mangroveChecked() {
            return get("mangrove_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> sculkPatchAncientCity() {
            return get("sculk_patch_ancient_city");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> sculkPatchDeepDark() {
            return get("sculk_patch_deep_dark");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> sculkVein() {
            return get("sculk_vein");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> tallMangroveChecked() {
            return get("tall_mangrove_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesMangrove() {
            return get("trees_mangrove");
        }

    }

    static class StructuresImpl extends Minecraft1162PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ancientCity() {
            return get("ancient_city");
        }

    }

    static class CommandsImpl extends Minecraft1182PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> place() {
            return get("place");
        }

    }

    static class PropertiesImpl extends Minecraft1170PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesWaterlogged() {
            return getConstrained("acacia_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesWaterlogged() {
            return getConstrained("azalea_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesWaterlogged() {
            return getConstrained("birch_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesWaterlogged() {
            return getConstrained("dark_oak_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesWaterlogged() {
            return getConstrained("flowering_azalea_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesWaterlogged() {
            return getConstrained("jungle_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonFace() {
            return getConstrained("mangrove_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonFacing() {
            return getConstrained("mangrove_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonPowered() {
            return getConstrained("mangrove_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorFacing() {
            return getConstrained("mangrove_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorHalf() {
            return getConstrained("mangrove_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorHinge() {
            return getConstrained("mangrove_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorOpen() {
            return getConstrained("mangrove_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorPowered() {
            return getConstrained("mangrove_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceEast() {
            return getConstrained("mangrove_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceNorth() {
            return getConstrained("mangrove_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceSouth() {
            return getConstrained("mangrove_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceWaterlogged() {
            return getConstrained("mangrove_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceWest() {
            return getConstrained("mangrove_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateFacing() {
            return getConstrained("mangrove_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateInWall() {
            return getConstrained("mangrove_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateOpen() {
            return getConstrained("mangrove_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGatePowered() {
            return getConstrained("mangrove_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesDistance() {
            return getConstrained("mangrove_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesPersistent() {
            return getConstrained("mangrove_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesWaterlogged() {
            return getConstrained("mangrove_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLogAxis() {
            return getConstrained("mangrove_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePressurePlatePowered() {
            return getConstrained("mangrove_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleAge() {
            return getConstrained("mangrove_propagule/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleHanging() {
            return getConstrained("mangrove_propagule/hanging");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleStage() {
            return getConstrained("mangrove_propagule/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleWaterlogged() {
            return getConstrained("mangrove_propagule/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveRootsWaterlogged() {
            return getConstrained("mangrove_roots/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSignRotation() {
            return getConstrained("mangrove_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSignWaterlogged() {
            return getConstrained("mangrove_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSlabType() {
            return getConstrained("mangrove_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSlabWaterlogged() {
            return getConstrained("mangrove_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsFacing() {
            return getConstrained("mangrove_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsHalf() {
            return getConstrained("mangrove_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsShape() {
            return getConstrained("mangrove_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsWaterlogged() {
            return getConstrained("mangrove_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorFacing() {
            return getConstrained("mangrove_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorHalf() {
            return getConstrained("mangrove_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorOpen() {
            return getConstrained("mangrove_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorPowered() {
            return getConstrained("mangrove_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorWaterlogged() {
            return getConstrained("mangrove_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallSignFacing() {
            return getConstrained("mangrove_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallSignWaterlogged() {
            return getConstrained("mangrove_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWoodAxis() {
            return getConstrained("mangrove_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickSlabType() {
            return getConstrained("mud_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickSlabWaterlogged() {
            return getConstrained("mud_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsFacing() {
            return getConstrained("mud_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsHalf() {
            return getConstrained("mud_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsShape() {
            return getConstrained("mud_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsWaterlogged() {
            return getConstrained("mud_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallEast() {
            return getConstrained("mud_brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallNorth() {
            return getConstrained("mud_brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallSouth() {
            return getConstrained("mud_brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallUp() {
            return getConstrained("mud_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallWaterlogged() {
            return getConstrained("mud_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallWest() {
            return getConstrained("mud_brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> muddyMangroveRootsAxis() {
            return getConstrained("muddy_mangrove_roots/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesWaterlogged() {
            return getConstrained("oak_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ochreFroglightAxis() {
            return getConstrained("ochre_froglight/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pearlescentFroglightAxis() {
            return getConstrained("pearlescent_froglight/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkCatalystBloom() {
            return getConstrained("sculk_catalyst/bloom");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerCanSummon() {
            return getConstrained("sculk_shrieker/can_summon");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerShrieking() {
            return getConstrained("sculk_shrieker/shrieking");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerWaterlogged() {
            return getConstrained("sculk_shrieker/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinDown() {
            return getConstrained("sculk_vein/down");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinEast() {
            return getConstrained("sculk_vein/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinNorth() {
            return getConstrained("sculk_vein/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinSouth() {
            return getConstrained("sculk_vein/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinUp() {
            return getConstrained("sculk_vein/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinWaterlogged() {
            return getConstrained("sculk_vein/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinWest() {
            return getConstrained("sculk_vein/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesWaterlogged() {
            return getConstrained("spruce_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedMangroveLogAxis() {
            return getConstrained("stripped_mangrove_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedMangroveWoodAxis() {
            return getConstrained("stripped_mangrove_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> verdantFroglightAxis() {
            return getConstrained("verdant_froglight/axis");
        }

    }

    static class ShadersImpl extends Minecraft1170PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityTranslucentEmissive() {
            return get("shaders/core/rendertype_entity_translucent_emissive");
        }

    }

    static class ImagesImpl extends Minecraft1180PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockFrogspawn() {
            return get("textures/block/frogspawn.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangroveDoorBottom() {
            return get("textures/block/mangrove_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangroveDoorTop() {
            return get("textures/block/mangrove_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangroveLeaves() {
            return get("textures/block/mangrove_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangroveLog() {
            return get("textures/block/mangrove_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangroveLogTop() {
            return get("textures/block/mangrove_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangrovePlanks() {
            return get("textures/block/mangrove_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangrovePropagule() {
            return get("textures/block/mangrove_propagule.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangrovePropaguleHanging() {
            return get("textures/block/mangrove_propagule_hanging.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangroveRootsSide() {
            return get("textures/block/mangrove_roots_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangroveRootsTop() {
            return get("textures/block/mangrove_roots_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockMangroveTrapdoor() {
            return get("textures/block/mangrove_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blockMud() {
            return get("textures/block/mud.png");
        }

        @Override
        public @Nullable Resource<Image> blockMudBricks() {
            return get("textures/block/mud_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockMuddyMangroveRootsSide() {
            return get("textures/block/muddy_mangrove_roots_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockMuddyMangroveRootsTop() {
            return get("textures/block/muddy_mangrove_roots_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockOchreFroglightSide() {
            return get("textures/block/ochre_froglight_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockOchreFroglightTop() {
            return get("textures/block/ochre_froglight_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPackedMud() {
            return get("textures/block/packed_mud.png");
        }

        @Override
        public @Nullable Resource<Image> blockPearlescentFroglightSide() {
            return get("textures/block/pearlescent_froglight_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockPearlescentFroglightTop() {
            return get("textures/block/pearlescent_froglight_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockReinforcedDeepslateBottom() {
            return get("textures/block/reinforced_deepslate_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockReinforcedDeepslateSide() {
            return get("textures/block/reinforced_deepslate_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockReinforcedDeepslateTop() {
            return get("textures/block/reinforced_deepslate_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculk() {
            return get("textures/block/sculk.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkCatalystBottom() {
            return get("textures/block/sculk_catalyst_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkCatalystSide() {
            return get("textures/block/sculk_catalyst_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkCatalystSideBloom() {
            return get("textures/block/sculk_catalyst_side_bloom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkCatalystTop() {
            return get("textures/block/sculk_catalyst_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkCatalystTopBloom() {
            return get("textures/block/sculk_catalyst_top_bloom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkShriekerBottom() {
            return get("textures/block/sculk_shrieker_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkShriekerCanSummonInnerTop() {
            return get("textures/block/sculk_shrieker_can_summon_inner_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkShriekerInnerTop() {
            return get("textures/block/sculk_shrieker_inner_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkShriekerSide() {
            return get("textures/block/sculk_shrieker_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkShriekerTop() {
            return get("textures/block/sculk_shrieker_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkVein() {
            return get("textures/block/sculk_vein.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedMangroveLog() {
            return get("textures/block/stripped_mangrove_log.png");
        }

        @Override
        public @Nullable Resource<Image> blockStrippedMangroveLogTop() {
            return get("textures/block/stripped_mangrove_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockVerdantFroglightSide() {
            return get("textures/block/verdant_froglight_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockVerdantFroglightTop() {
            return get("textures/block/verdant_froglight_top.png");
        }

        @Override
        public @Nullable Resource<Image> entityAllayAllay() {
            return get("textures/entity/allay/allay.png");
        }

        @Override
        public @Nullable Resource<Image> entityBoatMangrove() {
            return get("textures/entity/boat/mangrove.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatAcacia() {
            return get("textures/entity/chest_boat/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatBirch() {
            return get("textures/entity/chest_boat/birch.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatDarkOak() {
            return get("textures/entity/chest_boat/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatJungle() {
            return get("textures/entity/chest_boat/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatMangrove() {
            return get("textures/entity/chest_boat/mangrove.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatOak() {
            return get("textures/entity/chest_boat/oak.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatSpruce() {
            return get("textures/entity/chest_boat/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> entityFrogColdFrog() {
            return get("textures/entity/frog/cold_frog.png");
        }

        @Override
        public @Nullable Resource<Image> entityFrogTemperateFrog() {
            return get("textures/entity/frog/temperate_frog.png");
        }

        @Override
        public @Nullable Resource<Image> entityFrogWarmFrog() {
            return get("textures/entity/frog/warm_frog.png");
        }

        @Override
        public @Nullable Resource<Image> entitySignsMangrove() {
            return get("textures/entity/signs/mangrove.png");
        }

        @Override
        public @Nullable Resource<Image> entityTadpoleTadpole() {
            return get("textures/entity/tadpole/tadpole.png");
        }

        @Override
        public @Nullable Resource<Image> entityWardenWarden() {
            return get("textures/entity/warden/warden.png");
        }

        @Override
        public @Nullable Resource<Image> entityWardenWardenBioluminescentLayer() {
            return get("textures/entity/warden/warden_bioluminescent_layer.png");
        }

        @Override
        public @Nullable Resource<Image> entityWardenWardenHeart() {
            return get("textures/entity/warden/warden_heart.png");
        }

        @Override
        public @Nullable Resource<Image> entityWardenWardenPulsatingSpots1() {
            return get("textures/entity/warden/warden_pulsating_spots_1.png");
        }

        @Override
        public @Nullable Resource<Image> entityWardenWardenPulsatingSpots2() {
            return get("textures/entity/warden/warden_pulsating_spots_2.png");
        }

        @Override
        public @Nullable Resource<Image> itemAcaciaChestBoat() {
            return get("textures/item/acacia_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemBirchChestBoat() {
            return get("textures/item/birch_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemDarkOakChestBoat() {
            return get("textures/item/dark_oak_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemDiscFragment5() {
            return get("textures/item/disc_fragment_5.png");
        }

        @Override
        public @Nullable Resource<Image> itemEchoShard() {
            return get("textures/item/echo_shard.png");
        }

        @Override
        public @Nullable Resource<Image> itemGoatHorn() {
            return get("textures/item/goat_horn.png");
        }

        @Override
        public @Nullable Resource<Image> itemJungleChestBoat() {
            return get("textures/item/jungle_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemMangroveBoat() {
            return get("textures/item/mangrove_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemMangroveChestBoat() {
            return get("textures/item/mangrove_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemMangroveDoor() {
            return get("textures/item/mangrove_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemMangrovePropagule() {
            return get("textures/item/mangrove_propagule.png");
        }

        @Override
        public @Nullable Resource<Image> itemMangroveSign() {
            return get("textures/item/mangrove_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDisc5() {
            return get("textures/item/music_disc_5.png");
        }

        @Override
        public @Nullable Resource<Image> itemOakChestBoat() {
            return get("textures/item/oak_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass00() {
            return get("textures/item/recovery_compass_00.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass01() {
            return get("textures/item/recovery_compass_01.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass02() {
            return get("textures/item/recovery_compass_02.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass03() {
            return get("textures/item/recovery_compass_03.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass04() {
            return get("textures/item/recovery_compass_04.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass05() {
            return get("textures/item/recovery_compass_05.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass06() {
            return get("textures/item/recovery_compass_06.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass07() {
            return get("textures/item/recovery_compass_07.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass08() {
            return get("textures/item/recovery_compass_08.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass09() {
            return get("textures/item/recovery_compass_09.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass10() {
            return get("textures/item/recovery_compass_10.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass11() {
            return get("textures/item/recovery_compass_11.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass12() {
            return get("textures/item/recovery_compass_12.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass13() {
            return get("textures/item/recovery_compass_13.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass14() {
            return get("textures/item/recovery_compass_14.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass15() {
            return get("textures/item/recovery_compass_15.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass16() {
            return get("textures/item/recovery_compass_16.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass17() {
            return get("textures/item/recovery_compass_17.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass18() {
            return get("textures/item/recovery_compass_18.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass19() {
            return get("textures/item/recovery_compass_19.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass20() {
            return get("textures/item/recovery_compass_20.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass21() {
            return get("textures/item/recovery_compass_21.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass22() {
            return get("textures/item/recovery_compass_22.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass23() {
            return get("textures/item/recovery_compass_23.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass24() {
            return get("textures/item/recovery_compass_24.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass25() {
            return get("textures/item/recovery_compass_25.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass26() {
            return get("textures/item/recovery_compass_26.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass27() {
            return get("textures/item/recovery_compass_27.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass28() {
            return get("textures/item/recovery_compass_28.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass29() {
            return get("textures/item/recovery_compass_29.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass30() {
            return get("textures/item/recovery_compass_30.png");
        }

        @Override
        public @Nullable Resource<Image> itemRecoveryCompass31() {
            return get("textures/item/recovery_compass_31.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpruceChestBoat() {
            return get("textures/item/spruce_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemTadpoleBucket() {
            return get("textures/item/tadpole_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectDarkness() {
            return get("textures/mob_effect/darkness.png");
        }

        @Override
        public @Nullable Resource<Image> paintingEarth() {
            return get("textures/painting/earth.png");
        }

        @Override
        public @Nullable Resource<Image> paintingFire() {
            return get("textures/painting/fire.png");
        }

        @Override
        public @Nullable Resource<Image> paintingWater() {
            return get("textures/painting/water.png");
        }

        @Override
        public @Nullable Resource<Image> paintingWind() {
            return get("textures/painting/wind.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkCharge0() {
            return get("textures/particle/sculk_charge_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkCharge1() {
            return get("textures/particle/sculk_charge_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkCharge2() {
            return get("textures/particle/sculk_charge_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkCharge3() {
            return get("textures/particle/sculk_charge_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkCharge4() {
            return get("textures/particle/sculk_charge_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkCharge5() {
            return get("textures/particle/sculk_charge_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkCharge6() {
            return get("textures/particle/sculk_charge_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkChargePop0() {
            return get("textures/particle/sculk_charge_pop_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkChargePop1() {
            return get("textures/particle/sculk_charge_pop_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkChargePop2() {
            return get("textures/particle/sculk_charge_pop_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkChargePop3() {
            return get("textures/particle/sculk_charge_pop_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul0() {
            return get("textures/particle/sculk_soul_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul1() {
            return get("textures/particle/sculk_soul_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul10() {
            return get("textures/particle/sculk_soul_10.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul2() {
            return get("textures/particle/sculk_soul_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul3() {
            return get("textures/particle/sculk_soul_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul4() {
            return get("textures/particle/sculk_soul_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul5() {
            return get("textures/particle/sculk_soul_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul6() {
            return get("textures/particle/sculk_soul_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul7() {
            return get("textures/particle/sculk_soul_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul8() {
            return get("textures/particle/sculk_soul_8.png");
        }

        @Override
        public @Nullable Resource<Image> particleSculkSoul9() {
            return get("textures/particle/sculk_soul_9.png");
        }

        @Override
        public @Nullable Resource<Image> particleShriek() {
            return get("textures/particle/shriek.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom0() {
            return get("textures/particle/sonic_boom_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom1() {
            return get("textures/particle/sonic_boom_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom10() {
            return get("textures/particle/sonic_boom_10.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom11() {
            return get("textures/particle/sonic_boom_11.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom12() {
            return get("textures/particle/sonic_boom_12.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom13() {
            return get("textures/particle/sonic_boom_13.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom14() {
            return get("textures/particle/sonic_boom_14.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom15() {
            return get("textures/particle/sonic_boom_15.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom2() {
            return get("textures/particle/sonic_boom_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom3() {
            return get("textures/particle/sonic_boom_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom4() {
            return get("textures/particle/sonic_boom_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom5() {
            return get("textures/particle/sonic_boom_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom6() {
            return get("textures/particle/sonic_boom_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom7() {
            return get("textures/particle/sonic_boom_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom8() {
            return get("textures/particle/sonic_boom_8.png");
        }

        @Override
        public @Nullable Resource<Image> particleSonicBoom9() {
            return get("textures/particle/sonic_boom_9.png");
        }

    }

    static class ModelsImpl extends Minecraft1180PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorBottomLeft() {
            return get("models/block/acacia_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorBottomLeftOpen() {
            return get("models/block/acacia_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorBottomRight() {
            return get("models/block/acacia_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorBottomRightOpen() {
            return get("models/block/acacia_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorTopLeft() {
            return get("models/block/acacia_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorTopLeftOpen() {
            return get("models/block/acacia_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorTopRight() {
            return get("models/block/acacia_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockAcaciaDoorTopRightOpen() {
            return get("models/block/acacia_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorBottomLeft() {
            return get("models/block/birch_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorBottomLeftOpen() {
            return get("models/block/birch_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorBottomRight() {
            return get("models/block/birch_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorBottomRightOpen() {
            return get("models/block/birch_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorTopLeft() {
            return get("models/block/birch_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorTopLeftOpen() {
            return get("models/block/birch_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorTopRight() {
            return get("models/block/birch_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchDoorTopRightOpen() {
            return get("models/block/birch_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorBottomLeft() {
            return get("models/block/crimson_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorBottomLeftOpen() {
            return get("models/block/crimson_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorBottomRight() {
            return get("models/block/crimson_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorBottomRightOpen() {
            return get("models/block/crimson_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorTopLeft() {
            return get("models/block/crimson_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorTopLeftOpen() {
            return get("models/block/crimson_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorTopRight() {
            return get("models/block/crimson_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrimsonDoorTopRightOpen() {
            return get("models/block/crimson_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeNorthWestMirrored() {
            return get("models/block/cube_north_west_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeNorthWestMirroredAll() {
            return get("models/block/cube_north_west_mirrored_all.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorBottomLeft() {
            return get("models/block/dark_oak_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorBottomLeftOpen() {
            return get("models/block/dark_oak_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorBottomRight() {
            return get("models/block/dark_oak_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorBottomRightOpen() {
            return get("models/block/dark_oak_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorTopLeft() {
            return get("models/block/dark_oak_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorTopLeftOpen() {
            return get("models/block/dark_oak_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorTopRight() {
            return get("models/block/dark_oak_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockDarkOakDoorTopRightOpen() {
            return get("models/block/dark_oak_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockDoorBottomLeft() {
            return get("models/block/door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockDoorBottomLeftOpen() {
            return get("models/block/door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockDoorBottomRight() {
            return get("models/block/door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockDoorBottomRightOpen() {
            return get("models/block/door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockDoorTopLeft() {
            return get("models/block/door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockDoorTopLeftOpen() {
            return get("models/block/door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockDoorTopRight() {
            return get("models/block/door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockDoorTopRightOpen() {
            return get("models/block/door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockFrogspawn() {
            return get("models/block/frogspawn.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorBottomLeft() {
            return get("models/block/iron_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorBottomLeftOpen() {
            return get("models/block/iron_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorBottomRight() {
            return get("models/block/iron_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorBottomRightOpen() {
            return get("models/block/iron_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorTopLeft() {
            return get("models/block/iron_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorTopLeftOpen() {
            return get("models/block/iron_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorTopRight() {
            return get("models/block/iron_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockIronDoorTopRightOpen() {
            return get("models/block/iron_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorBottomLeft() {
            return get("models/block/jungle_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorBottomLeftOpen() {
            return get("models/block/jungle_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorBottomRight() {
            return get("models/block/jungle_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorBottomRightOpen() {
            return get("models/block/jungle_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorTopLeft() {
            return get("models/block/jungle_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorTopLeftOpen() {
            return get("models/block/jungle_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorTopRight() {
            return get("models/block/jungle_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleDoorTopRightOpen() {
            return get("models/block/jungle_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveButton() {
            return get("models/block/mangrove_button.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveButtonInventory() {
            return get("models/block/mangrove_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveButtonPressed() {
            return get("models/block/mangrove_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveDoorBottomLeft() {
            return get("models/block/mangrove_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveDoorBottomLeftOpen() {
            return get("models/block/mangrove_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveDoorBottomRight() {
            return get("models/block/mangrove_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveDoorBottomRightOpen() {
            return get("models/block/mangrove_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveDoorTopLeft() {
            return get("models/block/mangrove_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveDoorTopLeftOpen() {
            return get("models/block/mangrove_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveDoorTopRight() {
            return get("models/block/mangrove_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveDoorTopRightOpen() {
            return get("models/block/mangrove_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveFenceGate() {
            return get("models/block/mangrove_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveFenceGateOpen() {
            return get("models/block/mangrove_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveFenceGateWall() {
            return get("models/block/mangrove_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveFenceGateWallOpen() {
            return get("models/block/mangrove_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveFenceInventory() {
            return get("models/block/mangrove_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveFencePost() {
            return get("models/block/mangrove_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveFenceSide() {
            return get("models/block/mangrove_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveLeaves() {
            return get("models/block/mangrove_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveLog() {
            return get("models/block/mangrove_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveLogHorizontal() {
            return get("models/block/mangrove_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangrovePlanks() {
            return get("models/block/mangrove_planks.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangrovePressurePlate() {
            return get("models/block/mangrove_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangrovePressurePlateDown() {
            return get("models/block/mangrove_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangrovePropagule() {
            return get("models/block/mangrove_propagule.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangrovePropaguleHanging0() {
            return get("models/block/mangrove_propagule_hanging_0.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangrovePropaguleHanging1() {
            return get("models/block/mangrove_propagule_hanging_1.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangrovePropaguleHanging2() {
            return get("models/block/mangrove_propagule_hanging_2.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangrovePropaguleHanging3() {
            return get("models/block/mangrove_propagule_hanging_3.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangrovePropaguleHanging4() {
            return get("models/block/mangrove_propagule_hanging_4.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveRoots() {
            return get("models/block/mangrove_roots.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveSign() {
            return get("models/block/mangrove_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveSlab() {
            return get("models/block/mangrove_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveSlabTop() {
            return get("models/block/mangrove_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveStairs() {
            return get("models/block/mangrove_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveStairsInner() {
            return get("models/block/mangrove_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveStairsOuter() {
            return get("models/block/mangrove_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveTrapdoorBottom() {
            return get("models/block/mangrove_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveTrapdoorOpen() {
            return get("models/block/mangrove_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveTrapdoorTop() {
            return get("models/block/mangrove_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockMangroveWood() {
            return get("models/block/mangrove_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockMud() {
            return get("models/block/mud.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBrickSlab() {
            return get("models/block/mud_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBrickSlabTop() {
            return get("models/block/mud_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBrickStairs() {
            return get("models/block/mud_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBrickStairsInner() {
            return get("models/block/mud_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBrickStairsOuter() {
            return get("models/block/mud_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBrickWallInventory() {
            return get("models/block/mud_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBrickWallPost() {
            return get("models/block/mud_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBrickWallSide() {
            return get("models/block/mud_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBrickWallSideTall() {
            return get("models/block/mud_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBricks() {
            return get("models/block/mud_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockMudBricksNorthWestMirrored() {
            return get("models/block/mud_bricks_north_west_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> blockMuddyMangroveRoots() {
            return get("models/block/muddy_mangrove_roots.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorBottomLeft() {
            return get("models/block/oak_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorBottomLeftOpen() {
            return get("models/block/oak_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorBottomRight() {
            return get("models/block/oak_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorBottomRightOpen() {
            return get("models/block/oak_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorTopLeft() {
            return get("models/block/oak_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorTopLeftOpen() {
            return get("models/block/oak_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorTopRight() {
            return get("models/block/oak_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakDoorTopRightOpen() {
            return get("models/block/oak_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockOchreFroglight() {
            return get("models/block/ochre_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> blockOchreFroglightHorizontal() {
            return get("models/block/ochre_froglight_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockPackedMud() {
            return get("models/block/packed_mud.json");
        }

        @Override
        public @Nullable Resource<Model> blockPearlescentFroglight() {
            return get("models/block/pearlescent_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> blockPearlescentFroglightHorizontal() {
            return get("models/block/pearlescent_froglight_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedMangrovePropagule() {
            return get("models/block/potted_mangrove_propagule.json");
        }

        @Override
        public @Nullable Resource<Model> blockReinforcedDeepslate() {
            return get("models/block/reinforced_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> blockSculk() {
            return get("models/block/sculk.json");
        }

        @Override
        public @Nullable Resource<Model> blockSculkCatalyst() {
            return get("models/block/sculk_catalyst.json");
        }

        @Override
        public @Nullable Resource<Model> blockSculkCatalystBloom() {
            return get("models/block/sculk_catalyst_bloom.json");
        }

        @Override
        public @Nullable Resource<Model> blockSculkMirrored() {
            return get("models/block/sculk_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> blockSculkShrieker() {
            return get("models/block/sculk_shrieker.json");
        }

        @Override
        public @Nullable Resource<Model> blockSculkShriekerCanSummon() {
            return get("models/block/sculk_shrieker_can_summon.json");
        }

        @Override
        public @Nullable Resource<Model> blockSculkVein() {
            return get("models/block/sculk_vein.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorBottomLeft() {
            return get("models/block/spruce_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorBottomLeftOpen() {
            return get("models/block/spruce_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorBottomRight() {
            return get("models/block/spruce_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorBottomRightOpen() {
            return get("models/block/spruce_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorTopLeft() {
            return get("models/block/spruce_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorTopLeftOpen() {
            return get("models/block/spruce_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorTopRight() {
            return get("models/block/spruce_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceDoorTopRightOpen() {
            return get("models/block/spruce_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedMangroveLog() {
            return get("models/block/stripped_mangrove_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedMangroveLogHorizontal() {
            return get("models/block/stripped_mangrove_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockStrippedMangroveWood() {
            return get("models/block/stripped_mangrove_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateSculkShrieker() {
            return get("models/block/template_sculk_shrieker.json");
        }

        @Override
        public @Nullable Resource<Model> blockVerdantFroglight() {
            return get("models/block/verdant_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> blockVerdantFroglightHorizontal() {
            return get("models/block/verdant_froglight_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorBottomLeft() {
            return get("models/block/warped_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorBottomLeftOpen() {
            return get("models/block/warped_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorBottomRight() {
            return get("models/block/warped_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorBottomRightOpen() {
            return get("models/block/warped_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorTopLeft() {
            return get("models/block/warped_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorTopLeftOpen() {
            return get("models/block/warped_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorTopRight() {
            return get("models/block/warped_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> blockWarpedDoorTopRightOpen() {
            return get("models/block/warped_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> itemAcaciaChestBoat() {
            return get("models/item/acacia_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemAllaySpawnEgg() {
            return get("models/item/allay_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchChestBoat() {
            return get("models/item/birch_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemDarkOakChestBoat() {
            return get("models/item/dark_oak_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemDiscFragment5() {
            return get("models/item/disc_fragment_5.json");
        }

        @Override
        public @Nullable Resource<Model> itemEchoShard() {
            return get("models/item/echo_shard.json");
        }

        @Override
        public @Nullable Resource<Model> itemFrogSpawnEgg() {
            return get("models/item/frog_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemFrogspawn() {
            return get("models/item/frogspawn.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoatHorn() {
            return get("models/item/goat_horn.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleChestBoat() {
            return get("models/item/jungle_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveBoat() {
            return get("models/item/mangrove_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveButton() {
            return get("models/item/mangrove_button.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveChestBoat() {
            return get("models/item/mangrove_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveDoor() {
            return get("models/item/mangrove_door.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveFence() {
            return get("models/item/mangrove_fence.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveFenceGate() {
            return get("models/item/mangrove_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveLeaves() {
            return get("models/item/mangrove_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveLog() {
            return get("models/item/mangrove_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangrovePlanks() {
            return get("models/item/mangrove_planks.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangrovePressurePlate() {
            return get("models/item/mangrove_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangrovePropagule() {
            return get("models/item/mangrove_propagule.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveRoots() {
            return get("models/item/mangrove_roots.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveSign() {
            return get("models/item/mangrove_sign.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveSlab() {
            return get("models/item/mangrove_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveStairs() {
            return get("models/item/mangrove_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveTrapdoor() {
            return get("models/item/mangrove_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> itemMangroveWood() {
            return get("models/item/mangrove_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemMud() {
            return get("models/item/mud.json");
        }

        @Override
        public @Nullable Resource<Model> itemMudBrickSlab() {
            return get("models/item/mud_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemMudBrickStairs() {
            return get("models/item/mud_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemMudBrickWall() {
            return get("models/item/mud_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemMudBricks() {
            return get("models/item/mud_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemMuddyMangroveRoots() {
            return get("models/item/muddy_mangrove_roots.json");
        }

        @Override
        public @Nullable Resource<Model> itemMusicDisc5() {
            return get("models/item/music_disc_5.json");
        }

        @Override
        public @Nullable Resource<Model> itemOakChestBoat() {
            return get("models/item/oak_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemOchreFroglight() {
            return get("models/item/ochre_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> itemPackedMud() {
            return get("models/item/packed_mud.json");
        }

        @Override
        public @Nullable Resource<Model> itemPearlescentFroglight() {
            return get("models/item/pearlescent_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass() {
            return get("models/item/recovery_compass.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass00() {
            return get("models/item/recovery_compass_00.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass01() {
            return get("models/item/recovery_compass_01.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass02() {
            return get("models/item/recovery_compass_02.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass03() {
            return get("models/item/recovery_compass_03.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass04() {
            return get("models/item/recovery_compass_04.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass05() {
            return get("models/item/recovery_compass_05.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass06() {
            return get("models/item/recovery_compass_06.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass07() {
            return get("models/item/recovery_compass_07.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass08() {
            return get("models/item/recovery_compass_08.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass09() {
            return get("models/item/recovery_compass_09.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass10() {
            return get("models/item/recovery_compass_10.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass11() {
            return get("models/item/recovery_compass_11.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass12() {
            return get("models/item/recovery_compass_12.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass13() {
            return get("models/item/recovery_compass_13.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass14() {
            return get("models/item/recovery_compass_14.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass15() {
            return get("models/item/recovery_compass_15.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass17() {
            return get("models/item/recovery_compass_17.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass18() {
            return get("models/item/recovery_compass_18.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass19() {
            return get("models/item/recovery_compass_19.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass20() {
            return get("models/item/recovery_compass_20.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass21() {
            return get("models/item/recovery_compass_21.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass22() {
            return get("models/item/recovery_compass_22.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass23() {
            return get("models/item/recovery_compass_23.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass24() {
            return get("models/item/recovery_compass_24.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass25() {
            return get("models/item/recovery_compass_25.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass26() {
            return get("models/item/recovery_compass_26.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass27() {
            return get("models/item/recovery_compass_27.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass28() {
            return get("models/item/recovery_compass_28.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass29() {
            return get("models/item/recovery_compass_29.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass30() {
            return get("models/item/recovery_compass_30.json");
        }

        @Override
        public @Nullable Resource<Model> itemRecoveryCompass31() {
            return get("models/item/recovery_compass_31.json");
        }

        @Override
        public @Nullable Resource<Model> itemReinforcedDeepslate() {
            return get("models/item/reinforced_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> itemSculk() {
            return get("models/item/sculk.json");
        }

        @Override
        public @Nullable Resource<Model> itemSculkCatalyst() {
            return get("models/item/sculk_catalyst.json");
        }

        @Override
        public @Nullable Resource<Model> itemSculkShrieker() {
            return get("models/item/sculk_shrieker.json");
        }

        @Override
        public @Nullable Resource<Model> itemSculkVein() {
            return get("models/item/sculk_vein.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceChestBoat() {
            return get("models/item/spruce_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedMangroveLog() {
            return get("models/item/stripped_mangrove_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemStrippedMangroveWood() {
            return get("models/item/stripped_mangrove_wood.json");
        }

        @Override
        public @Nullable Resource<Model> itemTadpoleBucket() {
            return get("models/item/tadpole_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> itemTadpoleSpawnEgg() {
            return get("models/item/tadpole_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemTootingGoatHorn() {
            return get("models/item/tooting_goat_horn.json");
        }

        @Override
        public @Nullable Resource<Model> itemVerdantFroglight() {
            return get("models/item/verdant_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> itemWardenSpawnEgg() {
            return get("models/item/warden_spawn_egg.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1182PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag ancientCityReplaceable() {
            return Feature.Tag.of("minecraft", "ancient_city_replaceable");
        }

        @Override
        public @NotNull Feature.Tag completesFindTreeTutorial() {
            return Feature.Tag.of("minecraft", "completes_find_tree_tutorial");
        }

        @Override
        public @NotNull Feature.Tag convertableToMud() {
            return Feature.Tag.of("minecraft", "convertable_to_mud");
        }

        @Override
        public @NotNull Feature.Tag dampensVibrations() {
            return Feature.Tag.of("minecraft", "dampens_vibrations");
        }

        @Override
        public @NotNull Feature.Tag deadBushMayPlaceOn() {
            return Feature.Tag.of("minecraft", "dead_bush_may_place_on");
        }

        @Override
        public @NotNull Feature.Tag dragonTransparent() {
            return Feature.Tag.of("minecraft", "dragon_transparent");
        }

        @Override
        public @NotNull Feature.Tag frogPreferJumpTo() {
            return Feature.Tag.of("minecraft", "frog_prefer_jump_to");
        }

        @Override
        public @NotNull Feature.Tag frogsSpawnableOn() {
            return Feature.Tag.of("minecraft", "frogs_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag mangroveLogs() {
            return Feature.Tag.of("minecraft", "mangrove_logs");
        }

        @Override
        public @NotNull Feature.Tag mangroveLogsCanGrowThrough() {
            return Feature.Tag.of("minecraft", "mangrove_logs_can_grow_through");
        }

        @Override
        public @NotNull Feature.Tag mangroveRootsCanGrowThrough() {
            return Feature.Tag.of("minecraft", "mangrove_roots_can_grow_through");
        }

        @Override
        public @NotNull Feature.Tag netherCarverReplaceables() {
            return Feature.Tag.of("minecraft", "nether_carver_replaceables");
        }

        @Override
        public @NotNull Feature.Tag overworldCarverReplaceables() {
            return Feature.Tag.of("minecraft", "overworld_carver_replaceables");
        }

        @Override
        public @NotNull Feature.Tag overworldNaturalLogs() {
            return Feature.Tag.of("minecraft", "overworld_natural_logs");
        }

        @Override
        public @NotNull Feature.Tag polarBearsSpawnableOnAlternate() {
            return Feature.Tag.of("minecraft", "polar_bears_spawnable_on_alternate");
        }

        @Override
        public @NotNull Feature.Tag sculkReplaceable() {
            return Feature.Tag.of("minecraft", "sculk_replaceable");
        }

        @Override
        public @NotNull Feature.Tag sculkReplaceableWorldGen() {
            return Feature.Tag.of("minecraft", "sculk_replaceable_world_gen");
        }

        @Override
        public @NotNull Feature.Tag snapsGoatHorn() {
            return Feature.Tag.of("minecraft", "snaps_goat_horn");
        }

        @Override
        public @NotNull Feature.Tag snowLayerCanSurviveOn() {
            return Feature.Tag.of("minecraft", "snow_layer_can_survive_on");
        }

        @Override
        public @NotNull Feature.Tag snowLayerCannotSurviveOn() {
            return Feature.Tag.of("minecraft", "snow_layer_cannot_survive_on");
        }

        @Override
        public @NotNull Feature.Tag woolCarpets() {
            return Feature.Tag.of("minecraft", "wool_carpets");
        }

    }

    static class ItemTagsImpl extends Minecraft1180PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag chestBoats() {
            return Feature.Tag.of("minecraft", "chest_boats");
        }

        @Override
        public @NotNull Feature.Tag compasses() {
            return Feature.Tag.of("minecraft", "compasses");
        }

        @Override
        public @NotNull Feature.Tag completesFindTreeTutorial() {
            return Feature.Tag.of("minecraft", "completes_find_tree_tutorial");
        }

        @Override
        public @NotNull Feature.Tag dampensVibrations() {
            return Feature.Tag.of("minecraft", "dampens_vibrations");
        }

        @Override
        public @NotNull Feature.Tag mangroveLogs() {
            return Feature.Tag.of("minecraft", "mangrove_logs");
        }

        @Override
        public @NotNull Feature.Tag overworldNaturalLogs() {
            return Feature.Tag.of("minecraft", "overworld_natural_logs");
        }

        @Override
        public @NotNull Feature.Tag wartBlocks() {
            return Feature.Tag.of("minecraft", "wart_blocks");
        }

        @Override
        public @NotNull Feature.Tag woolCarpets() {
            return Feature.Tag.of("minecraft", "wool_carpets");
        }

    }

    static class EntityTagsImpl extends Minecraft1170PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag frogFood() {
            return Feature.Tag.of("minecraft", "frog_food");
        }

    }

    static class BiomeTagsImpl extends Minecraft1182PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag allowsSurfaceSlimeSpawns() {
            return Feature.Tag.of("minecraft", "allows_surface_slime_spawns");
        }

        @Override
        public @NotNull Feature.Tag allowsTropicalFishSpawnsAtAnyHeight() {
            return Feature.Tag.of("minecraft", "allows_tropical_fish_spawns_at_any_height");
        }

        @Override
        public @NotNull Feature.Tag hasCloserWaterFog() {
            return Feature.Tag.of("minecraft", "has_closer_water_fog");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAncientCity() {
            return Feature.Tag.of("minecraft", "has_structure/ancient_city");
        }

        @Override
        public @NotNull Feature.Tag isEnd() {
            return Feature.Tag.of("minecraft", "is_end");
        }

        @Override
        public @NotNull Feature.Tag isOverworld() {
            return Feature.Tag.of("minecraft", "is_overworld");
        }

        @Override
        public @NotNull Feature.Tag isSavanna() {
            return Feature.Tag.of("minecraft", "is_savanna");
        }

        @Override
        public @NotNull Feature.Tag mineshaftBlocking() {
            return Feature.Tag.of("minecraft", "mineshaft_blocking");
        }

        @Override
        public @NotNull Feature.Tag moreFrequentDrownedSpawns() {
            return Feature.Tag.of("minecraft", "more_frequent_drowned_spawns");
        }

        @Override
        public @NotNull Feature.Tag onlyAllowsSnowAndGoldRabbits() {
            return Feature.Tag.of("minecraft", "spawns_gold_rabbits");
        }

        @Override
        public @NotNull Feature.Tag playsUnderwaterMusic() {
            return Feature.Tag.of("minecraft", "plays_underwater_music");
        }

        @Override
        public @NotNull Feature.Tag polarBearsSpawnOnAlternateBlocks() {
            return Feature.Tag.of("minecraft", "polar_bears_spawn_on_alternate_blocks");
        }

        @Override
        public @NotNull Feature.Tag producesCoralsFromBonemeal() {
            return Feature.Tag.of("minecraft", "produces_corals_from_bonemeal");
        }

        @Override
        public @NotNull Feature.Tag reduceWaterAmbientSpawns() {
            return Feature.Tag.of("minecraft", "reduce_water_ambient_spawns");
        }

        @Override
        public @NotNull Feature.Tag requiredOceanMonumentSurrounding() {
            return Feature.Tag.of("minecraft", "required_ocean_monument_surrounding");
        }

        @Override
        public @NotNull Feature.Tag spawnsColdVariantFrogs() {
            return Feature.Tag.of("minecraft", "spawns_cold_variant_frogs");
        }

        @Override
        public @NotNull Feature.Tag spawnsWarmVariantFrogs() {
            return Feature.Tag.of("minecraft", "spawns_warm_variant_frogs");
        }

        @Override
        public @NotNull Feature.Tag strongholdBiasedTo() {
            return Feature.Tag.of("minecraft", "stronghold_biased_to");
        }

        @Override
        public @NotNull Feature.Tag waterOnMapOutlines() {
            return Feature.Tag.of("minecraft", "water_on_map_outlines");
        }

        @Override
        public @NotNull Feature.Tag withoutPatrolSpawns() {
            return Feature.Tag.of("minecraft", "without_patrol_spawns");
        }

        @Override
        public @NotNull Feature.Tag withoutWanderingTraderSpawns() {
            return Feature.Tag.of("minecraft", "without_wandering_trader_spawns");
        }

        @Override
        public @NotNull Feature.Tag withoutZombieSieges() {
            return Feature.Tag.of("minecraft", "without_zombie_sieges");
        }

    }

    static class StructureTagsImpl extends Minecraft1182PlatformImpl.StructureTagsImpl implements StructureTags {

        @Override
        public @NotNull Feature.Tag catsSpawnAsBlack() {
            return Feature.Tag.of("minecraft", "cats_spawn_as_black");
        }

        @Override
        public @NotNull Feature.Tag catsSpawnIn() {
            return Feature.Tag.of("minecraft", "cats_spawn_in");
        }

    }

}
