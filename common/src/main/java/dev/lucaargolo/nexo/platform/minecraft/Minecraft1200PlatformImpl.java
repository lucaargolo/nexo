package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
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

public final class Minecraft1200PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1200Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1194Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Minecraft1194Platform.Decorations decorations;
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
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable Minecraft1194Platform.EntityTags entityTags;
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

    public Minecraft1200PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.20";
    }

    @Override
    public int dataVersion() {
        return 3463;
    }

    @Override
    public int assetVersion() {
        return 15;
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
    public @NotNull Minecraft1194Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1194PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft1194Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1194PlatformImpl.DecorationsImpl(this.nexo);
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
    public @NotNull Minecraft1194Platform.EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new Minecraft1194PlatformImpl.EntityTagsImpl();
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
        result.put(Feature.Type.BLOCK, buildMap(1003, Minecraft1200PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1255, Minecraft1200PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(124, Minecraft1194PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1474, Minecraft1200PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(94, Minecraft1200PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1091, Minecraft1200PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(231, Minecraft1194PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(33, Minecraft1200PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(80, Minecraft1200PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1573, Minecraft1200PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyBlocksMap(map);
        putSame(map, "calibrated_sculk_sensor", "pitcher_crop", "pitcher_plant", "sniffer_egg", "suspicious_gravel");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyItemsMap(map);
        removeAll(map, "pottery_shard_archer", "pottery_shard_arms_up", "pottery_shard_prize", "pottery_shard_skull");
        putSame(map,
                "angler_pottery_sherd", "archer_pottery_sherd", "arms_up_pottery_sherd", "blade_pottery_sherd", "brewer_pottery_sherd", "burn_pottery_sherd", "calibrated_sculk_sensor", "danger_pottery_sherd",
                "explorer_pottery_sherd", "friend_pottery_sherd", "heart_pottery_sherd", "heartbreak_pottery_sherd", "host_armor_trim_smithing_template", "howl_pottery_sherd", "miner_pottery_sherd", "mourner_pottery_sherd",
                "music_disc_relic", "pitcher_plant", "pitcher_pod", "plenty_pottery_sherd", "prize_pottery_sherd", "raiser_armor_trim_smithing_template", "shaper_armor_trim_smithing_template", "sheaf_pottery_sherd",
                "shelter_pottery_sherd", "silence_armor_trim_smithing_template", "skull_pottery_sherd", "sniffer_egg", "snort_pottery_sherd", "suspicious_gravel", "wayfinder_armor_trim_smithing_template"
        );
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applySoundsMap(map);
        removeAll(map, "item.brush.brush_sand_completed", "item.brush.brushing", "music.overworld.jungle_and_forest");
        putSame(map,
                "block.amethyst_block.resonate", "block.sign.waxed_interact_fail", "block.sniffer_egg.crack", "block.sniffer_egg.hatch", "block.sniffer_egg.plop", "block.suspicious_gravel.break", "block.suspicious_gravel.fall", "block.suspicious_gravel.hit",
                "block.suspicious_gravel.place", "block.suspicious_gravel.step", "item.brush.brushing.generic", "item.brush.brushing.gravel", "item.brush.brushing.gravel.complete", "item.brush.brushing.sand", "item.brush.brushing.sand.complete", "music.overworld.badlands",
                "music.overworld.bamboo_jungle", "music.overworld.desert", "music.overworld.flower_forest", "music.overworld.forest", "music.overworld.jungle", "music.overworld.sparse_jungle", "music_disc.relic"
        );
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyParticlesMap(map);
        putSame(map, "cherry_leaves", "egg_crack");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyLootsMap(map);
        putSame(map,
                "archaeology/desert_pyramid", "archaeology/desert_well", "archaeology/ocean_ruin_cold", "archaeology/ocean_ruin_warm", "archaeology/trail_ruins_common", "archaeology/trail_ruins_rare", "blocks/calibrated_sculk_sensor", "blocks/pitcher_crop",
                "blocks/pitcher_plant", "blocks/sniffer_egg", "blocks/suspicious_gravel", "gameplay/sniffer_digging"
        );
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyBiomesMap(map);
        putSame(map, "cherry_grove");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyStructuresMap(map);
        putSame(map, "trail_ruins");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyCommandsMap(map);
        putSame(map, "return");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyDataMap(map);
        putSame(map,
                "calibrated_sculk_sensor/facing", "calibrated_sculk_sensor/power", "calibrated_sculk_sensor/sculk_sensor_phase", "calibrated_sculk_sensor/waterlogged", "decorated_pot/cracked", "pitcher_crop/age", "pitcher_crop/half", "pitcher_plant/half",
                "sniffer_egg/hatch", "suspicious_gravel/dusted"
        );
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class BlocksImpl extends Minecraft1194PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calibratedSculkSensor() {
            return get("calibrated_sculk_sensor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pitcherCrop() {
            return get("pitcher_crop");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pitcherPlant() {
            return get("pitcher_plant");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snifferEgg() {
            return get("sniffer_egg");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> suspiciousGravel() {
            return get("suspicious_gravel");
        }

    }

    static class ItemsImpl extends Minecraft1194PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> anglerPotterySherd() {
            return get("angler_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> archerPotterySherd() {
            return get("archer_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> armsUpPotterySherd() {
            return get("arms_up_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bladePotterySherd() {
            return get("blade_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brewerPotterySherd() {
            return get("brewer_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> burnPotterySherd() {
            return get("burn_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calibratedSculkSensor() {
            return get("calibrated_sculk_sensor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dangerPotterySherd() {
            return get("danger_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> explorerPotterySherd() {
            return get("explorer_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> friendPotterySherd() {
            return get("friend_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> heartPotterySherd() {
            return get("heart_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> heartbreakPotterySherd() {
            return get("heartbreak_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hostArmorTrimSmithingTemplate() {
            return get("host_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> howlPotterySherd() {
            return get("howl_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> minerPotterySherd() {
            return get("miner_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mournerPotterySherd() {
            return get("mourner_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscRelic() {
            return get("music_disc_relic");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pitcherPlant() {
            return get("pitcher_plant");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pitcherPod() {
            return get("pitcher_pod");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> plentyPotterySherd() {
            return get("plenty_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prizePotterySherd() {
            return get("prize_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> raiserArmorTrimSmithingTemplate() {
            return get("raiser_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shaperArmorTrimSmithingTemplate() {
            return get("shaper_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sheafPotterySherd() {
            return get("sheaf_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shelterPotterySherd() {
            return get("shelter_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> silenceArmorTrimSmithingTemplate() {
            return get("silence_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> skullPotterySherd() {
            return get("skull_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snifferEgg() {
            return get("sniffer_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snortPotterySherd() {
            return get("snort_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> suspiciousGravel() {
            return get("suspicious_gravel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wayfinderArmorTrimSmithingTemplate() {
            return get("wayfinder_armor_trim_smithing_template");
        }

    }

    static class SoundsImpl extends Minecraft1194PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystBlockResonate() {
            return get("block.amethyst_block.resonate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSignWaxedInteractFail() {
            return get("block.sign.waxed_interact_fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSnifferEggCrack() {
            return get("block.sniffer_egg.crack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSnifferEggHatch() {
            return get("block.sniffer_egg.hatch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSnifferEggPlop() {
            return get("block.sniffer_egg.plop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelBreak() {
            return get("block.suspicious_gravel.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelFall() {
            return get("block.suspicious_gravel.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelHit() {
            return get("block.suspicious_gravel.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelPlace() {
            return get("block.suspicious_gravel.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelStep() {
            return get("block.suspicious_gravel.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBrushBrushingGeneric() {
            return get("item.brush.brushing.generic");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBrushBrushingGravel() {
            return get("item.brush.brushing.gravel");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBrushBrushingGravelComplete() {
            return get("item.brush.brushing.gravel.complete");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBrushBrushingSand() {
            return get("item.brush.brushing.sand");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBrushBrushingSandComplete() {
            return get("item.brush.brushing.sand.complete");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldBadlands() {
            return get("music.overworld.badlands");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldBambooJungle() {
            return get("music.overworld.bamboo_jungle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldDesert() {
            return get("music.overworld.desert");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldFlowerForest() {
            return get("music.overworld.flower_forest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldForest() {
            return get("music.overworld.forest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldJungle() {
            return get("music.overworld.jungle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicOverworldSparseJungle() {
            return get("music.overworld.sparse_jungle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> musicDiscRelic() {
            return get("music_disc.relic");
        }

    }

    static class ParticlesImpl extends Minecraft1194PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> cherryLeaves() {
            return get("cherry_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> eggCrack() {
            return get("egg_crack");
        }

    }

    static class LootsImpl extends Minecraft1194PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> archaeologyDesertPyramid() {
            return get("archaeology/desert_pyramid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> archaeologyDesertWell() {
            return get("archaeology/desert_well");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> archaeologyOceanRuinCold() {
            return get("archaeology/ocean_ruin_cold");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> archaeologyOceanRuinWarm() {
            return get("archaeology/ocean_ruin_warm");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> archaeologyTrailRuinsCommon() {
            return get("archaeology/trail_ruins_common");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> archaeologyTrailRuinsRare() {
            return get("archaeology/trail_ruins_rare");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCalibratedSculkSensor() {
            return get("blocks/calibrated_sculk_sensor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPitcherCrop() {
            return get("blocks/pitcher_crop");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPitcherPlant() {
            return get("blocks/pitcher_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSnifferEgg() {
            return get("blocks/sniffer_egg");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSuspiciousGravel() {
            return get("blocks/suspicious_gravel");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplaySnifferDigging() {
            return get("gameplay/sniffer_digging");
        }

    }

    static class BiomesImpl extends Minecraft1190PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> cherryGrove() {
            return get("cherry_grove");
        }

    }

    static class StructuresImpl extends Minecraft1190PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> trailRuins() {
            return get("trail_ruins");
        }

    }

    static class CommandsImpl extends Minecraft1194PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> back() {
            return get("return");
        }

    }

    static class PropertiesImpl extends Minecraft1194PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorFacing() {
            return getConstrained("calibrated_sculk_sensor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorPower() {
            return getConstrained("calibrated_sculk_sensor/power");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorSculkSensorPhase() {
            return getConstrained("calibrated_sculk_sensor/sculk_sensor_phase");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorWaterlogged() {
            return getConstrained("calibrated_sculk_sensor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotCracked() {
            return getConstrained("decorated_pot/cracked");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherCropAge() {
            return getConstrained("pitcher_crop/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherCropHalf() {
            return getConstrained("pitcher_crop/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherPlantHalf() {
            return getConstrained("pitcher_plant/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snifferEggHatch() {
            return getConstrained("sniffer_egg/hatch");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousGravelDusted() {
            return getConstrained("suspicious_gravel/dusted");
        }

    }

    static class ShadersImpl extends Minecraft1194PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGui() {
            return get("shaders/core/rendertype_gui");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGuiGhostRecipeOverlay() {
            return get("shaders/core/rendertype_gui_ghost_recipe_overlay");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGuiOverlay() {
            return get("shaders/core/rendertype_gui_overlay");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGuiTextHighlight() {
            return get("shaders/core/rendertype_gui_text_highlight");
        }

    }

    static class ImagesImpl extends Minecraft1194PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockCalibratedSculkSensorAmethyst() {
            return get("textures/block/calibrated_sculk_sensor_amethyst.png");
        }

        @Override
        public @Nullable Resource<Image> blockCalibratedSculkSensorInputSide() {
            return get("textures/block/calibrated_sculk_sensor_input_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockCalibratedSculkSensorTop() {
            return get("textures/block/calibrated_sculk_sensor_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPitcherCropBottom() {
            return get("textures/block/pitcher_crop_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockPitcherCropBottomStage1() {
            return get("textures/block/pitcher_crop_bottom_stage_1.png");
        }

        @Override
        public @Nullable Resource<Image> blockPitcherCropBottomStage2() {
            return get("textures/block/pitcher_crop_bottom_stage_2.png");
        }

        @Override
        public @Nullable Resource<Image> blockPitcherCropBottomStage3() {
            return get("textures/block/pitcher_crop_bottom_stage_3.png");
        }

        @Override
        public @Nullable Resource<Image> blockPitcherCropBottomStage4() {
            return get("textures/block/pitcher_crop_bottom_stage_4.png");
        }

        @Override
        public @Nullable Resource<Image> blockPitcherCropSide() {
            return get("textures/block/pitcher_crop_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockPitcherCropTop() {
            return get("textures/block/pitcher_crop_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPitcherCropTopStage3() {
            return get("textures/block/pitcher_crop_top_stage_3.png");
        }

        @Override
        public @Nullable Resource<Image> blockPitcherCropTopStage4() {
            return get("textures/block/pitcher_crop_top_stage_4.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggNotCrackedBottom() {
            return get("textures/block/sniffer_egg_not_cracked_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggNotCrackedEast() {
            return get("textures/block/sniffer_egg_not_cracked_east.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggNotCrackedNorth() {
            return get("textures/block/sniffer_egg_not_cracked_north.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggNotCrackedSouth() {
            return get("textures/block/sniffer_egg_not_cracked_south.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggNotCrackedTop() {
            return get("textures/block/sniffer_egg_not_cracked_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggNotCrackedWest() {
            return get("textures/block/sniffer_egg_not_cracked_west.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedBottom() {
            return get("textures/block/sniffer_egg_slightly_cracked_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedEast() {
            return get("textures/block/sniffer_egg_slightly_cracked_east.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedNorth() {
            return get("textures/block/sniffer_egg_slightly_cracked_north.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedSouth() {
            return get("textures/block/sniffer_egg_slightly_cracked_south.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedTop() {
            return get("textures/block/sniffer_egg_slightly_cracked_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedWest() {
            return get("textures/block/sniffer_egg_slightly_cracked_west.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggVeryCrackedBottom() {
            return get("textures/block/sniffer_egg_very_cracked_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggVeryCrackedEast() {
            return get("textures/block/sniffer_egg_very_cracked_east.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggVeryCrackedNorth() {
            return get("textures/block/sniffer_egg_very_cracked_north.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggVeryCrackedSouth() {
            return get("textures/block/sniffer_egg_very_cracked_south.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggVeryCrackedTop() {
            return get("textures/block/sniffer_egg_very_cracked_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSnifferEggVeryCrackedWest() {
            return get("textures/block/sniffer_egg_very_cracked_west.png");
        }

        @Override
        public @Nullable Resource<Image> blockSuspiciousGravel0() {
            return get("textures/block/suspicious_gravel_0.png");
        }

        @Override
        public @Nullable Resource<Image> blockSuspiciousGravel1() {
            return get("textures/block/suspicious_gravel_1.png");
        }

        @Override
        public @Nullable Resource<Image> blockSuspiciousGravel2() {
            return get("textures/block/suspicious_gravel_2.png");
        }

        @Override
        public @Nullable Resource<Image> blockSuspiciousGravel3() {
            return get("textures/block/suspicious_gravel_3.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotAnglerPotteryPattern() {
            return get("textures/entity/decorated_pot/angler_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotArcherPotteryPattern() {
            return get("textures/entity/decorated_pot/archer_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotArmsUpPotteryPattern() {
            return get("textures/entity/decorated_pot/arms_up_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotBladePotteryPattern() {
            return get("textures/entity/decorated_pot/blade_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotBrewerPotteryPattern() {
            return get("textures/entity/decorated_pot/brewer_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotBurnPotteryPattern() {
            return get("textures/entity/decorated_pot/burn_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotDangerPotteryPattern() {
            return get("textures/entity/decorated_pot/danger_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotExplorerPotteryPattern() {
            return get("textures/entity/decorated_pot/explorer_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotFriendPotteryPattern() {
            return get("textures/entity/decorated_pot/friend_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotHeartPotteryPattern() {
            return get("textures/entity/decorated_pot/heart_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotHeartbreakPotteryPattern() {
            return get("textures/entity/decorated_pot/heartbreak_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotHowlPotteryPattern() {
            return get("textures/entity/decorated_pot/howl_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotMinerPotteryPattern() {
            return get("textures/entity/decorated_pot/miner_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotMournerPotteryPattern() {
            return get("textures/entity/decorated_pot/mourner_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotPlentyPotteryPattern() {
            return get("textures/entity/decorated_pot/plenty_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotPrizePotteryPattern() {
            return get("textures/entity/decorated_pot/prize_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotSheafPotteryPattern() {
            return get("textures/entity/decorated_pot/sheaf_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotShelterPotteryPattern() {
            return get("textures/entity/decorated_pot/shelter_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotSkullPotteryPattern() {
            return get("textures/entity/decorated_pot/skull_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotSnortPotteryPattern() {
            return get("textures/entity/decorated_pot/snort_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> guiTitleMinceraft() {
            return get("textures/gui/title/minceraft.png");
        }

        @Override
        public @Nullable Resource<Image> itemAnglerPotterySherd() {
            return get("textures/item/angler_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemArcherPotterySherd() {
            return get("textures/item/archer_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemArmsUpPotterySherd() {
            return get("textures/item/arms_up_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemBladePotterySherd() {
            return get("textures/item/blade_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemBrewerPotterySherd() {
            return get("textures/item/brewer_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemBurnPotterySherd() {
            return get("textures/item/burn_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemDangerPotterySherd() {
            return get("textures/item/danger_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemExplorerPotterySherd() {
            return get("textures/item/explorer_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemFriendPotterySherd() {
            return get("textures/item/friend_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemHeartPotterySherd() {
            return get("textures/item/heart_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemHeartbreakPotterySherd() {
            return get("textures/item/heartbreak_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemHostArmorTrimSmithingTemplate() {
            return get("textures/item/host_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemHowlPotterySherd() {
            return get("textures/item/howl_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemMinerPotterySherd() {
            return get("textures/item/miner_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemMournerPotterySherd() {
            return get("textures/item/mourner_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemMusicDiscRelic() {
            return get("textures/item/music_disc_relic.png");
        }

        @Override
        public @Nullable Resource<Image> itemPitcherPlant() {
            return get("textures/item/pitcher_plant.png");
        }

        @Override
        public @Nullable Resource<Image> itemPitcherPod() {
            return get("textures/item/pitcher_pod.png");
        }

        @Override
        public @Nullable Resource<Image> itemPlentyPotterySherd() {
            return get("textures/item/plenty_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemPrizePotterySherd() {
            return get("textures/item/prize_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemRaiserArmorTrimSmithingTemplate() {
            return get("textures/item/raiser_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemShaperArmorTrimSmithingTemplate() {
            return get("textures/item/shaper_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemSheafPotterySherd() {
            return get("textures/item/sheaf_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemShelterPotterySherd() {
            return get("textures/item/shelter_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemSilenceArmorTrimSmithingTemplate() {
            return get("textures/item/silence_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemSkullPotterySherd() {
            return get("textures/item/skull_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemSnifferEgg() {
            return get("textures/item/sniffer_egg.png");
        }

        @Override
        public @Nullable Resource<Image> itemSnortPotterySherd() {
            return get("textures/item/snort_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemWayfinderArmorTrimSmithingTemplate() {
            return get("textures/item/wayfinder_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry0() {
            return get("textures/particle/cherry_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry1() {
            return get("textures/particle/cherry_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry10() {
            return get("textures/particle/cherry_10.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry11() {
            return get("textures/particle/cherry_11.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry2() {
            return get("textures/particle/cherry_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry3() {
            return get("textures/particle/cherry_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry4() {
            return get("textures/particle/cherry_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry5() {
            return get("textures/particle/cherry_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry6() {
            return get("textures/particle/cherry_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry7() {
            return get("textures/particle/cherry_7.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry8() {
            return get("textures/particle/cherry_8.png");
        }

        @Override
        public @Nullable Resource<Image> particleCherry9() {
            return get("textures/particle/cherry_9.png");
        }

        @Override
        public @Nullable Resource<Image> particleGoldheart0() {
            return get("textures/particle/goldheart_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleGoldheart1() {
            return get("textures/particle/goldheart_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleGoldheart2() {
            return get("textures/particle/goldheart_2.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorHost() {
            return get("textures/trims/models/armor/host.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorHostLeggings() {
            return get("textures/trims/models/armor/host_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorRaiser() {
            return get("textures/trims/models/armor/raiser.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorRaiserLeggings() {
            return get("textures/trims/models/armor/raiser_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorShaper() {
            return get("textures/trims/models/armor/shaper.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorShaperLeggings() {
            return get("textures/trims/models/armor/shaper_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorSilence() {
            return get("textures/trims/models/armor/silence.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorSilenceLeggings() {
            return get("textures/trims/models/armor/silence_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorWayfinder() {
            return get("textures/trims/models/armor/wayfinder.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorWayfinderLeggings() {
            return get("textures/trims/models/armor/wayfinder_leggings.png");
        }

    }

    static class ModelsImpl extends Minecraft1194PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockCalibratedSculkSensor() {
            return get("models/block/calibrated_sculk_sensor.json");
        }

        @Override
        public @Nullable Resource<Model> blockCalibratedSculkSensorActive() {
            return get("models/block/calibrated_sculk_sensor_active.json");
        }

        @Override
        public @Nullable Resource<Model> blockCalibratedSculkSensorInactive() {
            return get("models/block/calibrated_sculk_sensor_inactive.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherCropBottomStage0() {
            return get("models/block/pitcher_crop_bottom_stage_0.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherCropBottomStage1() {
            return get("models/block/pitcher_crop_bottom_stage_1.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherCropBottomStage2() {
            return get("models/block/pitcher_crop_bottom_stage_2.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherCropBottomStage3() {
            return get("models/block/pitcher_crop_bottom_stage_3.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherCropBottomStage4() {
            return get("models/block/pitcher_crop_bottom_stage_4.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherCropTopStage0() {
            return get("models/block/pitcher_crop_top_stage_0.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherCropTopStage1() {
            return get("models/block/pitcher_crop_top_stage_1.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherCropTopStage2() {
            return get("models/block/pitcher_crop_top_stage_2.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherCropTopStage3() {
            return get("models/block/pitcher_crop_top_stage_3.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherCropTopStage4() {
            return get("models/block/pitcher_crop_top_stage_4.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherPlantBottom() {
            return get("models/block/pitcher_plant_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockPitcherPlantTop() {
            return get("models/block/pitcher_plant_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnifferEgg() {
            return get("models/block/sniffer_egg.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnifferEggNotCracked() {
            return get("models/block/sniffer_egg_not_cracked.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnifferEggSlightlyCracked() {
            return get("models/block/sniffer_egg_slightly_cracked.json");
        }

        @Override
        public @Nullable Resource<Model> blockSnifferEggVeryCracked() {
            return get("models/block/sniffer_egg_very_cracked.json");
        }

        @Override
        public @Nullable Resource<Model> blockSuspiciousGravel0() {
            return get("models/block/suspicious_gravel_0.json");
        }

        @Override
        public @Nullable Resource<Model> blockSuspiciousGravel1() {
            return get("models/block/suspicious_gravel_1.json");
        }

        @Override
        public @Nullable Resource<Model> blockSuspiciousGravel2() {
            return get("models/block/suspicious_gravel_2.json");
        }

        @Override
        public @Nullable Resource<Model> blockSuspiciousGravel3() {
            return get("models/block/suspicious_gravel_3.json");
        }

        @Override
        public @Nullable Resource<Model> itemAnglerPotterySherd() {
            return get("models/item/angler_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemArcherPotterySherd() {
            return get("models/item/archer_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemArmsUpPotterySherd() {
            return get("models/item/arms_up_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemBladePotterySherd() {
            return get("models/item/blade_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrewerPotterySherd() {
            return get("models/item/brewer_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemBurnPotterySherd() {
            return get("models/item/burn_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemCalibratedSculkSensor() {
            return get("models/item/calibrated_sculk_sensor.json");
        }

        @Override
        public @Nullable Resource<Model> itemDangerPotterySherd() {
            return get("models/item/danger_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemExplorerPotterySherd() {
            return get("models/item/explorer_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemFriendPotterySherd() {
            return get("models/item/friend_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemHeartPotterySherd() {
            return get("models/item/heart_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemHeartbreakPotterySherd() {
            return get("models/item/heartbreak_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemHostArmorTrimSmithingTemplate() {
            return get("models/item/host_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemHowlPotterySherd() {
            return get("models/item/howl_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemMinerPotterySherd() {
            return get("models/item/miner_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemMournerPotterySherd() {
            return get("models/item/mourner_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemMusicDiscRelic() {
            return get("models/item/music_disc_relic.json");
        }

        @Override
        public @Nullable Resource<Model> itemPitcherPlant() {
            return get("models/item/pitcher_plant.json");
        }

        @Override
        public @Nullable Resource<Model> itemPitcherPod() {
            return get("models/item/pitcher_pod.json");
        }

        @Override
        public @Nullable Resource<Model> itemPlentyPotterySherd() {
            return get("models/item/plenty_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemPrizePotterySherd() {
            return get("models/item/prize_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemRaiserArmorTrimSmithingTemplate() {
            return get("models/item/raiser_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemShaperArmorTrimSmithingTemplate() {
            return get("models/item/shaper_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemSheafPotterySherd() {
            return get("models/item/sheaf_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemShelterPotterySherd() {
            return get("models/item/shelter_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemSilenceArmorTrimSmithingTemplate() {
            return get("models/item/silence_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemSkullPotterySherd() {
            return get("models/item/skull_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemSnifferEgg() {
            return get("models/item/sniffer_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSnortPotterySherd() {
            return get("models/item/snort_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemSuspiciousGravel() {
            return get("models/item/suspicious_gravel.json");
        }

        @Override
        public @Nullable Resource<Model> itemTemplateMusicDisc() {
            return get("models/item/template_music_disc.json");
        }

        @Override
        public @Nullable Resource<Model> itemWayfinderArmorTrimSmithingTemplate() {
            return get("models/item/wayfinder_armor_trim_smithing_template.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1194PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag allHangingSigns() {
            return Feature.Tag.of("minecraft", "all_hanging_signs");
        }

        @Override
        public @NotNull Feature.Tag bambooBlocks() {
            return Feature.Tag.of("minecraft", "bamboo_blocks");
        }

        @Override
        public @NotNull Feature.Tag ceilingHangingSigns() {
            return Feature.Tag.of("minecraft", "ceiling_hanging_signs");
        }

        @Override
        public @NotNull Feature.Tag cherryLogs() {
            return Feature.Tag.of("minecraft", "cherry_logs");
        }

        @Override
        public @NotNull Feature.Tag combinationStepSoundBlocks() {
            return Feature.Tag.of("minecraft", "combination_step_sound_blocks");
        }

        @Override
        public @NotNull Feature.Tag enchantmentPowerProvider() {
            return Feature.Tag.of("minecraft", "enchantment_power_provider");
        }

        @Override
        public @NotNull Feature.Tag enchantmentPowerTransmitter() {
            return Feature.Tag.of("minecraft", "enchantment_power_transmitter");
        }

        @Override
        public @NotNull Feature.Tag maintainsFarmland() {
            return Feature.Tag.of("minecraft", "maintains_farmland");
        }

        @Override
        public @NotNull Feature.Tag replaceable() {
            return Feature.Tag.of("minecraft", "replaceable");
        }

        @Override
        public @NotNull Feature.Tag replaceableByTrees() {
            return Feature.Tag.of("minecraft", "replaceable_by_trees");
        }

        @Override
        public @NotNull Feature.Tag snifferDiggableBlock() {
            return Feature.Tag.of("minecraft", "sniffer_diggable_block");
        }

        @Override
        public @NotNull Feature.Tag snifferEggHatchBoost() {
            return Feature.Tag.of("minecraft", "sniffer_egg_hatch_boost");
        }

        @Override
        public @NotNull Feature.Tag stoneButtons() {
            return Feature.Tag.of("minecraft", "stone_buttons");
        }

        @Override
        public @NotNull Feature.Tag swordEfficient() {
            return Feature.Tag.of("minecraft", "sword_efficient");
        }

        @Override
        public @NotNull Feature.Tag trailRuinsReplaceable() {
            return Feature.Tag.of("minecraft", "trail_ruins_replaceable");
        }

        @Override
        public @NotNull Feature.Tag vibrationResonators() {
            return Feature.Tag.of("minecraft", "vibration_resonators");
        }

        @Override
        public @NotNull Feature.Tag wallHangingSigns() {
            return Feature.Tag.of("minecraft", "wall_hanging_signs");
        }

    }

    static class ItemTagsImpl extends Minecraft1194PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag bambooBlocks() {
            return Feature.Tag.of("minecraft", "bamboo_blocks");
        }

        @Override
        public @NotNull Feature.Tag bookshelfBooks() {
            return Feature.Tag.of("minecraft", "bookshelf_books");
        }

        @Override
        public @NotNull Feature.Tag breaksDecoratedPots() {
            return Feature.Tag.of("minecraft", "breaks_decorated_pots");
        }

        @Override
        public @NotNull Feature.Tag cherryLogs() {
            return Feature.Tag.of("minecraft", "cherry_logs");
        }

        @Override
        public @NotNull Feature.Tag decoratedPotIngredients() {
            return Feature.Tag.of("minecraft", "decorated_pot_ingredients");
        }

        @Override
        public @NotNull Feature.Tag decoratedPotSherds() {
            return Feature.Tag.of("minecraft", "decorated_pot_sherds");
        }

        @Override
        public @NotNull Feature.Tag hangingSigns() {
            return Feature.Tag.of("minecraft", "hanging_signs");
        }

        @Override
        public @NotNull Feature.Tag noteblockTopInstruments() {
            return Feature.Tag.of("minecraft", "noteblock_top_instruments");
        }

        @Override
        public @NotNull Feature.Tag snifferFood() {
            return Feature.Tag.of("minecraft", "sniffer_food");
        }

        @Override
        public @NotNull Feature.Tag stoneButtons() {
            return Feature.Tag.of("minecraft", "stone_buttons");
        }

        @Override
        public @NotNull Feature.Tag trimMaterials() {
            return Feature.Tag.of("minecraft", "trim_materials");
        }

        @Override
        public @NotNull Feature.Tag trimTemplates() {
            return Feature.Tag.of("minecraft", "trim_templates");
        }

        @Override
        public @NotNull Feature.Tag trimmableArmor() {
            return Feature.Tag.of("minecraft", "trimmable_armor");
        }

        @Override
        public @NotNull Feature.Tag villagerPlantableSeeds() {
            return Feature.Tag.of("minecraft", "villager_plantable_seeds");
        }

    }

    static class BiomeTagsImpl extends Minecraft1194PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag hasStructureTrailRuins() {
            return Feature.Tag.of("minecraft", "has_structure/trail_ruins");
        }

    }

}
