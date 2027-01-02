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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1210Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft12111Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1214Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1216Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1219Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2610Platform;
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

public final class Minecraft2610PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft2610Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Minecraft12111Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1214Platform.Biomes biomes;
    private @Nullable Minecraft1215Platform.Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Minecraft1216Platform.Attributes attributes;
    private @Nullable Minecraft1219Platform.Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft12111Platform.BiomeTags biomeTags;
    private @Nullable Minecraft1215Platform.StructureTags structureTags;
    private @Nullable Minecraft1160Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft1216Platform.SoundChannels soundChannels;
    private @Nullable Minecraft1215Platform.BiomeColors biomeColors;
    private @Nullable Minecraft1160Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft1180Platform.SpawnCategories spawnCategories;
    private @Nullable RenderLayers renderLayers;
    private @Nullable Minecraft1219Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft2610PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "26.1";
    }

    @Override
    public int dataVersion() {
        return 4786;
    }

    @Override
    public int assetVersion() {
        return 84;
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
    public @NotNull Minecraft12111Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft12111PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft1214Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1214PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1215Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1215PlatformImpl.DecorationsImpl(this.nexo);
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
    public @NotNull Minecraft1216Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1216PlatformImpl.AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Minecraft1219Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1219PlatformImpl.PropertiesImpl(this.nexo);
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
    public @NotNull FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new FluidTagsImpl();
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
    public @NotNull Minecraft12111Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft12111PlatformImpl.BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft1215Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft1215PlatformImpl.StructureTagsImpl();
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
    public @NotNull Minecraft1216Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft1216PlatformImpl.SoundChannelsImpl(this.nexo);
        }
        return this.soundChannels;
    }

    @Override
    public @NotNull Minecraft1215Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft1215PlatformImpl.BiomeColorsImpl(this.nexo);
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
    public @NotNull RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new RenderLayersImpl(this.nexo);
        }
        return this.renderLayers;
    }

    @Override
    public @NotNull Minecraft1219Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft1219PlatformImpl.ModelTransformsImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1219PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1219PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(127, Minecraft1215PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1605, Minecraft1216PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1219PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(229, Minecraft1215PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1811, Minecraft1219PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static class BlocksImpl extends Minecraft1219PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> goldenDandelion() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "golden_dandelion"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedGoldenDandelion() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_golden_dandelion"));
        }

    }

    static class ItemsImpl extends Minecraft12111PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenDandelion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_dandelion"));
        }

    }

    static class SoundsImpl extends Minecraft12111PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpet() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.note_block.trumpet"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpetExposed() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.note_block.trumpet_exposed"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpetOxidized() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.note_block.trumpet_oxidized"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpetWeathered() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.note_block.trumpet_weathered"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyCatAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyCatBegForFood() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.beg_for_food"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyCatDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyCatEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyCatHiss() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.hiss"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyCatHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyCatPurr() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.purr"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyCatPurreow() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.purreow"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyCatStrayAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.stray_ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyChickenAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_chicken.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyChickenDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_chicken.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyChickenHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_chicken.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyChickenStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_chicken.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyHorseAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyHorseAngry() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.angry"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyHorseBreathe() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.breathe"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyHorseDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyHorseEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyHorseHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyHorseLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyHorseStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyPigAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_pig.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyPigDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_pig.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyPigEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_pig.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyPigHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_pig.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyPigStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_pig.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyWolfAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyWolfDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyWolfGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyWolfHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyWolfPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyWolfStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityBabyWolfWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatRoyalAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatRoyalBegForFood() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.beg_for_food"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatRoyalDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatRoyalEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatRoyalHiss() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.hiss"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatRoyalHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatRoyalPurr() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.purr"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatRoyalPurreow() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.purreow"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCatRoyalStrayAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.stray_ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityChickenPickyAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.chicken_picky.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityChickenPickyDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.chicken_picky.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityChickenPickyHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.chicken_picky.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCowMoodyAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cow_moody.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCowMoodyDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cow_moody.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCowMoodyHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cow_moody.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCowMoodyStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cow_moody.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigBigAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_big.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigBigDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_big.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigBigEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_big.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigBigHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_big.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigMiniAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_mini.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigMiniDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_mini.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigMiniEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_mini.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPigMiniHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_mini.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoldenDandelionUnuse() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.golden_dandelion.unuse"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGoldenDandelionUse() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.golden_dandelion.use"));
        }

    }

    static class ParticlesImpl extends Minecraft1219PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> pauseMobGrowth() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "pause_mob_growth"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> resetMobGrowth() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "reset_mob_growth"));
        }

    }

    static class LootsImpl extends Minecraft12111PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGoldenDandelion() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/golden_dandelion"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedGoldenDandelion() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potted_golden_dandelion"));
        }

    }

    static class CommandsImpl extends Minecraft12111PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> swing() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "swing"));
        }

    }

    static class DataImpl extends Minecraft12111PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> additionalTradeCost() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "additional_trade_cost"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> catSoundVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cat/sound_variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> chickenSoundVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chicken/sound_variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> cowSoundVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cow/sound_variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> dye() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dye"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> pigSoundVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pig/sound_variant"));
        }

    }

    static class ShadersImpl extends Minecraft12111PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> item() {
            return get("shaders/core/item");
        }

    }

    static class ImagesImpl extends Minecraft12111PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockGoldenDandelion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityArmadilloArmadillo() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityArmadilloArmadilloBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityArmorstandArmorstand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityAxolotlAxolotlBlueBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityAxolotlAxolotlCyanBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityAxolotlAxolotlGoldBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityAxolotlAxolotlLucyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityAxolotlAxolotlWildBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBannerBannerBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBatBat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBeaconBeaconBeam() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBearPolarbearBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBeeBeeAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBeeBeeAngryNectarBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBeeBeeBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBeeBeeNectarBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBlazeBlaze() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCamelCamelBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatAllBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatAllBlackBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatBlackBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatBritishShorthair() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatBritishShorthairBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatCalico() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatCalicoBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatCollarBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatJellie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatJellieBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatPersian() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatPersianBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatRagdoll() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatRagdollBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatRedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatSiamese() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatSiameseBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatTabby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatTabbyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatCatWhiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCatOcelotBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChickenChickenCold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChickenChickenColdBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChickenChickenTemperate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChickenChickenTemperateBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChickenChickenWarm() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChickenChickenWarmBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemCopperGolemExposed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemCopperGolemEyesExposed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemCopperGolemEyesOxidized() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemCopperGolemEyesWeathered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemCopperGolemOxidized() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCopperGolemCopperGolemWeathered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowCowCold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowCowColdBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowCowTemperate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowCowTemperateBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowCowWarm() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowCowWarmBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowMooshroomBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowMooshroomBrownBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowMooshroomRed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCowMooshroomRedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityDolphinDolphin() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityDolphinDolphinBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEnchantmentEnchantingTableBook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEndPortalEndGatewayBeam() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEndPortalEndPortal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEndermiteEndermite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidBabyChainmail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidBabyCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidBabyDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidBabyGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidBabyIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidBabyLeather() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidBabyLeatherOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidBabyNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentHumanoidBabyTurtleScute() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityEquipmentLlamaBodyTraderLlamaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityExperienceExperienceOrb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityFishingFishingHook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityFoxFoxBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityFoxFoxSleepBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityFoxFoxSnow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityFoxFoxSnowBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityFoxFoxSnowSleep() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityFoxFoxSnowSleepBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityFrogFrogCold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityFrogFrogTemperate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityFrogFrogWarm() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityGoatGoatBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityGuardianGuardian() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityGuardianGuardianBeam() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityGuardianGuardianElder() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHoglinHoglinBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHoglinZoglinBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseDonkeyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseBlackBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseBrownBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseChestnutBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseCreamyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseDarkbrownBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseGrayBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseMarkingsBlackdotsBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseMarkingsWhiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseMarkingsWhitedotsBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseMarkingsWhitefieldBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseSkeletonBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseWhiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseHorseZombieBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityHorseMuleBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLeadKnotLeadKnot() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaLlamaBrownBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaLlamaCreamyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaLlamaGrayBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaLlamaSpit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityLlamaLlamaWhiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityMinecartMinecart() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaAggressivePandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaBrownPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaLazyPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaPandaAggressive() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaPandaBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaPandaLazy() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaPandaPlayful() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaPandaWeak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaPandaWorried() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaPlayfulPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaWeakPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPandaWorriedPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPhantomPhantom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPhantomPhantomEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPigPigCold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPigPigColdBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPigPigTemperate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPigPigTemperateBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPigPigWarm() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPigPigWarmBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPiglinPiglinBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityPiglinZombifiedPiglinBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityProjectilesArrowSpectral() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityProjectilesArrowTipped() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitBlackBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitBrownBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitCaerbannog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitCaerbannogBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitGoldBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitSalt() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitSaltBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitToast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitToastBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitWhiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitWhiteSplotched() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityRabbitRabbitWhiteSplotchedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySheepSheepBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySheepSheepWoolBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityShieldShieldBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityShieldShieldBaseNopattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySilverfishSilverfish() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySnifferSnifflet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySnowGolemSnowGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySpiderSpiderEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySquidGlowSquidBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entitySquidSquidBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityStriderStriderBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityStriderStriderColdBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityTridentTrident() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityTridentTridentRiptide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityTurtleTurtle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityTurtleTurtleBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerBabyDesert() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerBabyJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerBabyPlains() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerBabySavanna() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerBabySnow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerBabySwamp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerBabyTaiga() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityVillagerVillagerBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWanderingTraderWanderingTrader() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWitchWitch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfAshenAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfAshenBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfAshenTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfBlackAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfBlackBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfBlackTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfChestnutAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfChestnutBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfChestnutTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfCollarBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfRustyAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfRustyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfRustyTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSnowyAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSnowyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSnowyTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSpottedAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSpottedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfSpottedTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfStripedAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfStripedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfStripedTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfWoodsAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfWoodsBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityWolfWolfWoodsTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieDrownedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieDrownedOuterLayerBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieHuskBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieZombieBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerBabyDesert() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerBabyJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerBabyPlains() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerBabySavanna() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerBabySnow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerBabySwamp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerBabyTaiga() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityZombieVillagerZombieVillagerBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetPreedit() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft12111PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockGoldenDandelion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPottedGoldenDandelion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGoldenDandelion() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft12111PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag beneathBambooPodzolReplaceable() {
            return Feature.Tag.of("minecraft", "beneath_bamboo_podzol_replaceable");
        }

        @Override
        public @NotNull Feature.Tag beneathTreePodzolReplaceable() {
            return Feature.Tag.of("minecraft", "beneath_tree_podzol_replaceable");
        }

        @Override
        public @NotNull Feature.Tag cannotReplaceBelowTreeTrunk() {
            return Feature.Tag.of("minecraft", "cannot_replace_below_tree_trunk");
        }

        @Override
        public @NotNull Feature.Tag cannotSupportKelp() {
            return Feature.Tag.of("minecraft", "cannot_support_kelp");
        }

        @Override
        public @NotNull Feature.Tag cannotSupportSeagrass() {
            return Feature.Tag.of("minecraft", "cannot_support_seagrass");
        }

        @Override
        public @NotNull Feature.Tag cannotSupportSnowLayer() {
            return Feature.Tag.of("minecraft", "cannot_support_snow_layer");
        }

        @Override
        public @NotNull Feature.Tag enablesBubbleColumnDragDown() {
            return Feature.Tag.of("minecraft", "enables_bubble_column_drag_down");
        }

        @Override
        public @NotNull Feature.Tag enablesBubbleColumnPushUp() {
            return Feature.Tag.of("minecraft", "enables_bubble_column_push_up");
        }

        @Override
        public @NotNull Feature.Tag forestRockCanPlaceOn() {
            return Feature.Tag.of("minecraft", "forest_rock_can_place_on");
        }

        @Override
        public @NotNull Feature.Tag grassBlocks() {
            return Feature.Tag.of("minecraft", "grass_blocks");
        }

        @Override
        public @NotNull Feature.Tag growsCrops() {
            return Feature.Tag.of("minecraft", "grows_crops");
        }

        @Override
        public @NotNull Feature.Tag hugeBrownMushroomCanPlaceOn() {
            return Feature.Tag.of("minecraft", "huge_brown_mushroom_can_place_on");
        }

        @Override
        public @NotNull Feature.Tag hugeRedMushroomCanPlaceOn() {
            return Feature.Tag.of("minecraft", "huge_red_mushroom_can_place_on");
        }

        @Override
        public @NotNull Feature.Tag iceSpikeReplaceable() {
            return Feature.Tag.of("minecraft", "ice_spike_replaceable");
        }

        @Override
        public @NotNull Feature.Tag mossBlocks() {
            return Feature.Tag.of("minecraft", "moss_blocks");
        }

        @Override
        public @NotNull Feature.Tag mud() {
            return Feature.Tag.of("minecraft", "mud");
        }

        @Override
        public @NotNull Feature.Tag overridesMushroomLightRequirement() {
            return Feature.Tag.of("minecraft", "overrides_mushroom_light_requirement");
        }

        @Override
        public @NotNull Feature.Tag preventsNearbyLeafDecay() {
            return Feature.Tag.of("minecraft", "prevents_nearby_leaf_decay");
        }

        @Override
        public @NotNull Feature.Tag substrateOverworld() {
            return Feature.Tag.of("minecraft", "substrate_overworld");
        }

        @Override
        public @NotNull Feature.Tag supportOverrideCactusFlower() {
            return Feature.Tag.of("minecraft", "support_override_cactus_flower");
        }

        @Override
        public @NotNull Feature.Tag supportOverrideSnowLayer() {
            return Feature.Tag.of("minecraft", "support_override_snow_layer");
        }

        @Override
        public @NotNull Feature.Tag supportsAzalea() {
            return Feature.Tag.of("minecraft", "supports_azalea");
        }

        @Override
        public @NotNull Feature.Tag supportsBamboo() {
            return Feature.Tag.of("minecraft", "supports_bamboo");
        }

        @Override
        public @NotNull Feature.Tag supportsBigDripleaf() {
            return Feature.Tag.of("minecraft", "supports_big_dripleaf");
        }

        @Override
        public @NotNull Feature.Tag supportsCactus() {
            return Feature.Tag.of("minecraft", "supports_cactus");
        }

        @Override
        public @NotNull Feature.Tag supportsChorusFlower() {
            return Feature.Tag.of("minecraft", "supports_chorus_flower");
        }

        @Override
        public @NotNull Feature.Tag supportsChorusPlant() {
            return Feature.Tag.of("minecraft", "supports_chorus_plant");
        }

        @Override
        public @NotNull Feature.Tag supportsCocoa() {
            return Feature.Tag.of("minecraft", "supports_cocoa");
        }

        @Override
        public @NotNull Feature.Tag supportsCrimsonFungus() {
            return Feature.Tag.of("minecraft", "supports_crimson_fungus");
        }

        @Override
        public @NotNull Feature.Tag supportsCrimsonRoots() {
            return Feature.Tag.of("minecraft", "supports_crimson_roots");
        }

        @Override
        public @NotNull Feature.Tag supportsCrops() {
            return Feature.Tag.of("minecraft", "supports_crops");
        }

        @Override
        public @NotNull Feature.Tag supportsDryVegetation() {
            return Feature.Tag.of("minecraft", "supports_dry_vegetation");
        }

        @Override
        public @NotNull Feature.Tag supportsFrogspawn() {
            return Feature.Tag.of("minecraft", "supports_frogspawn");
        }

        @Override
        public @NotNull Feature.Tag supportsHangingMangrovePropagule() {
            return Feature.Tag.of("minecraft", "supports_hanging_mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Tag supportsLilyPad() {
            return Feature.Tag.of("minecraft", "supports_lily_pad");
        }

        @Override
        public @NotNull Feature.Tag supportsMangrovePropagule() {
            return Feature.Tag.of("minecraft", "supports_mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Tag supportsMelonStem() {
            return Feature.Tag.of("minecraft", "supports_melon_stem");
        }

        @Override
        public @NotNull Feature.Tag supportsMelonStemFruit() {
            return Feature.Tag.of("minecraft", "supports_melon_stem_fruit");
        }

        @Override
        public @NotNull Feature.Tag supportsNetherSprouts() {
            return Feature.Tag.of("minecraft", "supports_nether_sprouts");
        }

        @Override
        public @NotNull Feature.Tag supportsNetherWart() {
            return Feature.Tag.of("minecraft", "supports_nether_wart");
        }

        @Override
        public @NotNull Feature.Tag supportsPumpkinStem() {
            return Feature.Tag.of("minecraft", "supports_pumpkin_stem");
        }

        @Override
        public @NotNull Feature.Tag supportsPumpkinStemFruit() {
            return Feature.Tag.of("minecraft", "supports_pumpkin_stem_fruit");
        }

        @Override
        public @NotNull Feature.Tag supportsSmallDripleaf() {
            return Feature.Tag.of("minecraft", "supports_small_dripleaf");
        }

        @Override
        public @NotNull Feature.Tag supportsStemCrops() {
            return Feature.Tag.of("minecraft", "supports_stem_crops");
        }

        @Override
        public @NotNull Feature.Tag supportsStemFruit() {
            return Feature.Tag.of("minecraft", "supports_stem_fruit");
        }

        @Override
        public @NotNull Feature.Tag supportsSugarCane() {
            return Feature.Tag.of("minecraft", "supports_sugar_cane");
        }

        @Override
        public @NotNull Feature.Tag supportsSugarCaneAdjacently() {
            return Feature.Tag.of("minecraft", "supports_sugar_cane_adjacently");
        }

        @Override
        public @NotNull Feature.Tag supportsVegetation() {
            return Feature.Tag.of("minecraft", "supports_vegetation");
        }

        @Override
        public @NotNull Feature.Tag supportsWarpedFungus() {
            return Feature.Tag.of("minecraft", "supports_warped_fungus");
        }

        @Override
        public @NotNull Feature.Tag supportsWarpedRoots() {
            return Feature.Tag.of("minecraft", "supports_warped_roots");
        }

        @Override
        public @NotNull Feature.Tag supportsWitherRose() {
            return Feature.Tag.of("minecraft", "supports_wither_rose");
        }

    }

    static class ItemTagsImpl extends Minecraft12111PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag catCollarDyes() {
            return Feature.Tag.of("minecraft", "cat_collar_dyes");
        }

        @Override
        public @NotNull Feature.Tag cauldronCanRemoveDye() {
            return Feature.Tag.of("minecraft", "cauldron_can_remove_dye");
        }

        @Override
        public @NotNull Feature.Tag dyes() {
            return Feature.Tag.of("minecraft", "dyes");
        }

        @Override
        public @NotNull Feature.Tag grassBlocks() {
            return Feature.Tag.of("minecraft", "grass_blocks");
        }

        @Override
        public @NotNull Feature.Tag loomDyes() {
            return Feature.Tag.of("minecraft", "loom_dyes");
        }

        @Override
        public @NotNull Feature.Tag loomPatterns() {
            return Feature.Tag.of("minecraft", "loom_patterns");
        }

        @Override
        public @NotNull Feature.Tag metalNuggets() {
            return Feature.Tag.of("minecraft", "metal_nuggets");
        }

        @Override
        public @NotNull Feature.Tag mossBlocks() {
            return Feature.Tag.of("minecraft", "moss_blocks");
        }

        @Override
        public @NotNull Feature.Tag mud() {
            return Feature.Tag.of("minecraft", "mud");
        }

        @Override
        public @NotNull Feature.Tag wolfCollarDyes() {
            return Feature.Tag.of("minecraft", "wolf_collar_dyes");
        }

    }

    static class FluidTagsImpl extends Minecraft1130PlatformImpl.FluidTagsImpl implements FluidTags {

        @Override
        public @NotNull Feature.Tag bubbleColumnCanOccupy() {
            return Feature.Tag.of("minecraft", "bubble_column_can_occupy");
        }

        @Override
        public @NotNull Feature.Tag supportsFrogspawn() {
            return Feature.Tag.of("minecraft", "supports_frogspawn");
        }

        @Override
        public @NotNull Feature.Tag supportsLilyPad() {
            return Feature.Tag.of("minecraft", "supports_lily_pad");
        }

        @Override
        public @NotNull Feature.Tag supportsSugarCaneAdjacently() {
            return Feature.Tag.of("minecraft", "supports_sugar_cane_adjacently");
        }

    }

    static class EntityTagsImpl extends Minecraft12111PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag cannotBeAgeLocked() {
            return Feature.Tag.of("minecraft", "cannot_be_age_locked");
        }

    }

    static class RenderLayersImpl implements RenderLayers {

        protected final @NotNull NexoMinecraft nexo;

        public RenderLayersImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.RenderLayer> cutout() {
            return this.nexo.createKey("minecraft", "cutout");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> solid() {
            return this.nexo.createKey("minecraft", "solid");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> translucent() {
            return this.nexo.createKey("minecraft", "translucent");
        }

    }

}
