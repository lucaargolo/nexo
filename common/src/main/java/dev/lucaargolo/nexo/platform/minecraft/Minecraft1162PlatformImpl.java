package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1162Platform;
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

public final class Minecraft1162PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1162Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1160Platform.Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1160Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1160Platform.Biomes biomes;
    private @Nullable Minecraft1160Platform.Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1160Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft1160Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft1160Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft1160Platform.Keys keys;
    private @Nullable Minecraft1160Platform.Colors colors;

    public Minecraft1162PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.16.2";
    }

    @Override
    public int dataVersion() {
        return 2578;
    }

    @Override
    public int assetVersion() {
        return 6;
    }

    @Override
    public @NotNull Minecraft1160Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1160PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1160PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1160PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1160Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1160PlatformImpl.DecorationsImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1160PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1160PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1160PlatformImpl.LanguagesImpl(this.nexo);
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
    public @NotNull Minecraft1160Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft1160PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
    }

    @Override
    public @NotNull Minecraft1160Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1160PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(763, Minecraft1160PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(976, Minecraft1162PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(108, Minecraft1162PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(992, Minecraft1162PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(70, Minecraft1160PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(849, Minecraft1162PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(79, Minecraft1160PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(148, Minecraft1160PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(31, Minecraft1162PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(72, Minecraft1160PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1116, Minecraft1162PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyItemsMap(map);
        putSame(map, "piglin_brute_spawn_egg");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyEntitiesMap(map);
        putSame(map, "piglin_brute");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applySoundsMap(map);
        putSame(map, "entity.parrot.imitate.piglin_brute", "entity.piglin_brute.ambient", "entity.piglin_brute.angry", "entity.piglin_brute.converted_to_zombified", "entity.piglin_brute.death", "entity.piglin_brute.hurt", "entity.piglin_brute.step");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyLootsMap(map);
        putSame(map, "entities/piglin_brute");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyStructuresMap(map);
        removeAll(map, "endcity", "ocean_ruin", "village");
        putSame(map,
                "end_city", "mineshaft_mesa", "ocean_ruin_cold", "ocean_ruin_warm", "ruined_portal_desert", "ruined_portal_jungle", "ruined_portal_mountain", "ruined_portal_nether",
                "ruined_portal_ocean", "ruined_portal_swamp", "shipwreck_beached", "village_desert", "village_plains", "village_savanna", "village_snowy", "village_taiga"
        );
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyDataMap(map);
        putSame(map, "chain/axis", "lantern/waterlogged", "soul_lantern/waterlogged");
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> blockTags = new HashMap<>();
        blockTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.BLOCK, Map.copyOf(blockTags));
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable Minecraft1160Platform.SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1140Platform.SoundsEvent event;
        private @Nullable Minecraft1160Platform.SoundsItem item;
        private @Nullable Minecraft1160Platform.SoundsMusic music;
        private @Nullable Minecraft1160Platform.SoundsMusicDisc musicDisc;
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
        public @NotNull Minecraft1160Platform.SoundsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1160PlatformImpl.SoundsBlockImpl(this.nexo);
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
        public @NotNull Minecraft1160Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft1160PlatformImpl.SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft1160Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft1160PlatformImpl.SoundsMusicImpl(this.nexo);
            }
            return this.music;
        }

        @Override
        public @NotNull Minecraft1160Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft1160PlatformImpl.SoundsMusicDiscImpl(this.nexo);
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
        private @Nullable Minecraft1160Platform.LootsBlock block;
        private @Nullable Minecraft1160Platform.LootsChest chest;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft1160Platform.LootsGameplay gameplay;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1160Platform.LootsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1160PlatformImpl.LootsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1160Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft1160PlatformImpl.LootsChestImpl(this.nexo);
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
        private @Nullable Minecraft1160Platform.ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1130Platform.ImagesFont font;
        private @Nullable Minecraft1160Platform.ImagesGui gui;
        private @Nullable Minecraft1160Platform.ImagesItem item;
        private @Nullable Minecraft1150Platform.ImagesMap map;
        private @Nullable ImagesMisc misc;
        private @Nullable Minecraft1140Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1160Platform.ImagesModels models;
        private @Nullable Minecraft1140Platform.ImagesPainting painting;
        private @Nullable Minecraft1160Platform.ImagesParticle particle;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1160Platform.ImagesBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1160PlatformImpl.ImagesBlockImpl(this.nexo);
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
        public @NotNull Minecraft1130Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft1130PlatformImpl.ImagesFontImpl(this.nexo);
            }
            return this.font;
        }

        @Override
        public @NotNull Minecraft1160Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft1160PlatformImpl.ImagesGuiImpl(this.nexo);
            }
            return this.gui;
        }

        @Override
        public @NotNull Minecraft1160Platform.ImagesItem item() {
            if (this.item == null) {
                this.item = new Minecraft1160PlatformImpl.ImagesItemImpl(this.nexo);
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
        public @NotNull ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft1140Platform.ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new Minecraft1140PlatformImpl.ImagesMobEffectImpl(this.nexo);
            }
            return this.mobEffect;
        }

        @Override
        public @NotNull Minecraft1160Platform.ImagesModels models() {
            if (this.models == null) {
                this.models = new Minecraft1160PlatformImpl.ImagesModelsImpl(this.nexo);
            }
            return this.models;
        }

        @Override
        public @NotNull Minecraft1140Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft1140PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft1160Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft1160PlatformImpl.ImagesParticleImpl(this.nexo);
            }
            return this.particle;
        }

    }

    static class ModelsImpl implements Models {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.ModelsBlock block;
        private @Nullable ModelsItem item;

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1160Platform.ModelsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1160PlatformImpl.ModelsBlockImpl(this.nexo);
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
        private @Nullable Minecraft1160Platform.EntityTags entity;
        private @Nullable Minecraft1160Platform.RecipeTags recipe;
        private @Nullable Minecraft100Platform.BiomeTags biome;
        private @Nullable Minecraft100Platform.StructureTags structure;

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
        public @NotNull Minecraft1160Platform.EntityTags entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1160PlatformImpl.EntityTagsImpl();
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
        public @NotNull Minecraft100Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft100PlatformImpl.BiomeTagsImpl();
            }
            return this.biome;
        }

        @Override
        public @NotNull Minecraft100Platform.StructureTags structure() {
            if (this.structure == null) {
                this.structure = new Minecraft100PlatformImpl.StructureTagsImpl();
            }
            return this.structure;
        }

    }

    static class ItemsImpl extends Minecraft1160PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> piglinBruteSpawnEgg() {
            return get("piglin_brute_spawn_egg");
        }

    }

    static class EntitiesImpl extends Minecraft1160PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> piglinBrute() {
            return get("piglin_brute");
        }

    }

    static class SoundsEntityImpl extends Minecraft1160PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitatePiglinBrute() {
            return get("entity.parrot.imitate.piglin_brute");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinBruteAmbient() {
            return get("entity.piglin_brute.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinBruteAngry() {
            return get("entity.piglin_brute.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinBruteConvertedToZombified() {
            return get("entity.piglin_brute.converted_to_zombified");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinBruteDeath() {
            return get("entity.piglin_brute.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinBruteHurt() {
            return get("entity.piglin_brute.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> piglinBruteStep() {
            return get("entity.piglin_brute.step");
        }

    }

    static class LootsEntityImpl extends Minecraft1160PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> piglinBrute() {
            return get("entities/piglin_brute");
        }

    }

    static class StructuresImpl extends Minecraft1160PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalDesert() {
            return get("ruined_portal_desert");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalJungle() {
            return get("ruined_portal_jungle");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalMountain() {
            return get("ruined_portal_mountain");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalNether() {
            return get("ruined_portal_nether");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalOcean() {
            return get("ruined_portal_ocean");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> ruinedPortalSwamp() {
            return get("ruined_portal_swamp");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> villageSnowy() {
            return get("village_snowy");
        }

    }

    static class PropertiesBlockImpl extends Minecraft1160PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> chainAxis() {
            return getConstrained("chain/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lanternWaterlogged() {
            return getConstrained("lantern/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternWaterlogged() {
            return getConstrained("soul_lantern/waterlogged");
        }

    }

    static class ImagesEntityImpl extends Minecraft1160PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> piglinPiglinBrute() {
            return get("textures/entity/piglin/piglin_brute.png");
        }

    }

    static class ImagesMiscImpl extends Minecraft180PlatformImpl.ImagesMiscImpl implements ImagesMisc {

        public ImagesMiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> nausea() {
            return get("textures/misc/nausea.png");
        }

    }

    static class ModelsItemImpl extends Minecraft1160PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> piglinBruteSpawnEgg() {
            return get("models/item/piglin_brute_spawn_egg.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1160PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag baseStoneNether() {
            return Feature.Tag.of("minecraft", "base_stone_nether");
        }

        @Override
        public @NotNull Feature.Tag baseStoneOverworld() {
            return Feature.Tag.of("minecraft", "base_stone_overworld");
        }

        @Override
        public @NotNull Feature.Tag mushroomGrowBlock() {
            return Feature.Tag.of("minecraft", "mushroom_grow_block");
        }

    }

    static class ItemTagsImpl extends Minecraft1160PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag stoneCraftingMaterials() {
            return Feature.Tag.of("minecraft", "stone_crafting_materials");
        }

    }

}
