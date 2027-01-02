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
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Minecraft100Platform.Keys keys;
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
    public @NotNull Minecraft100Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft100PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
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

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft121Platform.SoundsEntity entity;
        private @Nullable Minecraft100Platform.SoundsItem item;
        private @Nullable Minecraft100Platform.SoundsUi ui;
        private @Nullable Minecraft100Platform.SoundsWeather weather;

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsAmbient ambient() {
            if (this.ambient == null) {
                this.ambient = new Minecraft100PlatformImpl.SoundsAmbientImpl(this.nexo);
            }
            return this.ambient;
        }

        @Override
        public @NotNull SoundsBlock block() {
            if (this.block == null) {
                this.block = new SoundsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft121Platform.SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft121PlatformImpl.SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft100PlatformImpl.SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft100PlatformImpl.SoundsUiImpl(this.nexo);
            }
            return this.ui;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new Minecraft100PlatformImpl.SoundsWeatherImpl(this.nexo);
            }
            return this.weather;
        }

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable LootsChest chest;
        private @Nullable Minecraft121Platform.LootsEntity entity;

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
        public @NotNull LootsChest chest() {
            if (this.chest == null) {
                this.chest = new LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft121Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft121PlatformImpl.LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.ImagesAchievement achievement;
        private @Nullable Minecraft100Platform.ImagesArmor armor;
        private @Nullable Minecraft100Platform.ImagesArt art;
        private @Nullable Minecraft100Platform.ImagesEnvironment environment;
        private @Nullable Minecraft110Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft100Platform.ImagesMisc misc;
        private @Nullable Minecraft121Platform.ImagesMob mob;
        private @Nullable Minecraft100Platform.ImagesTerrain terrain;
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
        public @NotNull Minecraft100Platform.ImagesArmor armor() {
            if (this.armor == null) {
                this.armor = new Minecraft100PlatformImpl.ImagesArmorImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new Minecraft100PlatformImpl.ImagesEnvironmentImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft100PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft121Platform.ImagesMob mob() {
            if (this.mob == null) {
                this.mob = new Minecraft121PlatformImpl.ImagesMobImpl(this.nexo);
            }
            return this.mob;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesTerrain terrain() {
            if (this.terrain == null) {
                this.terrain = new Minecraft100PlatformImpl.ImagesTerrainImpl(this.nexo);
            }
            return this.terrain;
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

        @Override
        public @Nullable Resource<Image> terrain2() {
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

    static class SoundsBlockImpl extends Minecraft121PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class LootsBlockImpl extends Minecraft124PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchLeaves() {
            return get("blocks/birch_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchLog() {
            return get("blocks/birch_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchSapling() {
            return get("blocks/birch_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchSlab() {
            return get("blocks/birch_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchStairs() {
            return get("blocks/birch_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledStoneBricks() {
            return get("blocks/chiseled_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cocoa() {
            return get("blocks/cocoa");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crackedStoneBricks() {
            return get("blocks/cracked_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> emeraldBlock() {
            return get("blocks/emerald_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> emeraldOre() {
            return get("blocks/emerald_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> enderChest() {
            return get("blocks/ender_chest");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> infestedCobblestone() {
            return get("blocks/infested_cobblestone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> infestedStone() {
            return get("blocks/infested_stone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> infestedStoneBricks() {
            return get("blocks/infested_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleLeaves() {
            return get("blocks/jungle_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleLog() {
            return get("blocks/jungle_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleSapling() {
            return get("blocks/jungle_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleSlab() {
            return get("blocks/jungle_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleStairs() {
            return get("blocks/jungle_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mossyStoneBricks() {
            return get("blocks/mossy_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakSlab() {
            return get("blocks/oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sandstoneStairs() {
            return get("blocks/sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceLeaves() {
            return get("blocks/spruce_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceLog() {
            return get("blocks/spruce_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceSapling() {
            return get("blocks/spruce_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceSlab() {
            return get("blocks/spruce_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceStairs() {
            return get("blocks/spruce_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tripwire() {
            return get("blocks/tripwire");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tripwireHook() {
            return get("blocks/tripwire_hook");
        }

    }

    static class LootsChestImpl extends Minecraft110PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> desertPyramid() {
            return get("chests/desert_pyramid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleTemple() {
            return get("chests/jungle_temple");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleTempleDispenser() {
            return get("chests/jungle_temple_dispenser");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spawnBonusChest() {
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

    static class ImagesGuiImpl extends Minecraft100PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> book() {
            return get("textures/gui/book.png");
        }

        @Override
        public @Nullable Resource<Image> creativeInvListItems() {
            return get("textures/gui/container/creative_inventory/tab_items.png");
        }

        @Override
        public @Nullable Resource<Image> creativeInvSearch() {
            return get("textures/gui/container/creative_inventory/tab_item_search.png");
        }

        @Override
        public @Nullable Resource<Image> creativeInvSurvivalInv() {
            return get("textures/gui/container/creative_inventory/tab_inventory.png");
        }

        @Override
        public @Nullable Resource<Image> demoBg() {
            return get("textures/gui/demo_background.png");
        }

        @Override
        public @Nullable Resource<Image> trading() {
            return get("textures/gui/container/villager.png");
        }

    }

    static class ImagesItemImpl extends Minecraft100PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> enderchest() {
            return get("textures/entity/chest/ender.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft124PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> birchLeaves() {
            return get("models/block/birch_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> birchLog() {
            return get("models/block/birch_log.json");
        }

        @Override
        public @Nullable Resource<Model> birchSapling() {
            return get("models/block/birch_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> birchSlab() {
            return get("models/block/birch_slab.json");
        }

        @Override
        public @Nullable Resource<Model> birchStairs() {
            return get("models/block/birch_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledStoneBricks() {
            return get("models/block/chiseled_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> cocoa() {
            return get("models/block/cocoa_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> crackedStoneBricks() {
            return get("models/block/cracked_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> emeraldBlock() {
            return get("models/block/emerald_block.json");
        }

        @Override
        public @Nullable Resource<Model> emeraldOre() {
            return get("models/block/emerald_ore.json");
        }

        @Override
        public @Nullable Resource<Model> endPortal() {
            return get("models/block/end_portal.json");
        }

        @Override
        public @Nullable Resource<Model> enderChest() {
            return get("models/block/ender_chest.json");
        }

        @Override
        public @Nullable Resource<Model> infestedCobblestone() {
            return get("models/block/cobblestone.json");
        }

        @Override
        public @Nullable Resource<Model> infestedStone() {
            return get("models/block/stone.json");
        }

        @Override
        public @Nullable Resource<Model> infestedStoneBricks() {
            return get("models/block/stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> jungleLeaves() {
            return get("models/block/jungle_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> jungleLog() {
            return get("models/block/jungle_log.json");
        }

        @Override
        public @Nullable Resource<Model> jungleSapling() {
            return get("models/block/jungle_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> jungleSlab() {
            return get("models/block/jungle_slab.json");
        }

        @Override
        public @Nullable Resource<Model> jungleStairs() {
            return get("models/block/jungle_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBricks() {
            return get("models/block/mossy_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> oakSlab() {
            return get("models/block/oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneStairs() {
            return get("models/block/sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> spruceLeaves() {
            return get("models/block/spruce_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> spruceLog() {
            return get("models/block/spruce_log.json");
        }

        @Override
        public @Nullable Resource<Model> spruceSapling() {
            return get("models/block/spruce_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> spruceSlab() {
            return get("models/block/spruce_slab.json");
        }

        @Override
        public @Nullable Resource<Model> spruceStairs() {
            return get("models/block/spruce_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> tripwire() {
            return get("models/block/tripwire_ns.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireHook() {
            return get("models/block/tripwire_hook.json");
        }

    }

    static class ModelsItemImpl extends Minecraft124PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> birchLeaves() {
            return get("models/item/birch_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> birchLog() {
            return get("models/item/birch_log.json");
        }

        @Override
        public @Nullable Resource<Model> birchSapling() {
            return get("models/item/birch_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> birchSlab() {
            return get("models/item/birch_slab.json");
        }

        @Override
        public @Nullable Resource<Model> birchStairs() {
            return get("models/item/birch_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledStoneBricks() {
            return get("models/item/chiseled_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> crackedStoneBricks() {
            return get("models/item/cracked_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> emerald() {
            return get("models/item/emerald.json");
        }

        @Override
        public @Nullable Resource<Model> emeraldBlock() {
            return get("models/item/emerald_block.json");
        }

        @Override
        public @Nullable Resource<Model> emeraldOre() {
            return get("models/item/emerald_ore.json");
        }

        @Override
        public @Nullable Resource<Model> enderChest() {
            return get("models/item/ender_chest.json");
        }

        @Override
        public @Nullable Resource<Model> infestedCobblestone() {
            return get("models/item/infested_cobblestone.json");
        }

        @Override
        public @Nullable Resource<Model> infestedStone() {
            return get("models/item/infested_stone.json");
        }

        @Override
        public @Nullable Resource<Model> infestedStoneBricks() {
            return get("models/item/infested_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> jungleLeaves() {
            return get("models/item/jungle_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> jungleLog() {
            return get("models/item/jungle_log.json");
        }

        @Override
        public @Nullable Resource<Model> jungleSapling() {
            return get("models/item/jungle_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> jungleSlab() {
            return get("models/item/jungle_slab.json");
        }

        @Override
        public @Nullable Resource<Model> jungleStairs() {
            return get("models/item/jungle_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBricks() {
            return get("models/item/mossy_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> oakSlab() {
            return get("models/item/oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneStairs() {
            return get("models/item/sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> spruceLeaves() {
            return get("models/item/spruce_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> spruceLog() {
            return get("models/item/spruce_log.json");
        }

        @Override
        public @Nullable Resource<Model> spruceSapling() {
            return get("models/item/spruce_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> spruceSlab() {
            return get("models/item/spruce_slab.json");
        }

        @Override
        public @Nullable Resource<Model> spruceStairs() {
            return get("models/item/spruce_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireHook() {
            return get("models/item/tripwire_hook.json");
        }

        @Override
        public @Nullable Resource<Model> writableBook() {
            return get("models/item/writable_book.json");
        }

        @Override
        public @Nullable Resource<Model> writtenBook() {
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
