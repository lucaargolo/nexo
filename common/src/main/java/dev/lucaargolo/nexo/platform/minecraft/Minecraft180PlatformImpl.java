package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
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

public final class Minecraft180PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft180Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Minecraft172Platform.Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft172Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Keys keys;
    private @Nullable Minecraft172Platform.Colors colors;

    public Minecraft180PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.8";
    }

    @Override
    public int dataVersion() {
        return 100;
    }

    @Override
    public int assetVersion() {
        return 1;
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
    public @NotNull Minecraft172Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft172PlatformImpl.DecorationsImpl(this.nexo);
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
    public @NotNull Minecraft172Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft172PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft172Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft172PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(431, Minecraft180PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(622, Minecraft180PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(102, Minecraft180PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(479, Minecraft180PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(64, Minecraft180PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(404, Minecraft180PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(72, Minecraft180PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(89, Minecraft172PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(8, Minecraft180PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(54, Minecraft180PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(7, Minecraft172PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyBlocksMap(map);
        removeAll(map, "large_flowers", "wood_planks");
        putSame(map,
                "acacia_door", "acacia_fence", "acacia_fence_gate", "andesite", "barrier", "birch_door", "birch_fence", "birch_fence_gate",
                "chiseled_red_sandstone", "coarse_dirt", "cut_red_sandstone", "dark_oak_door", "dark_oak_fence", "dark_oak_fence_gate", "dark_prismarine", "diorite",
                "granite", "iron_trapdoor", "jungle_door", "jungle_fence", "jungle_fence_gate", "polished_andesite", "polished_diorite", "polished_granite",
                "prismarine", "prismarine_bricks", "red_sandstone", "red_sandstone_slab", "red_sandstone_stairs", "sea_lantern", "smooth_red_sandstone", "spruce_door",
                "spruce_fence", "spruce_fence_gate", "wet_sponge", "white_banner", "white_wall_banner"
        );
        map.put("daylight_detector_inverted", "daylight_detector");
        map.put("double_plant", "sunflower");
        map.put("double_stone_slab2", "red_sandstone_slab");
        map.put("planks", "oak_planks");
        map.put("standing_banner", "white_banner");
        map.put("stone_slab2", "red_sandstone_slab");
        map.put("wall_banner", "white_wall_banner");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyItemsMap(map);
        putSame(map,
                "acacia_door", "acacia_fence", "acacia_fence_gate", "andesite", "armor_stand", "barrier", "birch_door", "birch_fence",
                "birch_fence_gate", "black_banner", "blue_banner", "brown_banner", "chiseled_red_sandstone", "coarse_dirt", "cooked_mutton", "cooked_rabbit",
                "cut_red_sandstone", "cyan_banner", "dark_oak_door", "dark_oak_fence", "dark_oak_fence_gate", "dark_prismarine", "diorite", "endermite_spawn_egg",
                "granite", "gray_banner", "green_banner", "guardian_spawn_egg", "iron_trapdoor", "jungle_door", "jungle_fence", "jungle_fence_gate",
                "light_blue_banner", "light_gray_banner", "lime_banner", "magenta_banner", "mutton", "orange_banner", "pink_banner", "polished_andesite",
                "polished_diorite", "polished_granite", "prismarine", "prismarine_bricks", "prismarine_crystals", "prismarine_shard", "purple_banner", "rabbit",
                "rabbit_foot", "rabbit_hide", "rabbit_spawn_egg", "rabbit_stew", "red_banner", "red_sandstone", "red_sandstone_slab", "red_sandstone_stairs",
                "sea_lantern", "slime_block", "spruce_door", "spruce_fence", "spruce_fence_gate", "wet_sponge", "white_banner", "yellow_banner"
        );
        map.put("banner", "black_banner");
        map.put("slime", "slime_block");
        map.put("stone_slab2", "red_sandstone_slab");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyEntitiesMap(map);
        removeAll(map, "Fishing Float", "fishing_bobber");
        putSame(map, "armor_stand", "endermite", "firework_rocket", "guardian", "leash_knot", "rabbit");
        map.put("ArmorStand", "armor_stand");
        map.put("Endermite", "endermite");
        map.put("FireworksRocketEntity", "firework_rocket");
        map.put("Guardian", "guardian");
        map.put("LeashKnot", "leash_knot");
        map.put("Rabbit", "rabbit");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applySoundsMap(map);
        putSame(map,
                "entity.elder_guardian.ambient", "entity.elder_guardian.curse", "entity.elder_guardian.death", "entity.elder_guardian.hurt", "entity.guardian.ambient", "entity.guardian.ambient_land", "entity.guardian.attack", "entity.guardian.death",
                "entity.guardian.death_land", "entity.guardian.flop", "entity.guardian.hurt", "entity.guardian.hurt_land", "entity.rabbit.ambient", "entity.rabbit.death", "entity.rabbit.hurt", "entity.rabbit.jump",
                "item.firecharge.use"
        );
        map.put("item.fireCharge.use", "item.firecharge.use");
        map.put("mob.guardian.attack", "entity.guardian.attack");
        map.put("mob.guardian.curse", "entity.elder_guardian.curse");
        map.put("mob.guardian.death", "entity.guardian.death");
        map.put("mob.guardian.elder.death", "entity.elder_guardian.death");
        map.put("mob.guardian.elder.hit", "entity.elder_guardian.hurt");
        map.put("mob.guardian.elder.idle", "entity.elder_guardian.ambient");
        map.put("mob.guardian.flop", "entity.guardian.flop");
        map.put("mob.guardian.hit", "entity.guardian.hurt");
        map.put("mob.guardian.idle", "entity.guardian.ambient");
        map.put("mob.guardian.land.death", "entity.guardian.death_land");
        map.put("mob.guardian.land.hit", "entity.guardian.hurt_land");
        map.put("mob.guardian.land.idle", "entity.guardian.ambient_land");
        map.put("mob.rabbit.death", "entity.rabbit.death");
        map.put("mob.rabbit.hop", "entity.rabbit.jump");
        map.put("mob.rabbit.hurt", "entity.rabbit.hurt");
        map.put("mob.rabbit.idle", "entity.rabbit.ambient");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyParticlesMap(map);
        putSame(map, "block_marker", "elder_guardian", "rain");
        map.put("barrier", "block_marker");
        map.put("droplet", "rain");
        map.put("mobappearance", "elder_guardian");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/acacia_door", "blocks/acacia_fence", "blocks/acacia_fence_gate", "blocks/andesite", "blocks/birch_door", "blocks/birch_fence", "blocks/birch_fence_gate", "blocks/chiseled_red_sandstone",
                "blocks/coarse_dirt", "blocks/cut_red_sandstone", "blocks/dark_oak_door", "blocks/dark_oak_fence", "blocks/dark_oak_fence_gate", "blocks/dark_prismarine", "blocks/diorite", "blocks/granite",
                "blocks/iron_trapdoor", "blocks/jungle_door", "blocks/jungle_fence", "blocks/jungle_fence_gate", "blocks/polished_andesite", "blocks/polished_diorite", "blocks/polished_granite", "blocks/prismarine",
                "blocks/prismarine_bricks", "blocks/red_sandstone", "blocks/red_sandstone_slab", "blocks/red_sandstone_stairs", "blocks/sea_lantern", "blocks/smooth_red_sandstone", "blocks/spruce_door", "blocks/spruce_fence",
                "blocks/spruce_fence_gate", "blocks/wet_sponge", "blocks/white_banner", "entities/armor_stand", "entities/endermite", "entities/guardian", "entities/rabbit"
        );
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyBiomesMap(map);
        putSame(map, "eroded_badlands", "flower_forest", "ice_spikes", "old_growth_birch_forest", "old_growth_spruce_taiga", "sunflower_plains", "windswept_gravelly_hills", "windswept_savanna");
        map.put("dark_forest_hills", "dark_forest");
        map.put("desert_lakes", "desert");
        map.put("giant_spruce_taiga", "old_growth_spruce_taiga");
        map.put("giant_spruce_taiga_hills", "old_growth_spruce_taiga");
        map.put("gravelly_mountains", "windswept_gravelly_hills");
        map.put("modified_badlands_plateau", "badlands");
        map.put("modified_gravelly_mountains", "windswept_gravelly_hills");
        map.put("modified_jungle", "jungle");
        map.put("modified_jungle_edge", "sparse_jungle");
        map.put("modified_wooded_badlands_plateau", "wooded_badlands");
        map.put("shattered_savanna", "windswept_savanna");
        map.put("shattered_savanna_plateau", "windswept_savanna");
        map.put("snowy_taiga_mountains", "snowy_taiga");
        map.put("swamp_hills", "swamp");
        map.put("taiga_mountains", "taiga");
        map.put("tall_birch_forest", "old_growth_birch_forest");
        map.put("tall_birch_hills", "old_growth_birch_forest");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft142PlatformImpl.applyStructuresMap(map);
        putSame(map, "monument");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyCommandsMap(map);
        putSame(map, "clone", "execute", "fill", "item", "particle", "title", "trigger", "worldborder");
        map.put("replaceitem", "item");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.SoundsAmbient ambient;
        private @Nullable Minecraft172Platform.SoundsBlock block;
        private @Nullable SoundsEntity entity;
        private @Nullable SoundsItem item;
        private @Nullable Minecraft172Platform.SoundsMusic music;
        private @Nullable Minecraft172Platform.SoundsMusicDisc musicDisc;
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
        public @NotNull Minecraft172Platform.SoundsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft172PlatformImpl.SoundsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull SoundsItem item() {
            if (this.item == null) {
                this.item = new SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft172Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft172PlatformImpl.SoundsMusicImpl(this.nexo);
            }
            return this.music;
        }

        @Override
        public @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft172PlatformImpl.SoundsMusicDiscImpl(this.nexo);
            }
            return this.musicDisc;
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
        private @Nullable Minecraft161Platform.LootsChest chest;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft172Platform.LootsGameplay gameplay;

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
        public @NotNull Minecraft161Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft161PlatformImpl.LootsChestImpl(this.nexo);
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
        public @NotNull Minecraft172Platform.LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new Minecraft172PlatformImpl.LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft161Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft161Platform.ImagesMap map;
        private @Nullable ImagesMisc misc;
        private @Nullable Minecraft161Platform.ImagesModels models;
        private @Nullable Minecraft161Platform.ImagesPainting painting;
        private @Nullable Minecraft161Platform.ImagesParticle particle;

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
        public @NotNull Minecraft161Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft161PlatformImpl.ImagesFontImpl(this.nexo);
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
        public @NotNull Minecraft161Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft161PlatformImpl.ImagesMapImpl(this.nexo);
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
        public @NotNull Minecraft161Platform.ImagesModels models() {
            if (this.models == null) {
                this.models = new Minecraft161PlatformImpl.ImagesModelsImpl(this.nexo);
            }
            return this.models;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft161PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft161PlatformImpl.ImagesParticleImpl(this.nexo);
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

    static class KeysImpl implements Keys {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.BlockShapes blockShape;
        private @Nullable Minecraft100Platform.BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable Minecraft100Platform.BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable Minecraft100Platform.FluidSounds fluidSound;
        private @Nullable Minecraft172Platform.SoundChannels soundChannel;
        private @Nullable Minecraft100Platform.BiomeColors biomeColor;
        private @Nullable Minecraft172Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable Minecraft142Platform.SpawnCategories spawnCategory;
        private @Nullable RenderLayers renderLayer;
        private @Nullable ModelTransforms modelTransform;
        private @Nullable Minecraft100Platform.ModelLights modelLight;
        private @Nullable Minecraft100Platform.LightLayers lightLayer;
        private @Nullable Minecraft150Platform.Signals signal;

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
        public @NotNull Minecraft100Platform.BlockSounds blockSound() {
            if (this.blockSound == null) {
                this.blockSound = new Minecraft100PlatformImpl.BlockSoundsImpl(this.nexo);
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
        public @NotNull Minecraft172Platform.SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new Minecraft172PlatformImpl.SoundChannelsImpl(this.nexo);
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
        public @NotNull Minecraft172Platform.BiomeSounds biomeSound() {
            if (this.biomeSound == null) {
                this.biomeSound = new Minecraft172PlatformImpl.BiomeSoundsImpl(this.nexo);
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
        public @NotNull RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new ModelTransformsImpl(this.nexo);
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
        public @NotNull Minecraft150Platform.Signals signal() {
            if (this.signal == null) {
                this.signal = new Minecraft150PlatformImpl.SignalsImpl(this.nexo);
            }
            return this.signal;
        }

    }

    static class BlocksImpl extends Minecraft172PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaDoor() {
            return get("acacia_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaFence() {
            return get("acacia_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaFenceGate() {
            return get("acacia_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> andesite() {
            return get("andesite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> barrier() {
            return get("barrier");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchDoor() {
            return get("birch_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchFence() {
            return get("birch_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchFenceGate() {
            return get("birch_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledRedSandstone() {
            return get("chiseled_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> coarseDirt() {
            return get("coarse_dirt");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cutRedSandstone() {
            return get("cut_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakDoor() {
            return get("dark_oak_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakFence() {
            return get("dark_oak_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakFenceGate() {
            return get("dark_oak_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkPrismarine() {
            return get("dark_prismarine");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> diorite() {
            return get("diorite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> granite() {
            return get("granite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ironTrapdoor() {
            return get("iron_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleDoor() {
            return get("jungle_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleFence() {
            return get("jungle_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleFenceGate() {
            return get("jungle_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedAndesite() {
            return get("polished_andesite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedDiorite() {
            return get("polished_diorite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedGranite() {
            return get("polished_granite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> prismarine() {
            return get("prismarine");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> prismarineBricks() {
            return get("prismarine_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redSandstone() {
            return get("red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redSandstoneSlab() {
            return get("red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redSandstoneStairs() {
            return get("red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> seaLantern() {
            return get("sea_lantern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothRedSandstone() {
            return get("smooth_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceDoor() {
            return get("spruce_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceFence() {
            return get("spruce_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceFenceGate() {
            return get("spruce_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> wetSponge() {
            return get("wet_sponge");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteBanner() {
            return get("white_banner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteWallBanner() {
            return get("white_wall_banner");
        }

    }

    static class ItemsImpl extends Minecraft172PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaDoor() {
            return get("acacia_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaFence() {
            return get("acacia_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaFenceGate() {
            return get("acacia_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> andesite() {
            return get("andesite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> armorStand() {
            return get("armor_stand");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> barrier() {
            return get("barrier");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchDoor() {
            return get("birch_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchFence() {
            return get("birch_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchFenceGate() {
            return get("birch_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackBanner() {
            return get("black_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueBanner() {
            return get("blue_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownBanner() {
            return get("brown_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledRedSandstone() {
            return get("chiseled_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> coarseDirt() {
            return get("coarse_dirt");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookedMutton() {
            return get("cooked_mutton");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookedRabbit() {
            return get("cooked_rabbit");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cutRedSandstone() {
            return get("cut_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanBanner() {
            return get("cyan_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakDoor() {
            return get("dark_oak_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakFence() {
            return get("dark_oak_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakFenceGate() {
            return get("dark_oak_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkPrismarine() {
            return get("dark_prismarine");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diorite() {
            return get("diorite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endermiteSpawnEgg() {
            return get("endermite_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> granite() {
            return get("granite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayBanner() {
            return get("gray_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenBanner() {
            return get("green_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> guardianSpawnEgg() {
            return get("guardian_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironTrapdoor() {
            return get("iron_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleDoor() {
            return get("jungle_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleFence() {
            return get("jungle_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleFenceGate() {
            return get("jungle_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueBanner() {
            return get("light_blue_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayBanner() {
            return get("light_gray_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeBanner() {
            return get("lime_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaBanner() {
            return get("magenta_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mutton() {
            return get("mutton");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeBanner() {
            return get("orange_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkBanner() {
            return get("pink_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedAndesite() {
            return get("polished_andesite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedDiorite() {
            return get("polished_diorite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedGranite() {
            return get("polished_granite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarine() {
            return get("prismarine");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineBricks() {
            return get("prismarine_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineCrystals() {
            return get("prismarine_crystals");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineShard() {
            return get("prismarine_shard");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleBanner() {
            return get("purple_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rabbit() {
            return get("rabbit");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rabbitFoot() {
            return get("rabbit_foot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rabbitHide() {
            return get("rabbit_hide");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rabbitSpawnEgg() {
            return get("rabbit_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rabbitStew() {
            return get("rabbit_stew");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redBanner() {
            return get("red_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redSandstone() {
            return get("red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redSandstoneSlab() {
            return get("red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redSandstoneStairs() {
            return get("red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> seaLantern() {
            return get("sea_lantern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> slimeBlock() {
            return get("slime_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceDoor() {
            return get("spruce_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceFence() {
            return get("spruce_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceFenceGate() {
            return get("spruce_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wetSponge() {
            return get("wet_sponge");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteBanner() {
            return get("white_banner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowBanner() {
            return get("yellow_banner");
        }

    }

    static class EntitiesImpl extends Minecraft172PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> armorStand() {
            return get("armor_stand");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> endermite() {
            return get("endermite");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> guardian() {
            return get("guardian");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> rabbit() {
            return get("rabbit");
        }

    }

    static class SoundsEntityImpl extends Minecraft172PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> elderGuardianAmbient() {
            return get("entity.elder_guardian.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> elderGuardianCurse() {
            return get("entity.elder_guardian.curse");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> elderGuardianDeath() {
            return get("entity.elder_guardian.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> elderGuardianHurt() {
            return get("entity.elder_guardian.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> guardianAmbient() {
            return get("entity.guardian.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> guardianAmbientLand() {
            return get("entity.guardian.ambient_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> guardianAttack() {
            return get("entity.guardian.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> guardianDeath() {
            return get("entity.guardian.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> guardianDeathLand() {
            return get("entity.guardian.death_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> guardianFlop() {
            return get("entity.guardian.flop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> guardianHurt() {
            return get("entity.guardian.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> guardianHurtLand() {
            return get("entity.guardian.hurt_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rabbitAmbient() {
            return get("entity.rabbit.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rabbitDeath() {
            return get("entity.rabbit.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rabbitHurt() {
            return get("entity.rabbit.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rabbitJump() {
            return get("entity.rabbit.jump");
        }

    }

    static class SoundsItemImpl extends Minecraft100PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> firechargeUse() {
            return get("item.firecharge.use");
        }

    }

    static class ParticlesImpl extends Minecraft172PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> blockMarker() {
            return get("block_marker");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> elderGuardian() {
            return get("elder_guardian");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> rain() {
            return get("rain");
        }

    }

    static class LootsBlockImpl extends Minecraft172PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaDoor() {
            return get("blocks/acacia_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaFence() {
            return get("blocks/acacia_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaFenceGate() {
            return get("blocks/acacia_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> andesite() {
            return get("blocks/andesite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchDoor() {
            return get("blocks/birch_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchFence() {
            return get("blocks/birch_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchFenceGate() {
            return get("blocks/birch_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledRedSandstone() {
            return get("blocks/chiseled_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> coarseDirt() {
            return get("blocks/coarse_dirt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cutRedSandstone() {
            return get("blocks/cut_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakDoor() {
            return get("blocks/dark_oak_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakFence() {
            return get("blocks/dark_oak_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakFenceGate() {
            return get("blocks/dark_oak_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkPrismarine() {
            return get("blocks/dark_prismarine");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> diorite() {
            return get("blocks/diorite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> granite() {
            return get("blocks/granite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ironTrapdoor() {
            return get("blocks/iron_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleDoor() {
            return get("blocks/jungle_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleFence() {
            return get("blocks/jungle_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleFenceGate() {
            return get("blocks/jungle_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedAndesite() {
            return get("blocks/polished_andesite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedDiorite() {
            return get("blocks/polished_diorite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedGranite() {
            return get("blocks/polished_granite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> prismarine() {
            return get("blocks/prismarine");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> prismarineBricks() {
            return get("blocks/prismarine_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redSandstone() {
            return get("blocks/red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redSandstoneSlab() {
            return get("blocks/red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redSandstoneStairs() {
            return get("blocks/red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> seaLantern() {
            return get("blocks/sea_lantern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothRedSandstone() {
            return get("blocks/smooth_red_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceDoor() {
            return get("blocks/spruce_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceFence() {
            return get("blocks/spruce_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceFenceGate() {
            return get("blocks/spruce_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> wetSponge() {
            return get("blocks/wet_sponge");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteBanner() {
            return get("blocks/white_banner");
        }

    }

    static class LootsEntityImpl extends Minecraft161PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> armorStand() {
            return get("entities/armor_stand");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endermite() {
            return get("entities/endermite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> guardian() {
            return get("entities/guardian");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> rabbit() {
            return get("entities/rabbit");
        }

    }

    static class BiomesImpl extends Minecraft172PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> erodedBadlands() {
            return get("eroded_badlands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> flowerForest() {
            return get("flower_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> iceSpikes() {
            return get("ice_spikes");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> oldGrowthBirchForest() {
            return get("old_growth_birch_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> oldGrowthSpruceTaiga() {
            return get("old_growth_spruce_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> sunflowerPlains() {
            return get("sunflower_plains");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> windsweptGravellyHills() {
            return get("windswept_gravelly_hills");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> windsweptSavanna() {
            return get("windswept_savanna");
        }

    }

    static class StructuresImpl extends Minecraft142PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> monument() {
            return get("monument");
        }

    }

    static class CommandsImpl extends Minecraft172PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> cloneCommand() {
            return get("clone");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> execute() {
            return get("execute");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> fill() {
            return get("fill");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> item() {
            return get("item");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> particle() {
            return get("particle");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> title() {
            return get("title");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> trigger() {
            return get("trigger");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> worldborder() {
            return get("worldborder");
        }

    }

    static class ShadersImpl extends Minecraft174PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> entityOutline() {
            return get("shaders/program/entity_outline");
        }

        @Override
        public @Nullable Resource<Shader> spider() {
            return get("shaders/program/spider");
        }

    }

    static class ImagesBlockImpl extends Minecraft172PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> coarseDirt() {
            return get("textures/block/coarse_dirt.png");
        }

        @Override
        public @Nullable Resource<Image> daylightDetectorInvertedTop() {
            return get("textures/block/daylight_detector_inverted_top.png");
        }

        @Override
        public @Nullable Resource<Image> doorAcaciaLower() {
            return get("textures/block/acacia_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doorAcaciaUpper() {
            return get("textures/block/acacia_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> doorBirchLower() {
            return get("textures/block/birch_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doorBirchUpper() {
            return get("textures/block/birch_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> doorDarkOakLower() {
            return get("textures/block/dark_oak_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doorDarkOakUpper() {
            return get("textures/block/dark_oak_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> doorJungleLower() {
            return get("textures/block/jungle_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doorJungleUpper() {
            return get("textures/block/jungle_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> doorSpruceLower() {
            return get("textures/block/spruce_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doorSpruceUpper() {
            return get("textures/block/spruce_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> ironTrapdoor() {
            return get("textures/block/iron_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> prismarineBricks() {
            return get("textures/block/prismarine_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> prismarineDark() {
            return get("textures/block/dark_prismarine.png");
        }

        @Override
        public @Nullable Resource<Image> prismarineRough() {
            return get("textures/block/prismarine.png");
        }

        @Override
        public @Nullable Resource<Image> redSandstoneBottom() {
            return get("textures/block/red_sandstone_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> redSandstoneCarved() {
            return get("textures/block/chiseled_red_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> redSandstoneNormal() {
            return get("textures/block/red_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> redSandstoneSmooth() {
            return get("textures/block/cut_red_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> redSandstoneTop() {
            return get("textures/block/red_sandstone_top.png");
        }

        @Override
        public @Nullable Resource<Image> seaLantern() {
            return get("textures/block/sea_lantern.png");
        }

        @Override
        public @Nullable Resource<Image> slime() {
            return get("textures/block/slime_block.png");
        }

        @Override
        public @Nullable Resource<Image> spongeWet() {
            return get("textures/block/wet_sponge.png");
        }

        @Override
        public @Nullable Resource<Image> stoneAndesite() {
            return get("textures/block/andesite.png");
        }

        @Override
        public @Nullable Resource<Image> stoneAndesiteSmooth() {
            return get("textures/block/polished_andesite.png");
        }

        @Override
        public @Nullable Resource<Image> stoneDiorite() {
            return get("textures/block/diorite.png");
        }

        @Override
        public @Nullable Resource<Image> stoneDioriteSmooth() {
            return get("textures/block/polished_diorite.png");
        }

        @Override
        public @Nullable Resource<Image> stoneGranite() {
            return get("textures/block/granite.png");
        }

        @Override
        public @Nullable Resource<Image> stoneGraniteSmooth() {
            return get("textures/block/polished_granite.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft161PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> alex() {
            return get("textures/entity/player/slim/alex.png");
        }

        @Override
        public @Nullable Resource<Image> armorstandWood() {
            return get("textures/entity/armorstand/wood.png");
        }

        @Override
        public @Nullable Resource<Image> bannerBase() {
            return get("textures/entity/banner/base.png");
        }

        @Override
        public @Nullable Resource<Image> bannerBorder() {
            return get("textures/entity/banner/border.png");
        }

        @Override
        public @Nullable Resource<Image> bannerBricks() {
            return get("textures/entity/banner/bricks.png");
        }

        @Override
        public @Nullable Resource<Image> bannerCircle() {
            return get("textures/entity/banner/circle.png");
        }

        @Override
        public @Nullable Resource<Image> bannerCreeper() {
            return get("textures/entity/banner/creeper.png");
        }

        @Override
        public @Nullable Resource<Image> bannerCross() {
            return get("textures/entity/banner/cross.png");
        }

        @Override
        public @Nullable Resource<Image> bannerCurlyBorder() {
            return get("textures/entity/banner/curly_border.png");
        }

        @Override
        public @Nullable Resource<Image> bannerDiagonalLeft() {
            return get("textures/entity/banner/diagonal_left.png");
        }

        @Override
        public @Nullable Resource<Image> bannerDiagonalRight() {
            return get("textures/entity/banner/diagonal_right.png");
        }

        @Override
        public @Nullable Resource<Image> bannerDiagonalUpLeft() {
            return get("textures/entity/banner/diagonal_up_left.png");
        }

        @Override
        public @Nullable Resource<Image> bannerDiagonalUpRight() {
            return get("textures/entity/banner/diagonal_up_right.png");
        }

        @Override
        public @Nullable Resource<Image> bannerFlower() {
            return get("textures/entity/banner/flower.png");
        }

        @Override
        public @Nullable Resource<Image> bannerGradient() {
            return get("textures/entity/banner/gradient.png");
        }

        @Override
        public @Nullable Resource<Image> bannerGradientUp() {
            return get("textures/entity/banner/gradient_up.png");
        }

        @Override
        public @Nullable Resource<Image> bannerHalfHorizontal() {
            return get("textures/entity/banner/half_horizontal.png");
        }

        @Override
        public @Nullable Resource<Image> bannerHalfHorizontalBottom() {
            return get("textures/entity/banner/half_horizontal_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> bannerHalfVertical() {
            return get("textures/entity/banner/half_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> bannerHalfVerticalRight() {
            return get("textures/entity/banner/half_vertical_right.png");
        }

        @Override
        public @Nullable Resource<Image> bannerMojang() {
            return get("textures/entity/banner/mojang.png");
        }

        @Override
        public @Nullable Resource<Image> bannerRhombus() {
            return get("textures/entity/banner/rhombus.png");
        }

        @Override
        public @Nullable Resource<Image> bannerSkull() {
            return get("textures/entity/banner/skull.png");
        }

        @Override
        public @Nullable Resource<Image> bannerSmallStripes() {
            return get("textures/entity/banner/small_stripes.png");
        }

        @Override
        public @Nullable Resource<Image> bannerSquareBottomLeft() {
            return get("textures/entity/banner/square_bottom_left.png");
        }

        @Override
        public @Nullable Resource<Image> bannerSquareBottomRight() {
            return get("textures/entity/banner/square_bottom_right.png");
        }

        @Override
        public @Nullable Resource<Image> bannerSquareTopLeft() {
            return get("textures/entity/banner/square_top_left.png");
        }

        @Override
        public @Nullable Resource<Image> bannerSquareTopRight() {
            return get("textures/entity/banner/square_top_right.png");
        }

        @Override
        public @Nullable Resource<Image> bannerStraightCross() {
            return get("textures/entity/banner/straight_cross.png");
        }

        @Override
        public @Nullable Resource<Image> bannerStripeBottom() {
            return get("textures/entity/banner/stripe_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> bannerStripeCenter() {
            return get("textures/entity/banner/stripe_center.png");
        }

        @Override
        public @Nullable Resource<Image> bannerStripeDownleft() {
            return get("textures/entity/banner/stripe_downleft.png");
        }

        @Override
        public @Nullable Resource<Image> bannerStripeDownright() {
            return get("textures/entity/banner/stripe_downright.png");
        }

        @Override
        public @Nullable Resource<Image> bannerStripeLeft() {
            return get("textures/entity/banner/stripe_left.png");
        }

        @Override
        public @Nullable Resource<Image> bannerStripeMiddle() {
            return get("textures/entity/banner/stripe_middle.png");
        }

        @Override
        public @Nullable Resource<Image> bannerStripeRight() {
            return get("textures/entity/banner/stripe_right.png");
        }

        @Override
        public @Nullable Resource<Image> bannerStripeTop() {
            return get("textures/entity/banner/stripe_top.png");
        }

        @Override
        public @Nullable Resource<Image> bannerTriangleBottom() {
            return get("textures/entity/banner/triangle_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> bannerTriangleTop() {
            return get("textures/entity/banner/triangle_top.png");
        }

        @Override
        public @Nullable Resource<Image> bannerTrianglesBottom() {
            return get("textures/entity/banner/triangles_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> bannerTrianglesTop() {
            return get("textures/entity/banner/triangles_top.png");
        }

        @Override
        public @Nullable Resource<Image> bannerBase2() {
            return get("textures/entity/banner_base.png");
        }

        @Override
        public @Nullable Resource<Image> endermite() {
            return get("textures/entity/endermite.png");
        }

        @Override
        public @Nullable Resource<Image> guardian() {
            return get("textures/entity/guardian.png");
        }

        @Override
        public @Nullable Resource<Image> guardianBeam() {
            return get("textures/entity/guardian_beam.png");
        }

        @Override
        public @Nullable Resource<Image> guardianElder() {
            return get("textures/entity/guardian_elder.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitBlack() {
            return get("textures/entity/rabbit/black.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitBrown() {
            return get("textures/entity/rabbit/brown.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitCaerbannog() {
            return get("textures/entity/rabbit/caerbannog.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitGold() {
            return get("textures/entity/rabbit/gold.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitSalt() {
            return get("textures/entity/rabbit/salt.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitToast() {
            return get("textures/entity/rabbit/toast.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitWhite() {
            return get("textures/entity/rabbit/white.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitWhiteSplotched() {
            return get("textures/entity/rabbit/white_splotched.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft174PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> presetsChaos() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> presetsDelight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> presetsDrought() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> presetsIsles() {
            return get("textures/gui/presets/isles.png");
        }

        @Override
        public @Nullable Resource<Image> presetsLuck() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> presetsMadness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> presetsWater() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> serverSelection() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spectatorWidgets() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft172PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bannerBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bannerOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> barrier() {
            return get("textures/item/barrier.png");
        }

        @Override
        public @Nullable Resource<Image> doorAcacia() {
            return get("textures/item/acacia_door.png");
        }

        @Override
        public @Nullable Resource<Image> doorBirch() {
            return get("textures/item/birch_door.png");
        }

        @Override
        public @Nullable Resource<Image> doorDarkOak() {
            return get("textures/item/dark_oak_door.png");
        }

        @Override
        public @Nullable Resource<Image> doorJungle() {
            return get("textures/item/jungle_door.png");
        }

        @Override
        public @Nullable Resource<Image> doorSpruce() {
            return get("textures/item/spruce_door.png");
        }

        @Override
        public @Nullable Resource<Image> muttonCooked() {
            return get("textures/item/cooked_mutton.png");
        }

        @Override
        public @Nullable Resource<Image> muttonRaw() {
            return get("textures/item/mutton.png");
        }

        @Override
        public @Nullable Resource<Image> prismarineCrystals() {
            return get("textures/item/prismarine_crystals.png");
        }

        @Override
        public @Nullable Resource<Image> prismarineShard() {
            return get("textures/item/prismarine_shard.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitCooked() {
            return get("textures/item/cooked_rabbit.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitFoot() {
            return get("textures/item/rabbit_foot.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitHide() {
            return get("textures/item/rabbit_hide.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitRaw() {
            return get("textures/item/rabbit.png");
        }

        @Override
        public @Nullable Resource<Image> rabbitStew() {
            return get("textures/item/rabbit_stew.png");
        }

        @Override
        public @Nullable Resource<Image> woodenArmorstand() {
            return get("textures/item/armor_stand.png");
        }

    }

    static class ImagesMiscImpl extends Minecraft161PlatformImpl.ImagesMiscImpl implements ImagesMisc {

        public ImagesMiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> forcefield() {
            return get("textures/misc/forcefield.png");
        }

        @Override
        public @Nullable Resource<Image> unknownServer() {
            return get("textures/misc/unknown_server.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft172PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaBark() {
            return get("models/block/acacia_wood.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorBottom() {
            return get("models/block/acacia_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorBottomRh() {
            return get("models/block/acacia_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorTop() {
            return get("models/block/acacia_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaDoorTopRh() {
            return get("models/block/acacia_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceGateClosed() {
            return get("models/block/acacia_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceGateOpen() {
            return get("models/block/acacia_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceInventory() {
            return get("models/block/acacia_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaFencePost() {
            return get("models/block/acacia_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaInnerStairs() {
            return get("models/block/acacia_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaLogSide() {
            return get("models/block/acacia_log.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaOuterStairs() {
            return get("models/block/acacia_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaWallGateClosed() {
            return get("models/block/acacia_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaWallGateOpen() {
            return get("models/block/acacia_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> activatorRailActiveFlat() {
            return get("models/block/activator_rail_on.json");
        }

        @Override
        public @Nullable Resource<Model> activatorRailActiveRaisedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> activatorRailActiveRaisedSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> activatorRailFlat() {
            return get("models/block/activator_rail.json");
        }

        @Override
        public @Nullable Resource<Model> activatorRailRaisedNe() {
            return get("models/block/activator_rail_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> activatorRailRaisedSw() {
            return get("models/block/activator_rail_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> andesite() {
            return get("models/block/andesite.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteSmooth() {
            return get("models/block/polished_andesite.json");
        }

        @Override
        public @Nullable Resource<Model> anvilSlightlyDamaged() {
            return get("models/block/chipped_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> anvilUndamaged() {
            return get("models/block/anvil.json");
        }

        @Override
        public @Nullable Resource<Model> anvilVeryDamaged() {
            return get("models/block/damaged_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> barsN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> barsNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> barsNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> barsNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> barsNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bedrockMirrored() {
            return get("models/block/bedrock_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> birchBark() {
            return get("models/block/birch_wood.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorBottom() {
            return get("models/block/birch_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorBottomRh() {
            return get("models/block/birch_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorTop() {
            return get("models/block/birch_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoorTopRh() {
            return get("models/block/birch_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> birchFenceGateClosed() {
            return get("models/block/birch_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> birchFenceGateOpen() {
            return get("models/block/birch_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> birchFenceInventory() {
            return get("models/block/birch_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> birchFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchFencePost() {
            return get("models/block/birch_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> birchInnerStairs() {
            return get("models/block/birch_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> birchLogSide() {
            return get("models/block/birch_log.json");
        }

        @Override
        public @Nullable Resource<Model> birchOuterStairs() {
            return get("models/block/birch_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> birchWallGateClosed() {
            return get("models/block/birch_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> birchWallGateOpen() {
            return get("models/block/birch_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> blackPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brewingStandBottles1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brewingStandBottles12() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brewingStandBottles123() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brewingStandBottles13() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brewingStandBottles2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brewingStandBottles23() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brewingStandBottles3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brewingStandEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brick() {
            return get("models/block/bricks.json");
        }

        @Override
        public @Nullable Resource<Model> brickInnerStairs() {
            return get("models/block/brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> brickOuterStairs() {
            return get("models/block/brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockC() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockCapAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockE() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockInsideAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockStem() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockStemAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlockW() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> button() {
            return get("models/block/button.json");
        }

        @Override
        public @Nullable Resource<Model> buttonInventory() {
            return get("models/block/button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> buttonPressed() {
            return get("models/block/button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> cakeSlice1() {
            return get("models/block/cake_slice1.json");
        }

        @Override
        public @Nullable Resource<Model> cakeSlice2() {
            return get("models/block/cake_slice2.json");
        }

        @Override
        public @Nullable Resource<Model> cakeSlice3() {
            return get("models/block/cake_slice3.json");
        }

        @Override
        public @Nullable Resource<Model> cakeSlice4() {
            return get("models/block/cake_slice4.json");
        }

        @Override
        public @Nullable Resource<Model> cakeSlice5() {
            return get("models/block/cake_slice5.json");
        }

        @Override
        public @Nullable Resource<Model> cakeSlice6() {
            return get("models/block/cake_slice6.json");
        }

        @Override
        public @Nullable Resource<Model> cakeUneaten() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpet() {
            return get("models/block/carpet.json");
        }

        @Override
        public @Nullable Resource<Model> carpetBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetCyan() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetGray() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetGreen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetLightBlue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetLime() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetMagenta() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetPurple() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetSilver() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carpetYellow() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> carrotsStage0() {
            return get("models/block/carrots_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> carrotsStage1() {
            return get("models/block/carrots_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> carrotsStage2() {
            return get("models/block/carrots_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> carrotsStage3() {
            return get("models/block/carrots_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> cauldronEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cauldronLevel1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cauldronLevel2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cauldronLevel3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> coarseDirt() {
            return get("models/block/coarse_dirt.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallInventory() {
            return get("models/block/cobblestone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallMossyInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallNsAbove() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallPost() {
            return get("models/block/cobblestone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> cocoaAge0S() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cocoaAge1S() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cocoaAge2S() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> columnSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> comparatorLit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> comparatorLitSubtract() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> comparatorUnlit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> comparatorUnlitSubtract() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crop() {
            return get("models/block/crop.json");
        }

        @Override
        public @Nullable Resource<Model> cross() {
            return get("models/block/cross.json");
        }

        @Override
        public @Nullable Resource<Model> cube() {
            return get("models/block/cube.json");
        }

        @Override
        public @Nullable Resource<Model> cubeAll() {
            return get("models/block/cube_all.json");
        }

        @Override
        public @Nullable Resource<Model> cubeBottomTop() {
            return get("models/block/cube_bottom_top.json");
        }

        @Override
        public @Nullable Resource<Model> cubeColumn() {
            return get("models/block/cube_column.json");
        }

        @Override
        public @Nullable Resource<Model> cubeMirrored() {
            return get("models/block/cube_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> cubeMirroredAll() {
            return get("models/block/cube_mirrored_all.json");
        }

        @Override
        public @Nullable Resource<Model> cubeTop() {
            return get("models/block/cube_top.json");
        }

        @Override
        public @Nullable Resource<Model> cyanPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> daisy() {
            return get("models/block/oxeye_daisy.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakBark() {
            return get("models/block/dark_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorBottom() {
            return get("models/block/dark_oak_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorBottomRh() {
            return get("models/block/dark_oak_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorTop() {
            return get("models/block/dark_oak_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoorTopRh() {
            return get("models/block/dark_oak_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceGateClosed() {
            return get("models/block/dark_oak_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceGateOpen() {
            return get("models/block/dark_oak_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceInventory() {
            return get("models/block/dark_oak_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakFencePost() {
            return get("models/block/dark_oak_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakInnerStairs() {
            return get("models/block/dark_oak_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakLogSide() {
            return get("models/block/dark_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakOuterStairs() {
            return get("models/block/dark_oak_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakWallGateClosed() {
            return get("models/block/dark_oak_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakWallGateOpen() {
            return get("models/block/dark_oak_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> daylightDetectorInverted() {
            return get("models/block/daylight_detector_inverted.json");
        }

        @Override
        public @Nullable Resource<Model> detectorRailFlat() {
            return get("models/block/detector_rail.json");
        }

        @Override
        public @Nullable Resource<Model> detectorRailPoweredFlat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> detectorRailPoweredRaisedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> detectorRailPoweredRaisedSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> detectorRailRaisedNe() {
            return get("models/block/detector_rail_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> detectorRailRaisedSw() {
            return get("models/block/detector_rail_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> diorite() {
            return get("models/block/diorite.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteSmooth() {
            return get("models/block/polished_diorite.json");
        }

        @Override
        public @Nullable Resource<Model> dispenserVertical() {
            return get("models/block/dispenser_vertical.json");
        }

        @Override
        public @Nullable Resource<Model> doorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> doorBottomRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> doorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> doorTopRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> doubleFernBottom() {
            return get("models/block/large_fern_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> doubleFernTop() {
            return get("models/block/large_fern_top.json");
        }

        @Override
        public @Nullable Resource<Model> doubleGrassBottom() {
            return get("models/block/tall_grass_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> doubleGrassTop() {
            return get("models/block/tall_grass_top.json");
        }

        @Override
        public @Nullable Resource<Model> doublePaeoniaBottom() {
            return get("models/block/peony_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> doublePaeoniaTop() {
            return get("models/block/peony_top.json");
        }

        @Override
        public @Nullable Resource<Model> doubleRoseBottom() {
            return get("models/block/rose_bush_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> doubleRoseTop() {
            return get("models/block/rose_bush_top.json");
        }

        @Override
        public @Nullable Resource<Model> doubleStone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> doubleStoneTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> doubleSunflowerBottom() {
            return get("models/block/sunflower_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> doubleSunflowerTop() {
            return get("models/block/sunflower_top.json");
        }

        @Override
        public @Nullable Resource<Model> doubleSyringaBottom() {
            return get("models/block/lilac_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> doubleSyringaTop() {
            return get("models/block/lilac_top.json");
        }

        @Override
        public @Nullable Resource<Model> dropperVertical() {
            return get("models/block/dropper_vertical.json");
        }

        @Override
        public @Nullable Resource<Model> enchantingTableBase() {
            return get("models/block/enchanting_table.json");
        }

        @Override
        public @Nullable Resource<Model> endPortalFrameEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> endPortalFrameFilled() {
            return get("models/block/end_portal_frame_filled.json");
        }

        @Override
        public @Nullable Resource<Model> farmlandDry() {
            return get("models/block/farmland.json");
        }

        @Override
        public @Nullable Resource<Model> farmlandMoist() {
            return get("models/block/farmland_moist.json");
        }

        @Override
        public @Nullable Resource<Model> fenceGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fenceGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fenceInventory() {
            return get("models/block/fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> fenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fencePost() {
            return get("models/block/fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> fireFloor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireFloorMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNAltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNFlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeAltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeFlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu1Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu1AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu1Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu1FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu2Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu2AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu2Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu2FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNeu2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsAltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsFlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseAltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseFlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu1Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu1AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu1Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu1FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu2Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu2AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu2Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu2FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNseu2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewAltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewFlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu1Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu1AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu1Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu1FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu2Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu2AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu2Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu2FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsewu2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu1Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu1AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu1Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu1FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu2Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu2AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu2Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu2FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNsu2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu1Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu1AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu1FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu2Alt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu2AltFlip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu2Flip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu2FlipMain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireNu2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireU1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireU1Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireU2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireU2Main() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotAllium() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotCactus() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotCross() {
            return get("models/block/flower_pot_cross.json");
        }

        @Override
        public @Nullable Resource<Model> flowerPotDaisy() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotDandelion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotDarkOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotDeadBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotFern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotHoustonia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotMushroomBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotMushroomRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotOrchid() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotRose() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotTulipOrange() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotTulipPink() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotTulipRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotTulipWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassBlack() {
            return get("models/block/black_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassBlue() {
            return get("models/block/blue_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassBrown() {
            return get("models/block/brown_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassCyan() {
            return get("models/block/cyan_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassGray() {
            return get("models/block/gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassGreen() {
            return get("models/block/green_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassLightBlue() {
            return get("models/block/light_blue_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassLime() {
            return get("models/block/lime_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassMagenta() {
            return get("models/block/magenta_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassOrange() {
            return get("models/block/orange_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPink() {
            return get("models/block/pink_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassPurple() {
            return get("models/block/purple_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassRed() {
            return get("models/block/red_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassSilver() {
            return get("models/block/light_gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassWhite() {
            return get("models/block/white_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassYellow() {
            return get("models/block/yellow_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> goldenRailActiveFlat() {
            return get("models/block/powered_rail_on.json");
        }

        @Override
        public @Nullable Resource<Model> goldenRailActiveRaisedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenRailActiveRaisedSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenRailFlat() {
            return get("models/block/powered_rail.json");
        }

        @Override
        public @Nullable Resource<Model> goldenRailRaisedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenRailRaisedSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> granite() {
            return get("models/block/granite.json");
        }

        @Override
        public @Nullable Resource<Model> graniteSmooth() {
            return get("models/block/polished_granite.json");
        }

        @Override
        public @Nullable Resource<Model> grass() {
            return get("models/block/grass_block.json");
        }

        @Override
        public @Nullable Resource<Model> grassNormal() {
            return get("models/block/grass_block.json");
        }

        @Override
        public @Nullable Resource<Model> grassSnowed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabCobblestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabDarkOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabNetherBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabQuartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabRedSandstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabSandstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabStone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> halfSlabStoneBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> hardenedClay() {
            return get("models/block/terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayBlack() {
            return get("models/block/black_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayBlue() {
            return get("models/block/blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayBrown() {
            return get("models/block/brown_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayCyan() {
            return get("models/block/cyan_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayGray() {
            return get("models/block/gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayGreen() {
            return get("models/block/green_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayLightBlue() {
            return get("models/block/light_blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayLime() {
            return get("models/block/lime_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayMagenta() {
            return get("models/block/magenta_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayOrange() {
            return get("models/block/orange_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayPink() {
            return get("models/block/pink_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayPurple() {
            return get("models/block/purple_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayRed() {
            return get("models/block/red_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClaySilver() {
            return get("models/block/light_gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayWhite() {
            return get("models/block/white_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClayYellow() {
            return get("models/block/yellow_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hay() {
            return get("models/block/hay_block.json");
        }

        @Override
        public @Nullable Resource<Model> haySide() {
            return get("models/block/hay_block_horizontal.json");
        }

        @Override
        public @Nullable Resource<Model> heavyPressurePlateDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> heavyPressurePlateInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> heavyPressurePlateUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> hopperDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> hopperSide() {
            return get("models/block/hopper_side.json");
        }

        @Override
        public @Nullable Resource<Model> houstonia() {
            return get("models/block/azure_bluet.json");
        }

        @Override
        public @Nullable Resource<Model> innerStairs() {
            return get("models/block/inner_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorBottom() {
            return get("models/block/iron_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorBottomRh() {
            return get("models/block/iron_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorTop() {
            return get("models/block/iron_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoorTopRh() {
            return get("models/block/iron_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> ironTrapdoorBottom() {
            return get("models/block/iron_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> ironTrapdoorOpen() {
            return get("models/block/iron_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> ironTrapdoorTop() {
            return get("models/block/iron_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> itemFrame() {
            return get("models/block/item_frame.json");
        }

        @Override
        public @Nullable Resource<Model> itemFrameMap() {
            return get("models/block/item_frame_map.json");
        }

        @Override
        public @Nullable Resource<Model> jungleBark() {
            return get("models/block/jungle_wood.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorBottom() {
            return get("models/block/jungle_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorBottomRh() {
            return get("models/block/jungle_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorTop() {
            return get("models/block/jungle_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoorTopRh() {
            return get("models/block/jungle_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> jungleFenceGateClosed() {
            return get("models/block/jungle_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> jungleFenceGateOpen() {
            return get("models/block/jungle_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> jungleFenceInventory() {
            return get("models/block/jungle_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> jungleFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleFencePost() {
            return get("models/block/jungle_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> jungleInnerStairs() {
            return get("models/block/jungle_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> jungleLogSide() {
            return get("models/block/jungle_log.json");
        }

        @Override
        public @Nullable Resource<Model> jungleOuterStairs() {
            return get("models/block/jungle_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> jungleWallGateClosed() {
            return get("models/block/jungle_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> jungleWallGateOpen() {
            return get("models/block/jungle_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> leaves() {
            return get("models/block/leaves.json");
        }

        @Override
        public @Nullable Resource<Model> leverOff() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightPressurePlateDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightPressurePlateInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightPressurePlateUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> litFurnace() {
            return get("models/block/furnace_on.json");
        }

        @Override
        public @Nullable Resource<Model> litPumpkin() {
            return get("models/block/jack_o_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> litRedstoneLamp() {
            return get("models/block/redstone_lamp_on.json");
        }

        @Override
        public @Nullable Resource<Model> litRedstoneOre() {
            return get("models/block/redstone_ore.json");
        }

        @Override
        public @Nullable Resource<Model> litRedstoneTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> litRedstoneTorchWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> melonStemFruit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> melonStemGrowth0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> melonStemGrowth1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> melonStemGrowth2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> melonStemGrowth3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> melonStemGrowth4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> melonStemGrowth5() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> melonStemGrowth6() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> melonStemGrowth7() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mobSpawnerCage() {
            return get("models/block/spawner.json");
        }

        @Override
        public @Nullable Resource<Model> mossyWallN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mossyWallNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mossyWallNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mossyWallNsAbove() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mossyWallNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mossyWallNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mossyWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netherBrick() {
            return get("models/block/nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickFenceInventory() {
            return get("models/block/nether_brick_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netherBrickFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netherBrickFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netherBrickFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netherBrickFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netherBrickFencePost() {
            return get("models/block/nether_brick_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickInnerStairs() {
            return get("models/block/nether_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickOuterStairs() {
            return get("models/block/nether_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> netherWartStage0() {
            return get("models/block/nether_wart_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> netherWartStage1() {
            return get("models/block/nether_wart_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> netherWartStage2() {
            return get("models/block/nether_wart_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> normalRailCurved() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> normalRailFlat() {
            return get("models/block/rail.json");
        }

        @Override
        public @Nullable Resource<Model> normalRailRaisedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> normalRailRaisedSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> normalTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> normalTorchWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> noteblock() {
            return get("models/block/note_block.json");
        }

        @Override
        public @Nullable Resource<Model> oakBark() {
            return get("models/block/oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> oakFenceGateClosed() {
            return get("models/block/oak_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> oakFenceGateOpen() {
            return get("models/block/oak_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> oakFenceInventory() {
            return get("models/block/oak_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> oakFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakFencePost() {
            return get("models/block/oak_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> oakInnerStairs() {
            return get("models/block/oak_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> oakLogSide() {
            return get("models/block/oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> oakOuterStairs() {
            return get("models/block/oak_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> oakWallGateClosed() {
            return get("models/block/oak_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> oakWallGateOpen() {
            return get("models/block/oak_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> orangePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orchid() {
            return get("models/block/blue_orchid.json");
        }

        @Override
        public @Nullable Resource<Model> orientable() {
            return get("models/block/orientable.json");
        }

        @Override
        public @Nullable Resource<Model> orientableVertical() {
            return get("models/block/orientable_vertical.json");
        }

        @Override
        public @Nullable Resource<Model> outerStairs() {
            return get("models/block/outer_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> paneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pistonExtended() {
            return get("models/block/piston_extended.json");
        }

        @Override
        public @Nullable Resource<Model> pistonExtendedNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pistonHeadNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pistonHeadShort() {
            return get("models/block/piston_head_short.json");
        }

        @Override
        public @Nullable Resource<Model> pistonHeadShortNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pistonHeadShortSticky() {
            return get("models/block/piston_head_short_sticky.json");
        }

        @Override
        public @Nullable Resource<Model> pistonHeadSticky() {
            return get("models/block/piston_head_sticky.json");
        }

        @Override
        public @Nullable Resource<Model> pistonInventoryNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pistonInventorySticky() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pistonNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> portalEw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> portalNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> potatoesStage0() {
            return get("models/block/potatoes_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> potatoesStage1() {
            return get("models/block/potatoes_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> potatoesStage2() {
            return get("models/block/potatoes_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> potatoesStage3() {
            return get("models/block/potatoes_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> pressurePlateDown() {
            return get("models/block/pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> pressurePlateInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pressurePlateUp() {
            return get("models/block/pressure_plate_up.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineBricks() {
            return get("models/block/prismarine_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineDark() {
            return get("models/block/dark_prismarine.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineRough() {
            return get("models/block/prismarine.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkin() {
            return get("models/block/pumpkin.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemFruit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemGrowth0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemGrowth1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemGrowth2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemGrowth3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemGrowth4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemGrowth5() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemGrowth6() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pumpkinStemGrowth7() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> quartzChiseled() {
            return get("models/block/chiseled_quartz_block.json");
        }

        @Override
        public @Nullable Resource<Model> quartzInnerStairs() {
            return get("models/block/quartz_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> quartzLines() {
            return get("models/block/quartz_pillar.json");
        }

        @Override
        public @Nullable Resource<Model> quartzNormal() {
            return get("models/block/quartz_block.json");
        }

        @Override
        public @Nullable Resource<Model> quartzOre() {
            return get("models/block/nether_quartz_ore.json");
        }

        @Override
        public @Nullable Resource<Model> quartzOuterStairs() {
            return get("models/block/quartz_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> quartzTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> railCurved() {
            return get("models/block/rail_curved.json");
        }

        @Override
        public @Nullable Resource<Model> railFlat() {
            return get("models/block/rail_flat.json");
        }

        @Override
        public @Nullable Resource<Model> railRaisedNe() {
            return get("models/block/rail_raised_ne.json");
        }

        @Override
        public @Nullable Resource<Model> railRaisedSw() {
            return get("models/block/rail_raised_sw.json");
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockC() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockCapAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockE() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockInsideAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockStem() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockStemAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlockW() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redSandstoneAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redSandstoneChiseled() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redSandstoneInnerStairs() {
            return get("models/block/red_sandstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redSandstoneOuterStairs() {
            return get("models/block/red_sandstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redSandstoneStairs() {
            return get("models/block/red_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneNone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneNsue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneNue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneNuse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneNusue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUeuw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUne() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUns() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnsue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnsuew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnus() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnuse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnusew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnusue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnusueuw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUnusuew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> reeds() {
            return get("models/block/sugar_cane.json");
        }

        @Override
        public @Nullable Resource<Model> repeater1tick() {
            return get("models/block/repeater_1tick.json");
        }

        @Override
        public @Nullable Resource<Model> repeater2tick() {
            return get("models/block/repeater_2tick.json");
        }

        @Override
        public @Nullable Resource<Model> repeater3tick() {
            return get("models/block/repeater_3tick.json");
        }

        @Override
        public @Nullable Resource<Model> repeater4tick() {
            return get("models/block/repeater_4tick.json");
        }

        @Override
        public @Nullable Resource<Model> repeaterLocked1tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterLocked2tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterLocked3tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterLocked4tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterOn1tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterOn2tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterOn3tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterOn4tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterOnLocked1tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterOnLocked2tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterOnLocked3tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeaterOnLocked4tick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sandstoneAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sandstoneChiseled() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sandstoneInnerStairs() {
            return get("models/block/sandstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sandstoneOuterStairs() {
            return get("models/block/sandstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneSmooth() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> seaLantern() {
            return get("models/block/sea_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> silverPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverWool() {
            return get("models/block/light_gray_wool.json");
        }

        @Override
        public @Nullable Resource<Model> slime() {
            return get("models/block/slime_block.json");
        }

        @Override
        public @Nullable Resource<Model> snowHeight10() {
            return get("models/block/snow_height10.json");
        }

        @Override
        public @Nullable Resource<Model> snowHeight12() {
            return get("models/block/snow_height12.json");
        }

        @Override
        public @Nullable Resource<Model> snowHeight14() {
            return get("models/block/snow_height14.json");
        }

        @Override
        public @Nullable Resource<Model> snowHeight2() {
            return get("models/block/snow_height2.json");
        }

        @Override
        public @Nullable Resource<Model> snowHeight4() {
            return get("models/block/snow_height4.json");
        }

        @Override
        public @Nullable Resource<Model> snowHeight6() {
            return get("models/block/snow_height6.json");
        }

        @Override
        public @Nullable Resource<Model> snowHeight8() {
            return get("models/block/snow_height8.json");
        }

        @Override
        public @Nullable Resource<Model> spongeWet() {
            return get("models/block/wet_sponge.json");
        }

        @Override
        public @Nullable Resource<Model> spruceBark() {
            return get("models/block/spruce_wood.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorBottom() {
            return get("models/block/spruce_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorBottomRh() {
            return get("models/block/spruce_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorTop() {
            return get("models/block/spruce_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoorTopRh() {
            return get("models/block/spruce_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> spruceFenceGateClosed() {
            return get("models/block/spruce_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> spruceFenceGateOpen() {
            return get("models/block/spruce_fence_gate_open.json");
        }

        @Override
        public @Nullable Resource<Model> spruceFenceInventory() {
            return get("models/block/spruce_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> spruceFenceN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceFenceNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceFenceNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceFenceNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceFenceNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceFencePost() {
            return get("models/block/spruce_fence_post.json");
        }

        @Override
        public @Nullable Resource<Model> spruceInnerStairs() {
            return get("models/block/spruce_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> spruceLogSide() {
            return get("models/block/spruce_log.json");
        }

        @Override
        public @Nullable Resource<Model> spruceOuterStairs() {
            return get("models/block/spruce_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> spruceWallGateClosed() {
            return get("models/block/spruce_fence_gate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> spruceWallGateOpen() {
            return get("models/block/spruce_fence_gate_wall_open.json");
        }

        @Override
        public @Nullable Resource<Model> stairs() {
            return get("models/block/stairs.json");
        }

        @Override
        public @Nullable Resource<Model> stemFruit() {
            return get("models/block/stem_fruit.json");
        }

        @Override
        public @Nullable Resource<Model> stemGrowth0() {
            return get("models/block/stem_growth0.json");
        }

        @Override
        public @Nullable Resource<Model> stemGrowth1() {
            return get("models/block/stem_growth1.json");
        }

        @Override
        public @Nullable Resource<Model> stemGrowth2() {
            return get("models/block/stem_growth2.json");
        }

        @Override
        public @Nullable Resource<Model> stemGrowth3() {
            return get("models/block/stem_growth3.json");
        }

        @Override
        public @Nullable Resource<Model> stemGrowth4() {
            return get("models/block/stem_growth4.json");
        }

        @Override
        public @Nullable Resource<Model> stemGrowth5() {
            return get("models/block/stem_growth5.json");
        }

        @Override
        public @Nullable Resource<Model> stemGrowth6() {
            return get("models/block/stem_growth6.json");
        }

        @Override
        public @Nullable Resource<Model> stemGrowth7() {
            return get("models/block/stem_growth7.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickInnerStairs() {
            return get("models/block/stone_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickOuterStairs() {
            return get("models/block/stone_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> stoneButtonInventory() {
            return get("models/block/stone_button_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> stoneButtonPressed() {
            return get("models/block/stone_button_pressed.json");
        }

        @Override
        public @Nullable Resource<Model> stoneInnerStairs() {
            return get("models/block/stone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> stoneMirrored() {
            return get("models/block/stone_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> stoneOuterStairs() {
            return get("models/block/stone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> stonePressurePlateDown() {
            return get("models/block/stone_pressure_plate_down.json");
        }

        @Override
        public @Nullable Resource<Model> stonePressurePlateInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> stonePressurePlateUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> stoneStairs() {
            return get("models/block/stone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> stonebrickChiseled() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> stonebrickCracked() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> stonebrickMossy() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> stonebrickNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tallgrass() {
            return get("models/block/short_grass.json");
        }

        @Override
        public @Nullable Resource<Model> torchWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> trapdoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> trapdoorOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> trapdoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireAttachedN() {
            return get("models/block/tripwire_attached_n.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireAttachedNe() {
            return get("models/block/tripwire_attached_ne.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireAttachedNs() {
            return get("models/block/tripwire_attached_ns.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireAttachedNse() {
            return get("models/block/tripwire_attached_nse.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireAttachedNsew() {
            return get("models/block/tripwire_attached_nsew.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireAttachedSuspendedN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireAttachedSuspendedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireAttachedSuspendedNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireAttachedSuspendedNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireAttachedSuspendedNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireHookAttached() {
            return get("models/block/tripwire_hook_attached.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireHookAttachedPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireHookAttachedSuspended() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireHookAttachedSuspendedPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireHookPowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireN() {
            return get("models/block/tripwire_n.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireNe() {
            return get("models/block/tripwire_ne.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireNs() {
            return get("models/block/tripwire_ns.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireNse() {
            return get("models/block/tripwire_nse.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireNsew() {
            return get("models/block/tripwire_nsew.json");
        }

        @Override
        public @Nullable Resource<Model> tripwireSuspendedN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireSuspendedNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireSuspendedNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireSuspendedNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tripwireSuspendedNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> unlitRedstoneLamp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> unlitRedstoneTorch() {
            return get("models/block/redstone_torch_off.json");
        }

        @Override
        public @Nullable Resource<Model> unlitRedstoneTorchWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabCobblestone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabDarkOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabNetherBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabQuartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabRedSandstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabSandstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabStone() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> upperSlabStoneBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vine1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vine1u() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vine2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vine2Opposite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vine2u() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vine2uOpposite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vine3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vine3u() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vine4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vine4u() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> vineU() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wallGateClosed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wallGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wallInventory() {
            return get("models/block/wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> wallN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wallNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wallNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wallNsAbove() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wallNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wallNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> waterlily() {
            return get("models/block/lily_pad.json");
        }

        @Override
        public @Nullable Resource<Model> web() {
            return get("models/block/cobweb.json");
        }

        @Override
        public @Nullable Resource<Model> wheatStage0() {
            return get("models/block/wheat_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> wheatStage1() {
            return get("models/block/wheat_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> wheatStage2() {
            return get("models/block/wheat_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> wheatStage3() {
            return get("models/block/wheat_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> wheatStage4() {
            return get("models/block/wheat_stage4.json");
        }

        @Override
        public @Nullable Resource<Model> wheatStage5() {
            return get("models/block/wheat_stage5.json");
        }

        @Override
        public @Nullable Resource<Model> wheatStage6() {
            return get("models/block/wheat_stage6.json");
        }

        @Override
        public @Nullable Resource<Model> wheatStage7() {
            return get("models/block/wheat_stage7.json");
        }

        @Override
        public @Nullable Resource<Model> whitePaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneNsew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenButton() {
            return get("models/block/oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> woodenButtonInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenButtonPressed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenDoorBottomRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenDoorTopRh() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenPressurePlateDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenPressurePlateInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenPressurePlateUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenTrapdoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenTrapdoorOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenTrapdoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneN() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneNe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneNs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneNse() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneNsew() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft172PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaDoor() {
            return get("models/item/acacia_door.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaFence() {
            return get("models/item/acacia_fence.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceGate() {
            return get("models/item/acacia_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> andesite() {
            return get("models/item/andesite.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteSmooth() {
            return get("models/item/polished_andesite.json");
        }

        @Override
        public @Nullable Resource<Model> anvilIntact() {
            return get("models/item/anvil.json");
        }

        @Override
        public @Nullable Resource<Model> anvilSlightlyDamaged() {
            return get("models/item/chipped_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> anvilVeryDamaged() {
            return get("models/item/damaged_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> armorStand() {
            return get("models/item/armor_stand.json");
        }

        @Override
        public @Nullable Resource<Model> banner() {
            return get("models/item/black_banner.json");
        }

        @Override
        public @Nullable Resource<Model> barrier() {
            return get("models/item/barrier.json");
        }

        @Override
        public @Nullable Resource<Model> bed() {
            return get("models/item/red_bed.json");
        }

        @Override
        public @Nullable Resource<Model> birchDoor() {
            return get("models/item/birch_door.json");
        }

        @Override
        public @Nullable Resource<Model> birchFence() {
            return get("models/item/birch_fence.json");
        }

        @Override
        public @Nullable Resource<Model> birchFenceGate() {
            return get("models/item/birch_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> blackStainedHardenedClay() {
            return get("models/item/black_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blueStainedHardenedClay() {
            return get("models/item/blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> boat() {
            return get("models/item/oak_boat.json");
        }

        @Override
        public @Nullable Resource<Model> bottleDrinkable() {
            return get("models/item/potion.json");
        }

        @Override
        public @Nullable Resource<Model> bottleSplash() {
            return get("models/item/splash_potion.json");
        }

        @Override
        public @Nullable Resource<Model> bowPulling0() {
            return get("models/item/bow_pulling_0.json");
        }

        @Override
        public @Nullable Resource<Model> bowPulling1() {
            return get("models/item/bow_pulling_1.json");
        }

        @Override
        public @Nullable Resource<Model> bowPulling2() {
            return get("models/item/bow_pulling_2.json");
        }

        @Override
        public @Nullable Resource<Model> brickBlock() {
            return get("models/item/bricks.json");
        }

        @Override
        public @Nullable Resource<Model> brownStainedHardenedClay() {
            return get("models/item/brown_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledBrickMonsterEgg() {
            return get("models/item/infested_chiseled_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledRedSandstone() {
            return get("models/item/chiseled_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledStonebrick() {
            return get("models/item/chiseled_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> clownfish() {
            return get("models/item/tropical_fish.json");
        }

        @Override
        public @Nullable Resource<Model> coarseDirt() {
            return get("models/item/coarse_dirt.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneMonsterEgg() {
            return get("models/item/infested_cobblestone.json");
        }

        @Override
        public @Nullable Resource<Model> cookedMutton() {
            return get("models/item/cooked_mutton.json");
        }

        @Override
        public @Nullable Resource<Model> cookedRabbit() {
            return get("models/item/cooked_rabbit.json");
        }

        @Override
        public @Nullable Resource<Model> crackedBrickMonsterEgg() {
            return get("models/item/infested_cracked_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> crackedStonebrick() {
            return get("models/item/cracked_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> cyanStainedHardenedClay() {
            return get("models/item/cyan_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakDoor() {
            return get("models/item/dark_oak_door.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakFence() {
            return get("models/item/dark_oak_fence.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceGate() {
            return get("models/item/dark_oak_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> darkPrismarine() {
            return get("models/item/dark_prismarine.json");
        }

        @Override
        public @Nullable Resource<Model> diorite() {
            return get("models/item/diorite.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteSmooth() {
            return get("models/item/polished_diorite.json");
        }

        @Override
        public @Nullable Resource<Model> doubleFern() {
            return get("models/item/large_fern.json");
        }

        @Override
        public @Nullable Resource<Model> doubleGrass() {
            return get("models/item/tall_grass.json");
        }

        @Override
        public @Nullable Resource<Model> doubleRose() {
            return get("models/item/rose_bush.json");
        }

        @Override
        public @Nullable Resource<Model> dyeBlack() {
            return get("models/item/ink_sac.json");
        }

        @Override
        public @Nullable Resource<Model> dyeBlue() {
            return get("models/item/lapis_lazuli.json");
        }

        @Override
        public @Nullable Resource<Model> dyeBrown() {
            return get("models/item/cocoa_beans.json");
        }

        @Override
        public @Nullable Resource<Model> dyeCyan() {
            return get("models/item/cyan_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyeGray() {
            return get("models/item/gray_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyeGreen() {
            return get("models/item/green_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyeLightBlue() {
            return get("models/item/light_blue_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyeLime() {
            return get("models/item/lime_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyeMagenta() {
            return get("models/item/magenta_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyeOrange() {
            return get("models/item/orange_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyePink() {
            return get("models/item/pink_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyePurple() {
            return get("models/item/purple_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyeRed() {
            return get("models/item/red_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyeSilver() {
            return get("models/item/light_gray_dye.json");
        }

        @Override
        public @Nullable Resource<Model> dyeWhite() {
            return get("models/item/bone_meal.json");
        }

        @Override
        public @Nullable Resource<Model> dyeYellow() {
            return get("models/item/yellow_dye.json");
        }

        @Override
        public @Nullable Resource<Model> fireworkCharge() {
            return get("models/item/firework_star.json");
        }

        @Override
        public @Nullable Resource<Model> fireworks() {
            return get("models/item/firework_rocket.json");
        }

        @Override
        public @Nullable Resource<Model> fishingRodCast() {
            return get("models/item/fishing_rod_cast.json");
        }

        @Override
        public @Nullable Resource<Model> goldenRail() {
            return get("models/item/powered_rail.json");
        }

        @Override
        public @Nullable Resource<Model> granite() {
            return get("models/item/granite.json");
        }

        @Override
        public @Nullable Resource<Model> graniteSmooth() {
            return get("models/item/polished_granite.json");
        }

        @Override
        public @Nullable Resource<Model> grass() {
            return get("models/item/grass_block.json");
        }

        @Override
        public @Nullable Resource<Model> grayStainedHardenedClay() {
            return get("models/item/gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> greenStainedHardenedClay() {
            return get("models/item/green_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hardenedClay() {
            return get("models/item/terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> houstonia() {
            return get("models/item/azure_bluet.json");
        }

        @Override
        public @Nullable Resource<Model> ironTrapdoor() {
            return get("models/item/iron_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> jungleDoor() {
            return get("models/item/jungle_door.json");
        }

        @Override
        public @Nullable Resource<Model> jungleFence() {
            return get("models/item/jungle_fence.json");
        }

        @Override
        public @Nullable Resource<Model> jungleFenceGate() {
            return get("models/item/jungle_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueStainedHardenedClay() {
            return get("models/item/light_blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> limeStainedHardenedClay() {
            return get("models/item/lime_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> litFurnace() {
            return get("models/item/furnace.json");
        }

        @Override
        public @Nullable Resource<Model> litPumpkin() {
            return get("models/item/jack_o_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> magentaStainedHardenedClay() {
            return get("models/item/magenta_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> melonBlock() {
            return get("models/item/melon.json");
        }

        @Override
        public @Nullable Resource<Model> mobSpawner() {
            return get("models/item/spawner.json");
        }

        @Override
        public @Nullable Resource<Model> mossyBrickMonsterEgg() {
            return get("models/item/infested_mossy_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStonebrick() {
            return get("models/item/mossy_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> mutton() {
            return get("models/item/mutton.json");
        }

        @Override
        public @Nullable Resource<Model> netherbrick() {
            return get("models/item/nether_brick.json");
        }

        @Override
        public @Nullable Resource<Model> noteblock() {
            return get("models/item/note_block.json");
        }

        @Override
        public @Nullable Resource<Model> oldWoodSlab() {
            return get("models/item/petrified_oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> orangeStainedHardenedClay() {
            return get("models/item/orange_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> paeonia() {
            return get("models/item/peony.json");
        }

        @Override
        public @Nullable Resource<Model> pinkStainedHardenedClay() {
            return get("models/item/pink_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> prismarine() {
            return get("models/item/prismarine.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineBricks() {
            return get("models/item/prismarine_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineCrystals() {
            return get("models/item/prismarine_crystals.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineShard() {
            return get("models/item/prismarine_shard.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkin() {
            return get("models/item/pumpkin.json");
        }

        @Override
        public @Nullable Resource<Model> purpleStainedHardenedClay() {
            return get("models/item/purple_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> quartzColumn() {
            return get("models/item/quartz_pillar.json");
        }

        @Override
        public @Nullable Resource<Model> quartzOre() {
            return get("models/item/nether_quartz_ore.json");
        }

        @Override
        public @Nullable Resource<Model> rabbit() {
            return get("models/item/rabbit.json");
        }

        @Override
        public @Nullable Resource<Model> rabbitFoot() {
            return get("models/item/rabbit_foot.json");
        }

        @Override
        public @Nullable Resource<Model> rabbitHide() {
            return get("models/item/rabbit_hide.json");
        }

        @Override
        public @Nullable Resource<Model> rabbitStew() {
            return get("models/item/rabbit_stew.json");
        }

        @Override
        public @Nullable Resource<Model> record11() {
            return get("models/item/music_disc_11.json");
        }

        @Override
        public @Nullable Resource<Model> record13() {
            return get("models/item/music_disc_13.json");
        }

        @Override
        public @Nullable Resource<Model> recordBlocks() {
            return get("models/item/music_disc_blocks.json");
        }

        @Override
        public @Nullable Resource<Model> recordCat() {
            return get("models/item/music_disc_cat.json");
        }

        @Override
        public @Nullable Resource<Model> recordChirp() {
            return get("models/item/music_disc_chirp.json");
        }

        @Override
        public @Nullable Resource<Model> recordFar() {
            return get("models/item/music_disc_far.json");
        }

        @Override
        public @Nullable Resource<Model> recordMall() {
            return get("models/item/music_disc_mall.json");
        }

        @Override
        public @Nullable Resource<Model> recordMellohi() {
            return get("models/item/music_disc_mellohi.json");
        }

        @Override
        public @Nullable Resource<Model> recordStal() {
            return get("models/item/music_disc_stal.json");
        }

        @Override
        public @Nullable Resource<Model> recordStrad() {
            return get("models/item/music_disc_strad.json");
        }

        @Override
        public @Nullable Resource<Model> recordWait() {
            return get("models/item/music_disc_wait.json");
        }

        @Override
        public @Nullable Resource<Model> recordWard() {
            return get("models/item/music_disc_ward.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstone() {
            return get("models/item/red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneSlab() {
            return get("models/item/red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneStairs() {
            return get("models/item/red_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> redStainedHardenedClay() {
            return get("models/item/red_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> reeds() {
            return get("models/item/sugar_cane.json");
        }

        @Override
        public @Nullable Resource<Model> seaLantern() {
            return get("models/item/sea_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> sign() {
            return get("models/item/oak_sign.json");
        }

        @Override
        public @Nullable Resource<Model> silverCarpet() {
            return get("models/item/light_gray_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> silverStainedGlass() {
            return get("models/item/light_gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> silverStainedGlassPane() {
            return get("models/item/light_gray_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> silverStainedHardenedClay() {
            return get("models/item/light_gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> silverWool() {
            return get("models/item/light_gray_wool.json");
        }

        @Override
        public @Nullable Resource<Model> skullChar() {
            return get("models/item/player_head.json");
        }

        @Override
        public @Nullable Resource<Model> skullCreeper() {
            return get("models/item/creeper_head.json");
        }

        @Override
        public @Nullable Resource<Model> skullSkeleton() {
            return get("models/item/skeleton_skull.json");
        }

        @Override
        public @Nullable Resource<Model> skullWither() {
            return get("models/item/wither_skeleton_skull.json");
        }

        @Override
        public @Nullable Resource<Model> skullZombie() {
            return get("models/item/zombie_head.json");
        }

        @Override
        public @Nullable Resource<Model> slime() {
            return get("models/item/slime_block.json");
        }

        @Override
        public @Nullable Resource<Model> smoothRedSandstone() {
            return get("models/item/smooth_red_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> smoothSandstone() {
            return get("models/item/smooth_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> snowLayer() {
            return get("models/item/snow.json");
        }

        @Override
        public @Nullable Resource<Model> spawnEgg() {
            return get("models/item/wither_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> speckledMelon() {
            return get("models/item/glistering_melon_slice.json");
        }

        @Override
        public @Nullable Resource<Model> spongeWet() {
            return get("models/item/wet_sponge.json");
        }

        @Override
        public @Nullable Resource<Model> spruceDoor() {
            return get("models/item/spruce_door.json");
        }

        @Override
        public @Nullable Resource<Model> spruceFence() {
            return get("models/item/spruce_fence.json");
        }

        @Override
        public @Nullable Resource<Model> spruceFenceGate() {
            return get("models/item/spruce_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickMonsterEgg() {
            return get("models/item/infested_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> stoneMonsterEgg() {
            return get("models/item/infested_stone.json");
        }

        @Override
        public @Nullable Resource<Model> stoneSlab() {
            return get("models/item/stone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> stoneStairs() {
            return get("models/item/stone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> stonebrick() {
            return get("models/item/stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> syringa() {
            return get("models/item/lilac.json");
        }

        @Override
        public @Nullable Resource<Model> trapdoor() {
            return get("models/item/oak_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> waterlily() {
            return get("models/item/lily_pad.json");
        }

        @Override
        public @Nullable Resource<Model> web() {
            return get("models/item/cobweb.json");
        }

        @Override
        public @Nullable Resource<Model> whiteStainedHardenedClay() {
            return get("models/item/white_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> woodOldSlab() {
            return get("models/item/petrified_oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> woodenButton() {
            return get("models/item/oak_button.json");
        }

        @Override
        public @Nullable Resource<Model> woodenPressurePlate() {
            return get("models/item/oak_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> yellowStainedHardenedClay() {
            return get("models/item/yellow_terracotta.json");
        }

    }

    static class LanguagesImpl extends Minecraft1710PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> seNo() {
            return get("lang/se_no.json");
        }

    }

    static class RenderLayersImpl extends Minecraft100PlatformImpl.RenderLayersImpl implements RenderLayers {

        public RenderLayersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.RenderLayer> cutoutMipped() {
            return this.nexo.createKey("minecraft", "cutout_mipped");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> solid() {
            return this.nexo.createKey("minecraft", "solid");
        }

    }

    static class ModelTransformsImpl implements ModelTransforms {

        protected final @NotNull NexoMinecraft nexo;

        public ModelTransformsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> firstperson() {
            return this.nexo.createKey("minecraft", "firstperson_righthand");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> fixed() {
            return this.nexo.createKey("minecraft", "fixed");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> gui() {
            return this.nexo.createKey("minecraft", "gui");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> thirdperson() {
            return this.nexo.createKey("minecraft", "thirdperson_righthand");
        }

    }

}
