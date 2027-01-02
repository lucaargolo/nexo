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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1194Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1202Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1203Platform;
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

public final class Minecraft1203PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1203Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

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
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1202Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft1180Platform.Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1203PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.20.3";
    }

    @Override
    public int dataVersion() {
        return 3698;
    }

    @Override
    public int assetVersion() {
        return 22;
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
    public @NotNull Minecraft100Platform.Data data() {
        if (this.data == null) {
            this.data = new Minecraft100PlatformImpl.DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Minecraft1202Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1202PlatformImpl.AttributesImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(1058, Minecraft1203PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1312, Minecraft1203PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(126, Minecraft1203PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1539, Minecraft1203PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(98, Minecraft1203PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1159, Minecraft1203PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(232, Minecraft1202PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(33, Minecraft1200PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(82, Minecraft1203PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1733, Minecraft1203PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyBlocksMap(map);
        removeAll(map, "grass");
        putSame(map,
                "chiseled_copper", "chiseled_tuff", "chiseled_tuff_bricks", "copper_bulb", "copper_door", "copper_grate", "copper_trapdoor", "crafter",
                "exposed_chiseled_copper", "exposed_copper_bulb", "exposed_copper_door", "exposed_copper_grate", "exposed_copper_trapdoor", "oxidized_chiseled_copper", "oxidized_copper_bulb", "oxidized_copper_door",
                "oxidized_copper_grate", "oxidized_copper_trapdoor", "polished_tuff", "polished_tuff_slab", "polished_tuff_stairs", "polished_tuff_wall", "short_grass", "trial_spawner",
                "tuff_brick_slab", "tuff_brick_stairs", "tuff_brick_wall", "tuff_bricks", "tuff_slab", "tuff_stairs", "tuff_wall", "waxed_chiseled_copper",
                "waxed_copper_bulb", "waxed_copper_door", "waxed_copper_grate", "waxed_copper_trapdoor", "waxed_exposed_chiseled_copper", "waxed_exposed_copper_bulb", "waxed_exposed_copper_door", "waxed_exposed_copper_grate",
                "waxed_exposed_copper_trapdoor", "waxed_oxidized_chiseled_copper", "waxed_oxidized_copper_bulb", "waxed_oxidized_copper_door", "waxed_oxidized_copper_grate", "waxed_oxidized_copper_trapdoor", "waxed_weathered_chiseled_copper", "waxed_weathered_copper_bulb",
                "waxed_weathered_copper_door", "waxed_weathered_copper_grate", "waxed_weathered_copper_trapdoor", "weathered_chiseled_copper", "weathered_copper_bulb", "weathered_copper_door", "weathered_copper_grate", "weathered_copper_trapdoor"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyItemsMap(map);
        removeAll(map, "grass");
        putSame(map,
                "breeze_spawn_egg", "chiseled_copper", "chiseled_tuff", "chiseled_tuff_bricks", "copper_bulb", "copper_door", "copper_grate", "copper_trapdoor",
                "crafter", "exposed_chiseled_copper", "exposed_copper_bulb", "exposed_copper_door", "exposed_copper_grate", "exposed_copper_trapdoor", "oxidized_chiseled_copper", "oxidized_copper_bulb",
                "oxidized_copper_door", "oxidized_copper_grate", "oxidized_copper_trapdoor", "polished_tuff", "polished_tuff_slab", "polished_tuff_stairs", "polished_tuff_wall", "short_grass",
                "trial_key", "trial_spawner", "tuff_brick_slab", "tuff_brick_stairs", "tuff_brick_wall", "tuff_bricks", "tuff_slab", "tuff_stairs",
                "tuff_wall", "waxed_chiseled_copper", "waxed_copper_bulb", "waxed_copper_door", "waxed_copper_grate", "waxed_copper_trapdoor", "waxed_exposed_chiseled_copper", "waxed_exposed_copper_bulb",
                "waxed_exposed_copper_door", "waxed_exposed_copper_grate", "waxed_exposed_copper_trapdoor", "waxed_oxidized_chiseled_copper", "waxed_oxidized_copper_bulb", "waxed_oxidized_copper_door", "waxed_oxidized_copper_grate", "waxed_oxidized_copper_trapdoor",
                "waxed_weathered_chiseled_copper", "waxed_weathered_copper_bulb", "waxed_weathered_copper_door", "waxed_weathered_copper_grate", "waxed_weathered_copper_trapdoor", "weathered_chiseled_copper", "weathered_copper_bulb", "weathered_copper_door",
                "weathered_copper_grate", "weathered_copper_trapdoor"
        );
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyEntitiesMap(map);
        putSame(map, "breeze", "wind_charge");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1202PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.copper_bulb.break", "block.copper_bulb.fall", "block.copper_bulb.hit", "block.copper_bulb.place", "block.copper_bulb.step", "block.copper_bulb.turn_off", "block.copper_bulb.turn_on", "block.copper_door.close",
                "block.copper_door.open", "block.copper_grate.break", "block.copper_grate.fall", "block.copper_grate.hit", "block.copper_grate.place", "block.copper_grate.step", "block.copper_trapdoor.close", "block.copper_trapdoor.open",
                "block.crafter.craft", "block.crafter.fail", "block.decorated_pot.insert", "block.decorated_pot.insert_fail", "block.hanging_sign.waxed_interact_fail", "block.polished_tuff.break", "block.polished_tuff.fall", "block.polished_tuff.hit",
                "block.polished_tuff.place", "block.polished_tuff.step", "block.trial_spawner.ambient", "block.trial_spawner.break", "block.trial_spawner.close_shutter", "block.trial_spawner.detect_player", "block.trial_spawner.eject_item", "block.trial_spawner.fall",
                "block.trial_spawner.hit", "block.trial_spawner.open_shutter", "block.trial_spawner.place", "block.trial_spawner.spawn_mob", "block.trial_spawner.step", "block.tuff_bricks.break", "block.tuff_bricks.fall", "block.tuff_bricks.hit",
                "block.tuff_bricks.place", "block.tuff_bricks.step", "entity.breeze.death", "entity.breeze.hurt", "entity.breeze.idle_air", "entity.breeze.idle_ground", "entity.breeze.inhale", "entity.breeze.jump",
                "entity.breeze.land", "entity.breeze.shoot", "entity.breeze.slide", "entity.parrot.imitate.breeze", "entity.player.teleport"
        );
        map.put("entity.generic.wind_burst", "entity.breeze.wind_burst");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyParticlesMap(map);
        putSame(map, "dust_plume", "gust", "trial_spawner_detection", "white_smoke");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyLootsMap(map);
        removeAll(map, "blocks/grass");
        putSame(map,
                "blocks/chiseled_copper", "blocks/chiseled_tuff", "blocks/chiseled_tuff_bricks", "blocks/copper_bulb", "blocks/copper_door", "blocks/copper_grate", "blocks/copper_trapdoor", "blocks/crafter",
                "blocks/exposed_chiseled_copper", "blocks/exposed_copper_bulb", "blocks/exposed_copper_door", "blocks/exposed_copper_grate", "blocks/exposed_copper_trapdoor", "blocks/oxidized_chiseled_copper", "blocks/oxidized_copper_bulb", "blocks/oxidized_copper_door",
                "blocks/oxidized_copper_grate", "blocks/oxidized_copper_trapdoor", "blocks/polished_tuff", "blocks/polished_tuff_slab", "blocks/polished_tuff_stairs", "blocks/polished_tuff_wall", "blocks/short_grass", "blocks/trial_spawner",
                "blocks/tuff_brick_slab", "blocks/tuff_brick_stairs", "blocks/tuff_brick_wall", "blocks/tuff_bricks", "blocks/tuff_slab", "blocks/tuff_stairs", "blocks/tuff_wall", "blocks/waxed_chiseled_copper",
                "blocks/waxed_copper_bulb", "blocks/waxed_copper_door", "blocks/waxed_copper_grate", "blocks/waxed_copper_trapdoor", "blocks/waxed_exposed_chiseled_copper", "blocks/waxed_exposed_copper_bulb", "blocks/waxed_exposed_copper_door", "blocks/waxed_exposed_copper_grate",
                "blocks/waxed_exposed_copper_trapdoor", "blocks/waxed_oxidized_chiseled_copper", "blocks/waxed_oxidized_copper_bulb", "blocks/waxed_oxidized_copper_door", "blocks/waxed_oxidized_copper_grate", "blocks/waxed_oxidized_copper_trapdoor", "blocks/waxed_weathered_chiseled_copper", "blocks/waxed_weathered_copper_bulb",
                "blocks/waxed_weathered_copper_door", "blocks/waxed_weathered_copper_grate", "blocks/waxed_weathered_copper_trapdoor", "blocks/weathered_chiseled_copper", "blocks/weathered_copper_bulb", "blocks/weathered_copper_door", "blocks/weathered_copper_grate", "blocks/weathered_copper_trapdoor",
                "chests/trial_chambers/corridor", "chests/trial_chambers/entrance", "chests/trial_chambers/intersection", "chests/trial_chambers/intersection_barrel", "chests/trial_chambers/reward", "chests/trial_chambers/supply", "dispensers/trial_chambers/chamber", "dispensers/trial_chambers/corridor",
                "dispensers/trial_chambers/water", "entities/breeze", "pots/trial_chambers/corridor", "spawners/trial_chamber/consumables", "spawners/trial_chamber/key"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1202PlatformImpl.applyCommandsMap(map);
        putSame(map, "tick");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1202PlatformImpl.applyDataMap(map);
        putSame(map,
                "copper_bulb/lit", "copper_bulb/powered", "copper_door/facing", "copper_door/half", "copper_door/hinge", "copper_door/open", "copper_door/powered", "copper_grate/waterlogged",
                "copper_trapdoor/facing", "copper_trapdoor/half", "copper_trapdoor/open", "copper_trapdoor/powered", "copper_trapdoor/waterlogged", "crafter/crafting", "crafter/orientation", "crafter/triggered",
                "exposed_copper_bulb/lit", "exposed_copper_bulb/powered", "exposed_copper_door/facing", "exposed_copper_door/half", "exposed_copper_door/hinge", "exposed_copper_door/open", "exposed_copper_door/powered", "exposed_copper_grate/waterlogged",
                "exposed_copper_trapdoor/facing", "exposed_copper_trapdoor/half", "exposed_copper_trapdoor/open", "exposed_copper_trapdoor/powered", "exposed_copper_trapdoor/waterlogged", "oxidized_copper_bulb/lit", "oxidized_copper_bulb/powered", "oxidized_copper_door/facing",
                "oxidized_copper_door/half", "oxidized_copper_door/hinge", "oxidized_copper_door/open", "oxidized_copper_door/powered", "oxidized_copper_grate/waterlogged", "oxidized_copper_trapdoor/facing", "oxidized_copper_trapdoor/half", "oxidized_copper_trapdoor/open",
                "oxidized_copper_trapdoor/powered", "oxidized_copper_trapdoor/waterlogged", "polished_tuff_slab/type", "polished_tuff_slab/waterlogged", "polished_tuff_stairs/facing", "polished_tuff_stairs/half", "polished_tuff_stairs/shape", "polished_tuff_stairs/waterlogged",
                "polished_tuff_wall/east", "polished_tuff_wall/north", "polished_tuff_wall/south", "polished_tuff_wall/up", "polished_tuff_wall/waterlogged", "polished_tuff_wall/west", "trial_spawner/trial_spawner_state", "tuff_brick_slab/type",
                "tuff_brick_slab/waterlogged", "tuff_brick_stairs/facing", "tuff_brick_stairs/half", "tuff_brick_stairs/shape", "tuff_brick_stairs/waterlogged", "tuff_brick_wall/east", "tuff_brick_wall/north", "tuff_brick_wall/south",
                "tuff_brick_wall/up", "tuff_brick_wall/waterlogged", "tuff_brick_wall/west", "tuff_slab/type", "tuff_slab/waterlogged", "tuff_stairs/facing", "tuff_stairs/half", "tuff_stairs/shape",
                "tuff_stairs/waterlogged", "tuff_wall/east", "tuff_wall/north", "tuff_wall/south", "tuff_wall/up", "tuff_wall/waterlogged", "tuff_wall/west", "waxed_copper_bulb/lit",
                "waxed_copper_bulb/powered", "waxed_copper_door/facing", "waxed_copper_door/half", "waxed_copper_door/hinge", "waxed_copper_door/open", "waxed_copper_door/powered", "waxed_copper_grate/waterlogged", "waxed_copper_trapdoor/facing",
                "waxed_copper_trapdoor/half", "waxed_copper_trapdoor/open", "waxed_copper_trapdoor/powered", "waxed_copper_trapdoor/waterlogged", "waxed_exposed_copper_bulb/lit", "waxed_exposed_copper_bulb/powered", "waxed_exposed_copper_door/facing", "waxed_exposed_copper_door/half",
                "waxed_exposed_copper_door/hinge", "waxed_exposed_copper_door/open", "waxed_exposed_copper_door/powered", "waxed_exposed_copper_grate/waterlogged"
        );
        putSame(map,
                "waxed_exposed_copper_trapdoor/facing", "waxed_exposed_copper_trapdoor/half", "waxed_exposed_copper_trapdoor/open", "waxed_exposed_copper_trapdoor/powered", "waxed_exposed_copper_trapdoor/waterlogged", "waxed_oxidized_copper_bulb/lit", "waxed_oxidized_copper_bulb/powered", "waxed_oxidized_copper_door/facing",
                "waxed_oxidized_copper_door/half", "waxed_oxidized_copper_door/hinge", "waxed_oxidized_copper_door/open", "waxed_oxidized_copper_door/powered", "waxed_oxidized_copper_grate/waterlogged", "waxed_oxidized_copper_trapdoor/facing", "waxed_oxidized_copper_trapdoor/half", "waxed_oxidized_copper_trapdoor/open",
                "waxed_oxidized_copper_trapdoor/powered", "waxed_oxidized_copper_trapdoor/waterlogged", "waxed_weathered_copper_bulb/lit", "waxed_weathered_copper_bulb/powered", "waxed_weathered_copper_door/facing", "waxed_weathered_copper_door/half", "waxed_weathered_copper_door/hinge", "waxed_weathered_copper_door/open",
                "waxed_weathered_copper_door/powered", "waxed_weathered_copper_grate/waterlogged", "waxed_weathered_copper_trapdoor/facing", "waxed_weathered_copper_trapdoor/half", "waxed_weathered_copper_trapdoor/open", "waxed_weathered_copper_trapdoor/powered", "waxed_weathered_copper_trapdoor/waterlogged", "weathered_copper_bulb/lit",
                "weathered_copper_bulb/powered", "weathered_copper_door/facing", "weathered_copper_door/half", "weathered_copper_door/hinge", "weathered_copper_door/open", "weathered_copper_door/powered", "weathered_copper_grate/waterlogged", "weathered_copper_trapdoor/facing",
                "weathered_copper_trapdoor/half", "weathered_copper_trapdoor/open", "weathered_copper_trapdoor/powered", "weathered_copper_trapdoor/waterlogged"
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
        private @Nullable Minecraft1200Platform.SoundsItem item;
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
        public @NotNull Minecraft1140Platform.SoundsEvent event() {
            if (this.event == null) {
                this.event = new Minecraft1140PlatformImpl.SoundsEventImpl(this.nexo);
            }
            return this.event;
        }

        @Override
        public @NotNull Minecraft1200Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft1200PlatformImpl.SoundsItemImpl(this.nexo);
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
        private @Nullable LootsDispenser dispenser;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft1200Platform.LootsGameplay gameplay;
        private @Nullable LootsPot pot;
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
        public @NotNull LootsDispenser dispenser() {
            if (this.dispenser == null) {
                this.dispenser = new LootsDispenserImpl(this.nexo);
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
        public @NotNull Minecraft1200Platform.LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new Minecraft1200PlatformImpl.LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

        @Override
        public @NotNull LootsPot pot() {
            if (this.pot == null) {
                this.pot = new LootsPotImpl(this.nexo);
            }
            return this.pot;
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
        private @Nullable Minecraft1150Platform.ImagesMap map;
        private @Nullable Minecraft1194Platform.ImagesMisc misc;
        private @Nullable Minecraft1190Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1170Platform.ImagesModels models;
        private @Nullable Minecraft1190Platform.ImagesPainting painting;
        private @Nullable ImagesParticle particle;
        private @Nullable Minecraft1200Platform.ImagesTrims trims;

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
        public @NotNull Minecraft1150Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft1150PlatformImpl.ImagesMapImpl(this.nexo);
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft1194Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft1194PlatformImpl.ImagesMiscImpl(this.nexo);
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
        public @NotNull ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new ImagesParticleImpl(this.nexo);
            }
            return this.particle;
        }

        @Override
        public @NotNull Minecraft1200Platform.ImagesTrims trims() {
            if (this.trims == null) {
                this.trims = new Minecraft1200PlatformImpl.ImagesTrimsImpl(this.nexo);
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

        private @Nullable Minecraft1202Platform.BlockTags block;
        private @Nullable Minecraft1200Platform.ItemTags item;
        private @Nullable Minecraft1130Platform.FluidTags fluid;
        private @Nullable EntityTags entity;
        private @Nullable Minecraft1160Platform.RecipeTags recipe;
        private @Nullable Minecraft1200Platform.BiomeTags biome;
        private @Nullable Minecraft1190Platform.StructureTags structure;

        @Override
        public @NotNull Minecraft1202Platform.BlockTags block() {
            if (this.block == null) {
                this.block = new Minecraft1202PlatformImpl.BlockTagsImpl();
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1200Platform.ItemTags item() {
            if (this.item == null) {
                this.item = new Minecraft1200PlatformImpl.ItemTagsImpl();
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

    static class BlocksImpl extends Minecraft1200PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledCopper() {
            return get("chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledTuff() {
            return get("chiseled_tuff");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledTuffBricks() {
            return get("chiseled_tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperBulb() {
            return get("copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperDoor() {
            return get("copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperGrate() {
            return get("copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperTrapdoor() {
            return get("copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crafter() {
            return get("crafter");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedChiseledCopper() {
            return get("exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperBulb() {
            return get("exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperDoor() {
            return get("exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperGrate() {
            return get("exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperTrapdoor() {
            return get("exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedChiseledCopper() {
            return get("oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperBulb() {
            return get("oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperDoor() {
            return get("oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperGrate() {
            return get("oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperTrapdoor() {
            return get("oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedTuff() {
            return get("polished_tuff");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedTuffSlab() {
            return get("polished_tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedTuffStairs() {
            return get("polished_tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedTuffWall() {
            return get("polished_tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> trialSpawner() {
            return get("trial_spawner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffBrickSlab() {
            return get("tuff_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffBrickStairs() {
            return get("tuff_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffBrickWall() {
            return get("tuff_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffBricks() {
            return get("tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffSlab() {
            return get("tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffStairs() {
            return get("tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuffWall() {
            return get("tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedChiseledCopper() {
            return get("waxed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperBulb() {
            return get("waxed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperDoor() {
            return get("waxed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperGrate() {
            return get("waxed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperTrapdoor() {
            return get("waxed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedChiseledCopper() {
            return get("waxed_exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperBulb() {
            return get("waxed_exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperDoor() {
            return get("waxed_exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperGrate() {
            return get("waxed_exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperTrapdoor() {
            return get("waxed_exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedChiseledCopper() {
            return get("waxed_oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperBulb() {
            return get("waxed_oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperDoor() {
            return get("waxed_oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperGrate() {
            return get("waxed_oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperTrapdoor() {
            return get("waxed_oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredChiseledCopper() {
            return get("waxed_weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperBulb() {
            return get("waxed_weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperDoor() {
            return get("waxed_weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperGrate() {
            return get("waxed_weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperTrapdoor() {
            return get("waxed_weathered_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredChiseledCopper() {
            return get("weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperBulb() {
            return get("weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperDoor() {
            return get("weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperGrate() {
            return get("weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperTrapdoor() {
            return get("weathered_copper_trapdoor");
        }

    }

    static class ItemsImpl extends Minecraft1200PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> breezeSpawnEgg() {
            return get("breeze_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledCopper() {
            return get("chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledTuff() {
            return get("chiseled_tuff");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledTuffBricks() {
            return get("chiseled_tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperBulb() {
            return get("copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperDoor() {
            return get("copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperGrate() {
            return get("copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperTrapdoor() {
            return get("copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crafter() {
            return get("crafter");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedChiseledCopper() {
            return get("exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperBulb() {
            return get("exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperDoor() {
            return get("exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperGrate() {
            return get("exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperTrapdoor() {
            return get("exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedChiseledCopper() {
            return get("oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperBulb() {
            return get("oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperDoor() {
            return get("oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperGrate() {
            return get("oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperTrapdoor() {
            return get("oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedTuff() {
            return get("polished_tuff");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedTuffSlab() {
            return get("polished_tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedTuffStairs() {
            return get("polished_tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedTuffWall() {
            return get("polished_tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> trialKey() {
            return get("trial_key");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> trialSpawner() {
            return get("trial_spawner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffBrickSlab() {
            return get("tuff_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffBrickStairs() {
            return get("tuff_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffBrickWall() {
            return get("tuff_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffBricks() {
            return get("tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffSlab() {
            return get("tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffStairs() {
            return get("tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuffWall() {
            return get("tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedChiseledCopper() {
            return get("waxed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperBulb() {
            return get("waxed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperDoor() {
            return get("waxed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperGrate() {
            return get("waxed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperTrapdoor() {
            return get("waxed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedChiseledCopper() {
            return get("waxed_exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperBulb() {
            return get("waxed_exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperDoor() {
            return get("waxed_exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperGrate() {
            return get("waxed_exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperTrapdoor() {
            return get("waxed_exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedChiseledCopper() {
            return get("waxed_oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperBulb() {
            return get("waxed_oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperDoor() {
            return get("waxed_oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperGrate() {
            return get("waxed_oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperTrapdoor() {
            return get("waxed_oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredChiseledCopper() {
            return get("waxed_weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperBulb() {
            return get("waxed_weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperDoor() {
            return get("waxed_weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperGrate() {
            return get("waxed_weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperTrapdoor() {
            return get("waxed_weathered_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredChiseledCopper() {
            return get("weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperBulb() {
            return get("weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperDoor() {
            return get("weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperGrate() {
            return get("weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperTrapdoor() {
            return get("weathered_copper_trapdoor");
        }

    }

    static class EntitiesImpl extends Minecraft1194PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> breeze() {
            return get("breeze");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> windCharge() {
            return get("wind_charge");
        }

    }

    static class SoundsBlockImpl extends Minecraft1202PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperBulbBreak() {
            return get("block.copper_bulb.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperBulbFall() {
            return get("block.copper_bulb.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperBulbHit() {
            return get("block.copper_bulb.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperBulbPlace() {
            return get("block.copper_bulb.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperBulbStep() {
            return get("block.copper_bulb.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperBulbTurnOff() {
            return get("block.copper_bulb.turn_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperBulbTurnOn() {
            return get("block.copper_bulb.turn_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperDoorClose() {
            return get("block.copper_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperDoorOpen() {
            return get("block.copper_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGrateBreak() {
            return get("block.copper_grate.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGrateFall() {
            return get("block.copper_grate.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGrateHit() {
            return get("block.copper_grate.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGratePlace() {
            return get("block.copper_grate.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGrateStep() {
            return get("block.copper_grate.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperTrapdoorClose() {
            return get("block.copper_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperTrapdoorOpen() {
            return get("block.copper_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crafterCraft() {
            return get("block.crafter.craft");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crafterFail() {
            return get("block.crafter.fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> decoratedPotInsert() {
            return get("block.decorated_pot.insert");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> decoratedPotInsertFail() {
            return get("block.decorated_pot.insert_fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingSignWaxedInteractFail() {
            return get("block.hanging_sign.waxed_interact_fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polishedTuffBreak() {
            return get("block.polished_tuff.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polishedTuffFall() {
            return get("block.polished_tuff.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polishedTuffHit() {
            return get("block.polished_tuff.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polishedTuffPlace() {
            return get("block.polished_tuff.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polishedTuffStep() {
            return get("block.polished_tuff.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerAmbient() {
            return get("block.trial_spawner.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerBreak() {
            return get("block.trial_spawner.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerCloseShutter() {
            return get("block.trial_spawner.close_shutter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerDetectPlayer() {
            return get("block.trial_spawner.detect_player");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerEjectItem() {
            return get("block.trial_spawner.eject_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerFall() {
            return get("block.trial_spawner.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerHit() {
            return get("block.trial_spawner.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerOpenShutter() {
            return get("block.trial_spawner.open_shutter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerPlace() {
            return get("block.trial_spawner.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerSpawnMob() {
            return get("block.trial_spawner.spawn_mob");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> trialSpawnerStep() {
            return get("block.trial_spawner.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tuffBricksBreak() {
            return get("block.tuff_bricks.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tuffBricksFall() {
            return get("block.tuff_bricks.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tuffBricksHit() {
            return get("block.tuff_bricks.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tuffBricksPlace() {
            return get("block.tuff_bricks.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tuffBricksStep() {
            return get("block.tuff_bricks.step");
        }

    }

    static class SoundsEntityImpl extends Minecraft1194PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeDeath() {
            return get("entity.breeze.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeHurt() {
            return get("entity.breeze.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeIdleAir() {
            return get("entity.breeze.idle_air");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeIdleGround() {
            return get("entity.breeze.idle_ground");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeInhale() {
            return get("entity.breeze.inhale");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeJump() {
            return get("entity.breeze.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeLand() {
            return get("entity.breeze.land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeShoot() {
            return get("entity.breeze.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> breezeSlide() {
            return get("entity.breeze.slide");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericWindBurst() {
            return get("entity.breeze.wind_burst");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateBreeze() {
            return get("entity.parrot.imitate.breeze");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerTeleport() {
            return get("entity.player.teleport");
        }

    }

    static class ParticlesImpl extends Minecraft1200PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> dustPlume() {
            return get("dust_plume");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> gust() {
            return get("gust");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> gustDust() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "gust_dust"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> gustEmitter() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "gust_emitter"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> trialSpawnerDetection() {
            return get("trial_spawner_detection");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> whiteSmoke() {
            return get("white_smoke");
        }

    }

    static class LootsBlockImpl extends Minecraft1200PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledCopper() {
            return get("blocks/chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledTuff() {
            return get("blocks/chiseled_tuff");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledTuffBricks() {
            return get("blocks/chiseled_tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperBulb() {
            return get("blocks/copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperDoor() {
            return get("blocks/copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperGrate() {
            return get("blocks/copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperTrapdoor() {
            return get("blocks/copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crafter() {
            return get("blocks/crafter");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedChiseledCopper() {
            return get("blocks/exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCopperBulb() {
            return get("blocks/exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCopperDoor() {
            return get("blocks/exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCopperGrate() {
            return get("blocks/exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCopperTrapdoor() {
            return get("blocks/exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedChiseledCopper() {
            return get("blocks/oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCopperBulb() {
            return get("blocks/oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCopperDoor() {
            return get("blocks/oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCopperGrate() {
            return get("blocks/oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCopperTrapdoor() {
            return get("blocks/oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedTuff() {
            return get("blocks/polished_tuff");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedTuffSlab() {
            return get("blocks/polished_tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedTuffStairs() {
            return get("blocks/polished_tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedTuffWall() {
            return get("blocks/polished_tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialSpawner() {
            return get("blocks/trial_spawner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tuffBrickSlab() {
            return get("blocks/tuff_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tuffBrickStairs() {
            return get("blocks/tuff_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tuffBrickWall() {
            return get("blocks/tuff_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tuffBricks() {
            return get("blocks/tuff_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tuffSlab() {
            return get("blocks/tuff_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tuffStairs() {
            return get("blocks/tuff_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tuffWall() {
            return get("blocks/tuff_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedChiseledCopper() {
            return get("blocks/waxed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCopperBulb() {
            return get("blocks/waxed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCopperDoor() {
            return get("blocks/waxed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCopperGrate() {
            return get("blocks/waxed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCopperTrapdoor() {
            return get("blocks/waxed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedChiseledCopper() {
            return get("blocks/waxed_exposed_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCopperBulb() {
            return get("blocks/waxed_exposed_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCopperDoor() {
            return get("blocks/waxed_exposed_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCopperGrate() {
            return get("blocks/waxed_exposed_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCopperTrapdoor() {
            return get("blocks/waxed_exposed_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedChiseledCopper() {
            return get("blocks/waxed_oxidized_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCopperBulb() {
            return get("blocks/waxed_oxidized_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCopperDoor() {
            return get("blocks/waxed_oxidized_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCopperGrate() {
            return get("blocks/waxed_oxidized_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCopperTrapdoor() {
            return get("blocks/waxed_oxidized_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredChiseledCopper() {
            return get("blocks/waxed_weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCopperBulb() {
            return get("blocks/waxed_weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCopperDoor() {
            return get("blocks/waxed_weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCopperGrate() {
            return get("blocks/waxed_weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCopperTrapdoor() {
            return get("blocks/waxed_weathered_copper_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredChiseledCopper() {
            return get("blocks/weathered_chiseled_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCopperBulb() {
            return get("blocks/weathered_copper_bulb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCopperDoor() {
            return get("blocks/weathered_copper_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCopperGrate() {
            return get("blocks/weathered_copper_grate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCopperTrapdoor() {
            return get("blocks/weathered_copper_trapdoor");
        }

    }

    static class LootsChestImpl extends Minecraft1190PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersCorridor() {
            return get("chests/trial_chambers/corridor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersEntrance() {
            return get("chests/trial_chambers/entrance");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersIntersection() {
            return get("chests/trial_chambers/intersection");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersIntersectionBarrel() {
            return get("chests/trial_chambers/intersection_barrel");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersReward() {
            return get("chests/trial_chambers/reward");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersSupply() {
            return get("chests/trial_chambers/supply");
        }

    }

    static class LootsDispenserImpl implements LootsDispenser {

        protected final @NotNull NexoMinecraft nexo;

        public LootsDispenserImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersChamber() {
            return get("dispensers/trial_chambers/chamber");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersCorridor() {
            return get("dispensers/trial_chambers/corridor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersWater() {
            return get("dispensers/trial_chambers/water");
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsEntityImpl extends Minecraft1194PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> breeze() {
            return get("entities/breeze");
        }

    }

    static class LootsPotImpl implements LootsPot {

        protected final @NotNull NexoMinecraft nexo;

        public LootsPotImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChambersCorridor() {
            return get("pots/trial_chambers/corridor");
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsSpawnerImpl implements LootsSpawner {

        protected final @NotNull NexoMinecraft nexo;

        public LootsSpawnerImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChamberConsumables() {
            return get("spawners/trial_chamber/consumables");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trialChamberKey() {
            return get("spawners/trial_chamber/key");
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class CommandsImpl extends Minecraft1202PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> tick() {
            return get("tick");
        }

    }

    static class PropertiesBlockImpl extends Minecraft1202PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbLit() {
            return getConstrained("copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbPowered() {
            return getConstrained("copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorFacing() {
            return getConstrained("copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHalf() {
            return getConstrained("copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHinge() {
            return getConstrained("copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorOpen() {
            return getConstrained("copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorPowered() {
            return getConstrained("copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperGrateWaterlogged() {
            return getConstrained("copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorFacing() {
            return getConstrained("copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorHalf() {
            return getConstrained("copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorOpen() {
            return getConstrained("copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorPowered() {
            return getConstrained("copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorWaterlogged() {
            return getConstrained("copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crafterCrafting() {
            return getConstrained("crafter/crafting");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crafterOrientation() {
            return getConstrained("crafter/orientation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crafterTriggered() {
            return getConstrained("crafter/triggered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbLit() {
            return getConstrained("exposed_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbPowered() {
            return getConstrained("exposed_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorFacing() {
            return getConstrained("exposed_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHalf() {
            return getConstrained("exposed_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHinge() {
            return getConstrained("exposed_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorOpen() {
            return getConstrained("exposed_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorPowered() {
            return getConstrained("exposed_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGrateWaterlogged() {
            return getConstrained("exposed_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorFacing() {
            return getConstrained("exposed_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorHalf() {
            return getConstrained("exposed_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorOpen() {
            return getConstrained("exposed_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorPowered() {
            return getConstrained("exposed_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorWaterlogged() {
            return getConstrained("exposed_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbLit() {
            return getConstrained("oxidized_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbPowered() {
            return getConstrained("oxidized_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorFacing() {
            return getConstrained("oxidized_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHalf() {
            return getConstrained("oxidized_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHinge() {
            return getConstrained("oxidized_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorOpen() {
            return getConstrained("oxidized_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorPowered() {
            return getConstrained("oxidized_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGrateWaterlogged() {
            return getConstrained("oxidized_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorFacing() {
            return getConstrained("oxidized_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorHalf() {
            return getConstrained("oxidized_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorOpen() {
            return getConstrained("oxidized_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorPowered() {
            return getConstrained("oxidized_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorWaterlogged() {
            return getConstrained("oxidized_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffSlabType() {
            return getConstrained("polished_tuff_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffSlabWaterlogged() {
            return getConstrained("polished_tuff_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsFacing() {
            return getConstrained("polished_tuff_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsHalf() {
            return getConstrained("polished_tuff_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsShape() {
            return getConstrained("polished_tuff_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsWaterlogged() {
            return getConstrained("polished_tuff_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallEast() {
            return getConstrained("polished_tuff_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallNorth() {
            return getConstrained("polished_tuff_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallSouth() {
            return getConstrained("polished_tuff_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallUp() {
            return getConstrained("polished_tuff_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallWaterlogged() {
            return getConstrained("polished_tuff_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallWest() {
            return getConstrained("polished_tuff_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> trialSpawnerTrialSpawnerState() {
            return getConstrained("trial_spawner/trial_spawner_state");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickSlabType() {
            return getConstrained("tuff_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickSlabWaterlogged() {
            return getConstrained("tuff_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsFacing() {
            return getConstrained("tuff_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsHalf() {
            return getConstrained("tuff_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsShape() {
            return getConstrained("tuff_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsWaterlogged() {
            return getConstrained("tuff_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallEast() {
            return getConstrained("tuff_brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallNorth() {
            return getConstrained("tuff_brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallSouth() {
            return getConstrained("tuff_brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallUp() {
            return getConstrained("tuff_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallWaterlogged() {
            return getConstrained("tuff_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallWest() {
            return getConstrained("tuff_brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffSlabType() {
            return getConstrained("tuff_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffSlabWaterlogged() {
            return getConstrained("tuff_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsFacing() {
            return getConstrained("tuff_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsHalf() {
            return getConstrained("tuff_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsShape() {
            return getConstrained("tuff_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsWaterlogged() {
            return getConstrained("tuff_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallEast() {
            return getConstrained("tuff_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallNorth() {
            return getConstrained("tuff_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallSouth() {
            return getConstrained("tuff_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallUp() {
            return getConstrained("tuff_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallWaterlogged() {
            return getConstrained("tuff_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallWest() {
            return getConstrained("tuff_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbLit() {
            return getConstrained("waxed_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbPowered() {
            return getConstrained("waxed_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorFacing() {
            return getConstrained("waxed_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHalf() {
            return getConstrained("waxed_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHinge() {
            return getConstrained("waxed_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorOpen() {
            return getConstrained("waxed_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorPowered() {
            return getConstrained("waxed_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGrateWaterlogged() {
            return getConstrained("waxed_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorFacing() {
            return getConstrained("waxed_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorHalf() {
            return getConstrained("waxed_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorOpen() {
            return getConstrained("waxed_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorPowered() {
            return getConstrained("waxed_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorWaterlogged() {
            return getConstrained("waxed_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbLit() {
            return getConstrained("waxed_exposed_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbPowered() {
            return getConstrained("waxed_exposed_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorFacing() {
            return getConstrained("waxed_exposed_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHalf() {
            return getConstrained("waxed_exposed_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHinge() {
            return getConstrained("waxed_exposed_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorOpen() {
            return getConstrained("waxed_exposed_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorPowered() {
            return getConstrained("waxed_exposed_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGrateWaterlogged() {
            return getConstrained("waxed_exposed_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorFacing() {
            return getConstrained("waxed_exposed_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorHalf() {
            return getConstrained("waxed_exposed_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorOpen() {
            return getConstrained("waxed_exposed_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorPowered() {
            return getConstrained("waxed_exposed_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorWaterlogged() {
            return getConstrained("waxed_exposed_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbLit() {
            return getConstrained("waxed_oxidized_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbPowered() {
            return getConstrained("waxed_oxidized_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorFacing() {
            return getConstrained("waxed_oxidized_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHalf() {
            return getConstrained("waxed_oxidized_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHinge() {
            return getConstrained("waxed_oxidized_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorOpen() {
            return getConstrained("waxed_oxidized_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorPowered() {
            return getConstrained("waxed_oxidized_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGrateWaterlogged() {
            return getConstrained("waxed_oxidized_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorFacing() {
            return getConstrained("waxed_oxidized_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorHalf() {
            return getConstrained("waxed_oxidized_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorOpen() {
            return getConstrained("waxed_oxidized_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorPowered() {
            return getConstrained("waxed_oxidized_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorWaterlogged() {
            return getConstrained("waxed_oxidized_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbLit() {
            return getConstrained("waxed_weathered_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbPowered() {
            return getConstrained("waxed_weathered_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorFacing() {
            return getConstrained("waxed_weathered_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHalf() {
            return getConstrained("waxed_weathered_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHinge() {
            return getConstrained("waxed_weathered_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorOpen() {
            return getConstrained("waxed_weathered_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorPowered() {
            return getConstrained("waxed_weathered_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGrateWaterlogged() {
            return getConstrained("waxed_weathered_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorFacing() {
            return getConstrained("waxed_weathered_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorHalf() {
            return getConstrained("waxed_weathered_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorOpen() {
            return getConstrained("waxed_weathered_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorPowered() {
            return getConstrained("waxed_weathered_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorWaterlogged() {
            return getConstrained("waxed_weathered_copper_trapdoor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbLit() {
            return getConstrained("weathered_copper_bulb/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbPowered() {
            return getConstrained("weathered_copper_bulb/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorFacing() {
            return getConstrained("weathered_copper_door/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHalf() {
            return getConstrained("weathered_copper_door/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHinge() {
            return getConstrained("weathered_copper_door/hinge");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorOpen() {
            return getConstrained("weathered_copper_door/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorPowered() {
            return getConstrained("weathered_copper_door/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGrateWaterlogged() {
            return getConstrained("weathered_copper_grate/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorFacing() {
            return getConstrained("weathered_copper_trapdoor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorHalf() {
            return getConstrained("weathered_copper_trapdoor/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorOpen() {
            return getConstrained("weathered_copper_trapdoor/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorPowered() {
            return getConstrained("weathered_copper_trapdoor/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorWaterlogged() {
            return getConstrained("weathered_copper_trapdoor/waterlogged");
        }

    }

    static class ShadersImpl extends Minecraft1200PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> rendertypeBreezeWind() {
            return get("shaders/core/rendertype_breeze_wind");
        }

    }

    static class ImagesBlockImpl extends Minecraft1200PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> chiseledCopper() {
            return get("textures/block/chiseled_copper.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledTuff() {
            return get("textures/block/chiseled_tuff.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledTuffBricks() {
            return get("textures/block/chiseled_tuff_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledTuffBricksTop() {
            return get("textures/block/chiseled_tuff_bricks_top.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledTuffTop() {
            return get("textures/block/chiseled_tuff_top.png");
        }

        @Override
        public @Nullable Resource<Image> copperBulb() {
            return get("textures/block/copper_bulb.png");
        }

        @Override
        public @Nullable Resource<Image> copperBulbLit() {
            return get("textures/block/copper_bulb_lit.png");
        }

        @Override
        public @Nullable Resource<Image> copperBulbLitPowered() {
            return get("textures/block/copper_bulb_lit_powered.png");
        }

        @Override
        public @Nullable Resource<Image> copperBulbPowered() {
            return get("textures/block/copper_bulb_powered.png");
        }

        @Override
        public @Nullable Resource<Image> copperDoorBottom() {
            return get("textures/block/copper_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> copperDoorTop() {
            return get("textures/block/copper_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> copperGrate() {
            return get("textures/block/copper_grate.png");
        }

        @Override
        public @Nullable Resource<Image> copperTrapdoor() {
            return get("textures/block/copper_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> crafterBottom() {
            return get("textures/block/crafter_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> crafterEast() {
            return get("textures/block/crafter_east.png");
        }

        @Override
        public @Nullable Resource<Image> crafterEastCrafting() {
            return get("textures/block/crafter_east_crafting.png");
        }

        @Override
        public @Nullable Resource<Image> crafterEastTriggered() {
            return get("textures/block/crafter_east_triggered.png");
        }

        @Override
        public @Nullable Resource<Image> crafterNorth() {
            return get("textures/block/crafter_north.png");
        }

        @Override
        public @Nullable Resource<Image> crafterNorthCrafting() {
            return get("textures/block/crafter_north_crafting.png");
        }

        @Override
        public @Nullable Resource<Image> crafterSouth() {
            return get("textures/block/crafter_south.png");
        }

        @Override
        public @Nullable Resource<Image> crafterSouthTriggered() {
            return get("textures/block/crafter_south_triggered.png");
        }

        @Override
        public @Nullable Resource<Image> crafterTop() {
            return get("textures/block/crafter_top.png");
        }

        @Override
        public @Nullable Resource<Image> crafterTopCrafting() {
            return get("textures/block/crafter_top_crafting.png");
        }

        @Override
        public @Nullable Resource<Image> crafterTopTriggered() {
            return get("textures/block/crafter_top_triggered.png");
        }

        @Override
        public @Nullable Resource<Image> crafterWest() {
            return get("textures/block/crafter_west.png");
        }

        @Override
        public @Nullable Resource<Image> crafterWestCrafting() {
            return get("textures/block/crafter_west_crafting.png");
        }

        @Override
        public @Nullable Resource<Image> crafterWestTriggered() {
            return get("textures/block/crafter_west_triggered.png");
        }

        @Override
        public @Nullable Resource<Image> exposedChiseledCopper() {
            return get("textures/block/exposed_chiseled_copper.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCopperBulb() {
            return get("textures/block/exposed_copper_bulb.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCopperBulbLit() {
            return get("textures/block/exposed_copper_bulb_lit.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCopperBulbLitPowered() {
            return get("textures/block/exposed_copper_bulb_lit_powered.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCopperBulbPowered() {
            return get("textures/block/exposed_copper_bulb_powered.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCopperDoorBottom() {
            return get("textures/block/exposed_copper_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCopperDoorTop() {
            return get("textures/block/exposed_copper_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCopperGrate() {
            return get("textures/block/exposed_copper_grate.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCopperTrapdoor() {
            return get("textures/block/exposed_copper_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedChiseledCopper() {
            return get("textures/block/oxidized_chiseled_copper.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperBulb() {
            return get("textures/block/oxidized_copper_bulb.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperBulbLit() {
            return get("textures/block/oxidized_copper_bulb_lit.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperBulbLitPowered() {
            return get("textures/block/oxidized_copper_bulb_lit_powered.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperBulbPowered() {
            return get("textures/block/oxidized_copper_bulb_powered.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperDoorBottom() {
            return get("textures/block/oxidized_copper_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperDoorTop() {
            return get("textures/block/oxidized_copper_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperGrate() {
            return get("textures/block/oxidized_copper_grate.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperTrapdoor() {
            return get("textures/block/oxidized_copper_trapdoor.png");
        }

        @Override
        public @Nullable Resource<Image> polishedTuff() {
            return get("textures/block/polished_tuff.png");
        }

        @Override
        public @Nullable Resource<Image> shortGrass() {
            return get("textures/block/short_grass.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerBottom() {
            return get("textures/block/trial_spawner_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerSideActive() {
            return get("textures/block/trial_spawner_side_active.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerSideInactive() {
            return get("textures/block/trial_spawner_side_inactive.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerTopActive() {
            return get("textures/block/trial_spawner_top_active.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerTopEjectingReward() {
            return get("textures/block/trial_spawner_top_ejecting_reward.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerTopInactive() {
            return get("textures/block/trial_spawner_top_inactive.png");
        }

        @Override
        public @Nullable Resource<Image> tuffBricks() {
            return get("textures/block/tuff_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredChiseledCopper() {
            return get("textures/block/weathered_chiseled_copper.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperBulb() {
            return get("textures/block/weathered_copper_bulb.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperBulbLit() {
            return get("textures/block/weathered_copper_bulb_lit.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperBulbLitPowered() {
            return get("textures/block/weathered_copper_bulb_lit_powered.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperBulbPowered() {
            return get("textures/block/weathered_copper_bulb_powered.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperDoorBottom() {
            return get("textures/block/weathered_copper_door_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperDoorTop() {
            return get("textures/block/weathered_copper_door_top.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperGrate() {
            return get("textures/block/weathered_copper_grate.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperTrapdoor() {
            return get("textures/block/weathered_copper_trapdoor.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1200PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> breezeBreeze() {
            return get("textures/entity/breeze/breeze.png");
        }

        @Override
        public @Nullable Resource<Image> breezeBreezeWind() {
            return get("textures/entity/breeze/breeze_wind.png");
        }

        @Override
        public @Nullable Resource<Image> projectilesWindCharge() {
            return get("textures/entity/projectiles/wind_charge.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1202PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> containerCrafter() {
            return get("textures/gui/container/crafter.png");
        }

        @Override
        public @Nullable Resource<Image> realmsSnapshotRealms() {
            return get("textures/gui/realms/snapshot_realms.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCrafterDisabledSlot() {
            return get("textures/gui/sprites/container/crafter/disabled_slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCrafterPoweredRedstone() {
            return get("textures/gui/sprites/container/crafter/powered_redstone.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCrafterUnpoweredRedstone() {
            return get("textures/gui/sprites/container/crafter/unpowered_redstone.png");
        }

    }

    static class ImagesItemImpl extends Minecraft1200PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> copperDoor() {
            return get("textures/item/copper_door.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCopperDoor() {
            return get("textures/item/exposed_copper_door.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperDoor() {
            return get("textures/item/oxidized_copper_door.png");
        }

        @Override
        public @Nullable Resource<Image> trialKey() {
            return get("textures/item/trial_key.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperDoor() {
            return get("textures/item/weathered_copper_door.png");
        }

    }

    static class ImagesParticleImpl extends Minecraft1200PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> gust0() {
            return get("textures/particle/gust_0.png");
        }

        @Override
        public @Nullable Resource<Image> gust1() {
            return get("textures/particle/gust_1.png");
        }

        @Override
        public @Nullable Resource<Image> gust10() {
            return get("textures/particle/gust_10.png");
        }

        @Override
        public @Nullable Resource<Image> gust11() {
            return get("textures/particle/gust_11.png");
        }

        @Override
        public @Nullable Resource<Image> gust2() {
            return get("textures/particle/gust_2.png");
        }

        @Override
        public @Nullable Resource<Image> gust3() {
            return get("textures/particle/gust_3.png");
        }

        @Override
        public @Nullable Resource<Image> gust4() {
            return get("textures/particle/gust_4.png");
        }

        @Override
        public @Nullable Resource<Image> gust5() {
            return get("textures/particle/gust_5.png");
        }

        @Override
        public @Nullable Resource<Image> gust6() {
            return get("textures/particle/gust_6.png");
        }

        @Override
        public @Nullable Resource<Image> gust7() {
            return get("textures/particle/gust_7.png");
        }

        @Override
        public @Nullable Resource<Image> gust8() {
            return get("textures/particle/gust_8.png");
        }

        @Override
        public @Nullable Resource<Image> gust9() {
            return get("textures/particle/gust_9.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerDetection0() {
            return get("textures/particle/trial_spawner_detection_0.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerDetection1() {
            return get("textures/particle/trial_spawner_detection_1.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerDetection2() {
            return get("textures/particle/trial_spawner_detection_2.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerDetection3() {
            return get("textures/particle/trial_spawner_detection_3.png");
        }

        @Override
        public @Nullable Resource<Image> trialSpawnerDetection4() {
            return get("textures/particle/trial_spawner_detection_4.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1200PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> chiseledCopper() {
            return get("models/block/chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledTuff() {
            return get("models/block/chiseled_tuff.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledTuffBricks() {
            return get("models/block/chiseled_tuff_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> copperBulb() {
            return get("models/block/copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> copperBulbLit() {
            return get("models/block/copper_bulb_lit.json");
        }

        @Override
        public @Nullable Resource<Model> copperBulbLitPowered() {
            return get("models/block/copper_bulb_lit_powered.json");
        }

        @Override
        public @Nullable Resource<Model> copperBulbPowered() {
            return get("models/block/copper_bulb_powered.json");
        }

        @Override
        public @Nullable Resource<Model> copperDoorBottomLeft() {
            return get("models/block/copper_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> copperDoorBottomLeftOpen() {
            return get("models/block/copper_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> copperDoorBottomRight() {
            return get("models/block/copper_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> copperDoorBottomRightOpen() {
            return get("models/block/copper_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> copperDoorTopLeft() {
            return get("models/block/copper_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> copperDoorTopLeftOpen() {
            return get("models/block/copper_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> copperDoorTopRight() {
            return get("models/block/copper_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> copperDoorTopRightOpen() {
            return get("models/block/copper_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> copperGrate() {
            return get("models/block/copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> copperTrapdoorBottom() {
            return get("models/block/copper_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> copperTrapdoorOpen() {
            return get("models/block/copper_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> copperTrapdoorTop() {
            return get("models/block/copper_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> crafter() {
            return get("models/block/crafter.json");
        }

        @Override
        public @Nullable Resource<Model> crafterCrafting() {
            return get("models/block/crafter_crafting.json");
        }

        @Override
        public @Nullable Resource<Model> crafterCraftingTriggered() {
            return get("models/block/crafter_crafting_triggered.json");
        }

        @Override
        public @Nullable Resource<Model> crafterTriggered() {
            return get("models/block/crafter_triggered.json");
        }

        @Override
        public @Nullable Resource<Model> cubeAllInnerFaces() {
            return get("models/block/cube_all_inner_faces.json");
        }

        @Override
        public @Nullable Resource<Model> cubeBottomTopInnerFaces() {
            return get("models/block/cube_bottom_top_inner_faces.json");
        }

        @Override
        public @Nullable Resource<Model> exposedChiseledCopper() {
            return get("models/block/exposed_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBulb() {
            return get("models/block/exposed_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBulbLit() {
            return get("models/block/exposed_copper_bulb_lit.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBulbLitPowered() {
            return get("models/block/exposed_copper_bulb_lit_powered.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBulbPowered() {
            return get("models/block/exposed_copper_bulb_powered.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperDoorBottomLeft() {
            return get("models/block/exposed_copper_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperDoorBottomLeftOpen() {
            return get("models/block/exposed_copper_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperDoorBottomRight() {
            return get("models/block/exposed_copper_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperDoorBottomRightOpen() {
            return get("models/block/exposed_copper_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperDoorTopLeft() {
            return get("models/block/exposed_copper_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperDoorTopLeftOpen() {
            return get("models/block/exposed_copper_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperDoorTopRight() {
            return get("models/block/exposed_copper_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperDoorTopRightOpen() {
            return get("models/block/exposed_copper_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperGrate() {
            return get("models/block/exposed_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperTrapdoorBottom() {
            return get("models/block/exposed_copper_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperTrapdoorOpen() {
            return get("models/block/exposed_copper_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperTrapdoorTop() {
            return get("models/block/exposed_copper_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedChiseledCopper() {
            return get("models/block/oxidized_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBulb() {
            return get("models/block/oxidized_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBulbLit() {
            return get("models/block/oxidized_copper_bulb_lit.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBulbLitPowered() {
            return get("models/block/oxidized_copper_bulb_lit_powered.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBulbPowered() {
            return get("models/block/oxidized_copper_bulb_powered.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperDoorBottomLeft() {
            return get("models/block/oxidized_copper_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperDoorBottomLeftOpen() {
            return get("models/block/oxidized_copper_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperDoorBottomRight() {
            return get("models/block/oxidized_copper_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperDoorBottomRightOpen() {
            return get("models/block/oxidized_copper_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperDoorTopLeft() {
            return get("models/block/oxidized_copper_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperDoorTopLeftOpen() {
            return get("models/block/oxidized_copper_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperDoorTopRight() {
            return get("models/block/oxidized_copper_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperDoorTopRightOpen() {
            return get("models/block/oxidized_copper_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperGrate() {
            return get("models/block/oxidized_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperTrapdoorBottom() {
            return get("models/block/oxidized_copper_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperTrapdoorOpen() {
            return get("models/block/oxidized_copper_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperTrapdoorTop() {
            return get("models/block/oxidized_copper_trapdoor_top.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuff() {
            return get("models/block/polished_tuff.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffSlab() {
            return get("models/block/polished_tuff_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffSlabTop() {
            return get("models/block/polished_tuff_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffStairs() {
            return get("models/block/polished_tuff_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffStairsInner() {
            return get("models/block/polished_tuff_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffStairsOuter() {
            return get("models/block/polished_tuff_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffWallInventory() {
            return get("models/block/polished_tuff_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffWallPost() {
            return get("models/block/polished_tuff_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffWallSide() {
            return get("models/block/polished_tuff_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffWallSideTall() {
            return get("models/block/polished_tuff_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> trialSpawner() {
            return get("models/block/trial_spawner.json");
        }

        @Override
        public @Nullable Resource<Model> trialSpawnerActive() {
            return get("models/block/trial_spawner_active.json");
        }

        @Override
        public @Nullable Resource<Model> trialSpawnerEjectingReward() {
            return get("models/block/trial_spawner_ejecting_reward.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickSlab() {
            return get("models/block/tuff_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickSlabTop() {
            return get("models/block/tuff_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickStairs() {
            return get("models/block/tuff_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickStairsInner() {
            return get("models/block/tuff_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickStairsOuter() {
            return get("models/block/tuff_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickWallInventory() {
            return get("models/block/tuff_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickWallPost() {
            return get("models/block/tuff_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickWallSide() {
            return get("models/block/tuff_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickWallSideTall() {
            return get("models/block/tuff_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBricks() {
            return get("models/block/tuff_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> tuffSlab() {
            return get("models/block/tuff_slab.json");
        }

        @Override
        public @Nullable Resource<Model> tuffSlabTop() {
            return get("models/block/tuff_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> tuffStairs() {
            return get("models/block/tuff_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> tuffStairsInner() {
            return get("models/block/tuff_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> tuffStairsOuter() {
            return get("models/block/tuff_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> tuffWallInventory() {
            return get("models/block/tuff_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> tuffWallPost() {
            return get("models/block/tuff_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> tuffWallSide() {
            return get("models/block/tuff_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> tuffWallSideTall() {
            return get("models/block/tuff_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredChiseledCopper() {
            return get("models/block/weathered_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBulb() {
            return get("models/block/weathered_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBulbLit() {
            return get("models/block/weathered_copper_bulb_lit.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBulbLitPowered() {
            return get("models/block/weathered_copper_bulb_lit_powered.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBulbPowered() {
            return get("models/block/weathered_copper_bulb_powered.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperDoorBottomLeft() {
            return get("models/block/weathered_copper_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperDoorBottomLeftOpen() {
            return get("models/block/weathered_copper_door_bottom_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperDoorBottomRight() {
            return get("models/block/weathered_copper_door_bottom_right.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperDoorBottomRightOpen() {
            return get("models/block/weathered_copper_door_bottom_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperDoorTopLeft() {
            return get("models/block/weathered_copper_door_top_left.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperDoorTopLeftOpen() {
            return get("models/block/weathered_copper_door_top_left_open.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperDoorTopRight() {
            return get("models/block/weathered_copper_door_top_right.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperDoorTopRightOpen() {
            return get("models/block/weathered_copper_door_top_right_open.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperGrate() {
            return get("models/block/weathered_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperTrapdoorBottom() {
            return get("models/block/weathered_copper_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperTrapdoorOpen() {
            return get("models/block/weathered_copper_trapdoor_open.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperTrapdoorTop() {
            return get("models/block/weathered_copper_trapdoor_top.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1200PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> breezeSpawnEgg() {
            return get("models/item/breeze_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledCopper() {
            return get("models/item/chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledTuff() {
            return get("models/item/chiseled_tuff.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledTuffBricks() {
            return get("models/item/chiseled_tuff_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> copperBulb() {
            return get("models/item/copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> copperDoor() {
            return get("models/item/copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> copperGrate() {
            return get("models/item/copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> copperTrapdoor() {
            return get("models/item/copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> crafter() {
            return get("models/item/crafter.json");
        }

        @Override
        public @Nullable Resource<Model> exposedChiseledCopper() {
            return get("models/item/exposed_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBulb() {
            return get("models/item/exposed_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperDoor() {
            return get("models/item/exposed_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperGrate() {
            return get("models/item/exposed_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopperTrapdoor() {
            return get("models/item/exposed_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedChiseledCopper() {
            return get("models/item/oxidized_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBulb() {
            return get("models/item/oxidized_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperDoor() {
            return get("models/item/oxidized_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperGrate() {
            return get("models/item/oxidized_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperTrapdoor() {
            return get("models/item/oxidized_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuff() {
            return get("models/item/polished_tuff.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffSlab() {
            return get("models/item/polished_tuff_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffStairs() {
            return get("models/item/polished_tuff_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedTuffWall() {
            return get("models/item/polished_tuff_wall.json");
        }

        @Override
        public @Nullable Resource<Model> trialKey() {
            return get("models/item/trial_key.json");
        }

        @Override
        public @Nullable Resource<Model> trialSpawner() {
            return get("models/item/trial_spawner.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickSlab() {
            return get("models/item/tuff_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickStairs() {
            return get("models/item/tuff_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBrickWall() {
            return get("models/item/tuff_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> tuffBricks() {
            return get("models/item/tuff_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> tuffSlab() {
            return get("models/item/tuff_slab.json");
        }

        @Override
        public @Nullable Resource<Model> tuffStairs() {
            return get("models/item/tuff_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> tuffWall() {
            return get("models/item/tuff_wall.json");
        }

        @Override
        public @Nullable Resource<Model> waxedChiseledCopper() {
            return get("models/item/waxed_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedCopperBulb() {
            return get("models/item/waxed_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> waxedCopperDoor() {
            return get("models/item/waxed_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> waxedCopperGrate() {
            return get("models/item/waxed_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> waxedCopperTrapdoor() {
            return get("models/item/waxed_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> waxedExposedChiseledCopper() {
            return get("models/item/waxed_exposed_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedExposedCopperBulb() {
            return get("models/item/waxed_exposed_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> waxedExposedCopperDoor() {
            return get("models/item/waxed_exposed_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> waxedExposedCopperGrate() {
            return get("models/item/waxed_exposed_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> waxedExposedCopperTrapdoor() {
            return get("models/item/waxed_exposed_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> waxedOxidizedChiseledCopper() {
            return get("models/item/waxed_oxidized_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedOxidizedCopperBulb() {
            return get("models/item/waxed_oxidized_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> waxedOxidizedCopperDoor() {
            return get("models/item/waxed_oxidized_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> waxedOxidizedCopperGrate() {
            return get("models/item/waxed_oxidized_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> waxedOxidizedCopperTrapdoor() {
            return get("models/item/waxed_oxidized_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> waxedWeatheredChiseledCopper() {
            return get("models/item/waxed_weathered_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedWeatheredCopperBulb() {
            return get("models/item/waxed_weathered_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> waxedWeatheredCopperDoor() {
            return get("models/item/waxed_weathered_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> waxedWeatheredCopperGrate() {
            return get("models/item/waxed_weathered_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> waxedWeatheredCopperTrapdoor() {
            return get("models/item/waxed_weathered_copper_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredChiseledCopper() {
            return get("models/item/weathered_chiseled_copper.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBulb() {
            return get("models/item/weathered_copper_bulb.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperDoor() {
            return get("models/item/weathered_copper_door.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperGrate() {
            return get("models/item/weathered_copper_grate.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperTrapdoor() {
            return get("models/item/weathered_copper_trapdoor.json");
        }

    }

    static class EntityTagsImpl extends Minecraft1202PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag canBreatheUnderWater() {
            return Feature.Tag.of("minecraft", "can_breathe_under_water");
        }

        @Override
        public @NotNull Feature.Tag undead() {
            return Feature.Tag.of("minecraft", "undead");
        }

        @Override
        public @NotNull Feature.Tag zombies() {
            return Feature.Tag.of("minecraft", "zombies");
        }

    }

}
