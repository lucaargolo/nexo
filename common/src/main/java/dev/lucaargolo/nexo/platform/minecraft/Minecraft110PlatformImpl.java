package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft110PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft110Platform {

    private @Nullable Minecraft100Platform.Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft100Platform.ItemCategories itemCategories;
    private @Nullable Minecraft100Platform.Entities entities;
    private @Nullable Minecraft100Platform.Sounds sounds;
    private @Nullable Minecraft100Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Minecraft100Platform.Decorations decorations;
    private @Nullable Minecraft100Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft100Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft100Platform.Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft100Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Minecraft100Platform.Keys keys;
    private @Nullable Minecraft100Platform.Colors colors;

    public Minecraft110PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.1";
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
    public @NotNull Minecraft100Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft100PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft100PlatformImpl.EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Minecraft100Platform.Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new Minecraft100PlatformImpl.SoundsImpl(this.nexo);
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
    public @NotNull Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new BiomesImpl(this.nexo);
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
    public @NotNull Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new FontsImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(208, Minecraft100PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(453, Minecraft110PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ENTITY, buildMap(47, Minecraft100PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(170, Minecraft100PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(43, Minecraft100PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(155, Minecraft110PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(27, Minecraft110PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(9, Minecraft100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(4, Minecraft100PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(22, Minecraft100PlatformImpl::applyCommandsMap));
        return Map.copyOf(result);
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyItemsMap(map);
        putSame(map,
                "blaze_spawn_egg", "cave_spider_spawn_egg", "chicken_spawn_egg", "cow_spawn_egg", "creeper_spawn_egg", "enderman_spawn_egg", "ghast_spawn_egg", "magma_cube_spawn_egg",
                "mooshroom_spawn_egg", "pig_spawn_egg", "sheep_spawn_egg", "silverfish_spawn_egg", "skeleton_spawn_egg", "slime_spawn_egg", "spider_spawn_egg", "squid_spawn_egg",
                "villager_spawn_egg", "wolf_spawn_egg", "zombie_spawn_egg", "zombified_piglin_spawn_egg"
        );
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyLootsMap(map);
        putSame(map, "chests/village/village_weaponsmith");
        map.put("chests/village_blacksmith", "chests/village/village_weaponsmith");
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyBiomesMap(map);
        putSame(map, "beach");
        map.put("desert_hills", "desert");
        map.put("extreme_hills_edge", "windswept_hills");
        map.put("forest_hills", "forest");
        map.put("taiga_hills", "taiga");
    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.LootsBlock block;
        private @Nullable LootsChest chest;
        private @Nullable Minecraft100Platform.LootsEntity entity;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.LootsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft100PlatformImpl.LootsBlockImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft100PlatformImpl.LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.ImagesAchievement achievement;
        private @Nullable Minecraft100Platform.ImagesArmor armor;
        private @Nullable Minecraft100Platform.ImagesArt art;
        private @Nullable Minecraft100Platform.ImagesEnvironment environment;
        private @Nullable ImagesFont font;
        private @Nullable Minecraft100Platform.ImagesGui gui;
        private @Nullable Minecraft100Platform.ImagesItem item;
        private @Nullable Minecraft100Platform.ImagesMisc misc;
        private @Nullable Minecraft100Platform.ImagesMob mob;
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
        public @NotNull Minecraft100Platform.ImagesArmor armor() {
            if (this.armor == null) {
                this.armor = new Minecraft100PlatformImpl.ImagesArmorImpl(this.nexo);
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
        public @NotNull ImagesFont font() {
            if (this.font == null) {
                this.font = new ImagesFontImpl(this.nexo);
            }
            return this.font;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft100PlatformImpl.ImagesGuiImpl(this.nexo);
            }
            return this.gui;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesItem item() {
            if (this.item == null) {
                this.item = new Minecraft100PlatformImpl.ImagesItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft100PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft100Platform.ImagesMob mob() {
            if (this.mob == null) {
                this.mob = new Minecraft100PlatformImpl.ImagesMobImpl(this.nexo);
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
        private @Nullable Minecraft100Platform.ModelsBlock block;
        private @Nullable ModelsItem item;

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.ModelsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft100PlatformImpl.ModelsBlockImpl(this.nexo);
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

    static class ItemsImpl extends Minecraft100PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blazeSpawnEgg() {
            return get("blaze_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> caveSpiderSpawnEgg() {
            return get("cave_spider_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chickenSpawnEgg() {
            return get("chicken_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cowSpawnEgg() {
            return get("cow_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> creeperSpawnEgg() {
            return get("creeper_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endermanSpawnEgg() {
            return get("enderman_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ghastSpawnEgg() {
            return get("ghast_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magmaCubeSpawnEgg() {
            return get("magma_cube_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mooshroomSpawnEgg() {
            return get("mooshroom_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pigSpawnEgg() {
            return get("pig_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sheepSpawnEgg() {
            return get("sheep_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> silverfishSpawnEgg() {
            return get("silverfish_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> skeletonSpawnEgg() {
            return get("skeleton_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> slimeSpawnEgg() {
            return get("slime_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spiderSpawnEgg() {
            return get("spider_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> squidSpawnEgg() {
            return get("squid_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> villagerSpawnEgg() {
            return get("villager_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wolfSpawnEgg() {
            return get("wolf_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> zombieSpawnEgg() {
            return get("zombie_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> zombifiedPiglinSpawnEgg() {
            return get("zombified_piglin_spawn_egg");
        }

    }

    static class LootsChestImpl extends Minecraft100PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageWeaponsmith() {
            return get("chests/village/village_weaponsmith");
        }

    }

    static class BiomesImpl extends Minecraft100PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> beach() {
            return get("beach");
        }

    }

    static class ImagesFontImpl extends Minecraft100PlatformImpl.ImagesFontImpl implements ImagesFont {

        public ImagesFontImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> glyph00() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph09() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph0a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph0b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph0c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph0d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph0e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph0f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph10() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph12() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph13() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph14() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph15() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph16() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph17() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph18() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph19() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph1a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph1b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph1c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph1d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph1e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph1f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph20() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph21() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph22() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph23() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph24() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph25() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph26() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph27() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph28() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph29() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph2a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph2b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph2c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph2d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph2e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph2f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph30() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph31() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph32() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph33() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph34() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph35() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph36() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph37() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph38() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph39() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph3a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph3b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph3c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph3d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph3e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph3f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph40() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph41() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph42() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph43() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph44() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph45() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph46() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph47() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph48() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph49() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph4a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph4b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph4c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph4d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph4e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph4f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph50() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph51() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph52() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph53() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph54() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph55() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph56() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph57() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph58() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph59() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph5a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph5b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph5c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph5d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph5e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph5f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph60() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph61() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph62() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph63() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph64() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph65() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph66() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph67() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph68() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph69() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph6a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph6b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph6c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph6d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph6e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph6f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph70() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph71() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph72() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph73() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph74() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph75() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph76() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph77() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph78() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph79() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph7a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph7b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph7c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph7d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph7e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph7f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph80() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph81() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph82() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph83() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph84() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph85() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph86() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph87() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph88() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph89() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph8a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph8b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph8c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph8d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph8e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph8f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph90() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph91() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph92() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph93() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph94() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph95() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph96() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph97() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph98() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph99() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph9a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph9b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph9c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph9d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph9e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyph9f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphA0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphA1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphA2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphA3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphA4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphA5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphA6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphA7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphA8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphA9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphAa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphAb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphAc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphAd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphAe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphAf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphB0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphB1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphB2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphB3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphB4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphB5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphB6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphB7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphB8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphB9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphBa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphBb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphBc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphBd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphBe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphBf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphC0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphC1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphC2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphC3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphC4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphC5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphC6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphC7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphC8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphC9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphCa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphCb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphCc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphCd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphCe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphCf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphD0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphD1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphD2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphD3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphD4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphD5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphD6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphD7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphF9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphFa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphFb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphFc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphFd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphFe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glyphFf() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft100PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blazeSpawnEgg() {
            return get("models/item/blaze_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> caveSpiderSpawnEgg() {
            return get("models/item/cave_spider_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> chickenSpawnEgg() {
            return get("models/item/chicken_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> cowSpawnEgg() {
            return get("models/item/cow_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> creeperSpawnEgg() {
            return get("models/item/creeper_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> endermanSpawnEgg() {
            return get("models/item/enderman_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> ghastSpawnEgg() {
            return get("models/item/ghast_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> magmaCubeSpawnEgg() {
            return get("models/item/magma_cube_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> mooshroomSpawnEgg() {
            return get("models/item/mooshroom_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> pigSpawnEgg() {
            return get("models/item/pig_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> sheepSpawnEgg() {
            return get("models/item/sheep_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> silverfishSpawnEgg() {
            return get("models/item/silverfish_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> skeletonSpawnEgg() {
            return get("models/item/skeleton_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> slimeSpawnEgg() {
            return get("models/item/slime_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> spiderSpawnEgg() {
            return get("models/item/spider_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> squidSpawnEgg() {
            return get("models/item/squid_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> villagerSpawnEgg() {
            return get("models/item/villager_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> wolfSpawnEgg() {
            return get("models/item/wolf_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> zombieSpawnEgg() {
            return get("models/item/zombie_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> zombifiedPiglinSpawnEgg() {
            return get("models/item/zombified_piglin_spawn_egg.json");
        }

    }

    static class FontsImpl extends Minecraft100PlatformImpl.FontsImpl implements Fonts {

        public FontsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Font> uniform() {
            return get("font/uniform.json");
        }

    }

    static class LanguagesImpl extends Minecraft100PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> afZa() {
            return get("lang/af_za.json");
        }

        @Override
        public @Nullable Resource<Language> arSa() {
            return get("lang/ar_sa.json");
        }

        @Override
        public @Nullable Resource<Language> bgBg() {
            return get("lang/bg_bg.json");
        }

        @Override
        public @Nullable Resource<Language> caEs() {
            return get("lang/ca_es.json");
        }

        @Override
        public @Nullable Resource<Language> csCz() {
            return get("lang/cs_cz.json");
        }

        @Override
        public @Nullable Resource<Language> cyGb() {
            return get("lang/cy_gb.json");
        }

        @Override
        public @Nullable Resource<Language> daDk() {
            return get("lang/da_dk.json");
        }

        @Override
        public @Nullable Resource<Language> deDe() {
            return get("lang/de_de.json");
        }

        @Override
        public @Nullable Resource<Language> elGr() {
            return get("lang/el_gr.json");
        }

        @Override
        public @Nullable Resource<Language> enCa() {
            return get("lang/en_ca.json");
        }

        @Override
        public @Nullable Resource<Language> enGb() {
            return get("lang/en_gb.json");
        }

        @Override
        public @Nullable Resource<Language> enPt() {
            return get("lang/en_pt.json");
        }

        @Override
        public @Nullable Resource<Language> esAr() {
            return get("lang/es_ar.json");
        }

        @Override
        public @Nullable Resource<Language> esEs() {
            return get("lang/es_es.json");
        }

        @Override
        public @Nullable Resource<Language> esMx() {
            return get("lang/es_mx.json");
        }

        @Override
        public @Nullable Resource<Language> esUy() {
            return get("lang/es_uy.json");
        }

        @Override
        public @Nullable Resource<Language> esVe() {
            return get("lang/es_ve.json");
        }

        @Override
        public @Nullable Resource<Language> etEe() {
            return get("lang/et_ee.json");
        }

        @Override
        public @Nullable Resource<Language> euEs() {
            return get("lang/eu_es.json");
        }

        @Override
        public @Nullable Resource<Language> fiFi() {
            return get("lang/fi_fi.json");
        }

        @Override
        public @Nullable Resource<Language> frCa() {
            return get("lang/fr_ca.json");
        }

        @Override
        public @Nullable Resource<Language> frFr() {
            return get("lang/fr_fr.json");
        }

        @Override
        public @Nullable Resource<Language> glEs() {
            return get("lang/gl_es.json");
        }

        @Override
        public @Nullable Resource<Language> heIl() {
            return get("lang/he_il.json");
        }

        @Override
        public @Nullable Resource<Language> hrHr() {
            return get("lang/hr_hr.json");
        }

        @Override
        public @Nullable Resource<Language> huHu() {
            return get("lang/hu_hu.json");
        }

        @Override
        public @Nullable Resource<Language> isIs() {
            return get("lang/is_is.json");
        }

        @Override
        public @Nullable Resource<Language> itIt() {
            return get("lang/it_it.json");
        }

        @Override
        public @Nullable Resource<Language> jaJp() {
            return get("lang/ja_jp.json");
        }

        @Override
        public @Nullable Resource<Language> kaGe() {
            return get("lang/ka_ge.json");
        }

        @Override
        public @Nullable Resource<Language> koKr() {
            return get("lang/ko_kr.json");
        }

        @Override
        public @Nullable Resource<Language> kyKg() {
            return get("lang/ky_kg.json");
        }

        @Override
        public @Nullable Resource<Language> ltLt() {
            return get("lang/lt_lt.json");
        }

        @Override
        public @Nullable Resource<Language> lvLv() {
            return get("lang/lv_lv.json");
        }

        @Override
        public @Nullable Resource<Language> miNz() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> nbNo() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> nlNl() {
            return get("lang/nl_nl.json");
        }

        @Override
        public @Nullable Resource<Language> nnNo() {
            return get("lang/nn_no.json");
        }

        @Override
        public @Nullable Resource<Language> plPl() {
            return get("lang/pl_pl.json");
        }

        @Override
        public @Nullable Resource<Language> ptBr() {
            return get("lang/pt_br.json");
        }

        @Override
        public @Nullable Resource<Language> ptPt() {
            return get("lang/pt_pt.json");
        }

        @Override
        public @Nullable Resource<Language> qyaAa() {
            return get("lang/qya_aa.json");
        }

        @Override
        public @Nullable Resource<Language> roRo() {
            return get("lang/ro_ro.json");
        }

        @Override
        public @Nullable Resource<Language> ruRu() {
            return get("lang/ru_ru.json");
        }

        @Override
        public @Nullable Resource<Language> skSk() {
            return get("lang/sk_sk.json");
        }

        @Override
        public @Nullable Resource<Language> slSi() {
            return get("lang/sl_si.json");
        }

        @Override
        public @Nullable Resource<Language> srSp() {
            return get("lang/sr_sp.json");
        }

        @Override
        public @Nullable Resource<Language> svSe() {
            return get("lang/sv_se.json");
        }

        @Override
        public @Nullable Resource<Language> thTh() {
            return get("lang/th_th.json");
        }

        @Override
        public @Nullable Resource<Language> tlhAa() {
            return get("lang/tlh_aa.json");
        }

        @Override
        public @Nullable Resource<Language> trTr() {
            return get("lang/tr_tr.json");
        }

        @Override
        public @Nullable Resource<Language> ukUa() {
            return get("lang/uk_ua.json");
        }

        @Override
        public @Nullable Resource<Language> viVn() {
            return get("lang/vi_vn.json");
        }

        @Override
        public @Nullable Resource<Language> zhCn() {
            return get("lang/zh_cn.json");
        }

        @Override
        public @Nullable Resource<Language> zhTw() {
            return get("lang/zh_tw.json");
        }

    }

}
