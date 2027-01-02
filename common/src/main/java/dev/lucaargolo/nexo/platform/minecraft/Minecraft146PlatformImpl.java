package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft121Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft144Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft146Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftColors;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft146PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft146Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft121Platform.Biomes biomes;
    private @Nullable Minecraft100Platform.Decorations decorations;
    private @Nullable Minecraft142Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft144Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft100Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft100Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft131Platform.Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Minecraft142Platform.Keys keys;
    private @Nullable Colors colors;

    public Minecraft146PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.4.6";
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
    public @NotNull Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Particles particles() {
        if (this.particles == null) {
            this.particles = new ParticlesImpl(this.nexo);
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
    public @NotNull Minecraft142Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft142PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft144Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft144PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft131Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft131PlatformImpl.LanguagesImpl(this.nexo);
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
    public @NotNull Minecraft142Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft142PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
    }

    @Override
    public @NotNull Colors colors() {
        if (this.colors == null) {
            this.colors = new ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(272, Minecraft146PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(550, Minecraft146PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(63, Minecraft146PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(283, Minecraft146PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(51, Minecraft146PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(209, Minecraft146PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(29, Minecraft121PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(9, Minecraft100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(7, Minecraft142PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(36, Minecraft144PlatformImpl::applyCommandsMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft142PlatformImpl.applyBlocksMap(map);
        putSame(map, "nether_brick_slab");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft144PlatformImpl.applyItemsMap(map);
        putSame(map, "enchanted_book", "firework_rocket", "firework_star", "nether_brick_slab");
        map.put("fireworks", "firework_rocket");
        map.put("fireworks_charge", "firework_star");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft142PlatformImpl.applyEntitiesMap(map);
        putSame(map, "firework_rocket");
        map.put("fireworks_rocket_entity", "firework_rocket");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft142PlatformImpl.applySoundsMap(map);
        putSame(map, "entity.arrow.hit_player", "entity.firework_rocket.launch");
        map.put("fireworks.launch", "entity.firework_rocket.launch");
        map.put("random.successful_hit", "entity.arrow.hit_player");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft142PlatformImpl.applyParticlesMap(map);
        putSame(map, "firework");
        map.put("fireworksSpark", "firework");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft142PlatformImpl.applyLootsMap(map);
        putSame(map, "blocks/nether_brick_slab");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.SoundsAmbient ambient;
        private @Nullable Minecraft142Platform.SoundsBlock block;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft100Platform.SoundsItem item;
        private @Nullable Minecraft100Platform.SoundsUi ui;
        private @Nullable Minecraft100Platform.SoundsWeather weather;

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsAmbient ambient() {
            if (this.ambient == null) {
                this.ambient = new Minecraft100PlatformImpl.SoundsAmbientImpl(this.nexo);
            }
            return this.ambient;
        }

        @Override
        public @NotNull Minecraft142Platform.SoundsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft142PlatformImpl.SoundsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft100PlatformImpl.SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft100PlatformImpl.SoundsUiImpl(this.nexo);
            }
            return this.ui;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new Minecraft100PlatformImpl.SoundsWeatherImpl(this.nexo);
            }
            return this.weather;
        }

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft131Platform.LootsChest chest;
        private @Nullable Minecraft142Platform.LootsEntity entity;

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
        public @NotNull Minecraft131Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft131PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft142Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft142PlatformImpl.LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.ImagesAchievement achievement;
        private @Nullable Minecraft142Platform.ImagesArmor armor;
        private @Nullable Minecraft100Platform.ImagesArt art;
        private @Nullable Minecraft100Platform.ImagesEnvironment environment;
        private @Nullable Minecraft110Platform.ImagesFont font;
        private @Nullable Minecraft142Platform.ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft142Platform.ImagesMisc misc;
        private @Nullable Minecraft142Platform.ImagesMob mob;
        private @Nullable Minecraft100Platform.ImagesTerrain terrain;
        private @Nullable Minecraft100Platform.ImagesTitle title;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesAchievement achievement() {
            if (this.achievement == null) {
                this.achievement = new Minecraft100PlatformImpl.ImagesAchievementImpl(this.nexo);
            }
            return this.achievement;
        }

        @Override
        public @NotNull Minecraft142Platform.ImagesArmor armor() {
            if (this.armor == null) {
                this.armor = new Minecraft142PlatformImpl.ImagesArmorImpl(this.nexo);
            }
            return this.armor;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesArt art() {
            if (this.art == null) {
                this.art = new Minecraft100PlatformImpl.ImagesArtImpl(this.nexo);
            }
            return this.art;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new Minecraft100PlatformImpl.ImagesEnvironmentImpl(this.nexo);
            }
            return this.environment;
        }

        @Override
        public @NotNull Minecraft110Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft110PlatformImpl.ImagesFontImpl(this.nexo);
            }
            return this.font;
        }

        @Override
        public @NotNull Minecraft142Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft142PlatformImpl.ImagesGuiImpl(this.nexo);
            }
            return this.gui;
        }

        @Override
        public @NotNull ImagesItem item() {
            if (this.item == null) {
                this.item = new ImagesItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft142Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft142PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft142Platform.ImagesMob mob() {
            if (this.mob == null) {
                this.mob = new Minecraft142PlatformImpl.ImagesMobImpl(this.nexo);
            }
            return this.mob;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesTerrain terrain() {
            if (this.terrain == null) {
                this.terrain = new Minecraft100PlatformImpl.ImagesTerrainImpl(this.nexo);
            }
            return this.terrain;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesTitle title() {
            if (this.title == null) {
                this.title = new Minecraft100PlatformImpl.ImagesTitleImpl(this.nexo);
            }
            return this.title;
        }

        @Override
        public @Nullable Resource<Image> pack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> terrain2() {
            return null;
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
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

    static class ColorsImpl implements Colors {

        private @Nullable Minecraft100Platform.ColorsDye dye;
        private @Nullable ColorsFirework firework;
        private @Nullable Minecraft100Platform.ColorsMap map;
        private @Nullable Minecraft100Platform.ColorsText text;

        @Override
        public @NotNull Minecraft100Platform.ColorsDye dye() {
            if (this.dye == null) {
                this.dye = new Minecraft100PlatformImpl.ColorsDyeImpl();
            }
            return this.dye;
        }

        @Override
        public @NotNull ColorsFirework firework() {
            if (this.firework == null) {
                this.firework = new ColorsFireworkImpl();
            }
            return this.firework;
        }

        @Override
        public @NotNull Minecraft100Platform.ColorsMap map() {
            if (this.map == null) {
                this.map = new Minecraft100PlatformImpl.ColorsMapImpl();
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft100Platform.ColorsText text() {
            if (this.text == null) {
                this.text = new Minecraft100PlatformImpl.ColorsTextImpl();
            }
            return this.text;
        }

    }

    static class BlocksImpl extends Minecraft142PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherBrickSlab() {
            return get("nether_brick_slab");
        }

    }

    static class ItemsImpl extends Minecraft144PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> enchantedBook() {
            return get("enchanted_book");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fireworkRocket() {
            return get("firework_rocket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fireworkStar() {
            return get("firework_star");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherBrickSlab() {
            return get("nether_brick_slab");
        }

    }

    static class EntitiesImpl extends Minecraft142PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> fireworkRocket() {
            return get("firework_rocket");
        }

    }

    static class SoundsEntityImpl extends Minecraft142PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> arrowHitPlayer() {
            return get("entity.arrow.hit_player");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireworkRocketLaunch() {
            return get("entity.firework_rocket.launch");
        }

    }

    static class ParticlesImpl extends Minecraft142PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> firework() {
            return get("firework");
        }

    }

    static class LootsBlockImpl extends Minecraft142PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherBrickSlab() {
            return get("blocks/nether_brick_slab");
        }

    }

    static class ImagesItemImpl extends Minecraft131PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> largexmaschest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> skis() {
            return get("textures/entity/chest/christmas.png");
        }

        @Override
        public @Nullable Resource<Image> xmaschest() {
            return get("textures/entity/chest/christmas.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft142PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> netherBrickSlab() {
            return get("models/block/nether_brick_slab.json");
        }

    }

    static class ModelsItemImpl extends Minecraft144PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> enchantedBook() {
            return get("models/item/enchanted_book.json");
        }

        @Override
        public @Nullable Resource<Model> fireworkRocket() {
            return get("models/item/firework_rocket.json");
        }

        @Override
        public @Nullable Resource<Model> fireworkStar() {
            return get("models/item/firework_star.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickSlab() {
            return get("models/item/nether_brick_slab.json");
        }

    }

    static class ColorsFireworkImpl implements ColorsFirework {

        @Override
        public @Nullable Color black() {
            return MinecraftColors.resolve("firework/black");
        }

        @Override
        public @Nullable Color blue() {
            return MinecraftColors.resolve("firework/blue");
        }

        @Override
        public @Nullable Color brown() {
            return MinecraftColors.resolve("firework/brown");
        }

        @Override
        public @Nullable Color cyan() {
            return MinecraftColors.resolve("firework/cyan");
        }

        @Override
        public @Nullable Color gray() {
            return MinecraftColors.resolve("firework/gray");
        }

        @Override
        public @Nullable Color green() {
            return MinecraftColors.resolve("firework/green");
        }

        @Override
        public @Nullable Color lightBlue() {
            return MinecraftColors.resolve("firework/light_blue");
        }

        @Override
        public @Nullable Color lime() {
            return MinecraftColors.resolve("firework/lime");
        }

        @Override
        public @Nullable Color magenta() {
            return MinecraftColors.resolve("firework/magenta");
        }

        @Override
        public @Nullable Color orange() {
            return MinecraftColors.resolve("firework/orange");
        }

        @Override
        public @Nullable Color pink() {
            return MinecraftColors.resolve("firework/pink");
        }

        @Override
        public @Nullable Color purple() {
            return MinecraftColors.resolve("firework/purple");
        }

        @Override
        public @Nullable Color red() {
            return MinecraftColors.resolve("firework/red");
        }

        @Override
        public @Nullable Color silver() {
            return MinecraftColors.resolve("firework/light_gray");
        }

        @Override
        public @Nullable Color white() {
            return MinecraftColors.resolve("firework/white");
        }

        @Override
        public @Nullable Color yellow() {
            return MinecraftColors.resolve("firework/yellow");
        }

    }

}
