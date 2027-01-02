package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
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

public final class Minecraft1193PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1193Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1190Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1190Platform.Biomes biomes;
    private @Nullable Minecraft1190Platform.Decorations decorations;
    private @Nullable Minecraft1190Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft1190Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft1180Platform.Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1193PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.19.3";
    }

    @Override
    public int dataVersion() {
        return 3218;
    }

    @Override
    public int assetVersion() {
        return 12;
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
    public @NotNull ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new ItemCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft1190Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1190PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft1190Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1190PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1190Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1190PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1190Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1190PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1190Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1190PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Languages languages() {
        if (this.languages == null) {
            this.languages = new LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Tags tags() {
        if (this.tags == null) {
            this.tags = new TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Minecraft1180Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft1180PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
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
        result.put(Feature.Type.BLOCK, buildMap(972, Minecraft1193PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1186, Minecraft1193PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(119, Minecraft1193PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1392, Minecraft1193PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(93, Minecraft1190PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1054, Minecraft1193PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(63, Minecraft1190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(227, Minecraft1190PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(32, Minecraft1190PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(77, Minecraft1193PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1511, Minecraft1193PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "acacia_hanging_sign", "acacia_wall_hanging_sign", "bamboo_block", "bamboo_button", "bamboo_door", "bamboo_fence", "bamboo_fence_gate", "bamboo_hanging_sign",
                "bamboo_mosaic", "bamboo_mosaic_slab", "bamboo_mosaic_stairs", "bamboo_planks", "bamboo_pressure_plate", "bamboo_sign", "bamboo_slab", "bamboo_stairs",
                "bamboo_trapdoor", "bamboo_wall_hanging_sign", "bamboo_wall_sign", "birch_hanging_sign", "birch_wall_hanging_sign", "chiseled_bookshelf", "crimson_hanging_sign", "crimson_wall_hanging_sign",
                "dark_oak_hanging_sign", "dark_oak_wall_hanging_sign", "jungle_hanging_sign", "jungle_wall_hanging_sign", "mangrove_hanging_sign", "mangrove_wall_hanging_sign", "oak_hanging_sign", "oak_wall_hanging_sign",
                "piglin_head", "piglin_wall_head", "spruce_hanging_sign", "spruce_wall_hanging_sign", "stripped_bamboo_block", "warped_hanging_sign", "warped_wall_hanging_sign"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyItemsMap(map);
        putSame(map,
                "acacia_hanging_sign", "bamboo_block", "bamboo_button", "bamboo_chest_raft", "bamboo_door", "bamboo_fence", "bamboo_fence_gate", "bamboo_hanging_sign",
                "bamboo_mosaic", "bamboo_mosaic_slab", "bamboo_mosaic_stairs", "bamboo_planks", "bamboo_pressure_plate", "bamboo_raft", "bamboo_sign", "bamboo_slab",
                "bamboo_stairs", "bamboo_trapdoor", "birch_hanging_sign", "camel_spawn_egg", "chiseled_bookshelf", "crimson_hanging_sign", "dark_oak_hanging_sign", "ender_dragon_spawn_egg",
                "iron_golem_spawn_egg", "jungle_hanging_sign", "mangrove_hanging_sign", "oak_hanging_sign", "piglin_head", "snow_golem_spawn_egg", "spruce_hanging_sign", "stripped_bamboo_block",
                "warped_hanging_sign", "wither_spawn_egg"
        );
    }

    static void applyItemCategoriesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applyItemCategoriesMap(map);
        removeAll(map, "brewing", "decorations", "food", "misc", "redstone", "tools", "transportation");
        putSame(map, "colored_blocks", "functional_blocks", "op_blocks", "spawn_eggs");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyEntitiesMap(map);
        putSame(map, "camel");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.bamboo_wood.break", "block.bamboo_wood.fall", "block.bamboo_wood.hit", "block.bamboo_wood.place", "block.bamboo_wood.step", "block.bamboo_wood_button.click_off", "block.bamboo_wood_button.click_on", "block.bamboo_wood_door.close",
                "block.bamboo_wood_door.open", "block.bamboo_wood_fence_gate.close", "block.bamboo_wood_fence_gate.open", "block.bamboo_wood_hanging_sign.break", "block.bamboo_wood_hanging_sign.fall", "block.bamboo_wood_hanging_sign.hit", "block.bamboo_wood_hanging_sign.place", "block.bamboo_wood_hanging_sign.step",
                "block.bamboo_wood_pressure_plate.click_off", "block.bamboo_wood_pressure_plate.click_on", "block.bamboo_wood_trapdoor.close", "block.bamboo_wood_trapdoor.open", "block.chiseled_bookshelf.break", "block.chiseled_bookshelf.fall", "block.chiseled_bookshelf.hit", "block.chiseled_bookshelf.insert",
                "block.chiseled_bookshelf.insert.enchanted", "block.chiseled_bookshelf.pickup", "block.chiseled_bookshelf.pickup.enchanted", "block.chiseled_bookshelf.place", "block.chiseled_bookshelf.step", "block.hanging_sign.break", "block.hanging_sign.fall", "block.hanging_sign.hit",
                "block.hanging_sign.place", "block.hanging_sign.step", "block.nether_wood.break", "block.nether_wood.fall", "block.nether_wood.hit", "block.nether_wood.place", "block.nether_wood.step", "block.nether_wood_button.click_off",
                "block.nether_wood_button.click_on", "block.nether_wood_door.close", "block.nether_wood_door.open", "block.nether_wood_fence_gate.close", "block.nether_wood_fence_gate.open", "block.nether_wood_hanging_sign.break", "block.nether_wood_hanging_sign.fall", "block.nether_wood_hanging_sign.hit",
                "block.nether_wood_hanging_sign.place", "block.nether_wood_hanging_sign.step", "block.nether_wood_pressure_plate.click_off", "block.nether_wood_pressure_plate.click_on", "block.nether_wood_trapdoor.close", "block.nether_wood_trapdoor.open", "block.note_block.imitate.creeper", "block.note_block.imitate.ender_dragon",
                "block.note_block.imitate.piglin", "block.note_block.imitate.skeleton", "block.note_block.imitate.wither_skeleton", "block.note_block.imitate.zombie", "entity.camel.ambient", "entity.camel.dash", "entity.camel.dash_ready", "entity.camel.death",
                "entity.camel.eat", "entity.camel.hurt", "entity.camel.saddle", "entity.camel.sit", "entity.camel.stand", "entity.camel.step", "entity.camel.step_sand"
        );
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/acacia_hanging_sign", "blocks/bamboo_block", "blocks/bamboo_button", "blocks/bamboo_door", "blocks/bamboo_fence", "blocks/bamboo_fence_gate", "blocks/bamboo_hanging_sign", "blocks/bamboo_mosaic",
                "blocks/bamboo_mosaic_slab", "blocks/bamboo_mosaic_stairs", "blocks/bamboo_planks", "blocks/bamboo_pressure_plate", "blocks/bamboo_sign", "blocks/bamboo_slab", "blocks/bamboo_stairs", "blocks/bamboo_trapdoor",
                "blocks/birch_hanging_sign", "blocks/chiseled_bookshelf", "blocks/crimson_hanging_sign", "blocks/dark_oak_hanging_sign", "blocks/jungle_hanging_sign", "blocks/mangrove_hanging_sign", "blocks/oak_hanging_sign", "blocks/piglin_head",
                "blocks/spruce_hanging_sign", "blocks/stripped_bamboo_block", "blocks/warped_hanging_sign", "entities/camel"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyCommandsMap(map);
        putSame(map, "fillbiome");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyDataMap(map);
        putSame(map,
                "acacia_hanging_sign/attached", "acacia_hanging_sign/rotation", "acacia_hanging_sign/waterlogged", "acacia_wall_hanging_sign/facing", "acacia_wall_hanging_sign/waterlogged", "bamboo_block/axis", "bamboo_button/face", "bamboo_button/facing",
                "bamboo_button/powered", "bamboo_door/facing", "bamboo_door/half", "bamboo_door/hinge", "bamboo_door/open", "bamboo_door/powered", "bamboo_fence/east", "bamboo_fence/north",
                "bamboo_fence/south", "bamboo_fence/waterlogged", "bamboo_fence/west", "bamboo_fence_gate/facing", "bamboo_fence_gate/in_wall", "bamboo_fence_gate/open", "bamboo_fence_gate/powered", "bamboo_hanging_sign/attached",
                "bamboo_hanging_sign/rotation", "bamboo_hanging_sign/waterlogged", "bamboo_mosaic_slab/type", "bamboo_mosaic_slab/waterlogged", "bamboo_mosaic_stairs/facing", "bamboo_mosaic_stairs/half", "bamboo_mosaic_stairs/shape", "bamboo_mosaic_stairs/waterlogged",
                "bamboo_pressure_plate/powered", "bamboo_sign/rotation", "bamboo_sign/waterlogged", "bamboo_slab/type", "bamboo_slab/waterlogged", "bamboo_stairs/facing", "bamboo_stairs/half", "bamboo_stairs/shape",
                "bamboo_stairs/waterlogged", "bamboo_trapdoor/facing", "bamboo_trapdoor/half", "bamboo_trapdoor/open", "bamboo_trapdoor/powered", "bamboo_trapdoor/waterlogged", "bamboo_wall_hanging_sign/facing", "bamboo_wall_hanging_sign/waterlogged",
                "bamboo_wall_sign/facing", "bamboo_wall_sign/waterlogged", "birch_hanging_sign/attached", "birch_hanging_sign/rotation", "birch_hanging_sign/waterlogged", "birch_wall_hanging_sign/facing", "birch_wall_hanging_sign/waterlogged", "chiseled_bookshelf/facing",
                "chiseled_bookshelf/slot_0_occupied", "chiseled_bookshelf/slot_1_occupied", "chiseled_bookshelf/slot_2_occupied", "chiseled_bookshelf/slot_3_occupied", "chiseled_bookshelf/slot_4_occupied", "chiseled_bookshelf/slot_5_occupied", "crimson_hanging_sign/attached", "crimson_hanging_sign/rotation",
                "crimson_hanging_sign/waterlogged", "crimson_wall_hanging_sign/facing", "crimson_wall_hanging_sign/waterlogged", "dark_oak_hanging_sign/attached", "dark_oak_hanging_sign/rotation", "dark_oak_hanging_sign/waterlogged", "dark_oak_wall_hanging_sign/facing", "dark_oak_wall_hanging_sign/waterlogged",
                "jungle_hanging_sign/attached", "jungle_hanging_sign/rotation", "jungle_hanging_sign/waterlogged", "jungle_wall_hanging_sign/facing", "jungle_wall_hanging_sign/waterlogged", "mangrove_hanging_sign/attached", "mangrove_hanging_sign/rotation", "mangrove_hanging_sign/waterlogged",
                "mangrove_wall_hanging_sign/facing", "mangrove_wall_hanging_sign/waterlogged", "oak_hanging_sign/attached", "oak_hanging_sign/rotation", "oak_hanging_sign/waterlogged", "oak_wall_hanging_sign/facing", "oak_wall_hanging_sign/waterlogged", "piglin_head/rotation",
                "piglin_wall_head/facing", "spruce_hanging_sign/attached", "spruce_hanging_sign/rotation", "spruce_hanging_sign/waterlogged", "spruce_wall_hanging_sign/facing", "spruce_wall_hanging_sign/waterlogged", "stripped_bamboo_block/axis", "warped_hanging_sign/attached",
                "warped_hanging_sign/rotation", "warped_hanging_sign/waterlogged", "warped_wall_hanging_sign/facing", "warped_wall_hanging_sign/waterlogged"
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

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1140Platform.SoundsEvent event;
        private @Nullable Minecraft1190Platform.SoundsItem item;
        private @Nullable Minecraft1190Platform.SoundsMusic music;
        private @Nullable Minecraft1190Platform.SoundsMusicDisc musicDisc;
        private @Nullable Minecraft1160Platform.SoundsParticle particle;
        private @Nullable Minecraft1140Platform.SoundsUi ui;
        private @Nullable Minecraft190Platform.SoundsWeather weather;

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1160Platform.SoundsAmbient ambient() {
            if (this.ambient == null) {
                this.ambient = new Minecraft1160PlatformImpl.SoundsAmbientImpl(this.nexo);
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
        public @NotNull Minecraft190Platform.SoundsEnchant enchant() {
            if (this.enchant == null) {
                this.enchant = new Minecraft190PlatformImpl.SoundsEnchantImpl(this.nexo);
            }
            return this.enchant;
        }

        @Override
        public @NotNull SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft1140Platform.SoundsEvent event() {
            if (this.event == null) {
                this.event = new Minecraft1140PlatformImpl.SoundsEventImpl(this.nexo);
            }
            return this.event;
        }

        @Override
        public @NotNull Minecraft1190Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft1190PlatformImpl.SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft1190Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft1190PlatformImpl.SoundsMusicImpl(this.nexo);
            }
            return this.music;
        }

        @Override
        public @NotNull Minecraft1190Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft1190PlatformImpl.SoundsMusicDiscImpl(this.nexo);
            }
            return this.musicDisc;
        }

        @Override
        public @NotNull Minecraft1160Platform.SoundsParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft1160PlatformImpl.SoundsParticleImpl(this.nexo);
            }
            return this.particle;
        }

        @Override
        public @NotNull Minecraft1140Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft1140PlatformImpl.SoundsUiImpl(this.nexo);
            }
            return this.ui;
        }

        @Override
        public @NotNull Minecraft190Platform.SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new Minecraft190PlatformImpl.SoundsWeatherImpl(this.nexo);
            }
            return this.weather;
        }

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft1190Platform.LootsChest chest;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft1160Platform.LootsGameplay gameplay;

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
        public @NotNull Minecraft1190Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft1190PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft1160Platform.LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new Minecraft1160PlatformImpl.LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

    }

    static class PropertiesImpl implements Properties {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable PropertiesBlock block;
        private @Nullable Minecraft1130Platform.PropertiesFluid fluid;

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull PropertiesBlock block() {
            if (this.block == null) {
                this.block = new PropertiesBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1130Platform.PropertiesFluid fluid() {
            if (this.fluid == null) {
                this.fluid = new Minecraft1130PlatformImpl.PropertiesFluidImpl(this.nexo);
            }
            return this.fluid;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1180Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1150Platform.ImagesMap map;
        private @Nullable Minecraft1170Platform.ImagesMisc misc;
        private @Nullable Minecraft1190Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1170Platform.ImagesModels models;
        private @Nullable Minecraft1190Platform.ImagesPainting painting;
        private @Nullable Minecraft1190Platform.ImagesParticle particle;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ImagesBlock block() {
            if (this.block == null) {
                this.block = new ImagesBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesColormap colormap() {
            if (this.colormap == null) {
                this.colormap = new Minecraft161PlatformImpl.ImagesColormapImpl(this.nexo);
            }
            return this.colormap;
        }

        @Override
        public @NotNull Minecraft174Platform.ImagesEffect effect() {
            if (this.effect == null) {
                this.effect = new Minecraft174PlatformImpl.ImagesEffectImpl(this.nexo);
            }
            return this.effect;
        }

        @Override
        public @NotNull ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new ImagesEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new Minecraft161PlatformImpl.ImagesEnvironmentImpl(this.nexo);
            }
            return this.environment;
        }

        @Override
        public @NotNull Minecraft1180Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft1180PlatformImpl.ImagesFontImpl(this.nexo);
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
        public @NotNull Minecraft1150Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft1150PlatformImpl.ImagesMapImpl(this.nexo);
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft1170Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft1170PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft1190Platform.ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new Minecraft1190PlatformImpl.ImagesMobEffectImpl(this.nexo);
            }
            return this.mobEffect;
        }

        @Override
        public @NotNull Minecraft1170Platform.ImagesModels models() {
            if (this.models == null) {
                this.models = new Minecraft1170PlatformImpl.ImagesModelsImpl(this.nexo);
            }
            return this.models;
        }

        @Override
        public @NotNull Minecraft1190Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft1190PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft1190Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft1190PlatformImpl.ImagesParticleImpl(this.nexo);
            }
            return this.particle;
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

    static class TagsImpl implements Tags {

        private @Nullable BlockTags block;
        private @Nullable ItemTags item;
        private @Nullable Minecraft1130Platform.FluidTags fluid;
        private @Nullable Minecraft1190Platform.EntityTags entity;
        private @Nullable Minecraft1160Platform.RecipeTags recipe;
        private @Nullable Minecraft1190Platform.BiomeTags biome;
        private @Nullable Minecraft1190Platform.StructureTags structure;

        @Override
        public @NotNull BlockTags block() {
            if (this.block == null) {
                this.block = new BlockTagsImpl();
            }
            return this.block;
        }

        @Override
        public @NotNull ItemTags item() {
            if (this.item == null) {
                this.item = new ItemTagsImpl();
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft1130Platform.FluidTags fluid() {
            if (this.fluid == null) {
                this.fluid = new Minecraft1130PlatformImpl.FluidTagsImpl();
            }
            return this.fluid;
        }

        @Override
        public @NotNull Minecraft1190Platform.EntityTags entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1190PlatformImpl.EntityTagsImpl();
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft1160Platform.RecipeTags recipe() {
            if (this.recipe == null) {
                this.recipe = new Minecraft1160PlatformImpl.RecipeTagsImpl();
            }
            return this.recipe;
        }

        @Override
        public @NotNull Minecraft1190Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft1190PlatformImpl.BiomeTagsImpl();
            }
            return this.biome;
        }

        @Override
        public @NotNull Minecraft1190Platform.StructureTags structure() {
            if (this.structure == null) {
                this.structure = new Minecraft1190PlatformImpl.StructureTagsImpl();
            }
            return this.structure;
        }

    }

    static class BlocksImpl extends Minecraft1190PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaHangingSign() {
            return get("acacia_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaWallHangingSign() {
            return get("acacia_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooBlock() {
            return get("bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooButton() {
            return get("bamboo_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooDoor() {
            return get("bamboo_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooFence() {
            return get("bamboo_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooFenceGate() {
            return get("bamboo_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooHangingSign() {
            return get("bamboo_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooMosaic() {
            return get("bamboo_mosaic");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooMosaicSlab() {
            return get("bamboo_mosaic_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooMosaicStairs() {
            return get("bamboo_mosaic_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooPlanks() {
            return get("bamboo_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooPressurePlate() {
            return get("bamboo_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooSign() {
            return get("bamboo_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooSlab() {
            return get("bamboo_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooStairs() {
            return get("bamboo_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooTrapdoor() {
            return get("bamboo_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooWallHangingSign() {
            return get("bamboo_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooWallSign() {
            return get("bamboo_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchHangingSign() {
            return get("birch_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchWallHangingSign() {
            return get("birch_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledBookshelf() {
            return get("chiseled_bookshelf");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonHangingSign() {
            return get("crimson_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonWallHangingSign() {
            return get("crimson_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakHangingSign() {
            return get("dark_oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakWallHangingSign() {
            return get("dark_oak_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleHangingSign() {
            return get("jungle_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleWallHangingSign() {
            return get("jungle_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveHangingSign() {
            return get("mangrove_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveWallHangingSign() {
            return get("mangrove_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakHangingSign() {
            return get("oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakWallHangingSign() {
            return get("oak_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> piglinHead() {
            return get("piglin_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> piglinWallHead() {
            return get("piglin_wall_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceHangingSign() {
            return get("spruce_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceWallHangingSign() {
            return get("spruce_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedBambooBlock() {
            return get("stripped_bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedHangingSign() {
            return get("warped_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedWallHangingSign() {
            return get("warped_wall_hanging_sign");
        }

    }

    static class ItemsImpl extends Minecraft1190PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaHangingSign() {
            return get("acacia_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooBlock() {
            return get("bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooButton() {
            return get("bamboo_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooChestRaft() {
            return get("bamboo_chest_raft");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooDoor() {
            return get("bamboo_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooFence() {
            return get("bamboo_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooFenceGate() {
            return get("bamboo_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooHangingSign() {
            return get("bamboo_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooMosaic() {
            return get("bamboo_mosaic");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooMosaicSlab() {
            return get("bamboo_mosaic_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooMosaicStairs() {
            return get("bamboo_mosaic_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooPlanks() {
            return get("bamboo_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooPressurePlate() {
            return get("bamboo_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooRaft() {
            return get("bamboo_raft");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooSign() {
            return get("bamboo_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooSlab() {
            return get("bamboo_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooStairs() {
            return get("bamboo_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooTrapdoor() {
            return get("bamboo_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchHangingSign() {
            return get("birch_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> camelSpawnEgg() {
            return get("camel_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledBookshelf() {
            return get("chiseled_bookshelf");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonHangingSign() {
            return get("crimson_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakHangingSign() {
            return get("dark_oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleHangingSign() {
            return get("jungle_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveHangingSign() {
            return get("mangrove_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakHangingSign() {
            return get("oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> piglinHead() {
            return get("piglin_head");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceHangingSign() {
            return get("spruce_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedBambooBlock() {
            return get("stripped_bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedHangingSign() {
            return get("warped_hanging_sign");
        }

    }

    static class ItemCategoriesImpl extends Minecraft1120PlatformImpl.ItemCategoriesImpl implements ItemCategories {

        public ItemCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> coloredBlocks() {
            return get("colored_blocks");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> functionalBlocks() {
            return get("functional_blocks");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> opBlocks() {
            return get("op_blocks");
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> spawnEggs() {
            return get("spawn_eggs");
        }

    }

    static class EntitiesImpl extends Minecraft1190PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> camel() {
            return get("camel");
        }

    }

    static class SoundsBlockImpl extends Minecraft1190PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodBreak() {
            return get("block.bamboo_wood.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodFall() {
            return get("block.bamboo_wood.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodHit() {
            return get("block.bamboo_wood.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodPlace() {
            return get("block.bamboo_wood.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodStep() {
            return get("block.bamboo_wood.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodButtonClickOff() {
            return get("block.bamboo_wood_button.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodButtonClickOn() {
            return get("block.bamboo_wood_button.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodDoorClose() {
            return get("block.bamboo_wood_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodDoorOpen() {
            return get("block.bamboo_wood_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodFenceGateClose() {
            return get("block.bamboo_wood_fence_gate.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodFenceGateOpen() {
            return get("block.bamboo_wood_fence_gate.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodHangingSignBreak() {
            return get("block.bamboo_wood_hanging_sign.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodHangingSignFall() {
            return get("block.bamboo_wood_hanging_sign.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodHangingSignHit() {
            return get("block.bamboo_wood_hanging_sign.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodHangingSignPlace() {
            return get("block.bamboo_wood_hanging_sign.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodHangingSignStep() {
            return get("block.bamboo_wood_hanging_sign.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodPressurePlateClickOff() {
            return get("block.bamboo_wood_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodPressurePlateClickOn() {
            return get("block.bamboo_wood_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodTrapdoorClose() {
            return get("block.bamboo_wood_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooWoodTrapdoorOpen() {
            return get("block.bamboo_wood_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledBookshelfBreak() {
            return get("block.chiseled_bookshelf.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledBookshelfFall() {
            return get("block.chiseled_bookshelf.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledBookshelfHit() {
            return get("block.chiseled_bookshelf.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledBookshelfInsert() {
            return get("block.chiseled_bookshelf.insert");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledBookshelfInsertEnchanted() {
            return get("block.chiseled_bookshelf.insert.enchanted");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledBookshelfPickup() {
            return get("block.chiseled_bookshelf.pickup");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledBookshelfPickupEnchanted() {
            return get("block.chiseled_bookshelf.pickup.enchanted");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledBookshelfPlace() {
            return get("block.chiseled_bookshelf.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledBookshelfStep() {
            return get("block.chiseled_bookshelf.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingSignBreak() {
            return get("block.hanging_sign.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingSignFall() {
            return get("block.hanging_sign.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingSignHit() {
            return get("block.hanging_sign.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingSignPlace() {
            return get("block.hanging_sign.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingSignStep() {
            return get("block.hanging_sign.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodBreak() {
            return get("block.nether_wood.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodFall() {
            return get("block.nether_wood.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodHit() {
            return get("block.nether_wood.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodPlace() {
            return get("block.nether_wood.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodStep() {
            return get("block.nether_wood.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodButtonClickOff() {
            return get("block.nether_wood_button.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodButtonClickOn() {
            return get("block.nether_wood_button.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodDoorClose() {
            return get("block.nether_wood_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodDoorOpen() {
            return get("block.nether_wood_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodFenceGateClose() {
            return get("block.nether_wood_fence_gate.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodFenceGateOpen() {
            return get("block.nether_wood_fence_gate.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodHangingSignBreak() {
            return get("block.nether_wood_hanging_sign.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodHangingSignFall() {
            return get("block.nether_wood_hanging_sign.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodHangingSignHit() {
            return get("block.nether_wood_hanging_sign.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodHangingSignPlace() {
            return get("block.nether_wood_hanging_sign.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodHangingSignStep() {
            return get("block.nether_wood_hanging_sign.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodPressurePlateClickOff() {
            return get("block.nether_wood_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodPressurePlateClickOn() {
            return get("block.nether_wood_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodTrapdoorClose() {
            return get("block.nether_wood_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWoodTrapdoorOpen() {
            return get("block.nether_wood_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockImitateCreeper() {
            return get("block.note_block.imitate.creeper");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockImitateEnderDragon() {
            return get("block.note_block.imitate.ender_dragon");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockImitatePiglin() {
            return get("block.note_block.imitate.piglin");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockImitateSkeleton() {
            return get("block.note_block.imitate.skeleton");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockImitateWitherSkeleton() {
            return get("block.note_block.imitate.wither_skeleton");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockImitateZombie() {
            return get("block.note_block.imitate.zombie");
        }

    }

    static class SoundsEntityImpl extends Minecraft1190PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelAmbient() {
            return get("entity.camel.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelDash() {
            return get("entity.camel.dash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelDashReady() {
            return get("entity.camel.dash_ready");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelDeath() {
            return get("entity.camel.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelEat() {
            return get("entity.camel.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHurt() {
            return get("entity.camel.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelSaddle() {
            return get("entity.camel.saddle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelSit() {
            return get("entity.camel.sit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelStand() {
            return get("entity.camel.stand");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelStep() {
            return get("entity.camel.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelStepSand() {
            return get("entity.camel.step_sand");
        }

    }

    static class LootsBlockImpl extends Minecraft1190PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaHangingSign() {
            return get("blocks/acacia_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooBlock() {
            return get("blocks/bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooButton() {
            return get("blocks/bamboo_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooDoor() {
            return get("blocks/bamboo_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooFence() {
            return get("blocks/bamboo_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooFenceGate() {
            return get("blocks/bamboo_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooHangingSign() {
            return get("blocks/bamboo_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooMosaic() {
            return get("blocks/bamboo_mosaic");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooMosaicSlab() {
            return get("blocks/bamboo_mosaic_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooMosaicStairs() {
            return get("blocks/bamboo_mosaic_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooPlanks() {
            return get("blocks/bamboo_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooPressurePlate() {
            return get("blocks/bamboo_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooSign() {
            return get("blocks/bamboo_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooSlab() {
            return get("blocks/bamboo_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooStairs() {
            return get("blocks/bamboo_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooTrapdoor() {
            return get("blocks/bamboo_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchHangingSign() {
            return get("blocks/birch_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledBookshelf() {
            return get("blocks/chiseled_bookshelf");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonHangingSign() {
            return get("blocks/crimson_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakHangingSign() {
            return get("blocks/dark_oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleHangingSign() {
            return get("blocks/jungle_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveHangingSign() {
            return get("blocks/mangrove_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakHangingSign() {
            return get("blocks/oak_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> piglinHead() {
            return get("blocks/piglin_head");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceHangingSign() {
            return get("blocks/spruce_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedBambooBlock() {
            return get("blocks/stripped_bamboo_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedHangingSign() {
            return get("blocks/warped_hanging_sign");
        }

    }

    static class LootsEntityImpl extends Minecraft1190PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> camel() {
            return get("entities/camel");
        }

    }

    static class CommandsImpl extends Minecraft1190PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> fillbiome() {
            return get("fillbiome");
        }

    }

    static class PropertiesBlockImpl extends Minecraft1190PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignAttached() {
            return getConstrained("acacia_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignRotation() {
            return getConstrained("acacia_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignWaterlogged() {
            return getConstrained("acacia_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignFacing() {
            return getConstrained("acacia_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignWaterlogged() {
            return getConstrained("acacia_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooBlockAxis() {
            return getConstrained("bamboo_block/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonFace() {
            return getConstrained("bamboo_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonFacing() {
            return getConstrained("bamboo_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonPowered() {
            return getConstrained("bamboo_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorFacing() {
            return getConstrained("bamboo_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorHalf() {
            return getConstrained("bamboo_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorHinge() {
            return getConstrained("bamboo_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorOpen() {
            return getConstrained("bamboo_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorPowered() {
            return getConstrained("bamboo_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceEast() {
            return getConstrained("bamboo_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceNorth() {
            return getConstrained("bamboo_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceSouth() {
            return getConstrained("bamboo_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceWaterlogged() {
            return getConstrained("bamboo_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceWest() {
            return getConstrained("bamboo_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateFacing() {
            return getConstrained("bamboo_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateInWall() {
            return getConstrained("bamboo_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateOpen() {
            return getConstrained("bamboo_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGatePowered() {
            return getConstrained("bamboo_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignAttached() {
            return getConstrained("bamboo_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignRotation() {
            return getConstrained("bamboo_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignWaterlogged() {
            return getConstrained("bamboo_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicSlabType() {
            return getConstrained("bamboo_mosaic_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicSlabWaterlogged() {
            return getConstrained("bamboo_mosaic_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsFacing() {
            return getConstrained("bamboo_mosaic_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsHalf() {
            return getConstrained("bamboo_mosaic_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsShape() {
            return getConstrained("bamboo_mosaic_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsWaterlogged() {
            return getConstrained("bamboo_mosaic_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooPressurePlatePowered() {
            return getConstrained("bamboo_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSignRotation() {
            return getConstrained("bamboo_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSignWaterlogged() {
            return getConstrained("bamboo_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSlabType() {
            return getConstrained("bamboo_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSlabWaterlogged() {
            return getConstrained("bamboo_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsFacing() {
            return getConstrained("bamboo_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsHalf() {
            return getConstrained("bamboo_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsShape() {
            return getConstrained("bamboo_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsWaterlogged() {
            return getConstrained("bamboo_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorFacing() {
            return getConstrained("bamboo_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorHalf() {
            return getConstrained("bamboo_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorOpen() {
            return getConstrained("bamboo_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorPowered() {
            return getConstrained("bamboo_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorWaterlogged() {
            return getConstrained("bamboo_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallHangingSignFacing() {
            return getConstrained("bamboo_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallHangingSignWaterlogged() {
            return getConstrained("bamboo_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallSignFacing() {
            return getConstrained("bamboo_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallSignWaterlogged() {
            return getConstrained("bamboo_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignAttached() {
            return getConstrained("birch_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignRotation() {
            return getConstrained("birch_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignWaterlogged() {
            return getConstrained("birch_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignFacing() {
            return getConstrained("birch_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignWaterlogged() {
            return getConstrained("birch_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfFacing() {
            return getConstrained("chiseled_bookshelf/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot0Occupied() {
            return getConstrained("chiseled_bookshelf/slot_0_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot1Occupied() {
            return getConstrained("chiseled_bookshelf/slot_1_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot2Occupied() {
            return getConstrained("chiseled_bookshelf/slot_2_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot3Occupied() {
            return getConstrained("chiseled_bookshelf/slot_3_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot4Occupied() {
            return getConstrained("chiseled_bookshelf/slot_4_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot5Occupied() {
            return getConstrained("chiseled_bookshelf/slot_5_occupied");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignAttached() {
            return getConstrained("crimson_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignRotation() {
            return getConstrained("crimson_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignWaterlogged() {
            return getConstrained("crimson_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignFacing() {
            return getConstrained("crimson_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignWaterlogged() {
            return getConstrained("crimson_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignAttached() {
            return getConstrained("dark_oak_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignRotation() {
            return getConstrained("dark_oak_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignWaterlogged() {
            return getConstrained("dark_oak_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignFacing() {
            return getConstrained("dark_oak_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignWaterlogged() {
            return getConstrained("dark_oak_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignAttached() {
            return getConstrained("jungle_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignRotation() {
            return getConstrained("jungle_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignWaterlogged() {
            return getConstrained("jungle_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignFacing() {
            return getConstrained("jungle_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignWaterlogged() {
            return getConstrained("jungle_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignAttached() {
            return getConstrained("mangrove_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignRotation() {
            return getConstrained("mangrove_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignWaterlogged() {
            return getConstrained("mangrove_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignFacing() {
            return getConstrained("mangrove_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignWaterlogged() {
            return getConstrained("mangrove_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignAttached() {
            return getConstrained("oak_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignRotation() {
            return getConstrained("oak_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignWaterlogged() {
            return getConstrained("oak_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignFacing() {
            return getConstrained("oak_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignWaterlogged() {
            return getConstrained("oak_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadRotation() {
            return getConstrained("piglin_head/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadFacing() {
            return getConstrained("piglin_wall_head/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignAttached() {
            return getConstrained("spruce_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignRotation() {
            return getConstrained("spruce_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignWaterlogged() {
            return getConstrained("spruce_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignFacing() {
            return getConstrained("spruce_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignWaterlogged() {
            return getConstrained("spruce_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBambooBlockAxis() {
            return getConstrained("stripped_bamboo_block/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignAttached() {
            return getConstrained("warped_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignRotation() {
            return getConstrained("warped_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignWaterlogged() {
            return getConstrained("warped_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignFacing() {
            return getConstrained("warped_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignWaterlogged() {
            return getConstrained("warped_wall_hanging_sign/waterlogged");
        }

    }

    static class ImagesBlockImpl extends Minecraft1190PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bambooBlock() {
            return get("textures/block/bamboo_block.png");
        }

        @Override
        public @Nullable Resource<Image> bambooBlockTop() {
            return get("textures/block/bamboo_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> bambooDoorBottom() {
            return get("textures/block/bamboo_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> bambooDoorTop() {
            return get("textures/block/bamboo_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> bambooFence() {
            return get("textures/block/bamboo_fence.png");
        }

        @Override
        public @Nullable Resource<Image> bambooFenceGate() {
            return get("textures/block/bamboo_fence_gate.png");
        }

        @Override
        public @Nullable Resource<Image> bambooFenceGateParticle() {
            return get("textures/block/bamboo_fence_gate_particle.png");
        }

        @Override
        public @Nullable Resource<Image> bambooFenceParticle() {
            return get("textures/block/bamboo_fence_particle.png");
        }

        @Override
        public @Nullable Resource<Image> bambooMosaic() {
            return get("textures/block/bamboo_mosaic.png");
        }

        @Override
        public @Nullable Resource<Image> bambooPlanks() {
            return get("textures/block/bamboo_planks.png");
        }

        @Override
        public @Nullable Resource<Image> bambooTrapdoor() {
            return get("textures/block/bamboo_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledBookshelfEmpty() {
            return get("textures/block/chiseled_bookshelf_empty.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledBookshelfOccupied() {
            return get("textures/block/chiseled_bookshelf_occupied.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledBookshelfSide() {
            return get("textures/block/chiseled_bookshelf_side.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledBookshelfTop() {
            return get("textures/block/chiseled_bookshelf_top.png");
        }

        @Override
        public @Nullable Resource<Image> strippedBambooBlock() {
            return get("textures/block/stripped_bamboo_block.png");
        }

        @Override
        public @Nullable Resource<Image> strippedBambooBlockTop() {
            return get("textures/block/stripped_bamboo_block_top.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1190PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> boatBamboo() {
            return get("textures/entity/boat/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> camelCamel() {
            return get("textures/entity/camel/camel.png");
        }

        @Override
        public @Nullable Resource<Image> chestBoatBamboo() {
            return get("textures/entity/chest_boat/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> playerSlimAlex() {
            return get("textures/entity/player/slim/alex.png");
        }

        @Override
        public @Nullable Resource<Image> playerSlimAri() {
            return get("textures/entity/player/slim/ari.png");
        }

        @Override
        public @Nullable Resource<Image> playerSlimEfe() {
            return get("textures/entity/player/slim/efe.png");
        }

        @Override
        public @Nullable Resource<Image> playerSlimKai() {
            return get("textures/entity/player/slim/kai.png");
        }

        @Override
        public @Nullable Resource<Image> playerSlimMakena() {
            return get("textures/entity/player/slim/makena.png");
        }

        @Override
        public @Nullable Resource<Image> playerSlimNoor() {
            return get("textures/entity/player/slim/noor.png");
        }

        @Override
        public @Nullable Resource<Image> playerSlimSteve() {
            return get("textures/entity/player/slim/steve.png");
        }

        @Override
        public @Nullable Resource<Image> playerSlimSunny() {
            return get("textures/entity/player/slim/sunny.png");
        }

        @Override
        public @Nullable Resource<Image> playerSlimZuri() {
            return get("textures/entity/player/slim/zuri.png");
        }

        @Override
        public @Nullable Resource<Image> playerWideAlex() {
            return get("textures/entity/player/wide/alex.png");
        }

        @Override
        public @Nullable Resource<Image> playerWideAri() {
            return get("textures/entity/player/wide/ari.png");
        }

        @Override
        public @Nullable Resource<Image> playerWideEfe() {
            return get("textures/entity/player/wide/efe.png");
        }

        @Override
        public @Nullable Resource<Image> playerWideKai() {
            return get("textures/entity/player/wide/kai.png");
        }

        @Override
        public @Nullable Resource<Image> playerWideMakena() {
            return get("textures/entity/player/wide/makena.png");
        }

        @Override
        public @Nullable Resource<Image> playerWideNoor() {
            return get("textures/entity/player/wide/noor.png");
        }

        @Override
        public @Nullable Resource<Image> playerWideSteve() {
            return get("textures/entity/player/wide/steve.png");
        }

        @Override
        public @Nullable Resource<Image> playerWideSunny() {
            return get("textures/entity/player/wide/sunny.png");
        }

        @Override
        public @Nullable Resource<Image> playerWideZuri() {
            return get("textures/entity/player/wide/zuri.png");
        }

        @Override
        public @Nullable Resource<Image> signsBamboo() {
            return get("textures/entity/signs/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingAcacia() {
            return get("textures/entity/signs/hanging/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingBamboo() {
            return get("textures/entity/signs/hanging/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingBirch() {
            return get("textures/entity/signs/hanging/birch.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingCrimson() {
            return get("textures/entity/signs/hanging/crimson.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingDarkOak() {
            return get("textures/entity/signs/hanging/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingJungle() {
            return get("textures/entity/signs/hanging/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingMangrove() {
            return get("textures/entity/signs/hanging/mangrove.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingOak() {
            return get("textures/entity/signs/hanging/oak.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingSpruce() {
            return get("textures/entity/signs/hanging/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingWarped() {
            return get("textures/entity/signs/hanging/warped.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1191PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> checkmark() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> hangingSignsAcacia() {
            return get("textures/gui/hanging_signs/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> hangingSignsBamboo() {
            return get("textures/gui/hanging_signs/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> hangingSignsBirch() {
            return get("textures/gui/hanging_signs/birch.png");
        }

        @Override
        public @Nullable Resource<Image> hangingSignsCrimson() {
            return get("textures/gui/hanging_signs/crimson.png");
        }

        @Override
        public @Nullable Resource<Image> hangingSignsDarkOak() {
            return get("textures/gui/hanging_signs/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> hangingSignsJungle() {
            return get("textures/gui/hanging_signs/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> hangingSignsMangrove() {
            return get("textures/gui/hanging_signs/mangrove.png");
        }

        @Override
        public @Nullable Resource<Image> hangingSignsOak() {
            return get("textures/gui/hanging_signs/oak.png");
        }

        @Override
        public @Nullable Resource<Image> hangingSignsSpruce() {
            return get("textures/gui/hanging_signs/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> hangingSignsWarped() {
            return get("textures/gui/hanging_signs/warped.png");
        }

    }

    static class ImagesItemImpl extends Minecraft1190PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> acaciaHangingSign() {
            return get("textures/item/acacia_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> bambooChestRaft() {
            return get("textures/item/bamboo_chest_raft.png");
        }

        @Override
        public @Nullable Resource<Image> bambooDoor() {
            return get("textures/item/bamboo_door.png");
        }

        @Override
        public @Nullable Resource<Image> bambooHangingSign() {
            return get("textures/item/bamboo_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> bambooRaft() {
            return get("textures/item/bamboo_raft.png");
        }

        @Override
        public @Nullable Resource<Image> bambooSign() {
            return get("textures/item/bamboo_sign.png");
        }

        @Override
        public @Nullable Resource<Image> birchHangingSign() {
            return get("textures/item/birch_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> crimsonHangingSign() {
            return get("textures/item/crimson_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakHangingSign() {
            return get("textures/item/dark_oak_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> jungleHangingSign() {
            return get("textures/item/jungle_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveHangingSign() {
            return get("textures/item/mangrove_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> oakHangingSign() {
            return get("textures/item/oak_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> spruceHangingSign() {
            return get("textures/item/spruce_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> warpedHangingSign() {
            return get("textures/item/warped_hanging_sign.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1190PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaHangingSign() {
            return get("models/block/acacia_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> bambooBlock() {
            return get("models/block/bamboo_block.json");
        }

        @Override
        public @Nullable Resource<Model> bambooBlockX() {
            return get("models/block/bamboo_block_x.json");
        }

        @Override
        public @Nullable Resource<Model> bambooBlockY() {
            return get("models/block/bamboo_block_y.json");
        }

        @Override
        public @Nullable Resource<Model> bambooBlockZ() {
            return get("models/block/bamboo_block_z.json");
        }

        @Override
        public @Nullable Resource<Model> bambooButton() {
            return get("models/block/bamboo_button.json");
        }

        @Override
        public @Nullable Resource<Model> bambooButtonInventory() {
            return get("models/block/bamboo_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> bambooButtonPressed() {
            return get("models/block/bamboo_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> bambooDoorBottomLeft() {
            return get("models/block/bamboo_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> bambooDoorBottomLeftOpen() {
            return get("models/block/bamboo_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> bambooDoorBottomRight() {
            return get("models/block/bamboo_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> bambooDoorBottomRightOpen() {
            return get("models/block/bamboo_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> bambooDoorTopLeft() {
            return get("models/block/bamboo_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> bambooDoorTopLeftOpen() {
            return get("models/block/bamboo_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> bambooDoorTopRight() {
            return get("models/block/bamboo_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> bambooDoorTopRightOpen() {
            return get("models/block/bamboo_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFenceGate() {
            return get("models/block/bamboo_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFenceGateOpen() {
            return get("models/block/bamboo_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFenceGateWall() {
            return get("models/block/bamboo_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFenceGateWallOpen() {
            return get("models/block/bamboo_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFenceInventory() {
            return get("models/block/bamboo_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFencePost() {
            return get("models/block/bamboo_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFenceSideEast() {
            return get("models/block/bamboo_fence_side_east.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFenceSideNorth() {
            return get("models/block/bamboo_fence_side_north.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFenceSideSouth() {
            return get("models/block/bamboo_fence_side_south.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFenceSideWest() {
            return get("models/block/bamboo_fence_side_west.json");
        }

        @Override
        public @Nullable Resource<Model> bambooHangingSign() {
            return get("models/block/bamboo_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> bambooMosaic() {
            return get("models/block/bamboo_mosaic.json");
        }

        @Override
        public @Nullable Resource<Model> bambooMosaicSlab() {
            return get("models/block/bamboo_mosaic_slab.json");
        }

        @Override
        public @Nullable Resource<Model> bambooMosaicSlabTop() {
            return get("models/block/bamboo_mosaic_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> bambooMosaicStairs() {
            return get("models/block/bamboo_mosaic_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> bambooMosaicStairsInner() {
            return get("models/block/bamboo_mosaic_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> bambooMosaicStairsOuter() {
            return get("models/block/bamboo_mosaic_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> bambooPlanks() {
            return get("models/block/bamboo_planks.json");
        }

        @Override
        public @Nullable Resource<Model> bambooPressurePlate() {
            return get("models/block/bamboo_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> bambooPressurePlateDown() {
            return get("models/block/bamboo_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> bambooSign() {
            return get("models/block/bamboo_sign.json");
        }

        @Override
        public @Nullable Resource<Model> bambooSlab() {
            return get("models/block/bamboo_slab.json");
        }

        @Override
        public @Nullable Resource<Model> bambooSlabTop() {
            return get("models/block/bamboo_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> bambooStairs() {
            return get("models/block/bamboo_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> bambooStairsInner() {
            return get("models/block/bamboo_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> bambooStairsOuter() {
            return get("models/block/bamboo_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> bambooTrapdoorBottom() {
            return get("models/block/bamboo_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> bambooTrapdoorOpen() {
            return get("models/block/bamboo_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> bambooTrapdoorTop() {
            return get("models/block/bamboo_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> birchHangingSign() {
            return get("models/block/birch_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelf() {
            return get("models/block/chiseled_bookshelf.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfEmptySlotBottomLeft() {
            return get("models/block/chiseled_bookshelf_empty_slot_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfEmptySlotBottomMid() {
            return get("models/block/chiseled_bookshelf_empty_slot_bottom_mid.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfEmptySlotBottomRight() {
            return get("models/block/chiseled_bookshelf_empty_slot_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfEmptySlotTopLeft() {
            return get("models/block/chiseled_bookshelf_empty_slot_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfEmptySlotTopMid() {
            return get("models/block/chiseled_bookshelf_empty_slot_top_mid.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfEmptySlotTopRight() {
            return get("models/block/chiseled_bookshelf_empty_slot_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfInventory() {
            return get("models/block/chiseled_bookshelf_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfOccupiedSlotBottomLeft() {
            return get("models/block/chiseled_bookshelf_occupied_slot_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfOccupiedSlotBottomMid() {
            return get("models/block/chiseled_bookshelf_occupied_slot_bottom_mid.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfOccupiedSlotBottomRight() {
            return get("models/block/chiseled_bookshelf_occupied_slot_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfOccupiedSlotTopLeft() {
            return get("models/block/chiseled_bookshelf_occupied_slot_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfOccupiedSlotTopMid() {
            return get("models/block/chiseled_bookshelf_occupied_slot_top_mid.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelfOccupiedSlotTopRight() {
            return get("models/block/chiseled_bookshelf_occupied_slot_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonHangingSign() {
            return get("models/block/crimson_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> cubeColumnUvLockedX() {
            return get("models/block/cube_column_uv_locked_x.json");
        }

        @Override
        public @Nullable Resource<Model> cubeColumnUvLockedY() {
            return get("models/block/cube_column_uv_locked_y.json");
        }

        @Override
        public @Nullable Resource<Model> cubeColumnUvLockedZ() {
            return get("models/block/cube_column_uv_locked_z.json");
        }

        @Override
        public @Nullable Resource<Model> customFenceInventory() {
            return get("models/block/custom_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> customFencePost() {
            return get("models/block/custom_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> customFenceSideEast() {
            return get("models/block/custom_fence_side_east.json");
        }

        @Override
        public @Nullable Resource<Model> customFenceSideNorth() {
            return get("models/block/custom_fence_side_north.json");
        }

        @Override
        public @Nullable Resource<Model> customFenceSideSouth() {
            return get("models/block/custom_fence_side_south.json");
        }

        @Override
        public @Nullable Resource<Model> customFenceSideWest() {
            return get("models/block/custom_fence_side_west.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakHangingSign() {
            return get("models/block/dark_oak_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> jungleHangingSign() {
            return get("models/block/jungle_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveHangingSign() {
            return get("models/block/mangrove_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> oakHangingSign() {
            return get("models/block/oak_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> spruceHangingSign() {
            return get("models/block/spruce_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> strippedBambooBlock() {
            return get("models/block/stripped_bamboo_block.json");
        }

        @Override
        public @Nullable Resource<Model> strippedBambooBlockX() {
            return get("models/block/stripped_bamboo_block_x.json");
        }

        @Override
        public @Nullable Resource<Model> strippedBambooBlockY() {
            return get("models/block/stripped_bamboo_block_y.json");
        }

        @Override
        public @Nullable Resource<Model> strippedBambooBlockZ() {
            return get("models/block/stripped_bamboo_block_z.json");
        }

        @Override
        public @Nullable Resource<Model> templateChiseledBookshelfSlotBottomLeft() {
            return get("models/block/template_chiseled_bookshelf_slot_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> templateChiseledBookshelfSlotBottomMid() {
            return get("models/block/template_chiseled_bookshelf_slot_bottom_mid.json");
        }

        @Override
        public @Nullable Resource<Model> templateChiseledBookshelfSlotBottomRight() {
            return get("models/block/template_chiseled_bookshelf_slot_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> templateChiseledBookshelfSlotTopLeft() {
            return get("models/block/template_chiseled_bookshelf_slot_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> templateChiseledBookshelfSlotTopMid() {
            return get("models/block/template_chiseled_bookshelf_slot_top_mid.json");
        }

        @Override
        public @Nullable Resource<Model> templateChiseledBookshelfSlotTopRight() {
            return get("models/block/template_chiseled_bookshelf_slot_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> templateCustomFenceGate() {
            return get("models/block/template_custom_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> templateCustomFenceGateOpen() {
            return get("models/block/template_custom_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> templateCustomFenceGateWall() {
            return get("models/block/template_custom_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> templateCustomFenceGateWallOpen() {
            return get("models/block/template_custom_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> warpedHangingSign() {
            return get("models/block/warped_hanging_sign.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1190PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaHangingSign() {
            return get("models/item/acacia_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> bambooBlock() {
            return get("models/item/bamboo_block.json");
        }

        @Override
        public @Nullable Resource<Model> bambooButton() {
            return get("models/item/bamboo_button.json");
        }

        @Override
        public @Nullable Resource<Model> bambooChestRaft() {
            return get("models/item/bamboo_chest_raft.json");
        }

        @Override
        public @Nullable Resource<Model> bambooDoor() {
            return get("models/item/bamboo_door.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFence() {
            return get("models/item/bamboo_fence.json");
        }

        @Override
        public @Nullable Resource<Model> bambooFenceGate() {
            return get("models/item/bamboo_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> bambooHangingSign() {
            return get("models/item/bamboo_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> bambooMosaic() {
            return get("models/item/bamboo_mosaic.json");
        }

        @Override
        public @Nullable Resource<Model> bambooMosaicSlab() {
            return get("models/item/bamboo_mosaic_slab.json");
        }

        @Override
        public @Nullable Resource<Model> bambooMosaicStairs() {
            return get("models/item/bamboo_mosaic_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> bambooPlanks() {
            return get("models/item/bamboo_planks.json");
        }

        @Override
        public @Nullable Resource<Model> bambooPressurePlate() {
            return get("models/item/bamboo_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> bambooRaft() {
            return get("models/item/bamboo_raft.json");
        }

        @Override
        public @Nullable Resource<Model> bambooSign() {
            return get("models/item/bamboo_sign.json");
        }

        @Override
        public @Nullable Resource<Model> bambooSlab() {
            return get("models/item/bamboo_slab.json");
        }

        @Override
        public @Nullable Resource<Model> bambooStairs() {
            return get("models/item/bamboo_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> bambooTrapdoor() {
            return get("models/item/bamboo_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> birchHangingSign() {
            return get("models/item/birch_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> camelSpawnEgg() {
            return get("models/item/camel_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBookshelf() {
            return get("models/item/chiseled_bookshelf.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonHangingSign() {
            return get("models/item/crimson_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakHangingSign() {
            return get("models/item/dark_oak_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> jungleHangingSign() {
            return get("models/item/jungle_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveHangingSign() {
            return get("models/item/mangrove_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> oakHangingSign() {
            return get("models/item/oak_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> piglinHead() {
            return get("models/item/piglin_head.json");
        }

        @Override
        public @Nullable Resource<Model> spruceHangingSign() {
            return get("models/item/spruce_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> strippedBambooBlock() {
            return get("models/item/stripped_bamboo_block.json");
        }

        @Override
        public @Nullable Resource<Model> warpedHangingSign() {
            return get("models/item/warped_hanging_sign.json");
        }

    }

    static class LanguagesImpl extends Minecraft1180PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> beLatn() {
            return get("lang/be_latn.json");
        }

        @Override
        public @Nullable Resource<Language> cbkZam() {
            return get("lang/cbk_zam.json");
        }

        @Override
        public @Nullable Resource<Language> cvCu() {
            return get("lang/cv_cu.json");
        }

        @Override
        public @Nullable Resource<Language> frCh() {
            return get("lang/fr_ch.json");
        }

        @Override
        public @Nullable Resource<Language> goFr() {
            return get("lang/go_fr.json");
        }

        @Override
        public @Nullable Resource<Language> halUa() {
            return get("lang/hal_ua.json");
        }

        @Override
        public @Nullable Resource<Language> hnNo() {
            return get("lang/hn_no.json");
        }

        @Override
        public @Nullable Resource<Language> jvId() {
            return get("lang/jv_id.json");
        }

        @Override
        public @Nullable Resource<Language> loLa() {
            return get("lang/lo_la.json");
        }

        @Override
        public @Nullable Resource<Language> nah() {
            return get("lang/nah.json");
        }

        @Override
        public @Nullable Resource<Language> pls() {
            return get("lang/pls.json");
        }

        @Override
        public @Nullable Resource<Language> qcbEs() {
            return get("lang/qcb_es.json");
        }

        @Override
        public @Nullable Resource<Language> qid() {
            return get("lang/qid.json");
        }

        @Override
        public @Nullable Resource<Language> sahSah() {
            return get("lang/sah_sah.json");
        }

        @Override
        public @Nullable Resource<Language> srCs() {
            return get("lang/sr_cs.json");
        }

        @Override
        public @Nullable Resource<Language> tzoMx() {
            return get("lang/tzo_mx.json");
        }

        @Override
        public @Nullable Resource<Language> uzUz() {
            return get("lang/uz_uz.json");
        }

        @Override
        public @Nullable Resource<Language> vpVl() {
            return get("lang/vp_vl.json");
        }

        @Override
        public @Nullable Resource<Language> vro() {
            return get("lang/vro.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1190PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag allSigns() {
            return Feature.Tag.of("minecraft", "all_signs");
        }

        @Override
        public @NotNull Feature.Tag invalidSpawnInside() {
            return Feature.Tag.of("minecraft", "invalid_spawn_inside");
        }

    }

    static class ItemTagsImpl extends Minecraft1190PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag creeperIgniters() {
            return Feature.Tag.of("minecraft", "creeper_igniters");
        }

        @Override
        public @NotNull Feature.Tag fenceGates() {
            return Feature.Tag.of("minecraft", "fence_gates");
        }

    }

}
