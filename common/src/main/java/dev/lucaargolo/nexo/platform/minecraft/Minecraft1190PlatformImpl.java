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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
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
    private @Nullable Tags tags;
    private @Nullable Minecraft1180Platform.Keys keys;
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
        result.put(Feature.Type.BLOCK, buildMap(933, Minecraft1190PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1152, Minecraft1190PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(118, Minecraft1190PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1321, Minecraft1190PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(93, Minecraft1190PlatformImpl::applyParticlesMap));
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
        Minecraft1182PlatformImpl.applyCommandsMap(map);
        removeAll(map, "locatebiome", "placefeature");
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

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1140Platform.SoundsEvent event;
        private @Nullable SoundsItem item;
        private @Nullable SoundsMusic music;
        private @Nullable SoundsMusicDisc musicDisc;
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
        public @NotNull SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new SoundsMusicDiscImpl(this.nexo);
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
        private @Nullable LootsChest chest;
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
        public @NotNull LootsChest chest() {
            if (this.chest == null) {
                this.chest = new LootsChestImpl(this.nexo);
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
        private @Nullable Minecraft1170Platform.ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1150Platform.ImagesMap map;
        private @Nullable Minecraft1170Platform.ImagesMisc misc;
        private @Nullable ImagesMobEffect mobEffect;
        private @Nullable Minecraft1170Platform.ImagesModels models;
        private @Nullable ImagesPainting painting;
        private @Nullable ImagesParticle particle;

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
        public @NotNull Minecraft1170Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft1170PlatformImpl.ImagesGuiImpl(this.nexo);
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
        public @NotNull ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new ImagesMobEffectImpl(this.nexo);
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
        public @NotNull ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new ImagesParticleImpl(this.nexo);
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
        private @Nullable EntityTags entity;
        private @Nullable Minecraft1160Platform.RecipeTags recipe;
        private @Nullable BiomeTags biome;
        private @Nullable StructureTags structure;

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
        public @NotNull StructureTags structure() {
            if (this.structure == null) {
                this.structure = new StructureTagsImpl();
            }
            return this.structure;
        }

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

    static class SoundsBlockImpl extends Minecraft1180PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> froglightBreak() {
            return get("block.froglight.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> froglightFall() {
            return get("block.froglight.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> froglightHit() {
            return get("block.froglight.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> froglightPlace() {
            return get("block.froglight.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> froglightStep() {
            return get("block.froglight.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogspawnBreak() {
            return get("block.frogspawn.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogspawnFall() {
            return get("block.frogspawn.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogspawnHatch() {
            return get("block.frogspawn.hatch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogspawnHit() {
            return get("block.frogspawn.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogspawnPlace() {
            return get("block.frogspawn.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogspawnStep() {
            return get("block.frogspawn.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mangroveRootsBreak() {
            return get("block.mangrove_roots.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mangroveRootsFall() {
            return get("block.mangrove_roots.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mangroveRootsHit() {
            return get("block.mangrove_roots.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mangroveRootsPlace() {
            return get("block.mangrove_roots.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mangroveRootsStep() {
            return get("block.mangrove_roots.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mudBreak() {
            return get("block.mud.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mudFall() {
            return get("block.mud.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mudHit() {
            return get("block.mud.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mudPlace() {
            return get("block.mud.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mudStep() {
            return get("block.mud.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mudBricksBreak() {
            return get("block.mud_bricks.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mudBricksFall() {
            return get("block.mud_bricks.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mudBricksHit() {
            return get("block.mud_bricks.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mudBricksPlace() {
            return get("block.mud_bricks.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mudBricksStep() {
            return get("block.mud_bricks.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muddyMangroveRootsBreak() {
            return get("block.muddy_mangrove_roots.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muddyMangroveRootsFall() {
            return get("block.muddy_mangrove_roots.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muddyMangroveRootsHit() {
            return get("block.muddy_mangrove_roots.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muddyMangroveRootsPlace() {
            return get("block.muddy_mangrove_roots.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muddyMangroveRootsStep() {
            return get("block.muddy_mangrove_roots.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> packedMudBreak() {
            return get("block.packed_mud.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> packedMudFall() {
            return get("block.packed_mud.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> packedMudHit() {
            return get("block.packed_mud.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> packedMudPlace() {
            return get("block.packed_mud.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> packedMudStep() {
            return get("block.packed_mud.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkBreak() {
            return get("block.sculk.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkCharge() {
            return get("block.sculk.charge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkFall() {
            return get("block.sculk.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkHit() {
            return get("block.sculk.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkPlace() {
            return get("block.sculk.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkSpread() {
            return get("block.sculk.spread");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkStep() {
            return get("block.sculk.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkCatalystBloom() {
            return get("block.sculk_catalyst.bloom");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkCatalystBreak() {
            return get("block.sculk_catalyst.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkCatalystFall() {
            return get("block.sculk_catalyst.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkCatalystHit() {
            return get("block.sculk_catalyst.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkCatalystPlace() {
            return get("block.sculk_catalyst.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkCatalystStep() {
            return get("block.sculk_catalyst.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkShriekerBreak() {
            return get("block.sculk_shrieker.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkShriekerFall() {
            return get("block.sculk_shrieker.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkShriekerHit() {
            return get("block.sculk_shrieker.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkShriekerPlace() {
            return get("block.sculk_shrieker.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkShriekerShriek() {
            return get("block.sculk_shrieker.shriek");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkShriekerStep() {
            return get("block.sculk_shrieker.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkVeinBreak() {
            return get("block.sculk_vein.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkVeinFall() {
            return get("block.sculk_vein.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkVeinHit() {
            return get("block.sculk_vein.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkVeinPlace() {
            return get("block.sculk_vein.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkVeinStep() {
            return get("block.sculk_vein.step");
        }

    }

    static class SoundsEntityImpl extends Minecraft1170PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> allayAmbientWithItem() {
            return get("entity.allay.ambient_with_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> allayAmbientWithoutItem() {
            return get("entity.allay.ambient_without_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> allayDeath() {
            return get("entity.allay.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> allayHurt() {
            return get("entity.allay.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> allayItemGiven() {
            return get("entity.allay.item_given");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> allayItemTaken() {
            return get("entity.allay.item_taken");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> allayItemThrown() {
            return get("entity.allay.item_thrown");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogAmbient() {
            return get("entity.frog.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogDeath() {
            return get("entity.frog.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogEat() {
            return get("entity.frog.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogHurt() {
            return get("entity.frog.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogLaySpawn() {
            return get("entity.frog.lay_spawn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogLongJump() {
            return get("entity.frog.long_jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogStep() {
            return get("entity.frog.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frogTongue() {
            return get("entity.frog.tongue");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHornBreak() {
            return get("entity.goat.horn_break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatScreamingHornBreak() {
            return get("entity.goat.screaming.horn_break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateWarden() {
            return get("entity.parrot.imitate.warden");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tadpoleDeath() {
            return get("entity.tadpole.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tadpoleFlop() {
            return get("entity.tadpole.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tadpoleGrowUp() {
            return get("entity.tadpole.grow_up");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tadpoleHurt() {
            return get("entity.tadpole.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenAgitated() {
            return get("entity.warden.agitated");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenAmbient() {
            return get("entity.warden.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenAngry() {
            return get("entity.warden.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenAttackImpact() {
            return get("entity.warden.attack_impact");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenDeath() {
            return get("entity.warden.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenDig() {
            return get("entity.warden.dig");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenEmerge() {
            return get("entity.warden.emerge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenHeartbeat() {
            return get("entity.warden.heartbeat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenHurt() {
            return get("entity.warden.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenListening() {
            return get("entity.warden.listening");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenListeningAngry() {
            return get("entity.warden.listening_angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenNearbyClose() {
            return get("entity.warden.nearby_close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenNearbyCloser() {
            return get("entity.warden.nearby_closer");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenNearbyClosest() {
            return get("entity.warden.nearby_closest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenRoar() {
            return get("entity.warden.roar");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenSniff() {
            return get("entity.warden.sniff");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenSonicBoom() {
            return get("entity.warden.sonic_boom");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenSonicCharge() {
            return get("entity.warden.sonic_charge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenStep() {
            return get("entity.warden.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wardenTendrilClicks() {
            return get("entity.warden.tendril_clicks");
        }

    }

    static class SoundsItemImpl extends Minecraft1180PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketEmptyTadpole() {
            return get("item.bucket.empty_tadpole");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketFillTadpole() {
            return get("item.bucket.fill_tadpole");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHornPlay() {
            return get("item.goat_horn.play");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHornSound0() {
            return get("item.goat_horn.sound.0");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHornSound1() {
            return get("item.goat_horn.sound.1");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHornSound2() {
            return get("item.goat_horn.sound.2");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHornSound3() {
            return get("item.goat_horn.sound.3");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHornSound4() {
            return get("item.goat_horn.sound.4");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHornSound5() {
            return get("item.goat_horn.sound.5");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHornSound6() {
            return get("item.goat_horn.sound.6");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHornSound7() {
            return get("item.goat_horn.sound.7");
        }

    }

    static class SoundsMusicImpl extends Minecraft1180PlatformImpl.SoundsMusicImpl implements SoundsMusic {

        public SoundsMusicImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldDeepDark() {
            return get("music.overworld.deep_dark");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldJungleAndForest() {
            return get("music.overworld.forest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldOldGrowthTaiga() {
            return get("music.overworld.old_growth_taiga");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldSwamp() {
            return get("music.overworld.swamp");
        }

    }

    static class SoundsMusicDiscImpl extends Minecraft1180PlatformImpl.SoundsMusicDiscImpl implements SoundsMusicDisc {

        public SoundsMusicDiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> _5() {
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

    static class LootsBlockImpl extends Minecraft1170PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> frogspawn() {
            return get("blocks/frogspawn");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveButton() {
            return get("blocks/mangrove_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveDoor() {
            return get("blocks/mangrove_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveFence() {
            return get("blocks/mangrove_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveFenceGate() {
            return get("blocks/mangrove_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveLeaves() {
            return get("blocks/mangrove_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveLog() {
            return get("blocks/mangrove_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangrovePlanks() {
            return get("blocks/mangrove_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangrovePressurePlate() {
            return get("blocks/mangrove_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangrovePropagule() {
            return get("blocks/mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveRoots() {
            return get("blocks/mangrove_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveSign() {
            return get("blocks/mangrove_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveSlab() {
            return get("blocks/mangrove_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveStairs() {
            return get("blocks/mangrove_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveTrapdoor() {
            return get("blocks/mangrove_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveWood() {
            return get("blocks/mangrove_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mud() {
            return get("blocks/mud");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mudBrickSlab() {
            return get("blocks/mud_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mudBrickStairs() {
            return get("blocks/mud_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mudBrickWall() {
            return get("blocks/mud_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mudBricks() {
            return get("blocks/mud_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> muddyMangroveRoots() {
            return get("blocks/muddy_mangrove_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ochreFroglight() {
            return get("blocks/ochre_froglight");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> packedMud() {
            return get("blocks/packed_mud");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pearlescentFroglight() {
            return get("blocks/pearlescent_froglight");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedMangrovePropagule() {
            return get("blocks/potted_mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> reinforcedDeepslate() {
            return get("blocks/reinforced_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sculk() {
            return get("blocks/sculk");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sculkCatalyst() {
            return get("blocks/sculk_catalyst");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sculkShrieker() {
            return get("blocks/sculk_shrieker");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sculkVein() {
            return get("blocks/sculk_vein");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedMangroveLog() {
            return get("blocks/stripped_mangrove_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedMangroveWood() {
            return get("blocks/stripped_mangrove_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> verdantFroglight() {
            return get("blocks/verdant_froglight");
        }

    }

    static class LootsChestImpl extends Minecraft1160PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ancientCity() {
            return get("chests/ancient_city");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ancientCityIceBox() {
            return get("chests/ancient_city_ice_box");
        }

    }

    static class LootsEntityImpl extends Minecraft1170PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> allay() {
            return get("entities/allay");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> frog() {
            return get("entities/frog");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tadpole() {
            return get("entities/tadpole");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warden() {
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

    static class PropertiesBlockImpl extends Minecraft1170PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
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

    static class ImagesBlockImpl extends Minecraft1170PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> frogspawn() {
            return get("textures/block/frogspawn.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveDoorBottom() {
            return get("textures/block/mangrove_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveDoorTop() {
            return get("textures/block/mangrove_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveLeaves() {
            return get("textures/block/mangrove_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveLog() {
            return get("textures/block/mangrove_log.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveLogTop() {
            return get("textures/block/mangrove_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> mangrovePlanks() {
            return get("textures/block/mangrove_planks.png");
        }

        @Override
        public @Nullable Resource<Image> mangrovePropagule() {
            return get("textures/block/mangrove_propagule.png");
        }

        @Override
        public @Nullable Resource<Image> mangrovePropaguleHanging() {
            return get("textures/block/mangrove_propagule_hanging.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveRootsSide() {
            return get("textures/block/mangrove_roots_side.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveRootsTop() {
            return get("textures/block/mangrove_roots_top.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveTrapdoor() {
            return get("textures/block/mangrove_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> mud() {
            return get("textures/block/mud.png");
        }

        @Override
        public @Nullable Resource<Image> mudBricks() {
            return get("textures/block/mud_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> muddyMangroveRootsSide() {
            return get("textures/block/muddy_mangrove_roots_side.png");
        }

        @Override
        public @Nullable Resource<Image> muddyMangroveRootsTop() {
            return get("textures/block/muddy_mangrove_roots_top.png");
        }

        @Override
        public @Nullable Resource<Image> ochreFroglightSide() {
            return get("textures/block/ochre_froglight_side.png");
        }

        @Override
        public @Nullable Resource<Image> ochreFroglightTop() {
            return get("textures/block/ochre_froglight_top.png");
        }

        @Override
        public @Nullable Resource<Image> packedMud() {
            return get("textures/block/packed_mud.png");
        }

        @Override
        public @Nullable Resource<Image> pearlescentFroglightSide() {
            return get("textures/block/pearlescent_froglight_side.png");
        }

        @Override
        public @Nullable Resource<Image> pearlescentFroglightTop() {
            return get("textures/block/pearlescent_froglight_top.png");
        }

        @Override
        public @Nullable Resource<Image> reinforcedDeepslateBottom() {
            return get("textures/block/reinforced_deepslate_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> reinforcedDeepslateSide() {
            return get("textures/block/reinforced_deepslate_side.png");
        }

        @Override
        public @Nullable Resource<Image> reinforcedDeepslateTop() {
            return get("textures/block/reinforced_deepslate_top.png");
        }

        @Override
        public @Nullable Resource<Image> sculk() {
            return get("textures/block/sculk.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCatalystBottom() {
            return get("textures/block/sculk_catalyst_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCatalystSide() {
            return get("textures/block/sculk_catalyst_side.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCatalystSideBloom() {
            return get("textures/block/sculk_catalyst_side_bloom.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCatalystTop() {
            return get("textures/block/sculk_catalyst_top.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCatalystTopBloom() {
            return get("textures/block/sculk_catalyst_top_bloom.png");
        }

        @Override
        public @Nullable Resource<Image> sculkShriekerBottom() {
            return get("textures/block/sculk_shrieker_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> sculkShriekerCanSummonInnerTop() {
            return get("textures/block/sculk_shrieker_can_summon_inner_top.png");
        }

        @Override
        public @Nullable Resource<Image> sculkShriekerInnerTop() {
            return get("textures/block/sculk_shrieker_inner_top.png");
        }

        @Override
        public @Nullable Resource<Image> sculkShriekerSide() {
            return get("textures/block/sculk_shrieker_side.png");
        }

        @Override
        public @Nullable Resource<Image> sculkShriekerTop() {
            return get("textures/block/sculk_shrieker_top.png");
        }

        @Override
        public @Nullable Resource<Image> sculkVein() {
            return get("textures/block/sculk_vein.png");
        }

        @Override
        public @Nullable Resource<Image> strippedMangroveLog() {
            return get("textures/block/stripped_mangrove_log.png");
        }

        @Override
        public @Nullable Resource<Image> strippedMangroveLogTop() {
            return get("textures/block/stripped_mangrove_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> verdantFroglightSide() {
            return get("textures/block/verdant_froglight_side.png");
        }

        @Override
        public @Nullable Resource<Image> verdantFroglightTop() {
            return get("textures/block/verdant_froglight_top.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1170PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> allayAllay() {
            return get("textures/entity/allay/allay.png");
        }

        @Override
        public @Nullable Resource<Image> boatMangrove() {
            return get("textures/entity/boat/mangrove.png");
        }

        @Override
        public @Nullable Resource<Image> chestBoatAcacia() {
            return get("textures/entity/chest_boat/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> chestBoatBirch() {
            return get("textures/entity/chest_boat/birch.png");
        }

        @Override
        public @Nullable Resource<Image> chestBoatDarkOak() {
            return get("textures/entity/chest_boat/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> chestBoatJungle() {
            return get("textures/entity/chest_boat/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> chestBoatMangrove() {
            return get("textures/entity/chest_boat/mangrove.png");
        }

        @Override
        public @Nullable Resource<Image> chestBoatOak() {
            return get("textures/entity/chest_boat/oak.png");
        }

        @Override
        public @Nullable Resource<Image> chestBoatSpruce() {
            return get("textures/entity/chest_boat/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> frogColdFrog() {
            return get("textures/entity/frog/cold_frog.png");
        }

        @Override
        public @Nullable Resource<Image> frogTemperateFrog() {
            return get("textures/entity/frog/temperate_frog.png");
        }

        @Override
        public @Nullable Resource<Image> frogWarmFrog() {
            return get("textures/entity/frog/warm_frog.png");
        }

        @Override
        public @Nullable Resource<Image> signsMangrove() {
            return get("textures/entity/signs/mangrove.png");
        }

        @Override
        public @Nullable Resource<Image> tadpoleTadpole() {
            return get("textures/entity/tadpole/tadpole.png");
        }

        @Override
        public @Nullable Resource<Image> wardenWarden() {
            return get("textures/entity/warden/warden.png");
        }

        @Override
        public @Nullable Resource<Image> wardenWardenBioluminescentLayer() {
            return get("textures/entity/warden/warden_bioluminescent_layer.png");
        }

        @Override
        public @Nullable Resource<Image> wardenWardenHeart() {
            return get("textures/entity/warden/warden_heart.png");
        }

        @Override
        public @Nullable Resource<Image> wardenWardenPulsatingSpots1() {
            return get("textures/entity/warden/warden_pulsating_spots_1.png");
        }

        @Override
        public @Nullable Resource<Image> wardenWardenPulsatingSpots2() {
            return get("textures/entity/warden/warden_pulsating_spots_2.png");
        }

    }

    static class ImagesItemImpl extends Minecraft1180PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> acaciaChestBoat() {
            return get("textures/item/acacia_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> birchChestBoat() {
            return get("textures/item/birch_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakChestBoat() {
            return get("textures/item/dark_oak_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> discFragment5() {
            return get("textures/item/disc_fragment_5.png");
        }

        @Override
        public @Nullable Resource<Image> echoShard() {
            return get("textures/item/echo_shard.png");
        }

        @Override
        public @Nullable Resource<Image> goatHorn() {
            return get("textures/item/goat_horn.png");
        }

        @Override
        public @Nullable Resource<Image> jungleChestBoat() {
            return get("textures/item/jungle_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveBoat() {
            return get("textures/item/mangrove_boat.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveChestBoat() {
            return get("textures/item/mangrove_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveDoor() {
            return get("textures/item/mangrove_door.png");
        }

        @Override
        public @Nullable Resource<Image> mangrovePropagule() {
            return get("textures/item/mangrove_propagule.png");
        }

        @Override
        public @Nullable Resource<Image> mangroveSign() {
            return get("textures/item/mangrove_sign.png");
        }

        @Override
        public @Nullable Resource<Image> musicDisc5() {
            return get("textures/item/music_disc_5.png");
        }

        @Override
        public @Nullable Resource<Image> oakChestBoat() {
            return get("textures/item/oak_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass00() {
            return get("textures/item/recovery_compass_00.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass01() {
            return get("textures/item/recovery_compass_01.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass02() {
            return get("textures/item/recovery_compass_02.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass03() {
            return get("textures/item/recovery_compass_03.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass04() {
            return get("textures/item/recovery_compass_04.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass05() {
            return get("textures/item/recovery_compass_05.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass06() {
            return get("textures/item/recovery_compass_06.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass07() {
            return get("textures/item/recovery_compass_07.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass08() {
            return get("textures/item/recovery_compass_08.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass09() {
            return get("textures/item/recovery_compass_09.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass10() {
            return get("textures/item/recovery_compass_10.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass11() {
            return get("textures/item/recovery_compass_11.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass12() {
            return get("textures/item/recovery_compass_12.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass13() {
            return get("textures/item/recovery_compass_13.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass14() {
            return get("textures/item/recovery_compass_14.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass15() {
            return get("textures/item/recovery_compass_15.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass16() {
            return get("textures/item/recovery_compass_16.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass17() {
            return get("textures/item/recovery_compass_17.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass18() {
            return get("textures/item/recovery_compass_18.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass19() {
            return get("textures/item/recovery_compass_19.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass20() {
            return get("textures/item/recovery_compass_20.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass21() {
            return get("textures/item/recovery_compass_21.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass22() {
            return get("textures/item/recovery_compass_22.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass23() {
            return get("textures/item/recovery_compass_23.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass24() {
            return get("textures/item/recovery_compass_24.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass25() {
            return get("textures/item/recovery_compass_25.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass26() {
            return get("textures/item/recovery_compass_26.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass27() {
            return get("textures/item/recovery_compass_27.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass28() {
            return get("textures/item/recovery_compass_28.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass29() {
            return get("textures/item/recovery_compass_29.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass30() {
            return get("textures/item/recovery_compass_30.png");
        }

        @Override
        public @Nullable Resource<Image> recoveryCompass31() {
            return get("textures/item/recovery_compass_31.png");
        }

        @Override
        public @Nullable Resource<Image> spruceChestBoat() {
            return get("textures/item/spruce_chest_boat.png");
        }

        @Override
        public @Nullable Resource<Image> tadpoleBucket() {
            return get("textures/item/tadpole_bucket.png");
        }

    }

    static class ImagesMobEffectImpl extends Minecraft1140PlatformImpl.ImagesMobEffectImpl implements ImagesMobEffect {

        public ImagesMobEffectImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> darkness() {
            return get("textures/mob_effect/darkness.png");
        }

    }

    static class ImagesPaintingImpl extends Minecraft1140PlatformImpl.ImagesPaintingImpl implements ImagesPainting {

        public ImagesPaintingImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> earth() {
            return get("textures/painting/earth.png");
        }

        @Override
        public @Nullable Resource<Image> fire() {
            return get("textures/painting/fire.png");
        }

        @Override
        public @Nullable Resource<Image> water() {
            return get("textures/painting/water.png");
        }

        @Override
        public @Nullable Resource<Image> wind() {
            return get("textures/painting/wind.png");
        }

    }

    static class ImagesParticleImpl extends Minecraft1170PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> sculkCharge0() {
            return get("textures/particle/sculk_charge_0.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCharge1() {
            return get("textures/particle/sculk_charge_1.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCharge2() {
            return get("textures/particle/sculk_charge_2.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCharge3() {
            return get("textures/particle/sculk_charge_3.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCharge4() {
            return get("textures/particle/sculk_charge_4.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCharge5() {
            return get("textures/particle/sculk_charge_5.png");
        }

        @Override
        public @Nullable Resource<Image> sculkCharge6() {
            return get("textures/particle/sculk_charge_6.png");
        }

        @Override
        public @Nullable Resource<Image> sculkChargePop0() {
            return get("textures/particle/sculk_charge_pop_0.png");
        }

        @Override
        public @Nullable Resource<Image> sculkChargePop1() {
            return get("textures/particle/sculk_charge_pop_1.png");
        }

        @Override
        public @Nullable Resource<Image> sculkChargePop2() {
            return get("textures/particle/sculk_charge_pop_2.png");
        }

        @Override
        public @Nullable Resource<Image> sculkChargePop3() {
            return get("textures/particle/sculk_charge_pop_3.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul0() {
            return get("textures/particle/sculk_soul_0.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul1() {
            return get("textures/particle/sculk_soul_1.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul10() {
            return get("textures/particle/sculk_soul_10.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul2() {
            return get("textures/particle/sculk_soul_2.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul3() {
            return get("textures/particle/sculk_soul_3.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul4() {
            return get("textures/particle/sculk_soul_4.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul5() {
            return get("textures/particle/sculk_soul_5.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul6() {
            return get("textures/particle/sculk_soul_6.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul7() {
            return get("textures/particle/sculk_soul_7.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul8() {
            return get("textures/particle/sculk_soul_8.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSoul9() {
            return get("textures/particle/sculk_soul_9.png");
        }

        @Override
        public @Nullable Resource<Image> shriek() {
            return get("textures/particle/shriek.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom0() {
            return get("textures/particle/sonic_boom_0.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom1() {
            return get("textures/particle/sonic_boom_1.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom10() {
            return get("textures/particle/sonic_boom_10.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom11() {
            return get("textures/particle/sonic_boom_11.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom12() {
            return get("textures/particle/sonic_boom_12.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom13() {
            return get("textures/particle/sonic_boom_13.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom14() {
            return get("textures/particle/sonic_boom_14.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom15() {
            return get("textures/particle/sonic_boom_15.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom2() {
            return get("textures/particle/sonic_boom_2.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom3() {
            return get("textures/particle/sonic_boom_3.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom4() {
            return get("textures/particle/sonic_boom_4.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom5() {
            return get("textures/particle/sonic_boom_5.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom6() {
            return get("textures/particle/sonic_boom_6.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom7() {
            return get("textures/particle/sonic_boom_7.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom8() {
            return get("textures/particle/sonic_boom_8.png");
        }

        @Override
        public @Nullable Resource<Image> sonicBoom9() {
            return get("textures/particle/sonic_boom_9.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1180PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorBottomLeft() {
            return get("models/block/acacia_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorBottomLeftOpen() {
            return get("models/block/acacia_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorBottomRight() {
            return get("models/block/acacia_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorBottomRightOpen() {
            return get("models/block/acacia_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorTopLeft() {
            return get("models/block/acacia_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorTopLeftOpen() {
            return get("models/block/acacia_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorTopRight() {
            return get("models/block/acacia_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorTopRightOpen() {
            return get("models/block/acacia_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorBottomLeft() {
            return get("models/block/birch_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorBottomLeftOpen() {
            return get("models/block/birch_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorBottomRight() {
            return get("models/block/birch_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorBottomRightOpen() {
            return get("models/block/birch_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorTopLeft() {
            return get("models/block/birch_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorTopLeftOpen() {
            return get("models/block/birch_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorTopRight() {
            return get("models/block/birch_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorTopRightOpen() {
            return get("models/block/birch_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorBottomLeft() {
            return get("models/block/crimson_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorBottomLeftOpen() {
            return get("models/block/crimson_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorBottomRight() {
            return get("models/block/crimson_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorBottomRightOpen() {
            return get("models/block/crimson_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorTopLeft() {
            return get("models/block/crimson_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorTopLeftOpen() {
            return get("models/block/crimson_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorTopRight() {
            return get("models/block/crimson_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> crimsonDoorTopRightOpen() {
            return get("models/block/crimson_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> cubeNorthWestMirrored() {
            return get("models/block/cube_north_west_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> cubeNorthWestMirroredAll() {
            return get("models/block/cube_north_west_mirrored_all.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorBottomLeft() {
            return get("models/block/dark_oak_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorBottomLeftOpen() {
            return get("models/block/dark_oak_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorBottomRight() {
            return get("models/block/dark_oak_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorBottomRightOpen() {
            return get("models/block/dark_oak_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorTopLeft() {
            return get("models/block/dark_oak_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorTopLeftOpen() {
            return get("models/block/dark_oak_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorTopRight() {
            return get("models/block/dark_oak_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorTopRightOpen() {
            return get("models/block/dark_oak_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> doorBottomLeft() {
            return get("models/block/door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> doorBottomLeftOpen() {
            return get("models/block/door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> doorBottomRight() {
            return get("models/block/door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> doorBottomRightOpen() {
            return get("models/block/door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> doorTopLeft() {
            return get("models/block/door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> doorTopLeftOpen() {
            return get("models/block/door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> doorTopRight() {
            return get("models/block/door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> doorTopRightOpen() {
            return get("models/block/door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> frogspawn() {
            return get("models/block/frogspawn.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorBottomLeft() {
            return get("models/block/iron_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorBottomLeftOpen() {
            return get("models/block/iron_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorBottomRight() {
            return get("models/block/iron_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorBottomRightOpen() {
            return get("models/block/iron_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorTopLeft() {
            return get("models/block/iron_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorTopLeftOpen() {
            return get("models/block/iron_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorTopRight() {
            return get("models/block/iron_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorTopRightOpen() {
            return get("models/block/iron_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorBottomLeft() {
            return get("models/block/jungle_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorBottomLeftOpen() {
            return get("models/block/jungle_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorBottomRight() {
            return get("models/block/jungle_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorBottomRightOpen() {
            return get("models/block/jungle_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorTopLeft() {
            return get("models/block/jungle_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorTopLeftOpen() {
            return get("models/block/jungle_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorTopRight() {
            return get("models/block/jungle_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorTopRightOpen() {
            return get("models/block/jungle_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveButton() {
            return get("models/block/mangrove_button.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveButtonInventory() {
            return get("models/block/mangrove_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveButtonPressed() {
            return get("models/block/mangrove_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveDoorBottomLeft() {
            return get("models/block/mangrove_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveDoorBottomLeftOpen() {
            return get("models/block/mangrove_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveDoorBottomRight() {
            return get("models/block/mangrove_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveDoorBottomRightOpen() {
            return get("models/block/mangrove_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveDoorTopLeft() {
            return get("models/block/mangrove_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveDoorTopLeftOpen() {
            return get("models/block/mangrove_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveDoorTopRight() {
            return get("models/block/mangrove_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveDoorTopRightOpen() {
            return get("models/block/mangrove_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveFenceGate() {
            return get("models/block/mangrove_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveFenceGateOpen() {
            return get("models/block/mangrove_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveFenceGateWall() {
            return get("models/block/mangrove_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveFenceGateWallOpen() {
            return get("models/block/mangrove_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveFenceInventory() {
            return get("models/block/mangrove_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveFencePost() {
            return get("models/block/mangrove_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveFenceSide() {
            return get("models/block/mangrove_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveLeaves() {
            return get("models/block/mangrove_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveLog() {
            return get("models/block/mangrove_log.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveLogHorizontal() {
            return get("models/block/mangrove_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePlanks() {
            return get("models/block/mangrove_planks.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePressurePlate() {
            return get("models/block/mangrove_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePressurePlateDown() {
            return get("models/block/mangrove_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePropagule() {
            return get("models/block/mangrove_propagule.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePropaguleHanging0() {
            return get("models/block/mangrove_propagule_hanging_0.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePropaguleHanging1() {
            return get("models/block/mangrove_propagule_hanging_1.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePropaguleHanging2() {
            return get("models/block/mangrove_propagule_hanging_2.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePropaguleHanging3() {
            return get("models/block/mangrove_propagule_hanging_3.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePropaguleHanging4() {
            return get("models/block/mangrove_propagule_hanging_4.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveRoots() {
            return get("models/block/mangrove_roots.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveSign() {
            return get("models/block/mangrove_sign.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveSlab() {
            return get("models/block/mangrove_slab.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveSlabTop() {
            return get("models/block/mangrove_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveStairs() {
            return get("models/block/mangrove_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveStairsInner() {
            return get("models/block/mangrove_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveStairsOuter() {
            return get("models/block/mangrove_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveTrapdoorBottom() {
            return get("models/block/mangrove_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveTrapdoorOpen() {
            return get("models/block/mangrove_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveTrapdoorTop() {
            return get("models/block/mangrove_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveWood() {
            return get("models/block/mangrove_wood.json");
        }

        @Override
        public @Nullable Resource<Model> mud() {
            return get("models/block/mud.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickSlab() {
            return get("models/block/mud_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickSlabTop() {
            return get("models/block/mud_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickStairs() {
            return get("models/block/mud_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickStairsInner() {
            return get("models/block/mud_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickStairsOuter() {
            return get("models/block/mud_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickWallInventory() {
            return get("models/block/mud_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickWallPost() {
            return get("models/block/mud_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickWallSide() {
            return get("models/block/mud_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickWallSideTall() {
            return get("models/block/mud_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> mudBricks() {
            return get("models/block/mud_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> mudBricksNorthWestMirrored() {
            return get("models/block/mud_bricks_north_west_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> muddyMangroveRoots() {
            return get("models/block/muddy_mangrove_roots.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoorBottomLeft() {
            return get("models/block/oak_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoorBottomLeftOpen() {
            return get("models/block/oak_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoorBottomRight() {
            return get("models/block/oak_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoorBottomRightOpen() {
            return get("models/block/oak_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoorTopLeft() {
            return get("models/block/oak_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoorTopLeftOpen() {
            return get("models/block/oak_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoorTopRight() {
            return get("models/block/oak_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoorTopRightOpen() {
            return get("models/block/oak_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> ochreFroglight() {
            return get("models/block/ochre_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> ochreFroglightHorizontal() {
            return get("models/block/ochre_froglight_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> packedMud() {
            return get("models/block/packed_mud.json");
        }

        @Override
        public @Nullable Resource<Model> pearlescentFroglight() {
            return get("models/block/pearlescent_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> pearlescentFroglightHorizontal() {
            return get("models/block/pearlescent_froglight_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> pottedMangrovePropagule() {
            return get("models/block/potted_mangrove_propagule.json");
        }

        @Override
        public @Nullable Resource<Model> reinforcedDeepslate() {
            return get("models/block/reinforced_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> sculk() {
            return get("models/block/sculk.json");
        }

        @Override
        public @Nullable Resource<Model> sculkCatalyst() {
            return get("models/block/sculk_catalyst.json");
        }

        @Override
        public @Nullable Resource<Model> sculkCatalystBloom() {
            return get("models/block/sculk_catalyst_bloom.json");
        }

        @Override
        public @Nullable Resource<Model> sculkMirrored() {
            return get("models/block/sculk_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> sculkShrieker() {
            return get("models/block/sculk_shrieker.json");
        }

        @Override
        public @Nullable Resource<Model> sculkShriekerCanSummon() {
            return get("models/block/sculk_shrieker_can_summon.json");
        }

        @Override
        public @Nullable Resource<Model> sculkVein() {
            return get("models/block/sculk_vein.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorBottomLeft() {
            return get("models/block/spruce_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorBottomLeftOpen() {
            return get("models/block/spruce_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorBottomRight() {
            return get("models/block/spruce_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorBottomRightOpen() {
            return get("models/block/spruce_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorTopLeft() {
            return get("models/block/spruce_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorTopLeftOpen() {
            return get("models/block/spruce_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorTopRight() {
            return get("models/block/spruce_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorTopRightOpen() {
            return get("models/block/spruce_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> strippedMangroveLog() {
            return get("models/block/stripped_mangrove_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedMangroveLogHorizontal() {
            return get("models/block/stripped_mangrove_log_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> strippedMangroveWood() {
            return get("models/block/stripped_mangrove_wood.json");
        }

        @Override
        public @Nullable Resource<Model> templateSculkShrieker() {
            return get("models/block/template_sculk_shrieker.json");
        }

        @Override
        public @Nullable Resource<Model> verdantFroglight() {
            return get("models/block/verdant_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> verdantFroglightHorizontal() {
            return get("models/block/verdant_froglight_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> warpedDoorBottomLeft() {
            return get("models/block/warped_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> warpedDoorBottomLeftOpen() {
            return get("models/block/warped_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> warpedDoorBottomRight() {
            return get("models/block/warped_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> warpedDoorBottomRightOpen() {
            return get("models/block/warped_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> warpedDoorTopLeft() {
            return get("models/block/warped_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> warpedDoorTopLeftOpen() {
            return get("models/block/warped_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> warpedDoorTopRight() {
            return get("models/block/warped_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> warpedDoorTopRightOpen() {
            return get("models/block/warped_door_top_right_open.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1180PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaChestBoat() {
            return get("models/item/acacia_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> allaySpawnEgg() {
            return get("models/item/allay_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> birchChestBoat() {
            return get("models/item/birch_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakChestBoat() {
            return get("models/item/dark_oak_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> discFragment5() {
            return get("models/item/disc_fragment_5.json");
        }

        @Override
        public @Nullable Resource<Model> echoShard() {
            return get("models/item/echo_shard.json");
        }

        @Override
        public @Nullable Resource<Model> frogSpawnEgg() {
            return get("models/item/frog_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> frogspawn() {
            return get("models/item/frogspawn.json");
        }

        @Override
        public @Nullable Resource<Model> goatHorn() {
            return get("models/item/goat_horn.json");
        }

        @Override
        public @Nullable Resource<Model> jungleChestBoat() {
            return get("models/item/jungle_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveBoat() {
            return get("models/item/mangrove_boat.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveButton() {
            return get("models/item/mangrove_button.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveChestBoat() {
            return get("models/item/mangrove_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveDoor() {
            return get("models/item/mangrove_door.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveFence() {
            return get("models/item/mangrove_fence.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveFenceGate() {
            return get("models/item/mangrove_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveLeaves() {
            return get("models/item/mangrove_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveLog() {
            return get("models/item/mangrove_log.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePlanks() {
            return get("models/item/mangrove_planks.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePressurePlate() {
            return get("models/item/mangrove_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> mangrovePropagule() {
            return get("models/item/mangrove_propagule.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveRoots() {
            return get("models/item/mangrove_roots.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveSign() {
            return get("models/item/mangrove_sign.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveSlab() {
            return get("models/item/mangrove_slab.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveStairs() {
            return get("models/item/mangrove_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveTrapdoor() {
            return get("models/item/mangrove_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> mangroveWood() {
            return get("models/item/mangrove_wood.json");
        }

        @Override
        public @Nullable Resource<Model> mud() {
            return get("models/item/mud.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickSlab() {
            return get("models/item/mud_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickStairs() {
            return get("models/item/mud_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> mudBrickWall() {
            return get("models/item/mud_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> mudBricks() {
            return get("models/item/mud_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> muddyMangroveRoots() {
            return get("models/item/muddy_mangrove_roots.json");
        }

        @Override
        public @Nullable Resource<Model> musicDisc5() {
            return get("models/item/music_disc_5.json");
        }

        @Override
        public @Nullable Resource<Model> oakChestBoat() {
            return get("models/item/oak_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> ochreFroglight() {
            return get("models/item/ochre_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> packedMud() {
            return get("models/item/packed_mud.json");
        }

        @Override
        public @Nullable Resource<Model> pearlescentFroglight() {
            return get("models/item/pearlescent_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass() {
            return get("models/item/recovery_compass.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass00() {
            return get("models/item/recovery_compass_00.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass01() {
            return get("models/item/recovery_compass_01.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass02() {
            return get("models/item/recovery_compass_02.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass03() {
            return get("models/item/recovery_compass_03.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass04() {
            return get("models/item/recovery_compass_04.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass05() {
            return get("models/item/recovery_compass_05.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass06() {
            return get("models/item/recovery_compass_06.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass07() {
            return get("models/item/recovery_compass_07.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass08() {
            return get("models/item/recovery_compass_08.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass09() {
            return get("models/item/recovery_compass_09.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass10() {
            return get("models/item/recovery_compass_10.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass11() {
            return get("models/item/recovery_compass_11.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass12() {
            return get("models/item/recovery_compass_12.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass13() {
            return get("models/item/recovery_compass_13.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass14() {
            return get("models/item/recovery_compass_14.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass15() {
            return get("models/item/recovery_compass_15.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass17() {
            return get("models/item/recovery_compass_17.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass18() {
            return get("models/item/recovery_compass_18.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass19() {
            return get("models/item/recovery_compass_19.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass20() {
            return get("models/item/recovery_compass_20.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass21() {
            return get("models/item/recovery_compass_21.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass22() {
            return get("models/item/recovery_compass_22.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass23() {
            return get("models/item/recovery_compass_23.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass24() {
            return get("models/item/recovery_compass_24.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass25() {
            return get("models/item/recovery_compass_25.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass26() {
            return get("models/item/recovery_compass_26.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass27() {
            return get("models/item/recovery_compass_27.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass28() {
            return get("models/item/recovery_compass_28.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass29() {
            return get("models/item/recovery_compass_29.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass30() {
            return get("models/item/recovery_compass_30.json");
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass31() {
            return get("models/item/recovery_compass_31.json");
        }

        @Override
        public @Nullable Resource<Model> reinforcedDeepslate() {
            return get("models/item/reinforced_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> sculk() {
            return get("models/item/sculk.json");
        }

        @Override
        public @Nullable Resource<Model> sculkCatalyst() {
            return get("models/item/sculk_catalyst.json");
        }

        @Override
        public @Nullable Resource<Model> sculkShrieker() {
            return get("models/item/sculk_shrieker.json");
        }

        @Override
        public @Nullable Resource<Model> sculkVein() {
            return get("models/item/sculk_vein.json");
        }

        @Override
        public @Nullable Resource<Model> spruceChestBoat() {
            return get("models/item/spruce_chest_boat.json");
        }

        @Override
        public @Nullable Resource<Model> strippedMangroveLog() {
            return get("models/item/stripped_mangrove_log.json");
        }

        @Override
        public @Nullable Resource<Model> strippedMangroveWood() {
            return get("models/item/stripped_mangrove_wood.json");
        }

        @Override
        public @Nullable Resource<Model> tadpoleBucket() {
            return get("models/item/tadpole_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> tadpoleSpawnEgg() {
            return get("models/item/tadpole_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> tootingGoatHorn() {
            return get("models/item/tooting_goat_horn.json");
        }

        @Override
        public @Nullable Resource<Model> verdantFroglight() {
            return get("models/item/verdant_froglight.json");
        }

        @Override
        public @Nullable Resource<Model> wardenSpawnEgg() {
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
