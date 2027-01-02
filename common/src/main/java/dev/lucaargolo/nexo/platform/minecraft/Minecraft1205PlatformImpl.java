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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1202Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1205Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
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
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft1200Platform.BiomeTags biomeTags;
    private @Nullable Minecraft1190Platform.StructureTags structureTags;
    private @Nullable Minecraft1160Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable Minecraft1130Platform.BiomeColors biomeColors;
    private @Nullable Minecraft1160Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft1180Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft1160Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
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
    public @NotNull BlockTags blockTags() {
        if (this.blockTags == null) {
            this.blockTags = new BlockTagsImpl();
        }
        return this.blockTags;
    }

    @Override
    public @NotNull ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new ItemTagsImpl();
        }
        return this.itemTags;
    }

    @Override
    public @NotNull Minecraft1130Platform.FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new Minecraft1130PlatformImpl.FluidTagsImpl();
        }
        return this.fluidTags;
    }

    @Override
    public @NotNull EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new EntityTagsImpl();
        }
        return this.entityTags;
    }

    @Override
    public @NotNull Minecraft1160Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft1160PlatformImpl.RecipeTagsImpl();
        }
        return this.recipeTags;
    }

    @Override
    public @NotNull Minecraft1200Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft1200PlatformImpl.BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft1190Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft1190PlatformImpl.StructureTagsImpl();
        }
        return this.structureTags;
    }

    @Override
    public @NotNull Minecraft1160Platform.BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new Minecraft1160PlatformImpl.BlockShapesImpl(this.nexo);
        }
        return this.blockShapes;
    }

    @Override
    public @NotNull Minecraft190Platform.BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new Minecraft190PlatformImpl.BlockSoundsImpl(this.nexo);
        }
        return this.blockSounds;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockColors blockColors() {
        if (this.blockColors == null) {
            this.blockColors = new Minecraft100PlatformImpl.BlockColorsImpl(this.nexo);
        }
        return this.blockColors;
    }

    @Override
    public @NotNull Minecraft1120Platform.BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new Minecraft1120PlatformImpl.BlockMobilitiesImpl(this.nexo);
        }
        return this.blockMobilities;
    }

    @Override
    public @NotNull Minecraft100Platform.ItemRarities itemRarities() {
        if (this.itemRarities == null) {
            this.itemRarities = new Minecraft100PlatformImpl.ItemRaritiesImpl(this.nexo);
        }
        return this.itemRarities;
    }

    @Override
    public @NotNull Minecraft190Platform.FluidSounds fluidSounds() {
        if (this.fluidSounds == null) {
            this.fluidSounds = new Minecraft190PlatformImpl.FluidSoundsImpl(this.nexo);
        }
        return this.fluidSounds;
    }

    @Override
    public @NotNull Minecraft190Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft190PlatformImpl.SoundChannelsImpl(this.nexo);
        }
        return this.soundChannels;
    }

    @Override
    public @NotNull Minecraft1130Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft1130PlatformImpl.BiomeColorsImpl(this.nexo);
        }
        return this.biomeColors;
    }

    @Override
    public @NotNull Minecraft1160Platform.BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new Minecraft1160PlatformImpl.BiomeSoundsImpl(this.nexo);
        }
        return this.biomeSounds;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations() {
        if (this.biomePrecipitations == null) {
            this.biomePrecipitations = new Minecraft100PlatformImpl.BiomePrecipitationsImpl(this.nexo);
        }
        return this.biomePrecipitations;
    }

    @Override
    public @NotNull Minecraft1180Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft1180PlatformImpl.SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull Minecraft1160Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft1160PlatformImpl.RenderLayersImpl(this.nexo);
        }
        return this.renderLayers;
    }

    @Override
    public @NotNull Minecraft190Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft190PlatformImpl.ModelTransformsImpl(this.nexo);
        }
        return this.modelTransforms;
    }

    @Override
    public @NotNull Minecraft100Platform.ModelLights modelLights() {
        if (this.modelLights == null) {
            this.modelLights = new Minecraft100PlatformImpl.ModelLightsImpl(this.nexo);
        }
        return this.modelLights;
    }

    @Override
    public @NotNull Minecraft100Platform.LightLayers lightLayers() {
        if (this.lightLayers == null) {
            this.lightLayers = new Minecraft100PlatformImpl.LightLayersImpl(this.nexo);
        }
        return this.lightLayers;
    }

    @Override
    public @NotNull Minecraft150Platform.Signals signals() {
        if (this.signals == null) {
            this.signals = new Minecraft150PlatformImpl.SignalsImpl(this.nexo);
        }
        return this.signals;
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

    static class SoundsImpl extends Minecraft1203PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCobwebBreak() {
            return get("block.cobweb.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCobwebFall() {
            return get("block.cobweb.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCobwebHit() {
            return get("block.cobweb.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCobwebPlace() {
            return get("block.cobweb.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCobwebStep() {
            return get("block.cobweb.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHeavyCoreBreak() {
            return get("block.heavy_core.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHeavyCoreFall() {
            return get("block.heavy_core.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHeavyCoreHit() {
            return get("block.heavy_core.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHeavyCorePlace() {
            return get("block.heavy_core.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHeavyCoreStep() {
            return get("block.heavy_core.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAboutToSpawnItem() {
            return get("block.trial_spawner.about_to_spawn_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAmbientCharged() {
            return get("block.trial_spawner.ambient_ominous");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerChargeActivate() {
            return get("block.trial_spawner.ominous_activate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnItem() {
            return get("block.trial_spawner.spawn_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnItemBegin() {
            return get("block.trial_spawner.spawn_item_begin");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultActivate() {
            return get("block.vault.activate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultAmbient() {
            return get("block.vault.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultBreak() {
            return get("block.vault.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultCloseShutter() {
            return get("block.vault.close_shutter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultDeactivate() {
            return get("block.vault.deactivate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultEjectItem() {
            return get("block.vault.eject_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultFall() {
            return get("block.vault.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultHit() {
            return get("block.vault.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultInsertItem() {
            return get("block.vault.insert_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultInsertItemFail() {
            return get("block.vault.insert_item_fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultOpenShutter() {
            return get("block.vault.open_shutter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultPlace() {
            return get("block.vault.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVaultStep() {
            return get("block.vault.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockWetSpongeDries() {
            return get("block.wet_sponge.dries");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloAmbient() {
            return get("entity.armadillo.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloBrush() {
            return get("entity.armadillo.brush");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloDeath() {
            return get("entity.armadillo.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloEat() {
            return get("entity.armadillo.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloHurt() {
            return get("entity.armadillo.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloHurtReduced() {
            return get("entity.armadillo.hurt_reduced");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloLand() {
            return get("entity.armadillo.land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloPeek() {
            return get("entity.armadillo.peek");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloRoll() {
            return get("entity.armadillo.roll");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloScuteDrop() {
            return get("entity.armadillo.scute_drop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloStep() {
            return get("entity.armadillo.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloUnrollFinish() {
            return get("entity.armadillo.unroll_finish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityArmadilloUnrollStart() {
            return get("entity.armadillo.unroll_start");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBoggedAmbient() {
            return get("entity.bogged.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBoggedDeath() {
            return get("entity.bogged.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBoggedHurt() {
            return get("entity.bogged.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBoggedShear() {
            return get("entity.bogged.shear");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBoggedStep() {
            return get("entity.bogged.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeCharge() {
            return get("entity.breeze.charge");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeDeflect() {
            return get("entity.breeze.deflect");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeWhirl() {
            return get("entity.breeze.whirl");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBreezeWindBurst() {
            return get("entity.breeze.wind_burst");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityDonkeyJump() {
            return get("entity.donkey.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMuleJump() {
            return get("entity.mule.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityParrotImitateBogged() {
            return get("entity.parrot.imitate.bogged");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWindChargeThrow() {
            return get("entity.wind_charge.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWindChargeWindBurst() {
            return get("entity.wind_charge.wind_burst");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eventMobEffectBadOmen() {
            return get("event.mob_effect.bad_omen");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eventMobEffectRaidOmen() {
            return get("event.mob_effect.raid_omen");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eventMobEffectTrialOmen() {
            return get("event.mob_effect.trial_omen");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorEquipWolf() {
            return get("item.armor.equip_wolf");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemArmorUnequipWolf() {
            return get("item.armor.unequip_wolf");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemMaceSmashAir() {
            return get("item.mace.smash_air");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemMaceSmashGround() {
            return get("item.mace.smash_ground");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemMaceSmashGroundHeavy() {
            return get("item.mace.smash_ground_heavy");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemOminousBottleDispose() {
            return get("item.ominous_bottle.dispose");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemWolfArmorBreak() {
            return get("item.wolf_armor.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemWolfArmorCrack() {
            return get("item.wolf_armor.crack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemWolfArmorDamage() {
            return get("item.wolf_armor.damage");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemWolfArmorRepair() {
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

    static class LootsImpl extends Minecraft1203PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHeavyCore() {
            return get("blocks/heavy_core");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksVault() {
            return get("blocks/vault");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardCommon() {
            return get("chests/trial_chambers/reward_common");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminous() {
            return get("chests/trial_chambers/reward_ominous");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousCommon() {
            return get("chests/trial_chambers/reward_ominous_common");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousRare() {
            return get("chests/trial_chambers/reward_ominous_rare");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousUnique() {
            return get("chests/trial_chambers/reward_ominous_unique");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardRare() {
            return get("chests/trial_chambers/reward_rare");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardUnique() {
            return get("chests/trial_chambers/reward_unique");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesArmadillo() {
            return get("entities/armadillo");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesBogged() {
            return get("entities/bogged");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> equipmentTrialChamber() {
            return get("equipment/trial_chamber");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> equipmentTrialChamberMelee() {
            return get("equipment/trial_chamber_melee");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> equipmentTrialChamberRanged() {
            return get("equipment/trial_chamber_ranged");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gameplayPandaSneeze() {
            return get("gameplay/panda_sneeze");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shearingBogged() {
            return get("shearing/bogged");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spawnersOminousTrialChamberConsumables() {
            return get("spawners/ominous/trial_chamber/consumables");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spawnersOminousTrialChamberKey() {
            return get("spawners/ominous/trial_chamber/key");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spawnersTrialChamberItemsToDropWhenOminous() {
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

    static class PropertiesImpl extends Minecraft1203PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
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

    static class ImagesImpl extends Minecraft1203PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockHeavyCore() {
            return get("textures/block/heavy_core.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerSideActiveOminous() {
            return get("textures/block/trial_spawner_side_active_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerSideInactiveOminous() {
            return get("textures/block/trial_spawner_side_inactive_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerTopActiveOminous() {
            return get("textures/block/trial_spawner_top_active_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerTopEjectingRewardOminous() {
            return get("textures/block/trial_spawner_top_ejecting_reward_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockTrialSpawnerTopInactiveOminous() {
            return get("textures/block/trial_spawner_top_inactive_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultBottom() {
            return get("textures/block/vault_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultBottomOminous() {
            return get("textures/block/vault_bottom_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultFrontEjecting() {
            return get("textures/block/vault_front_ejecting.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultFrontEjectingOminous() {
            return get("textures/block/vault_front_ejecting_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultFrontOff() {
            return get("textures/block/vault_front_off.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultFrontOffOminous() {
            return get("textures/block/vault_front_off_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultFrontOn() {
            return get("textures/block/vault_front_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultFrontOnOminous() {
            return get("textures/block/vault_front_on_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultSideOff() {
            return get("textures/block/vault_side_off.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultSideOffOminous() {
            return get("textures/block/vault_side_off_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultSideOn() {
            return get("textures/block/vault_side_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultSideOnOminous() {
            return get("textures/block/vault_side_on_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultTop() {
            return get("textures/block/vault_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultTopEjecting() {
            return get("textures/block/vault_top_ejecting.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultTopEjectingOminous() {
            return get("textures/block/vault_top_ejecting_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> blockVaultTopOminous() {
            return get("textures/block/vault_top_ominous.png");
        }

        @Override
        public @Nullable Resource<Image> entityArmadillo() {
            return get("textures/entity/armadillo.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerFlow() {
            return get("textures/entity/banner/flow.png");
        }

        @Override
        public @Nullable Resource<Image> entityBannerGuster() {
            return get("textures/entity/banner/guster.png");
        }

        @Override
        public @Nullable Resource<Image> entityBreezeBreezeEyes() {
            return get("textures/entity/breeze/breeze_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotFlowPotteryPattern() {
            return get("textures/entity/decorated_pot/flow_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotGusterPotteryPattern() {
            return get("textures/entity/decorated_pot/guster_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityDecoratedPotScrapePotteryPattern() {
            return get("textures/entity/decorated_pot/scrape_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldFlow() {
            return get("textures/entity/shield/flow.png");
        }

        @Override
        public @Nullable Resource<Image> entityShieldGuster() {
            return get("textures/entity/shield/guster.png");
        }

        @Override
        public @Nullable Resource<Image> entitySkeletonBogged() {
            return get("textures/entity/skeleton/bogged.png");
        }

        @Override
        public @Nullable Resource<Image> entitySkeletonBoggedOverlay() {
            return get("textures/entity/skeleton/bogged_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfArmor() {
            return get("textures/entity/wolf/wolf_armor.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfArmorCrackinessHigh() {
            return get("textures/entity/wolf/wolf_armor_crackiness_high.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfArmorCrackinessLow() {
            return get("textures/entity/wolf/wolf_armor_crackiness_low.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfArmorCrackinessMedium() {
            return get("textures/entity/wolf/wolf_armor_crackiness_medium.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfArmorOverlay() {
            return get("textures/entity/wolf/wolf_armor_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfAshen() {
            return get("textures/entity/wolf/wolf_ashen.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfAshenAngry() {
            return get("textures/entity/wolf/wolf_ashen_angry.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfAshenTame() {
            return get("textures/entity/wolf/wolf_ashen_tame.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfBlack() {
            return get("textures/entity/wolf/wolf_black.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfBlackAngry() {
            return get("textures/entity/wolf/wolf_black_angry.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfBlackTame() {
            return get("textures/entity/wolf/wolf_black_tame.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfChestnut() {
            return get("textures/entity/wolf/wolf_chestnut.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfChestnutAngry() {
            return get("textures/entity/wolf/wolf_chestnut_angry.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfChestnutTame() {
            return get("textures/entity/wolf/wolf_chestnut_tame.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfRusty() {
            return get("textures/entity/wolf/wolf_rusty.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfRustyAngry() {
            return get("textures/entity/wolf/wolf_rusty_angry.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfRustyTame() {
            return get("textures/entity/wolf/wolf_rusty_tame.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSnowy() {
            return get("textures/entity/wolf/wolf_snowy.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSnowyAngry() {
            return get("textures/entity/wolf/wolf_snowy_angry.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSnowyTame() {
            return get("textures/entity/wolf/wolf_snowy_tame.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSpotted() {
            return get("textures/entity/wolf/wolf_spotted.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSpottedAngry() {
            return get("textures/entity/wolf/wolf_spotted_angry.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSpottedTame() {
            return get("textures/entity/wolf/wolf_spotted_tame.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfStriped() {
            return get("textures/entity/wolf/wolf_striped.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfStripedAngry() {
            return get("textures/entity/wolf/wolf_striped_angry.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfStripedTame() {
            return get("textures/entity/wolf/wolf_striped_tame.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfWoods() {
            return get("textures/entity/wolf/wolf_woods.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfWoodsAngry() {
            return get("textures/entity/wolf/wolf_woods_angry.png");
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfWoodsTame() {
            return get("textures/entity/wolf/wolf_woods_tame.png");
        }

        @Override
        public @Nullable Resource<Image> guiInworldFooterSeparator() {
            return get("textures/gui/inworld_footer_separator.png");
        }

        @Override
        public @Nullable Resource<Image> guiInworldHeaderSeparator() {
            return get("textures/gui/inworld_header_separator.png");
        }

        @Override
        public @Nullable Resource<Image> guiInworldMenuBackground() {
            return get("textures/gui/inworld_menu_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiInworldMenuListBackground() {
            return get("textures/gui/inworld_menu_list_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiMenuBackground() {
            return get("textures/gui/menu_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiMenuListBackground() {
            return get("textures/gui/menu_list_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetScrollerBackground() {
            return get("textures/gui/sprites/widget/scroller_background.png");
        }

        @Override
        public @Nullable Resource<Image> guiTabHeaderBackground() {
            return get("textures/gui/tab_header_background.png");
        }

        @Override
        public @Nullable Resource<Image> itemArmadilloScute() {
            return get("textures/item/armadillo_scute.png");
        }

        @Override
        public @Nullable Resource<Image> itemBoltArmorTrimSmithingTemplate() {
            return get("textures/item/bolt_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemBreezeRod() {
            return get("textures/item/breeze_rod.png");
        }

        @Override
        public @Nullable Resource<Image> itemFlowArmorTrimSmithingTemplate() {
            return get("textures/item/flow_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> itemFlowBannerPattern() {
            return get("textures/item/flow_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> itemFlowPotterySherd() {
            return get("textures/item/flow_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemGusterBannerPattern() {
            return get("textures/item/guster_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> itemGusterPotterySherd() {
            return get("textures/item/guster_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemMace() {
            return get("textures/item/mace.png");
        }

        @Override
        public @Nullable Resource<Image> itemOminousBottle() {
            return get("textures/item/ominous_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> itemOminousTrialKey() {
            return get("textures/item/ominous_trial_key.png");
        }

        @Override
        public @Nullable Resource<Image> itemScrapePotterySherd() {
            return get("textures/item/scrape_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> itemTurtleScute() {
            return get("textures/item/turtle_scute.png");
        }

        @Override
        public @Nullable Resource<Image> itemWindCharge() {
            return get("textures/item/wind_charge.png");
        }

        @Override
        public @Nullable Resource<Image> itemWolfArmor() {
            return get("textures/item/wolf_armor.png");
        }

        @Override
        public @Nullable Resource<Image> itemWolfArmorOverlay() {
            return get("textures/item/wolf_armor_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsBlackBanner() {
            return get("textures/map/decorations/black_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsBlueBanner() {
            return get("textures/map/decorations/blue_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsBlueMarker() {
            return get("textures/map/decorations/blue_marker.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsBrownBanner() {
            return get("textures/map/decorations/brown_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsCyanBanner() {
            return get("textures/map/decorations/cyan_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsDesertVillage() {
            return get("textures/map/decorations/desert_village.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsFrame() {
            return get("textures/map/decorations/frame.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsGrayBanner() {
            return get("textures/map/decorations/gray_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsGreenBanner() {
            return get("textures/map/decorations/green_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsJungleTemple() {
            return get("textures/map/decorations/jungle_temple.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsLightBlueBanner() {
            return get("textures/map/decorations/light_blue_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsLightGrayBanner() {
            return get("textures/map/decorations/light_gray_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsLimeBanner() {
            return get("textures/map/decorations/lime_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsMagentaBanner() {
            return get("textures/map/decorations/magenta_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsOceanMonument() {
            return get("textures/map/decorations/ocean_monument.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsOrangeBanner() {
            return get("textures/map/decorations/orange_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsPinkBanner() {
            return get("textures/map/decorations/pink_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsPlainsVillage() {
            return get("textures/map/decorations/plains_village.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsPlayer() {
            return get("textures/map/decorations/player.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsPlayerOffLimits() {
            return get("textures/map/decorations/player_off_limits.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsPlayerOffMap() {
            return get("textures/map/decorations/player_off_map.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsPurpleBanner() {
            return get("textures/map/decorations/purple_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsRedBanner() {
            return get("textures/map/decorations/red_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsRedMarker() {
            return get("textures/map/decorations/red_marker.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsRedX() {
            return get("textures/map/decorations/red_x.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsSavannaVillage() {
            return get("textures/map/decorations/savanna_village.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsSnowyVillage() {
            return get("textures/map/decorations/snowy_village.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsSwampHut() {
            return get("textures/map/decorations/swamp_hut.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsTaigaVillage() {
            return get("textures/map/decorations/taiga_village.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsTargetPoint() {
            return get("textures/map/decorations/target_point.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsTargetX() {
            return get("textures/map/decorations/target_x.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsTrialChambers() {
            return get("textures/map/decorations/trial_chambers.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsWhiteBanner() {
            return get("textures/map/decorations/white_banner.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsWoodlandMansion() {
            return get("textures/map/decorations/woodland_mansion.png");
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsYellowBanner() {
            return get("textures/map/decorations/yellow_banner.png");
        }

        @Override
        public @Nullable Resource<Image> miscCreditsVignette() {
            return get("textures/misc/credits_vignette.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectBadOmen121() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mobEffectInfested() {
            return get("textures/mob_effect/infested.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectOozing() {
            return get("textures/mob_effect/oozing.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectRaidOmen() {
            return get("textures/mob_effect/raid_omen.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectTrialOmen() {
            return get("textures/mob_effect/trial_omen.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectWeaving() {
            return get("textures/mob_effect/weaving.png");
        }

        @Override
        public @Nullable Resource<Image> mobEffectWindCharged() {
            return get("textures/mob_effect/wind_charged.png");
        }

        @Override
        public @Nullable Resource<Image> particleInfested() {
            return get("textures/particle/infested.png");
        }

        @Override
        public @Nullable Resource<Image> particleOminousSpawning() {
            return get("textures/particle/ominous_spawning.png");
        }

        @Override
        public @Nullable Resource<Image> particleRaidOmen() {
            return get("textures/particle/raid_omen.png");
        }

        @Override
        public @Nullable Resource<Image> particleSmallGust0() {
            return get("textures/particle/small_gust_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleSmallGust1() {
            return get("textures/particle/small_gust_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleSmallGust2() {
            return get("textures/particle/small_gust_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleSmallGust3() {
            return get("textures/particle/small_gust_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleSmallGust4() {
            return get("textures/particle/small_gust_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleSmallGust5() {
            return get("textures/particle/small_gust_5.png");
        }

        @Override
        public @Nullable Resource<Image> particleSmallGust6() {
            return get("textures/particle/small_gust_6.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialOmen() {
            return get("textures/particle/trial_omen.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialSpawnerDetectionOminous0() {
            return get("textures/particle/trial_spawner_detection_ominous_0.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialSpawnerDetectionOminous1() {
            return get("textures/particle/trial_spawner_detection_ominous_1.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialSpawnerDetectionOminous2() {
            return get("textures/particle/trial_spawner_detection_ominous_2.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialSpawnerDetectionOminous3() {
            return get("textures/particle/trial_spawner_detection_ominous_3.png");
        }

        @Override
        public @Nullable Resource<Image> particleTrialSpawnerDetectionOminous4() {
            return get("textures/particle/trial_spawner_detection_ominous_4.png");
        }

        @Override
        public @Nullable Resource<Image> particleVaultConnection() {
            return get("textures/particle/vault_connection.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorBolt() {
            return get("textures/trims/models/armor/bolt.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorBoltLeggings() {
            return get("textures/trims/models/armor/bolt_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorFlow() {
            return get("textures/trims/models/armor/flow.png");
        }

        @Override
        public @Nullable Resource<Image> trimsModelsArmorFlowLeggings() {
            return get("textures/trims/models/armor/flow_leggings.png");
        }

    }

    static class ModelsImpl extends Minecraft1203PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockHeavyCore() {
            return get("models/block/heavy_core.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateVault() {
            return get("models/block/template_vault.json");
        }

        @Override
        public @Nullable Resource<Model> blockTrialSpawnerActiveOminous() {
            return get("models/block/trial_spawner_active_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> blockTrialSpawnerEjectingRewardOminous() {
            return get("models/block/trial_spawner_ejecting_reward_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> blockTrialSpawnerInactiveOminous() {
            return get("models/block/trial_spawner_inactive_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> blockVault() {
            return get("models/block/vault.json");
        }

        @Override
        public @Nullable Resource<Model> blockVaultActive() {
            return get("models/block/vault_active.json");
        }

        @Override
        public @Nullable Resource<Model> blockVaultActiveOminous() {
            return get("models/block/vault_active_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> blockVaultEjectingReward() {
            return get("models/block/vault_ejecting_reward.json");
        }

        @Override
        public @Nullable Resource<Model> blockVaultEjectingRewardOminous() {
            return get("models/block/vault_ejecting_reward_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> blockVaultOminous() {
            return get("models/block/vault_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> blockVaultUnlocking() {
            return get("models/block/vault_unlocking.json");
        }

        @Override
        public @Nullable Resource<Model> blockVaultUnlockingOminous() {
            return get("models/block/vault_unlocking_ominous.json");
        }

        @Override
        public @Nullable Resource<Model> itemArmadilloScute() {
            return get("models/item/armadillo_scute.json");
        }

        @Override
        public @Nullable Resource<Model> itemArmadilloSpawnEgg() {
            return get("models/item/armadillo_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemBoggedSpawnEgg() {
            return get("models/item/bogged_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemBoltArmorTrimSmithingTemplate() {
            return get("models/item/bolt_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemBreezeRod() {
            return get("models/item/breeze_rod.json");
        }

        @Override
        public @Nullable Resource<Model> itemFlowArmorTrimSmithingTemplate() {
            return get("models/item/flow_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> itemFlowBannerPattern() {
            return get("models/item/flow_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> itemFlowPotterySherd() {
            return get("models/item/flow_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemGusterBannerPattern() {
            return get("models/item/guster_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> itemGusterPotterySherd() {
            return get("models/item/guster_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemHandheldMace() {
            return get("models/item/handheld_mace.json");
        }

        @Override
        public @Nullable Resource<Model> itemHeavyCore() {
            return get("models/item/heavy_core.json");
        }

        @Override
        public @Nullable Resource<Model> itemMace() {
            return get("models/item/mace.json");
        }

        @Override
        public @Nullable Resource<Model> itemOminousBottle() {
            return get("models/item/ominous_bottle.json");
        }

        @Override
        public @Nullable Resource<Model> itemOminousTrialKey() {
            return get("models/item/ominous_trial_key.json");
        }

        @Override
        public @Nullable Resource<Model> itemScrapePotterySherd() {
            return get("models/item/scrape_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> itemTurtleScute() {
            return get("models/item/turtle_scute.json");
        }

        @Override
        public @Nullable Resource<Model> itemVault() {
            return get("models/item/vault.json");
        }

        @Override
        public @Nullable Resource<Model> itemWindCharge() {
            return get("models/item/wind_charge.json");
        }

        @Override
        public @Nullable Resource<Model> itemWolfArmor() {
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
