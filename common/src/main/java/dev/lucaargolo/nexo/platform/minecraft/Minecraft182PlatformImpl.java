package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft182Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft182PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft182Platform {

    private @Nullable Minecraft180Platform.Blocks blocks;
    private @Nullable Minecraft180Platform.Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Minecraft180Platform.Sounds sounds;
    private @Nullable Minecraft180Platform.Particles particles;
    private @Nullable Minecraft180Platform.Loots loots;
    private @Nullable Minecraft180Platform.Biomes biomes;
    private @Nullable Minecraft172Platform.Decorations decorations;
    private @Nullable Minecraft180Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft180Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft172Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Minecraft180Platform.Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft180Platform.Languages languages;
    private @Nullable Minecraft100Platform.BlockTags blockTags;
    private @Nullable Minecraft100Platform.ItemTags itemTags;
    private @Nullable Minecraft100Platform.FluidTags fluidTags;
    private @Nullable Minecraft100Platform.EntityTags entityTags;
    private @Nullable Minecraft100Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft100Platform.BlockShapes blockShapes;
    private @Nullable Minecraft142Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft100Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft100Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft172Platform.SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable Minecraft172Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft142Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft180Platform.RenderLayers renderLayers;
    private @Nullable ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Minecraft172Platform.Colors colors;

    public Minecraft182PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.8.2";
    }

    @Override
    public int dataVersion() {
        return 100;
    }

    @Override
    public int assetVersion() {
        return 1;
    }

    @Override
    public @NotNull Minecraft180Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft180PlatformImpl.BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Minecraft180Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft180PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Entities entities() {
        if (this.entities == null) {
            this.entities = new EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Minecraft180Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft180PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft180Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft180PlatformImpl.ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Minecraft180Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft180PlatformImpl.LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Minecraft180Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft180PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft172Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft172PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft180Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft180PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft180Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft180PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft172Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft172PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft180Platform.Images images() {
        if (this.images == null) {
            this.images = new Minecraft180PlatformImpl.ImagesImpl(this.nexo);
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
    public @NotNull Minecraft180Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft180PlatformImpl.LanguagesImpl(this.nexo);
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
    public @NotNull Minecraft142Platform.BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new Minecraft142PlatformImpl.BlockSoundsImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new Minecraft100PlatformImpl.BlockMobilitiesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.FluidSounds fluidSounds() {
        if (this.fluidSounds == null) {
            this.fluidSounds = new Minecraft100PlatformImpl.FluidSoundsImpl(this.nexo);
        }
        return this.fluidSounds;
    }

    @Override
    public @NotNull Minecraft172Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft172PlatformImpl.SoundChannelsImpl(this.nexo);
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
    public @NotNull ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new ModelTransformsImpl(this.nexo);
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
    public @NotNull Minecraft172Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft172PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(431, Minecraft180PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(622, Minecraft180PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(104, Minecraft182PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(481, Minecraft180PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(62, Minecraft180PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(404, Minecraft180PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(72, Minecraft180PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(89, Minecraft172PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(8, Minecraft180PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(52, Minecraft180PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(7, Minecraft172PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyEntitiesMap(map);
        putSame(map, "egg");
        map.put("ThrownEgg", "egg");
    }

    static class EntitiesImpl extends Minecraft180PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> egg() {
            return get("egg");
        }

    }

    static class ModelsImpl extends Minecraft180PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBlackPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBluePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockBrownPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockCyanPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGlassPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGrayPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockGreenPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBluePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLimePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockMagentaPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockOrangePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPinkPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockPurplePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockRedPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockSilverPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockWhitePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockYellowPaneSw() {
            return null;
        }

    }

    static class ModelTransformsImpl extends Minecraft180PlatformImpl.ModelTransformsImpl implements ModelTransforms {

        public ModelTransformsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.ModelTransform> ground() {
            return this.nexo.createKey("minecraft", "ground");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> head() {
            return this.nexo.createKey("minecraft", "head");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> none() {
            return this.nexo.createKey("minecraft", "none");
        }

    }

}
