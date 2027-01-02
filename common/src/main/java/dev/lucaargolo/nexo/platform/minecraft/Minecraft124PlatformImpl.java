package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft121Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft124Platform;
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

public final class Minecraft124PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft124Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft100Platform.ItemCategories itemCategories;
    private @Nullable Minecraft121Platform.Entities entities;
    private @Nullable Minecraft121Platform.Sounds sounds;
    private @Nullable Minecraft100Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft121Platform.Biomes biomes;
    private @Nullable Minecraft100Platform.Decorations decorations;
    private @Nullable Minecraft100Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft100Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft100Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft100Platform.Shaders shaders;
    private @Nullable Minecraft121Platform.Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft121Platform.Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Minecraft100Platform.Keys keys;
    private @Nullable Minecraft100Platform.Colors colors;

    public Minecraft124PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.2.4";
    }

    @Override
    public int dataVersion() {
        return 0;
    }

    @Override
    public int assetVersion() {
        return 0;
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
    public @NotNull Minecraft100Platform.Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new Minecraft100PlatformImpl.FluidsImpl(this.nexo);
        }
        return this.fluids;
    }

    @Override
    public @NotNull Minecraft100Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft100PlatformImpl.ItemCategoriesImpl(this.nexo);
        }
        return this.itemCategories;
    }

    @Override
    public @NotNull Minecraft121Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft121PlatformImpl.EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Minecraft121Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft121PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft100Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft100PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft121Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft121PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft100Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft100PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft100Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft100PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft100PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft100PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft100PlatformImpl.ShadersImpl(this.nexo);
        }
        return this.shaders;
    }

    @Override
    public @NotNull Minecraft121Platform.Images images() {
        if (this.images == null) {
            this.images = new Minecraft121PlatformImpl.ImagesImpl(this.nexo);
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
    public @NotNull Minecraft121Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft121PlatformImpl.LanguagesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft100PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
    }

    @Override
    public @NotNull Minecraft100Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft100PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(216, Minecraft124PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(467, Minecraft124PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ENTITY, buildMap(55, Minecraft121PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(196, Minecraft121PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(43, Minecraft100PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(163, Minecraft124PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(29, Minecraft121PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(9, Minecraft100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(4, Minecraft100PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(22, Minecraft100PlatformImpl::applyCommandsMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft121PlatformImpl.applyBlocksMap(map);
        putSame(map, "birch_planks", "chiseled_sandstone", "cut_sandstone", "jungle_planks", "spruce_planks");
        map.put("planks", "oak_planks");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft121PlatformImpl.applyItemsMap(map);
        putSame(map, "birch_planks", "chiseled_sandstone", "cut_sandstone", "jungle_planks", "spruce_planks");
        map.put("planks", "oak_planks");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft121PlatformImpl.applyLootsMap(map);
        putSame(map, "blocks/birch_planks", "blocks/chiseled_sandstone", "blocks/cut_sandstone", "blocks/jungle_planks", "blocks/spruce_planks");
    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft110Platform.LootsChest chest;
        private @Nullable Minecraft121Platform.LootsEntity entity;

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
        public @NotNull Minecraft110Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft110PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft121Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft121PlatformImpl.LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

    }

    static class ModelsImpl implements Models {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ModelsBlock block;
        private @Nullable ModelsItem item;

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
        public @NotNull ModelsItem item() {
            if (this.item == null) {
                this.item = new ModelsItemImpl(this.nexo);
            }
            return this.item;
        }

    }

    static class BlocksImpl extends Minecraft121PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchPlanks() {
            return get("birch_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledSandstone() {
            return get("chiseled_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cutSandstone() {
            return get("cut_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> junglePlanks() {
            return get("jungle_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sprucePlanks() {
            return get("spruce_planks");
        }

    }

    static class ItemsImpl extends Minecraft121PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchPlanks() {
            return get("birch_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledSandstone() {
            return get("chiseled_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cutSandstone() {
            return get("cut_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> junglePlanks() {
            return get("jungle_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sprucePlanks() {
            return get("spruce_planks");
        }

    }

    static class LootsBlockImpl extends Minecraft121PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchPlanks() {
            return get("blocks/birch_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledSandstone() {
            return get("blocks/chiseled_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cutSandstone() {
            return get("blocks/cut_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> junglePlanks() {
            return get("blocks/jungle_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sprucePlanks() {
            return get("blocks/spruce_planks");
        }

    }

    static class ModelsBlockImpl extends Minecraft121PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> birchPlanks() {
            return get("models/block/birch_planks.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledSandstone() {
            return get("models/block/chiseled_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> cutSandstone() {
            return get("models/block/cut_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> junglePlanks() {
            return get("models/block/jungle_planks.json");
        }

        @Override
        public @Nullable Resource<Model> sprucePlanks() {
            return get("models/block/spruce_planks.json");
        }

    }

    static class ModelsItemImpl extends Minecraft121PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> birchPlanks() {
            return get("models/item/birch_planks.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledSandstone() {
            return get("models/item/chiseled_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> cutSandstone() {
            return get("models/item/cut_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> junglePlanks() {
            return get("models/item/jungle_planks.json");
        }

        @Override
        public @Nullable Resource<Model> sprucePlanks() {
            return get("models/item/spruce_planks.json");
        }

    }

}
