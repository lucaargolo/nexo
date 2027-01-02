package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1131PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1131Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1130Platform.Entities entities;
    private @Nullable Minecraft1130Platform.Sounds sounds;
    private @Nullable Minecraft1130Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1130Platform.Biomes biomes;
    private @Nullable Minecraft1120Platform.Decorations decorations;
    private @Nullable Minecraft1130Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1120Platform.Attributes attributes;
    private @Nullable Minecraft1130Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft1130Platform.Keys keys;
    private @Nullable Minecraft1130Platform.Colors colors;

    public Minecraft1131PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.13.1";
    }

    @Override
    public int dataVersion() {
        return 1628;
    }

    @Override
    public int assetVersion() {
        return 4;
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
    public @NotNull Minecraft1120Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft1120PlatformImpl.ItemCategoriesImpl(this.nexo);
        }
        return this.itemCategories;
    }

    @Override
    public @NotNull Minecraft1130Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1130PlatformImpl.EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Minecraft1130Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft1130PlatformImpl.SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft1130Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1130PlatformImpl.ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft1130Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1130PlatformImpl.BiomesImpl(this.nexo);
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
    public @NotNull Minecraft1130Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1130PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1130Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1130PlatformImpl.PropertiesImpl(this.nexo);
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
    public @NotNull Languages languages() {
        if (this.languages == null) {
            this.languages = new LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Tags tags() {
        if (this.tags == null) {
            this.tags = new TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Minecraft1130Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft1130PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
    }

    @Override
    public @NotNull Minecraft1130Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1130PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(598, Minecraft1131PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(789, Minecraft1131PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(104, Minecraft1130PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(662, Minecraft1130PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(50, Minecraft1130PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(640, Minecraft1131PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(73, Minecraft1130PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(98, Minecraft1120PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(20, Minecraft1130PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(67, Minecraft1131PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(751, Minecraft1130PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyBlocksMap(map);
        putSame(map, "dead_brain_coral", "dead_bubble_coral", "dead_fire_coral", "dead_horn_coral", "dead_tube_coral");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyItemsMap(map);
        putSame(map, "dead_brain_coral", "dead_bubble_coral", "dead_fire_coral", "dead_horn_coral", "dead_tube_coral");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyLootsMap(map);
        putSame(map, "blocks/dead_brain_coral", "blocks/dead_bubble_coral", "blocks/dead_fire_coral", "blocks/dead_horn_coral", "blocks/dead_tube_coral");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyCommandsMap(map);
        putSame(map, "forceload");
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

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft1130Platform.LootsChest chest;
        private @Nullable Minecraft1130Platform.LootsEntity entity;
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
        public @NotNull Minecraft1130Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft1130PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft1130Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1130PlatformImpl.LootsEntityImpl(this.nexo);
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

        @Override
        public @NotNull Feature.Identity<LootBase> empty() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "empty"));
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable Minecraft1130Platform.ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1130Platform.ImagesFont font;
        private @Nullable Minecraft1130Platform.ImagesGui gui;
        private @Nullable Minecraft1130Platform.ImagesItem item;
        private @Nullable Minecraft161Platform.ImagesMap map;
        private @Nullable Minecraft180Platform.ImagesMisc misc;
        private @Nullable Minecraft1130Platform.ImagesModels models;
        private @Nullable Minecraft161Platform.ImagesPainting painting;
        private @Nullable Minecraft161Platform.ImagesParticle particle;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ImagesBlock block() {
            if (this.block == null) {
                this.block = new ImagesBlockImpl(this.nexo);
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
        public @NotNull Minecraft1130Platform.ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1130PlatformImpl.ImagesEntityImpl(this.nexo);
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
        public @NotNull Minecraft1130Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft1130PlatformImpl.ImagesGuiImpl(this.nexo);
            }
            return this.gui;
        }

        @Override
        public @NotNull Minecraft1130Platform.ImagesItem item() {
            if (this.item == null) {
                this.item = new Minecraft1130PlatformImpl.ImagesItemImpl(this.nexo);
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
        public @NotNull Minecraft1130Platform.ImagesModels models() {
            if (this.models == null) {
                this.models = new Minecraft1130PlatformImpl.ImagesModelsImpl(this.nexo);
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

    static class TagsImpl implements Tags {

        private @Nullable BlockTags block;
        private @Nullable Minecraft1130Platform.ItemTags item;
        private @Nullable Minecraft1130Platform.FluidTags fluid;
        private @Nullable Minecraft100Platform.EntityTags entity;
        private @Nullable Minecraft100Platform.RecipeTags recipe;
        private @Nullable Minecraft100Platform.BiomeTags biome;
        private @Nullable Minecraft100Platform.StructureTags structure;

        @Override
        public @NotNull BlockTags block() {
            if (this.block == null) {
                this.block = new BlockTagsImpl();
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1130Platform.ItemTags item() {
            if (this.item == null) {
                this.item = new Minecraft1130PlatformImpl.ItemTagsImpl();
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft1130Platform.FluidTags fluid() {
            if (this.fluid == null) {
                this.fluid = new Minecraft1130PlatformImpl.FluidTagsImpl();
            }
            return this.fluid;
        }

        @Override
        public @NotNull Minecraft100Platform.EntityTags entity() {
            if (this.entity == null) {
                this.entity = new Minecraft100PlatformImpl.EntityTagsImpl();
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft100Platform.RecipeTags recipe() {
            if (this.recipe == null) {
                this.recipe = new Minecraft100PlatformImpl.RecipeTagsImpl();
            }
            return this.recipe;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft100PlatformImpl.BiomeTagsImpl();
            }
            return this.biome;
        }

        @Override
        public @NotNull Minecraft100Platform.StructureTags structure() {
            if (this.structure == null) {
                this.structure = new Minecraft100PlatformImpl.StructureTagsImpl();
            }
            return this.structure;
        }

    }

    static class BlocksImpl extends Minecraft1130PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBrainCoral() {
            return get("dead_brain_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBubbleCoral() {
            return get("dead_bubble_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadFireCoral() {
            return get("dead_fire_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadHornCoral() {
            return get("dead_horn_coral");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadTubeCoral() {
            return get("dead_tube_coral");
        }

    }

    static class ItemsImpl extends Minecraft1130PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBrainCoral() {
            return get("dead_brain_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBubbleCoral() {
            return get("dead_bubble_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadFireCoral() {
            return get("dead_fire_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadHornCoral() {
            return get("dead_horn_coral");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadTubeCoral() {
            return get("dead_tube_coral");
        }

    }

    static class LootsBlockImpl extends Minecraft1130PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadBrainCoral() {
            return get("blocks/dead_brain_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadBubbleCoral() {
            return get("blocks/dead_bubble_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadFireCoral() {
            return get("blocks/dead_fire_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadHornCoral() {
            return get("blocks/dead_horn_coral");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadTubeCoral() {
            return get("blocks/dead_tube_coral");
        }

    }

    static class CommandsImpl extends Minecraft1130PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> forceload() {
            return get("forceload");
        }

    }

    static class ImagesBlockImpl extends Minecraft1130PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> deadBrainCoral() {
            return get("textures/block/dead_brain_coral.png");
        }

        @Override
        public @Nullable Resource<Image> deadBubbleCoral() {
            return get("textures/block/dead_bubble_coral.png");
        }

        @Override
        public @Nullable Resource<Image> deadFireCoral() {
            return get("textures/block/dead_fire_coral.png");
        }

        @Override
        public @Nullable Resource<Image> deadHornCoral() {
            return get("textures/block/dead_horn_coral.png");
        }

        @Override
        public @Nullable Resource<Image> deadTubeCoral() {
            return get("textures/block/dead_tube_coral.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1130PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> deadBrainCoral() {
            return get("models/block/dead_brain_coral.json");
        }

        @Override
        public @Nullable Resource<Model> deadBubbleCoral() {
            return get("models/block/dead_bubble_coral.json");
        }

        @Override
        public @Nullable Resource<Model> deadFireCoral() {
            return get("models/block/dead_fire_coral.json");
        }

        @Override
        public @Nullable Resource<Model> deadHornCoral() {
            return get("models/block/dead_horn_coral.json");
        }

        @Override
        public @Nullable Resource<Model> deadTubeCoral() {
            return get("models/block/dead_tube_coral.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1130PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> deadBrainCoral() {
            return get("models/item/dead_brain_coral.json");
        }

        @Override
        public @Nullable Resource<Model> deadBubbleCoral() {
            return get("models/item/dead_bubble_coral.json");
        }

        @Override
        public @Nullable Resource<Model> deadFireCoral() {
            return get("models/item/dead_fire_coral.json");
        }

        @Override
        public @Nullable Resource<Model> deadHornCoral() {
            return get("models/item/dead_horn_coral.json");
        }

        @Override
        public @Nullable Resource<Model> deadTubeCoral() {
            return get("models/item/dead_tube_coral.json");
        }

    }

    static class LanguagesImpl extends Minecraft1130PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> bar() {
            return get("lang/bar.json");
        }

        @Override
        public @Nullable Resource<Language> fraDe() {
            return get("lang/fra_de.json");
        }

        @Override
        public @Nullable Resource<Language> kkKz() {
            return get("lang/kk_kz.json");
        }

        @Override
        public @Nullable Resource<Language> mohCa() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> ttRu() {
            return get("lang/tt_ru.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1130PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag coralPlants() {
            return Feature.Tag.of("minecraft", "coral_plants");
        }

        @Override
        public @NotNull Feature.Tag underwaterBonemeals() {
            return Feature.Tag.of("minecraft", "underwater_bonemeals");
        }

    }

}
