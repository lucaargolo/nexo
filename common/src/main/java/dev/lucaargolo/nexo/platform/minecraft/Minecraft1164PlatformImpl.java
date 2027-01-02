package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1162Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1164Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1164PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1164Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1160Platform.Blocks blocks;
    private @Nullable Minecraft1162Platform.Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1162Platform.Entities entities;
    private @Nullable Minecraft1162Platform.Sounds sounds;
    private @Nullable Minecraft1160Platform.Particles particles;
    private @Nullable Minecraft1162Platform.Loots loots;
    private @Nullable Minecraft1160Platform.Biomes biomes;
    private @Nullable Minecraft1160Platform.Decorations decorations;
    private @Nullable Minecraft1162Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1160Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Minecraft1162Platform.Properties properties;
    private @Nullable Minecraft1160Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Minecraft1162Platform.Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft1160Platform.Languages languages;
    private @Nullable Minecraft1162Platform.Tags tags;
    private @Nullable Minecraft1160Platform.Keys keys;
    private @Nullable Minecraft1160Platform.Colors colors;

    public Minecraft1164PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.16.4";
    }

    @Override
    public int dataVersion() {
        return 2584;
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
    public @NotNull Minecraft1162Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft1162PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Minecraft1162Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1162PlatformImpl.EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Minecraft1162Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft1162PlatformImpl.SoundsImpl(this.nexo);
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
    public @NotNull Minecraft1162Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1162PlatformImpl.LootsImpl(this.nexo);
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
    public @NotNull Minecraft1162Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1162PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1162Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1162PlatformImpl.PropertiesImpl(this.nexo);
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
    public @NotNull Minecraft1162Platform.Models models() {
        if (this.models == null) {
            this.models = new Minecraft1162PlatformImpl.ModelsImpl(this.nexo);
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
    public @NotNull Minecraft1162Platform.Tags tags() {
        if (this.tags == null) {
            this.tags = new Minecraft1162PlatformImpl.TagsImpl();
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
        result.put(Feature.Type.PARTICLE, buildMap(72, Minecraft1160PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(849, Minecraft1162PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(79, Minecraft1160PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(148, Minecraft1160PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(31, Minecraft1162PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(74, Minecraft1160PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1116, Minecraft1162PlatformImpl::applyDataMap));
        return Map.copyOf(result);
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

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable Minecraft1162Platform.ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1130Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable Minecraft1160Platform.ImagesItem item;
        private @Nullable Minecraft1150Platform.ImagesMap map;
        private @Nullable Minecraft1162Platform.ImagesMisc misc;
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
        public @NotNull Minecraft1162Platform.ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1162PlatformImpl.ImagesEntityImpl(this.nexo);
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
        public @NotNull ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new ImagesGuiImpl(this.nexo);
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
        public @NotNull Minecraft1162Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft1162PlatformImpl.ImagesMiscImpl(this.nexo);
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

    static class ImagesGuiImpl extends Minecraft1160PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> socialInteractions() {
            return null;
        }

    }

}
