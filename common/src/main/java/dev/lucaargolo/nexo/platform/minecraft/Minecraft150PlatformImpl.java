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
            return null;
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
            return null;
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
            return null;
        }

    }

    static class ImagesTexturesImpl implements ImagesTextures {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesTexturesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> blocksActivatorrail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksActivatorrailPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksAnvilBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksAnvilTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksAnvilTopDamaged1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksAnvilTopDamaged2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBeacon() {
            return null;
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
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBlockdiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBlockemerald() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBlockgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBlockiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBlocklapis() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBlockredstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBookshelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBrewingstand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBrewingstandBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCactusBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCactusSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCactusTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCakeBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCakeInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCakeSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCakeTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCarrots0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCarrots1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCarrots2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCarrots3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCauldronBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCauldronInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCauldronSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCauldronTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth10() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth12() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth13() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth14() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth15() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCloth9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCocoa0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCocoa1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCocoa2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCommandblock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksComparator() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksComparatorLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCrops0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCrops1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCrops2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCrops3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCrops4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCrops5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCrops6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksCrops7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDaylightdetectorSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDaylightdetectorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDeadbush() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDestroy9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDetectorrail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDetectorrailOn() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDirt() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDispenserFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDispenserFrontVertical() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDoorironLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDoorironUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDoorwoodLower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDoorwoodUpper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDragonegg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDropperFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksDropperFrontVertical() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksEnchantmentBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksEnchantmentSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksEnchantmentTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksEndframeEye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksEndframeSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksEndframeTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFarmlandDry() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFarmlandWet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFenceiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFire0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFire1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFlower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFlowerpot() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFurnaceFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFurnaceFrontLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFurnaceSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksFurnaceTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksGlass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksGoldenrail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksGoldenrailPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksGrassSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksGrassSideOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksGrassTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksGravel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksHellrock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksHellsand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksHopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksHopperInside() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksHopperTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksIce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksItemframeBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksJukeboxTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLadder() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLava() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLavaFlow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLeavesJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLeavesJungleOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLeavesOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLeavesSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLeavesSpruceOpaque() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLever() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksLightgem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMelonSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMelonTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMobspawner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomInside() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomSkinBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomSkinRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMushroomSkinStem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMusicblock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMycelSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksMycelTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksNetherbrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksNetherquartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksNetherstalk0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksNetherstalk1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksNetherstalk2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksObsidian() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksOrecoal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksOrediamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksOreemerald() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksOregold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksOreiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksOrelapis() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksOreredstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPistonBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPistonInnerTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPistonSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPistonTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPistonTopSticky() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPortal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPotatoes0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPotatoes1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPotatoes2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPotatoes3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPumpkinFace() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPumpkinJack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPumpkinSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksPumpkinTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockChiseled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockChiseledTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockLines() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockLinesTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksQuartzblockTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRailTurn() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonedustCross() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonedustCrossOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonedustLine() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonedustLineOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonelight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRedstonelightLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRedtorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRedtorchLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksReeds() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRepeater() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRepeaterLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksRose() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSandstoneBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSandstoneCarved() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSandstoneSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSandstoneSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSandstoneTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSaplingBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSaplingJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSaplingSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSnow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSnowSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksSponge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStemBent() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStemStraight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStonebrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStonebricksmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStonebricksmoothCarved() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStonebricksmoothCracked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStonebricksmoothMossy() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStonemoss() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStoneslabSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksStoneslabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTallgrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksThinglassTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTntBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTntSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTntTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTrapdoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTreeBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTreeJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTreeSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTreeSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTreeTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTripwire() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksTripwiresource() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksVine() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWater() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWaterFlow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWaterlily() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWeb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWhitestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWoodBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWoodJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWoodSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWorkbenchFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWorkbenchSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blocksWorkbenchTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsApple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsApplegold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsArrow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBeefcooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBeefraw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBlazepowder() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBlazerod() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBootschain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBootscloth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBootsclothOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBootsdiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBootsgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBootsiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBowPull0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBowPull1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBowPull2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBowl() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBread() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBrewingstand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBucket() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBucketlava() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsBucketwater() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsCake() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsCarrotgolden() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsCarrotonastick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsCarrots() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsCauldron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsChestplatechain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsChestplatecloth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsChestplateclothOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsChestplatediamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsChestplategold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsChestplateiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsChickencooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsChickenraw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsClay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsClock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsCoal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsComparator() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsCompass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsCookie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDiode() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDooriron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDoorwood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderLightblue() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsDyepowderYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsEmerald() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsEmptymap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsEnchantedbook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsEnderpearl() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsExpbottle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsEyeofender() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFeather() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFermentedspidereye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFireball() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFireworks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFireworkscharge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFireworkschargeOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFishcooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFishingrod() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFishingrodEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFishraw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFlint() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFlintandsteel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFlowerpot() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsFrame() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsGhasttear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsGlassbottle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsGoldnugget() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHatchetdiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHatchetgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHatchetiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHatchetstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHatchetwood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetchain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetcloth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetclothOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetdiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHoediamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHoegold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHoeiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHoestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHoewood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsHopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsIngotgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsIngotiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsLeather() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingschain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingscloth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingsclothOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingsdiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingsgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingsiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMagmacream() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMelon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMilk() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMinecart() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMinecartchest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMinecartfurnace() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMinecarthopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsMinecarttnt() {
            return null;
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
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsNetherbrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsNetherquartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsNetherstalkseeds() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsNetherstar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPainting() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPaper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPickaxediamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPickaxegold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPickaxeiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPickaxestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPickaxewood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPorkchopcooked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPorkchopraw() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPotato() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPotatobaked() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPotatopoisonous() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPotion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPotionContents() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPotionSplash() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsPumpkinpie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsQuiver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecord11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecord13() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecordBlocks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecordCat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecordChirp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecordFar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecordMall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecordMellohi() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecordStal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecordStrad() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecordWait() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRecordWard() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRedstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsReeds() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRottenflesh() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsRuby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSeeds() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSeedsMelon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSeedsPumpkin() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsShears() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsShoveldiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsShovelgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsShoveliron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsShovelstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsShovelwood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSign() {
            return null;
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
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSlotEmptyBoots() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSlotEmptyChestplate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSlotEmptyHelmet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSlotEmptyLeggings() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSnowball() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSpeckledmelon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSpidereye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsStick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsString() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSugar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSulphur() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSworddiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSwordgold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSwordiron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSwordstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsSwordwood() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsWheat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsWritingbook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsWrittenbook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemsYellowdust() {
            return null;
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
