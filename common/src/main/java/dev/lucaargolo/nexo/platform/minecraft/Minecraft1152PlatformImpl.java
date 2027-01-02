package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1144Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1152Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1152PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1152Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1150Platform.Blocks blocks;
    private @Nullable Minecraft1150Platform.Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1150Platform.Entities entities;
    private @Nullable Minecraft1150Platform.Sounds sounds;
    private @Nullable Minecraft1150Platform.Particles particles;
    private @Nullable Minecraft1150Platform.Loots loots;
    private @Nullable Minecraft1140Platform.Biomes biomes;
    private @Nullable Minecraft1140Platform.Decorations decorations;
    private @Nullable Minecraft1140Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1150Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Minecraft1150Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Minecraft1150Platform.Images images;
    private @Nullable Minecraft1150Platform.Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft1150Platform.Languages languages;
    private @Nullable Minecraft1150Platform.Tags tags;
    private @Nullable Minecraft1140Platform.Keys keys;
    private @Nullable Minecraft1144Platform.Colors colors;

    public Minecraft1152PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.15.2";
    }

    @Override
    public int dataVersion() {
        return 2230;
    }

    @Override
    public int assetVersion() {
        return 5;
    }

    @Override
    public @NotNull Minecraft1150Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1150PlatformImpl.BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Minecraft1150Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft1150PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Minecraft1150Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1150PlatformImpl.EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Minecraft1150Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft1150PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft1150Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1150PlatformImpl.ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Minecraft1150Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1150PlatformImpl.LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Minecraft1140Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1140PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1140Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1140PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1140Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1140PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1150Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1150PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft1150Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1150PlatformImpl.PropertiesImpl(this.nexo);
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
    public @NotNull Minecraft1150Platform.Images images() {
        if (this.images == null) {
            this.images = new Minecraft1150PlatformImpl.ImagesImpl(this.nexo);
        }
        return this.images;
    }

    @Override
    public @NotNull Minecraft1150Platform.Models models() {
        if (this.models == null) {
            this.models = new Minecraft1150PlatformImpl.ModelsImpl(this.nexo);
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
    public @NotNull Minecraft1150Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1150PlatformImpl.LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Minecraft1150Platform.Tags tags() {
        if (this.tags == null) {
            this.tags = new Minecraft1150PlatformImpl.TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Minecraft1140Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft1140PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
    }

    @Override
    public @NotNull Minecraft1144Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1144PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(680, Minecraft1150PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(884, Minecraft1150PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(103, Minecraft1150PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(809, Minecraft1150PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(60, Minecraft1150PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(756, Minecraft1150PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(75, Minecraft1140PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(123, Minecraft1140PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(15, Minecraft1140PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(71, Minecraft1150PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(929, Minecraft1150PlatformImpl::applyDataMap));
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

}
