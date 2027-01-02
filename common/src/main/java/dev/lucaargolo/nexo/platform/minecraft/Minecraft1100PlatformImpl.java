package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft191Platform;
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

public final class Minecraft1100PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1100Platform {

    private @Nullable Minecraft190Platform.Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Minecraft190Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft190Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft191Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Minecraft190Platform.Keys keys;
    private @Nullable Minecraft190Platform.Colors colors;

    public Minecraft1100PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.10";
    }

    @Override
    public int dataVersion() {
        return 510;
    }

    @Override
    public int assetVersion() {
        return 2;
    }

    @Override
    public @NotNull Minecraft190Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft190PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft190PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft191Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft191PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft190PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
    }

    @Override
    public @NotNull Minecraft190Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft190PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(449, Minecraft190PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(632, Minecraft1100PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(110, Minecraft190PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(569, Minecraft1100PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(74, Minecraft1100PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(436, Minecraft1100PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(88, Minecraft190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(94, Minecraft1100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(11, Minecraft1100PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(56, Minecraft1100PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(11, Minecraft191PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft190PlatformImpl.applyItemsMap(map);
        putSame(map, "bone_block", "magma_block", "nether_wart_block", "red_nether_bricks", "structure_block", "structure_void");
        map.put("magma", "magma_block");
        map.put("red_nether_brick", "red_nether_bricks");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft190PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.enchantment_table.use", "entity.husk.ambient", "entity.husk.death", "entity.husk.hurt", "entity.husk.step", "entity.polar_bear.ambient", "entity.polar_bear.ambient_baby", "entity.polar_bear.death",
                "entity.polar_bear.hurt", "entity.polar_bear.step", "entity.polar_bear.warning", "entity.stray.ambient", "entity.stray.death", "entity.stray.hurt", "entity.stray.step", "entity.wither_skeleton.ambient",
                "entity.wither_skeleton.death", "entity.wither_skeleton.hurt", "entity.wither_skeleton.step"
        );
        map.put("entity.polar_bear.baby_ambient", "entity.polar_bear.ambient_baby");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft190PlatformImpl.applyParticlesMap(map);
        putSame(map, "falling_dust");
        map.put("fallingdust", "falling_dust");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft191PlatformImpl.applyLootsMap(map);
        putSame(map, "entities/polar_bear", "entities/stray");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft188PlatformImpl.applyDecorationsMap(map);
        putSame(map, "chorus_plant", "end_island_decorated");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft190PlatformImpl.applyStructuresMap(map);
        putSame(map, "mineshaft_mesa");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft193PlatformImpl.applyCommandsMap(map);
        putSame(map, "teleport");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft190Platform.SoundsItem item;
        private @Nullable Minecraft190Platform.SoundsMusic music;
        private @Nullable Minecraft172Platform.SoundsMusicDisc musicDisc;
        private @Nullable Minecraft100Platform.SoundsUi ui;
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
        public @NotNull Minecraft190Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft190PlatformImpl.SoundsItemImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft100PlatformImpl.SoundsUiImpl(this.nexo);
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
        private @Nullable Minecraft190Platform.LootsBlock block;
        private @Nullable Minecraft191Platform.LootsChest chest;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft172Platform.LootsGameplay gameplay;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft190Platform.LootsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft190PlatformImpl.LootsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft191Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft191PlatformImpl.LootsChestImpl(this.nexo);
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
        private @Nullable Minecraft190Platform.ImagesGui gui;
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
        public @NotNull Minecraft190Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft190PlatformImpl.ImagesGuiImpl(this.nexo);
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

    static class ItemsImpl extends Minecraft190PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> boneBlock() {
            return get("bone_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magmaBlock() {
            return get("magma_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherWartBlock() {
            return get("nether_wart_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redNetherBricks() {
            return get("red_nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> structureBlock() {
            return get("structure_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> structureVoid() {
            return get("structure_void");
        }

    }

    static class SoundsBlockImpl extends Minecraft190PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enchantmentTableUse() {
            return get("block.enchantment_table.use");
        }

    }

    static class SoundsEntityImpl extends Minecraft190PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> huskAmbient() {
            return get("entity.husk.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> huskDeath() {
            return get("entity.husk.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> huskHurt() {
            return get("entity.husk.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> huskStep() {
            return get("entity.husk.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polarBearAmbient() {
            return get("entity.polar_bear.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polarBearAmbientBaby() {
            return get("entity.polar_bear.ambient_baby");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polarBearDeath() {
            return get("entity.polar_bear.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polarBearHurt() {
            return get("entity.polar_bear.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polarBearStep() {
            return get("entity.polar_bear.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polarBearWarning() {
            return get("entity.polar_bear.warning");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strayAmbient() {
            return get("entity.stray.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strayDeath() {
            return get("entity.stray.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strayHurt() {
            return get("entity.stray.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strayStep() {
            return get("entity.stray.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witherSkeletonAmbient() {
            return get("entity.wither_skeleton.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witherSkeletonDeath() {
            return get("entity.wither_skeleton.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witherSkeletonHurt() {
            return get("entity.wither_skeleton.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witherSkeletonStep() {
            return get("entity.wither_skeleton.step");
        }

    }

    static class ParticlesImpl extends Minecraft190PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingDust() {
            return get("falling_dust");
        }

    }

    static class LootsEntityImpl extends Minecraft190PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polarBear() {
            return get("entities/polar_bear");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stray() {
            return get("entities/stray");
        }

    }

    static class DecorationsImpl extends Minecraft188PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> chorusPlant() {
            return get("chorus_plant");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> endIslandDecorated() {
            return get("end_island_decorated");
        }

    }

    static class StructuresImpl extends Minecraft190PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> mineshaftMesa() {
            return get("mineshaft_mesa");
        }

    }

    static class CommandsImpl extends Minecraft193PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> teleport() {
            return get("teleport");
        }

    }

    static class ImagesBlockImpl extends Minecraft190PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> boneBlockSide() {
            return get("textures/block/bone_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> boneBlockTop() {
            return get("textures/block/bone_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> magma() {
            return get("textures/block/magma.png");
        }

        @Override
        public @Nullable Resource<Image> netherWartBlock() {
            return get("textures/block/nether_wart_block.png");
        }

        @Override
        public @Nullable Resource<Image> redNetherBrick() {
            return get("textures/block/red_nether_bricks.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft190PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bearPolarbear() {
            return get("textures/entity/bear/polarbear.png");
        }

        @Override
        public @Nullable Resource<Image> skeletonStray() {
            return get("textures/entity/skeleton/stray.png");
        }

        @Override
        public @Nullable Resource<Image> skeletonStrayOverlay() {
            return get("textures/entity/skeleton/stray_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> zombieHusk() {
            return get("textures/entity/zombie/husk.png");
        }

    }

    static class ImagesItemImpl extends Minecraft190PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> structureVoid() {
            return get("textures/item/structure_void.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft190PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> boneBlock() {
            return get("models/block/bone_block.json");
        }

        @Override
        public @Nullable Resource<Model> magma() {
            return get("models/block/magma_block.json");
        }

        @Override
        public @Nullable Resource<Model> netherWartBlock() {
            return get("models/block/nether_wart_block.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrick() {
            return get("models/block/red_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> structureVoid() {
            return get("models/block/structure_void.json");
        }

    }

    static class ModelsItemImpl extends Minecraft190PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> boneBlock() {
            return get("models/item/bone_block.json");
        }

        @Override
        public @Nullable Resource<Model> magma() {
            return get("models/item/magma_block.json");
        }

        @Override
        public @Nullable Resource<Model> netherWartBlock() {
            return get("models/item/nether_wart_block.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrick() {
            return get("models/item/red_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> structureVoid() {
            return get("models/item/structure_void.json");
        }

    }

    static class LanguagesImpl extends Minecraft190PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> deAt() {
            return get("lang/de_at.json");
        }

        @Override
        public @Nullable Resource<Language> hawUs() {
            return get("lang/haw_us.json");
        }

        @Override
        public @Nullable Resource<Language> mnMn() {
            return get("lang/mn_mn.json");
        }

        @Override
        public @Nullable Resource<Language> swgDe() {
            return null;
        }

    }

}
