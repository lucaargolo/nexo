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
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1216Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1219Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2610Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2620Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2630Platform;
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

public final class Minecraft2630PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft2630Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Minecraft2620Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable RecipeTags recipeTags;
    private @Nullable BiomeTags biomeTags;
    private @Nullable StructureTags structureTags;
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
    private @Nullable Minecraft2610Platform.RenderLayers renderLayers;
    private @Nullable Minecraft1219Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft2630PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "26.3";
    }

    @Override
    public int dataVersion() {
        return 5023;
    }

    @Override
    public int assetVersion() {
        return 97;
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
    public @NotNull Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new BiomesImpl(this.nexo);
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
    public @NotNull Data data() {
        if (this.data == null) {
            this.data = new DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Minecraft2620Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft2620PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new RecipeTagsImpl();
        }
        return this.recipeTags;
    }

    @Override
    public @NotNull BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new StructureTagsImpl();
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
    public @NotNull Minecraft2610Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft2610PlatformImpl.RenderLayersImpl(this.nexo);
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
        result.put(Feature.Type.data(), buildMap(1810, Minecraft2630PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1219PlatformImpl.applyDataMap(map);
        removeAll(map, "map_color");
    }

    static class BlocksImpl extends Minecraft2620PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangePoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarButton() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_button"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarDoor() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_door"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarFence() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_fence"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarFenceGate() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarHangingSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarLog() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarPlanks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_planks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarSapling() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarWallHangingSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_wall_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarWallSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_wall_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarWood() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedPoplarSapling() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_poplar_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redShrub() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_shrub"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> shelfMushroom() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "shelf_mushroom"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strawBed() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "straw_bed"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedPoplarLog() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedPoplarWood() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_wool_stairs"));
        }

    }

    static class ItemsImpl extends Minecraft2620PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> abandonedCampMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "abandoned_camp_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> buriedAncientCityMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_ancient_city_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> buriedMineshaftMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_mineshaft_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> buriedTreasureMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_treasure_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> buriedTrialChambersMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_trial_chambers_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> desertPyramidMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "desert_pyramid_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> desertVillageMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "desert_village_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> junglePyramidMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_pyramid_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oceanMonumentMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ocean_monument_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangePoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> plainsVillageMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "plains_village_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarBoat() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_boat"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarButton() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_button"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarDoor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_door"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarFence() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_fence"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarFenceGate() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarHangingSign() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarLog() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarPlanks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_planks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarSapling() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarSign() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_sign"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarWood() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redShrub() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_shrub"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> savannaVillageMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "savanna_village_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shelfMushroom() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shelf_mushroom"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowyVillageMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snowy_village_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strawBed() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "straw_bed"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedPoplarLog() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedPoplarWood() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> swampHutMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "swamp_hut_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> taigaVillageMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "taiga_village_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warmOceanRuinsMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warm_ocean_ruins_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> woodlandMansionMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "woodland_mansion_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_wool_stairs"));
        }

    }

    static class EntitiesImpl extends Minecraft2620PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> cushion() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cushion"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> poplarBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "poplar_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> poplarChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "poplar_chest_boat"));
        }

    }

    static class SoundsImpl extends Minecraft2620PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPoplarLeavesAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPoplarLeavesBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPoplarLeavesFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPoplarLeavesHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPoplarLeavesPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPoplarLeavesStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRedShrubBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.red_shrub.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRedShrubPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.red_shrub.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfMushroomBounce() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf_mushroom.bounce"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfMushroomBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf_mushroom.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfMushroomFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf_mushroom.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfMushroomPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf_mushroom.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockShelfMushroomStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf_mushroom.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStrawBedBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStrawBedBreakLeave() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.break_leave"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStrawBedFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStrawBedHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStrawBedPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockStrawBedStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCushionBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cushion.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCushionGetUp() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cushion.get_up"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCushionPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cushion.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityCushionSit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cushion.sit"));
        }

    }

    static class ParticlesImpl extends Minecraft2620PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> orangePoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "orange_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> redPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "red_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> yellowPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "yellow_poplar_leaves"));
        }

    }

    static class LootsImpl extends Minecraft2620PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> barrelsAbandonedCampBarrel() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "barrels/abandoned_camp_barrel"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/black_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/black_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/black_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/black_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brown_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brown_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brown_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brown_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cyan_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cyan_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cyan_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cyan_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/green_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/green_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/green_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/green_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lime_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lime_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lime_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lime_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/magenta_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/magenta_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/magenta_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/magenta_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangePoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pink_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pink_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pink_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pink_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarButton() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_button"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarDoor() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_door"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarFence() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_fence"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarFenceGate() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarHangingSign() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarLog() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarPlanks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_planks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarSapling() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarSign() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_sign"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPoplarWood() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedPoplarSapling() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potted_poplar_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/purple_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/purple_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/purple_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/purple_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedShrub() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_shrub"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksShelfMushroom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/shelf_mushroom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrawBed() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/straw_bed"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedPoplarLog() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/stripped_poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksStrippedPoplarWood() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/stripped_poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/white_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/white_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/white_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/white_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsAbandonedCampCommonChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests/abandoned_camp_common_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsAbandonedCampSecretChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests/abandoned_camp_secret_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tillRootedDirt() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "till/rooted_dirt"));
        }

    }

    static class BiomesImpl extends Minecraft2620PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> dappledForest() {
            return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "dappled_forest"));
        }

    }

    static class DecorationsImpl extends Minecraft2620PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> bambooInStructure() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "bamboo_in_structure"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomDappledForest() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "brown_mushroom_dappled_forest"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenPoplarTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_poplar_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> orangePoplar() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "orange_poplar"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> orangePoplarLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "orange_poplar_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchRedShrub() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_red_shrub"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redPoplar() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_poplar"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redPoplarLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_poplar_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesDappledForest() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_dappled_forest"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> yellowPoplar() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "yellow_poplar"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> yellowPoplarLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "yellow_poplar_leaf_litter"));
        }

    }

    static class StructuresImpl extends Minecraft1210PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampBambooJungle() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_bamboo_jungle"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampBirchForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_birch_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampCherryGrove() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_cherry_grove"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampDappledForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_dappled_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampFlowerForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_flower_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampMeadow() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_meadow"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthBirchForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_old_growth_birch_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthPineTaiga() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_old_growth_pine_taiga"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthSpruceTaiga() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_old_growth_spruce_taiga"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampPaleGarden() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_pale_garden"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampSavanna() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_savanna"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampSnowyTaiga() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_snowy_taiga"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampSparseJungle() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_sparse_jungle"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampSwamp() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_swamp"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampTaiga() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_taiga"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampWindsweptForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_windswept_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampWoodedBadlands() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_wooded_badlands"));
        }

    }

    static class CommandsImpl extends Minecraft2620PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> compute() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "compute"));
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> posteffect() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "posteffect"));
        }

    }

    static class DataImpl extends Minecraft2620PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> attackAnimation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attack_animation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> blockTransformer() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "block_transformer"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> brewingFuel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brewing_fuel"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> compostable() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "compostable"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> cookingFuel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cooking_fuel"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> cushionColor() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cushion/color"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> interactAnimation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "interact_animation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> mobVisibility() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mob_visibility"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> providesPotteryPattern() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "provides_pottery_pattern"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> signTextBack() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sign_text_back"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> signTextFront() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sign_text_front"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> villagerFood() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "villager_food"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> waxed() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed"));
        }

    }

    static class PropertiesImpl extends Minecraft2620PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_poplar_leaves/distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesPersistent() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_poplar_leaves/persistent"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_poplar_leaves/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFace() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_button/face"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_button/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_button/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHinge() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door/hinge"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateInWall() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate/in_wall"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGatePowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignAttached() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_hanging_sign/attached"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignRotation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_hanging_sign/rotation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_hanging_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarLogAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_log/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarPressurePlatePowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_pressure_plate/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSaplingStage() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_sapling/stage"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignRotation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_sign/rotation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_hanging_sign/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_hanging_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_sign/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWoodAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wood/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_poplar_leaves/distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesPersistent() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_poplar_leaves/persistent"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_poplar_leaves/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomAge() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "shelf_mushroom/age"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "shelf_mushroom/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "straw_bed/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedOccupied() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "straw_bed/occupied"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedPart() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "straw_bed/part"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarLogAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_poplar_log/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarWoodAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_poplar_wood/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_poplar_leaves/distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesPersistent() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_poplar_leaves/persistent"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_poplar_leaves/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs/waterlogged"));
        }

    }

    static class ShadersImpl extends Minecraft2620PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> blitDepth() {
            return get("shaders/core/blit_depth");
        }

        @Override
        public @Nullable Resource<Shader> clouds() {
            return get("shaders/core/clouds");
        }

        @Override
        public @Nullable Resource<Shader> integrateDepth() {
            return get("shaders/core/integrate_depth");
        }

        @Override
        public @Nullable Resource<Shader> oitComposite() {
            return get("shaders/core/oit_composite");
        }

        @Override
        public @Nullable Resource<Shader> oitDepthBoundsCull() {
            return get("shaders/core/oit_depth_bounds_cull");
        }

        @Override
        public @Nullable Resource<Shader> worldBorder() {
            return get("shaders/core/world_border");
        }

    }

    static class ImagesImpl extends Minecraft2620PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockDestroyOitStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDestroyOitStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDestroyOitStage2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDestroyOitStage3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDestroyOitStage4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDestroyOitStage5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDestroyOitStage6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDestroyOitStage7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDestroyOitStage8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockDestroyOitStage9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockOrangePoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPoplarDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPoplarDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPoplarHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPoplarLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPoplarLogTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPoplarPlanks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPoplarSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPoplarShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPoplarSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockPoplarTrapdoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedPoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockRedShrub() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShelfMushroomParticle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShelfMushroomStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockShelfMushroomStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStrawBed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStrawBedParticle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStrippedPoplarLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockStrippedPoplarLogTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blockYellowPoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityBoatPoplar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityChestBoatPoplar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionBlackCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionBlueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionBrownCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionCyanCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionGrayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionGreenCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionLightBlueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionLightGrayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionLimeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionMagentaCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionOrangeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionPinkCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionPurpleCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionRedCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionWhiteCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> entityCushionYellowCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiHangingSignsPoplar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiRealmsFriends() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiRealmsMinigames() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiRealmsPrivateServer() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSignsPoplar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetRealmsButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetRealmsButtonDisabled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guiSpritesWidgetRealmsButtonHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemAbandonedCampMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlackCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBlueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBrownCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBuriedAncientCityMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBuriedMineshaftMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBuriedTreasureMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemBuriedTrialChambersMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemCyanCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDesertPyramidMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemDesertVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGrayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemGreenCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemJunglePyramidMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLightBlueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLightGrayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemLimeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemMagentaCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemOceanMonumentMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemOrangeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPinkCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPlainsVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPoplarBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPoplarChestBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPoplarDoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPoplarHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPoplarSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemPurpleCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemRedCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSavannaVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSnowyVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemSwampHutMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemTaigaVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWarmOceanRuinsMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWhiteCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemWoodlandMansionMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemYellowCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsAbandonedCamp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsAncientCity() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsDesertPyramid() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsMineshaft() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mapDecorationsWarmOceanRuins() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimAmethyst() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimCopperDarker() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimDiamondDarker() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimEmerald() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimGoldDarker() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimIronDarker() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimLapis() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimNetheriteDarker() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimQuartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimRedstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimResin() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> palettesTrimBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleOrangePoplar1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleOrangePoplar2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleOrangePoplar3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleOrangePoplar4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleRedPoplar1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleRedPoplar2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleRedPoplar3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleRedPoplar4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleYellowPoplar1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleYellowPoplar2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleYellowPoplar3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particleYellowPoplar4() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft2620PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockBlackConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlueWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimeWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangeWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarButtonInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarButtonPressed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarDoorBottomLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarDoorBottomLeftOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarDoorBottomRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarDoorBottomRightOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarDoorTopLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarDoorTopLeftOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarDoorTopRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarDoorTopRightOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarFenceGate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarFenceGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarFenceGateWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarFenceGateWallOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarFenceInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarFencePost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarFenceSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarLogHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarPlanks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarPressurePlate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarPressurePlateDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarTrapdoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarTrapdoorOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarTrapdoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPoplarWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPottedPoplarSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurpleWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedShrub() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockShelfMushroomStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockShelfMushroomStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStrawBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStrawBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStrippedPoplarLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStrippedPoplarLogHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockStrippedPoplarWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCubeBottomTopIndented() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhiteWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemAbandonedCampMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlackCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBlueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBrownCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBuriedAncientCityMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBuriedMineshaftMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBuriedTreasureMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemBuriedTrialChambersMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemCyanCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDesertPyramidMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemDesertVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGrayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemGreenCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemJunglePyramidMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemLimeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemMagentaCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOceanMonumentMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemOrangeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPinkCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPlainsVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPoplarBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPoplarChestBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPoplarDoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPoplarHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPoplarSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPoplarSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemPurpleCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemRedCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemRedShrub() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSavannaVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSnowyVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemSwampHutMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemTaigaVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWarmOceanRuinsMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWhiteCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemWoodlandMansionMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> itemYellowCushion() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft2620PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag blocksDolphinJump() {
            return Feature.Tag.of("minecraft", "blocks_dolphin_jump");
        }

        @Override
        public @NotNull Feature.Tag blocksFluidFlow() {
            return Feature.Tag.of("minecraft", "blocks_fluid_flow");
        }

        @Override
        public @NotNull Feature.Tag blocksLavaFireSpread() {
            return Feature.Tag.of("minecraft", "blocks_lava_fire_spread");
        }

        @Override
        public @NotNull Feature.Tag blocksMotion() {
            return Feature.Tag.of("minecraft", "blocks_motion");
        }

        @Override
        public @NotNull Feature.Tag blocksMotionInHeightmap() {
            return Feature.Tag.of("minecraft", "blocks_motion_in_heightmap");
        }

        @Override
        public @NotNull Feature.Tag blocksMotionInHeightmapNoLeaves() {
            return Feature.Tag.of("minecraft", "blocks_motion_in_heightmap_no_leaves");
        }

        @Override
        public @NotNull Feature.Tag blocksMotionNoLeaves() {
            return Feature.Tag.of("minecraft", "blocks_motion_no_leaves");
        }

        @Override
        public @NotNull Feature.Tag cannotPlaceBasaltPillarOn() {
            return Feature.Tag.of("minecraft", "cannot_place_basalt_pillar_on");
        }

        @Override
        public @NotNull Feature.Tag catDoesNotTeleportTo() {
            return Feature.Tag.of("minecraft", "cat_does_not_teleport_to");
        }

        @Override
        public @NotNull Feature.Tag catsCanLieOn() {
            return Feature.Tag.of("minecraft", "cats_can_lie_on");
        }

        @Override
        public @NotNull Feature.Tag catsCanSitOn() {
            return Feature.Tag.of("minecraft", "cats_can_sit_on");
        }

        @Override
        public @NotNull Feature.Tag causesSuffocation() {
            return Feature.Tag.of("minecraft", "causes_suffocation");
        }

        @Override
        public @NotNull Feature.Tag concreteSlabs() {
            return Feature.Tag.of("minecraft", "concrete_slabs");
        }

        @Override
        public @NotNull Feature.Tag concreteStairs() {
            return Feature.Tag.of("minecraft", "concrete_stairs");
        }

        @Override
        public @NotNull Feature.Tag conduitEffectBlock() {
            return Feature.Tag.of("minecraft", "conduit_effect_block");
        }

        @Override
        public @NotNull Feature.Tag convertibleToMud() {
            return Feature.Tag.of("minecraft", "convertible_to_mud");
        }

        @Override
        public @NotNull Feature.Tag cushionUsesCollisionShape() {
            return Feature.Tag.of("minecraft", "cushion_uses_collision_shape");
        }

        @Override
        public @NotNull Feature.Tag dangerousForTeleportation() {
            return Feature.Tag.of("minecraft", "dangerous_for_teleportation");
        }

        @Override
        public @NotNull Feature.Tag endermanDoesNotTeleportTo() {
            return Feature.Tag.of("minecraft", "enderman_does_not_teleport_to");
        }

        @Override
        public @NotNull Feature.Tag entitiesCanTeleportTo() {
            return Feature.Tag.of("minecraft", "entities_can_teleport_to");
        }

        @Override
        public @NotNull Feature.Tag heightSpecificOreReplaceables() {
            return Feature.Tag.of("minecraft", "height_specific_ore_replaceables");
        }

        @Override
        public @NotNull Feature.Tag iceMeltsWhenDestroyedAbove() {
            return Feature.Tag.of("minecraft", "ice_melts_when_destroyed_above");
        }

        @Override
        public @NotNull Feature.Tag netherPortalFrame() {
            return Feature.Tag.of("minecraft", "nether_portal_frame");
        }

        @Override
        public @NotNull Feature.Tag ores() {
            return Feature.Tag.of("minecraft", "ores");
        }

        @Override
        public @NotNull Feature.Tag poplarLogs() {
            return Feature.Tag.of("minecraft", "poplar_logs");
        }

        @Override
        public @NotNull Feature.Tag requiredForPoplarLeafAmbience() {
            return Feature.Tag.of("minecraft", "required_for_poplar_leaf_ambience");
        }

        @Override
        public @NotNull Feature.Tag sculkGrowthInhibitors() {
            return Feature.Tag.of("minecraft", "sculk_growth_inhibitors");
        }

        @Override
        public @NotNull Feature.Tag shulkerDoesNotTeleportTo() {
            return Feature.Tag.of("minecraft", "shulker_does_not_teleport_to");
        }

        @Override
        public @NotNull Feature.Tag skulls() {
            return Feature.Tag.of("minecraft", "skulls");
        }

        @Override
        public @NotNull Feature.Tag speedsUpZombieVillagerCuring() {
            return Feature.Tag.of("minecraft", "speeds_up_zombie_villager_curing");
        }

        @Override
        public @NotNull Feature.Tag turnsIntoDirtPath() {
            return Feature.Tag.of("minecraft", "turns_into_dirt_path");
        }

        @Override
        public @NotNull Feature.Tag turnsIntoFarmland() {
            return Feature.Tag.of("minecraft", "turns_into_farmland");
        }

        @Override
        public @NotNull Feature.Tag uncarvable() {
            return Feature.Tag.of("minecraft", "uncarvable");
        }

        @Override
        public @NotNull Feature.Tag villagerBabiesCanJumpOnBed() {
            return Feature.Tag.of("minecraft", "villager_babies_can_jump_on_bed");
        }

        @Override
        public @NotNull Feature.Tag villagersCanSleepOnBed() {
            return Feature.Tag.of("minecraft", "villagers_can_sleep_on_bed");
        }

        @Override
        public @NotNull Feature.Tag washedAwayByFluids() {
            return Feature.Tag.of("minecraft", "washed_away_by_fluids");
        }

        @Override
        public @NotNull Feature.Tag woolSlabs() {
            return Feature.Tag.of("minecraft", "wool_slabs");
        }

        @Override
        public @NotNull Feature.Tag woolStairs() {
            return Feature.Tag.of("minecraft", "wool_stairs");
        }

    }

    static class ItemTagsImpl extends Minecraft2620PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag brewingPotionInputs() {
            return Feature.Tag.of("minecraft", "brewing_potion_inputs");
        }

        @Override
        public @NotNull Feature.Tag clonableMaps() {
            return Feature.Tag.of("minecraft", "clonable_maps");
        }

        @Override
        public @NotNull Feature.Tag concreteSlabs() {
            return Feature.Tag.of("minecraft", "concrete_slabs");
        }

        @Override
        public @NotNull Feature.Tag concreteStairs() {
            return Feature.Tag.of("minecraft", "concrete_stairs");
        }

        @Override
        public @NotNull Feature.Tag cushions() {
            return Feature.Tag.of("minecraft", "cushions");
        }

        @Override
        public @NotNull Feature.Tag dousesCampfires() {
            return Feature.Tag.of("minecraft", "douses_campfires");
        }

        @Override
        public @NotNull Feature.Tag extendableMaps() {
            return Feature.Tag.of("minecraft", "extendable_maps");
        }

        @Override
        public @NotNull Feature.Tag furnaceFuelBottomTakeable() {
            return Feature.Tag.of("minecraft", "furnace_fuel_bottom_takeable");
        }

        @Override
        public @NotNull Feature.Tag mushrooms() {
            return Feature.Tag.of("minecraft", "mushrooms");
        }

        @Override
        public @NotNull Feature.Tag ores() {
            return Feature.Tag.of("minecraft", "ores");
        }

        @Override
        public @NotNull Feature.Tag poplarLogs() {
            return Feature.Tag.of("minecraft", "poplar_logs");
        }

        @Override
        public @NotNull Feature.Tag woolSlabs() {
            return Feature.Tag.of("minecraft", "wool_slabs");
        }

        @Override
        public @NotNull Feature.Tag woolStairs() {
            return Feature.Tag.of("minecraft", "wool_stairs");
        }

    }

    static class FluidTagsImpl extends Minecraft2610PlatformImpl.FluidTagsImpl implements FluidTags {

        @Override
        public @NotNull Feature.Tag axolotlTriesToFind() {
            return Feature.Tag.of("minecraft", "axolotl_tries_to_find");
        }

        @Override
        public @NotNull Feature.Tag dolphinTriesToFind() {
            return Feature.Tag.of("minecraft", "dolphin_tries_to_find");
        }

        @Override
        public @NotNull Feature.Tag entityFloatable() {
            return Feature.Tag.of("minecraft", "entity_floatable");
        }

        @Override
        public @NotNull Feature.Tag frogTriesToFindLandNear() {
            return Feature.Tag.of("minecraft", "frog_tries_to_find_land_near");
        }

    }

    static class EntityTagsImpl extends Minecraft2620PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag cannotBeDismountedByItemUsage() {
            return Feature.Tag.of("minecraft", "cannot_be_dismounted_by_item_usage");
        }

    }

    static class RecipeTagsImpl extends Minecraft1160PlatformImpl.RecipeTagsImpl implements RecipeTags {

        @Override
        public @NotNull Feature.Tag brewing() {
            return Feature.Tag.of("minecraft", "brewing");
        }

    }

    static class BiomeTagsImpl extends Minecraft12111PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampBambooJungle() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_bamboo_jungle");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampBirchForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_birch_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampCherryGrove() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_cherry_grove");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampDappledForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_dappled_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampFlowerForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_flower_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampMeadow() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_meadow");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampOldGrowthBirchForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_old_growth_birch_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampOldGrowthPineTaiga() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_old_growth_pine_taiga");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampOldGrowthSpruceTaiga() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_old_growth_spruce_taiga");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampPaleGarden() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_pale_garden");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampSavanna() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_savanna");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampSnowyTaiga() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_snowy_taiga");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampSparseJungle() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_sparse_jungle");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampSwamp() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_swamp");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampTaiga() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_taiga");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampWindsweptForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_windswept_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampWoodedBadlands() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_wooded_badlands");
        }

    }

    static class StructureTagsImpl extends Minecraft1215PlatformImpl.StructureTagsImpl implements StructureTags {

        @Override
        public @NotNull Feature.Tag abandonedCamp() {
            return Feature.Tag.of("minecraft", "abandoned_camp");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampBambooJungle() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_bamboo_jungle");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampBirchForest() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_birch_forest");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampCherryGrove() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_cherry_grove");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampDappledForest() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_dappled_forest");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampFlowerForest() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_flower_forest");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampPaleGarden() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_pale_garden");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampSwamp() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_swamp");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampWindsweptForest() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_windswept_forest");
        }

        @Override
        public @NotNull Feature.Tag onAncientCityMaps() {
            return Feature.Tag.of("minecraft", "on_ancient_city_maps");
        }

        @Override
        public @NotNull Feature.Tag onBuriedTrialChambersMaps() {
            return Feature.Tag.of("minecraft", "on_buried_trial_chambers_maps");
        }

        @Override
        public @NotNull Feature.Tag onDesertPyramidMaps() {
            return Feature.Tag.of("minecraft", "on_desert_pyramid_maps");
        }

        @Override
        public @NotNull Feature.Tag onJunglePyramidMaps() {
            return Feature.Tag.of("minecraft", "on_jungle_pyramid_maps");
        }

        @Override
        public @NotNull Feature.Tag onMineshaftMaps() {
            return Feature.Tag.of("minecraft", "on_mineshaft_maps");
        }

        @Override
        public @NotNull Feature.Tag onOceanMonumentMaps() {
            return Feature.Tag.of("minecraft", "on_ocean_monument_maps");
        }

        @Override
        public @NotNull Feature.Tag onOceanRuinWarmMaps() {
            return Feature.Tag.of("minecraft", "on_ocean_ruin_warm_maps");
        }

        @Override
        public @NotNull Feature.Tag onSwampHutMaps() {
            return Feature.Tag.of("minecraft", "on_swamp_hut_maps");
        }

        @Override
        public @NotNull Feature.Tag onWoodlandMansionMaps() {
            return Feature.Tag.of("minecraft", "on_woodland_mansion_maps");
        }

    }

}
