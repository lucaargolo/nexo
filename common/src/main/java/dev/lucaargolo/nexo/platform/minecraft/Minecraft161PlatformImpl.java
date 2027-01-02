package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft121Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft146Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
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

public final class Minecraft161PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft161Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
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
    private @Nullable Minecraft150Platform.Keys keys;
    private @Nullable Minecraft146Platform.Colors colors;

    public Minecraft161PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.6.1";
    }

    @Override
    public int dataVersion() {
        return 0;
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
    public @NotNull Minecraft150Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft150PlatformImpl.KeysImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(337, Minecraft161PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(637, Minecraft161PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(77, Minecraft161PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(339, Minecraft161PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(51, Minecraft146PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(258, Minecraft161PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(29, Minecraft121PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(9, Minecraft100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(7, Minecraft142PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(40, Minecraft161PlatformImpl::applyCommandsMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft150PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "black_carpet", "black_terracotta", "blue_carpet", "blue_terracotta", "brown_carpet", "brown_terracotta", "coal_block", "cyan_carpet",
                "cyan_terracotta", "gray_carpet", "gray_terracotta", "green_carpet", "green_terracotta", "hay_block", "light_blue_carpet", "light_blue_terracotta",
                "light_gray_carpet", "light_gray_terracotta", "lime_carpet", "lime_terracotta", "magenta_carpet", "magenta_terracotta", "orange_carpet", "orange_terracotta",
                "pink_carpet", "pink_terracotta", "purple_carpet", "purple_terracotta", "red_carpet", "red_terracotta", "terracotta", "white_carpet",
                "white_terracotta", "yellow_carpet", "yellow_terracotta"
        );
        map.put("block_coal", "coal_block");
        map.put("block_of_coal", "coal_block");
        map.put("carpet", "white_carpet");
        map.put("clay_hardened", "terracotta");
        map.put("hardened_clay", "terracotta");
        map.put("hay_bale", "hay_block");
        map.put("jack_olantern", "jack_o_lantern");
        map.put("stained_hardened_clay", "white_terracotta");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft150PlatformImpl.applyItemsMap(map);
        putSame(map,
                "black_carpet", "black_terracotta", "blue_carpet", "blue_terracotta", "brown_carpet", "brown_terracotta", "coal_block", "cyan_carpet",
                "cyan_terracotta", "diamond_horse_armor", "golden_horse_armor", "gray_carpet", "gray_terracotta", "green_carpet", "green_terracotta", "hay_block",
                "horse_spawn_egg", "iron_horse_armor", "lead", "light_blue_carpet", "light_blue_terracotta", "light_gray_carpet", "light_gray_terracotta", "lime_carpet",
                "lime_terracotta", "magenta_carpet", "magenta_terracotta", "name_tag", "orange_carpet", "orange_terracotta", "pink_carpet", "pink_terracotta",
                "purple_carpet", "purple_terracotta", "red_carpet", "red_terracotta", "terracotta", "white_carpet", "white_terracotta", "yellow_carpet",
                "yellow_terracotta"
        );
        map.put("block_coal", "coal_block");
        map.put("block_of_coal", "coal_block");
        map.put("carpet", "white_carpet");
        map.put("clay_hardened", "terracotta");
        map.put("gold_horse_armor", "golden_horse_armor");
        map.put("hardened_clay", "terracotta");
        map.put("hay_bale", "hay_block");
        map.put("horsearmordiamond", "diamond_horse_armor");
        map.put("horsearmorgold", "golden_horse_armor");
        map.put("horsearmormetal", "iron_horse_armor");
        map.put("jack_olantern", "jack_o_lantern");
        map.put("leash", "lead");
        map.put("stained_hardened_clay", "white_terracotta");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft150PlatformImpl.applyEntitiesMap(map);
        putSame(map, "horse", "leash_knot");
        map.put("entity_horse", "horse");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft146PlatformImpl.applySoundsMap(map);
        putSame(map,
                "entity.donkey.ambient", "entity.donkey.angry", "entity.donkey.death", "entity.donkey.hurt", "entity.horse.ambient", "entity.horse.angry", "entity.horse.armor", "entity.horse.breathe",
                "entity.horse.death", "entity.horse.gallop", "entity.horse.hurt", "entity.horse.jump", "entity.horse.land", "entity.horse.saddle", "entity.horse.step", "entity.horse.step_wood",
                "entity.skeleton_horse.ambient", "entity.skeleton_horse.death", "entity.skeleton_horse.hurt", "entity.villager.ambient", "entity.villager.death", "entity.villager.hurt", "entity.villager.no", "entity.villager.trade",
                "entity.villager.yes", "entity.zombie_horse.ambient", "entity.zombie_horse.death", "entity.zombie_horse.hurt"
        );
        map.put("mob.horse.angry", "entity.horse.angry");
        map.put("mob.horse.armor", "entity.horse.armor");
        map.put("mob.horse.breathe", "entity.horse.breathe");
        map.put("mob.horse.death", "entity.horse.death");
        map.put("mob.horse.donkey.angry", "entity.donkey.angry");
        map.put("mob.horse.donkey.death", "entity.donkey.death");
        map.put("mob.horse.donkey.hit", "entity.donkey.hurt");
        map.put("mob.horse.donkey.idle", "entity.donkey.ambient");
        map.put("mob.horse.gallop", "entity.horse.gallop");
        map.put("mob.horse.hit", "entity.horse.hurt");
        map.put("mob.horse.idle", "entity.horse.ambient");
        map.put("mob.horse.jump", "entity.horse.jump");
        map.put("mob.horse.land", "entity.horse.land");
        map.put("mob.horse.leather", "entity.horse.saddle");
        map.put("mob.horse.skeleton.death", "entity.skeleton_horse.death");
        map.put("mob.horse.skeleton.hit", "entity.skeleton_horse.hurt");
        map.put("mob.horse.skeleton.idle", "entity.skeleton_horse.ambient");
        map.put("mob.horse.soft", "entity.horse.step");
        map.put("mob.horse.wood", "entity.horse.step_wood");
        map.put("mob.horse.zombie.death", "entity.zombie_horse.death");
        map.put("mob.horse.zombie.hit", "entity.zombie_horse.hurt");
        map.put("mob.horse.zombie.idle", "entity.zombie_horse.ambient");
        map.put("mob.villager.death", "entity.villager.death");
        map.put("mob.villager.haggle", "entity.villager.trade");
        map.put("mob.villager.hit", "entity.villager.hurt");
        map.put("mob.villager.idle", "entity.villager.ambient");
        map.put("mob.villager.no", "entity.villager.no");
        map.put("mob.villager.yes", "entity.villager.yes");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft150PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/black_carpet", "blocks/black_terracotta", "blocks/blue_carpet", "blocks/blue_terracotta", "blocks/brown_carpet", "blocks/brown_terracotta", "blocks/coal_block", "blocks/cyan_carpet",
                "blocks/cyan_terracotta", "blocks/gray_carpet", "blocks/gray_terracotta", "blocks/green_carpet", "blocks/green_terracotta", "blocks/hay_block", "blocks/light_blue_carpet", "blocks/light_blue_terracotta",
                "blocks/light_gray_carpet", "blocks/light_gray_terracotta", "blocks/lime_carpet", "blocks/lime_terracotta", "blocks/magenta_carpet", "blocks/magenta_terracotta", "blocks/orange_carpet", "blocks/orange_terracotta",
                "blocks/pink_carpet", "blocks/pink_terracotta", "blocks/purple_carpet", "blocks/purple_terracotta", "blocks/red_carpet", "blocks/red_terracotta", "blocks/terracotta", "blocks/white_carpet",
                "blocks/white_terracotta", "blocks/yellow_carpet", "blocks/yellow_terracotta", "chests/nether_bridge", "entities/horse"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft150PlatformImpl.applyCommandsMap(map);
        putSame(map, "playsound", "spreadplayers");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.SoundsAmbient ambient;
        private @Nullable Minecraft142Platform.SoundsBlock block;
        private @Nullable SoundsEntity entity;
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
        public @NotNull Minecraft142Platform.SoundsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft142PlatformImpl.SoundsBlockImpl(this.nexo);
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
        private @Nullable LootsEntity entity;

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

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesBlock block;
        private @Nullable ImagesColormap colormap;
        private @Nullable ImagesEntity entity;
        private @Nullable ImagesEnvironment environment;
        private @Nullable ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable ImagesMap map;
        private @Nullable ImagesMisc misc;
        private @Nullable ImagesModels models;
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
        public @NotNull ImagesColormap colormap() {
            if (this.colormap == null) {
                this.colormap = new ImagesColormapImpl(this.nexo);
            }
            return this.colormap;
        }

        @Override
        public @NotNull ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new ImagesEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new ImagesEnvironmentImpl(this.nexo);
            }
            return this.environment;
        }

        @Override
        public @NotNull ImagesFont font() {
            if (this.font == null) {
                this.font = new ImagesFontImpl(this.nexo);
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
        public @NotNull ImagesMap map() {
            if (this.map == null) {
                this.map = new ImagesMapImpl(this.nexo);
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
        public @NotNull ImagesModels models() {
            if (this.models == null) {
                this.models = new ImagesModelsImpl(this.nexo);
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

    static class BlocksImpl extends Minecraft150PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackCarpet() {
            return get("black_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackTerracotta() {
            return get("black_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueCarpet() {
            return get("blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueTerracotta() {
            return get("blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownCarpet() {
            return get("brown_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownTerracotta() {
            return get("brown_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> coalBlock() {
            return get("coal_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanCarpet() {
            return get("cyan_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanTerracotta() {
            return get("cyan_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayCarpet() {
            return get("gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayTerracotta() {
            return get("gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenCarpet() {
            return get("green_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenTerracotta() {
            return get("green_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> hayBlock() {
            return get("hay_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueCarpet() {
            return get("light_blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueTerracotta() {
            return get("light_blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayCarpet() {
            return get("light_gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayTerracotta() {
            return get("light_gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeCarpet() {
            return get("lime_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeTerracotta() {
            return get("lime_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaCarpet() {
            return get("magenta_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaTerracotta() {
            return get("magenta_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeCarpet() {
            return get("orange_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeTerracotta() {
            return get("orange_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkCarpet() {
            return get("pink_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkTerracotta() {
            return get("pink_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleCarpet() {
            return get("purple_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleTerracotta() {
            return get("purple_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redCarpet() {
            return get("red_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redTerracotta() {
            return get("red_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> terracotta() {
            return get("terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteCarpet() {
            return get("white_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteTerracotta() {
            return get("white_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowCarpet() {
            return get("yellow_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowTerracotta() {
            return get("yellow_terracotta");
        }

    }

    static class ItemsImpl extends Minecraft150PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackCarpet() {
            return get("black_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackTerracotta() {
            return get("black_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueCarpet() {
            return get("blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueTerracotta() {
            return get("blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownCarpet() {
            return get("brown_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownTerracotta() {
            return get("brown_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> coalBlock() {
            return get("coal_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanCarpet() {
            return get("cyan_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanTerracotta() {
            return get("cyan_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondHorseArmor() {
            return get("diamond_horse_armor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenHorseArmor() {
            return get("golden_horse_armor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayCarpet() {
            return get("gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayTerracotta() {
            return get("gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenCarpet() {
            return get("green_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenTerracotta() {
            return get("green_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hayBlock() {
            return get("hay_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> horseSpawnEgg() {
            return get("horse_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironHorseArmor() {
            return get("iron_horse_armor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lead() {
            return get("lead");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueCarpet() {
            return get("light_blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueTerracotta() {
            return get("light_blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayCarpet() {
            return get("light_gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayTerracotta() {
            return get("light_gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeCarpet() {
            return get("lime_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeTerracotta() {
            return get("lime_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaCarpet() {
            return get("magenta_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaTerracotta() {
            return get("magenta_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> nameTag() {
            return get("name_tag");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeCarpet() {
            return get("orange_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeTerracotta() {
            return get("orange_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkCarpet() {
            return get("pink_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkTerracotta() {
            return get("pink_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleCarpet() {
            return get("purple_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleTerracotta() {
            return get("purple_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redCarpet() {
            return get("red_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redTerracotta() {
            return get("red_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> terracotta() {
            return get("terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteCarpet() {
            return get("white_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteTerracotta() {
            return get("white_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowCarpet() {
            return get("yellow_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowTerracotta() {
            return get("yellow_terracotta");
        }

    }

    static class EntitiesImpl extends Minecraft150PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> horse() {
            return get("horse");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> leashKnot() {
            return get("leash_knot");
        }

    }

    static class SoundsEntityImpl extends Minecraft146PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> donkeyAmbient() {
            return get("entity.donkey.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> donkeyAngry() {
            return get("entity.donkey.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> donkeyDeath() {
            return get("entity.donkey.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> donkeyHurt() {
            return get("entity.donkey.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseAmbient() {
            return get("entity.horse.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseAngry() {
            return get("entity.horse.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseArmor() {
            return get("entity.horse.armor");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseBreathe() {
            return get("entity.horse.breathe");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseDeath() {
            return get("entity.horse.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseGallop() {
            return get("entity.horse.gallop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseHurt() {
            return get("entity.horse.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseJump() {
            return get("entity.horse.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseLand() {
            return get("entity.horse.land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseSaddle() {
            return get("entity.horse.saddle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseStep() {
            return get("entity.horse.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseStepWood() {
            return get("entity.horse.step_wood");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonHorseAmbient() {
            return get("entity.skeleton_horse.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonHorseDeath() {
            return get("entity.skeleton_horse.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonHorseHurt() {
            return get("entity.skeleton_horse.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerAmbient() {
            return get("entity.villager.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerDeath() {
            return get("entity.villager.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerHurt() {
            return get("entity.villager.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerNo() {
            return get("entity.villager.no");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerTrade() {
            return get("entity.villager.trade");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerYes() {
            return get("entity.villager.yes");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieHorseAmbient() {
            return get("entity.zombie_horse.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieHorseDeath() {
            return get("entity.zombie_horse.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieHorseHurt() {
            return get("entity.zombie_horse.hurt");
        }

    }

    static class LootsBlockImpl extends Minecraft150PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackCarpet() {
            return get("blocks/black_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackTerracotta() {
            return get("blocks/black_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueCarpet() {
            return get("blocks/blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueTerracotta() {
            return get("blocks/blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownCarpet() {
            return get("blocks/brown_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownTerracotta() {
            return get("blocks/brown_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> coalBlock() {
            return get("blocks/coal_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanCarpet() {
            return get("blocks/cyan_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanTerracotta() {
            return get("blocks/cyan_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayCarpet() {
            return get("blocks/gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayTerracotta() {
            return get("blocks/gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenCarpet() {
            return get("blocks/green_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenTerracotta() {
            return get("blocks/green_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> hayBlock() {
            return get("blocks/hay_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueCarpet() {
            return get("blocks/light_blue_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueTerracotta() {
            return get("blocks/light_blue_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayCarpet() {
            return get("blocks/light_gray_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayTerracotta() {
            return get("blocks/light_gray_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeCarpet() {
            return get("blocks/lime_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeTerracotta() {
            return get("blocks/lime_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaCarpet() {
            return get("blocks/magenta_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaTerracotta() {
            return get("blocks/magenta_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeCarpet() {
            return get("blocks/orange_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeTerracotta() {
            return get("blocks/orange_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkCarpet() {
            return get("blocks/pink_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkTerracotta() {
            return get("blocks/pink_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleCarpet() {
            return get("blocks/purple_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleTerracotta() {
            return get("blocks/purple_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redCarpet() {
            return get("blocks/red_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redTerracotta() {
            return get("blocks/red_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> terracotta() {
            return get("blocks/terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteCarpet() {
            return get("blocks/white_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteTerracotta() {
            return get("blocks/white_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowCarpet() {
            return get("blocks/yellow_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowTerracotta() {
            return get("blocks/yellow_terracotta");
        }

    }

    static class LootsChestImpl extends Minecraft131PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherBridge() {
            return get("chests/nether_bridge");
        }

    }

    static class LootsEntityImpl extends Minecraft142PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> horse() {
            return get("entities/horse");
        }

    }

    static class CommandsImpl extends Minecraft150PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> playsound() {
            return get("playsound");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> spreadplayers() {
            return get("spreadplayers");
        }

    }

    static class ImagesBlockImpl implements ImagesBlock {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> anvilBase() {
            return get("textures/block/anvil.png");
        }

        @Override
        public @Nullable Resource<Image> anvilTopDamaged0() {
            return get("textures/block/anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> anvilTopDamaged1() {
            return get("textures/block/chipped_anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> anvilTopDamaged2() {
            return get("textures/block/damaged_anvil_top.png");
        }

        @Override
        public @Nullable Resource<Image> beacon() {
            return get("textures/block/beacon.png");
        }

        @Override
        public @Nullable Resource<Image> bedFeetEnd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bedFeetSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bedFeetTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bedHeadEnd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bedHeadSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bedHeadTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bedrock() {
            return get("textures/block/bedrock.png");
        }

        @Override
        public @Nullable Resource<Image> bookshelf() {
            return get("textures/block/bookshelf.png");
        }

        @Override
        public @Nullable Resource<Image> brewingStand() {
            return get("textures/block/brewing_stand.png");
        }

        @Override
        public @Nullable Resource<Image> brewingStandBase() {
            return get("textures/block/brewing_stand_base.png");
        }

        @Override
        public @Nullable Resource<Image> brick() {
            return get("textures/block/bricks.png");
        }

        @Override
        public @Nullable Resource<Image> cactusBottom() {
            return get("textures/block/cactus_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> cactusSide() {
            return get("textures/block/cactus_side.png");
        }

        @Override
        public @Nullable Resource<Image> cactusTop() {
            return get("textures/block/cactus_top.png");
        }

        @Override
        public @Nullable Resource<Image> cakeBottom() {
            return get("textures/block/cake_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> cakeInner() {
            return get("textures/block/cake_inner.png");
        }

        @Override
        public @Nullable Resource<Image> cakeSide() {
            return get("textures/block/cake_side.png");
        }

        @Override
        public @Nullable Resource<Image> cakeTop() {
            return get("textures/block/cake_top.png");
        }

        @Override
        public @Nullable Resource<Image> carrotsStage0() {
            return get("textures/block/carrots_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> carrotsStage1() {
            return get("textures/block/carrots_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> carrotsStage2() {
            return get("textures/block/carrots_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> carrotsStage3() {
            return get("textures/block/carrots_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> cauldronBottom() {
            return get("textures/block/cauldron_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> cauldronInner() {
            return get("textures/block/cauldron_inner.png");
        }

        @Override
        public @Nullable Resource<Image> cauldronSide() {
            return get("textures/block/cauldron_side.png");
        }

        @Override
        public @Nullable Resource<Image> cauldronTop() {
            return get("textures/block/cauldron_top.png");
        }

        @Override
        public @Nullable Resource<Image> clay() {
            return get("textures/block/clay.png");
        }

        @Override
        public @Nullable Resource<Image> coalBlock() {
            return get("textures/block/coal_block.png");
        }

        @Override
        public @Nullable Resource<Image> coalOre() {
            return get("textures/block/coal_ore.png");
        }

        @Override
        public @Nullable Resource<Image> cobblestone() {
            return get("textures/block/cobblestone.png");
        }

        @Override
        public @Nullable Resource<Image> cobblestoneMossy() {
            return get("textures/block/mossy_cobblestone.png");
        }

        @Override
        public @Nullable Resource<Image> cocoaStage0() {
            return get("textures/block/cocoa_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> cocoaStage1() {
            return get("textures/block/cocoa_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> cocoaStage2() {
            return get("textures/block/cocoa_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> commandBlock() {
            return get("textures/block/command_block_back.png");
        }

        @Override
        public @Nullable Resource<Image> comparatorOff() {
            return get("textures/block/comparator.png");
        }

        @Override
        public @Nullable Resource<Image> comparatorOn() {
            return get("textures/block/comparator_on.png");
        }

        @Override
        public @Nullable Resource<Image> craftingTableFront() {
            return get("textures/block/crafting_table_front.png");
        }

        @Override
        public @Nullable Resource<Image> craftingTableSide() {
            return get("textures/block/crafting_table_side.png");
        }

        @Override
        public @Nullable Resource<Image> craftingTableTop() {
            return get("textures/block/crafting_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> daylightDetectorSide() {
            return get("textures/block/daylight_detector_side.png");
        }

        @Override
        public @Nullable Resource<Image> daylightDetectorTop() {
            return get("textures/block/daylight_detector_top.png");
        }

        @Override
        public @Nullable Resource<Image> deadbush() {
            return get("textures/block/dead_bush.png");
        }

        @Override
        public @Nullable Resource<Image> destroyStage0() {
            return get("textures/block/destroy_stage_0.png");
        }

        @Override
        public @Nullable Resource<Image> destroyStage1() {
            return get("textures/block/destroy_stage_1.png");
        }

        @Override
        public @Nullable Resource<Image> destroyStage2() {
            return get("textures/block/destroy_stage_2.png");
        }

        @Override
        public @Nullable Resource<Image> destroyStage3() {
            return get("textures/block/destroy_stage_3.png");
        }

        @Override
        public @Nullable Resource<Image> destroyStage4() {
            return get("textures/block/destroy_stage_4.png");
        }

        @Override
        public @Nullable Resource<Image> destroyStage5() {
            return get("textures/block/destroy_stage_5.png");
        }

        @Override
        public @Nullable Resource<Image> destroyStage6() {
            return get("textures/block/destroy_stage_6.png");
        }

        @Override
        public @Nullable Resource<Image> destroyStage7() {
            return get("textures/block/destroy_stage_7.png");
        }

        @Override
        public @Nullable Resource<Image> destroyStage8() {
            return get("textures/block/destroy_stage_8.png");
        }

        @Override
        public @Nullable Resource<Image> destroyStage9() {
            return get("textures/block/destroy_stage_9.png");
        }

        @Override
        public @Nullable Resource<Image> diamondBlock() {
            return get("textures/block/diamond_block.png");
        }

        @Override
        public @Nullable Resource<Image> diamondOre() {
            return get("textures/block/diamond_ore.png");
        }

        @Override
        public @Nullable Resource<Image> dirt() {
            return get("textures/block/dirt.png");
        }

        @Override
        public @Nullable Resource<Image> dispenserFrontHorizontal() {
            return get("textures/block/dispenser_front.png");
        }

        @Override
        public @Nullable Resource<Image> dispenserFrontVertical() {
            return get("textures/block/dispenser_front_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> doorIronLower() {
            return get("textures/block/iron_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doorIronUpper() {
            return get("textures/block/iron_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> doorWoodLower() {
            return get("textures/block/oak_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doorWoodUpper() {
            return get("textures/block/oak_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> dragonEgg() {
            return get("textures/block/dragon_egg.png");
        }

        @Override
        public @Nullable Resource<Image> dropperFrontHorizontal() {
            return get("textures/block/dropper_front.png");
        }

        @Override
        public @Nullable Resource<Image> dropperFrontVertical() {
            return get("textures/block/dropper_front_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> emeraldBlock() {
            return get("textures/block/emerald_block.png");
        }

        @Override
        public @Nullable Resource<Image> emeraldOre() {
            return get("textures/block/emerald_ore.png");
        }

        @Override
        public @Nullable Resource<Image> enchantingTableBottom() {
            return get("textures/block/enchanting_table_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> enchantingTableSide() {
            return get("textures/block/enchanting_table_side.png");
        }

        @Override
        public @Nullable Resource<Image> enchantingTableTop() {
            return get("textures/block/enchanting_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> endStone() {
            return get("textures/block/end_stone.png");
        }

        @Override
        public @Nullable Resource<Image> endframeEye() {
            return get("textures/block/end_portal_frame_eye.png");
        }

        @Override
        public @Nullable Resource<Image> endframeSide() {
            return get("textures/block/end_portal_frame_side.png");
        }

        @Override
        public @Nullable Resource<Image> endframeTop() {
            return get("textures/block/end_portal_frame_top.png");
        }

        @Override
        public @Nullable Resource<Image> farmlandDry() {
            return get("textures/block/farmland.png");
        }

        @Override
        public @Nullable Resource<Image> farmlandWet() {
            return get("textures/block/farmland_moist.png");
        }

        @Override
        public @Nullable Resource<Image> fern() {
            return get("textures/block/fern.png");
        }

        @Override
        public @Nullable Resource<Image> fireLayer0() {
            return get("textures/block/fire_0.png");
        }

        @Override
        public @Nullable Resource<Image> fireLayer1() {
            return get("textures/block/fire_1.png");
        }

        @Override
        public @Nullable Resource<Image> flowerDandelion() {
            return get("textures/block/dandelion.png");
        }

        @Override
        public @Nullable Resource<Image> flowerPot() {
            return get("textures/block/flower_pot.png");
        }

        @Override
        public @Nullable Resource<Image> flowerRose() {
            return get("textures/block/poppy.png");
        }

        @Override
        public @Nullable Resource<Image> furnaceFrontOff() {
            return get("textures/block/furnace_front.png");
        }

        @Override
        public @Nullable Resource<Image> furnaceFrontOn() {
            return get("textures/block/furnace_front_on.png");
        }

        @Override
        public @Nullable Resource<Image> furnaceSide() {
            return get("textures/block/furnace_side.png");
        }

        @Override
        public @Nullable Resource<Image> furnaceTop() {
            return get("textures/block/furnace_top.png");
        }

        @Override
        public @Nullable Resource<Image> glass() {
            return get("textures/block/glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTop() {
            return get("textures/block/glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glowstone() {
            return get("textures/block/glowstone.png");
        }

        @Override
        public @Nullable Resource<Image> goldBlock() {
            return get("textures/block/gold_block.png");
        }

        @Override
        public @Nullable Resource<Image> goldOre() {
            return get("textures/block/gold_ore.png");
        }

        @Override
        public @Nullable Resource<Image> grassSide() {
            return get("textures/block/grass_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> grassSideOverlay() {
            return get("textures/block/grass_block_side_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> grassSideSnowed() {
            return get("textures/block/grass_block_snow.png");
        }

        @Override
        public @Nullable Resource<Image> grassTop() {
            return get("textures/block/grass_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> gravel() {
            return get("textures/block/gravel.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClay() {
            return get("textures/block/terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedBlack() {
            return get("textures/block/black_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedBlue() {
            return get("textures/block/blue_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedBrown() {
            return get("textures/block/brown_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedCyan() {
            return get("textures/block/cyan_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedGray() {
            return get("textures/block/gray_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedGreen() {
            return get("textures/block/green_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedLightBlue() {
            return get("textures/block/light_blue_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedLime() {
            return get("textures/block/lime_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedMagenta() {
            return get("textures/block/magenta_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedOrange() {
            return get("textures/block/orange_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedPink() {
            return get("textures/block/pink_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedPurple() {
            return get("textures/block/purple_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedRed() {
            return get("textures/block/red_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedSilver() {
            return get("textures/block/light_gray_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedWhite() {
            return get("textures/block/white_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hardenedClayStainedYellow() {
            return get("textures/block/yellow_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> hayBlockSide() {
            return get("textures/block/hay_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> hayBlockTop() {
            return get("textures/block/hay_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> hopperInside() {
            return get("textures/block/hopper_inside.png");
        }

        @Override
        public @Nullable Resource<Image> hopperOutside() {
            return get("textures/block/hopper_outside.png");
        }

        @Override
        public @Nullable Resource<Image> hopperTop() {
            return get("textures/block/hopper_top.png");
        }

        @Override
        public @Nullable Resource<Image> ice() {
            return get("textures/block/ice.png");
        }

        @Override
        public @Nullable Resource<Image> ironBars() {
            return get("textures/block/iron_bars.png");
        }

        @Override
        public @Nullable Resource<Image> ironBlock() {
            return get("textures/block/iron_block.png");
        }

        @Override
        public @Nullable Resource<Image> ironOre() {
            return get("textures/block/iron_ore.png");
        }

        @Override
        public @Nullable Resource<Image> itemframeBackground() {
            return get("textures/block/item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> jukeboxSide() {
            return get("textures/block/jukebox_side.png");
        }

        @Override
        public @Nullable Resource<Image> jukeboxTop() {
            return get("textures/block/jukebox_top.png");
        }

        @Override
        public @Nullable Resource<Image> ladder() {
            return get("textures/block/ladder.png");
        }

        @Override
        public @Nullable Resource<Image> lapisBlock() {
            return get("textures/block/lapis_block.png");
        }

        @Override
        public @Nullable Resource<Image> lapisOre() {
            return get("textures/block/lapis_ore.png");
        }

        @Override
        public @Nullable Resource<Image> lavaFlow() {
            return get("textures/block/lava_flow.png");
        }

        @Override
        public @Nullable Resource<Image> lavaStill() {
            return get("textures/block/lava_still.png");
        }

        @Override
        public @Nullable Resource<Image> leavesBirch() {
            return get("textures/block/birch_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> leavesBirchOpaque() {
            return get("textures/block/birch_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> leavesJungle() {
            return get("textures/block/jungle_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> leavesJungleOpaque() {
            return get("textures/block/jungle_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> leavesOak() {
            return get("textures/block/oak_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> leavesOakOpaque() {
            return get("textures/block/oak_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> leavesSpruce() {
            return get("textures/block/spruce_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> leavesSpruceOpaque() {
            return get("textures/block/spruce_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> lever() {
            return get("textures/block/lever.png");
        }

        @Override
        public @Nullable Resource<Image> logBirch() {
            return get("textures/block/birch_log.png");
        }

        @Override
        public @Nullable Resource<Image> logBirchTop() {
            return get("textures/block/birch_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> logJungle() {
            return get("textures/block/jungle_log.png");
        }

        @Override
        public @Nullable Resource<Image> logJungleTop() {
            return get("textures/block/jungle_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> logOak() {
            return get("textures/block/oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> logOakTop() {
            return get("textures/block/oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> logSpruce() {
            return get("textures/block/spruce_log.png");
        }

        @Override
        public @Nullable Resource<Image> logSpruceTop() {
            return get("textures/block/spruce_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> melonSide() {
            return get("textures/block/melon_side.png");
        }

        @Override
        public @Nullable Resource<Image> melonStemConnected() {
            return get("textures/block/attached_melon_stem.png");
        }

        @Override
        public @Nullable Resource<Image> melonStemDisconnected() {
            return get("textures/block/melon_stem.png");
        }

        @Override
        public @Nullable Resource<Image> melonTop() {
            return get("textures/block/melon_top.png");
        }

        @Override
        public @Nullable Resource<Image> mobSpawner() {
            return get("textures/block/spawner.png");
        }

        @Override
        public @Nullable Resource<Image> mushroomBlockInside() {
            return get("textures/block/mushroom_block_inside.png");
        }

        @Override
        public @Nullable Resource<Image> mushroomBlockSkinBrown() {
            return get("textures/block/brown_mushroom_block.png");
        }

        @Override
        public @Nullable Resource<Image> mushroomBlockSkinRed() {
            return get("textures/block/red_mushroom_block.png");
        }

        @Override
        public @Nullable Resource<Image> mushroomBlockSkinStem() {
            return get("textures/block/mushroom_stem.png");
        }

        @Override
        public @Nullable Resource<Image> mushroomBrown() {
            return get("textures/block/brown_mushroom.png");
        }

        @Override
        public @Nullable Resource<Image> mushroomRed() {
            return get("textures/block/red_mushroom.png");
        }

        @Override
        public @Nullable Resource<Image> myceliumSide() {
            return get("textures/block/mycelium_side.png");
        }

        @Override
        public @Nullable Resource<Image> myceliumTop() {
            return get("textures/block/mycelium_top.png");
        }

        @Override
        public @Nullable Resource<Image> netherBrick() {
            return get("textures/block/nether_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> netherWartStage0() {
            return get("textures/block/nether_wart_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> netherWartStage1() {
            return get("textures/block/nether_wart_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> netherWartStage2() {
            return get("textures/block/nether_wart_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> netherrack() {
            return get("textures/block/netherrack.png");
        }

        @Override
        public @Nullable Resource<Image> noteblock() {
            return get("textures/block/note_block.png");
        }

        @Override
        public @Nullable Resource<Image> obsidian() {
            return get("textures/block/obsidian.png");
        }

        @Override
        public @Nullable Resource<Image> pistonBottom() {
            return get("textures/block/piston_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> pistonInner() {
            return get("textures/block/piston_inner.png");
        }

        @Override
        public @Nullable Resource<Image> pistonSide() {
            return get("textures/block/piston_side.png");
        }

        @Override
        public @Nullable Resource<Image> pistonTopNormal() {
            return get("textures/block/piston_top.png");
        }

        @Override
        public @Nullable Resource<Image> pistonTopSticky() {
            return get("textures/block/piston_top_sticky.png");
        }

        @Override
        public @Nullable Resource<Image> planksBirch() {
            return get("textures/block/birch_planks.png");
        }

        @Override
        public @Nullable Resource<Image> planksJungle() {
            return get("textures/block/jungle_planks.png");
        }

        @Override
        public @Nullable Resource<Image> planksOak() {
            return get("textures/block/oak_planks.png");
        }

        @Override
        public @Nullable Resource<Image> planksSpruce() {
            return get("textures/block/spruce_planks.png");
        }

        @Override
        public @Nullable Resource<Image> portal() {
            return get("textures/block/nether_portal.png");
        }

        @Override
        public @Nullable Resource<Image> potatoesStage0() {
            return get("textures/block/potatoes_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> potatoesStage1() {
            return get("textures/block/potatoes_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> potatoesStage2() {
            return get("textures/block/potatoes_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> potatoesStage3() {
            return get("textures/block/potatoes_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> pumpkinFaceOff() {
            return get("textures/block/carved_pumpkin.png");
        }

        @Override
        public @Nullable Resource<Image> pumpkinFaceOn() {
            return get("textures/block/jack_o_lantern.png");
        }

        @Override
        public @Nullable Resource<Image> pumpkinSide() {
            return get("textures/block/pumpkin_side.png");
        }

        @Override
        public @Nullable Resource<Image> pumpkinStemConnected() {
            return get("textures/block/attached_pumpkin_stem.png");
        }

        @Override
        public @Nullable Resource<Image> pumpkinStemDisconnected() {
            return get("textures/block/pumpkin_stem.png");
        }

        @Override
        public @Nullable Resource<Image> pumpkinTop() {
            return get("textures/block/pumpkin_top.png");
        }

        @Override
        public @Nullable Resource<Image> quartzBlockBottom() {
            return get("textures/block/quartz_block_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> quartzBlockChiseled() {
            return get("textures/block/chiseled_quartz_block.png");
        }

        @Override
        public @Nullable Resource<Image> quartzBlockChiseledTop() {
            return get("textures/block/chiseled_quartz_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> quartzBlockLines() {
            return get("textures/block/quartz_pillar.png");
        }

        @Override
        public @Nullable Resource<Image> quartzBlockLinesTop() {
            return get("textures/block/quartz_pillar_top.png");
        }

        @Override
        public @Nullable Resource<Image> quartzBlockSide() {
            return get("textures/block/quartz_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> quartzBlockTop() {
            return get("textures/block/quartz_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> quartzOre() {
            return get("textures/block/nether_quartz_ore.png");
        }

        @Override
        public @Nullable Resource<Image> railActivator() {
            return get("textures/block/activator_rail.png");
        }

        @Override
        public @Nullable Resource<Image> railActivatorPowered() {
            return get("textures/block/activator_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> railDetector() {
            return get("textures/block/detector_rail.png");
        }

        @Override
        public @Nullable Resource<Image> railDetectorPowered() {
            return get("textures/block/detector_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> railGolden() {
            return get("textures/block/powered_rail.png");
        }

        @Override
        public @Nullable Resource<Image> railGoldenPowered() {
            return get("textures/block/powered_rail_on.png");
        }

        @Override
        public @Nullable Resource<Image> railNormal() {
            return get("textures/block/rail.png");
        }

        @Override
        public @Nullable Resource<Image> railNormalTurned() {
            return get("textures/block/rail_corner.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneBlock() {
            return get("textures/block/redstone_block.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneDustCross() {
            return get("textures/block/redstone_dust_dot.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneDustCrossOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redstoneDustLine() {
            return get("textures/block/redstone_dust_line0.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneDustLineOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redstoneLampOff() {
            return get("textures/block/redstone_lamp.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneLampOn() {
            return get("textures/block/redstone_lamp_on.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneOre() {
            return get("textures/block/redstone_ore.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneTorchOff() {
            return get("textures/block/redstone_torch_off.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneTorchOn() {
            return get("textures/block/redstone_torch.png");
        }

        @Override
        public @Nullable Resource<Image> reeds() {
            return get("textures/block/sugar_cane.png");
        }

        @Override
        public @Nullable Resource<Image> repeaterOff() {
            return get("textures/block/repeater.png");
        }

        @Override
        public @Nullable Resource<Image> repeaterOn() {
            return get("textures/block/repeater_on.png");
        }

        @Override
        public @Nullable Resource<Image> sand() {
            return get("textures/block/sand.png");
        }

        @Override
        public @Nullable Resource<Image> sandstoneBottom() {
            return get("textures/block/sandstone_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> sandstoneCarved() {
            return get("textures/block/chiseled_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> sandstoneNormal() {
            return get("textures/block/sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> sandstoneSmooth() {
            return get("textures/block/cut_sandstone.png");
        }

        @Override
        public @Nullable Resource<Image> sandstoneTop() {
            return get("textures/block/sandstone_top.png");
        }

        @Override
        public @Nullable Resource<Image> saplingBirch() {
            return get("textures/block/birch_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> saplingJungle() {
            return get("textures/block/jungle_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> saplingOak() {
            return get("textures/block/oak_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> saplingSpruce() {
            return get("textures/block/spruce_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> snow() {
            return get("textures/block/snow.png");
        }

        @Override
        public @Nullable Resource<Image> soulSand() {
            return get("textures/block/soul_sand.png");
        }

        @Override
        public @Nullable Resource<Image> sponge() {
            return get("textures/block/sponge.png");
        }

        @Override
        public @Nullable Resource<Image> stone() {
            return get("textures/block/stone.png");
        }

        @Override
        public @Nullable Resource<Image> stoneSlabSide() {
            return get("textures/block/smooth_stone_slab_side.png");
        }

        @Override
        public @Nullable Resource<Image> stoneSlabTop() {
            return get("textures/block/smooth_stone.png");
        }

        @Override
        public @Nullable Resource<Image> stonebrick() {
            return get("textures/block/stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> stonebrickCarved() {
            return get("textures/block/chiseled_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> stonebrickCracked() {
            return get("textures/block/cracked_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> stonebrickMossy() {
            return get("textures/block/mossy_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> tallgrass() {
            return get("textures/block/short_grass.png");
        }

        @Override
        public @Nullable Resource<Image> tntBottom() {
            return get("textures/block/tnt_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> tntSide() {
            return get("textures/block/tnt_side.png");
        }

        @Override
        public @Nullable Resource<Image> tntTop() {
            return get("textures/block/tnt_top.png");
        }

        @Override
        public @Nullable Resource<Image> torchOn() {
            return get("textures/block/torch.png");
        }

        @Override
        public @Nullable Resource<Image> trapdoor() {
            return get("textures/block/oak_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> tripWire() {
            return get("textures/block/tripwire.png");
        }

        @Override
        public @Nullable Resource<Image> tripWireSource() {
            return get("textures/block/tripwire_hook.png");
        }

        @Override
        public @Nullable Resource<Image> vine() {
            return get("textures/block/vine.png");
        }

        @Override
        public @Nullable Resource<Image> waterFlow() {
            return get("textures/block/water_flow.png");
        }

        @Override
        public @Nullable Resource<Image> waterStill() {
            return get("textures/block/water_still.png");
        }

        @Override
        public @Nullable Resource<Image> waterlily() {
            return get("textures/block/lily_pad.png");
        }

        @Override
        public @Nullable Resource<Image> web() {
            return get("textures/block/cobweb.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage0() {
            return get("textures/block/wheat_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage1() {
            return get("textures/block/wheat_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage2() {
            return get("textures/block/wheat_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage3() {
            return get("textures/block/wheat_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage4() {
            return get("textures/block/wheat_stage4.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage5() {
            return get("textures/block/wheat_stage5.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage6() {
            return get("textures/block/wheat_stage6.png");
        }

        @Override
        public @Nullable Resource<Image> wheatStage7() {
            return get("textures/block/wheat_stage7.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredBlack() {
            return get("textures/block/black_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredBlue() {
            return get("textures/block/blue_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredBrown() {
            return get("textures/block/brown_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredCyan() {
            return get("textures/block/cyan_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredGray() {
            return get("textures/block/gray_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredGreen() {
            return get("textures/block/green_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredLightBlue() {
            return get("textures/block/light_blue_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredLime() {
            return get("textures/block/lime_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredMagenta() {
            return get("textures/block/magenta_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredOrange() {
            return get("textures/block/orange_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredPink() {
            return get("textures/block/pink_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredPurple() {
            return get("textures/block/purple_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredRed() {
            return get("textures/block/red_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredSilver() {
            return get("textures/block/light_gray_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredWhite() {
            return get("textures/block/white_wool.png");
        }

        @Override
        public @Nullable Resource<Image> woolColoredYellow() {
            return get("textures/block/yellow_wool.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesColormapImpl implements ImagesColormap {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesColormapImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> foliage() {
            return get("textures/colormap/foliage.png");
        }

        @Override
        public @Nullable Resource<Image> grass() {
            return get("textures/colormap/grass.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesEntityImpl implements ImagesEntity {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> arrow() {
            return get("textures/entity/projectiles/arrow.png");
        }

        @Override
        public @Nullable Resource<Image> bat() {
            return get("textures/entity/bat.png");
        }

        @Override
        public @Nullable Resource<Image> beaconBeam() {
            return get("textures/entity/beacon_beam.png");
        }

        @Override
        public @Nullable Resource<Image> blaze() {
            return get("textures/entity/blaze.png");
        }

        @Override
        public @Nullable Resource<Image> boat() {
            return get("textures/entity/boat/oak.png");
        }

        @Override
        public @Nullable Resource<Image> catBlack() {
            return get("textures/entity/cat/all_black.png");
        }

        @Override
        public @Nullable Resource<Image> catOcelot() {
            return get("textures/entity/cat/ocelot.png");
        }

        @Override
        public @Nullable Resource<Image> catRed() {
            return get("textures/entity/cat/red.png");
        }

        @Override
        public @Nullable Resource<Image> catSiamese() {
            return get("textures/entity/cat/siamese.png");
        }

        @Override
        public @Nullable Resource<Image> chestChristmas() {
            return get("textures/entity/chest/christmas.png");
        }

        @Override
        public @Nullable Resource<Image> chestChristmasDouble() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestEnder() {
            return get("textures/entity/chest/ender.png");
        }

        @Override
        public @Nullable Resource<Image> chestNormal() {
            return get("textures/entity/chest/normal.png");
        }

        @Override
        public @Nullable Resource<Image> chestNormalDouble() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestTrapped() {
            return get("textures/entity/chest/trapped.png");
        }

        @Override
        public @Nullable Resource<Image> chestTrappedDouble() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chicken() {
            return get("textures/entity/chicken.png");
        }

        @Override
        public @Nullable Resource<Image> cowCow() {
            return get("textures/entity/cow/cow.png");
        }

        @Override
        public @Nullable Resource<Image> cowMooshroom() {
            return get("textures/entity/cow/red_mooshroom.png");
        }

        @Override
        public @Nullable Resource<Image> creeperCreeper() {
            return get("textures/entity/creeper/creeper.png");
        }

        @Override
        public @Nullable Resource<Image> creeperCreeperArmor() {
            return get("textures/entity/creeper/creeper_armor.png");
        }

        @Override
        public @Nullable Resource<Image> enchantingTableBook() {
            return get("textures/entity/enchanting_table_book.png");
        }

        @Override
        public @Nullable Resource<Image> endPortal() {
            return get("textures/entity/end_portal.png");
        }

        @Override
        public @Nullable Resource<Image> endercrystalEndercrystal() {
            return get("textures/entity/end_crystal/end_crystal.png");
        }

        @Override
        public @Nullable Resource<Image> endercrystalEndercrystalBeam() {
            return get("textures/entity/end_crystal/end_crystal_beam.png");
        }

        @Override
        public @Nullable Resource<Image> enderdragonDragon() {
            return get("textures/entity/enderdragon/dragon.png");
        }

        @Override
        public @Nullable Resource<Image> enderdragonDragonExploding() {
            return get("textures/entity/enderdragon/dragon_exploding.png");
        }

        @Override
        public @Nullable Resource<Image> enderdragonDragonEyes() {
            return get("textures/entity/enderdragon/dragon_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> endermanEnderman() {
            return get("textures/entity/enderman/enderman.png");
        }

        @Override
        public @Nullable Resource<Image> endermanEndermanEyes() {
            return get("textures/entity/enderman/enderman_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> experienceOrb() {
            return get("textures/entity/experience_orb.png");
        }

        @Override
        public @Nullable Resource<Image> explosion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ghastGhast() {
            return get("textures/entity/ghast/ghast.png");
        }

        @Override
        public @Nullable Resource<Image> ghastGhastShooting() {
            return get("textures/entity/ghast/ghast_shooting.png");
        }

        @Override
        public @Nullable Resource<Image> horseArmorHorseArmorDiamond() {
            return get("textures/entity/horse/armor/horse_armor_diamond.png");
        }

        @Override
        public @Nullable Resource<Image> horseArmorHorseArmorGold() {
            return get("textures/entity/horse/armor/horse_armor_gold.png");
        }

        @Override
        public @Nullable Resource<Image> horseArmorHorseArmorIron() {
            return get("textures/entity/horse/armor/horse_armor_iron.png");
        }

        @Override
        public @Nullable Resource<Image> horseDonkey() {
            return get("textures/entity/horse/donkey.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseBlack() {
            return get("textures/entity/horse/horse_black.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseBrown() {
            return get("textures/entity/horse/horse_brown.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseChestnut() {
            return get("textures/entity/horse/horse_chestnut.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseCreamy() {
            return get("textures/entity/horse/horse_creamy.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseDarkbrown() {
            return get("textures/entity/horse/horse_darkbrown.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseGray() {
            return get("textures/entity/horse/horse_gray.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseMarkingsBlackdots() {
            return get("textures/entity/horse/horse_markings_blackdots.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseMarkingsWhite() {
            return get("textures/entity/horse/horse_markings_white.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseMarkingsWhitedots() {
            return get("textures/entity/horse/horse_markings_whitedots.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseMarkingsWhitefield() {
            return get("textures/entity/horse/horse_markings_whitefield.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseSkeleton() {
            return get("textures/entity/horse/horse_skeleton.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseWhite() {
            return get("textures/entity/horse/horse_white.png");
        }

        @Override
        public @Nullable Resource<Image> horseHorseZombie() {
            return get("textures/entity/horse/horse_zombie.png");
        }

        @Override
        public @Nullable Resource<Image> horseMule() {
            return get("textures/entity/horse/mule.png");
        }

        @Override
        public @Nullable Resource<Image> ironGolem() {
            return get("textures/entity/iron_golem/iron_golem.png");
        }

        @Override
        public @Nullable Resource<Image> leadKnot() {
            return get("textures/entity/lead_knot.png");
        }

        @Override
        public @Nullable Resource<Image> minecart() {
            return get("textures/entity/minecart.png");
        }

        @Override
        public @Nullable Resource<Image> pigPig() {
            return get("textures/entity/pig/pig.png");
        }

        @Override
        public @Nullable Resource<Image> pigPigSaddle() {
            return get("textures/entity/pig/pig_saddle.png");
        }

        @Override
        public @Nullable Resource<Image> sheepSheep() {
            return get("textures/entity/sheep/sheep.png");
        }

        @Override
        public @Nullable Resource<Image> sheepSheepFur() {
            return get("textures/entity/sheep/sheep_fur.png");
        }

        @Override
        public @Nullable Resource<Image> sign() {
            return get("textures/entity/signs/oak.png");
        }

        @Override
        public @Nullable Resource<Image> silverfish() {
            return get("textures/entity/silverfish.png");
        }

        @Override
        public @Nullable Resource<Image> skeletonSkeleton() {
            return get("textures/entity/skeleton/skeleton.png");
        }

        @Override
        public @Nullable Resource<Image> skeletonWitherSkeleton() {
            return get("textures/entity/skeleton/wither_skeleton.png");
        }

        @Override
        public @Nullable Resource<Image> slimeMagmacube() {
            return get("textures/entity/slime/magmacube.png");
        }

        @Override
        public @Nullable Resource<Image> slimeSlime() {
            return get("textures/entity/slime/slime.png");
        }

        @Override
        public @Nullable Resource<Image> snowman() {
            return get("textures/entity/snow_golem.png");
        }

        @Override
        public @Nullable Resource<Image> spiderCaveSpider() {
            return get("textures/entity/spider/cave_spider.png");
        }

        @Override
        public @Nullable Resource<Image> spiderSpider() {
            return get("textures/entity/spider/spider.png");
        }

        @Override
        public @Nullable Resource<Image> spiderEyes() {
            return get("textures/entity/spider_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> squid() {
            return get("textures/entity/squid/squid.png");
        }

        @Override
        public @Nullable Resource<Image> steve() {
            return get("textures/entity/player/wide/steve.png");
        }

        @Override
        public @Nullable Resource<Image> villagerButcher() {
            return get("textures/entity/villager/profession/butcher.png");
        }

        @Override
        public @Nullable Resource<Image> villagerFarmer() {
            return get("textures/entity/villager/profession/farmer.png");
        }

        @Override
        public @Nullable Resource<Image> villagerLibrarian() {
            return get("textures/entity/villager/profession/librarian.png");
        }

        @Override
        public @Nullable Resource<Image> villagerPriest() {
            return get("textures/entity/villager/profession/cleric.png");
        }

        @Override
        public @Nullable Resource<Image> villagerSmith() {
            return get("textures/entity/villager/profession/weaponsmith.png");
        }

        @Override
        public @Nullable Resource<Image> villagerVillager() {
            return get("textures/entity/villager/villager.png");
        }

        @Override
        public @Nullable Resource<Image> witch() {
            return get("textures/entity/witch.png");
        }

        @Override
        public @Nullable Resource<Image> witherWither() {
            return get("textures/entity/wither/wither.png");
        }

        @Override
        public @Nullable Resource<Image> witherWitherArmor() {
            return get("textures/entity/wither/wither_armor.png");
        }

        @Override
        public @Nullable Resource<Image> witherWitherInvulnerable() {
            return get("textures/entity/wither/wither_invulnerable.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolf() {
            return get("textures/entity/wolf/wolf.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfAngry() {
            return get("textures/entity/wolf/wolf_angry.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfCollar() {
            return get("textures/entity/wolf/wolf_collar.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfTame() {
            return get("textures/entity/wolf/wolf_tame.png");
        }

        @Override
        public @Nullable Resource<Image> zombieZombie() {
            return get("textures/entity/zombie/zombie.png");
        }

        @Override
        public @Nullable Resource<Image> zombieZombieVillager() {
            return get("textures/entity/zombie_villager/zombie_villager.png");
        }

        @Override
        public @Nullable Resource<Image> zombiePigman() {
            return get("textures/entity/piglin/zombified_piglin.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesEnvironmentImpl extends Minecraft150PlatformImpl.ImagesEnvironmentImpl implements ImagesEnvironment {

        public ImagesEnvironmentImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> endSky() {
            return get("textures/environment/end_sky.png");
        }

    }

    static class ImagesFontImpl extends Minecraft110PlatformImpl.ImagesFontImpl implements ImagesFont {

        public ImagesFontImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> ascii() {
            return get("textures/font/ascii.png");
        }

        @Override
        public @Nullable Resource<Image> asciiSga() {
            return get("textures/font/ascii_sga.png");
        }

        @Override
        public @Nullable Resource<Image> unicodePage00() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage09() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage0a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage0b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage0c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage0d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage0e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage0f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage10() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage12() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage13() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage14() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage15() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage16() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage17() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage18() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage19() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage1a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage1b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage1c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage1d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage1e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage1f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage20() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage21() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage22() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage23() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage24() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage25() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage26() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage27() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage28() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage29() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage2a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage2b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage2c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage2d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage2e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage2f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage30() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage31() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage32() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage33() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage34() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage35() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage36() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage37() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage38() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage39() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage3a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage3b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage3c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage3d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage3e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage3f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage40() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage41() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage42() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage43() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage44() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage45() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage46() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage47() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage48() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage49() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage4a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage4b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage4c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage4d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage4e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage4f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage50() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage51() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage52() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage53() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage54() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage55() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage56() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage57() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage58() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage59() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage5a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage5b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage5c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage5d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage5e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage5f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage60() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage61() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage62() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage63() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage64() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage65() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage66() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage67() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage68() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage69() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage6a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage6b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage6c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage6d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage6e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage6f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage70() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage71() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage72() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage73() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage74() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage75() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage76() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage77() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage78() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage79() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage7a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage7b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage7c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage7d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage7e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage7f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage80() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage81() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage82() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage83() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage84() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage85() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage86() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage87() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage88() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage89() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage8a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage8b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage8c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage8d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage8e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage8f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage90() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage91() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage92() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage93() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage94() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage95() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage96() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage97() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage98() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage99() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage9a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage9b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage9c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage9d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage9e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePage9f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageA0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageA1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageA2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageA3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageA4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageA5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageA6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageA7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageA8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageA9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageAa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageAb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageAc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageAd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageAe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageAf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageB0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageB1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageB2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageB3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageB4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageB5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageB6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageB7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageB8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageB9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageBa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageBb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageBc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageBd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageBe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageBf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageC0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageC1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageC2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageC3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageC4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageC5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageC6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageC7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageC8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageC9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageCa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageCb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageCc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageCd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageCe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageCf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageD0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageD1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageD2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageD3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageD4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageD5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageD6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageD7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageF9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageFa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageFb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageFc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageFd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageFe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> unicodePageFf() {
            return null;
        }

    }

    static class ImagesGuiImpl extends Minecraft150PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> achievementAchievementBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> achievementAchievementIcons() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> containerAnvil() {
            return get("textures/gui/container/anvil.png");
        }

        @Override
        public @Nullable Resource<Image> containerBeacon() {
            return get("textures/gui/container/beacon.png");
        }

        @Override
        public @Nullable Resource<Image> containerBrewingStand() {
            return get("textures/gui/container/brewing_stand.png");
        }

        @Override
        public @Nullable Resource<Image> containerCraftingTable() {
            return get("textures/gui/container/crafting_table.png");
        }

        @Override
        public @Nullable Resource<Image> containerCreativeInventoryTabInventory() {
            return get("textures/gui/container/creative_inventory/tab_inventory.png");
        }

        @Override
        public @Nullable Resource<Image> containerCreativeInventoryTabItemSearch() {
            return get("textures/gui/container/creative_inventory/tab_item_search.png");
        }

        @Override
        public @Nullable Resource<Image> containerCreativeInventoryTabItems() {
            return get("textures/gui/container/creative_inventory/tab_items.png");
        }

        @Override
        public @Nullable Resource<Image> containerCreativeInventoryTabs() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> containerDispenser() {
            return get("textures/gui/container/dispenser.png");
        }

        @Override
        public @Nullable Resource<Image> containerEnchantingTable() {
            return get("textures/gui/container/enchanting_table.png");
        }

        @Override
        public @Nullable Resource<Image> containerFurnace() {
            return get("textures/gui/container/furnace.png");
        }

        @Override
        public @Nullable Resource<Image> containerGeneric54() {
            return get("textures/gui/container/generic_54.png");
        }

        @Override
        public @Nullable Resource<Image> containerHopper() {
            return get("textures/gui/container/hopper.png");
        }

        @Override
        public @Nullable Resource<Image> containerHorse() {
            return get("textures/gui/container/horse.png");
        }

        @Override
        public @Nullable Resource<Image> containerInventory() {
            return get("textures/gui/container/inventory.png");
        }

        @Override
        public @Nullable Resource<Image> containerStatsIcons() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> containerVillager() {
            return get("textures/gui/container/villager.png");
        }

        @Override
        public @Nullable Resource<Image> demoBackground() {
            return get("textures/gui/demo_background.png");
        }

        @Override
        public @Nullable Resource<Image> optionsBackground() {
            return get("textures/gui/menu_background.png");
        }

        @Override
        public @Nullable Resource<Image> titleBackgroundPanorama0() {
            return get("textures/gui/title/background/panorama_0.png");
        }

        @Override
        public @Nullable Resource<Image> titleBackgroundPanorama1() {
            return get("textures/gui/title/background/panorama_1.png");
        }

        @Override
        public @Nullable Resource<Image> titleBackgroundPanorama2() {
            return get("textures/gui/title/background/panorama_2.png");
        }

        @Override
        public @Nullable Resource<Image> titleBackgroundPanorama3() {
            return get("textures/gui/title/background/panorama_3.png");
        }

        @Override
        public @Nullable Resource<Image> titleBackgroundPanorama4() {
            return get("textures/gui/title/background/panorama_4.png");
        }

        @Override
        public @Nullable Resource<Image> titleBackgroundPanorama5() {
            return get("textures/gui/title/background/panorama_5.png");
        }

        @Override
        public @Nullable Resource<Image> titleMinecraft() {
            return get("textures/gui/title/minecraft.png");
        }

        @Override
        public @Nullable Resource<Image> titleMojang() {
            return get("textures/gui/title/mojangstudios.png");
        }

        @Override
        public @Nullable Resource<Image> widgets() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft150PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> apple() {
            return get("textures/item/apple.png");
        }

        @Override
        public @Nullable Resource<Image> appleGolden() {
            return get("textures/item/golden_apple.png");
        }

        @Override
        public @Nullable Resource<Image> arrow() {
            return get("textures/item/arrow.png");
        }

        @Override
        public @Nullable Resource<Image> bed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> beefCooked() {
            return get("textures/item/cooked_beef.png");
        }

        @Override
        public @Nullable Resource<Image> beefRaw() {
            return get("textures/item/beef.png");
        }

        @Override
        public @Nullable Resource<Image> blazePowder() {
            return get("textures/item/blaze_powder.png");
        }

        @Override
        public @Nullable Resource<Image> blazeRod() {
            return get("textures/item/blaze_rod.png");
        }

        @Override
        public @Nullable Resource<Image> boat() {
            return get("textures/item/oak_boat.png");
        }

        @Override
        public @Nullable Resource<Image> bone() {
            return get("textures/item/bone.png");
        }

        @Override
        public @Nullable Resource<Image> bookEnchanted() {
            return get("textures/item/enchanted_book.png");
        }

        @Override
        public @Nullable Resource<Image> bookNormal() {
            return get("textures/item/book.png");
        }

        @Override
        public @Nullable Resource<Image> bookWritable() {
            return get("textures/item/writable_book.png");
        }

        @Override
        public @Nullable Resource<Image> bookWritten() {
            return get("textures/item/written_book.png");
        }

        @Override
        public @Nullable Resource<Image> bowPulling0() {
            return get("textures/item/bow_pulling_0.png");
        }

        @Override
        public @Nullable Resource<Image> bowPulling1() {
            return get("textures/item/bow_pulling_1.png");
        }

        @Override
        public @Nullable Resource<Image> bowPulling2() {
            return get("textures/item/bow_pulling_2.png");
        }

        @Override
        public @Nullable Resource<Image> bowStandby() {
            return get("textures/item/bow.png");
        }

        @Override
        public @Nullable Resource<Image> bowl() {
            return get("textures/item/bowl.png");
        }

        @Override
        public @Nullable Resource<Image> bread() {
            return get("textures/item/bread.png");
        }

        @Override
        public @Nullable Resource<Image> brewingStand() {
            return get("textures/item/brewing_stand.png");
        }

        @Override
        public @Nullable Resource<Image> brick() {
            return get("textures/item/brick.png");
        }

        @Override
        public @Nullable Resource<Image> bucketEmpty() {
            return get("textures/item/bucket.png");
        }

        @Override
        public @Nullable Resource<Image> bucketLava() {
            return get("textures/item/lava_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> bucketMilk() {
            return get("textures/item/milk_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> bucketWater() {
            return get("textures/item/water_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> cake() {
            return get("textures/item/cake.png");
        }

        @Override
        public @Nullable Resource<Image> carrot() {
            return get("textures/item/carrot.png");
        }

        @Override
        public @Nullable Resource<Image> carrotGolden() {
            return get("textures/item/golden_carrot.png");
        }

        @Override
        public @Nullable Resource<Image> carrotOnAStick() {
            return get("textures/item/carrot_on_a_stick.png");
        }

        @Override
        public @Nullable Resource<Image> cauldron() {
            return get("textures/item/cauldron.png");
        }

        @Override
        public @Nullable Resource<Image> chainmailBoots() {
            return get("textures/item/chainmail_boots.png");
        }

        @Override
        public @Nullable Resource<Image> chainmailChestplate() {
            return get("textures/item/chainmail_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> chainmailHelmet() {
            return get("textures/item/chainmail_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> chainmailLeggings() {
            return get("textures/item/chainmail_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> charcoal() {
            return get("textures/item/charcoal.png");
        }

        @Override
        public @Nullable Resource<Image> chickenCooked() {
            return get("textures/item/cooked_chicken.png");
        }

        @Override
        public @Nullable Resource<Image> chickenRaw() {
            return get("textures/item/chicken.png");
        }

        @Override
        public @Nullable Resource<Image> clayBall() {
            return get("textures/item/clay_ball.png");
        }

        @Override
        public @Nullable Resource<Image> clock() {
            return get("textures/item/clock_00.png");
        }

        @Override
        public @Nullable Resource<Image> coal() {
            return get("textures/item/coal.png");
        }

        @Override
        public @Nullable Resource<Image> comparator() {
            return get("textures/item/comparator.png");
        }

        @Override
        public @Nullable Resource<Image> compass() {
            return get("textures/item/compass_00.png");
        }

        @Override
        public @Nullable Resource<Image> cookie() {
            return get("textures/item/cookie.png");
        }

        @Override
        public @Nullable Resource<Image> diamond() {
            return get("textures/item/diamond.png");
        }

        @Override
        public @Nullable Resource<Image> diamondAxe() {
            return get("textures/item/diamond_axe.png");
        }

        @Override
        public @Nullable Resource<Image> diamondBoots() {
            return get("textures/item/diamond_boots.png");
        }

        @Override
        public @Nullable Resource<Image> diamondChestplate() {
            return get("textures/item/diamond_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> diamondHelmet() {
            return get("textures/item/diamond_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> diamondHoe() {
            return get("textures/item/diamond_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> diamondHorseArmor() {
            return get("textures/item/diamond_horse_armor.png");
        }

        @Override
        public @Nullable Resource<Image> diamondLeggings() {
            return get("textures/item/diamond_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> diamondPickaxe() {
            return get("textures/item/diamond_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> diamondShovel() {
            return get("textures/item/diamond_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> diamondSword() {
            return get("textures/item/diamond_sword.png");
        }

        @Override
        public @Nullable Resource<Image> doorIron() {
            return get("textures/item/iron_door.png");
        }

        @Override
        public @Nullable Resource<Image> doorWood() {
            return get("textures/item/oak_door.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderBlack() {
            return get("textures/item/ink_sac.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderBlue() {
            return get("textures/item/lapis_lazuli.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderBrown() {
            return get("textures/item/cocoa_beans.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderCyan() {
            return get("textures/item/cyan_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderGray() {
            return get("textures/item/gray_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderGreen() {
            return get("textures/item/green_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderLightBlue() {
            return get("textures/item/light_blue_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderLime() {
            return get("textures/item/lime_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderMagenta() {
            return get("textures/item/magenta_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderOrange() {
            return get("textures/item/orange_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderPink() {
            return get("textures/item/pink_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderPurple() {
            return get("textures/item/purple_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderRed() {
            return get("textures/item/red_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderSilver() {
            return get("textures/item/light_gray_dye.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderWhite() {
            return get("textures/item/bone_meal.png");
        }

        @Override
        public @Nullable Resource<Image> dyePowderYellow() {
            return get("textures/item/yellow_dye.png");
        }

        @Override
        public @Nullable Resource<Image> egg() {
            return get("textures/item/egg.png");
        }

        @Override
        public @Nullable Resource<Image> emerald() {
            return get("textures/item/emerald.png");
        }

        @Override
        public @Nullable Resource<Image> emptyArmorSlotBoots() {
            return get("textures/item/empty_armor_slot_boots.png");
        }

        @Override
        public @Nullable Resource<Image> emptyArmorSlotChestplate() {
            return get("textures/item/empty_armor_slot_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> emptyArmorSlotHelmet() {
            return get("textures/item/empty_armor_slot_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> emptyArmorSlotLeggings() {
            return get("textures/item/empty_armor_slot_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> enderEye() {
            return get("textures/item/ender_eye.png");
        }

        @Override
        public @Nullable Resource<Image> enderPearl() {
            return get("textures/item/ender_pearl.png");
        }

        @Override
        public @Nullable Resource<Image> experienceBottle() {
            return get("textures/item/experience_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> feather() {
            return get("textures/item/feather.png");
        }

        @Override
        public @Nullable Resource<Image> fireball() {
            return get("textures/item/fire_charge.png");
        }

        @Override
        public @Nullable Resource<Image> fireworks() {
            return get("textures/item/firework_rocket.png");
        }

        @Override
        public @Nullable Resource<Image> fireworksCharge() {
            return get("textures/item/firework_star.png");
        }

        @Override
        public @Nullable Resource<Image> fireworksChargeOverlay() {
            return get("textures/item/firework_star_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> fishCooked() {
            return get("textures/item/cooked_cod.png");
        }

        @Override
        public @Nullable Resource<Image> fishRaw() {
            return get("textures/item/cod.png");
        }

        @Override
        public @Nullable Resource<Image> fishingRodCast() {
            return get("textures/item/fishing_rod_cast.png");
        }

        @Override
        public @Nullable Resource<Image> fishingRodUncast() {
            return get("textures/item/fishing_rod.png");
        }

        @Override
        public @Nullable Resource<Image> flint() {
            return get("textures/item/flint.png");
        }

        @Override
        public @Nullable Resource<Image> flintAndSteel() {
            return get("textures/item/flint_and_steel.png");
        }

        @Override
        public @Nullable Resource<Image> flowerPot() {
            return get("textures/item/flower_pot.png");
        }

        @Override
        public @Nullable Resource<Image> ghastTear() {
            return get("textures/item/ghast_tear.png");
        }

        @Override
        public @Nullable Resource<Image> glowstoneDust() {
            return get("textures/item/glowstone_dust.png");
        }

        @Override
        public @Nullable Resource<Image> goldAxe() {
            return get("textures/item/golden_axe.png");
        }

        @Override
        public @Nullable Resource<Image> goldBoots() {
            return get("textures/item/golden_boots.png");
        }

        @Override
        public @Nullable Resource<Image> goldChestplate() {
            return get("textures/item/golden_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> goldHelmet() {
            return get("textures/item/golden_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> goldHoe() {
            return get("textures/item/golden_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> goldHorseArmor() {
            return get("textures/item/golden_horse_armor.png");
        }

        @Override
        public @Nullable Resource<Image> goldIngot() {
            return get("textures/item/gold_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> goldLeggings() {
            return get("textures/item/golden_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> goldNugget() {
            return get("textures/item/gold_nugget.png");
        }

        @Override
        public @Nullable Resource<Image> goldPickaxe() {
            return get("textures/item/golden_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> goldShovel() {
            return get("textures/item/golden_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> goldSword() {
            return get("textures/item/golden_sword.png");
        }

        @Override
        public @Nullable Resource<Image> gunpowder() {
            return get("textures/item/gunpowder.png");
        }

        @Override
        public @Nullable Resource<Image> hopper() {
            return get("textures/item/hopper.png");
        }

        @Override
        public @Nullable Resource<Image> ironAxe() {
            return get("textures/item/iron_axe.png");
        }

        @Override
        public @Nullable Resource<Image> ironBoots() {
            return get("textures/item/iron_boots.png");
        }

        @Override
        public @Nullable Resource<Image> ironChestplate() {
            return get("textures/item/iron_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> ironHelmet() {
            return get("textures/item/iron_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> ironHoe() {
            return get("textures/item/iron_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> ironHorseArmor() {
            return get("textures/item/iron_horse_armor.png");
        }

        @Override
        public @Nullable Resource<Image> ironIngot() {
            return get("textures/item/iron_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> ironLeggings() {
            return get("textures/item/iron_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> ironPickaxe() {
            return get("textures/item/iron_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> ironShovel() {
            return get("textures/item/iron_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> ironSword() {
            return get("textures/item/iron_sword.png");
        }

        @Override
        public @Nullable Resource<Image> itemFrame() {
            return get("textures/item/item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> lead() {
            return get("textures/item/lead.png");
        }

        @Override
        public @Nullable Resource<Image> leather() {
            return get("textures/item/leather.png");
        }

        @Override
        public @Nullable Resource<Image> leatherBoots() {
            return get("textures/item/leather_boots.png");
        }

        @Override
        public @Nullable Resource<Image> leatherBootsOverlay() {
            return get("textures/item/leather_boots_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> leatherChestplate() {
            return get("textures/item/leather_chestplate.png");
        }

        @Override
        public @Nullable Resource<Image> leatherChestplateOverlay() {
            return get("textures/item/leather_chestplate_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> leatherHelmet() {
            return get("textures/item/leather_helmet.png");
        }

        @Override
        public @Nullable Resource<Image> leatherHelmetOverlay() {
            return get("textures/item/leather_helmet_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> leatherLeggings() {
            return get("textures/item/leather_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> leatherLeggingsOverlay() {
            return get("textures/item/leather_leggings_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> magmaCream() {
            return get("textures/item/magma_cream.png");
        }

        @Override
        public @Nullable Resource<Image> mapEmpty() {
            return get("textures/item/map.png");
        }

        @Override
        public @Nullable Resource<Image> mapFilled() {
            return get("textures/item/filled_map.png");
        }

        @Override
        public @Nullable Resource<Image> melon() {
            return get("textures/item/melon_slice.png");
        }

        @Override
        public @Nullable Resource<Image> melonSpeckled() {
            return get("textures/item/glistering_melon_slice.png");
        }

        @Override
        public @Nullable Resource<Image> minecartChest() {
            return get("textures/item/chest_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> minecartFurnace() {
            return get("textures/item/furnace_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> minecartHopper() {
            return get("textures/item/hopper_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> minecartNormal() {
            return get("textures/item/minecart.png");
        }

        @Override
        public @Nullable Resource<Image> minecartTnt() {
            return get("textures/item/tnt_minecart.png");
        }

        @Override
        public @Nullable Resource<Image> mushroomStew() {
            return get("textures/item/mushroom_stew.png");
        }

        @Override
        public @Nullable Resource<Image> nameTag() {
            return get("textures/item/name_tag.png");
        }

        @Override
        public @Nullable Resource<Image> netherStar() {
            return get("textures/item/nether_star.png");
        }

        @Override
        public @Nullable Resource<Image> netherWart() {
            return get("textures/item/nether_wart.png");
        }

        @Override
        public @Nullable Resource<Image> netherbrick() {
            return get("textures/item/nether_brick.png");
        }

        @Override
        public @Nullable Resource<Image> painting() {
            return get("textures/item/painting.png");
        }

        @Override
        public @Nullable Resource<Image> paper() {
            return get("textures/item/paper.png");
        }

        @Override
        public @Nullable Resource<Image> porkchopCooked() {
            return get("textures/item/cooked_porkchop.png");
        }

        @Override
        public @Nullable Resource<Image> porkchopRaw() {
            return get("textures/item/porkchop.png");
        }

        @Override
        public @Nullable Resource<Image> potato() {
            return get("textures/item/potato.png");
        }

        @Override
        public @Nullable Resource<Image> potatoBaked() {
            return get("textures/item/baked_potato.png");
        }

        @Override
        public @Nullable Resource<Image> potatoPoisonous() {
            return get("textures/item/poisonous_potato.png");
        }

        @Override
        public @Nullable Resource<Image> potionBottleDrinkable() {
            return get("textures/item/potion.png");
        }

        @Override
        public @Nullable Resource<Image> potionBottleEmpty() {
            return get("textures/item/glass_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> potionBottleSplash() {
            return get("textures/item/splash_potion.png");
        }

        @Override
        public @Nullable Resource<Image> potionOverlay() {
            return get("textures/item/potion_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> pumpkinPie() {
            return get("textures/item/pumpkin_pie.png");
        }

        @Override
        public @Nullable Resource<Image> quartz() {
            return get("textures/item/quartz.png");
        }

        @Override
        public @Nullable Resource<Image> quiver() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> record11() {
            return get("textures/item/music_disc_11.png");
        }

        @Override
        public @Nullable Resource<Image> record13() {
            return get("textures/item/music_disc_13.png");
        }

        @Override
        public @Nullable Resource<Image> recordBlocks() {
            return get("textures/item/music_disc_blocks.png");
        }

        @Override
        public @Nullable Resource<Image> recordCat() {
            return get("textures/item/music_disc_cat.png");
        }

        @Override
        public @Nullable Resource<Image> recordChirp() {
            return get("textures/item/music_disc_chirp.png");
        }

        @Override
        public @Nullable Resource<Image> recordFar() {
            return get("textures/item/music_disc_far.png");
        }

        @Override
        public @Nullable Resource<Image> recordMall() {
            return get("textures/item/music_disc_mall.png");
        }

        @Override
        public @Nullable Resource<Image> recordMellohi() {
            return get("textures/item/music_disc_mellohi.png");
        }

        @Override
        public @Nullable Resource<Image> recordStal() {
            return get("textures/item/music_disc_stal.png");
        }

        @Override
        public @Nullable Resource<Image> recordStrad() {
            return get("textures/item/music_disc_strad.png");
        }

        @Override
        public @Nullable Resource<Image> recordWait() {
            return get("textures/item/music_disc_wait.png");
        }

        @Override
        public @Nullable Resource<Image> recordWard() {
            return get("textures/item/music_disc_ward.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneDust() {
            return get("textures/item/redstone.png");
        }

        @Override
        public @Nullable Resource<Image> reeds() {
            return get("textures/item/sugar_cane.png");
        }

        @Override
        public @Nullable Resource<Image> repeater() {
            return get("textures/item/repeater.png");
        }

        @Override
        public @Nullable Resource<Image> rottenFlesh() {
            return get("textures/item/rotten_flesh.png");
        }

        @Override
        public @Nullable Resource<Image> ruby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> saddle() {
            return get("textures/item/saddle.png");
        }

        @Override
        public @Nullable Resource<Image> seedsMelon() {
            return get("textures/item/melon_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> seedsPumpkin() {
            return get("textures/item/pumpkin_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> seedsWheat() {
            return get("textures/item/wheat_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> shears() {
            return get("textures/item/shears.png");
        }

        @Override
        public @Nullable Resource<Image> sign() {
            return get("textures/item/oak_sign.png");
        }

        @Override
        public @Nullable Resource<Image> skullCreeper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> skullSkeleton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> skullSteve() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> skullWither() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> skullZombie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> slimeball() {
            return get("textures/item/slime_ball.png");
        }

        @Override
        public @Nullable Resource<Image> snowball() {
            return get("textures/item/snowball.png");
        }

        @Override
        public @Nullable Resource<Image> spawnEgg() {
            return get("textures/item/spawn_egg.png");
        }

        @Override
        public @Nullable Resource<Image> spawnEggOverlay() {
            return get("textures/item/spawn_egg_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> spiderEye() {
            return get("textures/item/spider_eye.png");
        }

        @Override
        public @Nullable Resource<Image> spiderEyeFermented() {
            return get("textures/item/fermented_spider_eye.png");
        }

        @Override
        public @Nullable Resource<Image> stick() {
            return get("textures/item/stick.png");
        }

        @Override
        public @Nullable Resource<Image> stoneAxe() {
            return get("textures/item/stone_axe.png");
        }

        @Override
        public @Nullable Resource<Image> stoneHoe() {
            return get("textures/item/stone_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> stonePickaxe() {
            return get("textures/item/stone_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> stoneShovel() {
            return get("textures/item/stone_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> stoneSword() {
            return get("textures/item/stone_sword.png");
        }

        @Override
        public @Nullable Resource<Image> string() {
            return get("textures/item/string.png");
        }

        @Override
        public @Nullable Resource<Image> sugar() {
            return get("textures/item/sugar.png");
        }

        @Override
        public @Nullable Resource<Image> wheat() {
            return get("textures/item/wheat.png");
        }

        @Override
        public @Nullable Resource<Image> woodAxe() {
            return get("textures/item/wooden_axe.png");
        }

        @Override
        public @Nullable Resource<Image> woodHoe() {
            return get("textures/item/wooden_hoe.png");
        }

        @Override
        public @Nullable Resource<Image> woodPickaxe() {
            return get("textures/item/wooden_pickaxe.png");
        }

        @Override
        public @Nullable Resource<Image> woodShovel() {
            return get("textures/item/wooden_shovel.png");
        }

        @Override
        public @Nullable Resource<Image> woodSword() {
            return get("textures/item/wooden_sword.png");
        }

    }

    static class ImagesMapImpl implements ImagesMap {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesMapImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> mapBackground() {
            return get("textures/map/map_background.png");
        }

        @Override
        public @Nullable Resource<Image> mapIcons() {
            return null;
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesMiscImpl extends Minecraft142PlatformImpl.ImagesMiscImpl implements ImagesMisc {

        public ImagesMiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> enchantedItemGlint() {
            return get("textures/misc/enchanted_glint_item.png");
        }

        @Override
        public @Nullable Resource<Image> underwater() {
            return get("textures/misc/underwater.png");
        }

        @Override
        public @Nullable Resource<Image> unknownPack() {
            return get("textures/misc/unknown_pack.png");
        }

    }

    static class ImagesModelsImpl implements ImagesModels {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesModelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> armorChainmailLayer1() {
            return get("textures/models/armor/chainmail_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> armorChainmailLayer2() {
            return get("textures/models/armor/chainmail_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> armorDiamondLayer1() {
            return get("textures/models/armor/diamond_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> armorDiamondLayer2() {
            return get("textures/models/armor/diamond_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> armorGoldLayer1() {
            return get("textures/models/armor/gold_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> armorGoldLayer2() {
            return get("textures/models/armor/gold_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> armorIronLayer1() {
            return get("textures/models/armor/iron_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> armorIronLayer2() {
            return get("textures/models/armor/iron_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> armorLeatherLayer1() {
            return get("textures/models/armor/leather_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> armorLeatherLayer1Overlay() {
            return get("textures/models/armor/leather_layer_1_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> armorLeatherLayer2() {
            return get("textures/models/armor/leather_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> armorLeatherLayer2Overlay() {
            return get("textures/models/armor/leather_layer_2_overlay.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesPaintingImpl implements ImagesPainting {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesPaintingImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> paintingsKristofferZetterstrand() {
            return null;
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesParticleImpl implements ImagesParticle {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> footprint() {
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

    static class ModelsBlockImpl extends Minecraft150PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blackCarpet() {
            return get("models/block/black_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blackTerracotta() {
            return get("models/block/black_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blueCarpet() {
            return get("models/block/blue_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blueTerracotta() {
            return get("models/block/blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> brownCarpet() {
            return get("models/block/brown_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> brownTerracotta() {
            return get("models/block/brown_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> coalBlock() {
            return get("models/block/coal_block.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCarpet() {
            return get("models/block/cyan_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> cyanTerracotta() {
            return get("models/block/cyan_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> grayCarpet() {
            return get("models/block/gray_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> grayTerracotta() {
            return get("models/block/gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> greenCarpet() {
            return get("models/block/green_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> greenTerracotta() {
            return get("models/block/green_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hayBlock() {
            return get("models/block/hay_block.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCarpet() {
            return get("models/block/light_blue_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueTerracotta() {
            return get("models/block/light_blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCarpet() {
            return get("models/block/light_gray_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayTerracotta() {
            return get("models/block/light_gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> limeCarpet() {
            return get("models/block/lime_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> limeTerracotta() {
            return get("models/block/lime_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCarpet() {
            return get("models/block/magenta_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> magentaTerracotta() {
            return get("models/block/magenta_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCarpet() {
            return get("models/block/orange_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> orangeTerracotta() {
            return get("models/block/orange_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCarpet() {
            return get("models/block/pink_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> pinkTerracotta() {
            return get("models/block/pink_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCarpet() {
            return get("models/block/purple_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> purpleTerracotta() {
            return get("models/block/purple_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> redCarpet() {
            return get("models/block/red_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> redTerracotta() {
            return get("models/block/red_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> terracotta() {
            return get("models/block/terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCarpet() {
            return get("models/block/white_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> whiteTerracotta() {
            return get("models/block/white_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCarpet() {
            return get("models/block/yellow_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> yellowTerracotta() {
            return get("models/block/yellow_terracotta.json");
        }

    }

    static class ModelsItemImpl extends Minecraft150PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blackCarpet() {
            return get("models/item/black_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blackTerracotta() {
            return get("models/item/black_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blueCarpet() {
            return get("models/item/blue_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blueTerracotta() {
            return get("models/item/blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> brownCarpet() {
            return get("models/item/brown_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> brownTerracotta() {
            return get("models/item/brown_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> coalBlock() {
            return get("models/item/coal_block.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCarpet() {
            return get("models/item/cyan_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> cyanTerracotta() {
            return get("models/item/cyan_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHorseArmor() {
            return get("models/item/diamond_horse_armor.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHorseArmor() {
            return get("models/item/golden_horse_armor.json");
        }

        @Override
        public @Nullable Resource<Model> grayCarpet() {
            return get("models/item/gray_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> grayTerracotta() {
            return get("models/item/gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> greenCarpet() {
            return get("models/item/green_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> greenTerracotta() {
            return get("models/item/green_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> hayBlock() {
            return get("models/item/hay_block.json");
        }

        @Override
        public @Nullable Resource<Model> horseSpawnEgg() {
            return get("models/item/horse_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> ironHorseArmor() {
            return get("models/item/iron_horse_armor.json");
        }

        @Override
        public @Nullable Resource<Model> lead() {
            return get("models/item/lead.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCarpet() {
            return get("models/item/light_blue_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueTerracotta() {
            return get("models/item/light_blue_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCarpet() {
            return get("models/item/light_gray_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayTerracotta() {
            return get("models/item/light_gray_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> limeCarpet() {
            return get("models/item/lime_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> limeTerracotta() {
            return get("models/item/lime_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCarpet() {
            return get("models/item/magenta_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> magentaTerracotta() {
            return get("models/item/magenta_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> nameTag() {
            return get("models/item/name_tag.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCarpet() {
            return get("models/item/orange_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> orangeTerracotta() {
            return get("models/item/orange_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCarpet() {
            return get("models/item/pink_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> pinkTerracotta() {
            return get("models/item/pink_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCarpet() {
            return get("models/item/purple_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> purpleTerracotta() {
            return get("models/item/purple_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> redCarpet() {
            return get("models/item/red_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> redTerracotta() {
            return get("models/item/red_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> terracotta() {
            return get("models/item/terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCarpet() {
            return get("models/item/white_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> whiteTerracotta() {
            return get("models/item/white_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCarpet() {
            return get("models/item/yellow_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> yellowTerracotta() {
            return get("models/item/yellow_terracotta.json");
        }

    }

    static class LanguagesImpl extends Minecraft150PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> faIr() {
            return get("lang/fa_ir.json");
        }

        @Override
        public @Nullable Resource<Language> filPh() {
            return get("lang/fil_ph.json");
        }

        @Override
        public @Nullable Resource<Language> hyAm() {
            return get("lang/hy_am.json");
        }

        @Override
        public @Nullable Resource<Language> laLa() {
            return get("lang/la_la.json");
        }

        @Override
        public @Nullable Resource<Language> lbLu() {
            return get("lang/lb_lu.json");
        }

        @Override
        public @Nullable Resource<Language> ocFr() {
            return get("lang/oc_fr.json");
        }

    }

}
