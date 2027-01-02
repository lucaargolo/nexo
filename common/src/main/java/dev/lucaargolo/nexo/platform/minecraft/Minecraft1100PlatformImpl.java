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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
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
    private @Nullable Minecraft100Platform.BlockTags blockTags;
    private @Nullable Minecraft100Platform.ItemTags itemTags;
    private @Nullable Minecraft100Platform.FluidTags fluidTags;
    private @Nullable Minecraft100Platform.EntityTags entityTags;
    private @Nullable Minecraft100Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft100Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft190Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable Minecraft172Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft142Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft180Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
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
            this.properties = new Minecraft100PlatformImpl.PropertiesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.BlockTags blockTags() {
        if (this.blockTags == null) {
            this.blockTags = new Minecraft100PlatformImpl.BlockTagsImpl();
        }
        return this.blockTags;
    }

    @Override
    public @NotNull Minecraft100Platform.ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new Minecraft100PlatformImpl.ItemTagsImpl();
        }
        return this.itemTags;
    }

    @Override
    public @NotNull Minecraft100Platform.FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new Minecraft100PlatformImpl.FluidTagsImpl();
        }
        return this.fluidTags;
    }

    @Override
    public @NotNull Minecraft100Platform.EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new Minecraft100PlatformImpl.EntityTagsImpl();
        }
        return this.entityTags;
    }

    @Override
    public @NotNull Minecraft100Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft100PlatformImpl.RecipeTagsImpl();
        }
        return this.recipeTags;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft100PlatformImpl.BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft100Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft100PlatformImpl.StructureTagsImpl();
        }
        return this.structureTags;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new Minecraft100PlatformImpl.BlockShapesImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new Minecraft190PlatformImpl.BlockMobilitiesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft100PlatformImpl.BiomeColorsImpl(this.nexo);
        }
        return this.biomeColors;
    }

    @Override
    public @NotNull Minecraft172Platform.BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new Minecraft172PlatformImpl.BiomeSoundsImpl(this.nexo);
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
    public @NotNull Minecraft142Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft142PlatformImpl.SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull Minecraft180Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft180PlatformImpl.RenderLayersImpl(this.nexo);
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
        result.put(Feature.Type.SOUND, buildMap(567, Minecraft1100PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(72, Minecraft1100PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(436, Minecraft1100PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(88, Minecraft190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(94, Minecraft1100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(11, Minecraft1100PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(54, Minecraft1100PlatformImpl::applyCommandsMap));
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

    static class SoundsImpl extends Minecraft190PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockEnchantmentTableUse() {
            return get("block.enchantment_table.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHuskAmbient() {
            return get("entity.husk.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHuskDeath() {
            return get("entity.husk.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHuskHurt() {
            return get("entity.husk.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityHuskStep() {
            return get("entity.husk.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPolarBearAmbient() {
            return get("entity.polar_bear.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPolarBearAmbientBaby() {
            return get("entity.polar_bear.ambient_baby");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPolarBearDeath() {
            return get("entity.polar_bear.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPolarBearHurt() {
            return get("entity.polar_bear.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPolarBearStep() {
            return get("entity.polar_bear.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPolarBearWarning() {
            return get("entity.polar_bear.warning");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStrayAmbient() {
            return get("entity.stray.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStrayDeath() {
            return get("entity.stray.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStrayHurt() {
            return get("entity.stray.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityStrayStep() {
            return get("entity.stray.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitherSkeletonAmbient() {
            return get("entity.wither_skeleton.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitherSkeletonDeath() {
            return get("entity.wither_skeleton.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitherSkeletonHurt() {
            return get("entity.wither_skeleton.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityWitherSkeletonStep() {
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

    static class LootsImpl extends Minecraft191PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesPolarBear() {
            return get("entities/polar_bear");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesStray() {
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

    static class ImagesImpl extends Minecraft190PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockBoneBlockSide() {
            return get("textures/block/bone_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockBoneBlockTop() {
            return get("textures/block/bone_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagma() {
            return get("textures/block/magma.png");
        }

        @Override
        public @Nullable Resource<Image> blockNetherWartBlock() {
            return get("textures/block/nether_wart_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedNetherBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBearPolarbear() {
            return get("textures/entity/bear/polarbear.png");
        }

        @Override
        public @Nullable Resource<Image> entitySkeletonStray() {
            return get("textures/entity/skeleton/stray.png");
        }

        @Override
        public @Nullable Resource<Image> entitySkeletonStrayOverlay() {
            return get("textures/entity/skeleton/stray_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> entityZombieHusk() {
            return get("textures/entity/zombie/husk.png");
        }

        @Override
        public @Nullable Resource<Image> itemStructureVoid() {
            return get("textures/item/structure_void.png");
        }

    }

    static class ModelsImpl extends Minecraft190PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockBoneBlock() {
            return get("models/block/bone_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagma() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockNetherWartBlock() {
            return get("models/block/nether_wart_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedNetherBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStructureVoid() {
            return get("models/block/structure_void.json");
        }

        @Override
        public @Nullable Resource<Model> itemBoneBlock() {
            return get("models/item/bone_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagma() {
            return get("models/item/magma_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemNetherWartBlock() {
            return get("models/item/nether_wart_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedNetherBrick() {
            return get("models/item/red_nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemStructureVoid() {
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
