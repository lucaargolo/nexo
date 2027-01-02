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
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1194Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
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

public final class Minecraft1194PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1194Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1190Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1190Platform.Structures structures;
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
    private @Nullable Tags tags;
    private @Nullable Minecraft1180Platform.Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1194PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.19.4";
    }

    @Override
    public int dataVersion() {
        return 3337;
    }

    @Override
    public int assetVersion() {
        return 13;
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
    public @NotNull Minecraft1190Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1190PlatformImpl.BiomesImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(998, Minecraft1194PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1228, Minecraft1194PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(124, Minecraft1194PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1454, Minecraft1194PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(94, Minecraft1194PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1079, Minecraft1194PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(63, Minecraft1190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(231, Minecraft1194PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(32, Minecraft1190PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(79, Minecraft1194PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1563, Minecraft1194PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "cherry_button", "cherry_door", "cherry_fence", "cherry_fence_gate", "cherry_hanging_sign", "cherry_leaves", "cherry_log", "cherry_planks",
                "cherry_pressure_plate", "cherry_sapling", "cherry_sign", "cherry_slab", "cherry_stairs", "cherry_trapdoor", "cherry_wall_hanging_sign", "cherry_wall_sign",
                "cherry_wood", "decorated_pot", "pink_petals", "potted_cherry_sapling", "potted_torchflower", "stripped_cherry_log", "stripped_cherry_wood", "suspicious_sand",
                "torchflower", "torchflower_crop"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyItemsMap(map);
        putSame(map,
                "brush", "cherry_boat", "cherry_button", "cherry_chest_boat", "cherry_door", "cherry_fence", "cherry_fence_gate", "cherry_hanging_sign",
                "cherry_leaves", "cherry_log", "cherry_planks", "cherry_pressure_plate", "cherry_sapling", "cherry_sign", "cherry_slab", "cherry_stairs",
                "cherry_trapdoor", "cherry_wood", "coast_armor_trim_smithing_template", "decorated_pot", "dune_armor_trim_smithing_template", "eye_armor_trim_smithing_template", "netherite_upgrade_smithing_template", "pink_petals",
                "rib_armor_trim_smithing_template", "sentry_armor_trim_smithing_template", "sniffer_spawn_egg", "snout_armor_trim_smithing_template", "spire_armor_trim_smithing_template", "stripped_cherry_log", "stripped_cherry_wood", "suspicious_sand",
                "tide_armor_trim_smithing_template", "torchflower", "torchflower_seeds", "vex_armor_trim_smithing_template", "ward_armor_trim_smithing_template", "wild_armor_trim_smithing_template"
        );
        map.put("pottery_shard_archer", "archer_pottery_sherd");
        map.put("pottery_shard_arms_up", "arms_up_pottery_sherd");
        map.put("pottery_shard_prize", "prize_pottery_sherd");
        map.put("pottery_shard_skull", "skull_pottery_sherd");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyEntitiesMap(map);
        putSame(map, "block_display", "interaction", "item_display", "sniffer", "text_display");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.cherry_leaves.break", "block.cherry_leaves.fall", "block.cherry_leaves.hit", "block.cherry_leaves.place", "block.cherry_leaves.step", "block.cherry_sapling.break", "block.cherry_sapling.fall", "block.cherry_sapling.hit",
                "block.cherry_sapling.place", "block.cherry_sapling.step", "block.cherry_wood.break", "block.cherry_wood.fall", "block.cherry_wood.hit", "block.cherry_wood.place", "block.cherry_wood.step", "block.cherry_wood_button.click_off",
                "block.cherry_wood_button.click_on", "block.cherry_wood_door.close", "block.cherry_wood_door.open", "block.cherry_wood_fence_gate.close", "block.cherry_wood_fence_gate.open", "block.cherry_wood_hanging_sign.break", "block.cherry_wood_hanging_sign.fall", "block.cherry_wood_hanging_sign.hit",
                "block.cherry_wood_hanging_sign.place", "block.cherry_wood_hanging_sign.step", "block.cherry_wood_pressure_plate.click_off", "block.cherry_wood_pressure_plate.click_on", "block.cherry_wood_trapdoor.close", "block.cherry_wood_trapdoor.open", "block.decorated_pot.break", "block.decorated_pot.fall",
                "block.decorated_pot.hit", "block.decorated_pot.place", "block.decorated_pot.shatter", "block.decorated_pot.step", "block.pink_petals.break", "block.pink_petals.fall", "block.pink_petals.hit", "block.pink_petals.place",
                "block.pink_petals.step", "block.suspicious_sand.break", "block.suspicious_sand.fall", "block.suspicious_sand.hit", "block.suspicious_sand.place", "block.suspicious_sand.step", "entity.sniffer.death", "entity.sniffer.digging",
                "entity.sniffer.digging_stop", "entity.sniffer.drop_seed", "entity.sniffer.eat", "entity.sniffer.happy", "entity.sniffer.hurt", "entity.sniffer.idle", "entity.sniffer.scenting", "entity.sniffer.searching",
                "entity.sniffer.sniffing", "entity.sniffer.step", "intentionally_empty", "music.overworld.cherry_grove"
        );
        map.put("item.brush.brush_sand_completed", "item.brush.brushing.sand.complete");
        map.put("item.brush.brushing", "item.brush.brushing.generic");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyParticlesMap(map);
        map.put("falling_cherry_leaves", "cherry_leaves");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/cherry_button", "blocks/cherry_door", "blocks/cherry_fence", "blocks/cherry_fence_gate", "blocks/cherry_hanging_sign", "blocks/cherry_leaves", "blocks/cherry_log", "blocks/cherry_planks",
                "blocks/cherry_pressure_plate", "blocks/cherry_sapling", "blocks/cherry_sign", "blocks/cherry_slab", "blocks/cherry_stairs", "blocks/cherry_trapdoor", "blocks/cherry_wood", "blocks/decorated_pot",
                "blocks/pink_petals", "blocks/potted_cherry_sapling", "blocks/potted_torchflower", "blocks/stripped_cherry_log", "blocks/stripped_cherry_wood", "blocks/suspicious_sand", "blocks/torchflower", "blocks/torchflower_crop",
                "entities/sniffer"
        );
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyDecorationsMap(map);
        putSame(map, "cherry_bees_005", "cherry_checked", "flower_cherry", "trees_cherry");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyCommandsMap(map);
        putSame(map, "damage", "ride");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1193PlatformImpl.applyDataMap(map);
        putSame(map,
                "cherry_button/face", "cherry_button/facing", "cherry_button/powered", "cherry_door/facing", "cherry_door/half", "cherry_door/hinge", "cherry_door/open", "cherry_door/powered",
                "cherry_fence/east", "cherry_fence/north", "cherry_fence/south", "cherry_fence/waterlogged", "cherry_fence/west", "cherry_fence_gate/facing", "cherry_fence_gate/in_wall", "cherry_fence_gate/open",
                "cherry_fence_gate/powered", "cherry_hanging_sign/attached", "cherry_hanging_sign/rotation", "cherry_hanging_sign/waterlogged", "cherry_leaves/distance", "cherry_leaves/persistent", "cherry_leaves/waterlogged", "cherry_log/axis",
                "cherry_pressure_plate/powered", "cherry_sapling/stage", "cherry_sign/rotation", "cherry_sign/waterlogged", "cherry_slab/type", "cherry_slab/waterlogged", "cherry_stairs/facing", "cherry_stairs/half",
                "cherry_stairs/shape", "cherry_stairs/waterlogged", "cherry_trapdoor/facing", "cherry_trapdoor/half", "cherry_trapdoor/open", "cherry_trapdoor/powered", "cherry_trapdoor/waterlogged", "cherry_wall_hanging_sign/facing",
                "cherry_wall_hanging_sign/waterlogged", "cherry_wall_sign/facing", "cherry_wall_sign/waterlogged", "cherry_wood/axis", "decorated_pot/facing", "decorated_pot/waterlogged", "pink_petals/facing", "pink_petals/flower_amount",
                "stripped_cherry_log/axis", "stripped_cherry_wood/axis", "suspicious_sand/dusted", "torchflower_crop/age"
        );
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1140Platform.SoundsEvent event;
        private @Nullable SoundsItem item;
        private @Nullable SoundsMusic music;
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
        public @NotNull SoundsItem item() {
            if (this.item == null) {
                this.item = new SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull SoundsMusic music() {
            if (this.music == null) {
                this.music = new SoundsMusicImpl(this.nexo);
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

        @Override
        public @NotNull Feature.Identity<SoundBase> intentionallyEmpty() {
            return get("intentionally_empty");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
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
        private @Nullable ImagesMisc misc;
        private @Nullable Minecraft1190Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1170Platform.ImagesModels models;
        private @Nullable Minecraft1190Platform.ImagesPainting painting;
        private @Nullable Minecraft1190Platform.ImagesParticle particle;
        private @Nullable ImagesTrims trims;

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
        public @NotNull ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new ImagesMiscImpl(this.nexo);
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

        @Override
        public @NotNull ImagesTrims trims() {
            if (this.trims == null) {
                this.trims = new ImagesTrimsImpl(this.nexo);
            }
            return this.trims;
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
        private @Nullable EntityTags entity;
        private @Nullable Minecraft1160Platform.RecipeTags recipe;
        private @Nullable BiomeTags biome;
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
        public @NotNull EntityTags entity() {
            if (this.entity == null) {
                this.entity = new EntityTagsImpl();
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
        public @NotNull BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new BiomeTagsImpl();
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

    static class BlocksImpl extends Minecraft1193PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryButton() {
            return get("cherry_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryDoor() {
            return get("cherry_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryFence() {
            return get("cherry_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryFenceGate() {
            return get("cherry_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryHangingSign() {
            return get("cherry_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryLeaves() {
            return get("cherry_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryLog() {
            return get("cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryPlanks() {
            return get("cherry_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryPressurePlate() {
            return get("cherry_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherrySapling() {
            return get("cherry_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherrySign() {
            return get("cherry_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherrySlab() {
            return get("cherry_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryStairs() {
            return get("cherry_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryTrapdoor() {
            return get("cherry_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryWallHangingSign() {
            return get("cherry_wall_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryWallSign() {
            return get("cherry_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryWood() {
            return get("cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> decoratedPot() {
            return get("decorated_pot");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkPetals() {
            return get("pink_petals");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedCherrySapling() {
            return get("potted_cherry_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedTorchflower() {
            return get("potted_torchflower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedCherryLog() {
            return get("stripped_cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedCherryWood() {
            return get("stripped_cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> suspiciousSand() {
            return get("suspicious_sand");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> torchflower() {
            return get("torchflower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> torchflowerCrop() {
            return get("torchflower_crop");
        }

    }

    static class ItemsImpl extends Minecraft1193PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brush() {
            return get("brush");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryBoat() {
            return get("cherry_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryButton() {
            return get("cherry_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryChestBoat() {
            return get("cherry_chest_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryDoor() {
            return get("cherry_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryFence() {
            return get("cherry_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryFenceGate() {
            return get("cherry_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryHangingSign() {
            return get("cherry_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryLeaves() {
            return get("cherry_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryLog() {
            return get("cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryPlanks() {
            return get("cherry_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryPressurePlate() {
            return get("cherry_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherrySapling() {
            return get("cherry_sapling");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherrySign() {
            return get("cherry_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherrySlab() {
            return get("cherry_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryStairs() {
            return get("cherry_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryTrapdoor() {
            return get("cherry_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryWood() {
            return get("cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> coastArmorTrimSmithingTemplate() {
            return get("coast_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> decoratedPot() {
            return get("decorated_pot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> duneArmorTrimSmithingTemplate() {
            return get("dune_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> eyeArmorTrimSmithingTemplate() {
            return get("eye_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteUpgradeSmithingTemplate() {
            return get("netherite_upgrade_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkPetals() {
            return get("pink_petals");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potteryShardArcher() {
            return get("archer_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potteryShardArmsUp() {
            return get("arms_up_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potteryShardPrize() {
            return get("prize_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potteryShardSkull() {
            return get("skull_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ribArmorTrimSmithingTemplate() {
            return get("rib_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sentryArmorTrimSmithingTemplate() {
            return get("sentry_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snifferSpawnEgg() {
            return get("sniffer_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snoutArmorTrimSmithingTemplate() {
            return get("snout_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spireArmorTrimSmithingTemplate() {
            return get("spire_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedCherryLog() {
            return get("stripped_cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedCherryWood() {
            return get("stripped_cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> suspiciousSand() {
            return get("suspicious_sand");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tideArmorTrimSmithingTemplate() {
            return get("tide_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> torchflower() {
            return get("torchflower");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> torchflowerSeeds() {
            return get("torchflower_seeds");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> vexArmorTrimSmithingTemplate() {
            return get("vex_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wardArmorTrimSmithingTemplate() {
            return get("ward_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wildArmorTrimSmithingTemplate() {
            return get("wild_armor_trim_smithing_template");
        }

    }

    static class EntitiesImpl extends Minecraft1193PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> blockDisplay() {
            return get("block_display");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> interaction() {
            return get("interaction");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> itemDisplay() {
            return get("item_display");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> sniffer() {
            return get("sniffer");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> textDisplay() {
            return get("text_display");
        }

    }

    static class SoundsBlockImpl extends Minecraft1193PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryLeavesBreak() {
            return get("block.cherry_leaves.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryLeavesFall() {
            return get("block.cherry_leaves.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryLeavesHit() {
            return get("block.cherry_leaves.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryLeavesPlace() {
            return get("block.cherry_leaves.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryLeavesStep() {
            return get("block.cherry_leaves.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherrySaplingBreak() {
            return get("block.cherry_sapling.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherrySaplingFall() {
            return get("block.cherry_sapling.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherrySaplingHit() {
            return get("block.cherry_sapling.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherrySaplingPlace() {
            return get("block.cherry_sapling.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherrySaplingStep() {
            return get("block.cherry_sapling.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodBreak() {
            return get("block.cherry_wood.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodFall() {
            return get("block.cherry_wood.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodHit() {
            return get("block.cherry_wood.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodPlace() {
            return get("block.cherry_wood.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodStep() {
            return get("block.cherry_wood.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodButtonClickOff() {
            return get("block.cherry_wood_button.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodButtonClickOn() {
            return get("block.cherry_wood_button.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodDoorClose() {
            return get("block.cherry_wood_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodDoorOpen() {
            return get("block.cherry_wood_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodFenceGateClose() {
            return get("block.cherry_wood_fence_gate.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodFenceGateOpen() {
            return get("block.cherry_wood_fence_gate.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodHangingSignBreak() {
            return get("block.cherry_wood_hanging_sign.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodHangingSignFall() {
            return get("block.cherry_wood_hanging_sign.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodHangingSignHit() {
            return get("block.cherry_wood_hanging_sign.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodHangingSignPlace() {
            return get("block.cherry_wood_hanging_sign.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodHangingSignStep() {
            return get("block.cherry_wood_hanging_sign.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodPressurePlateClickOff() {
            return get("block.cherry_wood_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodPressurePlateClickOn() {
            return get("block.cherry_wood_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodTrapdoorClose() {
            return get("block.cherry_wood_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cherryWoodTrapdoorOpen() {
            return get("block.cherry_wood_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> decoratedPotBreak() {
            return get("block.decorated_pot.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> decoratedPotFall() {
            return get("block.decorated_pot.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> decoratedPotHit() {
            return get("block.decorated_pot.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> decoratedPotPlace() {
            return get("block.decorated_pot.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> decoratedPotShatter() {
            return get("block.decorated_pot.shatter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> decoratedPotStep() {
            return get("block.decorated_pot.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pinkPetalsBreak() {
            return get("block.pink_petals.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pinkPetalsFall() {
            return get("block.pink_petals.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pinkPetalsHit() {
            return get("block.pink_petals.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pinkPetalsPlace() {
            return get("block.pink_petals.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pinkPetalsStep() {
            return get("block.pink_petals.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> suspiciousSandBreak() {
            return get("block.suspicious_sand.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> suspiciousSandFall() {
            return get("block.suspicious_sand.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> suspiciousSandHit() {
            return get("block.suspicious_sand.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> suspiciousSandPlace() {
            return get("block.suspicious_sand.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> suspiciousSandStep() {
            return get("block.suspicious_sand.step");
        }

    }

    static class SoundsEntityImpl extends Minecraft1193PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferDeath() {
            return get("entity.sniffer.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferDigging() {
            return get("entity.sniffer.digging");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferDiggingStop() {
            return get("entity.sniffer.digging_stop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferDropSeed() {
            return get("entity.sniffer.drop_seed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferEat() {
            return get("entity.sniffer.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferHappy() {
            return get("entity.sniffer.happy");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferHurt() {
            return get("entity.sniffer.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferIdle() {
            return get("entity.sniffer.idle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferScenting() {
            return get("entity.sniffer.scenting");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferSearching() {
            return get("entity.sniffer.searching");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferSniffing() {
            return get("entity.sniffer.sniffing");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferStep() {
            return get("entity.sniffer.step");
        }

    }

    static class SoundsItemImpl extends Minecraft1190PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brushBrushSandCompleted() {
            return get("item.brush.brushing.sand.complete");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brushBrushing() {
            return get("item.brush.brushing.generic");
        }

    }

    static class SoundsMusicImpl extends Minecraft1190PlatformImpl.SoundsMusicImpl implements SoundsMusic {

        public SoundsMusicImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldCherryGrove() {
            return get("music.overworld.cherry_grove");
        }

    }

    static class ParticlesImpl extends Minecraft1190PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> drippingCherryLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dripping_cherry_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingCherryLeaves() {
            return get("cherry_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> landingCherryLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "landing_cherry_leaves"));
        }

    }

    static class LootsBlockImpl extends Minecraft1193PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryButton() {
            return get("blocks/cherry_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryDoor() {
            return get("blocks/cherry_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryFence() {
            return get("blocks/cherry_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryFenceGate() {
            return get("blocks/cherry_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryHangingSign() {
            return get("blocks/cherry_hanging_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryLeaves() {
            return get("blocks/cherry_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryLog() {
            return get("blocks/cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryPlanks() {
            return get("blocks/cherry_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryPressurePlate() {
            return get("blocks/cherry_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherrySapling() {
            return get("blocks/cherry_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherrySign() {
            return get("blocks/cherry_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherrySlab() {
            return get("blocks/cherry_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryStairs() {
            return get("blocks/cherry_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryTrapdoor() {
            return get("blocks/cherry_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryWood() {
            return get("blocks/cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> decoratedPot() {
            return get("blocks/decorated_pot");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkPetals() {
            return get("blocks/pink_petals");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedCherrySapling() {
            return get("blocks/potted_cherry_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedTorchflower() {
            return get("blocks/potted_torchflower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedCherryLog() {
            return get("blocks/stripped_cherry_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedCherryWood() {
            return get("blocks/stripped_cherry_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> suspiciousSand() {
            return get("blocks/suspicious_sand");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> torchflower() {
            return get("blocks/torchflower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> torchflowerCrop() {
            return get("blocks/torchflower_crop");
        }

    }

    static class LootsEntityImpl extends Minecraft1193PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sniffer() {
            return get("entities/sniffer");
        }

    }

    static class DecorationsImpl extends Minecraft1190PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> cherryBees005() {
            return get("cherry_bees_005");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> cherryChecked() {
            return get("cherry_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerCherry() {
            return get("flower_cherry");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesCherry() {
            return get("trees_cherry");
        }

    }

    static class CommandsImpl extends Minecraft1193PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> damage() {
            return get("damage");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> ride() {
            return get("ride");
        }

    }

    static class PropertiesBlockImpl extends Minecraft1193PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonFace() {
            return getConstrained("cherry_button/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonFacing() {
            return getConstrained("cherry_button/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonPowered() {
            return getConstrained("cherry_button/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorFacing() {
            return getConstrained("cherry_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorHalf() {
            return getConstrained("cherry_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorHinge() {
            return getConstrained("cherry_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorOpen() {
            return getConstrained("cherry_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorPowered() {
            return getConstrained("cherry_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceEast() {
            return getConstrained("cherry_fence/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceNorth() {
            return getConstrained("cherry_fence/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceSouth() {
            return getConstrained("cherry_fence/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceWaterlogged() {
            return getConstrained("cherry_fence/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceWest() {
            return getConstrained("cherry_fence/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateFacing() {
            return getConstrained("cherry_fence_gate/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateInWall() {
            return getConstrained("cherry_fence_gate/in_wall");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateOpen() {
            return getConstrained("cherry_fence_gate/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGatePowered() {
            return getConstrained("cherry_fence_gate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignAttached() {
            return getConstrained("cherry_hanging_sign/attached");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignRotation() {
            return getConstrained("cherry_hanging_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignWaterlogged() {
            return getConstrained("cherry_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesDistance() {
            return getConstrained("cherry_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesPersistent() {
            return getConstrained("cherry_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesWaterlogged() {
            return getConstrained("cherry_leaves/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLogAxis() {
            return getConstrained("cherry_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryPressurePlatePowered() {
            return getConstrained("cherry_pressure_plate/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySaplingStage() {
            return getConstrained("cherry_sapling/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySignRotation() {
            return getConstrained("cherry_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySignWaterlogged() {
            return getConstrained("cherry_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySlabType() {
            return getConstrained("cherry_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySlabWaterlogged() {
            return getConstrained("cherry_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsFacing() {
            return getConstrained("cherry_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsHalf() {
            return getConstrained("cherry_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsShape() {
            return getConstrained("cherry_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsWaterlogged() {
            return getConstrained("cherry_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorFacing() {
            return getConstrained("cherry_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorHalf() {
            return getConstrained("cherry_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorOpen() {
            return getConstrained("cherry_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorPowered() {
            return getConstrained("cherry_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorWaterlogged() {
            return getConstrained("cherry_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallHangingSignFacing() {
            return getConstrained("cherry_wall_hanging_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallHangingSignWaterlogged() {
            return getConstrained("cherry_wall_hanging_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallSignFacing() {
            return getConstrained("cherry_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallSignWaterlogged() {
            return getConstrained("cherry_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWoodAxis() {
            return getConstrained("cherry_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotFacing() {
            return getConstrained("decorated_pot/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotWaterlogged() {
            return getConstrained("decorated_pot/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFacing() {
            return getConstrained("pink_petals/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFlowerAmount() {
            return getConstrained("pink_petals/flower_amount");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryLogAxis() {
            return getConstrained("stripped_cherry_log/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryWoodAxis() {
            return getConstrained("stripped_cherry_wood/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousSandDusted() {
            return getConstrained("suspicious_sand/dusted");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> torchflowerCropAge() {
            return getConstrained("torchflower_crop/age");
        }

    }

    static class ShadersImpl extends Minecraft1190PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTextBackground() {
            return get("shaders/core/rendertype_text_background");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTextBackgroundSeeThrough() {
            return get("shaders/core/rendertype_text_background_see_through");
        }

    }

    static class ImagesBlockImpl extends Minecraft1193PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> cherryDoorBottom() {
            return get("textures/block/cherry_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> cherryDoorTop() {
            return get("textures/block/cherry_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> cherryLeaves() {
            return get("textures/block/cherry_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> cherryLog() {
            return get("textures/block/cherry_log.png");
        }

        @Override
        public @Nullable Resource<Image> cherryLogTop() {
            return get("textures/block/cherry_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> cherryPlanks() {
            return get("textures/block/cherry_planks.png");
        }

        @Override
        public @Nullable Resource<Image> cherrySapling() {
            return get("textures/block/cherry_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> cherryTrapdoor() {
            return get("textures/block/cherry_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> pinkPetals() {
            return get("textures/block/pink_petals.png");
        }

        @Override
        public @Nullable Resource<Image> pinkPetalsStem() {
            return get("textures/block/pink_petals_stem.png");
        }

        @Override
        public @Nullable Resource<Image> strippedCherryLog() {
            return get("textures/block/stripped_cherry_log.png");
        }

        @Override
        public @Nullable Resource<Image> strippedCherryLogTop() {
            return get("textures/block/stripped_cherry_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> suspiciousSand0() {
            return get("textures/block/suspicious_sand_0.png");
        }

        @Override
        public @Nullable Resource<Image> suspiciousSand1() {
            return get("textures/block/suspicious_sand_1.png");
        }

        @Override
        public @Nullable Resource<Image> suspiciousSand2() {
            return get("textures/block/suspicious_sand_2.png");
        }

        @Override
        public @Nullable Resource<Image> suspiciousSand3() {
            return get("textures/block/suspicious_sand_3.png");
        }

        @Override
        public @Nullable Resource<Image> torchflower() {
            return get("textures/block/torchflower.png");
        }

        @Override
        public @Nullable Resource<Image> torchflowerCropStage0() {
            return get("textures/block/torchflower_crop_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> torchflowerCropStage1() {
            return get("textures/block/torchflower_crop_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> torchflowerCropStage2() {
            return null;
        }

    }

    static class ImagesEntityImpl extends Minecraft1193PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> boatCherry() {
            return get("textures/entity/boat/cherry.png");
        }

        @Override
        public @Nullable Resource<Image> chestBoatCherry() {
            return get("textures/entity/chest_boat/cherry.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotDecoratedPotBase() {
            return get("textures/entity/decorated_pot/decorated_pot_base.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotDecoratedPotSide() {
            return get("textures/entity/decorated_pot/decorated_pot_side.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotPotteryPatternArcher() {
            return get("textures/entity/decorated_pot/archer_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotPotteryPatternArmsUp() {
            return get("textures/entity/decorated_pot/arms_up_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotPotteryPatternPrize() {
            return get("textures/entity/decorated_pot/prize_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotPotteryPatternSkull() {
            return get("textures/entity/decorated_pot/skull_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> signsCherry() {
            return get("textures/entity/signs/cherry.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingCherry() {
            return get("textures/entity/signs/hanging/cherry.png");
        }

        @Override
        public @Nullable Resource<Image> snifferSniffer() {
            return get("textures/entity/sniffer/sniffer.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1193PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> containerLegacySmithing() {
            return get("textures/gui/container/smithing.png");
        }

        @Override
        public @Nullable Resource<Image> footerSeparator() {
            return get("textures/gui/footer_separator.png");
        }

        @Override
        public @Nullable Resource<Image> hangingSignsCherry() {
            return get("textures/gui/hanging_signs/cherry.png");
        }

        @Override
        public @Nullable Resource<Image> headerSeparator() {
            return get("textures/gui/header_separator.png");
        }

        @Override
        public @Nullable Resource<Image> infoIcon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightDirtBackground() {
            return get("textures/gui/menu_background.png");
        }

        @Override
        public @Nullable Resource<Image> slider() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> tabButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unseenNotification() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft1193PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> brush() {
            return get("textures/item/brush.png");
        }

        @Override
        public @Nullable Resource<Image> cherryBoat() {
            return get("textures/item/cherry_boat.png");
        }

        @Override
        public @Nullable Resource<Image> cherryChestBoat() {
            return get("textures/item/cherry_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> cherryDoor() {
            return get("textures/item/cherry_door.png");
        }

        @Override
        public @Nullable Resource<Image> cherryHangingSign() {
            return get("textures/item/cherry_hanging_sign.png");
        }

        @Override
        public @Nullable Resource<Image> cherrySign() {
            return get("textures/item/cherry_sign.png");
        }

        @Override
        public @Nullable Resource<Image> coastArmorTrimSmithingTemplate() {
            return get("textures/item/coast_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> duneArmorTrimSmithingTemplate() {
            return get("textures/item/dune_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotAmethystShard() {
            return get("textures/item/empty_slot_amethyst_shard.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotAxe() {
            return get("textures/item/empty_slot_axe.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotDiamond() {
            return get("textures/item/empty_slot_diamond.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotEmerald() {
            return get("textures/item/empty_slot_emerald.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotHoe() {
            return get("textures/item/empty_slot_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotIngot() {
            return get("textures/item/empty_slot_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotLapisLazuli() {
            return get("textures/item/empty_slot_lapis_lazuli.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotPickaxe() {
            return get("textures/item/empty_slot_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotQuartz() {
            return get("textures/item/empty_slot_quartz.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotRedstoneDust() {
            return get("textures/item/empty_slot_redstone_dust.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotShovel() {
            return get("textures/item/empty_slot_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotSmithingTemplateArmorTrim() {
            return get("textures/item/empty_slot_smithing_template_armor_trim.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotSmithingTemplateNetheriteUpgrade() {
            return get("textures/item/empty_slot_smithing_template_netherite_upgrade.png");
        }

        @Override
        public @Nullable Resource<Image> emptySlotSword() {
            return get("textures/item/empty_slot_sword.png");
        }

        @Override
        public @Nullable Resource<Image> eyeArmorTrimSmithingTemplate() {
            return get("textures/item/eye_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> netheriteUpgradeSmithingTemplate() {
            return get("textures/item/netherite_upgrade_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> pinkPetals() {
            return get("textures/item/pink_petals.png");
        }

        @Override
        public @Nullable Resource<Image> potteryShardArcher() {
            return get("textures/item/archer_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> potteryShardArmsUp() {
            return get("textures/item/arms_up_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> potteryShardPrize() {
            return get("textures/item/prize_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> potteryShardSkull() {
            return get("textures/item/skull_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> ribArmorTrimSmithingTemplate() {
            return get("textures/item/rib_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> sentryArmorTrimSmithingTemplate() {
            return get("textures/item/sentry_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> snoutArmorTrimSmithingTemplate() {
            return get("textures/item/snout_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> spireArmorTrimSmithingTemplate() {
            return get("textures/item/spire_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> tideArmorTrimSmithingTemplate() {
            return get("textures/item/tide_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> torchflowerSeeds() {
            return get("textures/item/torchflower_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> vexArmorTrimSmithingTemplate() {
            return get("textures/item/vex_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> wardArmorTrimSmithingTemplate() {
            return get("textures/item/ward_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> wildArmorTrimSmithingTemplate() {
            return get("textures/item/wild_armor_trim_smithing_template.png");
        }

    }

    static class ImagesMiscImpl extends Minecraft1170PlatformImpl.ImagesMiscImpl implements ImagesMisc {

        public ImagesMiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> enchantedGlintEntity() {
            return get("textures/misc/enchanted_glint_entity.png");
        }

        @Override
        public @Nullable Resource<Image> enchantedGlintItem() {
            return get("textures/misc/enchanted_glint_item.png");
        }

    }

    static class ImagesTrimsImpl implements ImagesTrims {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesTrimsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> colorPalettesAmethyst() {
            return get("textures/trims/color_palettes/amethyst.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesCopper() {
            return get("textures/trims/color_palettes/copper.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesDiamond() {
            return get("textures/trims/color_palettes/diamond.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesDiamondDarker() {
            return get("textures/trims/color_palettes/diamond_darker.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesEmerald() {
            return get("textures/trims/color_palettes/emerald.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesGold() {
            return get("textures/trims/color_palettes/gold.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesGoldDarker() {
            return get("textures/trims/color_palettes/gold_darker.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesIron() {
            return get("textures/trims/color_palettes/iron.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesIronDarker() {
            return get("textures/trims/color_palettes/iron_darker.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesLapis() {
            return get("textures/trims/color_palettes/lapis.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesNetherite() {
            return get("textures/trims/color_palettes/netherite.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesNetheriteDarker() {
            return get("textures/trims/color_palettes/netherite_darker.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesQuartz() {
            return get("textures/trims/color_palettes/quartz.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesRedstone() {
            return get("textures/trims/color_palettes/redstone.png");
        }

        @Override
        public @Nullable Resource<Image> colorPalettesTrimPalette() {
            return get("textures/trims/color_palettes/trim_palette.png");
        }

        @Override
        public @Nullable Resource<Image> itemsBootsTrim() {
            return get("textures/trims/items/boots_trim.png");
        }

        @Override
        public @Nullable Resource<Image> itemsChestplateTrim() {
            return get("textures/trims/items/chestplate_trim.png");
        }

        @Override
        public @Nullable Resource<Image> itemsHelmetTrim() {
            return get("textures/trims/items/helmet_trim.png");
        }

        @Override
        public @Nullable Resource<Image> itemsLeggingsTrim() {
            return get("textures/trims/items/leggings_trim.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorCoast() {
            return get("textures/trims/models/armor/coast.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorCoastLeggings() {
            return get("textures/trims/models/armor/coast_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorDune() {
            return get("textures/trims/models/armor/dune.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorDuneLeggings() {
            return get("textures/trims/models/armor/dune_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorEye() {
            return get("textures/trims/models/armor/eye.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorEyeLeggings() {
            return get("textures/trims/models/armor/eye_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorRib() {
            return get("textures/trims/models/armor/rib.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorRibLeggings() {
            return get("textures/trims/models/armor/rib_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorSentry() {
            return get("textures/trims/models/armor/sentry.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorSentryLeggings() {
            return get("textures/trims/models/armor/sentry_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorSnout() {
            return get("textures/trims/models/armor/snout.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorSnoutLeggings() {
            return get("textures/trims/models/armor/snout_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorSpire() {
            return get("textures/trims/models/armor/spire.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorSpireLeggings() {
            return get("textures/trims/models/armor/spire_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorTide() {
            return get("textures/trims/models/armor/tide.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorTideLeggings() {
            return get("textures/trims/models/armor/tide_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorVex() {
            return get("textures/trims/models/armor/vex.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorVexLeggings() {
            return get("textures/trims/models/armor/vex_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorWard() {
            return get("textures/trims/models/armor/ward.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorWardLeggings() {
            return get("textures/trims/models/armor/ward_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorWild() {
            return get("textures/trims/models/armor/wild.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorWildLeggings() {
            return get("textures/trims/models/armor/wild_leggings.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ModelsBlockImpl extends Minecraft1193PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> cherryButton() {
            return get("models/block/cherry_button.json");
        }

        @Override
        public @Nullable Resource<Model> cherryButtonInventory() {
            return get("models/block/cherry_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> cherryButtonPressed() {
            return get("models/block/cherry_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> cherryDoorBottomLeft() {
            return get("models/block/cherry_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> cherryDoorBottomLeftOpen() {
            return get("models/block/cherry_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> cherryDoorBottomRight() {
            return get("models/block/cherry_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> cherryDoorBottomRightOpen() {
            return get("models/block/cherry_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> cherryDoorTopLeft() {
            return get("models/block/cherry_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> cherryDoorTopLeftOpen() {
            return get("models/block/cherry_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> cherryDoorTopRight() {
            return get("models/block/cherry_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> cherryDoorTopRightOpen() {
            return get("models/block/cherry_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> cherryFenceGate() {
            return get("models/block/cherry_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> cherryFenceGateOpen() {
            return get("models/block/cherry_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> cherryFenceGateWall() {
            return get("models/block/cherry_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> cherryFenceGateWallOpen() {
            return get("models/block/cherry_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> cherryFenceInventory() {
            return get("models/block/cherry_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> cherryFencePost() {
            return get("models/block/cherry_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> cherryFenceSide() {
            return get("models/block/cherry_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> cherryHangingSign() {
            return get("models/block/cherry_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> cherryLeaves() {
            return get("models/block/cherry_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> cherryLog() {
            return get("models/block/cherry_log.json");
        }

        @Override
        public @Nullable Resource<Model> cherryLogX() {
            return get("models/block/cherry_log_x.json");
        }

        @Override
        public @Nullable Resource<Model> cherryLogY() {
            return get("models/block/cherry_log_y.json");
        }

        @Override
        public @Nullable Resource<Model> cherryLogZ() {
            return get("models/block/cherry_log_z.json");
        }

        @Override
        public @Nullable Resource<Model> cherryPlanks() {
            return get("models/block/cherry_planks.json");
        }

        @Override
        public @Nullable Resource<Model> cherryPressurePlate() {
            return get("models/block/cherry_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> cherryPressurePlateDown() {
            return get("models/block/cherry_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> cherrySapling() {
            return get("models/block/cherry_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> cherrySign() {
            return get("models/block/cherry_sign.json");
        }

        @Override
        public @Nullable Resource<Model> cherrySlab() {
            return get("models/block/cherry_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cherrySlabTop() {
            return get("models/block/cherry_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> cherryStairs() {
            return get("models/block/cherry_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> cherryStairsInner() {
            return get("models/block/cherry_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> cherryStairsOuter() {
            return get("models/block/cherry_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> cherryTrapdoorBottom() {
            return get("models/block/cherry_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> cherryTrapdoorOpen() {
            return get("models/block/cherry_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> cherryTrapdoorTop() {
            return get("models/block/cherry_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> cherryWood() {
            return get("models/block/cherry_wood.json");
        }

        @Override
        public @Nullable Resource<Model> decoratedPot() {
            return get("models/block/decorated_pot.json");
        }

        @Override
        public @Nullable Resource<Model> flowerbed1() {
            return get("models/block/flowerbed_1.json");
        }

        @Override
        public @Nullable Resource<Model> flowerbed2() {
            return get("models/block/flowerbed_2.json");
        }

        @Override
        public @Nullable Resource<Model> flowerbed3() {
            return get("models/block/flowerbed_3.json");
        }

        @Override
        public @Nullable Resource<Model> flowerbed4() {
            return get("models/block/flowerbed_4.json");
        }

        @Override
        public @Nullable Resource<Model> pinkPetals1() {
            return get("models/block/pink_petals_1.json");
        }

        @Override
        public @Nullable Resource<Model> pinkPetals2() {
            return get("models/block/pink_petals_2.json");
        }

        @Override
        public @Nullable Resource<Model> pinkPetals3() {
            return get("models/block/pink_petals_3.json");
        }

        @Override
        public @Nullable Resource<Model> pinkPetals4() {
            return get("models/block/pink_petals_4.json");
        }

        @Override
        public @Nullable Resource<Model> pottedCherrySapling() {
            return get("models/block/potted_cherry_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> pottedTorchflower() {
            return get("models/block/potted_torchflower.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCherryLog() {
            return get("models/block/stripped_cherry_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCherryLogX() {
            return get("models/block/stripped_cherry_log_x.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCherryLogY() {
            return get("models/block/stripped_cherry_log_y.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCherryLogZ() {
            return get("models/block/stripped_cherry_log_z.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCherryWood() {
            return get("models/block/stripped_cherry_wood.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousSand0() {
            return get("models/block/suspicious_sand_0.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousSand1() {
            return get("models/block/suspicious_sand_1.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousSand2() {
            return get("models/block/suspicious_sand_2.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousSand3() {
            return get("models/block/suspicious_sand_3.json");
        }

        @Override
        public @Nullable Resource<Model> torchflower() {
            return get("models/block/torchflower.json");
        }

        @Override
        public @Nullable Resource<Model> torchflowerCropStage0() {
            return get("models/block/torchflower_crop_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> torchflowerCropStage1() {
            return get("models/block/torchflower_crop_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> torchflowerCropStage2() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft1193PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> brush() {
            return get("models/item/brush.json");
        }

        @Override
        public @Nullable Resource<Model> brushBrushing0() {
            return get("models/item/brush_brushing_0.json");
        }

        @Override
        public @Nullable Resource<Model> brushBrushing1() {
            return get("models/item/brush_brushing_1.json");
        }

        @Override
        public @Nullable Resource<Model> brushBrushing2() {
            return get("models/item/brush_brushing_2.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsAmethystTrim() {
            return get("models/item/chainmail_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsCopperTrim() {
            return get("models/item/chainmail_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsDiamondTrim() {
            return get("models/item/chainmail_boots_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsEmeraldTrim() {
            return get("models/item/chainmail_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsGoldTrim() {
            return get("models/item/chainmail_boots_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsIronTrim() {
            return get("models/item/chainmail_boots_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsLapisTrim() {
            return get("models/item/chainmail_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsNetheriteTrim() {
            return get("models/item/chainmail_boots_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsQuartzTrim() {
            return get("models/item/chainmail_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsRedstoneTrim() {
            return get("models/item/chainmail_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateAmethystTrim() {
            return get("models/item/chainmail_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateCopperTrim() {
            return get("models/item/chainmail_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateDiamondTrim() {
            return get("models/item/chainmail_chestplate_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateEmeraldTrim() {
            return get("models/item/chainmail_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateGoldTrim() {
            return get("models/item/chainmail_chestplate_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateIronTrim() {
            return get("models/item/chainmail_chestplate_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateLapisTrim() {
            return get("models/item/chainmail_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateNetheriteTrim() {
            return get("models/item/chainmail_chestplate_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateQuartzTrim() {
            return get("models/item/chainmail_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateRedstoneTrim() {
            return get("models/item/chainmail_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetAmethystTrim() {
            return get("models/item/chainmail_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetCopperTrim() {
            return get("models/item/chainmail_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetDiamondTrim() {
            return get("models/item/chainmail_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetEmeraldTrim() {
            return get("models/item/chainmail_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetGoldTrim() {
            return get("models/item/chainmail_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetIronTrim() {
            return get("models/item/chainmail_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetLapisTrim() {
            return get("models/item/chainmail_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetNetheriteTrim() {
            return get("models/item/chainmail_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetQuartzTrim() {
            return get("models/item/chainmail_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetRedstoneTrim() {
            return get("models/item/chainmail_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsAmethystTrim() {
            return get("models/item/chainmail_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsCopperTrim() {
            return get("models/item/chainmail_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsDiamondTrim() {
            return get("models/item/chainmail_leggings_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsEmeraldTrim() {
            return get("models/item/chainmail_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsGoldTrim() {
            return get("models/item/chainmail_leggings_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsIronTrim() {
            return get("models/item/chainmail_leggings_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsLapisTrim() {
            return get("models/item/chainmail_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsNetheriteTrim() {
            return get("models/item/chainmail_leggings_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsQuartzTrim() {
            return get("models/item/chainmail_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsRedstoneTrim() {
            return get("models/item/chainmail_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> cherryBoat() {
            return get("models/item/cherry_boat.json");
        }

        @Override
        public @Nullable Resource<Model> cherryButton() {
            return get("models/item/cherry_button.json");
        }

        @Override
        public @Nullable Resource<Model> cherryChestBoat() {
            return get("models/item/cherry_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> cherryDoor() {
            return get("models/item/cherry_door.json");
        }

        @Override
        public @Nullable Resource<Model> cherryFence() {
            return get("models/item/cherry_fence.json");
        }

        @Override
        public @Nullable Resource<Model> cherryFenceGate() {
            return get("models/item/cherry_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> cherryHangingSign() {
            return get("models/item/cherry_hanging_sign.json");
        }

        @Override
        public @Nullable Resource<Model> cherryLeaves() {
            return get("models/item/cherry_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> cherryLog() {
            return get("models/item/cherry_log.json");
        }

        @Override
        public @Nullable Resource<Model> cherryPlanks() {
            return get("models/item/cherry_planks.json");
        }

        @Override
        public @Nullable Resource<Model> cherryPressurePlate() {
            return get("models/item/cherry_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> cherrySapling() {
            return get("models/item/cherry_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> cherrySign() {
            return get("models/item/cherry_sign.json");
        }

        @Override
        public @Nullable Resource<Model> cherrySlab() {
            return get("models/item/cherry_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cherryStairs() {
            return get("models/item/cherry_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> cherryTrapdoor() {
            return get("models/item/cherry_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> cherryWood() {
            return get("models/item/cherry_wood.json");
        }

        @Override
        public @Nullable Resource<Model> coastArmorTrimSmithingTemplate() {
            return get("models/item/coast_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> decoratedPot() {
            return get("models/item/decorated_pot.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBootsAmethystTrim() {
            return get("models/item/diamond_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBootsCopperTrim() {
            return get("models/item/diamond_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBootsDiamondDarkerTrim() {
            return get("models/item/diamond_boots_diamond_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBootsEmeraldTrim() {
            return get("models/item/diamond_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBootsGoldTrim() {
            return get("models/item/diamond_boots_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBootsIronTrim() {
            return get("models/item/diamond_boots_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBootsLapisTrim() {
            return get("models/item/diamond_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBootsNetheriteTrim() {
            return get("models/item/diamond_boots_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBootsQuartzTrim() {
            return get("models/item/diamond_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBootsRedstoneTrim() {
            return get("models/item/diamond_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateAmethystTrim() {
            return get("models/item/diamond_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateCopperTrim() {
            return get("models/item/diamond_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateDiamondDarkerTrim() {
            return get("models/item/diamond_chestplate_diamond_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateEmeraldTrim() {
            return get("models/item/diamond_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateGoldTrim() {
            return get("models/item/diamond_chestplate_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateIronTrim() {
            return get("models/item/diamond_chestplate_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateLapisTrim() {
            return get("models/item/diamond_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateNetheriteTrim() {
            return get("models/item/diamond_chestplate_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateQuartzTrim() {
            return get("models/item/diamond_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateRedstoneTrim() {
            return get("models/item/diamond_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetAmethystTrim() {
            return get("models/item/diamond_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetCopperTrim() {
            return get("models/item/diamond_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetDiamondDarkerTrim() {
            return get("models/item/diamond_helmet_diamond_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetEmeraldTrim() {
            return get("models/item/diamond_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetGoldTrim() {
            return get("models/item/diamond_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetIronTrim() {
            return get("models/item/diamond_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetLapisTrim() {
            return get("models/item/diamond_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetNetheriteTrim() {
            return get("models/item/diamond_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetQuartzTrim() {
            return get("models/item/diamond_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetRedstoneTrim() {
            return get("models/item/diamond_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsAmethystTrim() {
            return get("models/item/diamond_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsCopperTrim() {
            return get("models/item/diamond_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsDiamondDarkerTrim() {
            return get("models/item/diamond_leggings_diamond_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsEmeraldTrim() {
            return get("models/item/diamond_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsGoldTrim() {
            return get("models/item/diamond_leggings_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsIronTrim() {
            return get("models/item/diamond_leggings_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsLapisTrim() {
            return get("models/item/diamond_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsNetheriteTrim() {
            return get("models/item/diamond_leggings_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsQuartzTrim() {
            return get("models/item/diamond_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsRedstoneTrim() {
            return get("models/item/diamond_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> duneArmorTrimSmithingTemplate() {
            return get("models/item/dune_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> eyeArmorTrimSmithingTemplate() {
            return get("models/item/eye_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBootsAmethystTrim() {
            return get("models/item/golden_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBootsCopperTrim() {
            return get("models/item/golden_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBootsDiamondTrim() {
            return get("models/item/golden_boots_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBootsEmeraldTrim() {
            return get("models/item/golden_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBootsGoldDarkerTrim() {
            return get("models/item/golden_boots_gold_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBootsIronTrim() {
            return get("models/item/golden_boots_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBootsLapisTrim() {
            return get("models/item/golden_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBootsNetheriteTrim() {
            return get("models/item/golden_boots_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBootsQuartzTrim() {
            return get("models/item/golden_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBootsRedstoneTrim() {
            return get("models/item/golden_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateAmethystTrim() {
            return get("models/item/golden_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateCopperTrim() {
            return get("models/item/golden_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateDiamondTrim() {
            return get("models/item/golden_chestplate_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateEmeraldTrim() {
            return get("models/item/golden_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateGoldDarkerTrim() {
            return get("models/item/golden_chestplate_gold_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateIronTrim() {
            return get("models/item/golden_chestplate_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateLapisTrim() {
            return get("models/item/golden_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateNetheriteTrim() {
            return get("models/item/golden_chestplate_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateQuartzTrim() {
            return get("models/item/golden_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateRedstoneTrim() {
            return get("models/item/golden_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetAmethystTrim() {
            return get("models/item/golden_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetCopperTrim() {
            return get("models/item/golden_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetDiamondTrim() {
            return get("models/item/golden_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetEmeraldTrim() {
            return get("models/item/golden_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetGoldDarkerTrim() {
            return get("models/item/golden_helmet_gold_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetIronTrim() {
            return get("models/item/golden_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetLapisTrim() {
            return get("models/item/golden_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetNetheriteTrim() {
            return get("models/item/golden_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetQuartzTrim() {
            return get("models/item/golden_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetRedstoneTrim() {
            return get("models/item/golden_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsAmethystTrim() {
            return get("models/item/golden_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsCopperTrim() {
            return get("models/item/golden_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsDiamondTrim() {
            return get("models/item/golden_leggings_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsEmeraldTrim() {
            return get("models/item/golden_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsGoldDarkerTrim() {
            return get("models/item/golden_leggings_gold_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsIronTrim() {
            return get("models/item/golden_leggings_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsLapisTrim() {
            return get("models/item/golden_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsNetheriteTrim() {
            return get("models/item/golden_leggings_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsQuartzTrim() {
            return get("models/item/golden_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsRedstoneTrim() {
            return get("models/item/golden_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironBootsAmethystTrim() {
            return get("models/item/iron_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironBootsCopperTrim() {
            return get("models/item/iron_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironBootsDiamondTrim() {
            return get("models/item/iron_boots_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironBootsEmeraldTrim() {
            return get("models/item/iron_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironBootsGoldTrim() {
            return get("models/item/iron_boots_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironBootsIronDarkerTrim() {
            return get("models/item/iron_boots_iron_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironBootsLapisTrim() {
            return get("models/item/iron_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironBootsNetheriteTrim() {
            return get("models/item/iron_boots_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironBootsQuartzTrim() {
            return get("models/item/iron_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironBootsRedstoneTrim() {
            return get("models/item/iron_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplateAmethystTrim() {
            return get("models/item/iron_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplateCopperTrim() {
            return get("models/item/iron_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplateDiamondTrim() {
            return get("models/item/iron_chestplate_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplateEmeraldTrim() {
            return get("models/item/iron_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplateGoldTrim() {
            return get("models/item/iron_chestplate_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplateIronDarkerTrim() {
            return get("models/item/iron_chestplate_iron_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplateLapisTrim() {
            return get("models/item/iron_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplateNetheriteTrim() {
            return get("models/item/iron_chestplate_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplateQuartzTrim() {
            return get("models/item/iron_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplateRedstoneTrim() {
            return get("models/item/iron_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmetAmethystTrim() {
            return get("models/item/iron_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmetCopperTrim() {
            return get("models/item/iron_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmetDiamondTrim() {
            return get("models/item/iron_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmetEmeraldTrim() {
            return get("models/item/iron_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmetGoldTrim() {
            return get("models/item/iron_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmetIronDarkerTrim() {
            return get("models/item/iron_helmet_iron_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmetLapisTrim() {
            return get("models/item/iron_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmetNetheriteTrim() {
            return get("models/item/iron_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmetQuartzTrim() {
            return get("models/item/iron_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmetRedstoneTrim() {
            return get("models/item/iron_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsAmethystTrim() {
            return get("models/item/iron_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsCopperTrim() {
            return get("models/item/iron_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsDiamondTrim() {
            return get("models/item/iron_leggings_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsEmeraldTrim() {
            return get("models/item/iron_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsGoldTrim() {
            return get("models/item/iron_leggings_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsIronDarkerTrim() {
            return get("models/item/iron_leggings_iron_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsLapisTrim() {
            return get("models/item/iron_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsNetheriteTrim() {
            return get("models/item/iron_leggings_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsQuartzTrim() {
            return get("models/item/iron_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsRedstoneTrim() {
            return get("models/item/iron_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBootsAmethystTrim() {
            return get("models/item/leather_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBootsCopperTrim() {
            return get("models/item/leather_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBootsDiamondTrim() {
            return get("models/item/leather_boots_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBootsEmeraldTrim() {
            return get("models/item/leather_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBootsGoldTrim() {
            return get("models/item/leather_boots_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBootsIronTrim() {
            return get("models/item/leather_boots_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBootsLapisTrim() {
            return get("models/item/leather_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBootsNetheriteTrim() {
            return get("models/item/leather_boots_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBootsQuartzTrim() {
            return get("models/item/leather_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBootsRedstoneTrim() {
            return get("models/item/leather_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateAmethystTrim() {
            return get("models/item/leather_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateCopperTrim() {
            return get("models/item/leather_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateDiamondTrim() {
            return get("models/item/leather_chestplate_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateEmeraldTrim() {
            return get("models/item/leather_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateGoldTrim() {
            return get("models/item/leather_chestplate_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateIronTrim() {
            return get("models/item/leather_chestplate_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateLapisTrim() {
            return get("models/item/leather_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateNetheriteTrim() {
            return get("models/item/leather_chestplate_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateQuartzTrim() {
            return get("models/item/leather_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateRedstoneTrim() {
            return get("models/item/leather_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetAmethystTrim() {
            return get("models/item/leather_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetCopperTrim() {
            return get("models/item/leather_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetDiamondTrim() {
            return get("models/item/leather_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetEmeraldTrim() {
            return get("models/item/leather_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetGoldTrim() {
            return get("models/item/leather_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetIronTrim() {
            return get("models/item/leather_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetLapisTrim() {
            return get("models/item/leather_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetNetheriteTrim() {
            return get("models/item/leather_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetQuartzTrim() {
            return get("models/item/leather_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetRedstoneTrim() {
            return get("models/item/leather_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsAmethystTrim() {
            return get("models/item/leather_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsCopperTrim() {
            return get("models/item/leather_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsDiamondTrim() {
            return get("models/item/leather_leggings_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsEmeraldTrim() {
            return get("models/item/leather_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsGoldTrim() {
            return get("models/item/leather_leggings_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsIronTrim() {
            return get("models/item/leather_leggings_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsLapisTrim() {
            return get("models/item/leather_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsNetheriteTrim() {
            return get("models/item/leather_leggings_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsQuartzTrim() {
            return get("models/item/leather_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsRedstoneTrim() {
            return get("models/item/leather_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsAmethystTrim() {
            return get("models/item/netherite_boots_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsCopperTrim() {
            return get("models/item/netherite_boots_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsDiamondTrim() {
            return get("models/item/netherite_boots_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsEmeraldTrim() {
            return get("models/item/netherite_boots_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsGoldTrim() {
            return get("models/item/netherite_boots_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsIronTrim() {
            return get("models/item/netherite_boots_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsLapisTrim() {
            return get("models/item/netherite_boots_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsNetheriteDarkerTrim() {
            return get("models/item/netherite_boots_netherite_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsQuartzTrim() {
            return get("models/item/netherite_boots_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsRedstoneTrim() {
            return get("models/item/netherite_boots_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateAmethystTrim() {
            return get("models/item/netherite_chestplate_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateCopperTrim() {
            return get("models/item/netherite_chestplate_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateDiamondTrim() {
            return get("models/item/netherite_chestplate_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateEmeraldTrim() {
            return get("models/item/netherite_chestplate_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateGoldTrim() {
            return get("models/item/netherite_chestplate_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateIronTrim() {
            return get("models/item/netherite_chestplate_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateLapisTrim() {
            return get("models/item/netherite_chestplate_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateNetheriteDarkerTrim() {
            return get("models/item/netherite_chestplate_netherite_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateQuartzTrim() {
            return get("models/item/netherite_chestplate_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateRedstoneTrim() {
            return get("models/item/netherite_chestplate_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetAmethystTrim() {
            return get("models/item/netherite_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetCopperTrim() {
            return get("models/item/netherite_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetDiamondTrim() {
            return get("models/item/netherite_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetEmeraldTrim() {
            return get("models/item/netherite_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetGoldTrim() {
            return get("models/item/netherite_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetIronTrim() {
            return get("models/item/netherite_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetLapisTrim() {
            return get("models/item/netherite_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetNetheriteDarkerTrim() {
            return get("models/item/netherite_helmet_netherite_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetQuartzTrim() {
            return get("models/item/netherite_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetRedstoneTrim() {
            return get("models/item/netherite_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsAmethystTrim() {
            return get("models/item/netherite_leggings_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsCopperTrim() {
            return get("models/item/netherite_leggings_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsDiamondTrim() {
            return get("models/item/netherite_leggings_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsEmeraldTrim() {
            return get("models/item/netherite_leggings_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsGoldTrim() {
            return get("models/item/netherite_leggings_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsIronTrim() {
            return get("models/item/netherite_leggings_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsLapisTrim() {
            return get("models/item/netherite_leggings_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsNetheriteDarkerTrim() {
            return get("models/item/netherite_leggings_netherite_darker_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsQuartzTrim() {
            return get("models/item/netherite_leggings_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsRedstoneTrim() {
            return get("models/item/netherite_leggings_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> netheriteUpgradeSmithingTemplate() {
            return get("models/item/netherite_upgrade_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> pinkPetals() {
            return get("models/item/pink_petals.json");
        }

        @Override
        public @Nullable Resource<Model> potteryShardArcher() {
            return get("models/item/archer_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> potteryShardArmsUp() {
            return get("models/item/arms_up_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> potteryShardPrize() {
            return get("models/item/prize_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> potteryShardSkull() {
            return get("models/item/skull_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> ribArmorTrimSmithingTemplate() {
            return get("models/item/rib_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> sentryArmorTrimSmithingTemplate() {
            return get("models/item/sentry_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> snifferSpawnEgg() {
            return get("models/item/sniffer_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> snoutArmorTrimSmithingTemplate() {
            return get("models/item/snout_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> spireArmorTrimSmithingTemplate() {
            return get("models/item/spire_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCherryLog() {
            return get("models/item/stripped_cherry_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedCherryWood() {
            return get("models/item/stripped_cherry_wood.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousSand() {
            return get("models/item/suspicious_sand.json");
        }

        @Override
        public @Nullable Resource<Model> tideArmorTrimSmithingTemplate() {
            return get("models/item/tide_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> torchflower() {
            return get("models/item/torchflower.json");
        }

        @Override
        public @Nullable Resource<Model> torchflowerSeeds() {
            return get("models/item/torchflower_seeds.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetAmethystTrim() {
            return get("models/item/turtle_helmet_amethyst_trim.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetCopperTrim() {
            return get("models/item/turtle_helmet_copper_trim.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetDiamondTrim() {
            return get("models/item/turtle_helmet_diamond_trim.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetEmeraldTrim() {
            return get("models/item/turtle_helmet_emerald_trim.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetGoldTrim() {
            return get("models/item/turtle_helmet_gold_trim.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetIronTrim() {
            return get("models/item/turtle_helmet_iron_trim.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetLapisTrim() {
            return get("models/item/turtle_helmet_lapis_trim.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetNetheriteTrim() {
            return get("models/item/turtle_helmet_netherite_trim.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetQuartzTrim() {
            return get("models/item/turtle_helmet_quartz_trim.json");
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetRedstoneTrim() {
            return get("models/item/turtle_helmet_redstone_trim.json");
        }

        @Override
        public @Nullable Resource<Model> vexArmorTrimSmithingTemplate() {
            return get("models/item/vex_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> wardArmorTrimSmithingTemplate() {
            return get("models/item/ward_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> wildArmorTrimSmithingTemplate() {
            return get("models/item/wild_armor_trim_smithing_template.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1193PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag smeltsToGlass() {
            return Feature.Tag.of("minecraft", "smelts_to_glass");
        }

    }

    static class ItemTagsImpl extends Minecraft1193PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag axes() {
            return Feature.Tag.of("minecraft", "axes");
        }

        @Override
        public @NotNull Feature.Tag hoes() {
            return Feature.Tag.of("minecraft", "hoes");
        }

        @Override
        public @NotNull Feature.Tag pickaxes() {
            return Feature.Tag.of("minecraft", "pickaxes");
        }

        @Override
        public @NotNull Feature.Tag shovels() {
            return Feature.Tag.of("minecraft", "shovels");
        }

        @Override
        public @NotNull Feature.Tag smeltsToGlass() {
            return Feature.Tag.of("minecraft", "smelts_to_glass");
        }

        @Override
        public @NotNull Feature.Tag swords() {
            return Feature.Tag.of("minecraft", "swords");
        }

        @Override
        public @NotNull Feature.Tag tools() {
            return Feature.Tag.of("minecraft", "tools");
        }

    }

    static class EntityTagsImpl extends Minecraft1190PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag dismountsUnderwater() {
            return Feature.Tag.of("minecraft", "dismounts_underwater");
        }

        @Override
        public @NotNull Feature.Tag fallDamageImmune() {
            return Feature.Tag.of("minecraft", "fall_damage_immune");
        }

    }

    static class BiomeTagsImpl extends Minecraft1190PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag increasedFireBurnout() {
            return Feature.Tag.of("minecraft", "increased_fire_burnout");
        }

        @Override
        public @NotNull Feature.Tag snowGolemMelts() {
            return Feature.Tag.of("minecraft", "snow_golem_melts");
        }

        @Override
        public @NotNull Feature.Tag spawnsGoldRabbits() {
            return Feature.Tag.of("minecraft", "spawns_gold_rabbits");
        }

        @Override
        public @NotNull Feature.Tag spawnsSnowFoxes() {
            return Feature.Tag.of("minecraft", "spawns_snow_foxes");
        }

        @Override
        public @NotNull Feature.Tag spawnsWhiteRabbits() {
            return Feature.Tag.of("minecraft", "spawns_white_rabbits");
        }

    }

}
