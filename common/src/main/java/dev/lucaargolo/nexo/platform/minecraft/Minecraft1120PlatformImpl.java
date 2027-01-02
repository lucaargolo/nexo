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
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft146Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftColors;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1120PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1120Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1110Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft190Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1110Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Keys keys;
    private @Nullable Colors colors;

    public Minecraft1120PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.12";
    }

    @Override
    public int dataVersion() {
        return 1139;
    }

    @Override
    public int assetVersion() {
        return 3;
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
    public @NotNull Minecraft1110Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1110PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft190PlatformImpl.BiomesImpl(this.nexo);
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
    public @NotNull Minecraft1110Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1110PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new AttributesImpl(this.nexo);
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
    public @NotNull Minecraft180Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft180PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Colors colors() {
        if (this.colors == null) {
            this.colors = new ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(522, Minecraft1120PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(721, Minecraft1120PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(96, Minecraft1120PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(685, Minecraft1120PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(77, Minecraft1110PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(517, Minecraft1120PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(88, Minecraft190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(98, Minecraft1120PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(12, Minecraft1110PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(61, Minecraft1120PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(12, Minecraft1120PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "black_concrete", "black_concrete_powder", "black_glazed_terracotta", "blue_concrete", "blue_concrete_powder", "blue_glazed_terracotta", "brown_concrete", "brown_concrete_powder",
                "brown_glazed_terracotta", "cyan_concrete", "cyan_concrete_powder", "cyan_glazed_terracotta", "gray_concrete", "gray_concrete_powder", "gray_glazed_terracotta", "green_concrete",
                "green_concrete_powder", "green_glazed_terracotta", "light_blue_concrete", "light_blue_concrete_powder", "light_blue_glazed_terracotta", "light_gray_concrete", "light_gray_concrete_powder", "lime_concrete",
                "lime_concrete_powder", "lime_glazed_terracotta", "magenta_concrete", "magenta_concrete_powder", "magenta_glazed_terracotta", "orange_concrete", "orange_concrete_powder", "orange_glazed_terracotta",
                "pink_concrete", "pink_concrete_powder", "pink_glazed_terracotta", "purple_concrete", "purple_concrete_powder", "purple_glazed_terracotta", "red_concrete", "red_concrete_powder",
                "red_glazed_terracotta", "white_concrete", "white_concrete_powder", "white_glazed_terracotta", "yellow_concrete", "yellow_concrete_powder", "yellow_glazed_terracotta"
        );
        map.put("concrete", "white_concrete");
        map.put("concrete_powder", "white_concrete_powder");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyItemsMap(map);
        removeAll(map, "totem");
        putSame(map,
                "black_bed", "black_concrete", "black_concrete_powder", "black_glazed_terracotta", "blue_bed", "blue_concrete", "blue_concrete_powder", "blue_glazed_terracotta",
                "brown_bed", "brown_concrete", "brown_concrete_powder", "brown_glazed_terracotta", "cyan_bed", "cyan_concrete", "cyan_concrete_powder", "cyan_glazed_terracotta",
                "gray_bed", "gray_concrete", "gray_concrete_powder", "gray_glazed_terracotta", "green_bed", "green_concrete", "green_concrete_powder", "green_glazed_terracotta",
                "iron_nugget", "knowledge_book", "light_blue_bed", "light_blue_concrete", "light_blue_concrete_powder", "light_blue_glazed_terracotta", "light_gray_bed", "light_gray_concrete",
                "light_gray_concrete_powder", "light_gray_glazed_terracotta", "lime_bed", "lime_concrete", "lime_concrete_powder", "lime_glazed_terracotta", "magenta_bed", "magenta_concrete",
                "magenta_concrete_powder", "magenta_glazed_terracotta", "orange_bed", "orange_concrete", "orange_concrete_powder", "orange_glazed_terracotta", "pink_bed", "pink_concrete",
                "pink_concrete_powder", "pink_glazed_terracotta", "purple_bed", "purple_concrete", "purple_concrete_powder", "purple_glazed_terracotta", "red_concrete", "red_concrete_powder",
                "red_glazed_terracotta", "white_bed", "white_concrete", "white_concrete_powder", "white_glazed_terracotta", "yellow_bed", "yellow_concrete", "yellow_concrete_powder",
                "yellow_glazed_terracotta"
        );
        map.put("bed", "white_bed");
        map.put("concrete", "white_concrete");
        map.put("concrete_powder", "white_concrete_powder");
        map.put("silver_glazed_terracotta", "light_gray_glazed_terracotta");
    }

    static void applyItemCategoriesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft131PlatformImpl.applyItemCategoriesMap(map);
        removeAll(map, "materials");
        putSame(map, "hotbar");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyEntitiesMap(map);
        putSame(map, "illusioner", "parrot");
        map.put("illusion_illager", "illusioner");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.end_portal.spawn", "block.end_portal_frame.fill", "block.note_block.bell", "block.note_block.chime", "block.note_block.flute", "block.note_block.guitar", "block.note_block.xylophone", "entity.boat.paddle_land",
                "entity.boat.paddle_water", "entity.ender_eye.death", "entity.fishing_bobber.retrieve", "entity.illusioner.ambient", "entity.illusioner.cast_spell", "entity.illusioner.death", "entity.illusioner.hurt", "entity.illusioner.mirror_move",
                "entity.illusioner.prepare_blindness", "entity.illusioner.prepare_mirror", "entity.parrot.ambient", "entity.parrot.death", "entity.parrot.eat", "entity.parrot.fly", "entity.parrot.hurt", "entity.parrot.imitate.blaze",
                "entity.parrot.imitate.creeper", "entity.parrot.imitate.elder_guardian", "entity.parrot.imitate.ender_dragon", "entity.parrot.imitate.endermite", "entity.parrot.imitate.evoker", "entity.parrot.imitate.ghast", "entity.parrot.imitate.husk", "entity.parrot.imitate.illusioner",
                "entity.parrot.imitate.magma_cube", "entity.parrot.imitate.shulker", "entity.parrot.imitate.silverfish", "entity.parrot.imitate.skeleton", "entity.parrot.imitate.slime", "entity.parrot.imitate.spider", "entity.parrot.imitate.stray", "entity.parrot.imitate.vex",
                "entity.parrot.imitate.vindicator", "entity.parrot.imitate.witch", "entity.parrot.imitate.wither", "entity.parrot.imitate.wither_skeleton", "entity.parrot.imitate.zombie", "entity.parrot.imitate.zombie_villager", "entity.parrot.step", "entity.player.hurt_drown",
                "entity.player.hurt_on_fire", "ui.toast.challenge_complete", "ui.toast.in", "ui.toast.out"
        );
        map.put("block.note.bell", "block.note_block.bell");
        map.put("block.note.chime", "block.note_block.chime");
        map.put("block.note.flute", "block.note_block.flute");
        map.put("block.note.guitar", "block.note_block.guitar");
        map.put("block.note.xylophone", "block.note_block.xylophone");
        map.put("entity.bobber.retrieve", "entity.fishing_bobber.retrieve");
        map.put("entity.endereye.death", "entity.ender_eye.death");
        map.put("entity.illusion_illager.ambient", "entity.illusioner.ambient");
        map.put("entity.illusion_illager.cast_spell", "entity.illusioner.cast_spell");
        map.put("entity.illusion_illager.death", "entity.illusioner.death");
        map.put("entity.illusion_illager.hurt", "entity.illusioner.hurt");
        map.put("entity.illusion_illager.mirror_move", "entity.illusioner.mirror_move");
        map.put("entity.illusion_illager.prepare_blindness", "entity.illusioner.prepare_blindness");
        map.put("entity.illusion_illager.prepare_mirror", "entity.illusioner.prepare_mirror");
        map.put("entity.parrot.imitate.enderdragon", "entity.parrot.imitate.ender_dragon");
        map.put("entity.parrot.imitate.enderman", "entity.enderman.ambient");
        map.put("entity.parrot.imitate.evocation_illager", "entity.parrot.imitate.evoker");
        map.put("entity.parrot.imitate.illusion_illager", "entity.parrot.imitate.illusioner");
        map.put("entity.parrot.imitate.magmacube", "entity.parrot.imitate.magma_cube");
        map.put("entity.parrot.imitate.polar_bear", "entity.polar_bear.ambient");
        map.put("entity.parrot.imitate.vindication_illager", "entity.parrot.imitate.vindicator");
        map.put("entity.parrot.imitate.wolf", "entity.wolf.ambient");
        map.put("entity.parrot.imitate.zombie_pigman", "entity.zombified_piglin.ambient");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/black_concrete", "blocks/black_concrete_powder", "blocks/black_glazed_terracotta", "blocks/blue_concrete", "blocks/blue_concrete_powder", "blocks/blue_glazed_terracotta", "blocks/brown_concrete", "blocks/brown_concrete_powder",
                "blocks/brown_glazed_terracotta", "blocks/cyan_concrete", "blocks/cyan_concrete_powder", "blocks/cyan_glazed_terracotta", "blocks/gray_concrete", "blocks/gray_concrete_powder", "blocks/gray_glazed_terracotta", "blocks/green_concrete",
                "blocks/green_concrete_powder", "blocks/green_glazed_terracotta", "blocks/light_blue_concrete", "blocks/light_blue_concrete_powder", "blocks/light_blue_glazed_terracotta", "blocks/light_gray_concrete", "blocks/light_gray_concrete_powder", "blocks/lime_concrete",
                "blocks/lime_concrete_powder", "blocks/lime_glazed_terracotta", "blocks/magenta_concrete", "blocks/magenta_concrete_powder", "blocks/magenta_glazed_terracotta", "blocks/orange_concrete", "blocks/orange_concrete_powder", "blocks/orange_glazed_terracotta",
                "blocks/pink_concrete", "blocks/pink_concrete_powder", "blocks/pink_glazed_terracotta", "blocks/purple_concrete", "blocks/purple_concrete_powder", "blocks/purple_glazed_terracotta", "blocks/red_concrete", "blocks/red_concrete_powder",
                "blocks/red_glazed_terracotta", "blocks/white_concrete", "blocks/white_concrete_powder", "blocks/white_glazed_terracotta", "blocks/yellow_concrete", "blocks/yellow_concrete_powder", "blocks/yellow_glazed_terracotta", "entities/parrot"
        );
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1102PlatformImpl.applyDecorationsMap(map);
        putSame(map, "end_gateway_return");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1110PlatformImpl.applyCommandsMap(map);
        putSame(map, "advancement", "function", "recipe", "reload");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft191PlatformImpl.applyDataMap(map);
        map.put("generic.flying_speed", "generic/flying_speed");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1110Platform.SoundsItem item;
        private @Nullable Minecraft190Platform.SoundsMusic music;
        private @Nullable Minecraft172Platform.SoundsMusicDisc musicDisc;
        private @Nullable SoundsUi ui;
        private @Nullable Minecraft190Platform.SoundsWeather weather;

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
        public @NotNull Minecraft1110Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft1110PlatformImpl.SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft190Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft190PlatformImpl.SoundsMusicImpl(this.nexo);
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
        public @NotNull SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new SoundsUiImpl(this.nexo);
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
        private @Nullable Minecraft1110Platform.LootsChest chest;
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
        public @NotNull Minecraft1110Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft1110PlatformImpl.LootsChestImpl(this.nexo);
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
        private @Nullable Minecraft180Platform.ImagesMisc misc;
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
        public @NotNull Minecraft180Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft180PlatformImpl.ImagesMiscImpl(this.nexo);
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
        private @Nullable Minecraft190Platform.BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable Minecraft190Platform.FluidSounds fluidSound;
        private @Nullable Minecraft190Platform.SoundChannels soundChannel;
        private @Nullable Minecraft100Platform.BiomeColors biomeColor;
        private @Nullable Minecraft172Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable Minecraft142Platform.SpawnCategories spawnCategory;
        private @Nullable Minecraft180Platform.RenderLayers renderLayer;
        private @Nullable Minecraft190Platform.ModelTransforms modelTransform;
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
        public @NotNull Minecraft190Platform.BlockSounds blockSound() {
            if (this.blockSound == null) {
                this.blockSound = new Minecraft190PlatformImpl.BlockSoundsImpl(this.nexo);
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
        public @NotNull BlockMobilities blockMobility() {
            if (this.blockMobility == null) {
                this.blockMobility = new BlockMobilitiesImpl(this.nexo);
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
        public @NotNull Minecraft190Platform.FluidSounds fluidSound() {
            if (this.fluidSound == null) {
                this.fluidSound = new Minecraft190PlatformImpl.FluidSoundsImpl(this.nexo);
            }
            return this.fluidSound;
        }

        @Override
        public @NotNull Minecraft190Platform.SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new Minecraft190PlatformImpl.SoundChannelsImpl(this.nexo);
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
        public @NotNull Minecraft180Platform.RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new Minecraft180PlatformImpl.RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull Minecraft190Platform.ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new Minecraft190PlatformImpl.ModelTransformsImpl(this.nexo);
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

    static class ColorsImpl implements Colors {

        private @Nullable Minecraft100Platform.ColorsDye dye;
        private @Nullable Minecraft146Platform.ColorsFirework firework;
        private @Nullable ColorsMap map;
        private @Nullable Minecraft100Platform.ColorsText text;

        @Override
        public @NotNull Minecraft100Platform.ColorsDye dye() {
            if (this.dye == null) {
                this.dye = new Minecraft100PlatformImpl.ColorsDyeImpl();
            }
            return this.dye;
        }

        @Override
        public @NotNull Minecraft146Platform.ColorsFirework firework() {
            if (this.firework == null) {
                this.firework = new Minecraft146PlatformImpl.ColorsFireworkImpl();
            }
            return this.firework;
        }

        @Override
        public @NotNull ColorsMap map() {
            if (this.map == null) {
                this.map = new ColorsMapImpl();
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft100Platform.ColorsText text() {
            if (this.text == null) {
                this.text = new Minecraft100PlatformImpl.ColorsTextImpl();
            }
            return this.text;
        }

    }

    static class BlocksImpl extends Minecraft1110PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackConcrete() {
            return get("black_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackConcretePowder() {
            return get("black_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackGlazedTerracotta() {
            return get("black_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueConcrete() {
            return get("blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueConcretePowder() {
            return get("blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueGlazedTerracotta() {
            return get("blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownConcrete() {
            return get("brown_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownConcretePowder() {
            return get("brown_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownGlazedTerracotta() {
            return get("brown_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanConcrete() {
            return get("cyan_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanConcretePowder() {
            return get("cyan_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanGlazedTerracotta() {
            return get("cyan_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayConcrete() {
            return get("gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayConcretePowder() {
            return get("gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayGlazedTerracotta() {
            return get("gray_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenConcrete() {
            return get("green_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenConcretePowder() {
            return get("green_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenGlazedTerracotta() {
            return get("green_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueConcrete() {
            return get("light_blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueConcretePowder() {
            return get("light_blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueGlazedTerracotta() {
            return get("light_blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayConcrete() {
            return get("light_gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayConcretePowder() {
            return get("light_gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeConcrete() {
            return get("lime_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeConcretePowder() {
            return get("lime_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeGlazedTerracotta() {
            return get("lime_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaConcrete() {
            return get("magenta_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaConcretePowder() {
            return get("magenta_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaGlazedTerracotta() {
            return get("magenta_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeConcrete() {
            return get("orange_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeConcretePowder() {
            return get("orange_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeGlazedTerracotta() {
            return get("orange_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkConcrete() {
            return get("pink_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkConcretePowder() {
            return get("pink_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkGlazedTerracotta() {
            return get("pink_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleConcrete() {
            return get("purple_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleConcretePowder() {
            return get("purple_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleGlazedTerracotta() {
            return get("purple_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redConcrete() {
            return get("red_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redConcretePowder() {
            return get("red_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redGlazedTerracotta() {
            return get("red_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteConcrete() {
            return get("white_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteConcretePowder() {
            return get("white_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteGlazedTerracotta() {
            return get("white_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowConcrete() {
            return get("yellow_concrete");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowConcretePowder() {
            return get("yellow_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowGlazedTerracotta() {
            return get("yellow_glazed_terracotta");
        }

    }

    static class ItemsImpl extends Minecraft1110PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackBed() {
            return get("black_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackConcrete() {
            return get("black_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackConcretePowder() {
            return get("black_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackGlazedTerracotta() {
            return get("black_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueBed() {
            return get("blue_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueConcrete() {
            return get("blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueConcretePowder() {
            return get("blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueGlazedTerracotta() {
            return get("blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownBed() {
            return get("brown_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownConcrete() {
            return get("brown_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownConcretePowder() {
            return get("brown_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownGlazedTerracotta() {
            return get("brown_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanBed() {
            return get("cyan_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanConcrete() {
            return get("cyan_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanConcretePowder() {
            return get("cyan_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanGlazedTerracotta() {
            return get("cyan_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayBed() {
            return get("gray_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayConcrete() {
            return get("gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayConcretePowder() {
            return get("gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayGlazedTerracotta() {
            return get("gray_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenBed() {
            return get("green_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenConcrete() {
            return get("green_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenConcretePowder() {
            return get("green_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenGlazedTerracotta() {
            return get("green_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironNugget() {
            return get("iron_nugget");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> knowledgeBook() {
            return get("knowledge_book");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueBed() {
            return get("light_blue_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueConcrete() {
            return get("light_blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueConcretePowder() {
            return get("light_blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueGlazedTerracotta() {
            return get("light_blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayBed() {
            return get("light_gray_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayConcrete() {
            return get("light_gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayConcretePowder() {
            return get("light_gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayGlazedTerracotta() {
            return get("light_gray_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeBed() {
            return get("lime_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeConcrete() {
            return get("lime_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeConcretePowder() {
            return get("lime_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeGlazedTerracotta() {
            return get("lime_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaBed() {
            return get("magenta_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaConcrete() {
            return get("magenta_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaConcretePowder() {
            return get("magenta_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaGlazedTerracotta() {
            return get("magenta_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeBed() {
            return get("orange_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeConcrete() {
            return get("orange_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeConcretePowder() {
            return get("orange_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeGlazedTerracotta() {
            return get("orange_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkBed() {
            return get("pink_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkConcrete() {
            return get("pink_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkConcretePowder() {
            return get("pink_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkGlazedTerracotta() {
            return get("pink_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleBed() {
            return get("purple_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleConcrete() {
            return get("purple_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleConcretePowder() {
            return get("purple_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleGlazedTerracotta() {
            return get("purple_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redConcrete() {
            return get("red_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redConcretePowder() {
            return get("red_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redGlazedTerracotta() {
            return get("red_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteBed() {
            return get("white_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteConcrete() {
            return get("white_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteConcretePowder() {
            return get("white_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteGlazedTerracotta() {
            return get("white_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowBed() {
            return get("yellow_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowConcrete() {
            return get("yellow_concrete");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowConcretePowder() {
            return get("yellow_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowGlazedTerracotta() {
            return get("yellow_glazed_terracotta");
        }

    }

    static class ItemCategoriesImpl extends Minecraft131PlatformImpl.ItemCategoriesImpl implements ItemCategories {

        public ItemCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemCategoryBase> hotbar() {
            return get("hotbar");
        }

    }

    static class EntitiesImpl extends Minecraft1110PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> illusioner() {
            return get("illusioner");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> parrot() {
            return get("parrot");
        }

    }

    static class SoundsBlockImpl extends Minecraft1110PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endPortalSpawn() {
            return get("block.end_portal.spawn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endPortalFrameFill() {
            return get("block.end_portal_frame.fill");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockBell() {
            return get("block.note_block.bell");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockChime() {
            return get("block.note_block.chime");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockFlute() {
            return get("block.note_block.flute");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockGuitar() {
            return get("block.note_block.guitar");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockXylophone() {
            return get("block.note_block.xylophone");
        }

    }

    static class SoundsEntityImpl extends Minecraft1110PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boatPaddleLand() {
            return get("entity.boat.paddle_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boatPaddleWater() {
            return get("entity.boat.paddle_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderEyeDeath() {
            return get("entity.ender_eye.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fishingBobberRetrieve() {
            return get("entity.fishing_bobber.retrieve");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> illusionerAmbient() {
            return get("entity.illusioner.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> illusionerCastSpell() {
            return get("entity.illusioner.cast_spell");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> illusionerDeath() {
            return get("entity.illusioner.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> illusionerHurt() {
            return get("entity.illusioner.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> illusionerMirrorMove() {
            return get("entity.illusioner.mirror_move");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> illusionerPrepareBlindness() {
            return get("entity.illusioner.prepare_blindness");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> illusionerPrepareMirror() {
            return get("entity.illusioner.prepare_mirror");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotAmbient() {
            return get("entity.parrot.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotDeath() {
            return get("entity.parrot.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotEat() {
            return get("entity.parrot.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotFly() {
            return get("entity.parrot.fly");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotHurt() {
            return get("entity.parrot.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateBlaze() {
            return get("entity.parrot.imitate.blaze");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateCreeper() {
            return get("entity.parrot.imitate.creeper");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateElderGuardian() {
            return get("entity.parrot.imitate.elder_guardian");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateEnderDragon() {
            return get("entity.parrot.imitate.ender_dragon");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateEndermite() {
            return get("entity.parrot.imitate.endermite");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateEvoker() {
            return get("entity.parrot.imitate.evoker");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateGhast() {
            return get("entity.parrot.imitate.ghast");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateHusk() {
            return get("entity.parrot.imitate.husk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateIllusioner() {
            return get("entity.parrot.imitate.illusioner");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateMagmaCube() {
            return get("entity.parrot.imitate.magma_cube");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateShulker() {
            return get("entity.parrot.imitate.shulker");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateSilverfish() {
            return get("entity.parrot.imitate.silverfish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateSkeleton() {
            return get("entity.parrot.imitate.skeleton");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateSlime() {
            return get("entity.parrot.imitate.slime");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateSpider() {
            return get("entity.parrot.imitate.spider");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateStray() {
            return get("entity.parrot.imitate.stray");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateVex() {
            return get("entity.parrot.imitate.vex");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateVindicator() {
            return get("entity.parrot.imitate.vindicator");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateWitch() {
            return get("entity.parrot.imitate.witch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateWither() {
            return get("entity.parrot.imitate.wither");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateWitherSkeleton() {
            return get("entity.parrot.imitate.wither_skeleton");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateZombie() {
            return get("entity.parrot.imitate.zombie");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateZombieVillager() {
            return get("entity.parrot.imitate.zombie_villager");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotStep() {
            return get("entity.parrot.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerHurtDrown() {
            return get("entity.player.hurt_drown");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerHurtOnFire() {
            return get("entity.player.hurt_on_fire");
        }

    }

    static class SoundsUiImpl extends Minecraft100PlatformImpl.SoundsUiImpl implements SoundsUi {

        public SoundsUiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> toastChallengeComplete() {
            return get("ui.toast.challenge_complete");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> toastIn() {
            return get("ui.toast.in");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> toastOut() {
            return get("ui.toast.out");
        }

    }

    static class LootsBlockImpl extends Minecraft1110PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackConcrete() {
            return get("blocks/black_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackConcretePowder() {
            return get("blocks/black_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackGlazedTerracotta() {
            return get("blocks/black_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueConcrete() {
            return get("blocks/blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueConcretePowder() {
            return get("blocks/blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueGlazedTerracotta() {
            return get("blocks/blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownConcrete() {
            return get("blocks/brown_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownConcretePowder() {
            return get("blocks/brown_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownGlazedTerracotta() {
            return get("blocks/brown_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanConcrete() {
            return get("blocks/cyan_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanConcretePowder() {
            return get("blocks/cyan_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanGlazedTerracotta() {
            return get("blocks/cyan_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayConcrete() {
            return get("blocks/gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayConcretePowder() {
            return get("blocks/gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayGlazedTerracotta() {
            return get("blocks/gray_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenConcrete() {
            return get("blocks/green_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenConcretePowder() {
            return get("blocks/green_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenGlazedTerracotta() {
            return get("blocks/green_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueConcrete() {
            return get("blocks/light_blue_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueConcretePowder() {
            return get("blocks/light_blue_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueGlazedTerracotta() {
            return get("blocks/light_blue_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayConcrete() {
            return get("blocks/light_gray_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayConcretePowder() {
            return get("blocks/light_gray_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeConcrete() {
            return get("blocks/lime_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeConcretePowder() {
            return get("blocks/lime_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeGlazedTerracotta() {
            return get("blocks/lime_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaConcrete() {
            return get("blocks/magenta_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaConcretePowder() {
            return get("blocks/magenta_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaGlazedTerracotta() {
            return get("blocks/magenta_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeConcrete() {
            return get("blocks/orange_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeConcretePowder() {
            return get("blocks/orange_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeGlazedTerracotta() {
            return get("blocks/orange_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkConcrete() {
            return get("blocks/pink_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkConcretePowder() {
            return get("blocks/pink_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkGlazedTerracotta() {
            return get("blocks/pink_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleConcrete() {
            return get("blocks/purple_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleConcretePowder() {
            return get("blocks/purple_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleGlazedTerracotta() {
            return get("blocks/purple_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redConcrete() {
            return get("blocks/red_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redConcretePowder() {
            return get("blocks/red_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redGlazedTerracotta() {
            return get("blocks/red_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteConcrete() {
            return get("blocks/white_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteConcretePowder() {
            return get("blocks/white_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteGlazedTerracotta() {
            return get("blocks/white_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowConcrete() {
            return get("blocks/yellow_concrete");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowConcretePowder() {
            return get("blocks/yellow_concrete_powder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowGlazedTerracotta() {
            return get("blocks/yellow_glazed_terracotta");
        }

    }

    static class LootsEntityImpl extends Minecraft1110PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> parrot() {
            return get("entities/parrot");
        }

    }

    static class DecorationsImpl extends Minecraft1102PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> endGatewayReturn() {
            return get("end_gateway_return");
        }

    }

    static class CommandsImpl extends Minecraft1110PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> advancement() {
            return get("advancement");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> function() {
            return get("function");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> recipe() {
            return get("recipe");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> reload() {
            return get("reload");
        }

    }

    static class AttributesImpl extends Minecraft191PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericFlyingSpeed() {
            return getDouble("generic/flying_speed");
        }

    }

    static class ImagesBlockImpl extends Minecraft1110PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> concreteBlack() {
            return get("textures/block/black_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteBlue() {
            return get("textures/block/blue_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteBrown() {
            return get("textures/block/brown_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteCyan() {
            return get("textures/block/cyan_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteGray() {
            return get("textures/block/gray_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteGreen() {
            return get("textures/block/green_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteLightBlue() {
            return get("textures/block/light_blue_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteLime() {
            return get("textures/block/lime_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteMagenta() {
            return get("textures/block/magenta_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteOrange() {
            return get("textures/block/orange_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concretePink() {
            return get("textures/block/pink_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderBlack() {
            return get("textures/block/black_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderBlue() {
            return get("textures/block/blue_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderBrown() {
            return get("textures/block/brown_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderCyan() {
            return get("textures/block/cyan_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderGray() {
            return get("textures/block/gray_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderGreen() {
            return get("textures/block/green_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderLightBlue() {
            return get("textures/block/light_blue_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderLime() {
            return get("textures/block/lime_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderMagenta() {
            return get("textures/block/magenta_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderOrange() {
            return get("textures/block/orange_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderPink() {
            return get("textures/block/pink_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderPurple() {
            return get("textures/block/purple_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderRed() {
            return get("textures/block/red_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderSilver() {
            return get("textures/block/light_gray_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderWhite() {
            return get("textures/block/white_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePowderYellow() {
            return get("textures/block/yellow_concrete_powder.png");
        }

        @Override
        public @Nullable Resource<Image> concretePurple() {
            return get("textures/block/purple_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteRed() {
            return get("textures/block/red_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteSilver() {
            return get("textures/block/light_gray_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteWhite() {
            return get("textures/block/white_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> concreteYellow() {
            return get("textures/block/yellow_concrete.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaBlack() {
            return get("textures/block/black_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaBlue() {
            return get("textures/block/blue_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaBrown() {
            return get("textures/block/brown_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaCyan() {
            return get("textures/block/cyan_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaGray() {
            return get("textures/block/gray_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaGreen() {
            return get("textures/block/green_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaLightBlue() {
            return get("textures/block/light_blue_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaLime() {
            return get("textures/block/lime_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaMagenta() {
            return get("textures/block/magenta_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaOrange() {
            return get("textures/block/orange_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaPink() {
            return get("textures/block/pink_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaPurple() {
            return get("textures/block/purple_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaRed() {
            return get("textures/block/red_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaSilver() {
            return get("textures/block/light_gray_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaWhite() {
            return get("textures/block/white_glazed_terracotta.png");
        }

        @Override
        public @Nullable Resource<Image> glazedTerracottaYellow() {
            return get("textures/block/yellow_glazed_terracotta.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1110PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bedBlack() {
            return get("textures/entity/bed/black.png");
        }

        @Override
        public @Nullable Resource<Image> bedBlue() {
            return get("textures/entity/bed/blue.png");
        }

        @Override
        public @Nullable Resource<Image> bedBrown() {
            return get("textures/entity/bed/brown.png");
        }

        @Override
        public @Nullable Resource<Image> bedCyan() {
            return get("textures/entity/bed/cyan.png");
        }

        @Override
        public @Nullable Resource<Image> bedGray() {
            return get("textures/entity/bed/gray.png");
        }

        @Override
        public @Nullable Resource<Image> bedGreen() {
            return get("textures/entity/bed/green.png");
        }

        @Override
        public @Nullable Resource<Image> bedLightBlue() {
            return get("textures/entity/bed/light_blue.png");
        }

        @Override
        public @Nullable Resource<Image> bedLime() {
            return get("textures/entity/bed/lime.png");
        }

        @Override
        public @Nullable Resource<Image> bedMagenta() {
            return get("textures/entity/bed/magenta.png");
        }

        @Override
        public @Nullable Resource<Image> bedOrange() {
            return get("textures/entity/bed/orange.png");
        }

        @Override
        public @Nullable Resource<Image> bedPink() {
            return get("textures/entity/bed/pink.png");
        }

        @Override
        public @Nullable Resource<Image> bedPurple() {
            return get("textures/entity/bed/purple.png");
        }

        @Override
        public @Nullable Resource<Image> bedRed() {
            return get("textures/entity/bed/red.png");
        }

        @Override
        public @Nullable Resource<Image> bedSilver() {
            return get("textures/entity/bed/light_gray.png");
        }

        @Override
        public @Nullable Resource<Image> bedWhite() {
            return get("textures/entity/bed/white.png");
        }

        @Override
        public @Nullable Resource<Image> bedYellow() {
            return get("textures/entity/bed/yellow.png");
        }

        @Override
        public @Nullable Resource<Image> illagerIllusionist() {
            return get("textures/entity/illager/illusioner.png");
        }

        @Override
        public @Nullable Resource<Image> parrotParrotBlue() {
            return get("textures/entity/parrot/parrot_blue.png");
        }

        @Override
        public @Nullable Resource<Image> parrotParrotGreen() {
            return get("textures/entity/parrot/parrot_green.png");
        }

        @Override
        public @Nullable Resource<Image> parrotParrotGrey() {
            return get("textures/entity/parrot/parrot_grey.png");
        }

        @Override
        public @Nullable Resource<Image> parrotParrotRedBlue() {
            return get("textures/entity/parrot/parrot_red_blue.png");
        }

        @Override
        public @Nullable Resource<Image> parrotParrotYellowBlue() {
            return get("textures/entity/parrot/parrot_yellow_blue.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1110PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> advancementsBackgroundsAdventure() {
            return get("textures/gui/advancements/backgrounds/adventure.png");
        }

        @Override
        public @Nullable Resource<Image> advancementsBackgroundsEnd() {
            return get("textures/gui/advancements/backgrounds/end.png");
        }

        @Override
        public @Nullable Resource<Image> advancementsBackgroundsHusbandry() {
            return get("textures/gui/advancements/backgrounds/husbandry.png");
        }

        @Override
        public @Nullable Resource<Image> advancementsBackgroundsNether() {
            return get("textures/gui/advancements/backgrounds/nether.png");
        }

        @Override
        public @Nullable Resource<Image> advancementsBackgroundsStone() {
            return get("textures/gui/advancements/backgrounds/stone.png");
        }

        @Override
        public @Nullable Resource<Image> advancementsTabs() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> advancementsWidgets() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> advancementsWindow() {
            return get("textures/gui/advancements/window.png");
        }

        @Override
        public @Nullable Resource<Image> containerRecipeBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> recipeBook() {
            return get("textures/gui/recipe_book.png");
        }

        @Override
        public @Nullable Resource<Image> toasts() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft1111PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> knowledgeBook() {
            return get("textures/item/knowledge_book.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1110PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blackConcrete() {
            return get("models/block/black_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blackConcretePowder() {
            return get("models/block/black_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blackGlazedTerracotta() {
            return get("models/block/black_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blueConcrete() {
            return get("models/block/blue_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blueConcretePowder() {
            return get("models/block/blue_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blueGlazedTerracotta() {
            return get("models/block/blue_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> brownConcrete() {
            return get("models/block/brown_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> brownConcretePowder() {
            return get("models/block/brown_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> brownGlazedTerracotta() {
            return get("models/block/brown_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> cyanConcrete() {
            return get("models/block/cyan_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> cyanConcretePowder() {
            return get("models/block/cyan_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> cyanGlazedTerracotta() {
            return get("models/block/cyan_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> glazedTerracotta() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayConcrete() {
            return get("models/block/gray_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> grayConcretePowder() {
            return get("models/block/gray_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> grayGlazedTerracotta() {
            return get("models/block/gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> greenConcrete() {
            return get("models/block/green_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> greenConcretePowder() {
            return get("models/block/green_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> greenGlazedTerracotta() {
            return get("models/block/green_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueConcrete() {
            return get("models/block/light_blue_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueConcretePowder() {
            return get("models/block/light_blue_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueGlazedTerracotta() {
            return get("models/block/light_blue_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> limeConcrete() {
            return get("models/block/lime_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> limeConcretePowder() {
            return get("models/block/lime_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> limeGlazedTerracotta() {
            return get("models/block/lime_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> magentaConcrete() {
            return get("models/block/magenta_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> magentaConcretePowder() {
            return get("models/block/magenta_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> magentaGlazedTerracotta() {
            return get("models/block/magenta_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> orangeConcrete() {
            return get("models/block/orange_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> orangeConcretePowder() {
            return get("models/block/orange_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> orangeGlazedTerracotta() {
            return get("models/block/orange_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> pinkConcrete() {
            return get("models/block/pink_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> pinkConcretePowder() {
            return get("models/block/pink_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> pinkGlazedTerracotta() {
            return get("models/block/pink_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> purpleConcrete() {
            return get("models/block/purple_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> purpleConcretePowder() {
            return get("models/block/purple_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> purpleGlazedTerracotta() {
            return get("models/block/purple_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> redConcrete() {
            return get("models/block/red_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> redConcretePowder() {
            return get("models/block/red_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> redGlazedTerracotta() {
            return get("models/block/red_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> silverConcrete() {
            return get("models/block/light_gray_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> silverConcretePowder() {
            return get("models/block/light_gray_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> silverGlazedTerracotta() {
            return get("models/block/light_gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> whiteConcrete() {
            return get("models/block/white_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> whiteConcretePowder() {
            return get("models/block/white_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> whiteGlazedTerracotta() {
            return get("models/block/white_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> yellowConcrete() {
            return get("models/block/yellow_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> yellowConcretePowder() {
            return get("models/block/yellow_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> yellowGlazedTerracotta() {
            return get("models/block/yellow_glazed_terracotta.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1111PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> bed() {
            return get("models/item/white_bed.json");
        }

        @Override
        public @Nullable Resource<Model> blackConcrete() {
            return get("models/item/black_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blackConcretePowder() {
            return get("models/item/black_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blackGlazedTerracotta() {
            return get("models/item/black_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> blueConcrete() {
            return get("models/item/blue_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> blueConcretePowder() {
            return get("models/item/blue_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blueGlazedTerracotta() {
            return get("models/item/blue_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> brownConcrete() {
            return get("models/item/brown_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> brownConcretePowder() {
            return get("models/item/brown_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> brownGlazedTerracotta() {
            return get("models/item/brown_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> cyanConcrete() {
            return get("models/item/cyan_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> cyanConcretePowder() {
            return get("models/item/cyan_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> cyanGlazedTerracotta() {
            return get("models/item/cyan_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> grayConcrete() {
            return get("models/item/gray_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> grayConcretePowder() {
            return get("models/item/gray_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> grayGlazedTerracotta() {
            return get("models/item/gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> greenConcrete() {
            return get("models/item/green_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> greenConcretePowder() {
            return get("models/item/green_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> greenGlazedTerracotta() {
            return get("models/item/green_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> knowledgeBook() {
            return get("models/item/knowledge_book.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueConcrete() {
            return get("models/item/light_blue_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueConcretePowder() {
            return get("models/item/light_blue_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueGlazedTerracotta() {
            return get("models/item/light_blue_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> limeConcrete() {
            return get("models/item/lime_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> limeConcretePowder() {
            return get("models/item/lime_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> limeGlazedTerracotta() {
            return get("models/item/lime_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> magentaConcrete() {
            return get("models/item/magenta_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> magentaConcretePowder() {
            return get("models/item/magenta_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> magentaGlazedTerracotta() {
            return get("models/item/magenta_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> orangeConcrete() {
            return get("models/item/orange_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> orangeConcretePowder() {
            return get("models/item/orange_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> orangeGlazedTerracotta() {
            return get("models/item/orange_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> pinkConcrete() {
            return get("models/item/pink_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> pinkConcretePowder() {
            return get("models/item/pink_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> pinkGlazedTerracotta() {
            return get("models/item/pink_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> purpleConcrete() {
            return get("models/item/purple_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> purpleConcretePowder() {
            return get("models/item/purple_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> purpleGlazedTerracotta() {
            return get("models/item/purple_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> redConcrete() {
            return get("models/item/red_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> redConcretePowder() {
            return get("models/item/red_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> redGlazedTerracotta() {
            return get("models/item/red_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> silverConcrete() {
            return get("models/item/light_gray_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> silverConcretePowder() {
            return get("models/item/light_gray_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> silverGlazedTerracotta() {
            return get("models/item/light_gray_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> whiteConcrete() {
            return get("models/item/white_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> whiteConcretePowder() {
            return get("models/item/white_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> whiteGlazedTerracotta() {
            return get("models/item/white_glazed_terracotta.json");
        }

        @Override
        public @Nullable Resource<Model> yellowConcrete() {
            return get("models/item/yellow_concrete.json");
        }

        @Override
        public @Nullable Resource<Model> yellowConcretePowder() {
            return get("models/item/yellow_concrete_powder.json");
        }

        @Override
        public @Nullable Resource<Model> yellowGlazedTerracotta() {
            return get("models/item/yellow_glazed_terracotta.json");
        }

    }

    static class LanguagesImpl extends Minecraft1110PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> bsBa() {
            return get("lang/bs_ba.json");
        }

        @Override
        public @Nullable Resource<Language> deAlg() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> deCh() {
            return get("lang/de_ch.json");
        }

        @Override
        public @Nullable Resource<Language> enWs() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> esCl() {
            return get("lang/es_cl.json");
        }

        @Override
        public @Nullable Resource<Language> igNg() {
            return get("lang/ig_ng.json");
        }

        @Override
        public @Nullable Resource<Language> ioEn() {
            return get("lang/io_en.json");
        }

        @Override
        public @Nullable Resource<Language> kabKab() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> knIn() {
            return get("lang/kn_in.json");
        }

        @Override
        public @Nullable Resource<Language> nlBe() {
            return get("lang/nl_be.json");
        }

        @Override
        public @Nullable Resource<Language> ojCa() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> taIn() {
            return get("lang/ta_in.json");
        }

        @Override
        public @Nullable Resource<Language> vecIt() {
            return get("lang/vec_it.json");
        }

        @Override
        public @Nullable Resource<Language> yoNg() {
            return get("lang/yo_ng.json");
        }

    }

    static class BlockMobilitiesImpl extends Minecraft190PlatformImpl.BlockMobilitiesImpl implements BlockMobilities {

        public BlockMobilitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BlockMobility> pushOnly() {
            return this.nexo.createKey("minecraft", "push_only");
        }

    }

    static class ColorsMapImpl extends Minecraft190PlatformImpl.ColorsMapImpl implements ColorsMap {

        @Override
        public @Nullable Color blackStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_black");
        }

        @Override
        public @Nullable Color blueStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_blue");
        }

        @Override
        public @Nullable Color brownStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_brown");
        }

        @Override
        public @Nullable Color cyanStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_cyan");
        }

        @Override
        public @Nullable Color grayStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_gray");
        }

        @Override
        public @Nullable Color greenStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_green");
        }

        @Override
        public @Nullable Color lightBlueStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_light_blue");
        }

        @Override
        public @Nullable Color limeStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_light_green");
        }

        @Override
        public @Nullable Color magentaStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_magenta");
        }

        @Override
        public @Nullable Color orangeStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_orange");
        }

        @Override
        public @Nullable Color pinkStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_pink");
        }

        @Override
        public @Nullable Color purpleStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_purple");
        }

        @Override
        public @Nullable Color redStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_red");
        }

        @Override
        public @Nullable Color silverStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_light_gray");
        }

        @Override
        public @Nullable Color whiteStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_white");
        }

        @Override
        public @Nullable Color yellowStainedHardenedClay() {
            return MinecraftColors.resolve("map/terracotta_yellow");
        }

    }

}
