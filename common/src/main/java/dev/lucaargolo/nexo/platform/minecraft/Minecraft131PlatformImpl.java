package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft121Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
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

public final class Minecraft131PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft131Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable ItemCategories itemCategories;
    private @Nullable Minecraft121Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft100Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft121Platform.Biomes biomes;
    private @Nullable Minecraft100Platform.Decorations decorations;
    private @Nullable Structures structures;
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
    private @Nullable Minecraft100Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft100Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft100Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft100Platform.SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable Minecraft100Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft100Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft100Platform.RenderLayers renderLayers;
    private @Nullable Minecraft100Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft100Platform.Signals signals;
    private @Nullable Minecraft100Platform.Colors colors;

    public Minecraft131PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.3.1";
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
    public @NotNull ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new ItemCategoriesImpl(this.nexo);
        }
        return this.itemCategories;
    }

    @Override
    public @NotNull Minecraft121Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft121PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft100PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new Minecraft100PlatformImpl.BlockSoundsImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft100PlatformImpl.SpawnCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft100PlatformImpl.ModelTransformsImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Signals signals() {
        if (this.signals == null) {
            this.signals = new Minecraft100PlatformImpl.SignalsImpl(this.nexo);
        }
        return this.signals;
    }

    @Override
    public @NotNull Minecraft100Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft100PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(261, Minecraft131PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(511, Minecraft131PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(55, Minecraft121PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(194, Minecraft131PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(43, Minecraft100PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(196, Minecraft131PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(29, Minecraft121PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(9, Minecraft100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(6, Minecraft131PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(27, Minecraft131PlatformImpl::applyCommandsMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft124PlatformImpl.applyBlocksMap(map);
        removeAll(map, "wooden_stairs");
        putSame(map,
                "birch_leaves", "birch_log", "birch_sapling", "birch_slab", "birch_stairs", "chiseled_stone_bricks", "cocoa", "cracked_stone_bricks",
                "emerald_block", "emerald_ore", "end_portal", "ender_chest", "infested_cobblestone", "infested_stone", "infested_stone_bricks", "jungle_leaves",
                "jungle_log", "jungle_sapling", "jungle_slab", "jungle_stairs", "mossy_stone_bricks", "oak_slab", "sandstone_stairs", "spruce_leaves",
                "spruce_log", "spruce_sapling", "spruce_slab", "spruce_stairs", "tripwire", "tripwire_hook"
        );
        map.put("birch_wood_stairs", "birch_stairs");
        map.put("block_emerald", "emerald_block");
        map.put("block_of_emerald", "emerald_block");
        map.put("end_portal_frame", "end_portal");
        map.put("jungle_wood_stairs", "jungle_stairs");
        map.put("monster_egg", "infested_stone");
        map.put("oak_wood_stairs", "oak_stairs");
        map.put("ore_emerald", "emerald_ore");
        map.put("spruce_wood_stairs", "spruce_stairs");
        map.put("stairs_sand_stone", "sandstone_stairs");
        map.put("stairs_wood_birch", "birch_stairs");
        map.put("stairs_wood_jungle", "jungle_stairs");
        map.put("stairs_wood_spruce", "spruce_stairs");
        map.put("trip_wire", "tripwire");
        map.put("trip_wire_source", "tripwire_hook");
        map.put("wooden_slab", "oak_slab");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft124PlatformImpl.applyItemsMap(map);
        removeAll(map, "wooden_stairs");
        putSame(map,
                "birch_leaves", "birch_log", "birch_sapling", "birch_slab", "birch_stairs", "chiseled_stone_bricks", "cracked_stone_bricks", "emerald",
                "emerald_block", "emerald_ore", "ender_chest", "infested_cobblestone", "infested_stone", "infested_stone_bricks", "jungle_leaves", "jungle_log",
                "jungle_sapling", "jungle_slab", "jungle_stairs", "mossy_stone_bricks", "oak_slab", "sandstone_stairs", "spruce_leaves", "spruce_log",
                "spruce_sapling", "spruce_slab", "spruce_stairs", "tripwire_hook", "writable_book", "written_book"
        );
        map.put("birch_wood_stairs", "birch_stairs");
        map.put("block_emerald", "emerald_block");
        map.put("block_of_emerald", "emerald_block");
        map.put("book_and_quill", "writable_book");
        map.put("jungle_wood_stairs", "jungle_stairs");
        map.put("monster_egg", "infested_stone");
        map.put("oak_wood_stairs", "oak_stairs");
        map.put("ore_emerald", "emerald_ore");
        map.put("spruce_wood_stairs", "spruce_stairs");
        map.put("stairs_sand_stone", "sandstone_stairs");
        map.put("stairs_wood_birch", "birch_stairs");
        map.put("stairs_wood_jungle", "jungle_stairs");
        map.put("stairs_wood_spruce", "spruce_stairs");
        map.put("trip_wire_source", "tripwire_hook");
        map.put("wooden_slab", "oak_slab");
        map.put("writing_book", "writable_book");
    }

    static void applyItemCategoriesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "building_blocks", "combat", "food_and_drinks", "ingredients", "inventory", "natural_blocks", "redstone_blocks", "search",
                "tools_and_utilities"
        );
        map.put("brewing", "ingredients");
        map.put("decorations", "natural_blocks");
        map.put("food", "food_and_drinks");
        map.put("materials", "ingredients");
        map.put("misc", "tools_and_utilities");
        map.put("redstone", "redstone_blocks");
        map.put("tools", "tools_and_utilities");
        map.put("transportation", "tools_and_utilities");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft121PlatformImpl.applySoundsMap(map);
        removeAll(map, "block.portal.travel", "portal.travel");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft124PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/birch_leaves", "blocks/birch_log", "blocks/birch_sapling", "blocks/birch_slab", "blocks/birch_stairs", "blocks/chiseled_stone_bricks", "blocks/cocoa", "blocks/cracked_stone_bricks",
                "blocks/emerald_block", "blocks/emerald_ore", "blocks/ender_chest", "blocks/infested_cobblestone", "blocks/infested_stone", "blocks/infested_stone_bricks", "blocks/jungle_leaves", "blocks/jungle_log",
                "blocks/jungle_sapling", "blocks/jungle_slab", "blocks/jungle_stairs", "blocks/mossy_stone_bricks", "blocks/oak_slab", "blocks/sandstone_stairs", "blocks/spruce_leaves", "blocks/spruce_log",
                "blocks/spruce_sapling", "blocks/spruce_slab", "blocks/spruce_stairs", "blocks/tripwire", "blocks/tripwire_hook", "chests/desert_pyramid", "chests/jungle_temple", "chests/jungle_temple_dispenser",
                "chests/spawn_bonus_chest"
        );
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyStructuresMap(map);
        putSame(map, "desert_pyramid", "jungle_pyramid");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyCommandsMap(map);
        removeAll(map, "tell");
        putSame(map, "debug", "defaultgamemode", "kill", "me", "publish", "seed");
    }

    static class BlocksImpl extends Minecraft124PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchLeaves() {
            return get("birch_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchLog() {
            return get("birch_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchSapling() {
            return get("birch_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchSlab() {
            return get("birch_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchStairs() {
            return get("birch_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledStoneBricks() {
            return get("chiseled_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cocoa() {
            return get("cocoa");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crackedStoneBricks() {
            return get("cracked_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> emeraldBlock() {
            return get("emerald_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> emeraldOre() {
            return get("emerald_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endPortal() {
            return get("end_portal");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> enderChest() {
            return get("ender_chest");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> infestedCobblestone() {
            return get("infested_cobblestone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> infestedStone() {
            return get("infested_stone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> infestedStoneBricks() {
            return get("infested_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleLeaves() {
            return get("jungle_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleLog() {
            return get("jungle_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleSapling() {
            return get("jungle_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleSlab() {
            return get("jungle_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleStairs() {
            return get("jungle_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyStoneBricks() {
            return get("mossy_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakSlab() {
            return get("oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sandstoneStairs() {
            return get("sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceLeaves() {
            return get("spruce_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceLog() {
            return get("spruce_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceSapling() {
            return get("spruce_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceSlab() {
            return get("spruce_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceStairs() {
            return get("spruce_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tripwire() {
            return get("tripwire");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tripwireHook() {
            return get("tripwire_hook");
        }

    }

    static class ItemsImpl extends Minecraft124PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchLeaves() {
            return get("birch_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchLog() {
            return get("birch_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchSapling() {
            return get("birch_sapling");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchSlab() {
            return get("birch_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchStairs() {
            return get("birch_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledStoneBricks() {
            return get("chiseled_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crackedStoneBricks() {
            return get("cracked_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> emerald() {
            return get("emerald");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> emeraldBlock() {
            return get("emerald_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> emeraldOre() {
            return get("emerald_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> enderChest() {
            return get("ender_chest");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> infestedCobblestone() {
            return get("infested_cobblestone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> infestedStone() {
            return get("infested_stone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> infestedStoneBricks() {
            return get("infested_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleLeaves() {
            return get("jungle_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleLog() {
            return get("jungle_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleSapling() {
            return get("jungle_sapling");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleSlab() {
            return get("jungle_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleStairs() {
            return get("jungle_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyStoneBricks() {
            return get("mossy_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakSlab() {
            return get("oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sandstoneStairs() {
            return get("sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceLeaves() {
            return get("spruce_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceLog() {
            return get("spruce_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceSapling() {
            return get("spruce_sapling");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceSlab() {
            return get("spruce_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceStairs() {
            return get("spruce_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tripwireHook() {
            return get("tripwire_hook");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> writableBook() {
            return get("writable_book");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> writtenBook() {
            return get("written_book");
        }

    }

    static class ItemCategoriesImpl extends Minecraft100PlatformImpl.ItemCategoriesImpl implements ItemCategories {

        public ItemCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> buildingBlocks() {
            return get("building_blocks");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> combat() {
            return get("combat");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> foodAndDrinks() {
            return get("food_and_drinks");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> ingredients() {
            return get("ingredients");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> inventory() {
            return get("inventory");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> naturalBlocks() {
            return get("natural_blocks");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> redstoneBlocks() {
            return get("redstone_blocks");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> search() {
            return get("search");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> toolsAndUtilities() {
            return get("tools_and_utilities");
        }

    }

    static class SoundsImpl extends Minecraft121PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class LootsImpl extends Minecraft124PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchLeaves() {
            return get("blocks/birch_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchLog() {
            return get("blocks/birch_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchSapling() {
            return get("blocks/birch_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchSlab() {
            return get("blocks/birch_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBirchStairs() {
            return get("blocks/birch_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledStoneBricks() {
            return get("blocks/chiseled_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCocoa() {
            return get("blocks/cocoa");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrackedStoneBricks() {
            return get("blocks/cracked_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEmeraldBlock() {
            return get("blocks/emerald_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEmeraldOre() {
            return get("blocks/emerald_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksEnderChest() {
            return get("blocks/ender_chest");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksInfestedCobblestone() {
            return get("blocks/infested_cobblestone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksInfestedStone() {
            return get("blocks/infested_stone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksInfestedStoneBricks() {
            return get("blocks/infested_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleLeaves() {
            return get("blocks/jungle_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleLog() {
            return get("blocks/jungle_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleSapling() {
            return get("blocks/jungle_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleSlab() {
            return get("blocks/jungle_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksJungleStairs() {
            return get("blocks/jungle_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMossyStoneBricks() {
            return get("blocks/mossy_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOakSlab() {
            return get("blocks/oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSandstoneStairs() {
            return get("blocks/sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceLeaves() {
            return get("blocks/spruce_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceLog() {
            return get("blocks/spruce_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceSapling() {
            return get("blocks/spruce_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceSlab() {
            return get("blocks/spruce_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSpruceStairs() {
            return get("blocks/spruce_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTripwire() {
            return get("blocks/tripwire");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTripwireHook() {
            return get("blocks/tripwire_hook");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsDesertPyramid() {
            return get("chests/desert_pyramid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsJungleTemple() {
            return get("chests/jungle_temple");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsJungleTempleDispenser() {
            return get("chests/jungle_temple_dispenser");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsSpawnBonusChest() {
            return get("chests/spawn_bonus_chest");
        }

    }

    static class StructuresImpl extends Minecraft100PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> desertPyramid() {
            return get("desert_pyramid");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> junglePyramid() {
            return get("jungle_pyramid");
        }

    }

    static class CommandsImpl extends Minecraft100PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> debug() {
            return get("debug");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> defaultgamemode() {
            return get("defaultgamemode");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> kill() {
            return get("kill");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> me() {
            return get("me");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> publish() {
            return get("publish");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> seed() {
            return get("seed");
        }

    }

    static class ImagesImpl extends Minecraft121PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> guiBook() {
            return get("textures/gui/book.png");
        }

        @Override
        public @Nullable Resource<Image> guiCreativeInvListItems() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiCreativeInvSearch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiCreativeInvSurvivalInv() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiDemoBg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiTrading() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemEnderchest() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft124PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockBirchLeaves() {
            return get("models/block/birch_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchLog() {
            return get("models/block/birch_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchSapling() {
            return get("models/block/birch_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchSlab() {
            return get("models/block/birch_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockBirchStairs() {
            return get("models/block/birch_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledStoneBricks() {
            return get("models/block/chiseled_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockCocoa() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCrackedStoneBricks() {
            return get("models/block/cracked_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockEmeraldBlock() {
            return get("models/block/emerald_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockEmeraldOre() {
            return get("models/block/emerald_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockEndPortal() {
            return get("models/block/end_portal.json");
        }

        @Override
        public @Nullable Resource<Model> blockEnderChest() {
            return get("models/block/ender_chest.json");
        }

        @Override
        public @Nullable Resource<Model> blockInfestedCobblestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockInfestedStone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockInfestedStoneBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockJungleLeaves() {
            return get("models/block/jungle_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleLog() {
            return get("models/block/jungle_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleSapling() {
            return get("models/block/jungle_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleSlab() {
            return get("models/block/jungle_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockJungleStairs() {
            return get("models/block/jungle_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossyStoneBricks() {
            return get("models/block/mossy_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockOakSlab() {
            return get("models/block/oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockSandstoneStairs() {
            return get("models/block/sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceLeaves() {
            return get("models/block/spruce_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceLog() {
            return get("models/block/spruce_log.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceSapling() {
            return get("models/block/spruce_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceSlab() {
            return get("models/block/spruce_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockSpruceStairs() {
            return get("models/block/spruce_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockTripwire() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTripwireHook() {
            return get("models/block/tripwire_hook.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchLeaves() {
            return get("models/item/birch_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchLog() {
            return get("models/item/birch_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchSapling() {
            return get("models/item/birch_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchSlab() {
            return get("models/item/birch_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemBirchStairs() {
            return get("models/item/birch_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemChiseledStoneBricks() {
            return get("models/item/chiseled_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrackedStoneBricks() {
            return get("models/item/cracked_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemEmerald() {
            return get("models/item/emerald.json");
        }

        @Override
        public @Nullable Resource<Model> itemEmeraldBlock() {
            return get("models/item/emerald_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemEmeraldOre() {
            return get("models/item/emerald_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemEnderChest() {
            return get("models/item/ender_chest.json");
        }

        @Override
        public @Nullable Resource<Model> itemInfestedCobblestone() {
            return get("models/item/infested_cobblestone.json");
        }

        @Override
        public @Nullable Resource<Model> itemInfestedStone() {
            return get("models/item/infested_stone.json");
        }

        @Override
        public @Nullable Resource<Model> itemInfestedStoneBricks() {
            return get("models/item/infested_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleLeaves() {
            return get("models/item/jungle_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleLog() {
            return get("models/item/jungle_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleSapling() {
            return get("models/item/jungle_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleSlab() {
            return get("models/item/jungle_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemJungleStairs() {
            return get("models/item/jungle_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemMossyStoneBricks() {
            return get("models/item/mossy_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemOakSlab() {
            return get("models/item/oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemSandstoneStairs() {
            return get("models/item/sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceLeaves() {
            return get("models/item/spruce_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceLog() {
            return get("models/item/spruce_log.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceSapling() {
            return get("models/item/spruce_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceSlab() {
            return get("models/item/spruce_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpruceStairs() {
            return get("models/item/spruce_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemTripwireHook() {
            return get("models/item/tripwire_hook.json");
        }

        @Override
        public @Nullable Resource<Model> itemWritableBook() {
            return get("models/item/writable_book.json");
        }

        @Override
        public @Nullable Resource<Model> itemWrittenBook() {
            return get("models/item/written_book.json");
        }

    }

    static class LanguagesImpl extends Minecraft121PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> enAu() {
            return get("lang/en_au.json");
        }

        @Override
        public @Nullable Resource<Language> gaIe() {
            return get("lang/ga_ie.json");
        }

        @Override
        public @Nullable Resource<Language> hiIn() {
            return get("lang/hi_in.json");
        }

        @Override
        public @Nullable Resource<Language> idId() {
            return get("lang/id_id.json");
        }

        @Override
        public @Nullable Resource<Language> msMy() {
            return get("lang/ms_my.json");
        }

    }

}
