package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1121Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1121PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1121Platform {

    private @Nullable Minecraft1120Platform.Blocks blocks;
    private @Nullable Minecraft1120Platform.Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1120Platform.Entities entities;
    private @Nullable Minecraft1120Platform.Sounds sounds;
    private @Nullable Minecraft1110Platform.Particles particles;
    private @Nullable Minecraft1120Platform.Loots loots;
    private @Nullable Minecraft190Platform.Biomes biomes;
    private @Nullable Minecraft1120Platform.Decorations decorations;
    private @Nullable Minecraft1110Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1120Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1120Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Minecraft1120Platform.Images images;
    private @Nullable Minecraft1120Platform.Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft1120Platform.Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Minecraft1120Platform.Keys keys;
    private @Nullable Minecraft1120Platform.Colors colors;

    public Minecraft1121PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.12.1";
    }

    @Override
    public int dataVersion() {
        return 1241;
    }

    @Override
    public int assetVersion() {
        return 3;
    }

    @Override
    public @NotNull Minecraft1120Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1120PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1120PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1120PlatformImpl.LootsImpl(this.nexo);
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
    public @NotNull Minecraft1120Platform.Images images() {
        if (this.images == null) {
            this.images = new Minecraft1120PlatformImpl.ImagesImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(522, Minecraft1120PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(721, Minecraft1120PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(96, Minecraft1120PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(685, Minecraft1120PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(77, Minecraft1110PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(517, Minecraft1120PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(88, Minecraft190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(98, Minecraft1120PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(12, Minecraft1110PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(61, Minecraft1120PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(12, Minecraft1120PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

}
