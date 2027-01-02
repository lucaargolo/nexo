package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1191Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1192Platform;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1192PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1192Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1190Platform.Blocks blocks;
    private @Nullable Minecraft1190Platform.Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1190Platform.Entities entities;
    private @Nullable Minecraft1190Platform.Sounds sounds;
    private @Nullable Minecraft1190Platform.Particles particles;
    private @Nullable Minecraft1190Platform.Loots loots;
    private @Nullable Minecraft1190Platform.Biomes biomes;
    private @Nullable Minecraft1190Platform.Decorations decorations;
    private @Nullable Minecraft1190Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft1190Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Minecraft1190Platform.Properties properties;
    private @Nullable Minecraft1190Platform.Shaders shaders;
    private @Nullable Minecraft1191Platform.Images images;
    private @Nullable Minecraft1190Platform.Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1180Platform.Languages languages;
    private @Nullable Minecraft1190Platform.Tags tags;
    private @Nullable Minecraft1180Platform.Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1192PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.19.2";
    }

    @Override
    public int dataVersion() {
        return 3120;
    }

    @Override
    public int assetVersion() {
        return 9;
    }

    @Override
    public @NotNull Minecraft1190Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1190PlatformImpl.BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Minecraft1190Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft1190PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Minecraft1190Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1190PlatformImpl.EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Minecraft1190Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft1190PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft1190Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1190PlatformImpl.ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Minecraft1190Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1190PlatformImpl.LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Minecraft1190Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1190PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1190Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1190PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1190Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1190PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1190Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1190PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft1190Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1190PlatformImpl.PropertiesImpl(this.nexo);
        }
        return this.properties;
    }

    @Override
    public @NotNull Minecraft1190Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1190PlatformImpl.ShadersImpl(this.nexo);
        }
        return this.shaders;
    }

    @Override
    public @NotNull Minecraft1191Platform.Images images() {
        if (this.images == null) {
            this.images = new Minecraft1191PlatformImpl.ImagesImpl(this.nexo);
        }
        return this.images;
    }

    @Override
    public @NotNull Minecraft1190Platform.Models models() {
        if (this.models == null) {
            this.models = new Minecraft1190PlatformImpl.ModelsImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1180PlatformImpl.LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Minecraft1190Platform.Tags tags() {
        if (this.tags == null) {
            this.tags = new Minecraft1190PlatformImpl.TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Minecraft1180Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft1180PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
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
        result.put(Feature.Type.BLOCK, buildMap(933, Minecraft1190PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1152, Minecraft1190PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(118, Minecraft1190PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1321, Minecraft1190PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(92, Minecraft1190PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1026, Minecraft1190PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(63, Minecraft1190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(227, Minecraft1190PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(32, Minecraft1190PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(76, Minecraft1190PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1411, Minecraft1190PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        Map<String, String> biomeTags = new HashMap<>();
        biomeTags.put("only_allows_snow_and_gold_rabbits", "spawns_gold_rabbits");
        result.put(Feature.Type.BIOME, Map.copyOf(biomeTags));
        return Map.copyOf(result);
    }

}
