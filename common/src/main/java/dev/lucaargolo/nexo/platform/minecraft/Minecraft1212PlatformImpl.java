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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1203Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1205Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1210Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1212Platform;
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

public final class Minecraft1212PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1212Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1200Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft1180Platform.Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1212PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.2";
    }

    @Override
    public int dataVersion() {
        return 4080;
    }

    @Override
    public int assetVersion() {
        return 42;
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
    public @NotNull Minecraft1210Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1210PlatformImpl.StructuresImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1205PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1210PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(128, Minecraft1212PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1609, Minecraft1212PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1205PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(232, Minecraft1212PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1812, Minecraft1212PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyEntitiesMap(map);
        removeAll(map, "boat", "chest_boat");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1210PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.goat.screaming.horn_break", "item.goat_horn.play");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1210PlatformImpl.applyDecorationsMap(map);
        removeAll(map, "seagrass_simple");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1210PlatformImpl.applyDataMap(map);
        removeAll(map,
                "fire_resistant", "generic.armor", "generic.armor_toughness", "generic.attack_damage", "generic.attack_knockback", "generic.attack_speed", "generic.burning_time", "generic.explosion_knockback_resistance",
                "generic.fall_damage_multiplier", "generic.flying_speed", "generic.follow_range", "generic.gravity", "generic.jump_strength", "generic.knockback_resistance", "generic.luck", "generic.max_absorption",
                "generic.max_health", "generic.movement_efficiency", "generic.movement_speed", "generic.oxygen_bonus", "generic.safe_fall_distance", "generic.scale", "generic.step_height", "generic.water_movement_efficiency",
                "player.block_break_speed", "player.block_interaction_range", "player.entity_interaction_range", "player.mining_efficiency", "player.sneaking_speed", "player.submerged_mining_speed", "player.sweeping_damage_ratio", "zombie.spawn_reinforcements"
        );
        map.put("armor", "generic/armor");
        map.put("armor_toughness", "generic/armor_toughness");
        map.put("attack_damage", "generic/attack_damage");
        map.put("attack_knockback", "generic/attack_knockback");
        map.put("attack_speed", "generic/attack_speed");
        map.put("block_break_speed", "player/block_break_speed");
        map.put("block_interaction_range", "player/block_interaction_range");
        map.put("burning_time", "generic/burning_time");
        map.put("damage_resistant", "fire_resistant");
        map.put("entity_interaction_range", "player/entity_interaction_range");
        map.put("explosion_knockback_resistance", "generic/explosion_knockback_resistance");
        map.put("fall_damage_multiplier", "generic/fall_damage_multiplier");
        map.put("flying_speed", "generic/flying_speed");
        map.put("follow_range", "generic/follow_range");
        map.put("gravity", "generic/gravity");
        map.put("jump_strength", "generic/jump_strength");
        map.put("knockback_resistance", "generic/knockback_resistance");
        map.put("luck", "generic/luck");
        map.put("max_absorption", "generic/max_absorption");
        map.put("max_health", "generic/max_health");
        map.put("mining_efficiency", "player/mining_efficiency");
        map.put("movement_efficiency", "generic/movement_efficiency");
        map.put("movement_speed", "generic/movement_speed");
        map.put("oxygen_bonus", "generic/oxygen_bonus");
        map.put("safe_fall_distance", "generic/safe_fall_distance");
        map.put("scale", "generic/scale");
        map.put("sneaking_speed", "player/sneaking_speed");
        map.put("spawn_reinforcements", "zombie/spawn_reinforcements");
        map.put("step_height", "generic/step_height");
        map.put("submerged_mining_speed", "player/submerged_mining_speed");
        map.put("sweeping_damage_ratio", "player/sweeping_damage_ratio");
        map.put("water_movement_efficiency", "generic/water_movement_efficiency");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1205Platform.SoundsEvent event;
        private @Nullable SoundsItem item;
        private @Nullable Minecraft1200Platform.SoundsMusic music;
        private @Nullable Minecraft1210Platform.SoundsMusicDisc musicDisc;
        private @Nullable Minecraft1160Platform.SoundsParticle particle;
        private @Nullable SoundsUi ui;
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
        public @NotNull Minecraft1205Platform.SoundsEvent event() {
            if (this.event == null) {
                this.event = new Minecraft1205PlatformImpl.SoundsEventImpl(this.nexo);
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
        public @NotNull Minecraft1200Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft1200PlatformImpl.SoundsMusicImpl(this.nexo);
            }
            return this.music;
        }

        @Override
        public @NotNull Minecraft1210Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft1210PlatformImpl.SoundsMusicDiscImpl(this.nexo);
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
        private @Nullable Minecraft1200Platform.LootsArchaeology archaeology;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft1205Platform.LootsChest chest;
        private @Nullable Minecraft1203Platform.LootsDispenser dispenser;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft1205Platform.LootsEquipment equipment;
        private @Nullable LootsGameplay gameplay;
        private @Nullable Minecraft1203Platform.LootsPot pot;
        private @Nullable LootsShearing shearing;
        private @Nullable Minecraft1205Platform.LootsSpawner spawner;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1200Platform.LootsArchaeology archaeology() {
            if (this.archaeology == null) {
                this.archaeology = new Minecraft1200PlatformImpl.LootsArchaeologyImpl(this.nexo);
            }
            return this.archaeology;
        }

        @Override
        public @NotNull LootsBlock block() {
            if (this.block == null) {
                this.block = new LootsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1205Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft1205PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft1203Platform.LootsDispenser dispenser() {
            if (this.dispenser == null) {
                this.dispenser = new Minecraft1203PlatformImpl.LootsDispenserImpl(this.nexo);
            }
            return this.dispenser;
        }

        @Override
        public @NotNull LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft1205Platform.LootsEquipment equipment() {
            if (this.equipment == null) {
                this.equipment = new Minecraft1205PlatformImpl.LootsEquipmentImpl(this.nexo);
            }
            return this.equipment;
        }

        @Override
        public @NotNull LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

        @Override
        public @NotNull Minecraft1203Platform.LootsPot pot() {
            if (this.pot == null) {
                this.pot = new Minecraft1203PlatformImpl.LootsPotImpl(this.nexo);
            }
            return this.pot;
        }

        @Override
        public @NotNull LootsShearing shearing() {
            if (this.shearing == null) {
                this.shearing = new LootsShearingImpl(this.nexo);
            }
            return this.shearing;
        }

        @Override
        public @NotNull Minecraft1205Platform.LootsSpawner spawner() {
            if (this.spawner == null) {
                this.spawner = new Minecraft1205PlatformImpl.LootsSpawnerImpl(this.nexo);
            }
            return this.spawner;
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
        private @Nullable Minecraft1200Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1205Platform.ImagesMap map;
        private @Nullable Minecraft1205Platform.ImagesMisc misc;
        private @Nullable Minecraft1210Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1210Platform.ImagesPainting painting;
        private @Nullable Minecraft1205Platform.ImagesParticle particle;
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
        public @NotNull Minecraft1200Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft1200PlatformImpl.ImagesFontImpl(this.nexo);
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
        public @NotNull Minecraft1210Platform.ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new Minecraft1210PlatformImpl.ImagesMobEffectImpl(this.nexo);
            }
            return this.mobEffect;
        }

        @Override
        public @NotNull Minecraft1210Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft1210PlatformImpl.ImagesPaintingImpl(this.nexo);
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
        private @Nullable ModelsEquipment equipment;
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
        public @NotNull ModelsEquipment equipment() {
            if (this.equipment == null) {
                this.equipment = new ModelsEquipmentImpl(this.nexo);
            }
            return this.equipment;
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
        private @Nullable Minecraft1210Platform.BiomeTags biome;
        private @Nullable Minecraft1210Platform.StructureTags structure;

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
        public @NotNull Minecraft1210Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft1210PlatformImpl.BiomeTagsImpl();
            }
            return this.biome;
        }

        @Override
        public @NotNull Minecraft1210Platform.StructureTags structure() {
            if (this.structure == null) {
                this.structure = new Minecraft1210PlatformImpl.StructureTagsImpl();
            }
            return this.structure;
        }

    }

    static class BlocksImpl extends Minecraft1205PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> creakingHeart() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "creaking_heart"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleHangingMoss() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_hanging_moss"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleMossBlock() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_moss_block"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleMossCarpet() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_moss_carpet"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakButton() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_button"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakDoor() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_door"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakFence() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_fence"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakFenceGate() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakHangingSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakLeaves() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakLog() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakPlanks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_planks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakSapling() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakWallHangingSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_wall_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakWallSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_wall_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakWood() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_wood"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedPaleOakSapling() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_pale_oak_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedPaleOakLog() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedPaleOakWood() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_pale_oak_wood"));
        }

    }

    static class ItemsImpl extends Minecraft1210PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bordureIndentedBannerPattern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bordure_indented_banner_pattern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> creakingHeart() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "creaking_heart"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> creakingSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "creaking_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fieldMasonedBannerPattern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "field_masoned_banner_pattern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleHangingMoss() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_hanging_moss"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleMossBlock() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_moss_block"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleMossCarpet() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_moss_carpet"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakBoat() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_boat"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakButton() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_button"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakDoor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_door"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakFence() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_fence"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakFenceGate() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakHangingSign() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakLeaves() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakLog() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakPlanks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_planks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakSapling() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakSign() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_sign"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakWood() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_wood"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedPaleOakLog() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedPaleOakWood() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_pale_oak_wood"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_bundle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowBundle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_bundle"));
        }

    }

    static class EntitiesImpl extends Minecraft1205PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> acaciaBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "acacia_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> acaciaChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "acacia_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> bambooChestRaft() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "bamboo_chest_raft"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> bambooRaft() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "bamboo_raft"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> birchBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "birch_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> birchChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "birch_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> cherryBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cherry_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> cherryChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cherry_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> creaking() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "creaking"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> creakingTransient() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "creaking_transient"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> darkOakBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "dark_oak_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> darkOakChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "dark_oak_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> jungleBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "jungle_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> jungleChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "jungle_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> mangroveBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mangrove_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> mangroveChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mangrove_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> oakBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "oak_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> oakChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "oak_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> paleOakBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "pale_oak_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> paleOakChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "pale_oak_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> spruceBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "spruce_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> spruceChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "spruce_chest_boat"));
        }

    }

    static class SoundsBlockImpl extends Minecraft1210PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingHeartBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingHeartFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingHeartHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingHeartHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingHeartIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingHeartPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingHeartSpawn() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.spawn"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingHeartStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.creaking_heart.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> paleHangingMossIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.pale_hanging_moss.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spawnerBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.spawner.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spawnerFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.spawner.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spawnerHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.spawner.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spawnerPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.spawner.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spawnerStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.spawner.step"));
        }

    }

    static class SoundsEntityImpl extends Minecraft1205PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingActivate() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.activate"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingAttack() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.attack"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingDeactivate() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.deactivate"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingFreeze() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.freeze"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingSpawn() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.spawn"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingSway() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.sway"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingUnfreeze() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.unfreeze"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateCreaking() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.creaking"));
        }

    }

    static class SoundsItemImpl extends Minecraft1205PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bundleInsertFail() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.bundle.insert_fail"));
        }

    }

    static class SoundsUiImpl extends Minecraft1140PlatformImpl.SoundsUiImpl implements SoundsUi {

        public SoundsUiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hudBubblePop() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui.hud.bubble_pop"));
        }

    }

    static class ParticlesImpl extends Minecraft1205PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> blockCrumble() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "block_crumble"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> trail() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "trail"));
        }

    }

    static class LootsBlockImpl extends Minecraft1205PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> creakingHeart() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/creaking_heart"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleHangingMoss() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_hanging_moss"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleMossBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_moss_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleMossCarpet() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_moss_carpet"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakButton() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_button"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakDoor() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_door"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakFence() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_fence"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakFenceGate() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakHangingSign() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakLeaves() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakLog() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakPlanks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_planks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakSapling() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakSign() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_sign"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakWood() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_wood"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedPaleOakSapling() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potted_pale_oak_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedPaleOakLog() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/stripped_pale_oak_log"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedPaleOakWood() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/stripped_pale_oak_wood"));
        }

    }

    static class LootsEntityImpl extends Minecraft1205PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> creaking() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/creaking"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> creakingTransient() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/creaking_transient"));
        }

    }

    static class LootsGameplayImpl extends Minecraft1205PlatformImpl.LootsGameplayImpl implements LootsGameplay {

        public LootsGameplayImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> armadilloShed() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay/armadillo_shed"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chickenLay() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay/chicken_lay"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageBabyGift() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay/hero_of_the_village/baby_gift"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageUnemployedGift() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay/hero_of_the_village/unemployed_gift"));
        }

    }

    static class LootsShearingImpl extends Minecraft1205PlatformImpl.LootsShearingImpl implements LootsShearing {

        public LootsShearingImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mooshroom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/mooshroom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mooshroomBrown() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/mooshroom/brown"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mooshroomRed() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/mooshroom/red"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheep() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepBlack() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/black"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepBlue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/blue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepBrown() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/brown"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepCyan() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/cyan"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepGray() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/gray"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepGreen() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/green"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepLightBlue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/light_blue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepLightGray() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/light_gray"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepLime() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/lime"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepMagenta() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/magenta"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepOrange() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/orange"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepPink() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/pink"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepPurple() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/purple"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepRed() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/red"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepWhite() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/white"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepYellow() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/sheep/yellow"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> snowGolem() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing/snow_golem"));
        }

    }

    static class DecorationsImpl extends Minecraft1210PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> paleGardenVegetation() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_garden_vegetation"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> paleOakChecked() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_oak_checked"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> paleOakCreakingChecked() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_oak_creaking_checked"));
        }

    }

    static class CommandsImpl extends Minecraft1205PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> rotate() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "rotate"));
        }

    }

    static class DataImpl extends Minecraft1210PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> consumable() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "consumable"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> damageResistant() {
            return get("fire_resistant");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> deathProtection() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "death_protection"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> enchantable() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "enchantable"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> equippable() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "equippable"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> glider() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glider"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> itemModel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "item_model"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> repairable() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "repairable"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tooltipStyle() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tooltip_style"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> useCooldown() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "use_cooldown"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> useRemainder() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "use_remainder"));
        }

    }

    static class AttributesImpl extends Minecraft1210PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> armor() {
            return getDouble("generic/armor");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> armorToughness() {
            return getDouble("generic/armor_toughness");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> attackDamage() {
            return getDouble("generic/attack_damage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> attackKnockback() {
            return getDouble("generic/attack_knockback");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> attackSpeed() {
            return getDouble("generic/attack_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> blockBreakSpeed() {
            return getDouble("player/block_break_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> blockInteractionRange() {
            return getDouble("player/block_interaction_range");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> burningTime() {
            return getDouble("generic/burning_time");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> entityInteractionRange() {
            return getDouble("player/entity_interaction_range");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> explosionKnockbackResistance() {
            return getDouble("generic/explosion_knockback_resistance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> fallDamageMultiplier() {
            return getDouble("generic/fall_damage_multiplier");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> flyingSpeed() {
            return getDouble("generic/flying_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> followRange() {
            return getDouble("generic/follow_range");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> gravity() {
            return getDouble("generic/gravity");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> jumpStrength() {
            return getDouble("generic/jump_strength");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> knockbackResistance() {
            return getDouble("generic/knockback_resistance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> luck() {
            return getDouble("generic/luck");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> maxAbsorption() {
            return getDouble("generic/max_absorption");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> maxHealth() {
            return getDouble("generic/max_health");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> miningEfficiency() {
            return getDouble("player/mining_efficiency");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> movementEfficiency() {
            return getDouble("generic/movement_efficiency");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> movementSpeed() {
            return getDouble("generic/movement_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> oxygenBonus() {
            return getDouble("generic/oxygen_bonus");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> safeFallDistance() {
            return getDouble("generic/safe_fall_distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> scale() {
            return getDouble("generic/scale");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> sneakingSpeed() {
            return getDouble("player/sneaking_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> spawnReinforcements() {
            return getDouble("zombie/spawn_reinforcements");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> stepHeight() {
            return getDouble("generic/step_height");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> submergedMiningSpeed() {
            return getDouble("player/submerged_mining_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> sweepingDamageRatio() {
            return getDouble("player/sweeping_damage_ratio");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> temptRange() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tempt_range"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> waterMovementEfficiency() {
            return getDouble("generic/water_movement_efficiency");
        }

    }

    static class PropertiesBlockImpl extends Minecraft1205PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartCreaking() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart/creaking"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleHangingMossTip() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_hanging_moss/tip"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetBottom() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet/bottom"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonFace() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_button/face"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_button/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_button/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorHinge() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door/hinge"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateInWall() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate/in_wall"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGatePowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignAttached() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_hanging_sign/attached"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignRotation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_hanging_sign/rotation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_hanging_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_leaves/distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesPersistent() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_leaves/persistent"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_leaves/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLogAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_log/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakPressurePlatePowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_pressure_plate/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSaplingStage() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_sapling/stage"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSignRotation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_sign/rotation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallHangingSignFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_hanging_sign/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallHangingSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_hanging_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallSignFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_sign/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWoodAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wood/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPaleOakLogAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_pale_oak_log/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPaleOakWoodAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_pale_oak_wood/axis"));
        }

    }

    static class ShadersImpl extends Minecraft1210PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> entity() {
            return get("shaders/core/entity");
        }

        @Override
        public @Nullable Resource<Shader> glint() {
            return get("shaders/core/glint");
        }

        @Override
        public @Nullable Resource<Shader> gui() {
            return get("shaders/core/gui");
        }

        @Override
        public @Nullable Resource<Shader> lightmap() {
            return get("shaders/core/lightmap");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeArmorTranslucent() {
            return get("shaders/core/rendertype_armor_translucent");
        }

        @Override
        public @Nullable Resource<Shader> terrain() {
            return get("shaders/core/terrain");
        }

    }

    static class ImagesBlockImpl extends Minecraft1205PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> creakingHeart() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creakingHeartActive() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creakingHeartTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creakingHeartTopActive() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleHangingMoss() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleHangingMossTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleMossBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleMossCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleMossCarpetSideSmall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleMossCarpetSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakLogTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakPlanks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakTrapdoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> strippedPaleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> strippedPaleOakLogTop() {
            return null;
        }

    }

    static class ImagesEntityImpl extends Minecraft1205PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> boatPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestBoatPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creakingCreaking() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creakingCreakingEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHorseBodyDiamond() {
            return get("textures/entity/horse/armor/horse_armor_diamond.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHorseBodyGold() {
            return get("textures/entity/horse/armor/horse_armor_gold.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHorseBodyIron() {
            return get("textures/entity/horse/armor/horse_armor_iron.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHorseBodyLeather() {
            return get("textures/entity/horse/armor/horse_armor_leather.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidChainmail() {
            return get("textures/models/armor/chainmail_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidDiamond() {
            return get("textures/models/armor/diamond_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidGold() {
            return get("textures/models/armor/gold_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidIron() {
            return get("textures/models/armor/iron_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidLeather() {
            return get("textures/models/armor/leather_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidLeatherOverlay() {
            return get("textures/models/armor/leather_layer_1_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidNetherite() {
            return get("textures/models/armor/netherite_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidTurtleScute() {
            return get("textures/models/armor/turtle_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidLeggingsChainmail() {
            return get("textures/models/armor/chainmail_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidLeggingsDiamond() {
            return get("textures/models/armor/diamond_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidLeggingsGold() {
            return get("textures/models/armor/gold_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidLeggingsIron() {
            return get("textures/models/armor/iron_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidLeggingsLeather() {
            return get("textures/models/armor/leather_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidLeggingsLeatherOverlay() {
            return get("textures/models/armor/leather_layer_2_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidLeggingsNetherite() {
            return get("textures/models/armor/netherite_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyBlack() {
            return get("textures/entity/llama/decor/black.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyBlue() {
            return get("textures/entity/llama/decor/blue.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyBrown() {
            return get("textures/entity/llama/decor/brown.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyCyan() {
            return get("textures/entity/llama/decor/cyan.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyGray() {
            return get("textures/entity/llama/decor/gray.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyGreen() {
            return get("textures/entity/llama/decor/green.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyLightBlue() {
            return get("textures/entity/llama/decor/light_blue.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyLightGray() {
            return get("textures/entity/llama/decor/light_gray.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyLime() {
            return get("textures/entity/llama/decor/lime.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyMagenta() {
            return get("textures/entity/llama/decor/magenta.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyOrange() {
            return get("textures/entity/llama/decor/orange.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyPink() {
            return get("textures/entity/llama/decor/pink.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyPurple() {
            return get("textures/entity/llama/decor/purple.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyRed() {
            return get("textures/entity/llama/decor/red.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyTraderLlama() {
            return get("textures/entity/llama/decor/trader_llama.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyWhite() {
            return get("textures/entity/llama/decor/white.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyYellow() {
            return get("textures/entity/llama/decor/yellow.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentWingsElytra() {
            return get("textures/entity/elytra.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentWolfBodyArmadilloScute() {
            return get("textures/entity/wolf/wolf_armor.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentWolfBodyArmadilloScuteOverlay() {
            return get("textures/entity/wolf/wolf_armor_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> signsHangingPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsPaleOak() {
            return null;
        }

    }

    static class ImagesGuiImpl extends Minecraft1205PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> hangingSignsPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBundleBundleProgressbarBorder() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBundleBundleProgressbarFill() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBundleBundleProgressbarFull() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBundleSlotBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBundleSlotHighlightBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBundleSlotHighlightFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotHighlightBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotHighlightFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesHudAirEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesTooltipBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesTooltipFrame() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft1210PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blackBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blackBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blackBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bordureIndentedBannerPattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fieldMasonedBannerPattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakChestBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakDoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowBundleOpenFront() {
            return null;
        }

    }

    static class ImagesTrimsImpl extends Minecraft1205PlatformImpl.ImagesTrimsImpl implements ImagesTrims {

        public ImagesTrimsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidBolt() {
            return get("textures/trims/models/armor/bolt.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidCoast() {
            return get("textures/trims/models/armor/coast.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidDune() {
            return get("textures/trims/models/armor/dune.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidEye() {
            return get("textures/trims/models/armor/eye.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidFlow() {
            return get("textures/trims/models/armor/flow.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidHost() {
            return get("textures/trims/models/armor/host.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidRaiser() {
            return get("textures/trims/models/armor/raiser.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidRib() {
            return get("textures/trims/models/armor/rib.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidSentry() {
            return get("textures/trims/models/armor/sentry.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidShaper() {
            return get("textures/trims/models/armor/shaper.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidSilence() {
            return get("textures/trims/models/armor/silence.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidSnout() {
            return get("textures/trims/models/armor/snout.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidSpire() {
            return get("textures/trims/models/armor/spire.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidTide() {
            return get("textures/trims/models/armor/tide.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidVex() {
            return get("textures/trims/models/armor/vex.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidWard() {
            return get("textures/trims/models/armor/ward.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidWayfinder() {
            return get("textures/trims/models/armor/wayfinder.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidWild() {
            return get("textures/trims/models/armor/wild.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsBolt() {
            return get("textures/trims/models/armor/bolt_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsCoast() {
            return get("textures/trims/models/armor/coast_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsDune() {
            return get("textures/trims/models/armor/dune_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsEye() {
            return get("textures/trims/models/armor/eye_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsFlow() {
            return get("textures/trims/models/armor/flow_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsHost() {
            return get("textures/trims/models/armor/host_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsRaiser() {
            return get("textures/trims/models/armor/raiser_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsRib() {
            return get("textures/trims/models/armor/rib_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsSentry() {
            return get("textures/trims/models/armor/sentry_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsShaper() {
            return get("textures/trims/models/armor/shaper_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsSilence() {
            return get("textures/trims/models/armor/silence_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsSnout() {
            return get("textures/trims/models/armor/snout_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsSpire() {
            return get("textures/trims/models/armor/spire_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsTide() {
            return get("textures/trims/models/armor/tide_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsVex() {
            return get("textures/trims/models/armor/vex_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsWard() {
            return get("textures/trims/models/armor/ward_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsWayfinder() {
            return get("textures/trims/models/armor/wayfinder_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> entityHumanoidLeggingsWild() {
            return get("textures/trims/models/armor/wild_leggings.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1205PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> beeNestEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> beehiveEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> creakingHeart() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> creakingHeartActive() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> creakingHeartActiveHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> creakingHeartHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mossyCarpetSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleHangingMoss() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleHangingMossTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleMossBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleMossCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleMossCarpetSideSmall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleMossCarpetSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakButtonInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakButtonPressed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakDoorBottomLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakDoorBottomLeftOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakDoorBottomRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakDoorBottomRightOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakDoorTopLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakDoorTopLeftOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakDoorTopRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakDoorTopRightOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakFenceGate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakFenceGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakFenceGateWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakFenceGateWallOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakFenceInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakFencePost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakFenceSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakLogHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakPlanks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakPressurePlate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakPressurePlateDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakTrapdoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakTrapdoorOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakTrapdoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pottedPaleOakSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> strippedPaleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> strippedPaleOakLogHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> strippedPaleOakWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateRedstoneTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateRedstoneTorchWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateTorchUnlit() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateTorchWallUnlit() {
            return null;
        }

    }

    static class ModelsEquipmentImpl implements ModelsEquipment {

        protected final @NotNull NexoMinecraft nexo;

        public ModelsEquipmentImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Model> armadilloScute() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> chainmail() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> elytra() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> gold() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> iron() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> leather() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> traderLlama() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> turtleScute() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowCarpet() {
            return null;
        }

        protected @Nullable Resource<Model> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.MODEL, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ModelsItemImpl extends Minecraft1210PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> beeNestEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> beeNestHoney() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> beehiveEmpty() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> beehiveHoney() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bordureIndentedBannerPattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> creakingHeart() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> creakingSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fieldMasonedBannerPattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleHangingMoss() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleMossBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleMossCarpet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakChestBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakDoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakFence() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakFenceGate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakPlanks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakPressurePlate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakTrapdoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> strippedPaleOakLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> strippedPaleOakWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowBundleOpenFront() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1210PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag batsSpawnableOn() {
            return Feature.Tag.of("minecraft", "bats_spawnable_on");
        }

    }

    static class ItemTagsImpl extends Minecraft1210PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag brewingFuel() {
            return Feature.Tag.of("minecraft", "brewing_fuel");
        }

        @Override
        public @NotNull Feature.Tag bundles() {
            return Feature.Tag.of("minecraft", "bundles");
        }

        @Override
        public @NotNull Feature.Tag diamondToolMaterials() {
            return Feature.Tag.of("minecraft", "diamond_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag duplicatesAllays() {
            return Feature.Tag.of("minecraft", "duplicates_allays");
        }

        @Override
        public @NotNull Feature.Tag furnaceMinecartFuel() {
            return Feature.Tag.of("minecraft", "furnace_minecart_fuel");
        }

        @Override
        public @NotNull Feature.Tag gazeDisguiseEquipment() {
            return Feature.Tag.of("minecraft", "gaze_disguise_equipment");
        }

        @Override
        public @NotNull Feature.Tag goldToolMaterials() {
            return Feature.Tag.of("minecraft", "gold_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag ironToolMaterials() {
            return Feature.Tag.of("minecraft", "iron_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag mapInvisibilityEquipment() {
            return Feature.Tag.of("minecraft", "map_invisibility_equipment");
        }

        @Override
        public @NotNull Feature.Tag netheriteToolMaterials() {
            return Feature.Tag.of("minecraft", "netherite_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag pandaEatsFromGround() {
            return Feature.Tag.of("minecraft", "panda_eats_from_ground");
        }

        @Override
        public @NotNull Feature.Tag piglinSafeArmor() {
            return Feature.Tag.of("minecraft", "piglin_safe_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsChainArmor() {
            return Feature.Tag.of("minecraft", "repairs_chain_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsDiamondArmor() {
            return Feature.Tag.of("minecraft", "repairs_diamond_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsGoldArmor() {
            return Feature.Tag.of("minecraft", "repairs_gold_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsIronArmor() {
            return Feature.Tag.of("minecraft", "repairs_iron_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsLeatherArmor() {
            return Feature.Tag.of("minecraft", "repairs_leather_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsNetheriteArmor() {
            return Feature.Tag.of("minecraft", "repairs_netherite_armor");
        }

        @Override
        public @NotNull Feature.Tag repairsTurtleHelmet() {
            return Feature.Tag.of("minecraft", "repairs_turtle_helmet");
        }

        @Override
        public @NotNull Feature.Tag repairsWolfArmor() {
            return Feature.Tag.of("minecraft", "repairs_wolf_armor");
        }

        @Override
        public @NotNull Feature.Tag shulkerBoxes() {
            return Feature.Tag.of("minecraft", "shulker_boxes");
        }

        @Override
        public @NotNull Feature.Tag villagerPicksUp() {
            return Feature.Tag.of("minecraft", "villager_picks_up");
        }

        @Override
        public @NotNull Feature.Tag woodenToolMaterials() {
            return Feature.Tag.of("minecraft", "wooden_tool_materials");
        }

    }

    static class EntityTagsImpl extends Minecraft1210PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag boat() {
            return Feature.Tag.of("minecraft", "boat");
        }

    }

}
