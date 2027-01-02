package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1122Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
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

public final class Minecraft1122PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1122Platform {

    private @Nullable Blocks blocks;
    private @Nullable Minecraft1120Platform.Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Minecraft1120Platform.Sounds sounds;
    private @Nullable Minecraft1110Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft190Platform.Biomes biomes;
    private @Nullable Minecraft1120Platform.Decorations decorations;
    private @Nullable Minecraft1110Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1120Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1120Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Minecraft1120Platform.Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft1120Platform.Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Minecraft1120Platform.Keys keys;
    private @Nullable Minecraft1120Platform.Colors colors;

    public Minecraft1122PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.12.2";
    }

    @Override
    public int dataVersion() {
        return 1343;
    }

    @Override
    public int assetVersion() {
        return 3;
    }

    @Override
    public @NotNull Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Minecraft1120Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft1120PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft1120PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft1110Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1110PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1120PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1110Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1110PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1120PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1120PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Models models() {
        if (this.models == null) {
            this.models = new Minecraft1120PlatformImpl.ModelsImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1120PlatformImpl.LanguagesImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft1120PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
    }

    @Override
    public @NotNull Minecraft1120Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1120PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(524, Minecraft1122PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(721, Minecraft1120PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(98, Minecraft1122PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(685, Minecraft1120PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(77, Minecraft1110PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(519, Minecraft1122PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(73, Minecraft1102PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(98, Minecraft1120PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(12, Minecraft1110PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(61, Minecraft1120PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(12, Minecraft1120PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applyBlocksMap(map);
        putSame(map, "light_gray_glazed_terracotta", "light_gray_shulker_box");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applyEntitiesMap(map);
        putSame(map, "fishing_bobber");
        map.put("Fishing Hook", "fishing_bobber");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applyLootsMap(map);
        putSame(map, "blocks/light_gray_glazed_terracotta", "blocks/light_gray_shulker_box");
    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft1110Platform.LootsChest chest;
        private @Nullable Minecraft1120Platform.LootsEntity entity;
        private @Nullable Minecraft172Platform.LootsGameplay gameplay;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull LootsBlock block() {
            if (this.block == null) {
                this.block = new LootsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1110Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft1110PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft1120Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1120PlatformImpl.LootsEntityImpl(this.nexo);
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
        private @Nullable Minecraft1120Platform.ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable Minecraft1120Platform.ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft161Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable Minecraft1120Platform.ImagesItem item;
        private @Nullable Minecraft161Platform.ImagesMap map;
        private @Nullable Minecraft180Platform.ImagesMisc misc;
        private @Nullable Minecraft161Platform.ImagesModels models;
        private @Nullable Minecraft161Platform.ImagesPainting painting;
        private @Nullable Minecraft161Platform.ImagesParticle particle;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1120Platform.ImagesBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1120PlatformImpl.ImagesBlockImpl(this.nexo);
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
        public @NotNull Minecraft1120Platform.ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1120PlatformImpl.ImagesEntityImpl(this.nexo);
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
        public @NotNull ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new ImagesGuiImpl(this.nexo);
            }
            return this.gui;
        }

        @Override
        public @NotNull Minecraft1120Platform.ImagesItem item() {
            if (this.item == null) {
                this.item = new Minecraft1120PlatformImpl.ImagesItemImpl(this.nexo);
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

    static class BlocksImpl extends Minecraft1120PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayGlazedTerracotta() {
            return get("light_gray_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayShulkerBox() {
            return get("light_gray_shulker_box");
        }

    }

    static class EntitiesImpl extends Minecraft1120PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class LootsBlockImpl extends Minecraft1120PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayGlazedTerracotta() {
            return get("blocks/light_gray_glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayShulkerBox() {
            return get("blocks/light_gray_shulker_box");
        }

    }

    static class ImagesGuiImpl extends Minecraft1120PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> titleEdition() {
            return get("textures/gui/title/edition.png");
        }

    }

}
