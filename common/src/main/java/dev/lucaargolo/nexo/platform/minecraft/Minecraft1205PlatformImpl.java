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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1202Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1203Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1205Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1205PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1205Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1200Platform.Biomes biomes;
    private @Nullable Minecraft1202Platform.Decorations decorations;
    private @Nullable Minecraft1200Platform.Structures structures;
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

    public Minecraft1205PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.20.5";
    }

    @Override
    public int dataVersion() {
        return 3837;
    }

    @Override
    public int assetVersion() {
        return 32;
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
    public @NotNull Minecraft1202Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1202PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1200Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1200PlatformImpl.StructuresImpl(this.nexo);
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
        result.put(Feature.Type.ITEM, buildMap(1330, Minecraft1205PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(130, Minecraft1205PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1607, Minecraft1205PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1205PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(232, Minecraft1202PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(33, Minecraft1200PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1802, Minecraft1205PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1203PlatformImpl.applyBlocksMap(map);
        putSame(map, "heavy_core", "vault");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1203PlatformImpl.applyItemsMap(map);
        removeAll(map, "scute");
        putSame(map,
                "armadillo_scute", "armadillo_spawn_egg", "bogged_spawn_egg", "bolt_armor_trim_smithing_template", "breeze_rod", "flow_armor_trim_smithing_template", "flow_banner_pattern", "flow_pottery_sherd",
                "guster_banner_pattern", "guster_pottery_sherd", "heavy_core", "mace", "ominous_bottle", "ominous_trial_key", "scrape_pottery_sherd", "turtle_scute",
                "vault", "wind_charge", "wolf_armor"
        );
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1203PlatformImpl.applyEntitiesMap(map);
        putSame(map, "armadillo", "bogged", "breeze_wind_charge", "ominous_item_spawner");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1203PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.generic.wind_burst");
        putSame(map,
                "block.cobweb.break", "block.cobweb.fall", "block.cobweb.hit", "block.cobweb.place", "block.cobweb.step", "block.heavy_core.break", "block.heavy_core.fall", "block.heavy_core.hit",
                "block.heavy_core.place", "block.heavy_core.step", "block.trial_spawner.about_to_spawn_item", "block.trial_spawner.spawn_item", "block.trial_spawner.spawn_item_begin", "block.vault.activate", "block.vault.ambient", "block.vault.break",
                "block.vault.close_shutter", "block.vault.deactivate", "block.vault.eject_item", "block.vault.fall", "block.vault.hit", "block.vault.insert_item", "block.vault.insert_item_fail", "block.vault.open_shutter",
                "block.vault.place", "block.vault.step", "block.wet_sponge.dries", "entity.armadillo.ambient", "entity.armadillo.brush", "entity.armadillo.death", "entity.armadillo.eat", "entity.armadillo.hurt",
                "entity.armadillo.hurt_reduced", "entity.armadillo.land", "entity.armadillo.peek", "entity.armadillo.roll", "entity.armadillo.scute_drop", "entity.armadillo.step", "entity.armadillo.unroll_finish", "entity.armadillo.unroll_start",
                "entity.bogged.ambient", "entity.bogged.death", "entity.bogged.hurt", "entity.bogged.shear", "entity.bogged.step", "entity.breeze.charge", "entity.breeze.deflect", "entity.breeze.whirl",
                "entity.breeze.wind_burst", "entity.donkey.jump", "entity.mule.jump", "entity.parrot.imitate.bogged", "entity.wind_charge.throw", "entity.wind_charge.wind_burst", "event.mob_effect.bad_omen", "event.mob_effect.raid_omen",
                "event.mob_effect.trial_omen", "item.armor.equip_wolf", "item.armor.unequip_wolf", "item.mace.smash_air", "item.mace.smash_ground", "item.mace.smash_ground_heavy", "item.ominous_bottle.dispose", "item.wolf_armor.break",
                "item.wolf_armor.crack", "item.wolf_armor.damage", "item.wolf_armor.repair"
        );
        map.put("block.trial_spawner.ambient_charged", "block.trial_spawner.ambient_ominous");
        map.put("block.trial_spawner.charge_activate", "block.trial_spawner.ominous_activate");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1203PlatformImpl.applyParticlesMap(map);
        removeAll(map, "ambient_entity_effect", "gust_emitter");
        putSame(map,
                "dust_pillar", "gust_emitter_large", "gust_emitter_small", "infested", "item_cobweb", "ominous_spawning", "raid_omen", "small_gust",
                "trial_omen", "trial_spawner_detection_ominous", "vault_connection"
        );
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1203PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/heavy_core", "blocks/vault", "chests/trial_chambers/reward_common", "chests/trial_chambers/reward_ominous", "chests/trial_chambers/reward_ominous_common", "chests/trial_chambers/reward_ominous_rare", "chests/trial_chambers/reward_ominous_unique", "chests/trial_chambers/reward_rare",
                "chests/trial_chambers/reward_unique", "entities/armadillo", "entities/bogged", "equipment/trial_chamber", "equipment/trial_chamber_melee", "equipment/trial_chamber_ranged", "gameplay/panda_sneeze", "shearing/bogged",
                "spawners/ominous/trial_chamber/consumables", "spawners/ominous/trial_chamber/key", "spawners/trial_chamber/items_to_drop_when_ominous"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1203PlatformImpl.applyCommandsMap(map);
        putSame(map, "transfer");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1203PlatformImpl.applyDataMap(map);
        removeAll(map, "horse.jump_strength");
        putSame(map,
                "attribute_modifiers", "banner_patterns", "base_color", "bees", "block_entity_data", "block_state", "bucket_entity_data", "bundle_contents",
                "can_break", "can_place_on", "charged_projectiles", "container", "container_loot", "creative_slot_lock", "custom_data", "custom_model_data",
                "custom_name", "damage", "debug_stick_state", "dyed_color", "enchantment_glint_override", "enchantments", "entity_data", "fire_resistant",
                "firework_explosion", "fireworks", "food", "heavy_core/waterlogged", "hide_additional_tooltip", "hide_tooltip", "instrument", "intangible_projectile",
                "item_name", "lock", "lodestone_tracker", "lore", "map_color", "map_decorations", "map_id", "map_post_processing",
                "max_damage", "max_stack_size", "note_block_sound", "ominous_bottle_amplifier", "pot_decorations", "potion_contents", "profile", "rarity",
                "recipes", "repair_cost", "stored_enchantments", "suspicious_stew_effects", "tool", "trial_spawner/ominous", "trim", "unbreakable",
                "vault/facing", "vault/ominous", "vault/vault_state", "writable_book_content", "written_book_content"
        );
        map.put("generic.fall_damage_multiplier", "generic/fall_damage_multiplier");
        map.put("generic.gravity", "generic/gravity");
        map.put("generic.jump_strength", "generic/jump_strength");
        map.put("generic.safe_fall_distance", "generic/safe_fall_distance");
        map.put("generic.scale", "generic/scale");
        map.put("generic.step_height", "generic/step_height");
        map.put("player.block_break_speed", "player/block_break_speed");
        map.put("player.block_interaction_range", "player/block_interaction_range");
        map.put("player.entity_interaction_range", "player/entity_interaction_range");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable SoundsEvent event;
        private @Nullable SoundsItem item;
        private @Nullable Minecraft1200Platform.SoundsMusic music;
        private @Nullable Minecraft1200Platform.SoundsMusicDisc musicDisc;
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
        public @NotNull SoundsEvent event() {
            if (this.event == null) {
                this.event = new SoundsEventImpl(this.nexo);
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
        public @NotNull Minecraft1200Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft1200PlatformImpl.SoundsMusicDiscImpl(this.nexo);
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
        private @Nullable Minecraft1200Platform.LootsArchaeology archaeology;
        private @Nullable LootsBlock block;
        private @Nullable LootsChest chest;
        private @Nullable Minecraft1203Platform.LootsDispenser dispenser;
        private @Nullable LootsEntity entity;
        private @Nullable LootsEquipment equipment;
        private @Nullable LootsGameplay gameplay;
        private @Nullable Minecraft1203Platform.LootsPot pot;
        private @Nullable LootsShearing shearing;
        private @Nullable LootsSpawner spawner;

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
        public @NotNull LootsChest chest() {
            if (this.chest == null) {
                this.chest = new LootsChestImpl(this.nexo);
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
        public @NotNull LootsEquipment equipment() {
            if (this.equipment == null) {
                this.equipment = new LootsEquipmentImpl(this.nexo);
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
        public @NotNull LootsSpawner spawner() {
            if (this.spawner == null) {
                this.spawner = new LootsSpawnerImpl(this.nexo);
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
        private @Nullable ImagesMap map;
        private @Nullable ImagesMisc misc;
        private @Nullable ImagesMobEffect mobEffect;
        private @Nullable Minecraft1170Platform.ImagesModels models;
        private @Nullable Minecraft1190Platform.ImagesPainting painting;
        private @Nullable ImagesParticle particle;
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
        public @NotNull Minecraft1190Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft1190PlatformImpl.ImagesPaintingImpl(this.nexo);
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
        private @Nullable Minecraft1200Platform.BiomeTags biome;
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
        public @NotNull Minecraft1200Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft1200PlatformImpl.BiomeTagsImpl();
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

    static class BlocksImpl extends Minecraft1203PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> heavyCore() {
            return get("heavy_core");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> vault() {
            return get("vault");
        }

    }

    static class ItemsImpl extends Minecraft1203PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> armadilloScute() {
            return get("armadillo_scute");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> armadilloSpawnEgg() {
            return get("armadillo_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> boggedSpawnEgg() {
            return get("bogged_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> boltArmorTrimSmithingTemplate() {
            return get("bolt_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> breezeRod() {
            return get("breeze_rod");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> flowArmorTrimSmithingTemplate() {
            return get("flow_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> flowBannerPattern() {
            return get("flow_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> flowPotterySherd() {
            return get("flow_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> gusterBannerPattern() {
            return get("guster_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> gusterPotterySherd() {
            return get("guster_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> heavyCore() {
            return get("heavy_core");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mace() {
            return get("mace");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ominousBottle() {
            return get("ominous_bottle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ominousTrialKey() {
            return get("ominous_trial_key");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> scrapePotterySherd() {
            return get("scrape_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> turtleScute() {
            return get("turtle_scute");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> vault() {
            return get("vault");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> windCharge() {
            return get("wind_charge");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wolfArmor() {
            return get("wolf_armor");
        }

    }

    static class EntitiesImpl extends Minecraft1203PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> armadillo() {
            return get("armadillo");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> bogged() {
            return get("bogged");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> breezeWindCharge() {
            return get("breeze_wind_charge");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> ominousItemSpawner() {
            return get("ominous_item_spawner");
        }

    }

    static class SoundsBlockImpl extends Minecraft1203PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cobwebBreak() {
            return get("block.cobweb.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cobwebFall() {
            return get("block.cobweb.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cobwebHit() {
            return get("block.cobweb.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cobwebPlace() {
            return get("block.cobweb.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cobwebStep() {
            return get("block.cobweb.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> heavyCoreBreak() {
            return get("block.heavy_core.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> heavyCoreFall() {
            return get("block.heavy_core.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> heavyCoreHit() {
            return get("block.heavy_core.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> heavyCorePlace() {
            return get("block.heavy_core.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> heavyCoreStep() {
            return get("block.heavy_core.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerAboutToSpawnItem() {
            return get("block.trial_spawner.about_to_spawn_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerAmbientCharged() {
            return get("block.trial_spawner.ambient_ominous");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerChargeActivate() {
            return get("block.trial_spawner.ominous_activate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerSpawnItem() {
            return get("block.trial_spawner.spawn_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerSpawnItemBegin() {
            return get("block.trial_spawner.spawn_item_begin");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultActivate() {
            return get("block.vault.activate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultAmbient() {
            return get("block.vault.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultBreak() {
            return get("block.vault.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultCloseShutter() {
            return get("block.vault.close_shutter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultDeactivate() {
            return get("block.vault.deactivate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultEjectItem() {
            return get("block.vault.eject_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultFall() {
            return get("block.vault.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultHit() {
            return get("block.vault.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultInsertItem() {
            return get("block.vault.insert_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultInsertItemFail() {
            return get("block.vault.insert_item_fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultOpenShutter() {
            return get("block.vault.open_shutter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultPlace() {
            return get("block.vault.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vaultStep() {
            return get("block.vault.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetSpongeDries() {
            return get("block.wet_sponge.dries");
        }

    }

    static class SoundsEntityImpl extends Minecraft1203PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloAmbient() {
            return get("entity.armadillo.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloBrush() {
            return get("entity.armadillo.brush");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloDeath() {
            return get("entity.armadillo.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloEat() {
            return get("entity.armadillo.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloHurt() {
            return get("entity.armadillo.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloHurtReduced() {
            return get("entity.armadillo.hurt_reduced");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloLand() {
            return get("entity.armadillo.land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloPeek() {
            return get("entity.armadillo.peek");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloRoll() {
            return get("entity.armadillo.roll");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloScuteDrop() {
            return get("entity.armadillo.scute_drop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloStep() {
            return get("entity.armadillo.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloUnrollFinish() {
            return get("entity.armadillo.unroll_finish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armadilloUnrollStart() {
            return get("entity.armadillo.unroll_start");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boggedAmbient() {
            return get("entity.bogged.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boggedDeath() {
            return get("entity.bogged.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boggedHurt() {
            return get("entity.bogged.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boggedShear() {
            return get("entity.bogged.shear");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boggedStep() {
            return get("entity.bogged.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeCharge() {
            return get("entity.breeze.charge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeDeflect() {
            return get("entity.breeze.deflect");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeWhirl() {
            return get("entity.breeze.whirl");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeWindBurst() {
            return get("entity.breeze.wind_burst");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> donkeyJump() {
            return get("entity.donkey.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muleJump() {
            return get("entity.mule.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateBogged() {
            return get("entity.parrot.imitate.bogged");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> windChargeThrow() {
            return get("entity.wind_charge.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> windChargeWindBurst() {
            return get("entity.wind_charge.wind_burst");
        }

    }

    static class SoundsEventImpl extends Minecraft1140PlatformImpl.SoundsEventImpl implements SoundsEvent {

        public SoundsEventImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mobEffectBadOmen() {
            return get("event.mob_effect.bad_omen");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mobEffectRaidOmen() {
            return get("event.mob_effect.raid_omen");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mobEffectTrialOmen() {
            return get("event.mob_effect.trial_omen");
        }

    }

    static class SoundsItemImpl extends Minecraft1200PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipWolf() {
            return get("item.armor.equip_wolf");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorUnequipWolf() {
            return get("item.armor.unequip_wolf");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> maceSmashAir() {
            return get("item.mace.smash_air");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> maceSmashGround() {
            return get("item.mace.smash_ground");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> maceSmashGroundHeavy() {
            return get("item.mace.smash_ground_heavy");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ominousBottleDispose() {
            return get("item.ominous_bottle.dispose");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfArmorBreak() {
            return get("item.wolf_armor.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfArmorCrack() {
            return get("item.wolf_armor.crack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfArmorDamage() {
            return get("item.wolf_armor.damage");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfArmorRepair() {
            return get("item.wolf_armor.repair");
        }

    }

    static class ParticlesImpl extends Minecraft1203PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> dustPillar() {
            return get("dust_pillar");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> gustEmitterLarge() {
            return get("gust_emitter_large");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> gustEmitterSmall() {
            return get("gust_emitter_small");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> infested() {
            return get("infested");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> itemCobweb() {
            return get("item_cobweb");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> ominousSpawning() {
            return get("ominous_spawning");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> raidOmen() {
            return get("raid_omen");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> smallGust() {
            return get("small_gust");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> trialOmen() {
            return get("trial_omen");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> trialSpawnerDetectionOminous() {
            return get("trial_spawner_detection_ominous");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> vaultConnection() {
            return get("vault_connection");
        }

    }

    static class LootsBlockImpl extends Minecraft1203PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heavyCore() {
            return get("blocks/heavy_core");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> vault() {
            return get("blocks/vault");
        }

    }

    static class LootsChestImpl extends Minecraft1203PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersRewardCommon() {
            return get("chests/trial_chambers/reward_common");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersRewardOminous() {
            return get("chests/trial_chambers/reward_ominous");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersRewardOminousCommon() {
            return get("chests/trial_chambers/reward_ominous_common");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersRewardOminousRare() {
            return get("chests/trial_chambers/reward_ominous_rare");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersRewardOminousUnique() {
            return get("chests/trial_chambers/reward_ominous_unique");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersRewardRare() {
            return get("chests/trial_chambers/reward_rare");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersRewardUnique() {
            return get("chests/trial_chambers/reward_unique");
        }

    }

    static class LootsEntityImpl extends Minecraft1203PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> armadillo() {
            return get("entities/armadillo");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bogged() {
            return get("entities/bogged");
        }

    }

    static class LootsEquipmentImpl implements LootsEquipment {

        protected final @NotNull NexoMinecraft nexo;

        public LootsEquipmentImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChamber() {
            return get("equipment/trial_chamber");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChamberMelee() {
            return get("equipment/trial_chamber_melee");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChamberRanged() {
            return get("equipment/trial_chamber_ranged");
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsGameplayImpl extends Minecraft1200PlatformImpl.LootsGameplayImpl implements LootsGameplay {

        public LootsGameplayImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pandaSneeze() {
            return get("gameplay/panda_sneeze");
        }

    }

    static class LootsShearingImpl implements LootsShearing {

        protected final @NotNull NexoMinecraft nexo;

        public LootsShearingImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bogged() {
            return get("shearing/bogged");
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsSpawnerImpl extends Minecraft1203PlatformImpl.LootsSpawnerImpl implements LootsSpawner {

        public LootsSpawnerImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ominousTrialChamberConsumables() {
            return get("spawners/ominous/trial_chamber/consumables");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ominousTrialChamberKey() {
            return get("spawners/ominous/trial_chamber/key");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChamberItemsToDropWhenOminous() {
            return get("spawners/trial_chamber/items_to_drop_when_ominous");
        }

    }

    static class CommandsImpl extends Minecraft1203PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> transfer() {
            return get("transfer");
        }

    }

    static class DataImpl extends Minecraft100PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> attributeModifiers() {
            return get("attribute_modifiers");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> bannerPatterns() {
            return get("banner_patterns");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> baseColor() {
            return get("base_color");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> bees() {
            return get("bees");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> blockEntityData() {
            return get("block_entity_data");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> blockState() {
            return get("block_state");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> bucketEntityData() {
            return get("bucket_entity_data");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> bundleContents() {
            return get("bundle_contents");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> canBreak() {
            return get("can_break");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> canPlaceOn() {
            return get("can_place_on");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> chargedProjectiles() {
            return get("charged_projectiles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> container() {
            return get("container");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> containerLoot() {
            return get("container_loot");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> creativeSlotLock() {
            return get("creative_slot_lock");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> customData() {
            return get("custom_data");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> customModelData() {
            return get("custom_model_data");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> customName() {
            return get("custom_name");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> damage() {
            return get("damage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> debugStickState() {
            return get("debug_stick_state");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> dyedColor() {
            return get("dyed_color");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> enchantmentGlintOverride() {
            return get("enchantment_glint_override");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> enchantments() {
            return get("enchantments");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> entityData() {
            return get("entity_data");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> fireResistant() {
            return get("fire_resistant");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> fireworkExplosion() {
            return get("firework_explosion");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> fireworks() {
            return get("fireworks");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> food() {
            return get("food");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> hideAdditionalTooltip() {
            return get("hide_additional_tooltip");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> hideTooltip() {
            return get("hide_tooltip");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> instrument() {
            return get("instrument");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> intangibleProjectile() {
            return get("intangible_projectile");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> itemName() {
            return get("item_name");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> lock() {
            return get("lock");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> lodestoneTracker() {
            return get("lodestone_tracker");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> lore() {
            return get("lore");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> mapColor() {
            return get("map_color");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> mapDecorations() {
            return get("map_decorations");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> mapId() {
            return get("map_id");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> mapPostProcessing() {
            return get("map_post_processing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> maxDamage() {
            return get("max_damage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> maxStackSize() {
            return get("max_stack_size");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> noteBlockSound() {
            return get("note_block_sound");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> ominousBottleAmplifier() {
            return get("ominous_bottle_amplifier");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> potDecorations() {
            return get("pot_decorations");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> potionContents() {
            return get("potion_contents");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> profile() {
            return get("profile");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> rarity() {
            return get("rarity");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> recipes() {
            return get("recipes");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> repairCost() {
            return get("repair_cost");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> storedEnchantments() {
            return get("stored_enchantments");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> suspiciousStewEffects() {
            return get("suspicious_stew_effects");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tool() {
            return get("tool");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> trim() {
            return get("trim");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> unbreakable() {
            return get("unbreakable");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> writableBookContent() {
            return get("writable_book_content");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> writtenBookContent() {
            return get("written_book_content");
        }

    }

    static class AttributesImpl extends Minecraft1202PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericFallDamageMultiplier() {
            return getDouble("generic/fall_damage_multiplier");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericGravity() {
            return getDouble("generic/gravity");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericJumpStrength() {
            return getDouble("generic/jump_strength");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericSafeFallDistance() {
            return getDouble("generic/safe_fall_distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericScale() {
            return getDouble("generic/scale");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericStepHeight() {
            return getDouble("generic/step_height");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerBlockBreakSpeed() {
            return getDouble("player/block_break_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerBlockInteractionRange() {
            return getDouble("player/block_interaction_range");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> playerEntityInteractionRange() {
            return getDouble("player/entity_interaction_range");
        }

    }

    static class PropertiesBlockImpl extends Minecraft1203PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> heavyCoreWaterlogged() {
            return getConstrained("heavy_core/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> trialSpawnerOminous() {
            return getConstrained("trial_spawner/ominous");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> vaultFacing() {
            return getConstrained("vault/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> vaultOminous() {
            return getConstrained("vault/ominous");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> vaultVaultState() {
            return getConstrained("vault/vault_state");
        }

    }

    static class ShadersImpl extends Minecraft1203PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> rendertypeClouds() {
            return get("shaders/core/rendertype_clouds");
        }

    }

    static class ImagesBlockImpl extends Minecraft1203PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> heavyCore() {
            return get("textures/block/heavy_core.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerSideActiveOminous() {
            return get("textures/block/trial_spawner_side_active_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerSideInactiveOminous() {
            return get("textures/block/trial_spawner_side_inactive_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerTopActiveOminous() {
            return get("textures/block/trial_spawner_top_active_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerTopEjectingRewardOminous() {
            return get("textures/block/trial_spawner_top_ejecting_reward_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerTopInactiveOminous() {
            return get("textures/block/trial_spawner_top_inactive_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> vaultBottom() {
            return get("textures/block/vault_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> vaultBottomOminous() {
            return get("textures/block/vault_bottom_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> vaultFrontEjecting() {
            return get("textures/block/vault_front_ejecting.png");
        }

        @Override
        public @Nullable Resource<Image> vaultFrontEjectingOminous() {
            return get("textures/block/vault_front_ejecting_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> vaultFrontOff() {
            return get("textures/block/vault_front_off.png");
        }

        @Override
        public @Nullable Resource<Image> vaultFrontOffOminous() {
            return get("textures/block/vault_front_off_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> vaultFrontOn() {
            return get("textures/block/vault_front_on.png");
        }

        @Override
        public @Nullable Resource<Image> vaultFrontOnOminous() {
            return get("textures/block/vault_front_on_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> vaultSideOff() {
            return get("textures/block/vault_side_off.png");
        }

        @Override
        public @Nullable Resource<Image> vaultSideOffOminous() {
            return get("textures/block/vault_side_off_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> vaultSideOn() {
            return get("textures/block/vault_side_on.png");
        }

        @Override
        public @Nullable Resource<Image> vaultSideOnOminous() {
            return get("textures/block/vault_side_on_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> vaultTop() {
            return get("textures/block/vault_top.png");
        }

        @Override
        public @Nullable Resource<Image> vaultTopEjecting() {
            return get("textures/block/vault_top_ejecting.png");
        }

        @Override
        public @Nullable Resource<Image> vaultTopEjectingOminous() {
            return get("textures/block/vault_top_ejecting_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> vaultTopOminous() {
            return get("textures/block/vault_top_ominous.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1203PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> armadillo() {
            return get("textures/entity/armadillo.png");
        }

        @Override
        public @Nullable Resource<Image> bannerFlow() {
            return get("textures/entity/banner/flow.png");
        }

        @Override
        public @Nullable Resource<Image> bannerGuster() {
            return get("textures/entity/banner/guster.png");
        }

        @Override
        public @Nullable Resource<Image> breezeBreezeEyes() {
            return get("textures/entity/breeze/breeze_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotFlowPotteryPattern() {
            return get("textures/entity/decorated_pot/flow_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotGusterPotteryPattern() {
            return get("textures/entity/decorated_pot/guster_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotScrapePotteryPattern() {
            return get("textures/entity/decorated_pot/scrape_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> shieldFlow() {
            return get("textures/entity/shield/flow.png");
        }

        @Override
        public @Nullable Resource<Image> shieldGuster() {
            return get("textures/entity/shield/guster.png");
        }

        @Override
        public @Nullable Resource<Image> skeletonBogged() {
            return get("textures/entity/skeleton/bogged.png");
        }

        @Override
        public @Nullable Resource<Image> skeletonBoggedOverlay() {
            return get("textures/entity/skeleton/bogged_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfArmor() {
            return get("textures/entity/wolf/wolf_armor.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfArmorCrackinessHigh() {
            return get("textures/entity/wolf/wolf_armor_crackiness_high.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfArmorCrackinessLow() {
            return get("textures/entity/wolf/wolf_armor_crackiness_low.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfArmorCrackinessMedium() {
            return get("textures/entity/wolf/wolf_armor_crackiness_medium.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfArmorOverlay() {
            return get("textures/entity/wolf/wolf_armor_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfAshen() {
            return get("textures/entity/wolf/wolf_ashen.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfAshenAngry() {
            return get("textures/entity/wolf/wolf_ashen_angry.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfAshenTame() {
            return get("textures/entity/wolf/wolf_ashen_tame.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfBlack() {
            return get("textures/entity/wolf/wolf_black.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfBlackAngry() {
            return get("textures/entity/wolf/wolf_black_angry.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfBlackTame() {
            return get("textures/entity/wolf/wolf_black_tame.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfChestnut() {
            return get("textures/entity/wolf/wolf_chestnut.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfChestnutAngry() {
            return get("textures/entity/wolf/wolf_chestnut_angry.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfChestnutTame() {
            return get("textures/entity/wolf/wolf_chestnut_tame.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfRusty() {
            return get("textures/entity/wolf/wolf_rusty.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfRustyAngry() {
            return get("textures/entity/wolf/wolf_rusty_angry.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfRustyTame() {
            return get("textures/entity/wolf/wolf_rusty_tame.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSnowy() {
            return get("textures/entity/wolf/wolf_snowy.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSnowyAngry() {
            return get("textures/entity/wolf/wolf_snowy_angry.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSnowyTame() {
            return get("textures/entity/wolf/wolf_snowy_tame.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSpotted() {
            return get("textures/entity/wolf/wolf_spotted.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSpottedAngry() {
            return get("textures/entity/wolf/wolf_spotted_angry.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSpottedTame() {
            return get("textures/entity/wolf/wolf_spotted_tame.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfStriped() {
            return get("textures/entity/wolf/wolf_striped.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfStripedAngry() {
            return get("textures/entity/wolf/wolf_striped_angry.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfStripedTame() {
            return get("textures/entity/wolf/wolf_striped_tame.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfWoods() {
            return get("textures/entity/wolf/wolf_woods.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfWoodsAngry() {
            return get("textures/entity/wolf/wolf_woods_angry.png");
        }

        @Override
        public @Nullable Resource<Image> wolfWolfWoodsTame() {
            return get("textures/entity/wolf/wolf_woods_tame.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1203PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> inworldFooterSeparator() {
            return get("textures/gui/inworld_footer_separator.png");
        }

        @Override
        public @Nullable Resource<Image> inworldHeaderSeparator() {
            return get("textures/gui/inworld_header_separator.png");
        }

        @Override
        public @Nullable Resource<Image> inworldMenuBackground() {
            return get("textures/gui/inworld_menu_background.png");
        }

        @Override
        public @Nullable Resource<Image> inworldMenuListBackground() {
            return get("textures/gui/inworld_menu_list_background.png");
        }

        @Override
        public @Nullable Resource<Image> menuBackground() {
            return get("textures/gui/menu_background.png");
        }

        @Override
        public @Nullable Resource<Image> menuListBackground() {
            return get("textures/gui/menu_list_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetScrollerBackground() {
            return get("textures/gui/sprites/widget/scroller_background.png");
        }

        @Override
        public @Nullable Resource<Image> tabHeaderBackground() {
            return get("textures/gui/tab_header_background.png");
        }

    }

    static class ImagesItemImpl extends Minecraft1203PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> armadilloScute() {
            return get("textures/item/armadillo_scute.png");
        }

        @Override
        public @Nullable Resource<Image> boltArmorTrimSmithingTemplate() {
            return get("textures/item/bolt_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> breezeRod() {
            return get("textures/item/breeze_rod.png");
        }

        @Override
        public @Nullable Resource<Image> flowArmorTrimSmithingTemplate() {
            return get("textures/item/flow_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> flowBannerPattern() {
            return get("textures/item/flow_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> flowPotterySherd() {
            return get("textures/item/flow_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> gusterBannerPattern() {
            return get("textures/item/guster_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> gusterPotterySherd() {
            return get("textures/item/guster_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> mace() {
            return get("textures/item/mace.png");
        }

        @Override
        public @Nullable Resource<Image> ominousBottle() {
            return get("textures/item/ominous_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> ominousTrialKey() {
            return get("textures/item/ominous_trial_key.png");
        }

        @Override
        public @Nullable Resource<Image> scrapePotterySherd() {
            return get("textures/item/scrape_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> turtleScute() {
            return get("textures/item/turtle_scute.png");
        }

        @Override
        public @Nullable Resource<Image> windCharge() {
            return get("textures/item/wind_charge.png");
        }

        @Override
        public @Nullable Resource<Image> wolfArmor() {
            return get("textures/item/wolf_armor.png");
        }

        @Override
        public @Nullable Resource<Image> wolfArmorOverlay() {
            return get("textures/item/wolf_armor_overlay.png");
        }

    }

    static class ImagesMapImpl extends Minecraft1150PlatformImpl.ImagesMapImpl implements ImagesMap {

        public ImagesMapImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> decorationsBlackBanner() {
            return get("textures/map/decorations/black_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsBlueBanner() {
            return get("textures/map/decorations/blue_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsBlueMarker() {
            return get("textures/map/decorations/blue_marker.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsBrownBanner() {
            return get("textures/map/decorations/brown_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsCyanBanner() {
            return get("textures/map/decorations/cyan_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsDesertVillage() {
            return get("textures/map/decorations/desert_village.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsFrame() {
            return get("textures/map/decorations/frame.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsGrayBanner() {
            return get("textures/map/decorations/gray_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsGreenBanner() {
            return get("textures/map/decorations/green_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsJungleTemple() {
            return get("textures/map/decorations/jungle_temple.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsLightBlueBanner() {
            return get("textures/map/decorations/light_blue_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsLightGrayBanner() {
            return get("textures/map/decorations/light_gray_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsLimeBanner() {
            return get("textures/map/decorations/lime_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsMagentaBanner() {
            return get("textures/map/decorations/magenta_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsOceanMonument() {
            return get("textures/map/decorations/ocean_monument.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsOrangeBanner() {
            return get("textures/map/decorations/orange_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsPinkBanner() {
            return get("textures/map/decorations/pink_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsPlainsVillage() {
            return get("textures/map/decorations/plains_village.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsPlayer() {
            return get("textures/map/decorations/player.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsPlayerOffLimits() {
            return get("textures/map/decorations/player_off_limits.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsPlayerOffMap() {
            return get("textures/map/decorations/player_off_map.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsPurpleBanner() {
            return get("textures/map/decorations/purple_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsRedBanner() {
            return get("textures/map/decorations/red_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsRedMarker() {
            return get("textures/map/decorations/red_marker.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsRedX() {
            return get("textures/map/decorations/red_x.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsSavannaVillage() {
            return get("textures/map/decorations/savanna_village.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsSnowyVillage() {
            return get("textures/map/decorations/snowy_village.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsSwampHut() {
            return get("textures/map/decorations/swamp_hut.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsTaigaVillage() {
            return get("textures/map/decorations/taiga_village.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsTargetPoint() {
            return get("textures/map/decorations/target_point.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsTargetX() {
            return get("textures/map/decorations/target_x.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsTrialChambers() {
            return get("textures/map/decorations/trial_chambers.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsWhiteBanner() {
            return get("textures/map/decorations/white_banner.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsWoodlandMansion() {
            return get("textures/map/decorations/woodland_mansion.png");
        }

        @Override
        public @Nullable Resource<Image> decorationsYellowBanner() {
            return get("textures/map/decorations/yellow_banner.png");
        }

    }

    static class ImagesMiscImpl extends Minecraft1194PlatformImpl.ImagesMiscImpl implements ImagesMisc {

        public ImagesMiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> creditsVignette() {
            return get("textures/misc/credits_vignette.png");
        }

    }

    static class ImagesMobEffectImpl extends Minecraft1190PlatformImpl.ImagesMobEffectImpl implements ImagesMobEffect {

        public ImagesMobEffectImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> badOmen121() {
            return get("textures/mob_effect/bad_omen.png");
        }

        @Override
        public @Nullable Resource<Image> infested() {
            return get("textures/mob_effect/infested.png");
        }

        @Override
        public @Nullable Resource<Image> oozing() {
            return get("textures/mob_effect/oozing.png");
        }

        @Override
        public @Nullable Resource<Image> raidOmen() {
            return get("textures/mob_effect/raid_omen.png");
        }

        @Override
        public @Nullable Resource<Image> trialOmen() {
            return get("textures/mob_effect/trial_omen.png");
        }

        @Override
        public @Nullable Resource<Image> weaving() {
            return get("textures/mob_effect/weaving.png");
        }

        @Override
        public @Nullable Resource<Image> windCharged() {
            return get("textures/mob_effect/wind_charged.png");
        }

    }

    static class ImagesParticleImpl extends Minecraft1203PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> infested() {
            return get("textures/particle/infested.png");
        }

        @Override
        public @Nullable Resource<Image> ominousSpawning() {
            return get("textures/particle/ominous_spawning.png");
        }

        @Override
        public @Nullable Resource<Image> raidOmen() {
            return get("textures/particle/raid_omen.png");
        }

        @Override
        public @Nullable Resource<Image> smallGust0() {
            return get("textures/particle/small_gust_0.png");
        }

        @Override
        public @Nullable Resource<Image> smallGust1() {
            return get("textures/particle/small_gust_1.png");
        }

        @Override
        public @Nullable Resource<Image> smallGust2() {
            return get("textures/particle/small_gust_2.png");
        }

        @Override
        public @Nullable Resource<Image> smallGust3() {
            return get("textures/particle/small_gust_3.png");
        }

        @Override
        public @Nullable Resource<Image> smallGust4() {
            return get("textures/particle/small_gust_4.png");
        }

        @Override
        public @Nullable Resource<Image> smallGust5() {
            return get("textures/particle/small_gust_5.png");
        }

        @Override
        public @Nullable Resource<Image> smallGust6() {
            return get("textures/particle/small_gust_6.png");
        }

        @Override
        public @Nullable Resource<Image> trialOmen() {
            return get("textures/particle/trial_omen.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerDetectionOminous0() {
            return get("textures/particle/trial_spawner_detection_ominous_0.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerDetectionOminous1() {
            return get("textures/particle/trial_spawner_detection_ominous_1.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerDetectionOminous2() {
            return get("textures/particle/trial_spawner_detection_ominous_2.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerDetectionOminous3() {
            return get("textures/particle/trial_spawner_detection_ominous_3.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerDetectionOminous4() {
            return get("textures/particle/trial_spawner_detection_ominous_4.png");
        }

        @Override
        public @Nullable Resource<Image> vaultConnection() {
            return get("textures/particle/vault_connection.png");
        }

    }

    static class ImagesTrimsImpl extends Minecraft1200PlatformImpl.ImagesTrimsImpl implements ImagesTrims {

        public ImagesTrimsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> modelsArmorBolt() {
            return get("textures/trims/models/armor/bolt.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorBoltLeggings() {
            return get("textures/trims/models/armor/bolt_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorFlow() {
            return get("textures/trims/models/armor/flow.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorFlowLeggings() {
            return get("textures/trims/models/armor/flow_leggings.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1203PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> heavyCore() {
            return get("models/block/heavy_core.json");
        }

        @Override
        public @Nullable Resource<Model> templateVault() {
            return get("models/block/template_vault.json");
        }

        @Override
        public @Nullable Resource<Model> trialSpawnerActiveOminous() {
            return get("models/block/trial_spawner_active_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> trialSpawnerEjectingRewardOminous() {
            return get("models/block/trial_spawner_ejecting_reward_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> trialSpawnerInactiveOminous() {
            return get("models/block/trial_spawner_inactive_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> vault() {
            return get("models/block/vault.json");
        }

        @Override
        public @Nullable Resource<Model> vaultActive() {
            return get("models/block/vault_active.json");
        }

        @Override
        public @Nullable Resource<Model> vaultActiveOminous() {
            return get("models/block/vault_active_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> vaultEjectingReward() {
            return get("models/block/vault_ejecting_reward.json");
        }

        @Override
        public @Nullable Resource<Model> vaultEjectingRewardOminous() {
            return get("models/block/vault_ejecting_reward_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> vaultOminous() {
            return get("models/block/vault_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> vaultUnlocking() {
            return get("models/block/vault_unlocking.json");
        }

        @Override
        public @Nullable Resource<Model> vaultUnlockingOminous() {
            return get("models/block/vault_unlocking_ominous.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1203PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> armadilloScute() {
            return get("models/item/armadillo_scute.json");
        }

        @Override
        public @Nullable Resource<Model> armadilloSpawnEgg() {
            return get("models/item/armadillo_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> boggedSpawnEgg() {
            return get("models/item/bogged_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> boltArmorTrimSmithingTemplate() {
            return get("models/item/bolt_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> breezeRod() {
            return get("models/item/breeze_rod.json");
        }

        @Override
        public @Nullable Resource<Model> flowArmorTrimSmithingTemplate() {
            return get("models/item/flow_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> flowBannerPattern() {
            return get("models/item/flow_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> flowPotterySherd() {
            return get("models/item/flow_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> gusterBannerPattern() {
            return get("models/item/guster_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> gusterPotterySherd() {
            return get("models/item/guster_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> handheldMace() {
            return get("models/item/handheld_mace.json");
        }

        @Override
        public @Nullable Resource<Model> heavyCore() {
            return get("models/item/heavy_core.json");
        }

        @Override
        public @Nullable Resource<Model> mace() {
            return get("models/item/mace.json");
        }

        @Override
        public @Nullable Resource<Model> ominousBottle() {
            return get("models/item/ominous_bottle.json");
        }

        @Override
        public @Nullable Resource<Model> ominousTrialKey() {
            return get("models/item/ominous_trial_key.json");
        }

        @Override
        public @Nullable Resource<Model> scrapePotterySherd() {
            return get("models/item/scrape_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> turtleScute() {
            return get("models/item/turtle_scute.json");
        }

        @Override
        public @Nullable Resource<Model> vault() {
            return get("models/item/vault.json");
        }

        @Override
        public @Nullable Resource<Model> windCharge() {
            return get("models/item/wind_charge.json");
        }

        @Override
        public @Nullable Resource<Model> wolfArmor() {
            return get("models/item/wolf_armor.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1202PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag armadilloSpawnableOn() {
            return Feature.Tag.of("minecraft", "armadillo_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag badlandsTerracotta() {
            return Feature.Tag.of("minecraft", "badlands_terracotta");
        }

        @Override
        public @NotNull Feature.Tag doesNotBlockHoppers() {
            return Feature.Tag.of("minecraft", "does_not_block_hoppers");
        }

        @Override
        public @NotNull Feature.Tag incorrectForDiamondTool() {
            return Feature.Tag.of("minecraft", "incorrect_for_diamond_tool");
        }

        @Override
        public @NotNull Feature.Tag incorrectForGoldTool() {
            return Feature.Tag.of("minecraft", "incorrect_for_gold_tool");
        }

        @Override
        public @NotNull Feature.Tag incorrectForIronTool() {
            return Feature.Tag.of("minecraft", "incorrect_for_iron_tool");
        }

        @Override
        public @NotNull Feature.Tag incorrectForNetheriteTool() {
            return Feature.Tag.of("minecraft", "incorrect_for_netherite_tool");
        }

        @Override
        public @NotNull Feature.Tag incorrectForStoneTool() {
            return Feature.Tag.of("minecraft", "incorrect_for_stone_tool");
        }

        @Override
        public @NotNull Feature.Tag incorrectForWoodenTool() {
            return Feature.Tag.of("minecraft", "incorrect_for_wooden_tool");
        }

    }

    static class ItemTagsImpl extends Minecraft1200PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag armadilloFood() {
            return Feature.Tag.of("minecraft", "armadillo_food");
        }

        @Override
        public @NotNull Feature.Tag axolotlFood() {
            return Feature.Tag.of("minecraft", "axolotl_food");
        }

        @Override
        public @NotNull Feature.Tag beeFood() {
            return Feature.Tag.of("minecraft", "bee_food");
        }

        @Override
        public @NotNull Feature.Tag camelFood() {
            return Feature.Tag.of("minecraft", "camel_food");
        }

        @Override
        public @NotNull Feature.Tag catFood() {
            return Feature.Tag.of("minecraft", "cat_food");
        }

        @Override
        public @NotNull Feature.Tag chestArmor() {
            return Feature.Tag.of("minecraft", "chest_armor");
        }

        @Override
        public @NotNull Feature.Tag chickenFood() {
            return Feature.Tag.of("minecraft", "chicken_food");
        }

        @Override
        public @NotNull Feature.Tag cowFood() {
            return Feature.Tag.of("minecraft", "cow_food");
        }

        @Override
        public @NotNull Feature.Tag dyeable() {
            return Feature.Tag.of("minecraft", "dyeable");
        }

        @Override
        public @NotNull Feature.Tag enchantableArmor() {
            return Feature.Tag.of("minecraft", "enchantable/armor");
        }

        @Override
        public @NotNull Feature.Tag enchantableBow() {
            return Feature.Tag.of("minecraft", "enchantable/bow");
        }

        @Override
        public @NotNull Feature.Tag enchantableChestArmor() {
            return Feature.Tag.of("minecraft", "enchantable/chest_armor");
        }

        @Override
        public @NotNull Feature.Tag enchantableCrossbow() {
            return Feature.Tag.of("minecraft", "enchantable/crossbow");
        }

        @Override
        public @NotNull Feature.Tag enchantableDurability() {
            return Feature.Tag.of("minecraft", "enchantable/durability");
        }

        @Override
        public @NotNull Feature.Tag enchantableEquippable() {
            return Feature.Tag.of("minecraft", "enchantable/equippable");
        }

        @Override
        public @NotNull Feature.Tag enchantableFireAspect() {
            return Feature.Tag.of("minecraft", "enchantable/fire_aspect");
        }

        @Override
        public @NotNull Feature.Tag enchantableFishing() {
            return Feature.Tag.of("minecraft", "enchantable/fishing");
        }

        @Override
        public @NotNull Feature.Tag enchantableFootArmor() {
            return Feature.Tag.of("minecraft", "enchantable/foot_armor");
        }

        @Override
        public @NotNull Feature.Tag enchantableHeadArmor() {
            return Feature.Tag.of("minecraft", "enchantable/head_armor");
        }

        @Override
        public @NotNull Feature.Tag enchantableLegArmor() {
            return Feature.Tag.of("minecraft", "enchantable/leg_armor");
        }

        @Override
        public @NotNull Feature.Tag enchantableMining() {
            return Feature.Tag.of("minecraft", "enchantable/mining");
        }

        @Override
        public @NotNull Feature.Tag enchantableMiningLoot() {
            return Feature.Tag.of("minecraft", "enchantable/mining_loot");
        }

        @Override
        public @NotNull Feature.Tag enchantableSharpWeapon() {
            return Feature.Tag.of("minecraft", "enchantable/sharp_weapon");
        }

        @Override
        public @NotNull Feature.Tag enchantableSword() {
            return Feature.Tag.of("minecraft", "enchantable/sword");
        }

        @Override
        public @NotNull Feature.Tag enchantableTrident() {
            return Feature.Tag.of("minecraft", "enchantable/trident");
        }

        @Override
        public @NotNull Feature.Tag enchantableVanishing() {
            return Feature.Tag.of("minecraft", "enchantable/vanishing");
        }

        @Override
        public @NotNull Feature.Tag enchantableWeapon() {
            return Feature.Tag.of("minecraft", "enchantable/weapon");
        }

        @Override
        public @NotNull Feature.Tag footArmor() {
            return Feature.Tag.of("minecraft", "foot_armor");
        }

        @Override
        public @NotNull Feature.Tag frogFood() {
            return Feature.Tag.of("minecraft", "frog_food");
        }

        @Override
        public @NotNull Feature.Tag goatFood() {
            return Feature.Tag.of("minecraft", "goat_food");
        }

        @Override
        public @NotNull Feature.Tag headArmor() {
            return Feature.Tag.of("minecraft", "head_armor");
        }

        @Override
        public @NotNull Feature.Tag hoglinFood() {
            return Feature.Tag.of("minecraft", "hoglin_food");
        }

        @Override
        public @NotNull Feature.Tag horseFood() {
            return Feature.Tag.of("minecraft", "horse_food");
        }

        @Override
        public @NotNull Feature.Tag horseTemptItems() {
            return Feature.Tag.of("minecraft", "horse_tempt_items");
        }

        @Override
        public @NotNull Feature.Tag legArmor() {
            return Feature.Tag.of("minecraft", "leg_armor");
        }

        @Override
        public @NotNull Feature.Tag llamaFood() {
            return Feature.Tag.of("minecraft", "llama_food");
        }

        @Override
        public @NotNull Feature.Tag llamaTemptItems() {
            return Feature.Tag.of("minecraft", "llama_tempt_items");
        }

        @Override
        public @NotNull Feature.Tag meat() {
            return Feature.Tag.of("minecraft", "meat");
        }

        @Override
        public @NotNull Feature.Tag ocelotFood() {
            return Feature.Tag.of("minecraft", "ocelot_food");
        }

        @Override
        public @NotNull Feature.Tag pandaFood() {
            return Feature.Tag.of("minecraft", "panda_food");
        }

        @Override
        public @NotNull Feature.Tag parrotFood() {
            return Feature.Tag.of("minecraft", "parrot_food");
        }

        @Override
        public @NotNull Feature.Tag parrotPoisonousFood() {
            return Feature.Tag.of("minecraft", "parrot_poisonous_food");
        }

        @Override
        public @NotNull Feature.Tag pigFood() {
            return Feature.Tag.of("minecraft", "pig_food");
        }

        @Override
        public @NotNull Feature.Tag rabbitFood() {
            return Feature.Tag.of("minecraft", "rabbit_food");
        }

        @Override
        public @NotNull Feature.Tag sheepFood() {
            return Feature.Tag.of("minecraft", "sheep_food");
        }

        @Override
        public @NotNull Feature.Tag skulls() {
            return Feature.Tag.of("minecraft", "skulls");
        }

        @Override
        public @NotNull Feature.Tag striderFood() {
            return Feature.Tag.of("minecraft", "strider_food");
        }

        @Override
        public @NotNull Feature.Tag striderTemptItems() {
            return Feature.Tag.of("minecraft", "strider_tempt_items");
        }

        @Override
        public @NotNull Feature.Tag turtleFood() {
            return Feature.Tag.of("minecraft", "turtle_food");
        }

        @Override
        public @NotNull Feature.Tag wolfFood() {
            return Feature.Tag.of("minecraft", "wolf_food");
        }

    }

    static class EntityTagsImpl extends Minecraft1203PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag aquatic() {
            return Feature.Tag.of("minecraft", "aquatic");
        }

        @Override
        public @NotNull Feature.Tag arthropod() {
            return Feature.Tag.of("minecraft", "arthropod");
        }

        @Override
        public @NotNull Feature.Tag ignoresPoisonAndRegen() {
            return Feature.Tag.of("minecraft", "ignores_poison_and_regen");
        }

        @Override
        public @NotNull Feature.Tag illager() {
            return Feature.Tag.of("minecraft", "illager");
        }

        @Override
        public @NotNull Feature.Tag illagerFriends() {
            return Feature.Tag.of("minecraft", "illager_friends");
        }

        @Override
        public @NotNull Feature.Tag invertedHealingAndHarm() {
            return Feature.Tag.of("minecraft", "inverted_healing_and_harm");
        }

        @Override
        public @NotNull Feature.Tag notScaryForPufferfish() {
            return Feature.Tag.of("minecraft", "not_scary_for_pufferfish");
        }

        @Override
        public @NotNull Feature.Tag redirectableProjectile() {
            return Feature.Tag.of("minecraft", "redirectable_projectile");
        }

        @Override
        public @NotNull Feature.Tag sensitiveToBaneOfArthropods() {
            return Feature.Tag.of("minecraft", "sensitive_to_bane_of_arthropods");
        }

        @Override
        public @NotNull Feature.Tag sensitiveToImpaling() {
            return Feature.Tag.of("minecraft", "sensitive_to_impaling");
        }

        @Override
        public @NotNull Feature.Tag sensitiveToSmite() {
            return Feature.Tag.of("minecraft", "sensitive_to_smite");
        }

        @Override
        public @NotNull Feature.Tag witherFriends() {
            return Feature.Tag.of("minecraft", "wither_friends");
        }

    }

}
