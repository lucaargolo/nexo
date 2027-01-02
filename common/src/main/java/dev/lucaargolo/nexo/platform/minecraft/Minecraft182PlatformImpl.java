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
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Keys keys;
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
    public @NotNull Minecraft100Platform.Tags tags() {
        if (this.tags == null) {
            this.tags = new Minecraft100PlatformImpl.TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Keys keys() {
        if (this.keys == null) {
            this.keys = new KeysImpl(this.nexo);
        }
        return this.keys;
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
        result.put(Feature.Type.SOUND, buildMap(479, Minecraft180PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(64, Minecraft180PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(404, Minecraft180PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(72, Minecraft180PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(89, Minecraft172PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(8, Minecraft180PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(54, Minecraft180PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(7, Minecraft172PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyEntitiesMap(map);
        putSame(map, "egg");
        map.put("ThrownEgg", "egg");
    }

    static class ModelsImpl implements Models {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ModelsBlock block;
        private @Nullable Minecraft180Platform.ModelsItem item;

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
        public @NotNull Minecraft180Platform.ModelsItem item() {
            if (this.item == null) {
                this.item = new Minecraft180PlatformImpl.ModelsItemImpl(this.nexo);
            }
            return this.item;
        }

    }

    static class KeysImpl implements Keys {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.BlockShapes blockShape;
        private @Nullable Minecraft142Platform.BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable Minecraft100Platform.BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable Minecraft100Platform.FluidSounds fluidSound;
        private @Nullable Minecraft172Platform.SoundChannels soundChannel;
        private @Nullable Minecraft100Platform.BiomeColors biomeColor;
        private @Nullable Minecraft172Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable Minecraft142Platform.SpawnCategories spawnCategory;
        private @Nullable Minecraft180Platform.RenderLayers renderLayer;
        private @Nullable ModelTransforms modelTransform;
        private @Nullable Minecraft100Platform.ModelLights modelLight;
        private @Nullable Minecraft100Platform.LightLayers lightLayer;
        private @Nullable Minecraft150Platform.Signals signal;

        public KeysImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockShapes blockShape() {
            if (this.blockShape == null) {
                this.blockShape = new Minecraft100PlatformImpl.BlockShapesImpl(this.nexo);
            }
            return this.blockShape;
        }

        @Override
        public @NotNull Minecraft142Platform.BlockSounds blockSound() {
            if (this.blockSound == null) {
                this.blockSound = new Minecraft142PlatformImpl.BlockSoundsImpl(this.nexo);
            }
            return this.blockSound;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockColors blockColor() {
            if (this.blockColor == null) {
                this.blockColor = new Minecraft100PlatformImpl.BlockColorsImpl(this.nexo);
            }
            return this.blockColor;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockMobilities blockMobility() {
            if (this.blockMobility == null) {
                this.blockMobility = new Minecraft100PlatformImpl.BlockMobilitiesImpl(this.nexo);
            }
            return this.blockMobility;
        }

        @Override
        public @NotNull Minecraft100Platform.ItemRarities itemRarity() {
            if (this.itemRarity == null) {
                this.itemRarity = new Minecraft100PlatformImpl.ItemRaritiesImpl(this.nexo);
            }
            return this.itemRarity;
        }

        @Override
        public @NotNull Minecraft100Platform.FluidSounds fluidSound() {
            if (this.fluidSound == null) {
                this.fluidSound = new Minecraft100PlatformImpl.FluidSoundsImpl(this.nexo);
            }
            return this.fluidSound;
        }

        @Override
        public @NotNull Minecraft172Platform.SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new Minecraft172PlatformImpl.SoundChannelsImpl(this.nexo);
            }
            return this.soundChannel;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new Minecraft100PlatformImpl.BiomeColorsImpl(this.nexo);
            }
            return this.biomeColor;
        }

        @Override
        public @NotNull Minecraft172Platform.BiomeSounds biomeSound() {
            if (this.biomeSound == null) {
                this.biomeSound = new Minecraft172PlatformImpl.BiomeSoundsImpl(this.nexo);
            }
            return this.biomeSound;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation() {
            if (this.biomePrecipitation == null) {
                this.biomePrecipitation = new Minecraft100PlatformImpl.BiomePrecipitationsImpl(this.nexo);
            }
            return this.biomePrecipitation;
        }

        @Override
        public @NotNull Minecraft142Platform.SpawnCategories spawnCategory() {
            if (this.spawnCategory == null) {
                this.spawnCategory = new Minecraft142PlatformImpl.SpawnCategoriesImpl(this.nexo);
            }
            return this.spawnCategory;
        }

        @Override
        public @NotNull Minecraft180Platform.RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new Minecraft180PlatformImpl.RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new ModelTransformsImpl(this.nexo);
            }
            return this.modelTransform;
        }

        @Override
        public @NotNull Minecraft100Platform.ModelLights modelLight() {
            if (this.modelLight == null) {
                this.modelLight = new Minecraft100PlatformImpl.ModelLightsImpl(this.nexo);
            }
            return this.modelLight;
        }

        @Override
        public @NotNull Minecraft100Platform.LightLayers lightLayer() {
            if (this.lightLayer == null) {
                this.lightLayer = new Minecraft100PlatformImpl.LightLayersImpl(this.nexo);
            }
            return this.lightLayer;
        }

        @Override
        public @NotNull Minecraft150Platform.Signals signal() {
            if (this.signal == null) {
                this.signal = new Minecraft150PlatformImpl.SignalsImpl(this.nexo);
            }
            return this.signal;
        }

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

    static class ModelsBlockImpl extends Minecraft180PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blackPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bluePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> glassPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBluePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purplePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> silverPaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whitePaneSw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneNew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneNsw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneNw() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneS() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneSe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneSew() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPaneSw() {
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
