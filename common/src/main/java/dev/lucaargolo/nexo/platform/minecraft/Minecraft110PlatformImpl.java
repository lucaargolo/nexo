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
    private @Nullable Minecraft100Platform.BlockTags blockTags;
    private @Nullable Minecraft100Platform.ItemTags itemTags;
    private @Nullable Minecraft100Platform.FluidTags fluidTags;
    private @Nullable Minecraft100Platform.EntityTags entityTags;
    private @Nullable Minecraft100Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft100Platform.BlockShapes blockShapes;
    private @Nullable Minecraft100Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft100Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft100Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft100Platform.SoundChannels soundChannels;
    private @Nullable Minecraft100Platform.BiomeColors biomeColors;
    private @Nullable Minecraft100Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable Minecraft100Platform.SpawnCategories spawnCategories;
    private @Nullable Minecraft100Platform.RenderLayers renderLayers;
    private @Nullable Minecraft100Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft100Platform.Signals signals;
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
            this.properties = new Minecraft100PlatformImpl.PropertiesImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.BlockTags blockTags() {
        if (this.blockTags == null) {
            this.blockTags = new Minecraft100PlatformImpl.BlockTagsImpl();
        }
        return this.blockTags;
    }

    @Override
    public @NotNull Minecraft100Platform.ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new Minecraft100PlatformImpl.ItemTagsImpl();
        }
        return this.itemTags;
    }

    @Override
    public @NotNull Minecraft100Platform.FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new Minecraft100PlatformImpl.FluidTagsImpl();
        }
        return this.fluidTags;
    }

    @Override
    public @NotNull Minecraft100Platform.EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new Minecraft100PlatformImpl.EntityTagsImpl();
        }
        return this.entityTags;
    }

    @Override
    public @NotNull Minecraft100Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft100PlatformImpl.RecipeTagsImpl();
        }
        return this.recipeTags;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft100PlatformImpl.BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft100Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft100PlatformImpl.StructureTagsImpl();
        }
        return this.structureTags;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new Minecraft100PlatformImpl.BlockShapesImpl(this.nexo);
        }
        return this.blockShapes;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new Minecraft100PlatformImpl.BlockSoundsImpl(this.nexo);
        }
        return this.blockSounds;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockColors blockColors() {
        if (this.blockColors == null) {
            this.blockColors = new Minecraft100PlatformImpl.BlockColorsImpl(this.nexo);
        }
        return this.blockColors;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new Minecraft100PlatformImpl.BlockMobilitiesImpl(this.nexo);
        }
        return this.blockMobilities;
    }

    @Override
    public @NotNull Minecraft100Platform.ItemRarities itemRarities() {
        if (this.itemRarities == null) {
            this.itemRarities = new Minecraft100PlatformImpl.ItemRaritiesImpl(this.nexo);
        }
        return this.itemRarities;
    }

    @Override
    public @NotNull Minecraft100Platform.FluidSounds fluidSounds() {
        if (this.fluidSounds == null) {
            this.fluidSounds = new Minecraft100PlatformImpl.FluidSoundsImpl(this.nexo);
        }
        return this.fluidSounds;
    }

    @Override
    public @NotNull Minecraft100Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft100PlatformImpl.SoundChannelsImpl(this.nexo);
        }
        return this.soundChannels;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft100PlatformImpl.BiomeColorsImpl(this.nexo);
        }
        return this.biomeColors;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new Minecraft100PlatformImpl.BiomeSoundsImpl(this.nexo);
        }
        return this.biomeSounds;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations() {
        if (this.biomePrecipitations == null) {
            this.biomePrecipitations = new Minecraft100PlatformImpl.BiomePrecipitationsImpl(this.nexo);
        }
        return this.biomePrecipitations;
    }

    @Override
    public @NotNull Minecraft100Platform.SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new Minecraft100PlatformImpl.SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull Minecraft100Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft100PlatformImpl.RenderLayersImpl(this.nexo);
        }
        return this.renderLayers;
    }

    @Override
    public @NotNull Minecraft100Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft100PlatformImpl.ModelTransformsImpl(this.nexo);
        }
        return this.modelTransforms;
    }

    @Override
    public @NotNull Minecraft100Platform.ModelLights modelLights() {
        if (this.modelLights == null) {
            this.modelLights = new Minecraft100PlatformImpl.ModelLightsImpl(this.nexo);
        }
        return this.modelLights;
    }

    @Override
    public @NotNull Minecraft100Platform.LightLayers lightLayers() {
        if (this.lightLayers == null) {
            this.lightLayers = new Minecraft100PlatformImpl.LightLayersImpl(this.nexo);
        }
        return this.lightLayers;
    }

    @Override
    public @NotNull Minecraft100Platform.Signals signals() {
        if (this.signals == null) {
            this.signals = new Minecraft100PlatformImpl.SignalsImpl(this.nexo);
        }
        return this.signals;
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

    static class LootsImpl extends Minecraft100PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chestsVillageVillageWeaponsmith() {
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

    static class ImagesImpl extends Minecraft100PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> fontGlyph00() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph09() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph0a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph0b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph0c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph0d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph0e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph0f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph10() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph12() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph13() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph14() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph15() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph16() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph17() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph18() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph19() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph1a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph1b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph1c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph1d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph1e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph1f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph20() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph21() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph22() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph23() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph24() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph25() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph26() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph27() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph28() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph29() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph2a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph2b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph2c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph2d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph2e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph2f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph30() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph31() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph32() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph33() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph34() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph35() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph36() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph37() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph38() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph39() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph3a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph3b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph3c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph3d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph3e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph3f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph40() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph41() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph42() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph43() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph44() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph45() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph46() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph47() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph48() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph49() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph4a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph4b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph4c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph4d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph4e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph4f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph50() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph51() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph52() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph53() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph54() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph55() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph56() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph57() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph58() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph59() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph5a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph5b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph5c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph5d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph5e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph5f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph60() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph61() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph62() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph63() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph64() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph65() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph66() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph67() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph68() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph69() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph6a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph6b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph6c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph6d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph6e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph6f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph70() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph71() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph72() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph73() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph74() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph75() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph76() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph77() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph78() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph79() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph7a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph7b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph7c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph7d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph7e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph7f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph80() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph81() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph82() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph83() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph84() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph85() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph86() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph87() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph88() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph89() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph8a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph8b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph8c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph8d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph8e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph8f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph90() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph91() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph92() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph93() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph94() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph95() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph96() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph97() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph98() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph99() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph9a() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph9b() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph9c() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph9d() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph9e() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyph9f() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphA0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphA1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphA2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphA3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphA4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphA5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphA6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphA7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphA8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphA9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphAa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphAb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphAc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphAd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphAe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphAf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphB0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphB1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphB2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphB3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphB4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphB5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphB6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphB7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphB8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphB9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphBa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphBb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphBc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphBd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphBe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphBf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphC0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphC1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphC2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphC3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphC4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphC5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphC6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphC7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphC8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphC9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphCa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphCb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphCc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphCd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphCe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphCf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphD0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphD1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphD2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphD3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphD4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphD5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphD6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphD7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphF9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphFa() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphFb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphFc() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphFd() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphFe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fontGlyphFf() {
            return null;
        }

    }

    static class ModelsImpl extends Minecraft100PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> itemBlazeSpawnEgg() {
            return get("models/item/blaze_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemCaveSpiderSpawnEgg() {
            return get("models/item/cave_spider_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemChickenSpawnEgg() {
            return get("models/item/chicken_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemCowSpawnEgg() {
            return get("models/item/cow_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemCreeperSpawnEgg() {
            return get("models/item/creeper_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemEndermanSpawnEgg() {
            return get("models/item/enderman_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemGhastSpawnEgg() {
            return get("models/item/ghast_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagmaCubeSpawnEgg() {
            return get("models/item/magma_cube_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemMooshroomSpawnEgg() {
            return get("models/item/mooshroom_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemPigSpawnEgg() {
            return get("models/item/pig_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSheepSpawnEgg() {
            return get("models/item/sheep_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSilverfishSpawnEgg() {
            return get("models/item/silverfish_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSkeletonSpawnEgg() {
            return get("models/item/skeleton_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSlimeSpawnEgg() {
            return get("models/item/slime_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpiderSpawnEgg() {
            return get("models/item/spider_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemSquidSpawnEgg() {
            return get("models/item/squid_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemVillagerSpawnEgg() {
            return get("models/item/villager_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemWolfSpawnEgg() {
            return get("models/item/wolf_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemZombieSpawnEgg() {
            return get("models/item/zombie_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemZombifiedPiglinSpawnEgg() {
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
