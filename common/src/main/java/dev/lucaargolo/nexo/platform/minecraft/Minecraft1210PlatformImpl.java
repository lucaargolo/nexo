package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1205Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1210Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1210PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1210Platform {

    private @Nullable Minecraft1205Platform.Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1205Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1205Platform.Particles particles;
    private @Nullable Minecraft1205Platform.Loots loots;
    private @Nullable Minecraft1200Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1205Platform.Commands commands;
    private @Nullable Data data;
    private @Nullable Attributes attributes;
    private @Nullable Minecraft1205Platform.Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft1180Platform.Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1210PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21";
    }

    @Override
    public int dataVersion() {
        return 3953;
    }

    @Override
    public int assetVersion() {
        return 34;
    }

    @Override
    public @NotNull Minecraft1205Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1205PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft1205Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1205PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft1205Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1205PlatformImpl.ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Minecraft1205Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1205PlatformImpl.LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Minecraft1200Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1200PlatformImpl.BiomesImpl(this.nexo);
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
    public @NotNull Minecraft1205Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1205PlatformImpl.CommandsImpl(this.nexo);
        }
        return this.commands;
    }

    @Override
    public @NotNull Data data() {
        if (this.data == null) {
            this.data = new DataImpl(this.nexo);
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
    public @NotNull Minecraft1205Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1205PlatformImpl.PropertiesImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1205PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1210PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(130, Minecraft1205PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1611, Minecraft1210PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1205PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(233, Minecraft1210PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1812, Minecraft1210PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyItemsMap(map);
        putSame(map, "music_disc_creator", "music_disc_creator_music_box", "music_disc_precipice");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applySoundsMap(map);
        removeAll(map, "block.trial_spawner.ambient_charged", "block.trial_spawner.charge_activate");
        putSame(map, "block.trial_spawner.ambient_ominous", "block.trial_spawner.ominous_activate", "block.vault.reject_rewarded_player", "music_disc.creator", "music_disc.creator_music_box", "music_disc.precipice");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1202PlatformImpl.applyDecorationsMap(map);
        putSame(map, "end_platform");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyStructuresMap(map);
        putSame(map, "trial_chambers");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyDataMap(map);
        putSame(map, "jukebox_playable");
        map.put("generic.burning_time", "generic/burning_time");
        map.put("generic.explosion_knockback_resistance", "generic/explosion_knockback_resistance");
        map.put("generic.movement_efficiency", "generic/movement_efficiency");
        map.put("generic.oxygen_bonus", "generic/oxygen_bonus");
        map.put("generic.water_movement_efficiency", "generic/water_movement_efficiency");
        map.put("player.mining_efficiency", "player/mining_efficiency");
        map.put("player.sneaking_speed", "player/sneaking_speed");
        map.put("player.submerged_mining_speed", "player/submerged_mining_speed");
        map.put("player.sweeping_damage_ratio", "player/sweeping_damage_ratio");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable Minecraft1205Platform.SoundsEntity entity;
        private @Nullable Minecraft1205Platform.SoundsEvent event;
        private @Nullable Minecraft1205Platform.SoundsItem item;
        private @Nullable Minecraft1200Platform.SoundsMusic music;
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
        public @NotNull Minecraft1205Platform.SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1205PlatformImpl.SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft1205Platform.SoundsEvent event() {
            if (this.event == null) {
                this.event = new Minecraft1205PlatformImpl.SoundsEventImpl(this.nexo);
            }
            return this.event;
        }

        @Override
        public @NotNull Minecraft1205Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft1205PlatformImpl.SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft1200Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft1200PlatformImpl.SoundsMusicImpl(this.nexo);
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

        @Override
        public @NotNull Feature.Identity<SoundBase> intentionallyEmpty() {
            return get("intentionally_empty");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1205Platform.ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable Minecraft1205Platform.ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1200Platform.ImagesFont font;
        private @Nullable Minecraft1205Platform.ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1205Platform.ImagesMap map;
        private @Nullable Minecraft1205Platform.ImagesMisc misc;
        private @Nullable ImagesMobEffect mobEffect;
        private @Nullable Minecraft1170Platform.ImagesModels models;
        private @Nullable ImagesPainting painting;
        private @Nullable Minecraft1205Platform.ImagesParticle particle;
        private @Nullable Minecraft1205Platform.ImagesTrims trims;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1205Platform.ImagesBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1205PlatformImpl.ImagesBlockImpl(this.nexo);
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
        public @NotNull Minecraft1205Platform.ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1205PlatformImpl.ImagesEntityImpl(this.nexo);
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
        public @NotNull Minecraft1200Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft1200PlatformImpl.ImagesFontImpl(this.nexo);
            }
            return this.font;
        }

        @Override
        public @NotNull Minecraft1205Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft1205PlatformImpl.ImagesGuiImpl(this.nexo);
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
        public @NotNull Minecraft1205Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft1205PlatformImpl.ImagesMapImpl(this.nexo);
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft1205Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft1205PlatformImpl.ImagesMiscImpl(this.nexo);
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
        public @NotNull Minecraft1205Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft1205PlatformImpl.ImagesParticleImpl(this.nexo);
            }
            return this.particle;
        }

        @Override
        public @NotNull Minecraft1205Platform.ImagesTrims trims() {
            if (this.trims == null) {
                this.trims = new Minecraft1205PlatformImpl.ImagesTrimsImpl(this.nexo);
            }
            return this.trims;
        }

    }

    static class ModelsImpl implements Models {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1205Platform.ModelsBlock block;
        private @Nullable ModelsItem item;

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1205Platform.ModelsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1205PlatformImpl.ModelsBlockImpl(this.nexo);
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

    static class ItemsImpl extends Minecraft1205PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscCreator() {
            return get("music_disc_creator");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscCreatorMusicBox() {
            return get("music_disc_creator_music_box");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscPrecipice() {
            return get("music_disc_precipice");
        }

    }

    static class SoundsBlockImpl extends Minecraft1205PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerAmbientOminous() {
            return get("block.trial_spawner.ambient_ominous");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerOminousActivate() {
            return get("block.trial_spawner.ominous_activate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultRejectRewardedPlayer() {
            return get("block.vault.reject_rewarded_player");
        }

    }

    static class SoundsMusicDiscImpl extends Minecraft1200PlatformImpl.SoundsMusicDiscImpl implements SoundsMusicDisc {

        public SoundsMusicDiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creator() {
            return get("music_disc.creator");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creatorMusicBox() {
            return get("music_disc.creator_music_box");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> precipice() {
            return get("music_disc.precipice");
        }

    }

    static class DecorationsImpl extends Minecraft1202PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class StructuresImpl extends Minecraft1200PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> trialChambers() {
            return get("trial_chambers");
        }

    }

    static class DataImpl extends Minecraft1205PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> jukeboxPlayable() {
            return get("jukebox_playable");
        }

    }

    static class AttributesImpl extends Minecraft1205PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericBurningTime() {
            return getDouble("generic/burning_time");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericExplosionKnockbackResistance() {
            return getDouble("generic/explosion_knockback_resistance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericMovementEfficiency() {
            return getDouble("generic/movement_efficiency");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericOxygenBonus() {
            return getDouble("generic/oxygen_bonus");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericWaterMovementEfficiency() {
            return getDouble("generic/water_movement_efficiency");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerMiningEfficiency() {
            return getDouble("player/mining_efficiency");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerSneakingSpeed() {
            return getDouble("player/sneaking_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerSubmergedMiningSpeed() {
            return getDouble("player/submerged_mining_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerSweepingDamageRatio() {
            return getDouble("player/sweeping_damage_ratio");
        }

    }

    static class ShadersImpl extends Minecraft1205PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class ImagesItemImpl extends Minecraft1205PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> musicDiscCreator() {
            return get("textures/item/music_disc_creator.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscCreatorMusicBox() {
            return get("textures/item/music_disc_creator_music_box.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscPrecipice() {
            return get("textures/item/music_disc_precipice.png");
        }

    }

    static class ImagesMobEffectImpl extends Minecraft1205PlatformImpl.ImagesMobEffectImpl implements ImagesMobEffect {

        public ImagesMobEffectImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class ImagesPaintingImpl extends Minecraft1190PlatformImpl.ImagesPaintingImpl implements ImagesPainting {

        public ImagesPaintingImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> backyard() {
            return get("textures/painting/backyard.png");
        }

        @Override
        public @Nullable Resource<Image> baroque() {
            return get("textures/painting/baroque.png");
        }

        @Override
        public @Nullable Resource<Image> bouquet() {
            return get("textures/painting/bouquet.png");
        }

        @Override
        public @Nullable Resource<Image> cavebird() {
            return get("textures/painting/cavebird.png");
        }

        @Override
        public @Nullable Resource<Image> changing() {
            return get("textures/painting/changing.png");
        }

        @Override
        public @Nullable Resource<Image> cotan() {
            return get("textures/painting/cotan.png");
        }

        @Override
        public @Nullable Resource<Image> endboss() {
            return get("textures/painting/endboss.png");
        }

        @Override
        public @Nullable Resource<Image> fern() {
            return get("textures/painting/fern.png");
        }

        @Override
        public @Nullable Resource<Image> finding() {
            return get("textures/painting/finding.png");
        }

        @Override
        public @Nullable Resource<Image> humble() {
            return get("textures/painting/humble.png");
        }

        @Override
        public @Nullable Resource<Image> lowmist() {
            return get("textures/painting/lowmist.png");
        }

        @Override
        public @Nullable Resource<Image> meditative() {
            return get("textures/painting/meditative.png");
        }

        @Override
        public @Nullable Resource<Image> orb() {
            return get("textures/painting/orb.png");
        }

        @Override
        public @Nullable Resource<Image> owlemons() {
            return get("textures/painting/owlemons.png");
        }

        @Override
        public @Nullable Resource<Image> passage() {
            return get("textures/painting/passage.png");
        }

        @Override
        public @Nullable Resource<Image> pond() {
            return get("textures/painting/pond.png");
        }

        @Override
        public @Nullable Resource<Image> prairieRide() {
            return get("textures/painting/prairie_ride.png");
        }

        @Override
        public @Nullable Resource<Image> sunflowers() {
            return get("textures/painting/sunflowers.png");
        }

        @Override
        public @Nullable Resource<Image> tides() {
            return get("textures/painting/tides.png");
        }

        @Override
        public @Nullable Resource<Image> unpacked() {
            return get("textures/painting/unpacked.png");
        }

    }

    static class ModelsItemImpl extends Minecraft1205PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> musicDiscCreator() {
            return get("models/item/music_disc_creator.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscCreatorMusicBox() {
            return get("models/item/music_disc_creator_music_box.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscPrecipice() {
            return get("models/item/music_disc_precipice.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1205PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag air() {
            return Feature.Tag.of("minecraft", "air");
        }

        @Override
        public @NotNull Feature.Tag blocksWindChargeExplosions() {
            return Feature.Tag.of("minecraft", "blocks_wind_charge_explosions");
        }

        @Override
        public @NotNull Feature.Tag mobInteractableDoors() {
            return Feature.Tag.of("minecraft", "mob_interactable_doors");
        }

    }

    static class ItemTagsImpl extends Minecraft1205PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag enchantableMace() {
            return Feature.Tag.of("minecraft", "enchantable/mace");
        }

    }

    static class EntityTagsImpl extends Minecraft1205PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag canTurnInBoats() {
            return Feature.Tag.of("minecraft", "can_turn_in_boats");
        }

        @Override
        public @NotNull Feature.Tag deflectsProjectiles() {
            return Feature.Tag.of("minecraft", "deflects_projectiles");
        }

        @Override
        public @NotNull Feature.Tag immuneToInfested() {
            return Feature.Tag.of("minecraft", "immune_to_infested");
        }

        @Override
        public @NotNull Feature.Tag immuneToOozing() {
            return Feature.Tag.of("minecraft", "immune_to_oozing");
        }

        @Override
        public @NotNull Feature.Tag noAngerFromWindCharge() {
            return Feature.Tag.of("minecraft", "no_anger_from_wind_charge");
        }

    }

    static class BiomeTagsImpl extends Minecraft1200PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag hasStructureTrialChambers() {
            return Feature.Tag.of("minecraft", "has_structure/trial_chambers");
        }

    }

    static class StructureTagsImpl extends Minecraft1190PlatformImpl.StructureTagsImpl implements StructureTags {

        @Override
        public @NotNull Feature.Tag onTrialChambersMaps() {
            return Feature.Tag.of("minecraft", "on_trial_chambers_maps");
        }

    }

}
