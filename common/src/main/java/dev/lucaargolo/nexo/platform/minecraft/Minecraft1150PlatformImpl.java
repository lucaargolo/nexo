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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1144Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1150PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1150Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1140Platform.Biomes biomes;
    private @Nullable Minecraft1140Platform.Decorations decorations;
    private @Nullable Minecraft1140Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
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
    private @Nullable Minecraft1140Platform.RecipeTags recipeTags;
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
    private @Nullable Minecraft1140Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft180Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1144Platform.Colors colors;

    public Minecraft1150PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.15";
    }

    @Override
    public int dataVersion() {
        return 2225;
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
    public @NotNull Minecraft1140Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1140PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1140Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1140PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1140Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1140PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft1140PlatformImpl.RecipeTagsImpl();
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
    public @NotNull Minecraft1140Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft1140PlatformImpl.SpawnCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft1144Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1144PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(680, Minecraft1150PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(884, Minecraft1150PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(103, Minecraft1150PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(809, Minecraft1150PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(60, Minecraft1150PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(756, Minecraft1150PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(75, Minecraft1140PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(123, Minecraft1140PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(15, Minecraft1140PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(71, Minecraft1150PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(929, Minecraft1150PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyBlocksMap(map);
        putSame(map, "bee_nest", "beehive", "honey_block", "honeycomb_block");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyItemsMap(map);
        putSame(map, "bee_nest", "bee_spawn_egg", "beehive", "honey_block", "honey_bottle", "honeycomb", "honeycomb_block");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyEntitiesMap(map);
        putSame(map, "bee");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.parrot.imitate.enderman", "entity.parrot.imitate.panda", "entity.parrot.imitate.polar_bear", "entity.parrot.imitate.wolf", "entity.parrot.imitate.zombie_pigman");
        putSame(map,
                "block.beehive.drip", "block.beehive.enter", "block.beehive.exit", "block.beehive.shear", "block.beehive.work", "block.honey_block.break", "block.honey_block.fall", "block.honey_block.hit",
                "block.honey_block.place", "block.honey_block.slide", "block.honey_block.step", "entity.bee.death", "entity.bee.hurt", "entity.bee.loop", "entity.bee.loop_aggressive", "entity.bee.pollinate",
                "entity.bee.sting", "entity.iron_golem.damage", "entity.iron_golem.repair", "item.honey_bottle.drink"
        );
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyParticlesMap(map);
        putSame(map, "dripping_honey", "falling_honey", "falling_nectar", "landing_honey");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyLootsMap(map);
        putSame(map, "blocks/bee_nest", "blocks/beehive", "blocks/honey_block", "blocks/honeycomb_block", "entities/bee");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyCommandsMap(map);
        putSame(map, "spectate");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyDataMap(map);
        putSame(map, "bee_nest/facing", "bee_nest/honey_level", "beehive/facing", "beehive/honey_level", "bell/powered");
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

    static class BlocksImpl extends Minecraft1140PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> beeNest() {
            return get("bee_nest");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> beehive() {
            return get("beehive");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> honeyBlock() {
            return get("honey_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> honeycombBlock() {
            return get("honeycomb_block");
        }

    }

    static class ItemsImpl extends Minecraft1140PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beeNest() {
            return get("bee_nest");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beeSpawnEgg() {
            return get("bee_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beehive() {
            return get("beehive");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> honeyBlock() {
            return get("honey_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> honeyBottle() {
            return get("honey_bottle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> honeycomb() {
            return get("honeycomb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> honeycombBlock() {
            return get("honeycomb_block");
        }

    }

    static class EntitiesImpl extends Minecraft1140PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> bee() {
            return get("bee");
        }

    }

    static class SoundsImpl extends Minecraft1140PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBeehiveDrip() {
            return get("block.beehive.drip");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBeehiveEnter() {
            return get("block.beehive.enter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBeehiveExit() {
            return get("block.beehive.exit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBeehiveShear() {
            return get("block.beehive.shear");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBeehiveWork() {
            return get("block.beehive.work");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHoneyBlockBreak() {
            return get("block.honey_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHoneyBlockFall() {
            return get("block.honey_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHoneyBlockHit() {
            return get("block.honey_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHoneyBlockPlace() {
            return get("block.honey_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHoneyBlockSlide() {
            return get("block.honey_block.slide");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHoneyBlockStep() {
            return get("block.honey_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBeeDeath() {
            return get("entity.bee.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBeeHurt() {
            return get("entity.bee.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBeeLoop() {
            return get("entity.bee.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBeeLoopAggressive() {
            return get("entity.bee.loop_aggressive");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBeePollinate() {
            return get("entity.bee.pollinate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBeeSting() {
            return get("entity.bee.sting");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIronGolemDamage() {
            return get("entity.iron_golem.damage");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityIronGolemRepair() {
            return get("entity.iron_golem.repair");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemHoneyBottleDrink() {
            return get("item.honey_bottle.drink");
        }

    }

    static class ParticlesImpl extends Minecraft1140PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> drippingHoney() {
            return get("dripping_honey");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingHoney() {
            return get("falling_honey");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingNectar() {
            return get("falling_nectar");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> landingHoney() {
            return get("landing_honey");
        }

    }

    static class LootsImpl extends Minecraft1140PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBeeNest() {
            return get("blocks/bee_nest");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBeehive() {
            return get("blocks/beehive");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHoneyBlock() {
            return get("blocks/honey_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHoneycombBlock() {
            return get("blocks/honeycomb_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesBee() {
            return get("entities/bee");
        }

    }

    static class CommandsImpl extends Minecraft1140PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> spectate() {
            return get("spectate");
        }

    }

    static class PropertiesImpl extends Minecraft1140PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestFacing() {
            return getConstrained("bee_nest/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestHoneyLevel() {
            return getConstrained("bee_nest/honey_level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveFacing() {
            return getConstrained("beehive/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveHoneyLevel() {
            return getConstrained("beehive/honey_level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bellPowered() {
            return getConstrained("bell/powered");
        }

    }

    static class ImagesImpl extends Minecraft1140PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockBeeNestBottom() {
            return get("textures/block/bee_nest_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeeNestFront() {
            return get("textures/block/bee_nest_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeeNestFrontHoney() {
            return get("textures/block/bee_nest_front_honey.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeeNestSide() {
            return get("textures/block/bee_nest_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeeNestTop() {
            return get("textures/block/bee_nest_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeehiveEnd() {
            return get("textures/block/beehive_end.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeehiveFront() {
            return get("textures/block/beehive_front.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeehiveFrontHoney() {
            return get("textures/block/beehive_front_honey.png");
        }

        @Override
        public @Nullable Resource<Image> blockBeehiveSide() {
            return get("textures/block/beehive_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockHoneyBlockBottom() {
            return get("textures/block/honey_block_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockHoneyBlockSide() {
            return get("textures/block/honey_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockHoneyBlockTop() {
            return get("textures/block/honey_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockHoneycombBlock() {
            return get("textures/block/honeycomb_block.png");
        }

        @Override
        public @Nullable Resource<Image> entityBeeBee() {
            return get("textures/entity/bee/bee.png");
        }

        @Override
        public @Nullable Resource<Image> entityBeeBeeAngry() {
            return get("textures/entity/bee/bee_angry.png");
        }

        @Override
        public @Nullable Resource<Image> entityBeeBeeAngryNectar() {
            return get("textures/entity/bee/bee_angry_nectar.png");
        }

        @Override
        public @Nullable Resource<Image> entityBeeBeeNectar() {
            return get("textures/entity/bee/bee_nectar.png");
        }

        @Override
        public @Nullable Resource<Image> entityBeeBeeStinger() {
            return get("textures/entity/bee/bee_stinger.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestChristmasLeft() {
            return get("textures/entity/chest/christmas_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestChristmasRight() {
            return get("textures/entity/chest/christmas_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestNormalLeft() {
            return get("textures/entity/chest/normal_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestNormalRight() {
            return get("textures/entity/chest/normal_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestTrappedLeft() {
            return get("textures/entity/chest/trapped_left.png");
        }

        @Override
        public @Nullable Resource<Image> entityChestTrappedRight() {
            return get("textures/entity/chest/trapped_right.png");
        }

        @Override
        public @Nullable Resource<Image> entityIronGolemIronGolem() {
            return get("textures/entity/iron_golem/iron_golem.png");
        }

        @Override
        public @Nullable Resource<Image> entityIronGolemIronGolemCrackinessHigh() {
            return get("textures/entity/iron_golem/iron_golem_crackiness_high.png");
        }

        @Override
        public @Nullable Resource<Image> entityIronGolemIronGolemCrackinessLow() {
            return get("textures/entity/iron_golem/iron_golem_crackiness_low.png");
        }

        @Override
        public @Nullable Resource<Image> entityIronGolemIronGolemCrackinessMedium() {
            return get("textures/entity/iron_golem/iron_golem_crackiness_medium.png");
        }

        @Override
        public @Nullable Resource<Image> itemHoneyBottle() {
            return get("textures/item/honey_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> itemHoneycomb() {
            return get("textures/item/honeycomb.png");
        }

        @Override
        public @Nullable Resource<Image> mapMapBackgroundCheckerboard() {
            return get("textures/map/map_background_checkerboard.png");
        }

    }

    static class ModelsImpl extends Minecraft1140PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockBeeNest() {
            return get("models/block/bee_nest.json");
        }

        @Override
        public @Nullable Resource<Model> blockBeeNestHoney() {
            return get("models/block/bee_nest_honey.json");
        }

        @Override
        public @Nullable Resource<Model> blockBeehive() {
            return get("models/block/beehive.json");
        }

        @Override
        public @Nullable Resource<Model> blockBeehiveHoney() {
            return get("models/block/beehive_honey.json");
        }

        @Override
        public @Nullable Resource<Model> blockHoneyBlock() {
            return get("models/block/honey_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockHoneycombBlock() {
            return get("models/block/honeycomb_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemBeeNest() {
            return get("models/item/bee_nest.json");
        }

        @Override
        public @Nullable Resource<Model> itemBeeSpawnEgg() {
            return get("models/item/bee_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemBeehive() {
            return get("models/item/beehive.json");
        }

        @Override
        public @Nullable Resource<Model> itemHoneyBlock() {
            return get("models/item/honey_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemHoneyBottle() {
            return get("models/item/honey_bottle.json");
        }

        @Override
        public @Nullable Resource<Model> itemHoneycomb() {
            return get("models/item/honeycomb.json");
        }

        @Override
        public @Nullable Resource<Model> itemHoneycombBlock() {
            return get("models/item/honeycomb_block.json");
        }

    }

    static class LanguagesImpl extends Minecraft1140PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> lmo() {
            return get("lang/lmo.json");
        }

        @Override
        public @Nullable Resource<Language> lzh() {
            return get("lang/lzh.json");
        }

        @Override
        public @Nullable Resource<Language> rpr() {
            return get("lang/rpr.json");
        }

        @Override
        public @Nullable Resource<Language> zhHk() {
            return get("lang/zh_hk.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1140PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag beeGrowables() {
            return Feature.Tag.of("minecraft", "bee_growables");
        }

        @Override
        public @NotNull Feature.Tag beehives() {
            return Feature.Tag.of("minecraft", "beehives");
        }

        @Override
        public @NotNull Feature.Tag crops() {
            return Feature.Tag.of("minecraft", "crops");
        }

        @Override
        public @NotNull Feature.Tag flowers() {
            return Feature.Tag.of("minecraft", "flowers");
        }

        @Override
        public @NotNull Feature.Tag portals() {
            return Feature.Tag.of("minecraft", "portals");
        }

        @Override
        public @NotNull Feature.Tag shulkerBoxes() {
            return Feature.Tag.of("minecraft", "shulker_boxes");
        }

        @Override
        public @NotNull Feature.Tag tallFlowers() {
            return Feature.Tag.of("minecraft", "tall_flowers");
        }

    }

    static class ItemTagsImpl extends Minecraft1140PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag flowers() {
            return Feature.Tag.of("minecraft", "flowers");
        }

        @Override
        public @NotNull Feature.Tag lecternBooks() {
            return Feature.Tag.of("minecraft", "lectern_books");
        }

        @Override
        public @NotNull Feature.Tag tallFlowers() {
            return Feature.Tag.of("minecraft", "tall_flowers");
        }

    }

    static class EntityTagsImpl extends Minecraft1140PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag arrows() {
            return Feature.Tag.of("minecraft", "arrows");
        }

        @Override
        public @NotNull Feature.Tag beehiveInhabitors() {
            return Feature.Tag.of("minecraft", "beehive_inhabitors");
        }

    }

}
