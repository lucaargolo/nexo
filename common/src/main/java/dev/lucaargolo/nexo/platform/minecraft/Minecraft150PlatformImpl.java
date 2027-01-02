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
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Keys keys;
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
            this.properties = new Minecraft100PlatformImpl.PropertiesImpl();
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
    public @NotNull Minecraft100Platform.Tags tags() {
        if (this.tags == null) {
            this.tags = new Minecraft100PlatformImpl.TagsImpl();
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
        result.put(Feature.Type.SOUND, buildMap(283, Minecraft146PlatformImpl::applySoundsMap));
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

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft131Platform.LootsChest chest;
        private @Nullable Minecraft142Platform.LootsEntity entity;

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
        public @NotNull Minecraft131Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft131PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft142Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft142PlatformImpl.LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.ImagesAchievement achievement;
        private @Nullable Minecraft142Platform.ImagesArmor armor;
        private @Nullable Minecraft100Platform.ImagesArt art;
        private @Nullable ImagesEnvironment environment;
        private @Nullable Minecraft110Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft142Platform.ImagesMisc misc;
        private @Nullable Minecraft142Platform.ImagesMob mob;
        private @Nullable ImagesTextures textures;
        private @Nullable Minecraft100Platform.ImagesTitle title;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesAchievement achievement() {
            if (this.achievement == null) {
                this.achievement = new Minecraft100PlatformImpl.ImagesAchievementImpl(this.nexo);
            }
            return this.achievement;
        }

        @Override
        public @NotNull Minecraft142Platform.ImagesArmor armor() {
            if (this.armor == null) {
                this.armor = new Minecraft142PlatformImpl.ImagesArmorImpl(this.nexo);
            }
            return this.armor;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesArt art() {
            if (this.art == null) {
                this.art = new Minecraft100PlatformImpl.ImagesArtImpl(this.nexo);
            }
            return this.art;
        }

        @Override
        public @NotNull ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new ImagesEnvironmentImpl(this.nexo);
            }
            return this.environment;
        }

        @Override
        public @NotNull Minecraft110Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft110PlatformImpl.ImagesFontImpl(this.nexo);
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
        public @NotNull Minecraft142Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft142PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft142Platform.ImagesMob mob() {
            if (this.mob == null) {
                this.mob = new Minecraft142PlatformImpl.ImagesMobImpl(this.nexo);
            }
            return this.mob;
        }

        @Override
        public @NotNull ImagesTextures textures() {
            if (this.textures == null) {
                this.textures = new ImagesTexturesImpl(this.nexo);
            }
            return this.textures;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesTitle title() {
            if (this.title == null) {
                this.title = new Minecraft100PlatformImpl.ImagesTitleImpl(this.nexo);
            }
            return this.title;
        }

        @Override
        public @Nullable Resource<Image> pack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particles() {
            return null;
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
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

    static class KeysImpl implements Keys {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.BlockShapes blockShape;
        private @Nullable Minecraft142Platform.BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable Minecraft100Platform.BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable Minecraft100Platform.FluidSounds fluidSound;
        private @Nullable Minecraft100Platform.SoundChannels soundChannel;
        private @Nullable Minecraft100Platform.BiomeColors biomeColor;
        private @Nullable Minecraft100Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable Minecraft142Platform.SpawnCategories spawnCategory;
        private @Nullable Minecraft100Platform.RenderLayers renderLayer;
        private @Nullable Minecraft142Platform.ModelTransforms modelTransform;
        private @Nullable Minecraft100Platform.ModelLights modelLight;
        private @Nullable Minecraft100Platform.LightLayers lightLayer;
        private @Nullable Signals signal;

        public KeysImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockShapes blockShape() {
            if (this.blockShape == null) {
                this.blockShape = new Minecraft100PlatformImpl.BlockShapesImpl(this.nexo);
            }
            return this.blockShape;
        }

        @Override
        public @NotNull Minecraft142Platform.BlockSounds blockSound() {
            if (this.blockSound == null) {
                this.blockSound = new Minecraft142PlatformImpl.BlockSoundsImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.BlockMobilities blockMobility() {
            if (this.blockMobility == null) {
                this.blockMobility = new Minecraft100PlatformImpl.BlockMobilitiesImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.FluidSounds fluidSound() {
            if (this.fluidSound == null) {
                this.fluidSound = new Minecraft100PlatformImpl.FluidSoundsImpl(this.nexo);
            }
            return this.fluidSound;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new Minecraft100PlatformImpl.SoundChannelsImpl(this.nexo);
            }
            return this.soundChannel;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new Minecraft100PlatformImpl.BiomeColorsImpl(this.nexo);
            }
            return this.biomeColor;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomeSounds biomeSound() {
            if (this.biomeSound == null) {
                this.biomeSound = new Minecraft100PlatformImpl.BiomeSoundsImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new Minecraft100PlatformImpl.RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull Minecraft142Platform.ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new Minecraft142PlatformImpl.ModelTransformsImpl(this.nexo);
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
        public @NotNull Signals signal() {
            if (this.signal == null) {
                this.signal = new SignalsImpl(this.nexo);
            }
            return this.signal;
        }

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

    static class LootsBlockImpl extends Minecraft146PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> activatorRail() {
            return get("blocks/activator_rail");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> daylightDetector() {
            return get("blocks/daylight_detector");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dropper() {
            return get("blocks/dropper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heavyWeightedPressurePlate() {
            return get("blocks/heavy_weighted_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> hopper() {
            return get("blocks/hopper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightWeightedPressurePlate() {
            return get("blocks/light_weighted_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherQuartzOre() {
            return get("blocks/nether_quartz_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> quartzBlock() {
            return get("blocks/quartz_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> quartzSlab() {
            return get("blocks/quartz_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> quartzStairs() {
            return get("blocks/quartz_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redstoneBlock() {
            return get("blocks/redstone_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trappedChest() {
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

    static class ImagesEnvironmentImpl extends Minecraft100PlatformImpl.ImagesEnvironmentImpl implements ImagesEnvironment {

        public ImagesEnvironmentImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> moon() {
            return get("textures/environment/moon_phases.png");
        }

        @Override
        public @Nullable Resource<Image> moonPhases() {
            return get("textures/environment/moon_phases.png");
        }

        @Override
        public @Nullable Resource<Image> sun() {
            return get("textures/environment/sun.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft142PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> hopper() {
            return get("textures/gui/container/hopper.png");
        }

    }

    static class ImagesItemImpl extends Minecraft146PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> chestsTrapLarge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestsTrapSmall() {
            return get("textures/entity/chest/trapped.png");
        }

    }

    static class ImagesTexturesImpl implements ImagesTextures {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesTexturesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> blocksActivatorrail() {
            return get("textures/block/activator_rail.png");
        }

        @Override
        public @Nullable Resource<Image> blocksActivatorrailPowered() {
            return get("textures/block/activator_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> blocksAnvilBase() {
            return get("textures/block/anvil.png");
        }

        @Override
        public @Nullable Resource<Image> blocksAnvilTop() {
            return get("textures/block/anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksAnvilTopDamaged1() {
            return get("textures/block/chipped_anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksAnvilTopDamaged2() {
            return get("textures/block/damaged_anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBeacon() {
            return get("textures/block/beacon.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBedFeetEnd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBedFeetSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBedFeetTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBedHeadEnd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBedHeadSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBedHeadTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBedrock() {
            return get("textures/block/bedrock.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBlockdiamond() {
            return get("textures/block/diamond_block.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBlockemerald() {
            return get("textures/block/emerald_block.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBlockgold() {
            return get("textures/block/gold_block.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBlockiron() {
            return get("textures/block/iron_block.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBlocklapis() {
            return get("textures/block/lapis_block.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBlockredstone() {
            return get("textures/block/redstone_block.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBookshelf() {
            return get("textures/block/bookshelf.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBrewingstand() {
            return get("textures/block/brewing_stand.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBrewingstandBase() {
            return get("textures/block/brewing_stand_base.png");
        }

        @Override
        public @Nullable Resource<Image> blocksBrick() {
            return get("textures/block/bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCactusBottom() {
            return get("textures/block/cactus_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCactusSide() {
            return get("textures/block/cactus_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCactusTop() {
            return get("textures/block/cactus_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCakeBottom() {
            return get("textures/block/cake_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCakeInner() {
            return get("textures/block/cake_inner.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCakeSide() {
            return get("textures/block/cake_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCakeTop() {
            return get("textures/block/cake_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCarrots0() {
            return get("textures/block/carrots_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCarrots1() {
            return get("textures/block/carrots_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCarrots2() {
            return get("textures/block/carrots_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCarrots3() {
            return get("textures/block/carrots_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCauldronBottom() {
            return get("textures/block/cauldron_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCauldronInner() {
            return get("textures/block/cauldron_inner.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCauldronSide() {
            return get("textures/block/cauldron_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCauldronTop() {
            return get("textures/block/cauldron_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksClay() {
            return get("textures/block/clay.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth0() {
            return get("textures/block/white_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth1() {
            return get("textures/block/orange_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth10() {
            return get("textures/block/purple_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth11() {
            return get("textures/block/blue_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth12() {
            return get("textures/block/brown_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth13() {
            return get("textures/block/green_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth14() {
            return get("textures/block/red_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth15() {
            return get("textures/block/black_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth2() {
            return get("textures/block/magenta_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth3() {
            return get("textures/block/light_blue_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth4() {
            return get("textures/block/yellow_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth5() {
            return get("textures/block/lime_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth6() {
            return get("textures/block/pink_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth7() {
            return get("textures/block/gray_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth8() {
            return get("textures/block/light_gray_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCloth9() {
            return get("textures/block/cyan_wool.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCocoa0() {
            return get("textures/block/cocoa_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCocoa1() {
            return get("textures/block/cocoa_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCocoa2() {
            return get("textures/block/cocoa_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCommandblock() {
            return get("textures/block/command_block_back.png");
        }

        @Override
        public @Nullable Resource<Image> blocksComparator() {
            return get("textures/block/comparator.png");
        }

        @Override
        public @Nullable Resource<Image> blocksComparatorLit() {
            return get("textures/block/comparator_on.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCrops0() {
            return get("textures/block/wheat_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCrops1() {
            return get("textures/block/wheat_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCrops2() {
            return get("textures/block/wheat_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCrops3() {
            return get("textures/block/wheat_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCrops4() {
            return get("textures/block/wheat_stage4.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCrops5() {
            return get("textures/block/wheat_stage5.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCrops6() {
            return get("textures/block/wheat_stage6.png");
        }

        @Override
        public @Nullable Resource<Image> blocksCrops7() {
            return get("textures/block/wheat_stage7.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDaylightdetectorSide() {
            return get("textures/block/daylight_detector_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDaylightdetectorTop() {
            return get("textures/block/daylight_detector_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDeadbush() {
            return get("textures/block/dead_bush.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy0() {
            return get("textures/block/destroy_stage_0.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy1() {
            return get("textures/block/destroy_stage_1.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy2() {
            return get("textures/block/destroy_stage_2.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy3() {
            return get("textures/block/destroy_stage_3.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy4() {
            return get("textures/block/destroy_stage_4.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy5() {
            return get("textures/block/destroy_stage_5.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy6() {
            return get("textures/block/destroy_stage_6.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy7() {
            return get("textures/block/destroy_stage_7.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy8() {
            return get("textures/block/destroy_stage_8.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy9() {
            return get("textures/block/destroy_stage_9.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDetectorrail() {
            return get("textures/block/detector_rail.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDetectorrailOn() {
            return get("textures/block/detector_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDirt() {
            return get("textures/block/dirt.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDispenserFront() {
            return get("textures/block/dispenser_front.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDispenserFrontVertical() {
            return get("textures/block/dispenser_front_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDoorironLower() {
            return get("textures/block/iron_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDoorironUpper() {
            return get("textures/block/iron_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDoorwoodLower() {
            return get("textures/block/oak_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDoorwoodUpper() {
            return get("textures/block/oak_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDragonegg() {
            return get("textures/block/dragon_egg.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDropperFront() {
            return get("textures/block/dropper_front.png");
        }

        @Override
        public @Nullable Resource<Image> blocksDropperFrontVertical() {
            return get("textures/block/dropper_front_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> blocksEnchantmentBottom() {
            return get("textures/block/enchanting_table_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksEnchantmentSide() {
            return get("textures/block/enchanting_table_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksEnchantmentTop() {
            return get("textures/block/enchanting_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksEndframeEye() {
            return get("textures/block/end_portal_frame_eye.png");
        }

        @Override
        public @Nullable Resource<Image> blocksEndframeSide() {
            return get("textures/block/end_portal_frame_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksEndframeTop() {
            return get("textures/block/end_portal_frame_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFarmlandDry() {
            return get("textures/block/farmland.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFarmlandWet() {
            return get("textures/block/farmland_moist.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFenceiron() {
            return get("textures/block/iron_bars.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFern() {
            return get("textures/block/fern.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFire0() {
            return get("textures/block/fire_0.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFire1() {
            return get("textures/block/fire_1.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFlower() {
            return get("textures/block/dandelion.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFlowerpot() {
            return get("textures/block/flower_pot.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFurnaceFront() {
            return get("textures/block/furnace_front.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFurnaceFrontLit() {
            return get("textures/block/furnace_front_on.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFurnaceSide() {
            return get("textures/block/furnace_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksFurnaceTop() {
            return get("textures/block/furnace_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksGlass() {
            return get("textures/block/glass.png");
        }

        @Override
        public @Nullable Resource<Image> blocksGoldenrail() {
            return get("textures/block/powered_rail.png");
        }

        @Override
        public @Nullable Resource<Image> blocksGoldenrailPowered() {
            return get("textures/block/powered_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> blocksGrassSide() {
            return get("textures/block/grass_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksGrassSideOverlay() {
            return get("textures/block/grass_block_side_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> blocksGrassTop() {
            return get("textures/block/grass_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksGravel() {
            return get("textures/block/gravel.png");
        }

        @Override
        public @Nullable Resource<Image> blocksHellrock() {
            return get("textures/block/netherrack.png");
        }

        @Override
        public @Nullable Resource<Image> blocksHellsand() {
            return get("textures/block/soul_sand.png");
        }

        @Override
        public @Nullable Resource<Image> blocksHopper() {
            return get("textures/block/hopper_outside.png");
        }

        @Override
        public @Nullable Resource<Image> blocksHopperInside() {
            return get("textures/block/hopper_inside.png");
        }

        @Override
        public @Nullable Resource<Image> blocksHopperTop() {
            return get("textures/block/hopper_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksIce() {
            return get("textures/block/ice.png");
        }

        @Override
        public @Nullable Resource<Image> blocksItemframeBack() {
            return get("textures/block/item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> blocksJukeboxTop() {
            return get("textures/block/jukebox_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLadder() {
            return get("textures/block/ladder.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLava() {
            return get("textures/block/lava_still.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLavaFlow() {
            return get("textures/block/lava_flow.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLeaves() {
            return get("textures/block/oak_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLeavesJungle() {
            return get("textures/block/jungle_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLeavesJungleOpaque() {
            return get("textures/block/jungle_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLeavesOpaque() {
            return get("textures/block/oak_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLeavesSpruce() {
            return get("textures/block/spruce_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLeavesSpruceOpaque() {
            return get("textures/block/spruce_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLever() {
            return get("textures/block/lever.png");
        }

        @Override
        public @Nullable Resource<Image> blocksLightgem() {
            return get("textures/block/glowstone.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMelonSide() {
            return get("textures/block/melon_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMelonTop() {
            return get("textures/block/melon_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMobspawner() {
            return get("textures/block/spawner.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomBrown() {
            return get("textures/block/brown_mushroom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomInside() {
            return get("textures/block/mushroom_block_inside.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomRed() {
            return get("textures/block/red_mushroom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomSkinBrown() {
            return get("textures/block/brown_mushroom_block.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomSkinRed() {
            return get("textures/block/red_mushroom_block.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomSkinStem() {
            return get("textures/block/mushroom_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMusicblock() {
            return get("textures/block/note_block.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMycelSide() {
            return get("textures/block/mycelium_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksMycelTop() {
            return get("textures/block/mycelium_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksNetherbrick() {
            return get("textures/block/nether_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksNetherquartz() {
            return get("textures/block/nether_quartz_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blocksNetherstalk0() {
            return get("textures/block/nether_wart_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blocksNetherstalk1() {
            return get("textures/block/nether_wart_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blocksNetherstalk2() {
            return get("textures/block/nether_wart_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blocksObsidian() {
            return get("textures/block/obsidian.png");
        }

        @Override
        public @Nullable Resource<Image> blocksOrecoal() {
            return get("textures/block/coal_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blocksOrediamond() {
            return get("textures/block/diamond_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blocksOreemerald() {
            return get("textures/block/emerald_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blocksOregold() {
            return get("textures/block/gold_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blocksOreiron() {
            return get("textures/block/iron_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blocksOrelapis() {
            return get("textures/block/lapis_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blocksOreredstone() {
            return get("textures/block/redstone_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPistonBottom() {
            return get("textures/block/piston_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPistonInnerTop() {
            return get("textures/block/piston_inner.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPistonSide() {
            return get("textures/block/piston_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPistonTop() {
            return get("textures/block/piston_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPistonTopSticky() {
            return get("textures/block/piston_top_sticky.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPortal() {
            return get("textures/block/nether_portal.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPotatoes0() {
            return get("textures/block/potatoes_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPotatoes1() {
            return get("textures/block/potatoes_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPotatoes2() {
            return get("textures/block/potatoes_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPotatoes3() {
            return get("textures/block/potatoes_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPumpkinFace() {
            return get("textures/block/carved_pumpkin.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPumpkinJack() {
            return get("textures/block/jack_o_lantern.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPumpkinSide() {
            return get("textures/block/pumpkin_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksPumpkinTop() {
            return get("textures/block/pumpkin_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockBottom() {
            return get("textures/block/quartz_block_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockChiseled() {
            return get("textures/block/chiseled_quartz_block.png");
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockChiseledTop() {
            return get("textures/block/chiseled_quartz_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockLines() {
            return get("textures/block/quartz_pillar.png");
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockLinesTop() {
            return get("textures/block/quartz_pillar_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockSide() {
            return get("textures/block/quartz_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockTop() {
            return get("textures/block/quartz_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRail() {
            return get("textures/block/rail.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRailTurn() {
            return get("textures/block/rail_corner.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonedustCross() {
            return get("textures/block/redstone_dust_dot.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonedustCrossOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonedustLine() {
            return get("textures/block/redstone_dust_line0.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonedustLineOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonelight() {
            return get("textures/block/redstone_lamp.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonelightLit() {
            return get("textures/block/redstone_lamp_on.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRedtorch() {
            return get("textures/block/redstone_torch_off.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRedtorchLit() {
            return get("textures/block/redstone_torch.png");
        }

        @Override
        public @Nullable Resource<Image> blocksReeds() {
            return get("textures/block/sugar_cane.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRepeater() {
            return get("textures/block/repeater.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRepeaterLit() {
            return get("textures/block/repeater_on.png");
        }

        @Override
        public @Nullable Resource<Image> blocksRose() {
            return get("textures/block/poppy.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSand() {
            return get("textures/block/sand.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSandstoneBottom() {
            return get("textures/block/sandstone_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSandstoneCarved() {
            return get("textures/block/chiseled_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSandstoneSide() {
            return get("textures/block/sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSandstoneSmooth() {
            return get("textures/block/cut_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSandstoneTop() {
            return get("textures/block/sandstone_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSapling() {
            return get("textures/block/oak_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSaplingBirch() {
            return get("textures/block/birch_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSaplingJungle() {
            return get("textures/block/jungle_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSaplingSpruce() {
            return get("textures/block/spruce_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSnow() {
            return get("textures/block/snow.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSnowSide() {
            return get("textures/block/grass_block_snow.png");
        }

        @Override
        public @Nullable Resource<Image> blocksSponge() {
            return get("textures/block/sponge.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStemBent() {
            return get("textures/block/attached_melon_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStemStraight() {
            return get("textures/block/melon_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStone() {
            return get("textures/block/stone.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStonebrick() {
            return get("textures/block/stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStonebricksmooth() {
            return get("textures/block/stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStonebricksmoothCarved() {
            return get("textures/block/chiseled_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStonebricksmoothCracked() {
            return get("textures/block/cracked_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStonebricksmoothMossy() {
            return get("textures/block/mossy_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStonemoss() {
            return get("textures/block/mossy_cobblestone.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStoneslabSide() {
            return get("textures/block/smooth_stone_slab_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksStoneslabTop() {
            return get("textures/block/smooth_stone.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTallgrass() {
            return get("textures/block/short_grass.png");
        }

        @Override
        public @Nullable Resource<Image> blocksThinglassTop() {
            return get("textures/block/glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTntBottom() {
            return get("textures/block/tnt_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTntSide() {
            return get("textures/block/tnt_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTntTop() {
            return get("textures/block/tnt_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTorch() {
            return get("textures/block/torch.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTrapdoor() {
            return get("textures/block/oak_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTreeBirch() {
            return get("textures/block/birch_log.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTreeJungle() {
            return get("textures/block/jungle_log.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTreeSide() {
            return get("textures/block/oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTreeSpruce() {
            return get("textures/block/spruce_log.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTreeTop() {
            return get("textures/block/oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTripwire() {
            return get("textures/block/tripwire.png");
        }

        @Override
        public @Nullable Resource<Image> blocksTripwiresource() {
            return get("textures/block/tripwire_hook.png");
        }

        @Override
        public @Nullable Resource<Image> blocksVine() {
            return get("textures/block/vine.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWater() {
            return get("textures/block/water_still.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWaterFlow() {
            return get("textures/block/water_flow.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWaterlily() {
            return get("textures/block/lily_pad.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWeb() {
            return get("textures/block/cobweb.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWhitestone() {
            return get("textures/block/end_stone.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWood() {
            return get("textures/block/oak_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWoodBirch() {
            return get("textures/block/birch_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWoodJungle() {
            return get("textures/block/jungle_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWoodSpruce() {
            return get("textures/block/spruce_planks.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWorkbenchFront() {
            return get("textures/block/crafting_table_front.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWorkbenchSide() {
            return get("textures/block/crafting_table_side.png");
        }

        @Override
        public @Nullable Resource<Image> blocksWorkbenchTop() {
            return get("textures/block/crafting_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> itemsApple() {
            return get("textures/item/apple.png");
        }

        @Override
        public @Nullable Resource<Image> itemsApplegold() {
            return get("textures/item/golden_apple.png");
        }

        @Override
        public @Nullable Resource<Image> itemsArrow() {
            return get("textures/item/arrow.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBeefcooked() {
            return get("textures/item/cooked_beef.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBeefraw() {
            return get("textures/item/beef.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBlazepowder() {
            return get("textures/item/blaze_powder.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBlazerod() {
            return get("textures/item/blaze_rod.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBoat() {
            return get("textures/item/oak_boat.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBone() {
            return get("textures/item/bone.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBook() {
            return get("textures/item/book.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBootschain() {
            return get("textures/item/chainmail_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBootscloth() {
            return get("textures/item/leather_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBootsclothOverlay() {
            return get("textures/item/leather_boots_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBootsdiamond() {
            return get("textures/item/diamond_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBootsgold() {
            return get("textures/item/golden_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBootsiron() {
            return get("textures/item/iron_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBow() {
            return get("textures/item/bow.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBowPull0() {
            return get("textures/item/bow_pulling_0.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBowPull1() {
            return get("textures/item/bow_pulling_1.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBowPull2() {
            return get("textures/item/bow_pulling_2.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBowl() {
            return get("textures/item/bowl.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBread() {
            return get("textures/item/bread.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBrewingstand() {
            return get("textures/item/brewing_stand.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBrick() {
            return get("textures/item/brick.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBucket() {
            return get("textures/item/bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBucketlava() {
            return get("textures/item/lava_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBucketwater() {
            return get("textures/item/water_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemsCake() {
            return get("textures/item/cake.png");
        }

        @Override
        public @Nullable Resource<Image> itemsCarrotgolden() {
            return get("textures/item/golden_carrot.png");
        }

        @Override
        public @Nullable Resource<Image> itemsCarrotonastick() {
            return get("textures/item/carrot_on_a_stick.png");
        }

        @Override
        public @Nullable Resource<Image> itemsCarrots() {
            return get("textures/item/carrot.png");
        }

        @Override
        public @Nullable Resource<Image> itemsCauldron() {
            return get("textures/item/cauldron.png");
        }

        @Override
        public @Nullable Resource<Image> itemsChestplatechain() {
            return get("textures/item/chainmail_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemsChestplatecloth() {
            return get("textures/item/leather_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemsChestplateclothOverlay() {
            return get("textures/item/leather_chestplate_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemsChestplatediamond() {
            return get("textures/item/diamond_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemsChestplategold() {
            return get("textures/item/golden_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemsChestplateiron() {
            return get("textures/item/iron_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemsChickencooked() {
            return get("textures/item/cooked_chicken.png");
        }

        @Override
        public @Nullable Resource<Image> itemsChickenraw() {
            return get("textures/item/chicken.png");
        }

        @Override
        public @Nullable Resource<Image> itemsClay() {
            return get("textures/item/clay_ball.png");
        }

        @Override
        public @Nullable Resource<Image> itemsClock() {
            return get("textures/item/clock_00.png");
        }

        @Override
        public @Nullable Resource<Image> itemsCoal() {
            return get("textures/item/coal.png");
        }

        @Override
        public @Nullable Resource<Image> itemsComparator() {
            return get("textures/item/comparator.png");
        }

        @Override
        public @Nullable Resource<Image> itemsCompass() {
            return get("textures/item/compass_00.png");
        }

        @Override
        public @Nullable Resource<Image> itemsCookie() {
            return get("textures/item/cookie.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDiamond() {
            return get("textures/item/diamond.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDiode() {
            return get("textures/item/repeater.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDooriron() {
            return get("textures/item/iron_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDoorwood() {
            return get("textures/item/oak_door.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderBlack() {
            return get("textures/item/ink_sac.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderBlue() {
            return get("textures/item/lapis_lazuli.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderBrown() {
            return get("textures/item/cocoa_beans.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderCyan() {
            return get("textures/item/cyan_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderGray() {
            return get("textures/item/gray_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderGreen() {
            return get("textures/item/green_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderLightblue() {
            return get("textures/item/light_blue_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderLime() {
            return get("textures/item/lime_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderMagenta() {
            return get("textures/item/magenta_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderOrange() {
            return get("textures/item/orange_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderPink() {
            return get("textures/item/pink_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderPurple() {
            return get("textures/item/purple_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderRed() {
            return get("textures/item/red_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderSilver() {
            return get("textures/item/light_gray_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderWhite() {
            return get("textures/item/bone_meal.png");
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderYellow() {
            return get("textures/item/yellow_dye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsEgg() {
            return get("textures/item/egg.png");
        }

        @Override
        public @Nullable Resource<Image> itemsEmerald() {
            return get("textures/item/emerald.png");
        }

        @Override
        public @Nullable Resource<Image> itemsEmptymap() {
            return get("textures/item/map.png");
        }

        @Override
        public @Nullable Resource<Image> itemsEnchantedbook() {
            return get("textures/item/enchanted_book.png");
        }

        @Override
        public @Nullable Resource<Image> itemsEnderpearl() {
            return get("textures/item/ender_pearl.png");
        }

        @Override
        public @Nullable Resource<Image> itemsExpbottle() {
            return get("textures/item/experience_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> itemsEyeofender() {
            return get("textures/item/ender_eye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFeather() {
            return get("textures/item/feather.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFermentedspidereye() {
            return get("textures/item/fermented_spider_eye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFireball() {
            return get("textures/item/fire_charge.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFireworks() {
            return get("textures/item/firework_rocket.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFireworkscharge() {
            return get("textures/item/firework_star.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFireworkschargeOverlay() {
            return get("textures/item/firework_star_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFishcooked() {
            return get("textures/item/cooked_cod.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFishingrod() {
            return get("textures/item/fishing_rod.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFishingrodEmpty() {
            return get("textures/item/fishing_rod_cast.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFishraw() {
            return get("textures/item/cod.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFlint() {
            return get("textures/item/flint.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFlintandsteel() {
            return get("textures/item/flint_and_steel.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFlowerpot() {
            return get("textures/item/flower_pot.png");
        }

        @Override
        public @Nullable Resource<Image> itemsFrame() {
            return get("textures/item/item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> itemsGhasttear() {
            return get("textures/item/ghast_tear.png");
        }

        @Override
        public @Nullable Resource<Image> itemsGlassbottle() {
            return get("textures/item/glass_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> itemsGoldnugget() {
            return get("textures/item/gold_nugget.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHatchetdiamond() {
            return get("textures/item/diamond_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHatchetgold() {
            return get("textures/item/golden_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHatchetiron() {
            return get("textures/item/iron_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHatchetstone() {
            return get("textures/item/stone_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHatchetwood() {
            return get("textures/item/wooden_axe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetchain() {
            return get("textures/item/chainmail_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetcloth() {
            return get("textures/item/leather_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetclothOverlay() {
            return get("textures/item/leather_helmet_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetdiamond() {
            return get("textures/item/diamond_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetgold() {
            return get("textures/item/golden_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetiron() {
            return get("textures/item/iron_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHoediamond() {
            return get("textures/item/diamond_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHoegold() {
            return get("textures/item/golden_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHoeiron() {
            return get("textures/item/iron_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHoestone() {
            return get("textures/item/stone_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHoewood() {
            return get("textures/item/wooden_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHopper() {
            return get("textures/item/hopper.png");
        }

        @Override
        public @Nullable Resource<Image> itemsIngotgold() {
            return get("textures/item/gold_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> itemsIngotiron() {
            return get("textures/item/iron_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> itemsLeather() {
            return get("textures/item/leather.png");
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingschain() {
            return get("textures/item/chainmail_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingscloth() {
            return get("textures/item/leather_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingsclothOverlay() {
            return get("textures/item/leather_leggings_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingsdiamond() {
            return get("textures/item/diamond_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingsgold() {
            return get("textures/item/golden_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingsiron() {
            return get("textures/item/iron_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemsMagmacream() {
            return get("textures/item/magma_cream.png");
        }

        @Override
        public @Nullable Resource<Image> itemsMap() {
            return get("textures/item/map.png");
        }

        @Override
        public @Nullable Resource<Image> itemsMelon() {
            return get("textures/item/melon_slice.png");
        }

        @Override
        public @Nullable Resource<Image> itemsMilk() {
            return get("textures/item/milk_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemsMinecart() {
            return get("textures/item/minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemsMinecartchest() {
            return get("textures/item/chest_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemsMinecartfurnace() {
            return get("textures/item/furnace_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemsMinecarthopper() {
            return get("textures/item/hopper_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemsMinecarttnt() {
            return get("textures/item/tnt_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> itemsMonsterplacer() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMonsterplacerOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMushroomstew() {
            return get("textures/item/mushroom_stew.png");
        }

        @Override
        public @Nullable Resource<Image> itemsNetherbrick() {
            return get("textures/item/nether_brick.png");
        }

        @Override
        public @Nullable Resource<Image> itemsNetherquartz() {
            return get("textures/item/quartz.png");
        }

        @Override
        public @Nullable Resource<Image> itemsNetherstalkseeds() {
            return get("textures/item/nether_wart.png");
        }

        @Override
        public @Nullable Resource<Image> itemsNetherstar() {
            return get("textures/item/nether_star.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPainting() {
            return get("textures/item/painting.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPaper() {
            return get("textures/item/paper.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPickaxediamond() {
            return get("textures/item/diamond_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPickaxegold() {
            return get("textures/item/golden_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPickaxeiron() {
            return get("textures/item/iron_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPickaxestone() {
            return get("textures/item/stone_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPickaxewood() {
            return get("textures/item/wooden_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPorkchopcooked() {
            return get("textures/item/cooked_porkchop.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPorkchopraw() {
            return get("textures/item/porkchop.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPotato() {
            return get("textures/item/potato.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPotatobaked() {
            return get("textures/item/baked_potato.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPotatopoisonous() {
            return get("textures/item/poisonous_potato.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPotion() {
            return get("textures/item/potion.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPotionContents() {
            return get("textures/item/potion_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPotionSplash() {
            return get("textures/item/splash_potion.png");
        }

        @Override
        public @Nullable Resource<Image> itemsPumpkinpie() {
            return get("textures/item/pumpkin_pie.png");
        }

        @Override
        public @Nullable Resource<Image> itemsQuiver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecord11() {
            return get("textures/item/music_disc_11.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecord13() {
            return get("textures/item/music_disc_13.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecordBlocks() {
            return get("textures/item/music_disc_blocks.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecordCat() {
            return get("textures/item/music_disc_cat.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecordChirp() {
            return get("textures/item/music_disc_chirp.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecordFar() {
            return get("textures/item/music_disc_far.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecordMall() {
            return get("textures/item/music_disc_mall.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecordMellohi() {
            return get("textures/item/music_disc_mellohi.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecordStal() {
            return get("textures/item/music_disc_stal.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecordStrad() {
            return get("textures/item/music_disc_strad.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecordWait() {
            return get("textures/item/music_disc_wait.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRecordWard() {
            return get("textures/item/music_disc_ward.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRedstone() {
            return get("textures/item/redstone.png");
        }

        @Override
        public @Nullable Resource<Image> itemsReeds() {
            return get("textures/item/sugar_cane.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRottenflesh() {
            return get("textures/item/rotten_flesh.png");
        }

        @Override
        public @Nullable Resource<Image> itemsRuby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSaddle() {
            return get("textures/item/saddle.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSeeds() {
            return get("textures/item/wheat_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSeedsMelon() {
            return get("textures/item/melon_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSeedsPumpkin() {
            return get("textures/item/pumpkin_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> itemsShears() {
            return get("textures/item/shears.png");
        }

        @Override
        public @Nullable Resource<Image> itemsShoveldiamond() {
            return get("textures/item/diamond_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemsShovelgold() {
            return get("textures/item/golden_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemsShoveliron() {
            return get("textures/item/iron_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemsShovelstone() {
            return get("textures/item/stone_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemsShovelwood() {
            return get("textures/item/wooden_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSign() {
            return get("textures/item/oak_sign.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSkullChar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSkullCreeper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSkullSkeleton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSkullWither() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSkullZombie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSlimeball() {
            return get("textures/item/slime_ball.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSlotEmptyBoots() {
            return get("textures/item/empty_armor_slot_boots.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSlotEmptyChestplate() {
            return get("textures/item/empty_armor_slot_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSlotEmptyHelmet() {
            return get("textures/item/empty_armor_slot_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSlotEmptyLeggings() {
            return get("textures/item/empty_armor_slot_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSnowball() {
            return get("textures/item/snowball.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSpeckledmelon() {
            return get("textures/item/glistering_melon_slice.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSpidereye() {
            return get("textures/item/spider_eye.png");
        }

        @Override
        public @Nullable Resource<Image> itemsStick() {
            return get("textures/item/stick.png");
        }

        @Override
        public @Nullable Resource<Image> itemsString() {
            return get("textures/item/string.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSugar() {
            return get("textures/item/sugar.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSulphur() {
            return get("textures/item/gunpowder.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSworddiamond() {
            return get("textures/item/diamond_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSwordgold() {
            return get("textures/item/golden_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSwordiron() {
            return get("textures/item/iron_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSwordstone() {
            return get("textures/item/stone_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemsSwordwood() {
            return get("textures/item/wooden_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemsWheat() {
            return get("textures/item/wheat.png");
        }

        @Override
        public @Nullable Resource<Image> itemsWritingbook() {
            return get("textures/item/writable_book.png");
        }

        @Override
        public @Nullable Resource<Image> itemsWrittenbook() {
            return get("textures/item/written_book.png");
        }

        @Override
        public @Nullable Resource<Image> itemsYellowdust() {
            return get("textures/item/glowstone_dust.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ModelsBlockImpl extends Minecraft146PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> activatorRail() {
            return get("models/block/activator_rail.json");
        }

        @Override
        public @Nullable Resource<Model> daylightDetector() {
            return get("models/block/daylight_detector.json");
        }

        @Override
        public @Nullable Resource<Model> dropper() {
            return get("models/block/dropper.json");
        }

        @Override
        public @Nullable Resource<Model> heavyWeightedPressurePlate() {
            return get("models/block/heavy_weighted_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> hopper() {
            return get("models/block/hopper.json");
        }

        @Override
        public @Nullable Resource<Model> lightWeightedPressurePlate() {
            return get("models/block/light_weighted_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> netherQuartzOre() {
            return get("models/block/nether_quartz_ore.json");
        }

        @Override
        public @Nullable Resource<Model> quartzBlock() {
            return get("models/block/quartz_block.json");
        }

        @Override
        public @Nullable Resource<Model> quartzSlab() {
            return get("models/block/quartz_slab.json");
        }

        @Override
        public @Nullable Resource<Model> quartzStairs() {
            return get("models/block/quartz_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneBlock() {
            return get("models/block/redstone_block.json");
        }

        @Override
        public @Nullable Resource<Model> trappedChest() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft146PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> activatorRail() {
            return get("models/item/activator_rail.json");
        }

        @Override
        public @Nullable Resource<Model> comparator() {
            return get("models/item/comparator.json");
        }

        @Override
        public @Nullable Resource<Model> daylightDetector() {
            return get("models/item/daylight_detector.json");
        }

        @Override
        public @Nullable Resource<Model> dropper() {
            return get("models/item/dropper.json");
        }

        @Override
        public @Nullable Resource<Model> heavyWeightedPressurePlate() {
            return get("models/item/heavy_weighted_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> hopper() {
            return get("models/item/hopper.json");
        }

        @Override
        public @Nullable Resource<Model> hopperMinecart() {
            return get("models/item/hopper_minecart.json");
        }

        @Override
        public @Nullable Resource<Model> lightWeightedPressurePlate() {
            return get("models/item/light_weighted_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrick() {
            return get("models/item/nether_brick.json");
        }

        @Override
        public @Nullable Resource<Model> netherQuartzOre() {
            return get("models/item/nether_quartz_ore.json");
        }

        @Override
        public @Nullable Resource<Model> quartz() {
            return get("models/item/quartz.json");
        }

        @Override
        public @Nullable Resource<Model> quartzBlock() {
            return get("models/item/quartz_block.json");
        }

        @Override
        public @Nullable Resource<Model> quartzSlab() {
            return get("models/item/quartz_slab.json");
        }

        @Override
        public @Nullable Resource<Model> quartzStairs() {
            return get("models/item/quartz_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneBlock() {
            return get("models/item/redstone_block.json");
        }

        @Override
        public @Nullable Resource<Model> tntMinecart() {
            return get("models/item/tnt_minecart.json");
        }

        @Override
        public @Nullable Resource<Model> trappedChest() {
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
