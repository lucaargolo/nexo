package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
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

public final class Minecraft1200PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1200Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1194Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Minecraft1194Platform.Decorations decorations;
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
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft1180Platform.Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1200PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.20";
    }

    @Override
    public int dataVersion() {
        return 3463;
    }

    @Override
    public int assetVersion() {
        return 15;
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
    public @NotNull Minecraft1194Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1194PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft1194Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1194PlatformImpl.DecorationsImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(1003, Minecraft1200PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1255, Minecraft1200PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(124, Minecraft1194PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1474, Minecraft1200PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(95, Minecraft1200PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1091, Minecraft1200PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(231, Minecraft1194PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(33, Minecraft1200PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(80, Minecraft1200PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1573, Minecraft1200PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyBlocksMap(map);
        putSame(map, "calibrated_sculk_sensor", "pitcher_crop", "pitcher_plant", "sniffer_egg", "suspicious_gravel");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyItemsMap(map);
        removeAll(map, "pottery_shard_archer", "pottery_shard_arms_up", "pottery_shard_prize", "pottery_shard_skull");
        putSame(map,
                "angler_pottery_sherd", "archer_pottery_sherd", "arms_up_pottery_sherd", "blade_pottery_sherd", "brewer_pottery_sherd", "burn_pottery_sherd", "calibrated_sculk_sensor", "danger_pottery_sherd",
                "explorer_pottery_sherd", "friend_pottery_sherd", "heart_pottery_sherd", "heartbreak_pottery_sherd", "host_armor_trim_smithing_template", "howl_pottery_sherd", "miner_pottery_sherd", "mourner_pottery_sherd",
                "music_disc_relic", "pitcher_plant", "pitcher_pod", "plenty_pottery_sherd", "prize_pottery_sherd", "raiser_armor_trim_smithing_template", "shaper_armor_trim_smithing_template", "sheaf_pottery_sherd",
                "shelter_pottery_sherd", "silence_armor_trim_smithing_template", "skull_pottery_sherd", "sniffer_egg", "snort_pottery_sherd", "suspicious_gravel", "wayfinder_armor_trim_smithing_template"
        );
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applySoundsMap(map);
        removeAll(map, "item.brush.brush_sand_completed", "item.brush.brushing", "music.overworld.jungle_and_forest");
        putSame(map,
                "block.amethyst_block.resonate", "block.sign.waxed_interact_fail", "block.sniffer_egg.crack", "block.sniffer_egg.hatch", "block.sniffer_egg.plop", "block.suspicious_gravel.break", "block.suspicious_gravel.fall", "block.suspicious_gravel.hit",
                "block.suspicious_gravel.place", "block.suspicious_gravel.step", "item.brush.brushing.generic", "item.brush.brushing.gravel", "item.brush.brushing.gravel.complete", "item.brush.brushing.sand", "item.brush.brushing.sand.complete", "music.overworld.badlands",
                "music.overworld.bamboo_jungle", "music.overworld.desert", "music.overworld.flower_forest", "music.overworld.forest", "music.overworld.jungle", "music.overworld.sparse_jungle", "music_disc.relic"
        );
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyParticlesMap(map);
        removeAll(map, "falling_cherry_leaves");
        putSame(map, "cherry_leaves", "egg_crack");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyLootsMap(map);
        putSame(map,
                "archaeology/desert_pyramid", "archaeology/desert_well", "archaeology/ocean_ruin_cold", "archaeology/ocean_ruin_warm", "archaeology/trail_ruins_common", "archaeology/trail_ruins_rare", "blocks/calibrated_sculk_sensor", "blocks/pitcher_crop",
                "blocks/pitcher_plant", "blocks/sniffer_egg", "blocks/suspicious_gravel", "gameplay/sniffer_digging"
        );
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyBiomesMap(map);
        putSame(map, "cherry_grove");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1190PlatformImpl.applyStructuresMap(map);
        putSame(map, "trail_ruins");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyCommandsMap(map);
        putSame(map, "return");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyDataMap(map);
        putSame(map,
                "calibrated_sculk_sensor/facing", "calibrated_sculk_sensor/power", "calibrated_sculk_sensor/sculk_sensor_phase", "calibrated_sculk_sensor/waterlogged", "decorated_pot/cracked", "pitcher_crop/age", "pitcher_crop/half", "pitcher_plant/half",
                "sniffer_egg/hatch", "suspicious_gravel/dusted"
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
        private @Nullable Minecraft1194Platform.SoundsEntity entity;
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
        public @NotNull Minecraft1194Platform.SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1194PlatformImpl.SoundsEntityImpl(this.nexo);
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
        private @Nullable LootsArchaeology archaeology;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft1190Platform.LootsChest chest;
        private @Nullable Minecraft1194Platform.LootsEntity entity;
        private @Nullable LootsGameplay gameplay;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull LootsArchaeology archaeology() {
            if (this.archaeology == null) {
                this.archaeology = new LootsArchaeologyImpl(this.nexo);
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
        public @NotNull Minecraft1190Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft1190PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft1194Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1194PlatformImpl.LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new LootsGameplayImpl(this.nexo);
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
        private @Nullable ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1150Platform.ImagesMap map;
        private @Nullable Minecraft1194Platform.ImagesMisc misc;
        private @Nullable Minecraft1190Platform.ImagesMobEffect mobEffect;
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
        private @Nullable Minecraft1194Platform.EntityTags entity;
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
        public @NotNull Minecraft1194Platform.EntityTags entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1194PlatformImpl.EntityTagsImpl();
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

    static class BlocksImpl extends Minecraft1194PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calibratedSculkSensor() {
            return get("calibrated_sculk_sensor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pitcherCrop() {
            return get("pitcher_crop");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pitcherPlant() {
            return get("pitcher_plant");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snifferEgg() {
            return get("sniffer_egg");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> suspiciousGravel() {
            return get("suspicious_gravel");
        }

    }

    static class ItemsImpl extends Minecraft1194PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> anglerPotterySherd() {
            return get("angler_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> archerPotterySherd() {
            return get("archer_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> armsUpPotterySherd() {
            return get("arms_up_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bladePotterySherd() {
            return get("blade_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brewerPotterySherd() {
            return get("brewer_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> burnPotterySherd() {
            return get("burn_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calibratedSculkSensor() {
            return get("calibrated_sculk_sensor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dangerPotterySherd() {
            return get("danger_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> explorerPotterySherd() {
            return get("explorer_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> friendPotterySherd() {
            return get("friend_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> heartPotterySherd() {
            return get("heart_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> heartbreakPotterySherd() {
            return get("heartbreak_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hostArmorTrimSmithingTemplate() {
            return get("host_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> howlPotterySherd() {
            return get("howl_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> minerPotterySherd() {
            return get("miner_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mournerPotterySherd() {
            return get("mourner_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscRelic() {
            return get("music_disc_relic");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pitcherPlant() {
            return get("pitcher_plant");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pitcherPod() {
            return get("pitcher_pod");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> plentyPotterySherd() {
            return get("plenty_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prizePotterySherd() {
            return get("prize_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> raiserArmorTrimSmithingTemplate() {
            return get("raiser_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shaperArmorTrimSmithingTemplate() {
            return get("shaper_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sheafPotterySherd() {
            return get("sheaf_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shelterPotterySherd() {
            return get("shelter_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> silenceArmorTrimSmithingTemplate() {
            return get("silence_armor_trim_smithing_template");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> skullPotterySherd() {
            return get("skull_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snifferEgg() {
            return get("sniffer_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snortPotterySherd() {
            return get("snort_pottery_sherd");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> suspiciousGravel() {
            return get("suspicious_gravel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wayfinderArmorTrimSmithingTemplate() {
            return get("wayfinder_armor_trim_smithing_template");
        }

    }

    static class SoundsBlockImpl extends Minecraft1194PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystBlockResonate() {
            return get("block.amethyst_block.resonate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> signWaxedInteractFail() {
            return get("block.sign.waxed_interact_fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferEggCrack() {
            return get("block.sniffer_egg.crack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferEggHatch() {
            return get("block.sniffer_egg.hatch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snifferEggPlop() {
            return get("block.sniffer_egg.plop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> suspiciousGravelBreak() {
            return get("block.suspicious_gravel.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> suspiciousGravelFall() {
            return get("block.suspicious_gravel.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> suspiciousGravelHit() {
            return get("block.suspicious_gravel.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> suspiciousGravelPlace() {
            return get("block.suspicious_gravel.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> suspiciousGravelStep() {
            return get("block.suspicious_gravel.step");
        }

    }

    static class SoundsItemImpl extends Minecraft1194PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brushBrushingGeneric() {
            return get("item.brush.brushing.generic");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brushBrushingGravel() {
            return get("item.brush.brushing.gravel");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brushBrushingGravelComplete() {
            return get("item.brush.brushing.gravel.complete");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brushBrushingSand() {
            return get("item.brush.brushing.sand");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brushBrushingSandComplete() {
            return get("item.brush.brushing.sand.complete");
        }

    }

    static class SoundsMusicImpl extends Minecraft1194PlatformImpl.SoundsMusicImpl implements SoundsMusic {

        public SoundsMusicImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldBadlands() {
            return get("music.overworld.badlands");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldBambooJungle() {
            return get("music.overworld.bamboo_jungle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldDesert() {
            return get("music.overworld.desert");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldFlowerForest() {
            return get("music.overworld.flower_forest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldForest() {
            return get("music.overworld.forest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldJungle() {
            return get("music.overworld.jungle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldSparseJungle() {
            return get("music.overworld.sparse_jungle");
        }

    }

    static class SoundsMusicDiscImpl extends Minecraft1190PlatformImpl.SoundsMusicDiscImpl implements SoundsMusicDisc {

        public SoundsMusicDiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> relic() {
            return get("music_disc.relic");
        }

    }

    static class ParticlesImpl extends Minecraft1194PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> cherryLeaves() {
            return get("cherry_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> eggCrack() {
            return get("egg_crack");
        }

    }

    static class LootsArchaeologyImpl implements LootsArchaeology {

        protected final @NotNull NexoMinecraft nexo;

        public LootsArchaeologyImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> desertPyramid() {
            return get("archaeology/desert_pyramid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> desertWell() {
            return get("archaeology/desert_well");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oceanRuinCold() {
            return get("archaeology/ocean_ruin_cold");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oceanRuinWarm() {
            return get("archaeology/ocean_ruin_warm");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trailRuinsCommon() {
            return get("archaeology/trail_ruins_common");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> trailRuinsRare() {
            return get("archaeology/trail_ruins_rare");
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsBlockImpl extends Minecraft1194PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> calibratedSculkSensor() {
            return get("blocks/calibrated_sculk_sensor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pitcherCrop() {
            return get("blocks/pitcher_crop");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pitcherPlant() {
            return get("blocks/pitcher_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> snifferEgg() {
            return get("blocks/sniffer_egg");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> suspiciousGravel() {
            return get("blocks/suspicious_gravel");
        }

    }

    static class LootsGameplayImpl extends Minecraft1160PlatformImpl.LootsGameplayImpl implements LootsGameplay {

        public LootsGameplayImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> snifferDigging() {
            return get("gameplay/sniffer_digging");
        }

    }

    static class BiomesImpl extends Minecraft1190PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> cherryGrove() {
            return get("cherry_grove");
        }

    }

    static class StructuresImpl extends Minecraft1190PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> trailRuins() {
            return get("trail_ruins");
        }

    }

    static class CommandsImpl extends Minecraft1194PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> back() {
            return get("return");
        }

    }

    static class PropertiesBlockImpl extends Minecraft1194PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorFacing() {
            return getConstrained("calibrated_sculk_sensor/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorPower() {
            return getConstrained("calibrated_sculk_sensor/power");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorSculkSensorPhase() {
            return getConstrained("calibrated_sculk_sensor/sculk_sensor_phase");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorWaterlogged() {
            return getConstrained("calibrated_sculk_sensor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotCracked() {
            return getConstrained("decorated_pot/cracked");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherCropAge() {
            return getConstrained("pitcher_crop/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherCropHalf() {
            return getConstrained("pitcher_crop/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherPlantHalf() {
            return getConstrained("pitcher_plant/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snifferEggHatch() {
            return getConstrained("sniffer_egg/hatch");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousGravelDusted() {
            return getConstrained("suspicious_gravel/dusted");
        }

    }

    static class ShadersImpl extends Minecraft1194PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGui() {
            return get("shaders/core/rendertype_gui");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGuiGhostRecipeOverlay() {
            return get("shaders/core/rendertype_gui_ghost_recipe_overlay");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGuiOverlay() {
            return get("shaders/core/rendertype_gui_overlay");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGuiTextHighlight() {
            return get("shaders/core/rendertype_gui_text_highlight");
        }

    }

    static class ImagesBlockImpl extends Minecraft1194PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> calibratedSculkSensorAmethyst() {
            return get("textures/block/calibrated_sculk_sensor_amethyst.png");
        }

        @Override
        public @Nullable Resource<Image> calibratedSculkSensorInputSide() {
            return get("textures/block/calibrated_sculk_sensor_input_side.png");
        }

        @Override
        public @Nullable Resource<Image> calibratedSculkSensorTop() {
            return get("textures/block/calibrated_sculk_sensor_top.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherCropBottom() {
            return get("textures/block/pitcher_crop_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherCropBottomStage1() {
            return get("textures/block/pitcher_crop_bottom_stage_1.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherCropBottomStage2() {
            return get("textures/block/pitcher_crop_bottom_stage_2.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherCropBottomStage3() {
            return get("textures/block/pitcher_crop_bottom_stage_3.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherCropBottomStage4() {
            return get("textures/block/pitcher_crop_bottom_stage_4.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherCropSide() {
            return get("textures/block/pitcher_crop_side.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherCropTop() {
            return get("textures/block/pitcher_crop_top.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherCropTopStage3() {
            return get("textures/block/pitcher_crop_top_stage_3.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherCropTopStage4() {
            return get("textures/block/pitcher_crop_top_stage_4.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggNotCrackedBottom() {
            return get("textures/block/sniffer_egg_not_cracked_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggNotCrackedEast() {
            return get("textures/block/sniffer_egg_not_cracked_east.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggNotCrackedNorth() {
            return get("textures/block/sniffer_egg_not_cracked_north.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggNotCrackedSouth() {
            return get("textures/block/sniffer_egg_not_cracked_south.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggNotCrackedTop() {
            return get("textures/block/sniffer_egg_not_cracked_top.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggNotCrackedWest() {
            return get("textures/block/sniffer_egg_not_cracked_west.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggSlightlyCrackedBottom() {
            return get("textures/block/sniffer_egg_slightly_cracked_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggSlightlyCrackedEast() {
            return get("textures/block/sniffer_egg_slightly_cracked_east.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggSlightlyCrackedNorth() {
            return get("textures/block/sniffer_egg_slightly_cracked_north.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggSlightlyCrackedSouth() {
            return get("textures/block/sniffer_egg_slightly_cracked_south.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggSlightlyCrackedTop() {
            return get("textures/block/sniffer_egg_slightly_cracked_top.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggSlightlyCrackedWest() {
            return get("textures/block/sniffer_egg_slightly_cracked_west.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggVeryCrackedBottom() {
            return get("textures/block/sniffer_egg_very_cracked_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggVeryCrackedEast() {
            return get("textures/block/sniffer_egg_very_cracked_east.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggVeryCrackedNorth() {
            return get("textures/block/sniffer_egg_very_cracked_north.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggVeryCrackedSouth() {
            return get("textures/block/sniffer_egg_very_cracked_south.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggVeryCrackedTop() {
            return get("textures/block/sniffer_egg_very_cracked_top.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEggVeryCrackedWest() {
            return get("textures/block/sniffer_egg_very_cracked_west.png");
        }

        @Override
        public @Nullable Resource<Image> suspiciousGravel0() {
            return get("textures/block/suspicious_gravel_0.png");
        }

        @Override
        public @Nullable Resource<Image> suspiciousGravel1() {
            return get("textures/block/suspicious_gravel_1.png");
        }

        @Override
        public @Nullable Resource<Image> suspiciousGravel2() {
            return get("textures/block/suspicious_gravel_2.png");
        }

        @Override
        public @Nullable Resource<Image> suspiciousGravel3() {
            return get("textures/block/suspicious_gravel_3.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1194PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> decoratedPotAnglerPotteryPattern() {
            return get("textures/entity/decorated_pot/angler_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotArcherPotteryPattern() {
            return get("textures/entity/decorated_pot/archer_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotArmsUpPotteryPattern() {
            return get("textures/entity/decorated_pot/arms_up_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotBladePotteryPattern() {
            return get("textures/entity/decorated_pot/blade_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotBrewerPotteryPattern() {
            return get("textures/entity/decorated_pot/brewer_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotBurnPotteryPattern() {
            return get("textures/entity/decorated_pot/burn_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotDangerPotteryPattern() {
            return get("textures/entity/decorated_pot/danger_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotExplorerPotteryPattern() {
            return get("textures/entity/decorated_pot/explorer_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotFriendPotteryPattern() {
            return get("textures/entity/decorated_pot/friend_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotHeartPotteryPattern() {
            return get("textures/entity/decorated_pot/heart_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotHeartbreakPotteryPattern() {
            return get("textures/entity/decorated_pot/heartbreak_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotHowlPotteryPattern() {
            return get("textures/entity/decorated_pot/howl_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotMinerPotteryPattern() {
            return get("textures/entity/decorated_pot/miner_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotMournerPotteryPattern() {
            return get("textures/entity/decorated_pot/mourner_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotPlentyPotteryPattern() {
            return get("textures/entity/decorated_pot/plenty_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotPrizePotteryPattern() {
            return get("textures/entity/decorated_pot/prize_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotSheafPotteryPattern() {
            return get("textures/entity/decorated_pot/sheaf_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotShelterPotteryPattern() {
            return get("textures/entity/decorated_pot/shelter_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotSkullPotteryPattern() {
            return get("textures/entity/decorated_pot/skull_pottery_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> decoratedPotSnortPotteryPattern() {
            return get("textures/entity/decorated_pot/snort_pottery_pattern.png");
        }

    }

    static class ImagesFontImpl extends Minecraft1180PlatformImpl.ImagesFontImpl implements ImagesFont {

        public ImagesFontImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class ImagesGuiImpl extends Minecraft1194PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> titleMinceraft() {
            return get("textures/gui/title/minceraft.png");
        }

    }

    static class ImagesItemImpl extends Minecraft1194PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> anglerPotterySherd() {
            return get("textures/item/angler_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> archerPotterySherd() {
            return get("textures/item/archer_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> armsUpPotterySherd() {
            return get("textures/item/arms_up_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> bladePotterySherd() {
            return get("textures/item/blade_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> brewerPotterySherd() {
            return get("textures/item/brewer_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> burnPotterySherd() {
            return get("textures/item/burn_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> dangerPotterySherd() {
            return get("textures/item/danger_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> explorerPotterySherd() {
            return get("textures/item/explorer_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> friendPotterySherd() {
            return get("textures/item/friend_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> heartPotterySherd() {
            return get("textures/item/heart_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> heartbreakPotterySherd() {
            return get("textures/item/heartbreak_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> hostArmorTrimSmithingTemplate() {
            return get("textures/item/host_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> howlPotterySherd() {
            return get("textures/item/howl_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> minerPotterySherd() {
            return get("textures/item/miner_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> mournerPotterySherd() {
            return get("textures/item/mourner_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> musicDiscRelic() {
            return get("textures/item/music_disc_relic.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherPlant() {
            return get("textures/item/pitcher_plant.png");
        }

        @Override
        public @Nullable Resource<Image> pitcherPod() {
            return get("textures/item/pitcher_pod.png");
        }

        @Override
        public @Nullable Resource<Image> plentyPotterySherd() {
            return get("textures/item/plenty_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> prizePotterySherd() {
            return get("textures/item/prize_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> raiserArmorTrimSmithingTemplate() {
            return get("textures/item/raiser_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> shaperArmorTrimSmithingTemplate() {
            return get("textures/item/shaper_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> sheafPotterySherd() {
            return get("textures/item/sheaf_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> shelterPotterySherd() {
            return get("textures/item/shelter_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> silenceArmorTrimSmithingTemplate() {
            return get("textures/item/silence_armor_trim_smithing_template.png");
        }

        @Override
        public @Nullable Resource<Image> skullPotterySherd() {
            return get("textures/item/skull_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> snifferEgg() {
            return get("textures/item/sniffer_egg.png");
        }

        @Override
        public @Nullable Resource<Image> snortPotterySherd() {
            return get("textures/item/snort_pottery_sherd.png");
        }

        @Override
        public @Nullable Resource<Image> wayfinderArmorTrimSmithingTemplate() {
            return get("textures/item/wayfinder_armor_trim_smithing_template.png");
        }

    }

    static class ImagesParticleImpl extends Minecraft1190PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> cherry0() {
            return get("textures/particle/cherry_0.png");
        }

        @Override
        public @Nullable Resource<Image> cherry1() {
            return get("textures/particle/cherry_1.png");
        }

        @Override
        public @Nullable Resource<Image> cherry10() {
            return get("textures/particle/cherry_10.png");
        }

        @Override
        public @Nullable Resource<Image> cherry11() {
            return get("textures/particle/cherry_11.png");
        }

        @Override
        public @Nullable Resource<Image> cherry2() {
            return get("textures/particle/cherry_2.png");
        }

        @Override
        public @Nullable Resource<Image> cherry3() {
            return get("textures/particle/cherry_3.png");
        }

        @Override
        public @Nullable Resource<Image> cherry4() {
            return get("textures/particle/cherry_4.png");
        }

        @Override
        public @Nullable Resource<Image> cherry5() {
            return get("textures/particle/cherry_5.png");
        }

        @Override
        public @Nullable Resource<Image> cherry6() {
            return get("textures/particle/cherry_6.png");
        }

        @Override
        public @Nullable Resource<Image> cherry7() {
            return get("textures/particle/cherry_7.png");
        }

        @Override
        public @Nullable Resource<Image> cherry8() {
            return get("textures/particle/cherry_8.png");
        }

        @Override
        public @Nullable Resource<Image> cherry9() {
            return get("textures/particle/cherry_9.png");
        }

        @Override
        public @Nullable Resource<Image> goldheart0() {
            return get("textures/particle/goldheart_0.png");
        }

        @Override
        public @Nullable Resource<Image> goldheart1() {
            return get("textures/particle/goldheart_1.png");
        }

        @Override
        public @Nullable Resource<Image> goldheart2() {
            return get("textures/particle/goldheart_2.png");
        }

    }

    static class ImagesTrimsImpl extends Minecraft1194PlatformImpl.ImagesTrimsImpl implements ImagesTrims {

        public ImagesTrimsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> modelsArmorHost() {
            return get("textures/trims/models/armor/host.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorHostLeggings() {
            return get("textures/trims/models/armor/host_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorRaiser() {
            return get("textures/trims/models/armor/raiser.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorRaiserLeggings() {
            return get("textures/trims/models/armor/raiser_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorShaper() {
            return get("textures/trims/models/armor/shaper.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorShaperLeggings() {
            return get("textures/trims/models/armor/shaper_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorSilence() {
            return get("textures/trims/models/armor/silence.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorSilenceLeggings() {
            return get("textures/trims/models/armor/silence_leggings.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorWayfinder() {
            return get("textures/trims/models/armor/wayfinder.png");
        }

        @Override
        public @Nullable Resource<Image> modelsArmorWayfinderLeggings() {
            return get("textures/trims/models/armor/wayfinder_leggings.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1194PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> calibratedSculkSensor() {
            return get("models/block/calibrated_sculk_sensor.json");
        }

        @Override
        public @Nullable Resource<Model> calibratedSculkSensorActive() {
            return get("models/block/calibrated_sculk_sensor_active.json");
        }

        @Override
        public @Nullable Resource<Model> calibratedSculkSensorInactive() {
            return get("models/block/calibrated_sculk_sensor_inactive.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherCropBottomStage0() {
            return get("models/block/pitcher_crop_bottom_stage_0.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherCropBottomStage1() {
            return get("models/block/pitcher_crop_bottom_stage_1.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherCropBottomStage2() {
            return get("models/block/pitcher_crop_bottom_stage_2.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherCropBottomStage3() {
            return get("models/block/pitcher_crop_bottom_stage_3.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherCropBottomStage4() {
            return get("models/block/pitcher_crop_bottom_stage_4.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherCropTopStage0() {
            return get("models/block/pitcher_crop_top_stage_0.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherCropTopStage1() {
            return get("models/block/pitcher_crop_top_stage_1.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherCropTopStage2() {
            return get("models/block/pitcher_crop_top_stage_2.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherCropTopStage3() {
            return get("models/block/pitcher_crop_top_stage_3.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherCropTopStage4() {
            return get("models/block/pitcher_crop_top_stage_4.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherPlantBottom() {
            return get("models/block/pitcher_plant_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherPlantTop() {
            return get("models/block/pitcher_plant_top.json");
        }

        @Override
        public @Nullable Resource<Model> snifferEgg() {
            return get("models/block/sniffer_egg.json");
        }

        @Override
        public @Nullable Resource<Model> snifferEggNotCracked() {
            return get("models/block/sniffer_egg_not_cracked.json");
        }

        @Override
        public @Nullable Resource<Model> snifferEggSlightlyCracked() {
            return get("models/block/sniffer_egg_slightly_cracked.json");
        }

        @Override
        public @Nullable Resource<Model> snifferEggVeryCracked() {
            return get("models/block/sniffer_egg_very_cracked.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousGravel0() {
            return get("models/block/suspicious_gravel_0.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousGravel1() {
            return get("models/block/suspicious_gravel_1.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousGravel2() {
            return get("models/block/suspicious_gravel_2.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousGravel3() {
            return get("models/block/suspicious_gravel_3.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1194PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> anglerPotterySherd() {
            return get("models/item/angler_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> archerPotterySherd() {
            return get("models/item/archer_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> armsUpPotterySherd() {
            return get("models/item/arms_up_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> bladePotterySherd() {
            return get("models/item/blade_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> brewerPotterySherd() {
            return get("models/item/brewer_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> burnPotterySherd() {
            return get("models/item/burn_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> calibratedSculkSensor() {
            return get("models/item/calibrated_sculk_sensor.json");
        }

        @Override
        public @Nullable Resource<Model> dangerPotterySherd() {
            return get("models/item/danger_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> explorerPotterySherd() {
            return get("models/item/explorer_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> friendPotterySherd() {
            return get("models/item/friend_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> heartPotterySherd() {
            return get("models/item/heart_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> heartbreakPotterySherd() {
            return get("models/item/heartbreak_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> hostArmorTrimSmithingTemplate() {
            return get("models/item/host_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> howlPotterySherd() {
            return get("models/item/howl_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> minerPotterySherd() {
            return get("models/item/miner_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> mournerPotterySherd() {
            return get("models/item/mourner_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscRelic() {
            return get("models/item/music_disc_relic.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherPlant() {
            return get("models/item/pitcher_plant.json");
        }

        @Override
        public @Nullable Resource<Model> pitcherPod() {
            return get("models/item/pitcher_pod.json");
        }

        @Override
        public @Nullable Resource<Model> plentyPotterySherd() {
            return get("models/item/plenty_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> prizePotterySherd() {
            return get("models/item/prize_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> raiserArmorTrimSmithingTemplate() {
            return get("models/item/raiser_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> shaperArmorTrimSmithingTemplate() {
            return get("models/item/shaper_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> sheafPotterySherd() {
            return get("models/item/sheaf_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> shelterPotterySherd() {
            return get("models/item/shelter_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> silenceArmorTrimSmithingTemplate() {
            return get("models/item/silence_armor_trim_smithing_template.json");
        }

        @Override
        public @Nullable Resource<Model> skullPotterySherd() {
            return get("models/item/skull_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> snifferEgg() {
            return get("models/item/sniffer_egg.json");
        }

        @Override
        public @Nullable Resource<Model> snortPotterySherd() {
            return get("models/item/snort_pottery_sherd.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousGravel() {
            return get("models/item/suspicious_gravel.json");
        }

        @Override
        public @Nullable Resource<Model> templateMusicDisc() {
            return get("models/item/template_music_disc.json");
        }

        @Override
        public @Nullable Resource<Model> wayfinderArmorTrimSmithingTemplate() {
            return get("models/item/wayfinder_armor_trim_smithing_template.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1194PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag allHangingSigns() {
            return Feature.Tag.of("minecraft", "all_hanging_signs");
        }

        @Override
        public @NotNull Feature.Tag bambooBlocks() {
            return Feature.Tag.of("minecraft", "bamboo_blocks");
        }

        @Override
        public @NotNull Feature.Tag ceilingHangingSigns() {
            return Feature.Tag.of("minecraft", "ceiling_hanging_signs");
        }

        @Override
        public @NotNull Feature.Tag cherryLogs() {
            return Feature.Tag.of("minecraft", "cherry_logs");
        }

        @Override
        public @NotNull Feature.Tag combinationStepSoundBlocks() {
            return Feature.Tag.of("minecraft", "combination_step_sound_blocks");
        }

        @Override
        public @NotNull Feature.Tag enchantmentPowerProvider() {
            return Feature.Tag.of("minecraft", "enchantment_power_provider");
        }

        @Override
        public @NotNull Feature.Tag enchantmentPowerTransmitter() {
            return Feature.Tag.of("minecraft", "enchantment_power_transmitter");
        }

        @Override
        public @NotNull Feature.Tag maintainsFarmland() {
            return Feature.Tag.of("minecraft", "maintains_farmland");
        }

        @Override
        public @NotNull Feature.Tag replaceable() {
            return Feature.Tag.of("minecraft", "replaceable");
        }

        @Override
        public @NotNull Feature.Tag replaceableByTrees() {
            return Feature.Tag.of("minecraft", "replaceable_by_trees");
        }

        @Override
        public @NotNull Feature.Tag snifferDiggableBlock() {
            return Feature.Tag.of("minecraft", "sniffer_diggable_block");
        }

        @Override
        public @NotNull Feature.Tag snifferEggHatchBoost() {
            return Feature.Tag.of("minecraft", "sniffer_egg_hatch_boost");
        }

        @Override
        public @NotNull Feature.Tag stoneButtons() {
            return Feature.Tag.of("minecraft", "stone_buttons");
        }

        @Override
        public @NotNull Feature.Tag swordEfficient() {
            return Feature.Tag.of("minecraft", "sword_efficient");
        }

        @Override
        public @NotNull Feature.Tag trailRuinsReplaceable() {
            return Feature.Tag.of("minecraft", "trail_ruins_replaceable");
        }

        @Override
        public @NotNull Feature.Tag vibrationResonators() {
            return Feature.Tag.of("minecraft", "vibration_resonators");
        }

        @Override
        public @NotNull Feature.Tag wallHangingSigns() {
            return Feature.Tag.of("minecraft", "wall_hanging_signs");
        }

    }

    static class ItemTagsImpl extends Minecraft1194PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag bambooBlocks() {
            return Feature.Tag.of("minecraft", "bamboo_blocks");
        }

        @Override
        public @NotNull Feature.Tag bookshelfBooks() {
            return Feature.Tag.of("minecraft", "bookshelf_books");
        }

        @Override
        public @NotNull Feature.Tag breaksDecoratedPots() {
            return Feature.Tag.of("minecraft", "breaks_decorated_pots");
        }

        @Override
        public @NotNull Feature.Tag cherryLogs() {
            return Feature.Tag.of("minecraft", "cherry_logs");
        }

        @Override
        public @NotNull Feature.Tag decoratedPotIngredients() {
            return Feature.Tag.of("minecraft", "decorated_pot_ingredients");
        }

        @Override
        public @NotNull Feature.Tag decoratedPotSherds() {
            return Feature.Tag.of("minecraft", "decorated_pot_sherds");
        }

        @Override
        public @NotNull Feature.Tag hangingSigns() {
            return Feature.Tag.of("minecraft", "hanging_signs");
        }

        @Override
        public @NotNull Feature.Tag noteblockTopInstruments() {
            return Feature.Tag.of("minecraft", "noteblock_top_instruments");
        }

        @Override
        public @NotNull Feature.Tag snifferFood() {
            return Feature.Tag.of("minecraft", "sniffer_food");
        }

        @Override
        public @NotNull Feature.Tag stoneButtons() {
            return Feature.Tag.of("minecraft", "stone_buttons");
        }

        @Override
        public @NotNull Feature.Tag trimMaterials() {
            return Feature.Tag.of("minecraft", "trim_materials");
        }

        @Override
        public @NotNull Feature.Tag trimTemplates() {
            return Feature.Tag.of("minecraft", "trim_templates");
        }

        @Override
        public @NotNull Feature.Tag trimmableArmor() {
            return Feature.Tag.of("minecraft", "trimmable_armor");
        }

        @Override
        public @NotNull Feature.Tag villagerPlantableSeeds() {
            return Feature.Tag.of("minecraft", "villager_plantable_seeds");
        }

    }

    static class BiomeTagsImpl extends Minecraft1194PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag hasStructureTrailRuins() {
            return Feature.Tag.of("minecraft", "has_structure/trail_ruins");
        }

    }

}
