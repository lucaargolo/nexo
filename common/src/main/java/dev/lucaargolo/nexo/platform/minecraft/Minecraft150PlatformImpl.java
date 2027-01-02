package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft121Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft146Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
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

public final class Minecraft150PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft150Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Minecraft146Platform.Sounds sounds;
    private @Nullable Minecraft146Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft121Platform.Biomes biomes;
    private @Nullable Minecraft100Platform.Decorations decorations;
    private @Nullable Minecraft142Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft100Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft100Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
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
    private @Nullable Minecraft100Platform.SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable Minecraft100Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft142Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft100Platform.RenderLayers renderLayers;
    private @Nullable Minecraft142Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Signals signals;
    private @Nullable Minecraft146Platform.Colors colors;

    public Minecraft150PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.5";
    }

    @Override
    public int dataVersion() {
        return 0;
    }

    @Override
    public int assetVersion() {
        return 0;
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
    public @NotNull Minecraft146Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft146PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft146Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft146PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft121Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft121PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft100Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft100PlatformImpl.DecorationsImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft100PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft100PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft100PlatformImpl.SoundChannelsImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new Minecraft100PlatformImpl.BiomeSoundsImpl(this.nexo);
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
    public @NotNull Signals signals() {
        if (this.signals == null) {
            this.signals = new SignalsImpl(this.nexo);
        }
        return this.signals;
    }

    @Override
    public @NotNull Minecraft146Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft146PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(294, Minecraft150PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(583, Minecraft150PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(74, Minecraft150PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(284, Minecraft146PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(51, Minecraft146PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(221, Minecraft150PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(29, Minecraft121PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(9, Minecraft100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(7, Minecraft142PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(38, Minecraft150PlatformImpl::applyCommandsMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft146PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "activator_rail", "daylight_detector", "dropper", "heavy_weighted_pressure_plate", "hopper", "light_weighted_pressure_plate", "nether_quartz_ore", "quartz_block",
                "quartz_slab", "quartz_stairs", "redstone_block", "trapped_chest"
        );
        map.put("block_of_redstone", "redstone_block");
        map.put("block_redstone", "redstone_block");
        map.put("chest_trap", "trapped_chest");
        map.put("daylight_sensor", "daylight_detector");
        map.put("netherquartz", "nether_quartz_ore");
        map.put("stairs_quartz", "quartz_stairs");
        map.put("weighted_plate_heavy", "heavy_weighted_pressure_plate");
        map.put("weighted_plate_light", "light_weighted_pressure_plate");
        map.put("weighted_pressure_plate_heavy", "heavy_weighted_pressure_plate");
        map.put("weighted_pressure_plate_light", "light_weighted_pressure_plate");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft146PlatformImpl.applyItemsMap(map);
        putSame(map,
                "activator_rail", "comparator", "daylight_detector", "dropper", "heavy_weighted_pressure_plate", "hopper", "hopper_minecart", "light_weighted_pressure_plate",
                "nether_brick", "nether_quartz_ore", "quartz", "quartz_block", "quartz_slab", "quartz_stairs", "redstone_block", "tnt_minecart",
                "trapped_chest"
        );
        map.put("block_of_redstone", "redstone_block");
        map.put("block_redstone", "redstone_block");
        map.put("chest_trap", "trapped_chest");
        map.put("daylight_sensor", "daylight_detector");
        map.put("minecart_hopper", "hopper_minecart");
        map.put("minecart_tnt", "tnt_minecart");
        map.put("minecart_with_hopper", "hopper_minecart");
        map.put("minecart_with_tnt", "tnt_minecart");
        map.put("nether_quartz", "quartz");
        map.put("netherbrick", "nether_brick");
        map.put("netherquartz", "quartz");
        map.put("redstone_comparator", "comparator");
        map.put("stairs_quartz", "quartz_stairs");
        map.put("weighted_plate_heavy", "heavy_weighted_pressure_plate");
        map.put("weighted_plate_light", "light_weighted_pressure_plate");
        map.put("weighted_pressure_plate_heavy", "heavy_weighted_pressure_plate");
        map.put("weighted_pressure_plate_light", "light_weighted_pressure_plate");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft146PlatformImpl.applyEntitiesMap(map);
        putSame(map, "chest_minecart", "furnace_minecart", "hopper_minecart", "spawner_minecart", "tnt_minecart");
        map.put("minecart_chest", "chest_minecart");
        map.put("minecart_furnace", "furnace_minecart");
        map.put("minecart_hopper", "hopper_minecart");
        map.put("minecart_rideable", "minecart");
        map.put("minecart_spawner", "spawner_minecart");
        map.put("minecart_tnt", "tnt_minecart");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft146PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/activator_rail", "blocks/daylight_detector", "blocks/dropper", "blocks/heavy_weighted_pressure_plate", "blocks/hopper", "blocks/light_weighted_pressure_plate", "blocks/nether_quartz_ore", "blocks/quartz_block",
                "blocks/quartz_slab", "blocks/quartz_stairs", "blocks/redstone_block", "blocks/trapped_chest"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft144PlatformImpl.applyCommandsMap(map);
        putSame(map, "effect", "scoreboard");
    }

    static class BlocksImpl extends Minecraft146PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> activatorRail() {
            return get("activator_rail");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> daylightDetector() {
            return get("daylight_detector");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dropper() {
            return get("dropper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> heavyWeightedPressurePlate() {
            return get("heavy_weighted_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> hopper() {
            return get("hopper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightWeightedPressurePlate() {
            return get("light_weighted_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherQuartzOre() {
            return get("nether_quartz_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> quartzBlock() {
            return get("quartz_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> quartzSlab() {
            return get("quartz_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> quartzStairs() {
            return get("quartz_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redstoneBlock() {
            return get("redstone_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> trappedChest() {
            return get("trapped_chest");
        }

    }

    static class ItemsImpl extends Minecraft146PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> activatorRail() {
            return get("activator_rail");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> comparator() {
            return get("comparator");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> daylightDetector() {
            return get("daylight_detector");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dropper() {
            return get("dropper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> heavyWeightedPressurePlate() {
            return get("heavy_weighted_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hopper() {
            return get("hopper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hopperMinecart() {
            return get("hopper_minecart");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightWeightedPressurePlate() {
            return get("light_weighted_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherBrick() {
            return get("nether_brick");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherQuartzOre() {
            return get("nether_quartz_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> quartz() {
            return get("quartz");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> quartzBlock() {
            return get("quartz_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> quartzSlab() {
            return get("quartz_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> quartzStairs() {
            return get("quartz_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redstoneBlock() {
            return get("redstone_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tntMinecart() {
            return get("tnt_minecart");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> trappedChest() {
            return get("trapped_chest");
        }

    }

    static class EntitiesImpl extends Minecraft146PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> chestMinecart() {
            return get("chest_minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> furnaceMinecart() {
            return get("furnace_minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> hopperMinecart() {
            return get("hopper_minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> spawnerMinecart() {
            return get("spawner_minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> tntMinecart() {
            return get("tnt_minecart");
        }

    }

    static class LootsImpl extends Minecraft146PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksActivatorRail() {
            return get("blocks/activator_rail");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDaylightDetector() {
            return get("blocks/daylight_detector");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDropper() {
            return get("blocks/dropper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHeavyWeightedPressurePlate() {
            return get("blocks/heavy_weighted_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHopper() {
            return get("blocks/hopper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightWeightedPressurePlate() {
            return get("blocks/light_weighted_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksNetherQuartzOre() {
            return get("blocks/nether_quartz_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksQuartzBlock() {
            return get("blocks/quartz_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksQuartzSlab() {
            return get("blocks/quartz_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksQuartzStairs() {
            return get("blocks/quartz_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedstoneBlock() {
            return get("blocks/redstone_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTrappedChest() {
            return get("blocks/trapped_chest");
        }

    }

    static class CommandsImpl extends Minecraft144PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> effect() {
            return get("effect");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> scoreboard() {
            return get("scoreboard");
        }

    }

    static class ImagesImpl extends Minecraft146PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> environmentMoon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> environmentMoonPhases() {
            return get("textures/environment/moon_phases.png");
        }

        @Override
        public @Nullable Resource<Image> environmentSun() {
            return get("textures/environment/sun.png");
        }

        @Override
        public @Nullable Resource<Image> guiHopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemChestsTrapLarge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemChestsTrapSmall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksActivatorrail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksActivatorrailPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksAnvilBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksAnvilTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksAnvilTopDamaged1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksAnvilTopDamaged2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBeacon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBedFeetEnd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBedFeetSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBedFeetTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBedHeadEnd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBedHeadSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBedHeadTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBedrock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBlockdiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBlockemerald() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBlockgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBlockiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBlocklapis() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBlockredstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBookshelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBrewingstand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBrewingstandBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCactusBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCactusSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCactusTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCakeBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCakeInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCakeSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCakeTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCarrots0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCarrots1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCarrots2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCarrots3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCauldronBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCauldronInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCauldronSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCauldronTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth10() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth12() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth13() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth14() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth15() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCloth9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCocoa0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCocoa1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCocoa2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCommandblock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksComparator() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksComparatorLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCrops0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCrops1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCrops2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCrops3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCrops4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCrops5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCrops6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksCrops7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDaylightdetectorSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDaylightdetectorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDeadbush() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDestroy0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDestroy1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDestroy2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDestroy3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDestroy4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDestroy5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDestroy6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDestroy7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDestroy8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDestroy9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDetectorrail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDetectorrailOn() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDirt() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDispenserFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDispenserFrontVertical() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDoorironLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDoorironUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDoorwoodLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDoorwoodUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDragonegg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDropperFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksDropperFrontVertical() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksEnchantmentBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksEnchantmentSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksEnchantmentTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksEndframeEye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksEndframeSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksEndframeTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFarmlandDry() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFarmlandWet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFenceiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFire0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFire1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFlower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFlowerpot() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFurnaceFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFurnaceFrontLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFurnaceSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksFurnaceTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksGlass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksGoldenrail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksGoldenrailPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksGrassSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksGrassSideOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksGrassTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksGravel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksHellrock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksHellsand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksHopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksHopperInside() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksHopperTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksIce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksItemframeBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksJukeboxTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLadder() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLava() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLavaFlow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLeavesJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLeavesJungleOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLeavesOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLeavesSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLeavesSpruceOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLever() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksLightgem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMelonSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMelonTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMobspawner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMushroomBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMushroomInside() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMushroomRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMushroomSkinBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMushroomSkinRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMushroomSkinStem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMusicblock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMycelSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksMycelTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksNetherbrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksNetherquartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksNetherstalk0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksNetherstalk1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksNetherstalk2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksObsidian() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksOrecoal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksOrediamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksOreemerald() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksOregold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksOreiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksOrelapis() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksOreredstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPistonBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPistonInnerTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPistonSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPistonTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPistonTopSticky() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPortal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPotatoes0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPotatoes1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPotatoes2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPotatoes3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPumpkinFace() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPumpkinJack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPumpkinSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksPumpkinTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksQuartzblockBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksQuartzblockChiseled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksQuartzblockChiseledTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksQuartzblockLines() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksQuartzblockLinesTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksQuartzblockSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksQuartzblockTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRailTurn() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRedstonedustCross() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRedstonedustCrossOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRedstonedustLine() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRedstonedustLineOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRedstonelight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRedstonelightLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRedtorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRedtorchLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksReeds() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRepeater() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRepeaterLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksRose() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSandstoneBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSandstoneCarved() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSandstoneSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSandstoneSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSandstoneTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSaplingBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSaplingJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSaplingSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSnow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSnowSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksSponge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStemBent() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStemStraight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStonebrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStonebricksmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStonebricksmoothCarved() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStonebricksmoothCracked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStonebricksmoothMossy() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStonemoss() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStoneslabSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksStoneslabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTallgrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksThinglassTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTntBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTntSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTntTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTrapdoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTreeBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTreeJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTreeSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTreeSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTreeTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTripwire() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksTripwiresource() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksVine() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWater() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWaterFlow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWaterlily() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWeb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWhitestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWoodBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWoodJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWoodSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWorkbenchFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWorkbenchSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesBlocksWorkbenchTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsApple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsApplegold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsArrow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBeefcooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBeefraw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBlazepowder() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBlazerod() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBootschain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBootscloth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBootsclothOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBootsdiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBootsgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBootsiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBowPull0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBowPull1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBowPull2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBowl() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBread() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBrewingstand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBucket() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBucketlava() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsBucketwater() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsCake() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsCarrotgolden() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsCarrotonastick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsCarrots() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsCauldron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsChestplatechain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsChestplatecloth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsChestplateclothOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsChestplatediamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsChestplategold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsChestplateiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsChickencooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsChickenraw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsClock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsCoal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsComparator() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsCompass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsCookie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDiode() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDooriron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDoorwood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderLightblue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsDyepowderYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsEmerald() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsEmptymap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsEnchantedbook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsEnderpearl() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsExpbottle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsEyeofender() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFeather() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFermentedspidereye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFireball() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFireworks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFireworkscharge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFireworkschargeOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFishcooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFishingrod() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFishingrodEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFishraw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFlint() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFlintandsteel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFlowerpot() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsFrame() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsGhasttear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsGlassbottle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsGoldnugget() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHatchetdiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHatchetgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHatchetiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHatchetstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHatchetwood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHelmetchain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHelmetcloth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHelmetclothOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHelmetdiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHelmetgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHelmetiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHoediamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHoegold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHoeiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHoestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHoewood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsHopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsIngotgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsIngotiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsLeather() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsLeggingschain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsLeggingscloth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsLeggingsclothOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsLeggingsdiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsLeggingsgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsLeggingsiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMagmacream() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMelon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMilk() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMinecart() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMinecartchest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMinecartfurnace() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMinecarthopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMinecarttnt() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMonsterplacer() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMonsterplacerOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsMushroomstew() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsNetherbrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsNetherquartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsNetherstalkseeds() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsNetherstar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPainting() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPaper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPickaxediamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPickaxegold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPickaxeiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPickaxestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPickaxewood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPorkchopcooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPorkchopraw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPotato() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPotatobaked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPotatopoisonous() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPotion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPotionContents() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPotionSplash() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsPumpkinpie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsQuiver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecord11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecord13() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecordBlocks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecordCat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecordChirp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecordFar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecordMall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecordMellohi() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecordStal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecordStrad() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecordWait() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRecordWard() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRedstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsReeds() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRottenflesh() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsRuby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSeeds() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSeedsMelon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSeedsPumpkin() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsShears() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsShoveldiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsShovelgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsShoveliron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsShovelstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsShovelwood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSkullChar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSkullCreeper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSkullSkeleton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSkullWither() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSkullZombie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSlimeball() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSlotEmptyBoots() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSlotEmptyChestplate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSlotEmptyHelmet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSlotEmptyLeggings() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSnowball() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSpeckledmelon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSpidereye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsStick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsString() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSugar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSulphur() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSworddiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSwordgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSwordiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSwordstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsSwordwood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsWheat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsWritingbook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsWrittenbook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> texturesItemsYellowdust() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft146PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockActivatorRail() {
            return get("models/block/activator_rail.json");
        }

        @Override
        public @Nullable Resource<Model> blockDaylightDetector() {
            return get("models/block/daylight_detector.json");
        }

        @Override
        public @Nullable Resource<Model> blockDropper() {
            return get("models/block/dropper.json");
        }

        @Override
        public @Nullable Resource<Model> blockHeavyWeightedPressurePlate() {
            return get("models/block/heavy_weighted_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockHopper() {
            return get("models/block/hopper.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightWeightedPressurePlate() {
            return get("models/block/light_weighted_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> blockNetherQuartzOre() {
            return get("models/block/nether_quartz_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockQuartzBlock() {
            return get("models/block/quartz_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockQuartzSlab() {
            return get("models/block/quartz_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockQuartzStairs() {
            return get("models/block/quartz_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedstoneBlock() {
            return get("models/block/redstone_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockTrappedChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemActivatorRail() {
            return get("models/item/activator_rail.json");
        }

        @Override
        public @Nullable Resource<Model> itemComparator() {
            return get("models/item/comparator.json");
        }

        @Override
        public @Nullable Resource<Model> itemDaylightDetector() {
            return get("models/item/daylight_detector.json");
        }

        @Override
        public @Nullable Resource<Model> itemDropper() {
            return get("models/item/dropper.json");
        }

        @Override
        public @Nullable Resource<Model> itemHeavyWeightedPressurePlate() {
            return get("models/item/heavy_weighted_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemHopper() {
            return get("models/item/hopper.json");
        }

        @Override
        public @Nullable Resource<Model> itemHopperMinecart() {
            return get("models/item/hopper_minecart.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightWeightedPressurePlate() {
            return get("models/item/light_weighted_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetherBrick() {
            return get("models/item/nether_brick.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetherQuartzOre() {
            return get("models/item/nether_quartz_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemQuartz() {
            return get("models/item/quartz.json");
        }

        @Override
        public @Nullable Resource<Model> itemQuartzBlock() {
            return get("models/item/quartz_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemQuartzSlab() {
            return get("models/item/quartz_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemQuartzStairs() {
            return get("models/item/quartz_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedstoneBlock() {
            return get("models/item/redstone_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemTntMinecart() {
            return get("models/item/tnt_minecart.json");
        }

        @Override
        public @Nullable Resource<Model> itemTrappedChest() {
            return get("models/item/trapped_chest.json");
        }

    }

    static class LanguagesImpl extends Minecraft131PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> kwGb() {
            return get("lang/kw_gb.json");
        }

        @Override
        public @Nullable Resource<Language> noNo() {
            return get("lang/no_no.json");
        }

    }

    static class SignalsImpl extends Minecraft100PlatformImpl.SignalsImpl implements Signals {

        public SignalsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.Signal> analog() {
            return this.nexo.createKey("minecraft", "analog");
        }

    }

}
