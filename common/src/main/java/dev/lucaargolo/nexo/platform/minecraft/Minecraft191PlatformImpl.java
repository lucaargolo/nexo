package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft188Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft191Platform;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft191PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft191Platform {

    private @Nullable Minecraft190Platform.Blocks blocks;
    private @Nullable Minecraft190Platform.Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Minecraft190Platform.Entities entities;
    private @Nullable Minecraft190Platform.Sounds sounds;
    private @Nullable Minecraft190Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft190Platform.Biomes biomes;
    private @Nullable Minecraft188Platform.Decorations decorations;
    private @Nullable Minecraft190Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft180Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Minecraft190Platform.Images images;
    private @Nullable Minecraft190Platform.Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft190Platform.Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Minecraft190Platform.Keys keys;
    private @Nullable Minecraft190Platform.Colors colors;

    public Minecraft191PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.9.1";
    }

    @Override
    public int dataVersion() {
        return 175;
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
    public @NotNull Minecraft190Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft190PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft190PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft190Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft190PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft188Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft188PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft190Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft190PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new AttributesImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.Images images() {
        if (this.images == null) {
            this.images = new Minecraft190PlatformImpl.ImagesImpl(this.nexo);
        }
        return this.images;
    }

    @Override
    public @NotNull Minecraft190Platform.Models models() {
        if (this.models == null) {
            this.models = new Minecraft190PlatformImpl.ModelsImpl(this.nexo);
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
    public @NotNull Minecraft190Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft190PlatformImpl.LanguagesImpl(this.nexo);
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
        result.put(Feature.Type.ITEM, buildMap(624, Minecraft190PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(110, Minecraft190PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(549, Minecraft190PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(72, Minecraft190PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(434, Minecraft191PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(88, Minecraft190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(92, Minecraft188PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(10, Minecraft190PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(54, Minecraft180PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(11, Minecraft191PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft190PlatformImpl.applyLootsMap(map);
        putSame(map, "chests/jungle_temple_dispenser");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft190PlatformImpl.applyDataMap(map);
        map.put("generic.armor_toughness", "generic/armor_toughness");
    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft190Platform.LootsBlock block;
        private @Nullable LootsChest chest;
        private @Nullable Minecraft190Platform.LootsEntity entity;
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
        public @NotNull LootsChest chest() {
            if (this.chest == null) {
                this.chest = new LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft190Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft190PlatformImpl.LootsEntityImpl(this.nexo);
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

    static class LootsChestImpl extends Minecraft190PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class AttributesImpl extends Minecraft190PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericArmorToughness() {
            return getDouble("generic/armor_toughness");
        }

    }

}
